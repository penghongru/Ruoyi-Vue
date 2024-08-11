package com.ruoyi.business.schedule;

import com.ruoyi.business.domain.Note;
import com.ruoyi.business.domain.NoteQuery;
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
        NoteQuery noteQuery = new NoteQuery();
        noteQuery.setIsAuto(Constants.NOTE_AUTO_INCREASE);
        noteQuery.setDateType("2");
        playerService.updatePlayerBatch(StreamUtil.of(noteMapper.selectNoteList(noteQuery))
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


    public static void main(String[] args) {
        double increaseUnit = 1.12;
        double fakeNote = 100.0;
        int randomUint = 10;
        AutoService autoService = new AutoService();
        for (int i = 0; i < 36; i++) {
            fakeNote = autoService.increaseFakeNote(increaseUnit, fakeNote, randomUint);
        }
        System.out.println("fakeNote: " + fakeNote * 50);
    }

}
