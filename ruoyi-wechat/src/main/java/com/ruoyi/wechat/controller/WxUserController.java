package com.ruoyi.wechat.controller;

import java.util.Date;
import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import org.springframework.security.access.prepost.PreAuthorize;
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
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import com.ruoyi.wechat.domain.WxUser;
import com.ruoyi.wechat.service.IWxUserService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 微信用户Controller
 *
 * @author hongru.super@gmail.com
 * @date 2025-04-16
 */
@Api(tags = "微信用户")
@RestController
@RequestMapping("/wechat/user")
public class WxUserController extends BaseController {
    @Resource
    private IWxUserService wxUserService;

    @ApiOperation("检查编码是否重复")
    @PreAuthorize("@ss.hasPermi('wechat:user:query')")
    @GetMapping("/code/check/{code}")
    public AjaxResult checkCodeUnique(@PathVariable("code") String code) {
        return AjaxResult.success(wxUserService.checkCodeUnique(code));
    }

    @ApiOperation("查询微信用户列表")
    @PreAuthorize("@ss.hasPermi('wechat:user:list')")
    @GetMapping("/list")
    public TableDataInfo list(WxUser wxUser) {
        startPage();
        List<WxUser> list = wxUserService.selectWxUserList(wxUser);
        return getDataTable(list);
    }

    @ApiOperation("导出微信用户列表")
    @PreAuthorize("@ss.hasPermi('wechat:user:export')")
    @Log(title = "微信用户", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, WxUser wxUser) {
        List<WxUser> list = wxUserService.selectWxUserList(wxUser);
        ExcelUtil<WxUser> util = new ExcelUtil<WxUser>(WxUser. class);
        util.exportExcel(response, list, "微信用户数据");
    }

    @ApiOperation("获取微信用户详细信息")
    @PreAuthorize("@ss.hasPermi('wechat:user:query')")
    @GetMapping(value = "/{userId}")
    public AjaxResult getInfo(@PathVariable("userId") Long userId) {
        return success(wxUserService.selectWxUserByUserId(userId));
    }

    @ApiOperation("新增微信用户")
    @PreAuthorize("@ss.hasPermi('wechat:user:add')")
    @Log(title = "微信用户", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody WxUser wxUser) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        wxUser.setCreateBy(username);
        wxUser.setCreateTime(nowDate);
        wxUser.setUpdateBy(username);
        wxUser.setUpdateTime(nowDate);
        return toAjax(wxUserService.insertWxUser(wxUser));
    }

    @ApiOperation("批量新增微信用户")
    @PreAuthorize("@ss.hasPermi('wechat:user:add')")
    @Log(title = "微信用户", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<WxUser> wxUserList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(wxUserList).forEach(wxUser ->{
            wxUser.setCreateBy(username);
            wxUser.setCreateTime(nowDate);
            wxUser.setUpdateBy(username);
            wxUser.setUpdateTime(nowDate);
        });
        return toAjax(wxUserService.insertWxUserBatch(wxUserList));
    }

    @ApiOperation("修改微信用户")
    @PreAuthorize("@ss.hasPermi('wechat:user:edit')")
    @Log(title = "微信用户", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody WxUser wxUser) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        wxUser.setUpdateBy(username);
        wxUser.setUpdateTime(nowDate);
        return toAjax(wxUserService.updateWxUser(wxUser));
    }

    @ApiOperation("修改微信用户,不包含子表")
    @PreAuthorize("@ss.hasPermi('wechat:user:edit')")
    @Log(title = "微信用户", businessType = BusinessType.UPDATE)
    @PutMapping("/origin")
    public AjaxResult editOrigin(@RequestBody WxUser wxUser) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        wxUser.setUpdateBy(username);
        wxUser.setUpdateTime(nowDate);
        return toAjax(wxUserService.updateWxUserOrigin(wxUser));
    }

    @ApiOperation("批量修改微信用户")
    @PreAuthorize("@ss.hasPermi('wechat:user:edit')")
    @Log(title = "微信用户", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<WxUser> wxUserList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(wxUserList).forEach(wxUser ->{
            wxUser.setUpdateBy(username);
            wxUser.setUpdateTime(nowDate);
        });
        return toAjax(wxUserService.updateWxUserBatch(wxUserList));
    }

    @ApiOperation("删除微信用户 - (逻辑删除)")
    @PreAuthorize("@ss.hasPermi('wechat:user:remove')")
    @Log(title = "微信用户 - (逻辑删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/{userIds}")
    public AjaxResult remove(@PathVariable Long[] userIds) {
        return toAjax(wxUserService.deleteWxUserByUserIds(userIds));
    }

    @ApiOperation("删除微信用户 - (物理删除)")
    @PreAuthorize("@ss.hasPermi('wechat:user:remove')")
    @Log(title = "微信用户 - (物理删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/real/{userIds}")
    public AjaxResult removeReal(@PathVariable Long[] userIds) {
        return toAjax(wxUserService.deleteWxUserByUserIdsReal(userIds));
    }
}
