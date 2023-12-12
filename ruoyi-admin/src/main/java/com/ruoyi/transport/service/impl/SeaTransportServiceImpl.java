package com.ruoyi.transport.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.transport.mapper.SeaTransportMapper;
import com.ruoyi.transport.domain.SeaTransport;
import com.ruoyi.transport.service.ISeaTransportService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 海运Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-13
 */
@Service
public class SeaTransportServiceImpl implements ISeaTransportService {
    @Resource
    private SeaTransportMapper seaTransportMapper;

    /**
     * 查询海运
     * 
     * @param id 海运主键
     * @return 海运
     */
    @Override
    public SeaTransport selectSeaTransportById(Long id) {
        return seaTransportMapper.selectSeaTransportById(id);
    }

    /**
     * 查询海运列表
     * 
     * @param seaTransport 海运
     * @return 海运
     */
    @Override
    public List<SeaTransport> selectSeaTransportList(SeaTransport seaTransport) {
        return seaTransportMapper.selectSeaTransportList(seaTransport);
    }


    /**
     * 查询海运列表
     *
     * @param  ids
     * @return 海运集合
     */
    @Override
    public List<SeaTransport> selectSeaTransportListByIds(Long[] ids){
        return seaTransportMapper.selectSeaTransportListByIds(ids);
    }

    /**
     * 新增海运
     * 
     * @param seaTransport 海运
     * @return 结果
     */
    @Override
    public SeaTransport insertSeaTransport(SeaTransport seaTransport) {
        seaTransport.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        seaTransport.setCreateTime(DateUtils.getNowDate());
        seaTransport.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        seaTransport.setUpdateTime(DateUtils.getNowDate());
        seaTransportMapper.insertSeaTransport(seaTransport);
        return seaTransport;
    }

    /**
     * 修改海运
     * 
     * @param seaTransport 海运
     * @return 结果
     */
    @Override
    public SeaTransport updateSeaTransport(SeaTransport seaTransport) {
        seaTransport.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        seaTransport.setUpdateTime(DateUtils.getNowDate());
        seaTransportMapper.updateSeaTransport(seaTransport);
        return seaTransport;
    }

    /**
     * 批量删除海运
     * 
     * @param ids 需要删除的海运主键
     * @return 结果
     */
    @Override
    public int deleteSeaTransportByIds(Long[] ids) {
        return seaTransportMapper.deleteSeaTransportByIds(ids);
    }

    /**
     * 删除海运信息
     * 
     * @param id 海运主键
     * @return 结果
     */
    @Override
    public int deleteSeaTransportById(Long id) {
        return seaTransportMapper.deleteSeaTransportById(id);
    }
}
