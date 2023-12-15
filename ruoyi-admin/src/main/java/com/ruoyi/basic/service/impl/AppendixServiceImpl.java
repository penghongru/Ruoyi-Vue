package com.ruoyi.basic.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.ruoyi.basic.domain.RelCompanyAppendix;
import com.ruoyi.basic.mapper.RelCompanyAppendixMapper;
import com.ruoyi.common.utils.DateUtils;
import org.apache.poi.xdgf.usermodel.section.geometry.RelEllipticalArcTo;
import org.springframework.stereotype.Service;
import com.ruoyi.basic.mapper.AppendixMapper;
import com.ruoyi.basic.domain.Appendix;
import com.ruoyi.basic.service.IAppendixService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 附件Service业务层处理
 *
 * @author hongru
 * @date 2023-12-06
 */
@Service
public class AppendixServiceImpl implements IAppendixService {
    @Resource
    private AppendixMapper appendixMapper;
    @Resource
    private RelCompanyAppendixMapper relCompanyAppendixMapper;

    private List<String> imgTypeList = Stream.of("png", "jpg", "jpeg")
            .collect(Collectors.toList());

    private List<String> fileTypeList = Stream.of("doc", "xls", "xlsx", "ppt", "txt", "pdf")
            .collect(Collectors.toList());

    @Override
    public <T extends AppendixWrapper> T wrapper(AppendixSource source, T wrapper) {
        if (source == null) {
            return wrapper;
        }
        wrapper.copySource(source);
        RelCompanyAppendix relQuery = new RelCompanyAppendix();
        relQuery.setCompanyId(source.getId());
        List<RelCompanyAppendix> relCompanyAppendices = relCompanyAppendixMapper.selectRelCompanyAppendixList(relQuery);
        wrapper.setImgList(new ArrayList<>());
        wrapper.setFileList(new ArrayList<>());
        for (RelCompanyAppendix rel : relCompanyAppendices) {
            Appendix appendix = appendixMapper.selectAppendixById(rel.getAppendixId());
            if (imgTypeList.contains(appendix.getType())) {
                wrapper.getImgList().add(appendix);
            } else if (fileTypeList.contains(appendix.getType())) {
                wrapper.getFileList().add(appendix);
            }
        }
        return wrapper;
    }


    @Override
    public void insertAppendixList(AppendixWrapper wrapper) {
        if (wrapper.getImgList() != null) {
            for (Appendix appendix : wrapper.getImgList()) {
                setInsertInfo(appendix);
                appendixMapper.insertAppendix(appendix);
                relCompanyAppendixMapper.insertRelCompanyAppendix(new RelCompanyAppendix(wrapper.getId(), appendix.getId()));
            }
        }
        if (wrapper.getFileList() != null) {
            for (Appendix appendix : wrapper.getFileList()) {
                setInsertInfo(appendix);
                appendixMapper.insertAppendix(appendix);
                relCompanyAppendixMapper.insertRelCompanyAppendix(new RelCompanyAppendix(wrapper.getId(), appendix.getId()));
            }
        }
    }

    private void setInsertInfo(Appendix appendix) {
        appendix.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        appendix.setCreateTime(DateUtils.getNowDate());
        appendix.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        appendix.setUpdateTime(DateUtils.getNowDate());
    }

    @Override
    public void deleteAppendixList(AppendixWrapper wrapper) {
        if (wrapper.getImgList() != null) {
            for (Appendix appendix : wrapper.getImgList()) {
                appendixMapper.deleteAppendixById(appendix.getId());
                relCompanyAppendixMapper.deleteRelCompanyAppendixByCompanyId(wrapper.getId());
            }
        }
        if (wrapper.getFileList() != null) {
            for (Appendix appendix : wrapper.getFileList()) {
                appendixMapper.insertAppendix(appendix);
                relCompanyAppendixMapper.deleteRelCompanyAppendixByCompanyId(wrapper.getId());
            }
        }
    }

    @Override
    public void updateAppendixList(AppendixWrapper wrapper) {
        deleteAppendixList(wrapper);
        insertAppendixList(wrapper);
    }

    /**
     * 查询附件
     *
     * @param id 附件主键
     * @return 附件
     */
    @Override
    public Appendix selectAppendixById(Long id) {
        return appendixMapper.selectAppendixById(id);
    }

    /**
     * 查询附件列表
     *
     * @param appendix 附件
     * @return 附件
     */
    @Override
    public List<Appendix> selectAppendixList(Appendix appendix) {
        return appendixMapper.selectAppendixList(appendix);
    }

    /**
     * 新增附件
     *
     * @param appendix 附件
     * @return 结果
     */
    @Override
    public int insertAppendix(Appendix appendix) {
        appendix.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        appendix.setCreateTime(DateUtils.getNowDate());
        appendix.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        appendix.setUpdateTime(DateUtils.getNowDate());
        return appendixMapper.insertAppendix(appendix);
    }

    /**
     * 修改附件
     *
     * @param appendix 附件
     * @return 结果
     */
    @Override
    public int updateAppendix(Appendix appendix) {
        appendix.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        appendix.setUpdateTime(DateUtils.getNowDate());
        return appendixMapper.updateAppendix(appendix);
    }

    /**
     * 批量删除附件
     *
     * @param ids 需要删除的附件主键
     * @return 结果
     */
    @Override
    public int deleteAppendixByIds(Long[] ids) {
        return appendixMapper.deleteAppendixByIds(ids);
    }

    /**
     * 删除附件信息
     *
     * @param id 附件主键
     * @return 结果
     */
    @Override
    public int deleteAppendixById(Long id) {
        return appendixMapper.deleteAppendixById(id);
    }
}
