package com.ruoyi.transport.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.transport.mapper.LandTransportMapper;
import com.ruoyi.transport.domain.LandTransport;
import com.ruoyi.transport.service.ILandTransportService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 陆路运输Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-13
 */
@Service
public class LandTransportServiceImpl implements ILandTransportService {
    @Resource
    private LandTransportMapper landTransportMapper;

    /**
     * 查询陆路运输
     * 
     * @param id 陆路运输主键
     * @return 陆路运输
     */
    @Override
    public LandTransport selectLandTransportById(Long id) {
        return landTransportMapper.selectLandTransportById(id);
    }

    /**
     * 查询陆路运输列表
     * 
     * @param landTransport 陆路运输
     * @return 陆路运输
     */
    @Override
    public List<LandTransport> selectLandTransportList(LandTransport landTransport) {
        return landTransportMapper.selectLandTransportList(landTransport);
    }


    /**
     * 查询陆路运输列表
     *
     * @param  ids
     * @return 陆路运输集合
     */
    @Override
    public List<LandTransport> selectLandTransportListByIds(Long[] ids){
        return landTransportMapper.selectLandTransportListByIds(ids);
    }

    /**
     * 新增陆路运输
     * 
     * @param landTransport 陆路运输
     * @return 结果
     */
    @Override
    public LandTransport insertLandTransport(LandTransport landTransport) {
        landTransport.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        landTransport.setCreateTime(DateUtils.getNowDate());
        landTransport.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        landTransport.setUpdateTime(DateUtils.getNowDate());
        landTransportMapper.insertLandTransport(landTransport);
        return landTransport;
    }

    /**
     * 修改陆路运输
     * 
     * @param landTransport 陆路运输
     * @return 结果
     */
    @Override
    public LandTransport updateLandTransport(LandTransport landTransport) {
        landTransport.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        landTransport.setUpdateTime(DateUtils.getNowDate());
        landTransportMapper.updateLandTransport(landTransport);
        return landTransport;
    }

    /**
     * 批量删除陆路运输
     * 
     * @param ids 需要删除的陆路运输主键
     * @return 结果
     */
    @Override
    public int deleteLandTransportByIds(Long[] ids) {
        return landTransportMapper.deleteLandTransportByIds(ids);
    }

    /**
     * 删除陆路运输信息
     * 
     * @param id 陆路运输主键
     * @return 结果
     */
    @Override
    public int deleteLandTransportById(Long id) {
        return landTransportMapper.deleteLandTransportById(id);
    }
}
