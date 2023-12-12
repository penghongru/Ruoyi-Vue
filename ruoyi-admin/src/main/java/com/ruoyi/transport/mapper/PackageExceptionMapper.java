package com.ruoyi.transport.mapper;

import java.util.List;
import com.ruoyi.transport.domain.PackageException;

/**
 * 集装箱异常Mapper接口
 * 
 * @author hongru
 * @date 2023-12-13
 */
public interface PackageExceptionMapper {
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
     * @param packageException 集装箱异常
     * @return 集装箱异常集合
     */
     List<PackageException> selectPackageExceptionList(PackageException packageException);

    /**
     * 查询集装箱异常列表
     *
     * @param  ids
     * @return 集装箱异常集合
     */
     List<PackageException> selectPackageExceptionListByIds(Long[] ids);

    /**
     * 新增集装箱异常
     * 
     * @param packageException 集装箱异常
     * @return 结果
     */
     int insertPackageException(PackageException packageException);

    /**
     * 修改集装箱异常
     * 
     * @param packageException 集装箱异常
     * @return 结果
     */
     int updatePackageException(PackageException packageException);

    /**
     * 删除集装箱异常
     * 
     * @param id 集装箱异常主键
     * @return 结果
     */
     int deletePackageExceptionById(Long id);

    /**
     * 批量删除集装箱异常
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deletePackageExceptionByIds(Long[] ids);
}
