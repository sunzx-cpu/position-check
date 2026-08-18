package com.ruoyi.gps.service;

import java.util.List;
import com.ruoyi.gps.domain.PcGps;

/**
 * 用户轨迹Service接口
 * 
 * @author ruoyi
 * @date 2023-04-20
 */
public interface IPcGpsService 
{
    /**
     * 查询用户轨迹
     * 
     * @param id 用户轨迹主键
     * @return 用户轨迹
     */
    public PcGps selectPcGpsById(Long id);

    /**
     * 查询用户轨迹列表
     * 
     * @param pcGps 用户轨迹
     * @return 用户轨迹集合
     */
    public List<PcGps> selectPcGpsList(PcGps pcGps);

    /**
     * 新增用户轨迹
     * 
     * @param pcGps 用户轨迹
     * @return 结果
     */
    public int insertPcGps(PcGps pcGps);

    /**
     * 修改用户轨迹
     * 
     * @param pcGps 用户轨迹
     * @return 结果
     */
    public int updatePcGps(PcGps pcGps);

    /**
     * 批量删除用户轨迹
     * 
     * @param ids 需要删除的用户轨迹主键集合
     * @return 结果
     */
    public int deletePcGpsByIds(Long[] ids);

    /**
     * 删除用户轨迹信息
     * 
     * @param id 用户轨迹主键
     * @return 结果
     */
    public int deletePcGpsById(Long id);
}
