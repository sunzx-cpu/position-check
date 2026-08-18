package com.ruoyi.gps.service.impl;

import com.arcsoft.face.toolkit.ImageFactory;
import com.arcsoft.face.toolkit.ImageInfo;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.gps.domain.PcFace;
import com.ruoyi.gps.mapper.PcFaceMapper;
import com.ruoyi.gps.service.FaceEngineService;
import com.ruoyi.gps.service.IPcFaceService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.io.File;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 人脸库Service业务层处理
 *
 * @author ruoyi
 * @date 2023-04-22
 */
@Slf4j
@Service
public class PcFaceServiceImpl implements IPcFaceService {
    @Value("${ruoyi.profile}")
    private String profile;
    @Resource
    private FaceEngineService faceEngineService;
    @Resource
    private PcFaceMapper pcFaceMapper;

    /**
     * 查询人脸库
     *
     * @param id 人脸库主键
     * @return 人脸库
     */
    @Override
    public PcFace selectPcFaceById(Long id) {
        return pcFaceMapper.selectPcFaceById(id);
    }

    /**
     * 查询人脸库列表
     *
     * @param pcFace 人脸库
     * @return 人脸库
     */
    @Override
    public List<PcFace> selectPcFaceList(PcFace pcFace) {
        return pcFaceMapper.selectPcFaceList(pcFace);
    }

    /**
     * 新增人脸库
     *
     * @param pcFace 人脸库
     * @return 结果
     */
    @Override
    public int insertPcFace(PcFace pcFace) {
        pcFace.setCreateTime(DateUtils.getNowDate());
        return pcFaceMapper.insertPcFace(pcFace);
    }

    /**
     * 修改人脸库
     *
     * @param pcFace 人脸库
     * @return 结果
     */
    @Override
    public int updatePcFace(PcFace pcFace) {
        pcFace.setUpdateTime(DateUtils.getNowDate());
        return pcFaceMapper.updatePcFace(pcFace);
    }

    /**
     * 批量删除人脸库
     *
     * @param ids 需要删除的人脸库主键
     * @return 结果
     */
    @Override
    public int deletePcFaceByIds(Long[] ids) {
        return pcFaceMapper.deletePcFaceByIds(ids);
    }

    /**
     * 查询人脸库
     *
     * @param userId 人脸库主键
     * @return 人脸库
     */
    @Override
    public PcFace selectPcFaceByUserId(Long userId) {
        return pcFaceMapper.selectPcFaceByUserId(userId);
    }

    /**
     * 删除人脸库信息
     *
     * @param id 人脸库主键
     * @return 结果
     */
    @Override
    public int deletePcFaceById(Long id) {
        return pcFaceMapper.deletePcFaceById(id);
    }

    @Override
    public Float compareFaces(String faceImage, Long userId) {
        PcFace pcFace = this.selectPcFaceByUserId(userId);
        // 标准人脸
        String picUrlObj = profile + pcFace.getFaceUrl().replace("/profile", "");
        // 需要判别的人脸
        String picUrlDest = profile + faceImage.replace("/profile", "");

        File file1 = new File(picUrlObj);
        File file2 = new File(picUrlDest);

        ImageInfo rgbData1 = ImageFactory.getRGBData(file1);
        ImageInfo rgbData2 = ImageFactory.getRGBData(file2);

        log.info("开始比对：" + LocalDateTime.now());
        // 人脸比较
        Float similar = faceEngineService.compareFace(rgbData1, rgbData2);
        log.info("比对结束：" + LocalDateTime.now());
        return similar;
    }
}
