package com.ruoyi.finance.service;

import java.util.Date;
import java.util.List;
import com.ruoyi.finance.domain.ReceiveAccountDetail;
import com.ruoyi.finance.domain.ReceiveAccountDetailWrapper;

/**
 * 账户明细Service接口
 * 
 * @author hongru
 * @date 2023-12-18
 */
public interface IReceiveAccountDetailService {
    ReceiveAccountDetailWrapper wrapper(ReceiveAccountDetail receiveAccountDetail);

    /**
     * 查询账户明细
     * 
     * @param id 账户明细主键
     * @return 账户明细
     */
     ReceiveAccountDetail selectReceiveAccountDetailById(Long id);

    /**
     * 查询账户明细列表
     *
     * @param  ids
     * @return 账户明细集合
     */
    List<ReceiveAccountDetail> selectReceiveAccountDetailListByIds(Long[] ids);

    /**
     * 查询账户明细列表
     * 
     * @param receiveAccountDetail 账户明细
     * @return 账户明细集合
     */
     List<ReceiveAccountDetail> selectReceiveAccountDetailList(ReceiveAccountDetail receiveAccountDetail);

    /**
     * 新增账户明细
     * 
     * @param receiveAccountDetail 账户明细
     * @return 结果
     */
     ReceiveAccountDetail insertReceiveAccountDetail(ReceiveAccountDetail receiveAccountDetail);

    /**
     * 修改账户明细
     * 
     * @param receiveAccountDetail 账户明细
     * @return 结果
     */
     ReceiveAccountDetail updateReceiveAccountDetail(ReceiveAccountDetail receiveAccountDetail);

    /**
     * 批量删除账户明细
     * 
     * @param ids 需要删除的账户明细主键集合
     * @return 结果
     */
     int deleteReceiveAccountDetailByIds(Long[] ids);

    /**
     * 删除账户明细信息
     * 
     * @param id 账户明细主键
     * @return 结果
     */
     int deleteReceiveAccountDetailById(Long id);

    List<ReceiveAccountDetail> selectReceiveAccountDetailBetween(Date startDate, Date endDate);
}
