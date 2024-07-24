模板
<template>
  <!-- 组件模板内容 -->
</template>

<script>
export default {
  data() {
    return {
      // 声明属性
      noteList: [],
      countdown: '',
      totalVotes: 0,
      playersNumber: 0,
      playerList: [],
      bannerList: [],
      // 假设这些是已定义的常量
      MAX_PAGE_SIZE: 100, // 优化分页大小
      DURATION: 2000,
    };
  },
  methods: {
    onShow() {
      this.extractNoteIdFromUrl();
      this.ensureUserLoggedIn();
      this.loadVotingInformation();
    },
    extractNoteIdFromUrl() {
      const urlParams = new URLSearchParams(window.location.search);
      const noteIdValue = urlParams.get('noteId');

      // 增加了对noteIdValue的校验，确保其为安全有效的值
      if (noteIdValue && /^[a-zA-Z0-9\-_]+$/.test(noteIdValue)) {
        uni.setStorageSync('noteId', noteIdValue);
      }
    },
    ensureUserLoggedIn() {
      if (isNull(uni.getStorageSync('token'))) {
        uni.navigateTo({
          url: '/pages/login/login',
        });
        return;
      }
    },
    async loadVotingInformation() {
      const noteId = uni.getStorageSync('noteId');
      try {
        const res = await getVotingInformation(noteId);
        if (res.code === 200) {
          if (res.data && res.data.isVisible === 'N') {
            uni.showToast({
              title: '请确认活动是否存在!',
              icon: 'none',
              duration: this.DURATION,
            });
            return;
          }
          this.noteList = res.data;
          console.log('活动详细信息', res.data);

          this.processBanner(res.data.banner);
          this.processEndDate(res.data.noteEndDate);

          const queryParams = {
            pageNum: 1,
            pageSize: this.MAX_PAGE_SIZE,
            noteId: noteId,
          };
          const resPlayers = await listPlayer(queryParams);
          this.processPlayers(resPlayers.rows);
        }
      } catch (error) {
        console.error('加载投票信息失败', error);
        uni.showToast({
          title: '加载失败，请稍后重试',
          icon: 'none',
        });
      }
    },
    processBanner(banner) {
      let imgUrList = interceptString(banner);
      this.bannerList = imgUrList;
    },
    processEndDate(noteEndDate) {
      if (noteEndDate) {
        let noteEndDateObj = addTimeToDateString(noteEndDate);
        const difference = calculateDifference(noteEndDateObj);
        this.countdown = difference;
      }
    },
    processPlayers(players) {
      let totalVotes = 0;
      let data = players.sort((a, b) => b.fakeNote - a.fakeNote);
      for (let i = 0; i < data.length; i++) {
        if (!isNaN(data[i].fakeNote)) { // 确保fakeNote是数字
          data[i].face = env.baseUrl + getFirstPartBeforeComma(data[i].face);
          totalVotes += data[i].fakeNote + (data[i].realNote || 0);
          data[i].ranking = i + 1;
        }
      }
      this.totalVotes = totalVotes;
      this.playersNumber = data.length;
      this.playerList = data;
      console.log('playerList', this.playerList);
    },
  },
};
</script>
