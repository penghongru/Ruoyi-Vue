<template>
	<view class="content">
		<view class="notice">
			<uni-notice-bar show-icon scrollable :speed="30" background-color="#9E9E9E9E" color="#f7f7f7f7" text="本活动由同城点评网协同全国几千家本地权威新闻媒体共同联合举办，只要是 沧州市 都可以参与，活动全程免费参加，如想报名可在链接下方处报名或者添加官方微信报名即可，如遇到海报无法打开，请联系我们工作人员重新获取！！！！！
" />
		</view>
		<view class="text-area">
			<text class="title">{{title}}</text>
			<uni-badge text="50"></uni-badge>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				title: 'Hello'
			}
		},
		onLoad(option) {
			let noteId = option.noteId;
		},
		methods: {

		}
	}
</script>

<style>
	/* .content {
		display: flex;
		flex-direction: column;
		align-items: center;
		justify-content: center;
	} */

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