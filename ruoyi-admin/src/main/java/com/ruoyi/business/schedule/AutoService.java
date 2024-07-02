package com.ruoyi.business.schedule;

import com.ruoyi.business.domain.Note;
import com.ruoyi.business.domain.Player;
import com.ruoyi.business.mapper.NoteMapper;
import com.ruoyi.business.service.IPlayerService;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.system.service.ISysConfigService;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Date;
import java.util.stream.Collectors;

@Component("autoService")
public class AutoService {
    @Resource
    private ISysConfigService configService;
    @Resource
    private NoteMapper noteMapper;
    @Resource
    private IPlayerService playerService;

    /**
     * 自动投票定时任务
     */
    @Transactional
    public void increaseFakeNoteDefault() {
        increaseFakeNote(configService.selectConfigByKey("tn_auto_increase_unit"));
    }

    /**
     * 自动投票定时任务
     */
    @Transactional
    public void increaseFakeNote(String increaseUnit) {
        increaseFakeNote(increaseUnit, configService.selectConfigByKey("tn_auto_increase_random_unit"));
    }

    @Transactional
    public void increaseFakeNote(String increaseUnit, String randomUnit) {
        playerService.updatePlayerBatch(StreamUtil.of(noteMapper.selectNoteList(new Note()))
                // 过滤未开启自动的活动
                .filter(note -> Constants.NOTE_AUTO_INCREASE.equals(note.getIsAuto()))
                // 过滤已过投票期的活动
                .filter(note -> new Date().before(note.getNoteEndDate()))
                .flatMap(note -> {
                    Player query = new Player();
                    query.setNoteId(note.getNoteId());
                    return StreamUtil.of(playerService.selectPlayerList(query));
                })
                .peek(player -> {
                    player.setFakeNote((double) (increaseFakeNote(Double.parseDouble(increaseUnit), player.getFakeNote(), Integer.parseInt(randomUnit))));
                    playerService.updatePlayer(player);
                })
                .collect(Collectors.toList()));
    }


    public int increaseFakeNote(double increaseUnit, double fakeNote, int randomUint) {
        return (int) (fakeNote * increaseUnit + (int) (Math.random() * randomUint));
    }


}
