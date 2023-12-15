package com.ruoyi.aspectj;

import com.alibaba.druid.support.json.JSONUtils;
import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.basic.service.impl.AppendixSource;
import com.ruoyi.common.core.redis.RedisCache;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.concurrent.TimeUnit;

@Aspect
@Component
public class CacheAspect {
    private static final Logger LOGGER = LoggerFactory.getLogger(CacheAspect.class);

    @Resource
    private RedisCache redisCache;


    @Pointcut("execution(* com.ruoyi.basic.service.impl.*ServiceImpl.select*ById(java.lang.Long)) " +
            "|| execution(* com.ruoyi.purchase.service.impl.*ServiceImpl.select*ById(java.lang.Long)) " +
            "|| execution(* com.ruoyi.store.service.impl.*ServiceImpl.select*ById(java.lang.Long)) " +
            "|| execution(* com.ruoyi.transport.service.impl.*ServiceImpl.select*ById(java.lang.Long)) " +
            "|| execution(* com.ruoyi.sell.service.impl.*ServiceImpl.select*ById(java.lang.Long))")
    public void selectById() {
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


    @Around(value = "selectById()")
    public Object aroundSelectById(ProceedingJoinPoint point) {
        long id = (long) point.getArgs()[0];
        MethodSignature signature = (MethodSignature) point.getSignature();
        String methodName = signature.getName();
        String cacheKey = String.format("%s_%s", methodName.replace("select","").replace("ById",""), id);
        Object cacheObject = redisCache.getCacheObject(cacheKey);
        if (cacheObject != null) {
            return cacheObject;
        } else {
            Object result = null;
            try {
                result = point.proceed();
                redisCache.setCacheObject(cacheKey,result,3, TimeUnit.MINUTES);
            } catch (Throwable e) {
                LOGGER.error("select error",e);
            }
            return result;
        }
    }

    @Around(value = "updateById()")
    public Object aroundUpdateById(ProceedingJoinPoint point) {
        AppendixSource updateInfo = (AppendixSource) point.getArgs()[0];
        MethodSignature signature = (MethodSignature) point.getSignature();
        String methodName = signature.getName();
        String cacheKey = String.format("%s_%s", methodName.replace("update","").replace("ById",""), updateInfo.getId());
        Object result = null;
        try {
            result = point.proceed();
            redisCache.setCacheObject(cacheKey,result);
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
        String cacheKey = String.format("%s_%s", methodName.replace("delete","").replace("ById",""), id);
        Object result = null;
        try {
            result = point.proceed();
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
        Object result = null;
        try {
            result = point.proceed();
            for (long id : ids) {
                String cacheKey = String.format("%s_%s", methodName.replace("delete","").replace("ById",""), id);
                redisCache.deleteObject(cacheKey);
            }
        } catch (Throwable e) {
            LOGGER.error("select error",e);
        }
        return result;
    }


}
