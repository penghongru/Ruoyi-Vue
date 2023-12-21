package com.ruoyi.transport.service.impl;

import java.util.List;
import java.util.Objects;

import com.ruoyi.basic.service.IAppendixService;
import com.ruoyi.basic.service.IPortService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.transport.domain.ShipCompanyWrapper;
import org.springframework.stereotype.Service;
import com.ruoyi.transport.mapper.ShipCompanyMapper;
import com.ruoyi.transport.domain.ShipCompany;
import com.ruoyi.transport.service.IShipCompanyService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 船务公司Service业务层处理
 *
 * @author hongru
 * @date 2023-12-07
 */
@Service
public class ShipCompanyServiceImpl implements IShipCompanyService {
    @Resource
    private ShipCompanyMapper shipCompanyMapper;

    @Resource
    private IAppendixService appendixService;

    @Resource
    private ISysUserService sysUserService;

    @Resource
    private IPortService portService;

    @Override
    public ShipCompanyWrapper wrapper(ShipCompany shipCompany) {
        ShipCompanyWrapper wrapper = appendixService.wrapper(shipCompany, new ShipCompanyWrapper());
        if (Objects.nonNull(wrapper.getPrincipal())) {
            wrapper.setPrincipalInfo(sysUserService.selectUserById(wrapper.getPrincipal()));
        }
        if (Objects.nonNull(wrapper.getPort())) {
            wrapper.setPortInfo(portService.wrapper(portService.selectPortById(wrapper.getPort())));
        }
        return wrapper;
    }

    /**
     * 查询船务公司
     *
     * @param id 船务公司主键
     * @return 船务公司
     */
    @Override
    public ShipCompany selectShipCompanyById(Long id) {
        return shipCompanyMapper.selectShipCompanyById(id);
    }

    /**
     * 查询船务公司列表
     *
     * @param shipCompany 船务公司
     * @return 船务公司
     */
    @Override
    public List<ShipCompany> selectShipCompanyList(ShipCompany shipCompany) {
        return shipCompanyMapper.selectShipCompanyList(shipCompany);
    }

    /**
     * 新增船务公司
     *
     * @param shipCompany 船务公司
     * @return 结果
     */
    @Override
    public ShipCompanyWrapper insertShipCompany(ShipCompanyWrapper shipCompany) {
        shipCompany.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        shipCompany.setCreateTime(DateUtils.getNowDate());
        shipCompany.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        shipCompany.setUpdateTime(DateUtils.getNowDate());
        shipCompanyMapper.insertShipCompany(shipCompany);
        appendixService.insertAppendixList(shipCompany);
        return shipCompany;
    }

    /**
     * 修改船务公司
     *
     * @param shipCompany 船务公司
     * @return 结果
     */
    @Override
    public ShipCompanyWrapper updateShipCompany(ShipCompanyWrapper shipCompany) {
        shipCompany.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        shipCompany.setUpdateTime(DateUtils.getNowDate());
        shipCompanyMapper.updateShipCompany(shipCompany);
        appendixService.updateAppendixList(shipCompany);
        return shipCompany;
    }

    /**
     * 批量删除船务公司
     *
     * @param ids 需要删除的船务公司主键
     * @return 结果
     */
    @Override
    public int deleteShipCompanyByIds(Long[] ids) {
        for (Long id : ids) {
            appendixService.deleteAppendixList(wrapper(selectShipCompanyById(id)));
        }
        return shipCompanyMapper.deleteShipCompanyByIds(ids);
    }

    /**
     * 删除船务公司信息
     *
     * @param id 船务公司主键
     * @return 结果
     */
    @Override
    public int deleteShipCompanyById(Long id) {
        appendixService.deleteAppendixList(wrapper(selectShipCompanyById(id)));
        return shipCompanyMapper.deleteShipCompanyById(id);
    }
}
