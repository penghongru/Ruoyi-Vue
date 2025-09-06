package com.ruoyi.business.after.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.after.mapper.BsFaultBillMapper;
import com.ruoyi.business.after.domain.BsFaultBill;
import com.ruoyi.business.after.service.IBsFaultBillService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 故障管理Service业务层处理
 *
 * @author hongru
 * @date 2025-02-19
 */
@Service
public class BsFaultBillServiceImpl implements IBsFaultBillService {
    @Resource
    private BsFaultBillMapper bsFaultBillMapper;

    /**
     * 查询故障管理
     *
     * @param id 故障管理主键
     * @return 故障管理
     */
    @Override
    public BsFaultBill selectBsFaultBillById(Long id) {
        return bsFaultBillMapper.selectBsFaultBillById(id);
    }

    /**
     * 查询故障管理列表
     *
     * @param bsFaultBill 故障管理
     * @return 故障管理
     */
    @Override
    public List<BsFaultBill> selectBsFaultBillList(BsFaultBill bsFaultBill) {
        return bsFaultBillMapper.selectBsFaultBillList(bsFaultBill);
    }

    /**
     * 新增故障管理
     *
     * @param bsFaultBill 故障管理
     * @return 结果
     */
    @Override
    public int insertBsFaultBill(BsFaultBill bsFaultBill) {
        return bsFaultBillMapper.insertBsFaultBill(bsFaultBill);
    }

    @Transactional
    @Override
    public int insertBsFaultBillBatch(List<BsFaultBill> bsFaultBillList) {
        return StreamUtil.of(bsFaultBillList)
                .mapToInt(this::insertBsFaultBill)
                .sum();
    }

    /**
     * 修改故障管理
     *
     * @param bsFaultBill 故障管理
     * @return 结果
     */
    @Override
    public int updateBsFaultBill(BsFaultBill bsFaultBill) {
        return bsFaultBillMapper.updateBsFaultBill(bsFaultBill);
    }

    @Transactional
    @Override
    public int updateBsFaultBillBatch(List<BsFaultBill> bsFaultBillList) {
        return StreamUtil.of(bsFaultBillList)
                .mapToInt(this::updateBsFaultBill)
                .sum();
    }

    /**
     * 批量删除故障管理
     *
     * @param ids 需要删除的故障管理主键
     * @return 结果
     */
    @Override
    public int deleteBsFaultBillByIds(Long[] ids) {
        return bsFaultBillMapper.deleteBsFaultBillByIds(ids);
    }

    /**
     * 删除故障管理信息
     *
     * @param id 故障管理主键
     * @return 结果
     */
    @Override
    public int deleteBsFaultBillById(Long id) {
        return bsFaultBillMapper.deleteBsFaultBillById(id);
    }

    /**
     * 查询设备的进行中故障管理单
     *
     * @param deviceId 设备ID
     * @param status 故障状态（进行中）
     * @return 故障管理单列表
     */
    @Override
    public List<BsFaultBill> selectActiveFaultBillsByDeviceId(Long deviceId, String status) {
        return bsFaultBillMapper.selectActiveFaultBillsByDeviceId(deviceId, status);
    }

    /**
     * 根据设备ID和描述查询进行中的故障管理单
     *
     * @param deviceId 设备ID
     * @param description 故障描述（包含属性信息）
     * @param status 故障状态（进行中）
     * @return 故障管理单
     */
    @Override
    public BsFaultBill selectActiveFaultBillByDeviceAndDesc(Long deviceId, String description, String status) {
        return bsFaultBillMapper.selectActiveFaultBillByDeviceAndDesc(deviceId, description, status);
    }
}
