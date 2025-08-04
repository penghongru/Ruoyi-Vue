package com.ruoyi.statistic.service;

import com.ruoyi.statistic.domain.DataAnalysisRequest;
import com.ruoyi.statistic.domain.DataAnalysisResult;

/**
 * 数据分析服务接口
 * 
 * @author system
 * @date 2025-01-20
 */
public interface DataAnalysisService {
    
    /**
     * 执行数据分析
     * 
     * @param request 分析请求
     * @return 分析结果
     */
    DataAnalysisResult analyzeData(DataAnalysisRequest request);
    
    /**
     * 清除缓存
     * 
     * @param deptId 部门ID
     */
    void clearCache(Long deptId);
    
    /**
     * 获取缓存统计信息
     * 
     * @param deptId 部门ID
     * @return 缓存统计
     */
    Object getCacheStats(Long deptId);
}
