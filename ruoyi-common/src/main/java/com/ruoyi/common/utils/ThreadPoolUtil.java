package com.ruoyi.common.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class ThreadPoolUtil {
    private static final Logger logger = LoggerFactory.getLogger(ThreadPoolUtil.class);
    private static volatile ThreadPoolExecutor threadPool;

    // 核心参数（可根据服务器配置动态调整）
    private static final int CPU_CORES = Runtime.getRuntime().availableProcessors();
    private static final int CORE_POOL_SIZE = CPU_CORES + 1;
    private static final int MAX_POOL_SIZE = CPU_CORES * 2;
    private static final int QUEUE_CAPACITY = 1000;
    private static final long KEEP_ALIVE_TIME = 60L;

    // 私有构造防止实例化
    private ThreadPoolUtil() {}

    /**
     * 获取单例线程池
     */
    public static ThreadPoolExecutor getThreadPool() {
        if (threadPool == null) {
            synchronized (ThreadPoolUtil.class) {
                if (threadPool == null) {
                    threadPool = new ThreadPoolExecutor(
                            CORE_POOL_SIZE,
                            MAX_POOL_SIZE,
                            KEEP_ALIVE_TIME,
                            TimeUnit.SECONDS,
                            new LinkedBlockingQueue<>(QUEUE_CAPACITY),
                            new CustomThreadFactory("custom-pool-"),
                            new CustomRejectedPolicy()
                    );
                    // 允许回收核心线程
                    threadPool.allowCoreThreadTimeOut(true);
                }
            }
        }
        return threadPool;
    }

    /**
     * 执行无返回值任务
     */
    public static void execute(Runnable task) {
        getThreadPool().execute(task);
    }

    /**
     * 提交有返回值任务（支持超时控制）
     */
    public static <T> Future<T> submit(Callable<T> task) {
        return getThreadPool().submit(task);
    }

    /**
     * 自定义线程工厂（命名 & 异常处理）
     */
    static class CustomThreadFactory implements ThreadFactory {
        private final AtomicInteger counter = new AtomicInteger(1);
        private final String namePrefix;

        CustomThreadFactory(String namePrefix) {
            this.namePrefix = namePrefix;
        }

        @Override
        public Thread newThread(Runnable r) {
            Thread thread = new Thread(r, namePrefix + counter.getAndIncrement());
            thread.setUncaughtExceptionHandler((t, e) -> 
                logger.error("线程[{}]执行异常: {}", t.getName(), e.getMessage())
            );
            return thread;
        }
    }

    /**
     * 自定义拒绝策略（日志告警 & 降级处理）
     */
    static class CustomRejectedPolicy implements RejectedExecutionHandler {
        @Override
        public void rejectedExecution(Runnable r, ThreadPoolExecutor executor) {
            logger.warn("线程池过载！当前活跃线程数: {}, 队列堆积任务数: {}",
                    executor.getActiveCount(), executor.getQueue().size());
            // 降级策略：记录任务信息或持久化到数据库
        }
    }

    /**
     * 优雅关闭线程池
     */
    public static void shutdown() {
        if (threadPool != null) {
            threadPool.shutdown();
            try {
                if (!threadPool.awaitTermination(60, TimeUnit.SECONDS)) {
                    threadPool.shutdownNow();
                }
            } catch (InterruptedException e) {
                threadPool.shutdownNow();
                Thread.currentThread().interrupt();
            }
        }
    }
}