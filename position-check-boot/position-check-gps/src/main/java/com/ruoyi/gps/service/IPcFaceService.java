package com.ruoyi.gps.service;

import java.util.List;
import com.ruoyi.gps.domain.PcFace;

/**
 * 人脸库Service接口
 * 
 * @author ruoyi
 * @date 2023-04-22
 */
public interface IPcFaceService 
{
    /**
     * 查询人脸库
     * 
     * @param id 人脸库主键
     * @return 人脸库
     */
    public PcFace selectPcFaceById(Long id);

    /**
     * 查询人脸库列表
     * 
     * @param pcFace 人脸库
     * @return 人脸库集合
     */
    public List<PcFace> selectPcFaceList(PcFace pcFace);

    /**
     * 新增人脸库
     * 
     * @param pcFace 人脸库
     * @return 结果
     */
    public int insertPcFace(PcFace pcFace);

    /**
     * 修改人脸库
     * 
     * @param pcFace 人脸库
     * @return 结果
     */
    public int updatePcFace(PcFace pcFace);

    /**
     * 批量删除人脸库
     * 
     * @param ids 需要删除的人脸库主键集合
     * @return 结果
     */
    public int deletePcFaceByIds(Long[] ids);

    /**
     * 删除人脸库信息
     * 
     * @param id 人脸库主键
     * @return 结果
     */
    public int deletePcFaceById(Long id);

    public PcFace selectPcFaceByUserId(Long userId);

    /**
     * 人脸比较
     * @param faceImage
     * @param userId
     * @return
     */
    Float compareFaces(String faceImage, Long userId);
}
