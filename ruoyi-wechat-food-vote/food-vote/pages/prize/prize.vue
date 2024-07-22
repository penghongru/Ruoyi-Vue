<template>
	<view class="content">

		<view class="notice">
			<uni-notice-bar show-icon scrollable :speed="30" background-color="#9E9E9E9E" color="#f7f7f7f7" text="本活动由同城点评网协同全国几千家本地权威新闻媒体共同联合举办，只要是 沧州市 都可以参与，活动全程免费参加，如想报名可在链接下方处报名或者添加官方微信报名即可，如遇到海报无法打开，请联系我们工作人员重新获取！！！！！
" />
		</view>
		<view>
			<cover-image class='background' mode="aspectFill" src="../../static/prize_top.png"></cover-image>
		</view>
		<view class="prizeTop">
			<h3 style="color: red;text-align: center;">活动奖品</h3>
			<view>
				<text>2222222222</text>
			</view>
		</view>
		<view class="prizeBottom">
			<view style="margin-left: 2vw; margin-top: 10px;">
				<text>2222222222</text>
			</view>

			<view style="margin-left: 2vw; margin-top: 10px;">
				<text>2222222222</text>
			</view>
		</view>

	</view>
</template>

<script>
	export default {
		data() {
			return {

			}
		},
		methods: {

		}
	}
</script>

<style>
	page {
		width: 100%;
		height: 100%;
		margin-top: -20px;
		background-color: #F68902;
	}
</style>

<style scoped>
	.notice {
		position: sticky;
		top: 0;
		z-index: 100;
		/* 或者其它相应的距离值 */
	}

	.background {
		width: 100%;
		height: 300px;
		background-size: contain;
		background-repeat: no-repeat;
		z-index: -1;
	}

	.prizeTop {
		text-align: center;
		background-color: aliceblue;
		width: 80vw;
		height: 300px;
		margin-left: 10vw;
		border-radius: 15px;
	}

	.prizeBottom {
		text-align: center;
		background-color: aliceblue;
		width: 80vw;
		height: 300px;
		margin-left: 10vw;
		margin-top: 10px;
		margin-bottom: 20px;
		border-radius: 15px;
	}

	/* .activity {
		background-image: url(../../static/prize_top.png);
		width: 100vw;
		height: 300px;
		margin-top: -2px;
		background-size: contain;
		background-repeat: no-repeat;
		vertical-align: middle;
		background-position: top;
	} */
</style>