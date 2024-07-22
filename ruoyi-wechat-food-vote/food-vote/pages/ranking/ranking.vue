<template>
	<view class="content">

		<view class="notice">
			<uni-notice-bar show-icon scrollable :speed="30" background-color="#9E9E9E9E" color="#f7f7f7f7" text="本活动由同城点评网协同全国几千家本地权威新闻媒体共同联合举办，只要是 沧州市 都可以参与，活动全程免费参加，如想报名可在链接下方处报名或者添加官方微信报名即可，如遇到海报无法打开，请联系我们工作人员重新获取！！！！！
" />
		</view>
		<view>
			<cover-image class='background' mode="aspectFill" src="../../static/paihan_top.png"></cover-image>
		</view>
		<view class="prizeTop">
			<h3 style="color: red;text-align: center;">排名</h3>
			<view>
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

<style scoped>
	.notice {
		position: sticky;
		z-index: 100;
		top: 0;
	}

	.background {
		width: 100%;
		height: 300px;
		margin-top: -30px;
		background-color: #3FE5FC;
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
</style>