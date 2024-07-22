<template>
  <!-- 省略模板内容，保持原样 -->
</template>

<script>
import { isNull, interceptString, getFirstPartBeforeComma } from '../../utils/verify.js';
import { calculateDifference, addTimeToDateString } from '../../utils/time_util.js';
import { getVotingInformation } from '../../api/note.js';
import env from '../../utils/env.js';
import { listPlayer } from '../../api/player.js';

export default {
  data() {
    return {
      carouselTitle: '',
      gutter: 0,
      nvueWidth: 730,
      searchValue: '',
      noteList: {
        title: null,
        joinStartDate: null,
        joinEndDate: null,
        noteStartDate: null,
        noteEndDate: null,
        personNoteMaxCount: null,
        personDayNoteMaxCount: null,
        personOneNoteMaxCount: null,
        needSure: null,
        notice: null,
        introduce: null,
        prizeSet: null,
        sortWeight: null,
        isAuto: null,
        isVisible: null,
        businessId: null,
        businessName: null,
      },
      countdown: {
        days: null,
        hours: null,
        minutes: null,
      },
      bannerList: [],
      playerList: [],
      backColor: '',
    };
  },
  onShow(option) {
    const urlParams = new URLSearchParams(window.location.search);
    const noteIdValue = urlParams.get('noteId');
    if (!isNull(noteIdValue)) {
      uni.setStorageSync('noteId', noteIdValue);
    }

    if (isNull(uni.getStorageSync('token'))) {
      uni.navigateTo({
        url: '/pages/login/login',
      });
      return;
    }

    const noteId = uni.getStorageSync('noteId');
    console.log('noteId', noteId);
    getVotingInformation(noteId).then((res) => {
      if (res.code === 200) {
        if (res.data.isVisible === 'N') {
          uni.showToast({
            title: '请确认活动是否存在!',
            icon: 'none',
            duration: 2000,
          });
          return;
        }
        this.noteList = res.data;
        let imgUrList = interceptString(res.data.banner);
        if (!isNull(res.data.noteEndDate)) {
          let noteEndDate = addTimeToDateString(res.data.noteEndDate);
          const difference = calculateDifference(noteEndDate);
          this.countdown = difference;
        }
        let queryParams = {
          noteId: noteId,
        };
        listPlayer(queryParams).then((res) => {
          const data = res.rows.sort((a, b) => b.fakeNote - a.fakeNote);
          for (let i = 0; i < data.length; i++) {
            data[i].face = env.baseUrl + getFirstPartBeforeComma(data[i].face);
          }
          this.playerList = data;
          this.bannerList = imgUrList;
        });
      }
    });
  },
  methods: {
    // 轮播图切换修改背景色
    swiperChange(e) {
      // 省略具体实现
    },
    onSelectRotograph() {
      // 省略具体实现
    },
    onSearch() {
      let playerId = this.searchValue.trim();
      if (!playerId) return;
      let queryParams = {
        pageNum: 1,
        pageSize: 10,
        playerId: playerId,
      };
      listPlayer(queryParams).then((res) => {
        const data = res.rows;
        for (let i = 0; i < data.length; i++) {
          data[i].face = env.baseUrl + getFirstPartBeforeComma(data[i].face);
        }
        this.playerList = data;
      });
    },
    submit() {
      uni.switchTab({
        url: "/pages/signUp/signUp",
      });
    },
    onPlayerVote(player, index) {
      if (!uni.getStorageSync('token')) {
        uni.navigateTo({
          url: "/pages/login/login",
        });
        return;
      }
      var dataObject = {
        noteId: player.noteId,
        playerId: player.playerId,
        fakeNote: player.fakeNote,
        ranking: index,
      };
      var dataObjectJson = JSON.stringify(dataObject);
      uni.navigateTo({
        url: "/pages/vote/vote?dataObjectJson=" + encodeURIComponent(dataObjectJson),
      });
    },
  },
};
</script>

<style scoped>
/* 省略样式内容，保持原样 */
</style>
