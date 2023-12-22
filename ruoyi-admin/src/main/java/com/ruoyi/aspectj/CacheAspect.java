package com.ruoyi.aspectj;

import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.basic.service.impl.AppendixSource;
import com.ruoyi.common.constant.CacheConstants;
import com.ruoyi.common.core.redis.RedisCache;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

@Aspect
@Component
public class CacheAspect {
    private static final Logger LOGGER = LoggerFactory.getLogger(CacheAspect.class);

    private static final int CACHE_TIME = 10;

    private static final TimeUnit CACHE_TIME_UNIT = TimeUnit.MINUTES;

    @Resource
    private RedisCache redisCache;


    @Pointcut("execution(* com.ruoyi.basic.service.impl.*ServiceImpl.select*List(*)) " +
            "|| execution(* com.ruoyi.purchase.service.impl.*ServiceImpl.select*List(*)) " +
            "|| execution(* com.ruoyi.store.service.impl.*ServiceImpl.select*List(*)) " +
            "|| execution(* com.ruoyi.transport.service.impl.*ServiceImpl.select*List(*)) " +
            "|| execution(* com.ruoyi.sell.service.impl.*ServiceImpl.select*List(*))")
    public void selectList() {
    }
    @Pointcut("execution(* com.ruoyi.basic.service.impl.*ServiceImpl.select*ById(java.lang.Long)) " +
            "|| execution(* com.ruoyi.purchase.service.impl.*ServiceImpl.select*ById(java.lang.Long)) " +
            "|| execution(* com.ruoyi.store.service.impl.*ServiceImpl.select*ById(java.lang.Long)) " +
            "|| execution(* com.ruoyi.transport.service.impl.*ServiceImpl.select*ById(java.lang.Long)) " +
            "|| execution(* com.ruoyi.sell.service.impl.*ServiceImpl.select*ById(java.lang.Long))")
    public void selectById() {
    }

    @Pointcut("execution(* com.ruoyi.basic.service.impl.*ServiceImpl.insert*(*)) " +
            "|| execution(* com.ruoyi.purchase.service.impl.*ServiceImpl.insert*(*)) " +
            "|| execution(* com.ruoyi.store.service.impl.*ServiceImpl.insert*(*)) " +
            "|| execution(* com.ruoyi.transport.service.impl.*ServiceImpl.insert*(*)) " +
            "|| execution(* com.ruoyi.sell.service.impl.*ServiceImpl.insert*(*))")
    public void insert() {
    }

    @Pointcut("execution(* com.ruoyi.basic.service.impl.*ServiceImpl.update*(*)) " +
            "|| execution(* com.ruoyi.purchase.service.impl.*ServiceImpl.update*(*)) " +
            "|| execution(* com.ruoyi.store.service.impl.*ServiceImpl.update*(*)) " +
            "|| execution(* com.ruoyi.transport.service.impl.*ServiceImpl.update*(*)) " +
            "|| execution(* com.ruoyi.sell.service.impl.*ServiceImpl.update*(*))")
    public void updateById() {
    }

    @Pointcut("execution(* com.ruoyi.basic.service.impl.*ServiceImpl.delete*ById(java.lang.Long)) " +
            "|| execution(* com.ruoyi.purchase.service.impl.*ServiceImpl.delete*ById(java.lang.Long)) " +
            "|| execution(* com.ruoyi.store.service.impl.*ServiceImpl.delete*ById(java.lang.Long)) " +
            "|| execution(* com.ruoyi.transport.service.impl.*ServiceImpl.delete*ById(java.lang.Long)) " +
            "|| execution(* com.ruoyi.sell.service.impl.*ServiceImpl.delete*ById(java.lang.Long))")
    public void deleteById() {
    }

    @Pointcut("execution(* com.ruoyi.basic.service.impl.*ServiceImpl.delete*ByIds(java.lang.Long[])) " +
            "|| execution(* com.ruoyi.purchase.service.impl.*ServiceImpl.delete*ByIds(java.lang.Long[])) " +
            "|| execution(* com.ruoyi.store.service.impl.*ServiceImpl.delete*ByIds(java.lang.Long[])) " +
            "|| execution(* com.ruoyi.transport.service.impl.*ServiceImpl.delete*ByIds(java.lang.Long[])) " +
            "|| execution(* com.ruoyi.sell.service.impl.*ServiceImpl.delete*ByIds(java.lang.Long[]))")
    public void deleteByIds() {
    }


