package com.ruoyi.gps.service;

import java.util.List;
import com.ruoyi.gps.domain.PcCheck;

/**
 * 签到信息Service接口
 * 
 * @author ruoyi
 * @date 2023-04-20
 */
public interface IPcCheckService 
{
    /**
     * 查询签到信息
     * 
     * @param id 签到信息主键
     * @return 签到信息
     */
    public PcCheck selectPcCheckById(Long id);

    /**
     * 查询签到信息列表
     * 
     * @param pcCheck 签到信息
     * @return 签到信息集合
     */
    public List<PcCheck> selectPcCheckList(PcCheck pcCheck);

    /**
     * 新增签到信息
     * 
     * @param pcCheck 签到信息
     * @return 结果
     */
    public int insertPcCheck(PcCheck pcCheck);

    /**
     * 修改签到信息
     * 
     * @param pcCheck 签到信息
     * @return 结果
     */
    public int updatePcCheck(PcCheck pcCheck);

    /**
     * 批量删除签到信息
     * 
     * @param ids 需要删除的签到信息主键集合
     * @return 结果
     */
    public int deletePcCheckByIds(Long[] ids);

    /**
     * 删除签到信息信息
     * 
     * @param id 签到信息主键
     * @return 结果
     */
    public int deletePcCheckById(Long id);
}
