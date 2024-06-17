package com.ruoyi.business.schedule;

import com.ruoyi.business.domain.Note;
import com.ruoyi.business.domain.Player;
import com.ruoyi.business.mapper.NoteMapper;
import com.ruoyi.business.service.IPlayerService;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.utils.StreamUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.stream.Collectors;

@Component("autoService")
public class AutoService {

    @Value("${auto.increase}")
    private double increaseUnit;

    @Resource
    private NoteMapper noteMapper;
    @Resource
    private IPlayerService playerService;

    @Transactional
    public void increaseFakeNote() {
        playerService.updatePlayerBatch(StreamUtil.of(noteMapper.selectNoteList(new Note()))
                .filter(note -> Constants.NOTE_AUTO_INCREASE.equals(note.getIsAuto()))
                .flatMap(note -> {
                    Player query = new Player();
                    query.setNoteId(note.getNoteId());
                    return StreamUtil.of(playerService.selectPlayerList(query));
                })
                .peek(player -> {
                    player.setFakeNote(increaseFakeNote(player.getFakeNote()));
                })
                .collect(Collectors.toList()));
    }


    private double increaseFakeNote(double fakeNote) {
        return fakeNote * increaseUnit + (int) (Math.random() * 10);
    }


}