    @Around(value = "selectList()")
    public Object aroundSelectList(ProceedingJoinPoint point) {
        Object object = point.getArgs()[0];
        MethodSignature signature = (MethodSignature) point.getSignature();
        String methodName = signature.getName();
        String cacheKey = CacheConstants.CACHE_LIST_DIR + String.format("list_%s_%s", methodName.replace("select","").replace("List",""), Objects.hashCode(JSONObject.toJSONString(object)));
        Object cacheObject = redisCache.getCacheObject(cacheKey);
        if (cacheObject != null) {
            return cacheObject;
        } else {
            Object result = null;
            try {
                result = point.proceed();
                redisCache.setCacheObject(cacheKey,result,CACHE_TIME, CACHE_TIME_UNIT);
            } catch (Throwable e) {
                LOGGER.error("select error",e);
            }
            return result;
        }
    }

    @Around(value = "selectById()")
    public Object aroundSelectById(ProceedingJoinPoint point) {
        long id = (long) point.getArgs()[0];
        MethodSignature signature = (MethodSignature) point.getSignature();
        String methodName = signature.getName();
        String cacheKey = CacheConstants.CACHE_DIR + String.format("%s_%s", methodName.replace("select","").replace("ById",""), id);
        Object cacheObject = redisCache.getCacheObject(cacheKey);
        if (cacheObject != null) {
            return cacheObject;
        } else {
            Object result = null;
            try {
                result = point.proceed();
                redisCache.setCacheObject(cacheKey,result,CACHE_TIME, CACHE_TIME_UNIT);
            } catch (Throwable e) {
                LOGGER.error("select error",e);
            }
            return result;
        }
    }

    @Around(value = "insert()")
    public Object aroundInsert(ProceedingJoinPoint point) {
        MethodSignature signature = (MethodSignature) point.getSignature();
        String methodName = signature.getName();
        String dataName = methodName.replace("insert", "");
        Object result = null;
        try {
            result = point.proceed();
            deleteTableCache(dataName);
        } catch (Throwable e) {
            LOGGER.error("update error",e);
        }
        return result;
    }

    @Around(value = "updateById()")
    public Object aroundUpdate(ProceedingJoinPoint point) {
        AppendixSource updateInfo = (AppendixSource) point.getArgs()[0];
        MethodSignature signature = (MethodSignature) point.getSignature();
        String methodName = signature.getName();
        String dataName = methodName.replace("update", "");
        String cacheKey = CacheConstants.CACHE_DIR + String.format("%s_%s", dataName, updateInfo.getId());
        Object result = null;
        try {
            result = point.proceed();
            deleteTableCache(dataName);
            redisCache.deleteObject(cacheKey);
        } catch (Throwable e) {
            LOGGER.error("update error",e);
        }
        return result;
    }

    @Around(value = "deleteById()")
    public Object aroundDeleteById(ProceedingJoinPoint point) {
        Long id = (Long) point.getArgs()[0];
        MethodSignature signature = (MethodSignature) point.getSignature();
        String methodName = signature.getName();
        String dataName = methodName.replace("delete", "").replace("ById", "");
        String cacheKey = CacheConstants.CACHE_DIR + String.format("%s_%s", dataName, id);
        Object result = null;
        try {
            result = point.proceed();
            deleteTableCache(dataName);
            redisCache.deleteObject(cacheKey);
        } catch (Throwable e) {
            LOGGER.error("select error",e);
        }
        return result;
    }
    @Around(value = "deleteByIds()")
    public Object aroundDeleteByIds(ProceedingJoinPoint point) {
        Long[] ids = (Long[]) point.getArgs()[0];
        MethodSignature signature = (MethodSignature) point.getSignature();
        String methodName = signature.getName();
        String dataName = methodName.replace("delete", "").replace("ByIds", "");
        Object result = null;
        try {
            result = point.proceed();
            deleteTableCache(dataName);
            for (long id : ids) {
                String cacheKey = CacheConstants.CACHE_DIR + String.format("%s_%s", dataName, id);
                redisCache.deleteObject(cacheKey);
            }
        } catch (Throwable e) {
            LOGGER.error("select error",e);
        }
        return result;
    }


    public void deleteTableCache(String dataName) {
        Collection<String> keys = redisCache.keys(CacheConstants.CACHE_LIST_DIR + String.format("list_%s_*", dataName));
        if (keys == null) {
            return;
        }
        keys.forEach(key -> {
            redisCache.deleteObject(key);
        });
    }
}
