package com.ruoyi.transport.service;

import java.util.List;
import com.ruoyi.transport.domain.PackageException;
import com.ruoyi.transport.domain.PackageExceptionWrapper;

/**
 * 集装箱异常Service接口
 * 
 * @author hongru
 * @date 2023-12-13
 */
public interface IPackageExceptionService {
    PackageExceptionWrapper wrapper(PackageException storeOutboundDetail);

    /**
     * 查询集装箱异常
     * 
     * @param id 集装箱异常主键
     * @return 集装箱异常
     */
     PackageException selectPackageExceptionById(Long id);

    /**
     * 查询集装箱异常列表
     *
     * @param  ids
     * @return 集装箱异常集合
     */
    List<PackageException> selectPackageExceptionListByIds(Long[] ids);

    /**
     * 查询集装箱异常列表
     * 
     * @param packageException 集装箱异常
     * @return 集装箱异常集合
     */
     List<PackageException> selectPackageExceptionList(PackageException packageException);

    /**
     * 新增集装箱异常
     * 
     * @param packageException 集装箱异常
     * @return 结果
     */
     PackageException insertPackageException(PackageException packageException);

    /**
     * 修改集装箱异常
     * 
     * @param packageException 集装箱异常
     * @return 结果
     */
     PackageException updatePackageException(PackageException packageException);

    /**
     * 批量删除集装箱异常
     * 
     * @param ids 需要删除的集装箱异常主键集合
     * @return 结果
     */
     int deletePackageExceptionByIds(Long[] ids);

    /**
     * 删除集装箱异常信息
     * 
     * @param id 集装箱异常主键
     * @return 结果
     */
     int deletePackageExceptionById(Long id);
}
