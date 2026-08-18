package com.ruoyi.gps.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.gps.mapper.PcGpsMapper;
import com.ruoyi.gps.domain.PcGps;
import com.ruoyi.gps.service.IPcGpsService;

/**
 * 用户轨迹Service业务层处理
 * 
 * @author ruoyi
 * @date 2023-04-20
 */
@Service
public class PcGpsServiceImpl implements IPcGpsService 
{
    @Autowired
    private PcGpsMapper pcGpsMapper;

    /**
     * 查询用户轨迹
     * 
     * @param id 用户轨迹主键
     * @return 用户轨迹
     */
    @Override
    public PcGps selectPcGpsById(Long id)
    {
        return pcGpsMapper.selectPcGpsById(id);
    }

    /**
     * 查询用户轨迹列表
     * 
     * @param pcGps 用户轨迹
     * @return 用户轨迹
     */
    @Override
    public List<PcGps> selectPcGpsList(PcGps pcGps)
    {
        return pcGpsMapper.selectPcGpsList(pcGps);
    }

    /**
     * 新增用户轨迹
     * 
     * @param pcGps 用户轨迹
     * @return 结果
     */
    @Override
    public int insertPcGps(PcGps pcGps)
    {
        pcGps.setCreateTime(DateUtils.getNowDate());
        return pcGpsMapper.insertPcGps(pcGps);
    }

    /**
     * 修改用户轨迹
     * 
     * @param pcGps 用户轨迹
     * @return 结果
     */
    @Override
    public int updatePcGps(PcGps pcGps)
    {
        pcGps.setUpdateTime(DateUtils.getNowDate());
        return pcGpsMapper.updatePcGps(pcGps);
    }

    /**
     * 批量删除用户轨迹
     * 
     * @param ids 需要删除的用户轨迹主键
     * @return 结果
     */
    @Override
    public int deletePcGpsByIds(Long[] ids)
    {
        return pcGpsMapper.deletePcGpsByIds(ids);
    }

    /**
     * 删除用户轨迹信息
     * 
     * @param id 用户轨迹主键
     * @return 结果
     */
    @Override
    public int deletePcGpsById(Long id)
    {
        return pcGpsMapper.deletePcGpsById(id);
    }
}
