package com.ruoyi.gps.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.gps.mapper.PcCheckUserMapper;
import com.ruoyi.gps.domain.PcCheckUser;
import com.ruoyi.gps.service.IPcCheckUserService;

/**
 * 签到用户Service业务层处理
 * 
 * @author ruoyi
 * @date 2023-04-20
 */
@Service
public class PcCheckUserServiceImpl implements IPcCheckUserService 
{
    @Autowired
    private PcCheckUserMapper pcCheckUserMapper;

    /**
     * 查询签到用户
     * 
     * @param id 签到用户主键
     * @return 签到用户
     */
    @Override
    public PcCheckUser selectPcCheckUserById(Long id)
    {
        return pcCheckUserMapper.selectPcCheckUserById(id);
    }

    /**
     * 查询签到用户列表
     * 
     * @param pcCheckUser 签到用户
     * @return 签到用户
     */
    @Override
    public List<PcCheckUser> selectPcCheckUserList(PcCheckUser pcCheckUser)
    {
        return pcCheckUserMapper.selectPcCheckUserList(pcCheckUser);
    }

    /**
     * 新增签到用户
     * 
     * @param pcCheckUser 签到用户
     * @return 结果
     */
    @Override
    public int insertPcCheckUser(PcCheckUser pcCheckUser)
    {
        pcCheckUser.setCreateTime(DateUtils.getNowDate());
        return pcCheckUserMapper.insertPcCheckUser(pcCheckUser);
    }

    /**
     * 修改签到用户
     * 
     * @param pcCheckUser 签到用户
     * @return 结果
     */
    @Override
    public int updatePcCheckUser(PcCheckUser pcCheckUser)
    {
        pcCheckUser.setUpdateTime(DateUtils.getNowDate());
        return pcCheckUserMapper.updatePcCheckUser(pcCheckUser);
    }

    /**
     * 批量删除签到用户
     * 
     * @param ids 需要删除的签到用户主键
     * @return 结果
     */
    @Override
    public int deletePcCheckUserByIds(Long[] ids)
    {
        return pcCheckUserMapper.deletePcCheckUserByIds(ids);
    }

    /**
     * 删除签到用户信息
     * 
     * @param id 签到用户主键
     * @return 结果
     */
    @Override
    public int deletePcCheckUserById(Long id)
    {
        return pcCheckUserMapper.deletePcCheckUserById(id);
    }

    @Override
    public PcCheckUser selectPcCheckUserByIdAndByUserId(Long id, Long userId) {
        return pcCheckUserMapper.selectPcCheckUserByIdAndByUserId(id, userId);
    }
}
