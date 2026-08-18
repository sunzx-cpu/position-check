package com.ruoyi.gps.service;

import java.util.List;
import com.ruoyi.gps.domain.PcMarker;

/**
 * 点位标注Service接口
 * 
 * @author ruoyi
 * @date 2023-04-24
 */
public interface IPcMarkerService 
{
    /**
     * 查询点位标注
     * 
     * @param id 点位标注主键
     * @return 点位标注
     */
    public PcMarker selectPcMarkerById(Long id);

    /**
     * 查询点位标注列表
     * 
     * @param pcMarker 点位标注
     * @return 点位标注集合
     */
    public List<PcMarker> selectPcMarkerList(PcMarker pcMarker);

    /**
     * 新增点位标注
     * 
     * @param pcMarker 点位标注
     * @return 结果
     */
    public int insertPcMarker(PcMarker pcMarker);

    /**
     * 修改点位标注
     * 
     * @param pcMarker 点位标注
     * @return 结果
     */
    public int updatePcMarker(PcMarker pcMarker);

    /**
     * 批量删除点位标注
     * 
     * @param ids 需要删除的点位标注主键集合
     * @return 结果
     */
    public int deletePcMarkerByIds(Long[] ids);

    /**
     * 删除点位标注信息
     * 
     * @param id 点位标注主键
     * @return 结果
     */
    public int deletePcMarkerById(Long id);
}
