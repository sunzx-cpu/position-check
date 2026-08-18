package com.ruoyi.gps.mapper;

import java.util.List;
import com.ruoyi.gps.domain.PcCheckUser;
import org.apache.ibatis.annotations.Param;

/**
 * 签到用户Mapper接口
 * 
 * @author ruoyi
 * @date 2023-04-20
 */
public interface PcCheckUserMapper 
{
    /**
     * 查询签到用户
     * 
     * @param id 签到用户主键
     * @return 签到用户
     */
    public PcCheckUser selectPcCheckUserById(Long id);

    /**
     * 查询签到用户列表
     * 
     * @param pcCheckUser 签到用户
     * @return 签到用户集合
     */
    public List<PcCheckUser> selectPcCheckUserList(PcCheckUser pcCheckUser);

    /**
     * 新增签到用户
     * 
     * @param pcCheckUser 签到用户
     * @return 结果
     */
    public int insertPcCheckUser(PcCheckUser pcCheckUser);

    /**
     * 修改签到用户
     * 
     * @param pcCheckUser 签到用户
     * @return 结果
     */
    public int updatePcCheckUser(PcCheckUser pcCheckUser);

    /**
     * 删除签到用户
     * 
     * @param id 签到用户主键
     * @return 结果
     */
    public int deletePcCheckUserById(Long id);

    /**
     * 批量删除签到用户
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deletePcCheckUserByIds(Long[] ids);

    PcCheckUser selectPcCheckUserByIdAndByUserId(@Param("id") Long id, @Param("userId") Long userId);
}
