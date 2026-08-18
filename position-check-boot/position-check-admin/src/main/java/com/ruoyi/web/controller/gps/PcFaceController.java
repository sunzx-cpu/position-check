package com.ruoyi.web.controller.gps;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.gps.domain.PcFace;
import com.ruoyi.gps.service.IPcFaceService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 人脸库Controller
 * 
 * @author ruoyi
 * @date 2023-04-22
 */
@RestController
@RequestMapping("/gps/pcFace")
public class PcFaceController extends BaseController
{
    @Autowired
    private IPcFaceService pcFaceService;

    /**
     * 查询人脸库列表
     */
    @PreAuthorize("@ss.hasPermi('gps:pcFace:list')")
    @GetMapping("/list")
    public TableDataInfo list(PcFace pcFace)
    {
        startPage();
        List<PcFace> list = pcFaceService.selectPcFaceList(pcFace);
        return getDataTable(list);
    }

    /**
     * 导出人脸库列表
     */
    @PreAuthorize("@ss.hasPermi('gps:pcFace:export')")
    @Log(title = "人脸库", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PcFace pcFace)
    {
        List<PcFace> list = pcFaceService.selectPcFaceList(pcFace);
        ExcelUtil<PcFace> util = new ExcelUtil<PcFace>(PcFace.class);
        util.exportExcel(response, list, "人脸库数据");
    }

    /**
     * 获取人脸库详细信息
     */
    @PreAuthorize("@ss.hasPermi('gps:pcFace:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(pcFaceService.selectPcFaceById(id));
    }

    /**
     * 新增人脸库
     */
    @PreAuthorize("@ss.hasPermi('gps:pcFace:add')")
    @Log(title = "人脸库", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PcFace pcFace)
    {
        return toAjax(pcFaceService.insertPcFace(pcFace));
    }

    /**
     * 修改人脸库
     */
    @PreAuthorize("@ss.hasPermi('gps:pcFace:edit')")
    @Log(title = "人脸库", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PcFace pcFace)
    {
        return toAjax(pcFaceService.updatePcFace(pcFace));
    }

    /**
     * 删除人脸库
     */
    @PreAuthorize("@ss.hasPermi('gps:pcFace:remove')")
    @Log(title = "人脸库", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(pcFaceService.deletePcFaceByIds(ids));
    }
}
