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
import com.ruoyi.gps.domain.PcGps;
import com.ruoyi.gps.service.IPcGpsService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 用户轨迹Controller
 * 
 * @author ruoyi
 * @date 2023-04-20
 */
@RestController
@RequestMapping("/gps/pcGps")
public class PcGpsController extends BaseController
{
    @Autowired
    private IPcGpsService pcGpsService;

    /**
     * 查询用户轨迹列表
     */
    @PreAuthorize("@ss.hasPermi('gps:pcGps:list')")
    @GetMapping("/list")
    public TableDataInfo list(PcGps pcGps)
    {
        startPage();
        List<PcGps> list = pcGpsService.selectPcGpsList(pcGps);
        return getDataTable(list);
    }

    /**
     * 导出用户轨迹列表
     */
    @PreAuthorize("@ss.hasPermi('gps:pcGps:export')")
    @Log(title = "用户轨迹", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PcGps pcGps)
    {
        List<PcGps> list = pcGpsService.selectPcGpsList(pcGps);
        ExcelUtil<PcGps> util = new ExcelUtil<PcGps>(PcGps.class);
        util.exportExcel(response, list, "用户轨迹数据");
    }

    /**
     * 获取用户轨迹详细信息
     */
    @PreAuthorize("@ss.hasPermi('gps:pcGps:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(pcGpsService.selectPcGpsById(id));
    }

    /**
     * 新增用户轨迹
     */
    @PreAuthorize("@ss.hasPermi('gps:pcGps:add')")
    @Log(title = "用户轨迹", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PcGps pcGps)
    {
        return toAjax(pcGpsService.insertPcGps(pcGps));
    }

    /**
     * 修改用户轨迹
     */
    @PreAuthorize("@ss.hasPermi('gps:pcGps:edit')")
    @Log(title = "用户轨迹", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PcGps pcGps)
    {
        return toAjax(pcGpsService.updatePcGps(pcGps));
    }

    /**
     * 删除用户轨迹
     */
    @PreAuthorize("@ss.hasPermi('gps:pcGps:remove')")
    @Log(title = "用户轨迹", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(pcGpsService.deletePcGpsByIds(ids));
    }
}
