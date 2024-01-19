package com.ruoyi.project.controller;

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
import com.ruoyi.project.domain.Channel;
import com.ruoyi.project.service.IChannelService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 渠道Controller
 * 
 * @author hongru
 * @date 2024-01-19
 */
@RestController
@RequestMapping("/project/channel")
public class ChannelController extends BaseController {
    @Resource
    private IChannelService channelService;

    /**
     * 查询渠道列表
     */
    @PreAuthorize("@ss.hasPermi('project:channel:list')")
    @GetMapping("/list")
    public TableDataInfo list(Channel channel) {
        startPage();
        List<Channel> list = channelService.selectChannelList(channel);
        return getDataTable(list);
    }

    /**
     * 导出渠道列表
     */
    @PreAuthorize("@ss.hasPermi('project:channel:export')")
    @Log(title = "渠道", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Channel channel) {
        List<Channel> list = channelService.selectChannelList(channel);
        ExcelUtil<Channel> util = new ExcelUtil<Channel>(Channel.class);
        util.exportExcel(response, list, "渠道数据");
    }

    /**
     * 获取渠道详细信息
     */
    @PreAuthorize("@ss.hasPermi('project:channel:query')")
    @GetMapping(value = "/{channelId}")
    public AjaxResult getInfo(@PathVariable("channelId") Long channelId) {
        return success(channelService.selectChannelByChannelId(channelId));
    }

    /**
     * 新增渠道
     */
    @PreAuthorize("@ss.hasPermi('project:channel:add')")
    @Log(title = "渠道", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Channel channel) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        channel.setCreateBy(username);
        channel.setCreateTime(nowDate);
        channel.setUpdateBy(username);
        channel.setUpdateTime(nowDate);
        return toAjax(channelService.insertChannel(channel));
    }

    /**
     * 批量新增渠道
     */
    @PreAuthorize("@ss.hasPermi('project:channel:add')")
    @Log(title = "渠道", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<Channel> channelList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(channelList).forEach(channel -> {
            channel.setCreateBy(username);
            channel.setCreateTime(nowDate);
            channel.setUpdateBy(username);
            channel.setUpdateTime(nowDate);
        });
        return toAjax(channelService.insertChannelBatch(channelList));
    }

    /**
     * 修改渠道
     */
    @PreAuthorize("@ss.hasPermi('project:channel:edit')")
    @Log(title = "渠道", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Channel channel) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        channel.setUpdateBy(username);
        channel.setUpdateTime(nowDate);
        return toAjax(channelService.updateChannel(channel));
    }

    /**
     * 批量修改渠道
     */
    @PreAuthorize("@ss.hasPermi('project:channel:edit')")
    @Log(title = "渠道", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<Channel> channelList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(channelList).forEach(channel -> {
            channel.setUpdateBy(username);
            channel.setUpdateTime(nowDate);
        });
        return toAjax(channelService.updateChannelBatch(channelList));
    }

    /**
     * 删除渠道
     */
    @PreAuthorize("@ss.hasPermi('project:channel:remove')")
    @Log(title = "渠道", businessType = BusinessType.DELETE)
	@DeleteMapping("/{channelIds}")
    public AjaxResult remove(@PathVariable Long[] channelIds) {
        return toAjax(channelService.deleteChannelByChannelIds(channelIds));
    }
}
