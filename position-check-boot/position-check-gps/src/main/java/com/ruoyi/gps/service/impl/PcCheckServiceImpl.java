package com.ruoyi.gps.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.gps.mapper.PcCheckMapper;
import com.ruoyi.gps.domain.PcCheck;
import com.ruoyi.gps.service.IPcCheckService;

/**
 * 签到信息Service业务层处理
 * 
 * @author ruoyi
 * @date 2023-04-20
 */
@Service
public class PcCheckServiceImpl implements IPcCheckService 
{
    @Autowired
    private PcCheckMapper pcCheckMapper;

    /**
     * 查询签到信息
     * 
     * @param id 签到信息主键
     * @return 签到信息
     */
    @Override
    public PcCheck selectPcCheckById(Long id)
    {
        return pcCheckMapper.selectPcCheckById(id);
    }

    /**
     * 查询签到信息列表
     * 
     * @param pcCheck 签到信息
     * @return 签到信息
     */
    @Override
    public List<PcCheck> selectPcCheckList(PcCheck pcCheck)
    {
        return pcCheckMapper.selectPcCheckList(pcCheck);
    }

    /**
     * 新增签到信息
     * 
     * @param pcCheck 签到信息
     * @return 结果
     */
    @Override
    public int insertPcCheck(PcCheck pcCheck)
    {
        pcCheck.setCreateTime(DateUtils.getNowDate());
        return pcCheckMapper.insertPcCheck(pcCheck);
    }

    /**
     * 修改签到信息
     * 
     * @param pcCheck 签到信息
     * @return 结果
     */
    @Override
    public int updatePcCheck(PcCheck pcCheck)
    {
        pcCheck.setUpdateTime(DateUtils.getNowDate());
        return pcCheckMapper.updatePcCheck(pcCheck);
    }

    /**
     * 批量删除签到信息
     * 
     * @param ids 需要删除的签到信息主键
     * @return 结果
     */
    @Override
    public int deletePcCheckByIds(Long[] ids)
    {
        return pcCheckMapper.deletePcCheckByIds(ids);
    }

    /**
     * 删除签到信息信息
     * 
     * @param id 签到信息主键
     * @return 结果
     */
    @Override
    public int deletePcCheckById(Long id)
    {
        return pcCheckMapper.deletePcCheckById(id);
    }
}
