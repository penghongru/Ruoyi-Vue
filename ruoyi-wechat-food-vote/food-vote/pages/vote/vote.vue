<template>
	<view class="content">
		<view class="notice">
			<uni-notice-bar :speed="30" background-color="#9E9E9E9E" color="#FFFFFF" opacity="0.2" scrollable show-icon
				text="本活动由同城点评网协同全国几千家本地权威新闻媒体共同联合举办，只要是 沧州市 都可以参与，活动全程免费参加，如想报名可在链接下方处报名或者添加官方微信报名即可，如遇到海报无法打开，请联系我们工作人员重新获取！！！！！
" />
		</view>
		<view class="text-area">


			<view class="banner">
				<swiper :duration="500" :interval="3000" autoplay="true" circular="true" easing-function="true"
					indicator-active-color="#fff" indicator-dots='true' @change="swiperChange"
					@transition="onSelectRotograph">
					<!-- <swiper-item v-for="(item, index) in bannerList" :key="index">
						<image :src="item.url"></image>
					</swiper-item> -->
					<swiper-item>
						<view>22222</view>
					</swiper-item>
					<swiper-item>
						<view>333333</view>
					</swiper-item>
					<swiper-item>
						<view>4444444</view>
					</swiper-item>
				</swiper>
			</view>
			<view class="Statistics">
				<uni-row :gutter="20" style="padding-top: 2vh;">
					<uni-col :span="8">
						<span class="typefaceFont">3</span>
						<br>
						<span class="typeface">编号</span>
					</uni-col>
					<uni-col :span="8">
						<span class="typefaceFont">132</span>
						<br>
						<span class="typeface">票数</span>
					</uni-col>
					<uni-col :span="8">
						<span class="typefaceFont">1</span>
						<br>
						<span class="typeface">排名</span>
					</uni-col>
				</uni-row>
			</view>
			<view class="playerInformation">
				<view class="information">
					<h2>选手信息</h2>
					<h3 class="parameterName">名称</h3>
					<h3 class="argument">九田家烧烤熏酱</h3>
					<h3 class="parameterName">编号</h3>
					<h3 class="argument">46号</h3>
					<span>阜新市细河区龙泽雅苑西门西北170米</span>
					<cover-image src="../../static/41065.jpg"></cover-image>
				</view>


			</view>

		</view>

		<view class="footer">
			<button type="primary">提交</button>

			<uni-row :gutter="50" style="margin-top: 20px;padding-bottom: 10px;">
				<uni-col :span="4" style="color: black; margin-left: 5vw;">
					<view @click="onNavigation(1)"><text class="iconfont icon-shouye" style="font-size: 30px;"></text>
						<br>
						<span>首页</span>
					</view>


				</uni-col>

				<uni-col :span="4" style="color: black;margin-left: 2vw;">
					<view @click="onNavigation(2)">
						<text class="iconfont icon-mn_paiming" style="font-size: 30px;"></text>
						<br>
						<span>排名</span>
					</view>

				</uni-col>
				<uni-col :span="4" style="color: black;margin-left: 2vw;">
					<view @click="onNavigation(3)">
						<text class="iconfont icon-jiangpin01-L" style="font-size: 30px;"></text>
						<br>
						<span>奖杯</span>
					</view>

				</uni-col>
				<uni-col :span="4" style="color: black;margin-left: 2vw;">
					<view @click="onNavigation(4)">
						<text class="iconfont icon-icon_tianjia" style="font-size: 30px;"></text>
						<br>
						<span>报名</span>
					</view>

				</uni-col>
				<uni-col :span="4" style="color: black;margin-left: 2vw;">
					<view @click="onNavigation(5)">
						<text class="iconfont icon-kefu" style="font-size: 30px;"></text>
						<br>
						<span>客服</span>
					</view>

				</uni-col>

			</uni-row>

		</view>
	</view>
</template>

