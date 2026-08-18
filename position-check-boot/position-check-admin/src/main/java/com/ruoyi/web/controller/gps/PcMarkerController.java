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
import com.ruoyi.gps.domain.PcMarker;
import com.ruoyi.gps.service.IPcMarkerService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 点位标注Controller
 * 
 * @author ruoyi
 * @date 2023-04-24
 */
@RestController
@RequestMapping("/gps/pcMarker")
public class PcMarkerController extends BaseController
{
    @Autowired
    private IPcMarkerService pcMarkerService;

    /**
     * 查询点位标注列表
     */
    @PreAuthorize("@ss.hasPermi('gps:pcMarker:list')")
    @GetMapping("/list")
    public TableDataInfo list(PcMarker pcMarker)
    {
        startPage();
        List<PcMarker> list = pcMarkerService.selectPcMarkerList(pcMarker);
        return getDataTable(list);
    }

    /**
     * 导出点位标注列表
     */
    @PreAuthorize("@ss.hasPermi('gps:pcMarker:export')")
    @Log(title = "点位标注", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PcMarker pcMarker)
    {
        List<PcMarker> list = pcMarkerService.selectPcMarkerList(pcMarker);
        ExcelUtil<PcMarker> util = new ExcelUtil<PcMarker>(PcMarker.class);
        util.exportExcel(response, list, "点位标注数据");
    }

    /**
     * 获取点位标注详细信息
     */
    @PreAuthorize("@ss.hasPermi('gps:pcMarker:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(pcMarkerService.selectPcMarkerById(id));
    }

    /**
     * 新增点位标注
     */
    @PreAuthorize("@ss.hasPermi('gps:pcMarker:add')")
    @Log(title = "点位标注", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PcMarker pcMarker)
    {
        return toAjax(pcMarkerService.insertPcMarker(pcMarker));
    }

    /**
     * 修改点位标注
     */
    @PreAuthorize("@ss.hasPermi('gps:pcMarker:edit')")
    @Log(title = "点位标注", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PcMarker pcMarker)
    {
        return toAjax(pcMarkerService.updatePcMarker(pcMarker));
    }

    /**
     * 删除点位标注
     */
    @PreAuthorize("@ss.hasPermi('gps:pcMarker:remove')")
    @Log(title = "点位标注", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(pcMarkerService.deletePcMarkerByIds(ids));
    }
}
