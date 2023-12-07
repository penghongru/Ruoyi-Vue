package com.ruoyi.basic.service;

import java.util.List;
import com.ruoyi.basic.domain.Appendix;
import com.ruoyi.basic.service.impl.AppendixSource;
import com.ruoyi.basic.service.impl.AppendixWrapper;

/**
 * 附件Service接口
 * 
 * @author hongru
 * @date 2023-12-06
 */
public interface IAppendixService {
    <T extends AppendixWrapper> T wrapper(AppendixSource source, T wrapper);

    void insertAppendixList(AppendixWrapper wrapper);

    void deleteAppendixList(AppendixWrapper wrapper);

    void updateAppendixList(AppendixWrapper wrapper);

    /**
     * 查询附件
     * 
     * @param id 附件主键
     * @return 附件
     */
     Appendix selectAppendixById(Long id);

    /**
     * 查询附件列表
     * 
     * @param appendix 附件
     * @return 附件集合
     */
     List<Appendix> selectAppendixList(Appendix appendix);

    /**
     * 新增附件
     * 
     * @param appendix 附件
     * @return 结果
     */
     int insertAppendix(Appendix appendix);

    /**
     * 修改附件
     * 
     * @param appendix 附件
     * @return 结果
     */
     int updateAppendix(Appendix appendix);

    /**
     * 批量删除附件
     * 
     * @param ids 需要删除的附件主键集合
     * @return 结果
     */
     int deleteAppendixByIds(Long[] ids);

    /**
     * 删除附件信息
     * 
     * @param id 附件主键
     * @return 结果
     */
     int deleteAppendixById(Long id);
}
