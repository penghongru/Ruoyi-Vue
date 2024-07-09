package com.ruoyi.storage.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;

import java.util.ArrayList;

import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.storage.domain.ReturnedDetail;
import com.ruoyi.storage.mapper.ReturnedMapper;
import com.ruoyi.storage.domain.Returned;
import com.ruoyi.storage.service.IReturnedService;

import javax.annotation.Resource;

import org.springframework.transaction.annotation.Transactional;

/**
 * 退货Service业务层处理
 *
 * @author hongru
 * @date 2024-07-10
 */
@Service
public class ReturnedServiceImpl implements IReturnedService {
    @Resource
    private ReturnedMapper returnedMapper;

    /**
     * 查询退货
     *
     * @param id 退货主键
     * @return 退货
     */
    @Override
    public Returned selectReturnedById(Long id) {
        return returnedMapper.selectReturnedById(id);
    }

    /**
     * 查询退货列表
     *
     * @param returned 退货
     * @return 退货
     */
    @Override
    public List<Returned> selectReturnedList(Returned returned) {
        return returnedMapper.selectReturnedList(returned);
    }

    /**
     * 新增退货
     *
     * @param returned 退货
     * @return 结果
     */
    @Transactional
    @Override
    public int insertReturned(Returned returned) {
        int rows = returnedMapper.insertReturned(returned);
        insertReturnedDetail(returned);
        return rows;
    }

    @Transactional
    @Override
    public int insertReturnedBatch(List<Returned> returnedList) {
        return StreamUtil.of(returnedList)
                .mapToInt(this::insertReturned)
                .sum();
    }

    /**
     * 修改退货
     *
     * @param returned 退货
     * @return 结果
     */
    @Transactional
    @Override
    public int updateReturned(Returned returned) {
        returnedMapper.deleteReturnedDetailByReturnedId(returned.getId());
        insertReturnedDetail(returned);
        return returnedMapper.updateReturned(returned);
    }

    @Transactional
    @Override
    public int updateReturnedBatch(List<Returned> returnedList) {
        return StreamUtil.of(returnedList)
                .mapToInt(this::updateReturned)
                .sum();
    }

    /**
     * 批量删除退货
     *
     * @param ids 需要删除的退货主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteReturnedByIds(Long[] ids) {
        returnedMapper.deleteReturnedDetailByReturnedIds(ids);
        return returnedMapper.deleteReturnedByIds(ids);
    }

    /**
     * 删除退货信息
     *
     * @param id 退货主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteReturnedById(Long id) {
        returnedMapper.deleteReturnedDetailByReturnedId(id);
        return returnedMapper.deleteReturnedById(id);
    }

    /**
     * 新增退货详情信息
     *
     * @param returned 退货对象
     */
    public void insertReturnedDetail(Returned returned) {
        List<ReturnedDetail> returnedDetailList = returned.getReturnedDetailList();
        Long id = returned.getId();
        if (StringUtils.isNotNull(returnedDetailList)) {
            List<ReturnedDetail> list = new ArrayList<ReturnedDetail>();
            for (ReturnedDetail returnedDetail : returnedDetailList) {
                returnedDetail.setReturnedId(id);
                list.add(returnedDetail);
            }
            if (!list.isEmpty()) {
                returnedMapper.batchReturnedDetail(list);
            }
        }
    }
}
