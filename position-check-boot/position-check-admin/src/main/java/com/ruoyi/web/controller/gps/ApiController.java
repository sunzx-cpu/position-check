package com.ruoyi.web.controller.gps;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.gps.domain.*;
import com.ruoyi.gps.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ApiController extends BaseController {
    @Autowired
    private IPcCheckService pcCheckService;
    @Autowired
    private IPcCheckUserService pcCheckUserService;
    @Autowired
    private IPcGpsService pcGpsService;
    @Autowired
    private IPcFaceService pcFaceService;
    @Autowired
    private IPcMarkerService pcMarkerService;

    /**
     * 查询签到信息列表
     */
    @GetMapping("/getCheckList")
    public AjaxResult getCheckList(PcCheck pcCheck) {
        return AjaxResult.success(pcCheckService.selectPcCheckList(pcCheck));
    }

    /**
     * 查询签到详情
     */
    @GetMapping("/getCheckInfo/{id}")
    public AjaxResult getCheckInfo(@PathVariable Long id) {
        return AjaxResult.success(pcCheckService.selectPcCheckById(id));
    }

    /**
     * 签到
     */
    @PostMapping("/check")
    public AjaxResult check(@RequestBody PcCheckUser pcCheckUser) {
        pcCheckUser.setUserId(getUserId());
        return toAjax(pcCheckUserService.insertPcCheckUser(pcCheckUser));
    }

    /**
     * 查询是否签到
     */
    @GetMapping(value = "/isCheck/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        PcCheckUser pcCheckUser = pcCheckUserService.selectPcCheckUserByIdAndByUserId(id, getUserId());
        return success(pcCheckUser);
    }

    /**
     * 保存用户轨迹
     */
    @PostMapping("/saveGps")
    public AjaxResult saveGps(@RequestBody PcGps pcGps) {
        pcGps.setUserId(getUserId());
        pcGps.setCheckTime(new Date());
        return toAjax(pcGpsService.insertPcGps(pcGps));
    }

    /**
     * 查询用户轨迹列表
     */
    @GetMapping("/getGpsList")
    public AjaxResult getGpsList(PcGps pcGps) {
        pcGps.setUserId(getUserId());
        List<PcGps> list = pcGpsService.selectPcGpsList(pcGps);
        return AjaxResult.success(list);
    }

    /**
     * 查询已注册人脸
     */
    @GetMapping("/getFace")
    public AjaxResult getFace() {
        PcFace face = pcFaceService.selectPcFaceByUserId(getUserId());
        return AjaxResult.success(face);
    }

    /**
     * 注册人脸
     */
    @PostMapping("/registerFace")
    public AjaxResult registerFace(@RequestBody PcFace pcFace) {
        String faceUrl = "/profile" + pcFace.getFaceUrl().split("/profile")[1];
        pcFace.setFaceUrl(faceUrl);
        PcFace face = pcFaceService.selectPcFaceByUserId(getUserId());
        if (face != null) {
            pcFace.setId(face.getId());
            pcFace.setUserId(face.getUserId());
            return toAjax(pcFaceService.updatePcFace(pcFace));
        }
        pcFace.setUserId(getUserId());
        return toAjax(pcFaceService.insertPcFace(pcFace));
    }

    /**
     * 人脸识别
     *
     * @param faceImage
     * @return
     */
    @GetMapping("/compareFaces")
    public AjaxResult compareFaces(String faceImage) {
        return AjaxResult.success(pcFaceService.compareFaces(faceImage, getUserId()));
//        return AjaxResult.success(0.923);
    }

    /**
     * 新增点位标注
     */
    @PostMapping("/addMarker")
    public AjaxResult addMarker(@RequestBody PcMarker pcMarker) {
        pcMarker.setUserId(getUserId());
        return toAjax(pcMarkerService.insertPcMarker(pcMarker));
    }

    /**
     * 查询点位标注列表
     */
    @GetMapping("/getMarkerList")
    public AjaxResult getMarkerList(PcMarker pcMarker) {
        List<PcMarker> list = pcMarkerService.selectPcMarkerList(pcMarker);
        return AjaxResult.success(list);
    }

    /**
     * 统计
     * @return
     */
    @GetMapping("/getStatics")
    public AjaxResult getStatics() {
        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("checkNum", pcCheckService.selectPcCheckList(null).size());
        resultMap.put("checkUserNum", pcCheckUserService.selectPcCheckUserList(null).size());
        resultMap.put("faceNum", pcFaceService.selectPcFaceList(null).size());
        resultMap.put("gpsNum", pcGpsService.selectPcGpsList(null).size());
        resultMap.put("markerNum", pcMarkerService.selectPcMarkerList(null).size());
        return AjaxResult.success(resultMap);
    }
}
