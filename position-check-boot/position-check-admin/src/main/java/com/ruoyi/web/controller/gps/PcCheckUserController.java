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
import com.ruoyi.gps.domain.PcCheckUser;
import com.ruoyi.gps.service.IPcCheckUserService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 签到用户Controller
 * 
 * @author ruoyi
 * @date 2023-04-20
 */
@RestController
@RequestMapping("/gps/pcCheckUser")
public class PcCheckUserController extends BaseController
{
    @Autowired
    private IPcCheckUserService pcCheckUserService;

    /**
     * 查询签到用户列表
     */
    @PreAuthorize("@ss.hasPermi('gps:pcCheckUser:list')")
    @GetMapping("/list")
    public TableDataInfo list(PcCheckUser pcCheckUser)
    {
        startPage();
        List<PcCheckUser> list = pcCheckUserService.selectPcCheckUserList(pcCheckUser);
        return getDataTable(list);
    }

    /**
     * 导出签到用户列表
     */
    @PreAuthorize("@ss.hasPermi('gps:pcCheckUser:export')")
    @Log(title = "签到用户", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PcCheckUser pcCheckUser)
    {
        List<PcCheckUser> list = pcCheckUserService.selectPcCheckUserList(pcCheckUser);
        ExcelUtil<PcCheckUser> util = new ExcelUtil<PcCheckUser>(PcCheckUser.class);
        util.exportExcel(response, list, "签到用户数据");
    }

    /**
     * 获取签到用户详细信息
     */
    @PreAuthorize("@ss.hasPermi('gps:pcCheckUser:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(pcCheckUserService.selectPcCheckUserById(id));
    }

    /**
     * 新增签到用户
     */
    @PreAuthorize("@ss.hasPermi('gps:pcCheckUser:add')")
    @Log(title = "签到用户", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PcCheckUser pcCheckUser)
    {
        return toAjax(pcCheckUserService.insertPcCheckUser(pcCheckUser));
    }

    /**
     * 修改签到用户
     */
    @PreAuthorize("@ss.hasPermi('gps:pcCheckUser:edit')")
    @Log(title = "签到用户", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PcCheckUser pcCheckUser)
    {
        return toAjax(pcCheckUserService.updatePcCheckUser(pcCheckUser));
    }

    /**
     * 删除签到用户
     */
    @PreAuthorize("@ss.hasPermi('gps:pcCheckUser:remove')")
    @Log(title = "签到用户", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(pcCheckUserService.deletePcCheckUserByIds(ids));
    }
}