<script>
	export default {

		data() {
			return {

				selIndex: "0",
				gutter: 0,
				nvueWidth: 730,
				searchValue: null,
				bannerList: [{
						url: 'https://img-blog.csdnimg.cn/37fa214c6c744e4ba0fcb2233017c8f4.png',
						color: 'red'
					},
					{
						url: 'https://img-blog.csdnimg.cn/8717f0e8d2b64efebcdc9c506a39bd61.png',
						color: 'green'
					},
					{
						url: 'https://img-blog.csdnimg.cn/ae94ba1d709744e2a6e36eb7d981f0a9.png',
						color: 'blue'
					},
					{
						url: 'https://img-blog.csdnimg.cn/6cc01905e7e942bdadb574af1079ae15.png',
						color: '#F0AD4E'
					}
				],
				backColor: '',
			}
		},
		onLoad(option) {
			let noteId = option.noteId;
		},
		mounted() {
			this.backColor = this.bannerList[0].color;
		},

		methods: {
			//轮播图切换修改背景色
			swiperChange(e) {
				// const index = e.detail.current;
				// this.backColor = this.bannerList[index].color;
			},
			onSelectRotograph() {

			},
			// 按钮点击事件
			menuClick(tag) {
				// 点击序列赋值
				this.selIndex = tag;

			},
			onNavigation(type) {
				if (type === 1) {
					uni.switchTab({
						url: '/pages/index/index'
					})
				} else if (type === 2) {
					uni.switchTab({
						url: '/pages/ranking/ranking'
					})
				} else if (type === 3) {
					uni.switchTab({
						url: '/pages/prize/prize'
					})
				} else if (type === 4) {
					uni.switchTab({
						url: '/pages/signUp/signUp'
					})
				} else if (type === 5) {
					uni.switchTab({
						url: '/pages/complain/complain'
					})
				} else {
					return
				}

			}




		}
	}
</script>

<style scoped>
	.content {
		width: 100%;
		height: 100%;
		flex: auto;
		/* background-color: #8f8f94; */
	}

	.notice {
		position: sticky;
		top: 0;
	}

	.logo {
		height: 200rpx;
		width: 200rpx;
		margin-top: 200rpx;
		margin-left: auto;
		margin-right: auto;
		margin-bottom: 50rpx;
	}

	.banner {
		border-bottom: 1px solid #ffffff;
	}

	.Statistics {
		width: 88vw;
		height: 10vh;
		margin-top: 15px;
		align-content: center;
		margin-left: 5vw;
		background-color: #ffffff;
		border: 1px solid #F2F2F2;
		border-radius: 10px 10px 10px 10px;
		text-align: center;

	}

	.playerInformation {
		width: 88vw;
		height: 70vh;
		margin-top: 15px;
		align-content: center;
		margin-left: 5vw;
		background-color: #ffffff;
		border: 1px solid #F2F2F2;
		border-radius: 10px 10px 10px 10px;
		/* text-align: center; */
	}

	.playerInformation .information {
		margin-left: 5px;
		margin-right: 5px;
	}

	.playerInformation .information cover-image {
		width: 100%;
		height: 40vh;
		object-fit: cover;
		mode: heightFix;
	}

	.playerInformation .information h2 {
		color: #E54D42;
		font-weight: bold;
		text-align: center;
	}

	.playerInformation .information .parameterName {
		color: #E54D42;
		font-weight: bold;
	}

	.playerInformation .information .argument {
		margin-bottom: 10px;
	}

	.playerInformation .information span {
		color: #8f8f94;

	}

	.typefaceFont {
		font-size: 20px;
		color: #E54D42;
	}

	.typeface {
		font-weight: bold;
	}

	.footer {
		color: #fff;
		background-color: #ffffff;
		/* line-height: 100rpx; */
		flex: 0 0 100rpx;
		/* 不放大不缩小固定100rpx */
	}

	.footer span {
		color: #8f8f94;
	}


	/* 	.text-area {
		display: flex;
		justify-content: center;
	} */

	.title {
		font-size: 36rpx;
		color: #8f8f94;
	}
</style>