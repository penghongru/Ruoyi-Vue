<template>
	<view style="width: 100vw;height: 100vh;background-color: ghostwhite;display: flex;flex-direction: column;justify-content: center;align-items: center;">
		<view style="color: #575450;font-weight: bold;font-size: 33px;">港车北上</view>
		<view style="color: #575450;font-size: 12px;margin-top: 4vw;">系统需要您的手机号码来匹配您的相关保单信息</view>
		<button open-type="getPhoneNumber" @getphonenumber="onGetPhoneNumber" style="border: none;background-color:skyblue;color: white;border-radius: 30px;margin-top: 10vw;margin-bottom: 50vh;width: 60vw;">获取手机号码</button>
	</view>
</template>

<script>
	import {wxLogin} from "../../api/user";
  import {setToken} from "../../utils/auth";

  export default {
		data() {
			return {
				
			}
		},
		methods: {
			onGetPhoneNumber(data) {
				console.log(data);
        wxLogin("15388888888").then(res => {
          setToken(res.msg);
          uni.setStorageSync('isLogin',true)
          uni.$emit('refresh', { refresh: true });
          uni.navigateBack({
            delta: 1
          });
        })
			},
		},
		
	}
</script>

<style>

</style>
