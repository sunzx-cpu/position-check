package com.ruoyi.gps.service;


import com.arcsoft.face.FaceInfo;
import com.arcsoft.face.toolkit.ImageInfo;

import java.util.List;


public interface FaceEngineService {

    /**
     * 检测面部
     * @param imageInfo
     * @return
     */
    List<FaceInfo> detectFaces(ImageInfo imageInfo);

    /**
     * 比较人脸
     * @param imageInfo1
     * @param imageInfo2
     * @return
     */
    Float compareFace(ImageInfo imageInfo1,ImageInfo imageInfo2) ;

    /**
     * 提起面部特征
     * @param imageInfo
     * @param faceInfo
     * @return
     */
    byte[] extractFaceFeature(ImageInfo imageInfo,FaceInfo faceInfo);

}
