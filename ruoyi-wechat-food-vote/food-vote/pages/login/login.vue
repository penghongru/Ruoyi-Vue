<template>
	<!-- 蓝色简洁登录页面 -->
	<view class="t-login">
		<!-- 页面装饰图片 -->
		<image class="img-a" src="@/static/2.png"></image>
		<image class="img-b" src="@/static/3.png"></image>
		<!-- 标题 -->
		<view class="t-b">{{ title }}</view>
		<form class="cl">
			<button style="background-color: #E54D42;" @tap="getWechatCode()">登 录</button>
		</form>
	</view>
</template>
<script>
	import env from '../../utils/env.js';
	// import 'url-search-params-polyfill';
	import {
		setToken,
		getToken
	} from '../../utils/auth.js';
	import {
		wxLogin
	} from '../../api/user.js';
	import {
		nonNull
	} from '../../utils/verify.js';
	// 使用encodeURIComponent进行URL编码
	//const encodeURI = encodeURIComponent;
	export default {
		data() {
			return {
				appid: env.appid,
				title: '欢迎回来！',
				code: '',
				state: ''
			};
		},
		onLoad() {
			this.checkWechatCode();
		},
		methods: {
			getWechatCode() {

				//console.log(encodeURIComponent(window.location.href))



				window.location.href =
					'https://open.weixin.qq.com/connect/oauth2/authorize?appid=' + this.appid +
					'&redirect_uri=' + encodeURIComponent(window.location.href) +
					'&response_type=code&scope=snsapi_userinfo&state=STATE#wechat_redirect';

			},
			checkWechatCode() {
				const searchParams = new URLSearchParams(window.location.search);
				let code = searchParams.get('code');
				// console.log('getToken', getToken());
				console.log('code', code);
				if (!nonNull(code)) {
					return;
				}
				// let num = randomNum(1, 100000)
				// let uuid = num + Date.parse(new Date());
				// let userDate = {
				// 	userType: '1',
				// 	wxPhoneCode: code,
				// 	uuid: uuid
				// }


				wxLogin(code).then(res => {
					if (res.code === 200) {
						uni.setStorageSync('token', res.token)
						setToken(res.token)
						let url = window.location.href;
						let newUrl = url.split('?')[0];
						window.location.href = newUrl;

					}



				})
			},
		},
	};
</script>
<style scoped>
	.img-a {
		position: absolute;
		width: 100%;
		top: -280rpx;
		right: -100rpx;
	}

	.img-b {
		position: absolute;
		width: 50%;
		bottom: 0;
		left: -50rpx;
		margin-bottom: -200rpx;
	}

	.t-login {
		width: 600rpx;
		margin: 0 auto;
		font-size: 28rpx;
		color: #000;
	}

	.t-login button {
		font-size: 28rpx;
		background: #5677fc;
		color: #fff;
		height: 90rpx;
		line-height: 90rpx;
		border-radius: 50rpx;
		box-shadow: 0 5px 7px 0 rgba(86, 119, 252, 0.2);
	}

	.t-login input {
		padding: 0 20rpx 0 120rpx;
		height: 90rpx;
		line-height: 90rpx;
		margin-bottom: 50rpx;
		background: #f8f7fc;
		border: 1px solid #e9e9e9;
		font-size: 28rpx;
		border-radius: 50rpx;
	}

	.t-login .t-a {
		position: relative;
	}

	.t-login .t-a image {
		width: 40rpx;
		height: 40rpx;
		position: absolute;
		left: 40rpx;
		top: 28rpx;
		border-right: 2rpx solid #dedede;
		padding-right: 20rpx;
	}

	.t-login .t-b {
		text-align: left;
		font-size: 46rpx;
		color: #000;
		padding: 300rpx 0 120rpx 0;
		font-weight: bold;
	}

	.t-login .t-c {
		position: absolute;
		right: 22rpx;
		top: 22rpx;
		background: #5677fc;
		color: #fff;
		font-size: 24rpx;
		border-radius: 50rpx;
		height: 50rpx;
		line-height: 50rpx;
		padding: 0 25rpx;
	}

	.t-login .t-d {
		text-align: center;
		color: #999;
		margin: 80rpx 0;
	}

	.t-login .t-e {
		text-align: center;
		width: 250rpx;
		margin: 80rpx auto 0;
	}

	.t-login .t-g {
		float: left;
		width: 50%;
	}

	.t-login .t-e image {
		width: 50rpx;
		height: 50rpx;
	}

	.t-login .t-f {
		text-align: center;
		margin: 200rpx 0 0 0;
		color: #666;
	}

	.t-login .t-f text {
		margin-left: 20rpx;
		color: #aaaaaa;
		font-size: 27rpx;
	}

	.t-login .uni-input-placeholder {
		color: #000;
	}

	.cl {
		zoom: 1;
	}

	.cl:after {
		clear: both;
		display: block;
		visibility: hidden;
		height: 0;
		content: '\20';
	}
</style>