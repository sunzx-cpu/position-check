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
import com.ruoyi.gps.domain.PcCheck;
import com.ruoyi.gps.service.IPcCheckService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 签到信息Controller
 * 
 * @author ruoyi
 * @date 2023-04-20
 */
@RestController
@RequestMapping("/gps/pcCheck")
public class PcCheckController extends BaseController
{
    @Autowired
    private IPcCheckService pcCheckService;

    /**
     * 查询签到信息列表
     */
    @PreAuthorize("@ss.hasPermi('gps:pcCheck:list')")
    @GetMapping("/list")
    public TableDataInfo list(PcCheck pcCheck)
    {
        startPage();
        List<PcCheck> list = pcCheckService.selectPcCheckList(pcCheck);
        return getDataTable(list);
    }

    /**
     * 导出签到信息列表
     */
    @PreAuthorize("@ss.hasPermi('gps:pcCheck:export')")
    @Log(title = "签到信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PcCheck pcCheck)
    {
        List<PcCheck> list = pcCheckService.selectPcCheckList(pcCheck);
        ExcelUtil<PcCheck> util = new ExcelUtil<PcCheck>(PcCheck.class);
        util.exportExcel(response, list, "签到信息数据");
    }

    /**
     * 获取签到信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('gps:pcCheck:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(pcCheckService.selectPcCheckById(id));
    }

    /**
     * 新增签到信息
     */
    @PreAuthorize("@ss.hasPermi('gps:pcCheck:add')")
    @Log(title = "签到信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PcCheck pcCheck)
    {
        return toAjax(pcCheckService.insertPcCheck(pcCheck));
    }

    /**
     * 修改签到信息
     */
    @PreAuthorize("@ss.hasPermi('gps:pcCheck:edit')")
    @Log(title = "签到信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PcCheck pcCheck)
    {
        return toAjax(pcCheckService.updatePcCheck(pcCheck));
    }

    /**
     * 删除签到信息
     */
    @PreAuthorize("@ss.hasPermi('gps:pcCheck:remove')")
    @Log(title = "签到信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(pcCheckService.deletePcCheckByIds(ids));
    }
}
