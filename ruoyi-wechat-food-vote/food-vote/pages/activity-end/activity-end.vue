<template>
	<view class="content">

		<view class="notice">
			<uni-notice-bar :speed="30" background-color="#9E9E9E9E" color="#f7f7f7f7" scrollable show-icon text="本活动由同城点评网协同全国几千家本地权威新闻媒体共同联合举办，只要是 沧州市 都可以参与，活动全程免费参加，如想报名可在链接下方处报名或者添加官方微信报名即可，如遇到海报无法打开，请联系我们工作人员重新获取！！！！！
" />
		</view>
		<view class="tidings">
			<cover-image class='background' mode="aspectFill"
				src="../../static/activity/activity_end.jpg"></cover-image>
			<view class="tidingDetails">
				<span>活动已结束</span>
				<h2 style="color: #FFCC9D;margin-top: 10px; font-weight: bold;">热烈祝贺</h2>
				<image :src="avator" style="border-radius: 50%;width: 20vw;height: 20vw;margin-left: 20px;" />
				<h3 style="color: #FFF592;">九田家烧烤熏酱</h3>
				<span
					style="font-size: 18px; font-weight: bold; color: #FFCC9D;margin-top: 10px;margin-bottom: 10px;">夺得本次活动冠军</span>
				<br>
				<span style=" font-size:22px ; font-weight: bold;">前10名排行榜</span>
			</view>
			<view style="background-color: #FF7966;">

				<view style="display: flex;align-items: center;justify-content:center;height: 142px; width: 100vw;">
					<view style="margin-left: 10px;">
						<image :src="avator" style="border-radius: 50%;width: 20vw;height: 20vw;line-height: 20vw;" />
					</view>
					<view style="margin-left: 10px;font-weight: bold; color: #FFEFC5;">
						<span>陈家烧烤(京都购物广场店)</span>
						<br>
						<span>467票</span>
					</view>
					<view style="margin-left: 9vw;font-weight: bold; color: #FFEFC5;">
						<span>第2名</span>
					</view>
				</view>





			</view>

			<view style="background-color: #fff;margin-top: 20px;">

				<view style="text-align: center;margin-top: 18px; ">
					<image :src="image" mode="heightFix"
						style="object-fit: cover;height: 30vw; width: 30vw;margin-top: 20px;"></image>
				</view>
				<view style="text-align: center;margin-top: 10px;padding-bottom: 10px;">
					<span>温馨提示：请获奖选手联系客服完成兑奖事宜。</span>
				</view>
			</view>

		</view>



	</view>
</template>

<script>
	export default {
		data() {
			return {
				avator: '../../static/default_avator.png',
				image: '../../static/Customer.png',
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
		background-color: #E20212;
	}
</style>

<style scoped>
	.content {
		height: 100%;
		width: 100%;
	}

	.notice {
		position: sticky;
		left: 2px;
		top: 0px;
		z-index: 100;
	}

	.tidings {
		height: 80vh;
		width: 100%;
		position: absolute;
	}


	.background {
		width: 100%;
		height: 100%;
		background-size: contain;
		background-repeat: no-repeat;
		z-index: -1;
	}

	.tidings .tidingDetails {
		position: absolute;
		text-align: center;
		bottom: 10px;
		left: 50%;
		transform: translateX(-50%);

	}


	.prizeTop {
		text-align: center;
		background-color: #FF0000;
		width: 80vw;
		height: 300px;
		margin-left: 10vw;

	}

	.prizeBottom {
		ext-align: center;
		background-color: aliceblue;
		width: 80vw;
		height: 300px;
		margin-left: 10vw;
		margin-top: 10px;
		margin-bottom: 20px;
		border-radius: 15px;
	}
</style>