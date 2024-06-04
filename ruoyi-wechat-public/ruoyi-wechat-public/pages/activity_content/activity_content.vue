<template>
  <view style="width: 100vw;height: 100vh;">
    <view style="width: 100%;height: 100%;" v-html="activityDetail.content"></view>
  </view>
</template>

<script>
import {getActivityContent} from '../../api/activity'

export default {
  data() {
    return {
      activityId: null,
      activityDetail: {},
    }
  },
  onLoad(options) {
    this.activityId = options.activityId
    this.refresh();
  },
  methods: {
    refresh() {
      getActivityContent(this.activityId).then(res => {
        console.log(res);
        this.activityDetail = res.data
      })
    }
  }
}
</script>

<style>

</style>
