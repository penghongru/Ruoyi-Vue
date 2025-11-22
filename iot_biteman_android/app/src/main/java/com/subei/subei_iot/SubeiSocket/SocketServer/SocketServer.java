package com.subei.subei_iot.SubeiSocket.SocketServer;

import android.os.SystemClock;

import com.subei.tools.commonLog.SubeiLogs;
import com.subei.tools.SubeiTask.UtilSubeiTask;
import com.subei.tools.common.SubeiByteUtil;
import com.subei.tools.common.SubeiCommon;
import com.subei.tools.common.SubeiReturnMessage;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class SocketServer {

    public static String TAG = "本地Socket";

    // ==================== 配置常量 ====================
    // 单条指令执行超时时间（毫秒）
    private static final long SINGLE_COMMAND_TIMEOUT = 3000;
    // 最大总超时限制（毫秒）
    private static final long MAX_TOTAL_TIMEOUT = 30000;
    // 队列最大长度限制
    private static final int MAX_QUEUE_SIZE = 10;

    // ==================== 原有字段 ====================
    int port = 6001;
    boolean isHex = true;
    public Map<String, Socket> clients = new HashMap<>();
    public Map<String, String> Ats = new HashMap<>();
    public Map<String, String> Ats_Rx = new HashMap<>();

    public ServerThread serverThread = null;
    public SocketServerCallback serverCallback = null;

    // ==================== 新增字段：指令串行化支持 ====================
    // 每个子网关的互斥锁（基于IP地址）
    private final Map<String, Object> socketLocks = new HashMap<>();
    // 每个子网关的指令队列（基于IP地址）
    private final Map<String, LinkedBlockingQueue<CommandTask>> commandQueues = new HashMap<>();
    // 每个子网关当前正在执行的任务
    private final Map<String, CommandTask> currentTasks = new HashMap<>();

    public void StardServer(SocketServerCallback callback) {

        SubeiLogs.d(TAG, "服务开启准备");
        serverCallback = callback;

        if (serverThread == null) {
            start();
        } else {
            SubeiLogs.d(TAG, "服务已经开启");
        }

    }

    private class ServerThread implements Runnable {

        private ServerSocket server;
        private boolean isExit = false;

        ServerThread() throws IOException {
            server = new ServerSocket(port);
            SubeiLogs.w(TAG, "服务创建成功---" + SubeiCommon.GetLocalIPAddress() + "---" + port);
        }

        @Override
        public void run() {
            while (!isExit) {
                try {

                    if (server.isClosed()) {
                        SubeiLogs.e(TAG, "服务已经关闭---" + server.toString());
                    } else {

                        final Socket socket = server.accept();
                        if (socket != null) {

                            final String address = socket.getRemoteSocketAddress().toString();
                            SubeiLogs.w(TAG, "成功连接设备---" + address);

                            synchronized (this) {
                                clients.put(address, socket);
                                SubeiLogs.i(TAG, "【设备连接】当前连接设备数: " + clients.size());
                            }

                            new Thread(new Runnable() {
                                @Override
                                public void run() {
                                    try {

                                        InputStream inputStream = socket.getInputStream();
                                        byte[] bytes = new byte[1024];
                                        int len;

                                        while ((len = inputStream.read(bytes)) != -1) {

                                            String text = "";
                                            if (isHex) {
                                                byte[] bs = new byte[len];
                                                System.arraycopy(bytes, 0, bs, 0, len);
                                                text = SubeiByteUtil.byte2Hex(bs);
                                            } else {
                                                text = new String(bytes, 0, len);
                                            }

                                            //判断是否发送的指令
                                            if (Ats.containsKey(address)) {

                                                /////////////////////////////////////////////////////
                                                SubeiLogs.i(TAG, "【设备响应】收到设备响应: " + address + " -> " + text);

                                                // 完成当前任务的future
                                                CommandTask currentTask = currentTasks.get(address);
                                                if (currentTask != null) {
                                                    // 计算响应时间
                                                    if (currentTask.getSendTime() != null) {
                                                        long responseTime = System.currentTimeMillis() - currentTask.getSendTime();
                                                        SubeiLogs.i(TAG, "【响应时间】IP: " + address + ", 响应时间: " + responseTime + "ms");
                                                    }

                                                    // 完成future
                                                    currentTask.getFuture().complete(text);
                                                    currentTasks.remove(address);
                                                }

                                                // 传统方式兼容（保留Ats_Rx用于向后兼容）
                                                Ats_Rx.put(address, text);

                                                // 清理活跃任务标记
                                                Ats.remove(address);

                                                // 处理队列中的下一条指令
                                                processNextCommand(address);

                                            } else {

                                                /////////////////////////////////////////////////////

                                                SubeiLogs.w(TAG, "收到指令数据：" + text);

                                                String textTo = serverCallback.onReceive(address, text);
                                                if (textTo.equals("")) textTo = text;
                                                returnMessage(socket, textTo);

                                                SubeiLogs.w(TAG, "回复指令数据：" + textTo);
                                            }

                                        }

                                    } catch (IOException e) {
                                        SubeiLogs.e(TAG, "出现异常错误：" + e.getMessage());
                                        e.printStackTrace();
                                    }
                                }
                            }).start();

                        }

                    }


                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }

        private void stop() {
            isExit = false;
            if (server != null) {
                try {
                    server.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }

    }

    //////////////////////////////////////////////////////////////////

    public void sendMessage(String AtName, String AtText) {
        try {
            for (Socket socket : clients.values()) {
                sendMessage(socket, AtName, AtText);
            }
        } catch (Exception ex) {
        }
    }

    public String sendMessage(String ip, String AtName, String AtText) {
        Socket socket = GetSocket(ip);
        if (socket == null) {
            SubeiLogs.e(TAG, "【发送失败】未找到设备: " + ip + ", 当前连接设备数: " + clients.size());
            return "err:无连接";
        }

        // 检查socket连接状态
        boolean isConnected = socket.isConnected();
        boolean isClosed = socket.isClosed();
        SubeiLogs.i(TAG, "【设备状态】IP: " + ip + ", isConnected: " + isConnected + ", isClosed: " + isClosed);

        return sendMessage(socket, AtName, AtText);
    }

    public String sendMessage(Socket socket, String AtName, String AtText) {
        String ip = "";

        try {
            ip = socket.getRemoteSocketAddress().toString();
        } catch (Exception ex) {
            SubeiLogs.e(TAG, "【获取IP失败】" + ex.getMessage());
            return "err:获取IP失败";
        }

        SubeiLogs.w(TAG, "【指令请求】IP: " + ip + ", 指令: " + AtName + " -> " + AtText);

        // 获取或创建该IP的锁
        Object lock = getOrCreateLock(ip);

        synchronized (lock) {
            // 获取或创建该IP的指令队列
            LinkedBlockingQueue<CommandTask> queue = getOrCreateQueue(ip);

            // 检查队列长度限制
            int queueSize = queue.size();
            if (queueSize >= MAX_QUEUE_SIZE) {
                SubeiLogs.e(TAG, "【队列已满】IP: " + ip +
                            ", 队列长度: " + queueSize +
                            ", 拒绝新指令");
                return "err:指令队列已满，请稍后重试";
            }

            // 计算动态超时时间
            long timeoutMillis = calculateTimeout(queueSize);

            SubeiLogs.i(TAG, "【指令超时】IP: " + ip +
                        ", 队列长度: " + queueSize +
                        ", 超时时间: " + timeoutMillis + "ms");

            // 创建指令任务
            CommandTask task = new CommandTask(AtName, AtText, timeoutMillis);

            // 检查是否有活跃任务
            if (!Ats.containsKey(ip)) {
                // 没有活跃任务，直接发送
                sendCommandDirectly(socket, ip, task);
            } else {
                // 有活跃任务，加入队列
                queue.offer(task);
                SubeiLogs.i(TAG, "【指令排队】IP: " + ip +
                            ", 队列位置: " + (queueSize + 1) +
                            ", 预计等待: " + (queueSize * SINGLE_COMMAND_TIMEOUT) + "ms");
            }

            // 等待任务完成（使用动态超时时间）
            try {
                String result = task.getFuture().get(timeoutMillis, TimeUnit.MILLISECONDS);

                // 计算实际耗时
                long actualTime = System.currentTimeMillis() - task.getCreateTime();
                SubeiLogs.i(TAG, "【指令完成】IP: " + ip +
                            ", 实际耗时: " + actualTime + "ms" +
                            ", 超时限制: " + timeoutMillis + "ms" +
                            ", 结果: " + result);

                return result;

            } catch (TimeoutException e) {
                long actualTime = System.currentTimeMillis() - task.getCreateTime();
                SubeiLogs.e(TAG, "【指令超时】IP: " + ip +
                            ", 实际耗时: " + actualTime + "ms" +
                            ", 超时限制: " + timeoutMillis + "ms");

                // 超时后需要清理任务
                cleanupTimeoutTask(ip, task);

                return "err:回复超时";

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                SubeiLogs.e(TAG, "【线程中断】IP: " + ip);
                return "err:线程中断";

            } catch (ExecutionException e) {
                SubeiLogs.e(TAG, "【指令异常】IP: " + ip + ", 异常: " + e.getMessage());
                return "err:" + e.getMessage();
            }
        }
    }

    public void returnMessage(Socket socket, String AtText) {
        try {

            byte[] rx;
            if (isHex) {
                rx = SubeiByteUtil.hex2Byte(AtText);
            } else {
                rx = AtText.getBytes("utf-8");
            }

            OutputStream outputStream = socket.getOutputStream();
            outputStream.write(rx);
            outputStream.flush();

        } catch (Exception ex) {

        }
    }

    //////////////////////////////////////////////////////////////////

    public Socket GetSocket(String ip) {
        return clients.get(ip);
    }

    private void start() {
        try {
            new Thread(serverThread = new ServerThread()).start();
            SubeiLogs.d(TAG, "服务开启成功");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void close() {
        for (Socket socket : clients.values()) {
            try {
                socket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        serverThread.stop();
        serverThread = null;
        clients.clear();

        // 清理串行化相关资源
        socketLocks.clear();
        commandQueues.clear();
        currentTasks.clear();
    }

    // ==================== 指令串行化辅助方法 ====================

    /**
     * 获取或创建指定IP的锁对象
     */
    private synchronized Object getOrCreateLock(String ip) {
        return socketLocks.computeIfAbsent(ip, k -> new Object());
    }

    /**
     * 获取或创建指定IP的指令队列
     */
    private synchronized LinkedBlockingQueue<CommandTask> getOrCreateQueue(String ip) {
        return commandQueues.computeIfAbsent(ip, k -> new LinkedBlockingQueue<>());
    }

    /**
     * 根据队列长度计算动态超时时间
     * @param queueSize 当前队列中等待的指令数量
     * @return 超时时间（毫秒）
     */
    private long calculateTimeout(int queueSize) {
        // 公式：单指令超时 × (队列长度 + 1)
        // +1 是因为要包含当前指令自己的执行时间
        long timeout = SINGLE_COMMAND_TIMEOUT * (queueSize + 1);

        // 限制最大超时时间
        return Math.min(timeout, MAX_TOTAL_TIMEOUT);
    }

    /**
     * 直接发送指令（不经过队列）
     */
    private void sendCommandDirectly(Socket socket, String ip, CommandTask task) {
        try {
            // 标记为活跃任务
            Ats.put(ip, task.getAtName() + "," + task.getAtText());
            currentTasks.put(ip, task);
            Ats_Rx.remove(ip);

            // 记录实际发送时间
            task.setSendTime(System.currentTimeMillis());

            // 发送指令
            byte[] tx;
            if (isHex) {
                tx = SubeiByteUtil.hex2Byte(task.getAtText());
            } else {
                tx = task.getAtText().getBytes("utf-8");
            }

            new UtilSubeiTask("").doTask(new UtilSubeiTask.Task() {
                @Override
                public SubeiReturnMessage onTask() {
                    try {
                        OutputStream outputStream = socket.getOutputStream();
                        outputStream.write(tx);
                        outputStream.flush();
                    } catch (Exception ex) {
                        SubeiLogs.e(TAG, "【发送异常】发送指令失败: " + ex.getMessage());
                        task.getFuture().completeExceptionally(ex);
                    }
                    return null;
                }

                @Override
                public void onFinish(SubeiReturnMessage result) {
                }
            });

            SubeiLogs.i(TAG, "【指令发送】IP: " + ip + ", 指令: " + task.getAtName());

        } catch (Exception ex) {
            SubeiLogs.e(TAG, "【发送失败】IP: " + ip + ", 异常: " + ex.getMessage());
            task.getFuture().completeExceptionally(ex);
        }
    }

    /**
     * 处理队列中的下一条指令
     */
    private void processNextCommand(String ip) {
        Object lock = getOrCreateLock(ip);

        synchronized (lock) {
            LinkedBlockingQueue<CommandTask> queue = commandQueues.get(ip);
            if (queue == null || queue.isEmpty()) {
                return;
            }

            // 确保当前没有活跃任务
            if (!Ats.containsKey(ip)) {
                CommandTask nextTask = queue.poll();
                if (nextTask != null) {
                    SubeiLogs.i(TAG, "【处理队列】IP: " + ip + ", 剩余队列长度: " + queue.size());
                    Socket socket = GetSocket(ip);
                    if (socket != null) {
                        sendCommandDirectly(socket, ip, nextTask);
                    } else {
                        nextTask.getFuture().complete("err:无连接");
                    }
                }
            }
        }
    }

    /**
     * 清理超时的任务
     */
    private void cleanupTimeoutTask(String ip, CommandTask task) {
        synchronized (getOrCreateLock(ip)) {
            // 如果是当前活跃任务超时
            CommandTask currentTask = currentTasks.get(ip);
            if (currentTask == task) {
                // 清理当前任务
                Ats.remove(ip);
                Ats_Rx.remove(ip);
                currentTasks.remove(ip);

                SubeiLogs.w(TAG, "【清理超时】清理当前活跃任务，尝试处理下一条指令");

                // 尝试处理队列中的下一条指令
                processNextCommand(ip);
            } else {
                // 如果是队列中的任务超时，从队列中移除
                LinkedBlockingQueue<CommandTask> queue = commandQueues.get(ip);
                if (queue != null) {
                    boolean removed = queue.remove(task);
                    if (removed) {
                        SubeiLogs.w(TAG, "【清理超时】从队列中移除超时任务，剩余队列长度: " + queue.size());
                    }
                }
            }
        }
    }

    // ==================== 指令任务内部类 ====================

    /**
     * 指令任务封装类
     */
    private static class CommandTask {
        private final String atName;
        private final String atText;
        private final CompletableFuture<String> future;
        private final long timeoutMillis;
        private final long createTime;
        private Long sendTime;

        public CommandTask(String atName, String atText, long timeoutMillis) {
            this.atName = atName;
            this.atText = atText;
            this.future = new CompletableFuture<>();
            this.timeoutMillis = timeoutMillis;
            this.createTime = System.currentTimeMillis();
        }

        public String getAtName() {
            return atName;
        }

        public String getAtText() {
            return atText;
        }

        public CompletableFuture<String> getFuture() {
            return future;
        }

        public long getTimeoutMillis() {
            return timeoutMillis;
        }

        public long getCreateTime() {
            return createTime;
        }

        public Long getSendTime() {
            return sendTime;
        }

        public void setSendTime(Long sendTime) {
            this.sendTime = sendTime;
        }
    }

}