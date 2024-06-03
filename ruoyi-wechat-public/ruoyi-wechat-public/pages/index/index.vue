<template>
  <view class="content">
    <uni-card style="width: 90%;height: 200px; background-image: url(../../static/bg_card.png); ">
      <view style="display: flex;flex-direction: column;">
        <text style="font-weight: bold;color: black;">【小老板圈单身交友会】6.8号晚广州创业者单身交友会</text>
        <view style="display: flex;flex-direction: row;">
          <uni-icons type="calendar" style="margin-right: 5px;"></uni-icons>
          <text style="font-size: 12px;">活动时间：2024年6月8号，周六，晚19:00-22:00</text>
        </view>
        <view style="display: flex;flex-direction: row;">
          <uni-icons type="location" style="margin-right: 5px;"></uni-icons>
          <text style="font-size: 12px;">活动地址：越秀</text>
        </view>
        <view style="display: flex;flex-direction: row;">
          <uni-icons type="phone" style="margin-right: 5px;"></uni-icons>
          <text style="font-size: 12px;">咨询手机：15002015539 微信：15002015539</text>
        </view>
        <view style="display: flex;flex-direction: row;">
          <uni-icons type="gear" style="margin-right: 5px;"></uni-icons>
          <text style="font-size: 12px;">活动类型：室内活动</text>
        </view>
        <view style="display: flex;flex-direction: row;">
          <uni-icons type="flag" style="margin-right: 5px;"></uni-icons>
          <text style="font-size: 12px;">活动费用：男 ¥120，女 ¥120</text>
        </view>
      </view>
    </uni-card>
  </view>
</template>

<script>
export default {
  data() {
    return {
      title: 'Hello'
    }
  },
  onLoad() {

  },
  methods: {}
}
</script>

<style>
.content {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
}

.logo {
  height: 200rpx;
  width: 200rpx;
  margin-top: 200rpx;
  margin-left: auto;
  margin-right: auto;
  margin-bottom: 50rpx;
}

.text-area {
  display: flex;
  justify-content: center;
}

.title {
  font-size: 36rpx;
  color: #8f8f94;
}
</style>
