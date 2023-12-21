package com.ruoyi.transport.service.impl;

import java.util.List;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.transport.domain.PackageExceptionWrapper;
import com.ruoyi.transport.service.IContainerService;
import com.ruoyi.transport.service.IShipPackageService;
import org.springframework.stereotype.Service;
import com.ruoyi.transport.mapper.PackageExceptionMapper;
import com.ruoyi.transport.domain.PackageException;
import com.ruoyi.transport.service.IPackageExceptionService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 集装箱异常Service业务层处理
 *
 * @author hongru
 * @date 2023-12-13
 */
@Service
public class PackageExceptionServiceImpl implements IPackageExceptionService {
    @Resource
    private PackageExceptionMapper packageExceptionMapper;

    @Resource
    private IContainerService containerService;

    @Override
    public PackageExceptionWrapper wrapper(PackageException storeOutboundDetail) {
        PackageExceptionWrapper wrapper = new PackageExceptionWrapper();
        wrapper.copySource(storeOutboundDetail);
        wrapper.setShipPackageInfo(containerService.wrapper(containerService.selectContainerById(wrapper.getPackageId())));
        return wrapper;
    }

    /**
     * 查询集装箱异常
     *
     * @param id 集装箱异常主键
     * @return 集装箱异常
     */
    @Override
    public PackageException selectPackageExceptionById(Long id) {
        return packageExceptionMapper.selectPackageExceptionById(id);
    }

    /**
     * 查询集装箱异常列表
     *
     * @param packageException 集装箱异常
     * @return 集装箱异常
     */
    @Override
    public List<PackageException> selectPackageExceptionList(PackageException packageException) {
        return packageExceptionMapper.selectPackageExceptionList(packageException);
    }


    /**
     * 查询集装箱异常列表
     *
     * @param ids
     * @return 集装箱异常集合
     */
    @Override
    public List<PackageException> selectPackageExceptionListByIds(Long[] ids) {
        return packageExceptionMapper.selectPackageExceptionListByIds(ids);
    }

    /**
     * 新增集装箱异常
     *
     * @param packageException 集装箱异常
     * @return 结果
     */
    @Override
    public PackageException insertPackageException(PackageException packageException) {
        packageException.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        packageException.setCreateTime(DateUtils.getNowDate());
        packageException.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        packageException.setUpdateTime(DateUtils.getNowDate());
        packageExceptionMapper.insertPackageException(packageException);
        return packageException;
    }

    /**
     * 修改集装箱异常
     *
     * @param packageException 集装箱异常
     * @return 结果
     */
    @Override
    public PackageException updatePackageException(PackageException packageException) {
        packageException.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        packageException.setUpdateTime(DateUtils.getNowDate());
        packageExceptionMapper.updatePackageException(packageException);
        return packageException;
    }

    /**
     * 批量删除集装箱异常
     *
     * @param ids 需要删除的集装箱异常主键
     * @return 结果
     */
    @Override
    public int deletePackageExceptionByIds(Long[] ids) {
        return packageExceptionMapper.deletePackageExceptionByIds(ids);
    }

    /**
     * 删除集装箱异常信息
     *
     * @param id 集装箱异常主键
     * @return 结果
     */
    @Override
    public int deletePackageExceptionById(Long id) {
        return packageExceptionMapper.deletePackageExceptionById(id);
    }
}
