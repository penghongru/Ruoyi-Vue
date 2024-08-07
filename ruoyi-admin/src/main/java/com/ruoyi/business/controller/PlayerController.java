package com.ruoyi.business.controller;

import com.ruoyi.business.domain.Player;
import com.ruoyi.business.domain.wrapper.PlayerInsert;
import com.ruoyi.business.domain.wrapper.PlayerWrapper;
import com.ruoyi.business.service.IPlayerService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 选手Controller
 *
 * @author hongru
 * @date 2024-06-18
 */
@Api(tags = "选手")
@RestController
@RequestMapping("/business/player")
public class PlayerController extends BaseController {
    @Resource
    private IPlayerService playerService;

    @ApiOperation("所有选手随机加票")
    @PostMapping("/random/add/total/{noteId}")
    public AjaxResult randomTotal(@PathVariable("noteId") String noteId) {
        return AjaxResult.success(playerService.randomAddTotal(Long.parseLong(noteId)));
    }

    @ApiOperation("查询选手列表")
    @PreAuthorize("@ss.hasPermi('business:player:list')")
    @GetMapping("/list")
    public TableDataInfo list(Player player) {
        startPage();
        List<Player> list = playerService.selectPlayerList(player);
        return getDataTableWrapper(list, playerService::wrapper);
    }

    @ApiOperation("导出选手列表")
    @PreAuthorize("@ss.hasPermi('business:player:export')")
    @Log(title = "选手", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Player player) {
        List<PlayerWrapper> list = StreamUtil.of(playerService.selectPlayerList(player))
                .map(playerService::wrapper)
                .collect(Collectors.toList());
        ExcelUtil<PlayerWrapper> util = new ExcelUtil<>(PlayerWrapper.class);
        util.exportExcel(response, list, "选手数据");
    }

    @ApiOperation("获取选手详细信息")
    @PreAuthorize("@ss.hasPermi('business:player:query')")
    @GetMapping(value = "/{playerId}")
    public AjaxResult getInfo(@PathVariable("playerId") Long playerId) {
        return success(playerService.selectPlayerByPlayerId(playerId));
    }

    @ApiOperation("新增选手")
    @PreAuthorize("@ss.hasPermi('business:player:add')")
    @Log(title = "选手", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PlayerInsert player) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        player.setCreateBy(username);
        player.setCreateTime(nowDate);
        player.setUpdateBy(username);
        player.setUpdateTime(nowDate);
        return toAjax(playerService.insertPlayer(player));
    }

    @ApiOperation("批量新增选手")
    @PreAuthorize("@ss.hasPermi('business:player:add')")
    @Log(title = "选手", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<PlayerInsert> playerList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(playerList).forEach(player -> {
            player.setCreateBy(username);
            player.setCreateTime(nowDate);
            player.setUpdateBy(username);
            player.setUpdateTime(nowDate);
        });
        return toAjax(playerService.insertPlayerBatch(playerList));
    }

    @ApiOperation("修改选手")
    @PreAuthorize("@ss.hasPermi('business:player:edit')")
    @Log(title = "选手", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Player player) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        player.setUpdateBy(username);
        player.setUpdateTime(nowDate);
        return toAjax(playerService.updatePlayer(player));
    }

    @ApiOperation("批量修改选手")
    @PreAuthorize("@ss.hasPermi('business:player:edit')")
    @Log(title = "选手", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<Player> playerList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(playerList).forEach(player -> {
            player.setUpdateBy(username);
            player.setUpdateTime(nowDate);
        });
        return toAjax(playerService.updatePlayerBatch(playerList));
    }

    @ApiOperation("删除选手")
    @PreAuthorize("@ss.hasPermi('business:player:remove')")
    @Log(title = "选手", businessType = BusinessType.DELETE)
    @DeleteMapping("/{playerIds}")
    public AjaxResult remove(@PathVariable Long[] playerIds) {
        return toAjax(playerService.deletePlayerByPlayerIds(playerIds));
    }
}
