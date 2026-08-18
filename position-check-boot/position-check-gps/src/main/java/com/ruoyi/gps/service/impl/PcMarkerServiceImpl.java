package com.ruoyi.gps.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.gps.mapper.PcMarkerMapper;
import com.ruoyi.gps.domain.PcMarker;
import com.ruoyi.gps.service.IPcMarkerService;

/**
 * 点位标注Service业务层处理
 * 
 * @author ruoyi
 * @date 2023-04-24
 */
@Service
public class PcMarkerServiceImpl implements IPcMarkerService 
{
    @Autowired
    private PcMarkerMapper pcMarkerMapper;

    /**
     * 查询点位标注
     * 
     * @param id 点位标注主键
     * @return 点位标注
     */
    @Override
    public PcMarker selectPcMarkerById(Long id)
    {
        return pcMarkerMapper.selectPcMarkerById(id);
    }

    /**
     * 查询点位标注列表
     * 
     * @param pcMarker 点位标注
     * @return 点位标注
     */
    @Override
    public List<PcMarker> selectPcMarkerList(PcMarker pcMarker)
    {
        return pcMarkerMapper.selectPcMarkerList(pcMarker);
    }

    /**
     * 新增点位标注
     * 
     * @param pcMarker 点位标注
     * @return 结果
     */
    @Override
    public int insertPcMarker(PcMarker pcMarker)
    {
        pcMarker.setCreateTime(DateUtils.getNowDate());
        return pcMarkerMapper.insertPcMarker(pcMarker);
    }

    /**
     * 修改点位标注
     * 
     * @param pcMarker 点位标注
     * @return 结果
     */
    @Override
    public int updatePcMarker(PcMarker pcMarker)
    {
        pcMarker.setUpdateTime(DateUtils.getNowDate());
        return pcMarkerMapper.updatePcMarker(pcMarker);
    }

    /**
     * 批量删除点位标注
     * 
     * @param ids 需要删除的点位标注主键
     * @return 结果
     */
    @Override
    public int deletePcMarkerByIds(Long[] ids)
    {
        return pcMarkerMapper.deletePcMarkerByIds(ids);
    }

    /**
     * 删除点位标注信息
     * 
     * @param id 点位标注主键
     * @return 结果
     */
    @Override
    public int deletePcMarkerById(Long id)
    {
        return pcMarkerMapper.deletePcMarkerById(id);
    }
}
