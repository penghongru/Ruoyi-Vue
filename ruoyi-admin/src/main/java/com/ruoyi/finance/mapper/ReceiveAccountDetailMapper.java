package com.ruoyi.finance.mapper;

import java.util.Date;
import java.util.List;
import com.ruoyi.finance.domain.ReceiveAccountDetail;
import org.apache.ibatis.annotations.Param;

/**
 * 账户明细Mapper接口
 * 
 * @author hongru
 * @date 2023-12-18
 */
public interface ReceiveAccountDetailMapper {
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
     * @param receiveAccountDetail 账户明细
     * @return 账户明细集合
     */
     List<ReceiveAccountDetail> selectReceiveAccountDetailList(ReceiveAccountDetail receiveAccountDetail);

    /**
     * 查询账户明细列表
     *
     * @param  ids
     * @return 账户明细集合
     */
     List<ReceiveAccountDetail> selectReceiveAccountDetailListByIds(Long[] ids);

    /**
     * 新增账户明细
     * 
     * @param receiveAccountDetail 账户明细
     * @return 结果
     */
     int insertReceiveAccountDetail(ReceiveAccountDetail receiveAccountDetail);

    /**
     * 修改账户明细
     * 
     * @param receiveAccountDetail 账户明细
     * @return 结果
     */
     int updateReceiveAccountDetail(ReceiveAccountDetail receiveAccountDetail);

    /**
     * 删除账户明细
     * 
     * @param id 账户明细主键
     * @return 结果
     */
     int deleteReceiveAccountDetailById(Long id);

    /**
     * 批量删除账户明细
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deleteReceiveAccountDetailByIds(Long[] ids);

    List<ReceiveAccountDetail> selectReceiveAccountDetailBetween(@Param("startDate") Date startDate, @Param("endDate") Date endDate);
}
