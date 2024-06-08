<template>
  <view class="content">
    <view style="display: flex;flex-direction: column;width: 100%;height: 100%;">
      <view
          style="width: 100%;height: 20vh;background-color: #eeeeee;display: flex;flex-direction: row;align-items: center;">
        <image
            style="border-radius: 50%;width: 20vw;height: 20vw;margin-left: 20px;" :src="avator"/>
        <view style="display: flex;flex-direction: column;margin-left: 20px;height: 20vw;">
          <text
              style="margin-bottom: 30px;background-color: #545464;padding: 8px;border-radius: 20px;font-size: 14px;color: white;font-weight: bold;">普通用户
          </text>
          <text style="margin-left: 8px;">手机号码</text>
        </view>
      </view>
      <view style="width: 100%;height: 80vh;display: flex;flex-direction: column;width: 100%;height: 80vh;align-items: center;">
      </view>
    </view>
  </view>
</template>

<script>
export default {
  data() {
    return {
      avator: '../../static/default_avator.png'
    }
  },
  methods: {}
}
</script>

<style>

</style>
