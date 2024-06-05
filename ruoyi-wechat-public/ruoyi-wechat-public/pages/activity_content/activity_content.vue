<template>
  <view style="width: 100vw;height: 100vh;">
    <!-- <rich-text :nodes="activityDetail.content"></rich-text> -->
    <view class="ql-editor" style="padding: 10px;" v-html="activityDetail.content"></view>
  </view>
</template>

<script>
import {getActivityContent} from '../../api/activity'
import '../../css/quill.core.css'
import '../../css//quill.snow.css'
import '../../css//quill.bubble.css'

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
        this.activityDetail.content = this.formatRichText(this.activityDetail.content);
      })
    },
    formatRichText(html) {
      let newContent = html.replace(/<img[^>]*>/gi, function (match, capture) {
        match = match.replace(/style="[^"]+"/gi, '').replace(/style='[^']+'/gi, '');
        match = match.replace(/width="[^"]+"/gi, '').replace(/width='[^']+'/gi, '');
        match = match.replace(/height="[^"]+"/gi, '').replace(/height='[^']+'/gi, '');
        return match;
      });
      newContent = newContent.replace(/style="[^"]+"/gi, function (match, capture) {
        match = match.replace(/width:[^;]+;/gi, 'max-width:100%;').replace(/width:[^;]+;/gi, 'max-width:100%;');
        return match;
      });
      newContent = newContent.replace(/<br[^>]*\/>/gi, '');
      newContent = newContent.replace(/\<img/gi, '<img style="max-width:100%;height:auto;display:block;margin:10px 0;"');
      return newContent;
    }
  }
}
</script>

<style>

</style>
