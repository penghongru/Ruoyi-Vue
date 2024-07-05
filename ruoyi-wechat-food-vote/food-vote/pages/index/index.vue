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
						<span>13</span>
						<br>
						<span class="typeface">选手</span>
					</uni-col>
					<uni-col :span="8">
						<span>13</span>
						<br>
						<span class="typeface">总票数</span>
					</uni-col>
					<uni-col :span="8">
						<span>13</span>
						<br>
						<span class="typeface">访问量</span>
					</uni-col>
				</uni-row>
			</view>
			<view class="search">
				<view style="margin-top: 20px;">
					<span>时间: 2024-07-03到2024-07-05</span>
				</view>
				<view style="margin-left: 14vw;margin-top: 6px;">
					<uni-row>
						<uni-col :span="6">倒计时:</uni-col>
						<uni-col :span="10">
							<uni-countdown :day="1" :font-size="18" :hour="2" :minute="30" :second="0"
								:show-colon="false" />
						</uni-col>
					</uni-row>
				</view>
				<view style="margin-top: 6px;">
					<uni-row :gutter="20">
						<uni-col :offset="1" :span="10">
							<view style="width: 60vw;">
								<uni-search-bar v-model="searchValue" cancelButton="none" placeholder="请输入选手编号或者名称"
									radius=100>
								</uni-search-bar>
							</view>
						</uni-col>
						<uni-col :offset="6" :span="6">
							<view style="padding-top: 9px;">
								<button class="searchButton" @click="onSearch">搜索</button>
							</view>

						</uni-col>
					</uni-row>

				</view>
				<view>
					<uni-row :gutter="20">
						<uni-col :offset="1" :span="22">
							<button class="subButton" @click="submit">报名</button>
						</uni-col>
					</uni-row>

				</view>
			</view>
			<view class="voteList">
				<uni-list>
					<uni-row :gutter="20">
						<uni-col :span="12">
							<uni-list-item>
								<view class="shopInformation">
									<view style="height: 15vh;border-radius: 10px 10px 10px 10px;">
										<cover-image mode="heightFix" src="../../static/41065.jpg"></cover-image>
										<span class="published-text">1号</span>
									</view>
									<span>幸福小吃店</span>
									<br>
									<span style="font-size: 20px; font-weight: 800;color: #E54D42;">539票</span>
									<button class="playerVote" @click="onPlayerVote">投票</button>
								</view>
							</uni-list-item>
						</uni-col>
						<uni-col :span="12">
							<uni-list-item>
								<view class="shopInformation">
									<view style="width: 100%;height: 15vh;">
										<cover-image mode="heightFix" src="../../static/41065.jpg"></cover-image>
										<span class="published-text">2号</span>
									</view>
									<span>幸福小吃店</span>
									<br>
									<span style="font-size: 20px; font-weight: 800;color: #E54D42;">539票</span>
									<button class="playerVote">投票</button>
								</view>
							</uni-list-item>
						</uni-col>
					</uni-row>


				</uni-list>


			</view>
			<view class="active">活动信息</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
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
			onSearch() {
				console.log('searchValue', this.searchValue);
			},
			submit() {
				uni.switchTab({
					url: "/pages/signUp/signUp"
				});
			},
			onPlayerVote() {
				uni.navigateTo({
					url: "/pages/vote/vote"
				})
			},


		}
	}
</script>

<style scoped>
	/* .content {
		display: flex;
		flex-direction: column;
		align-items: center;
		justify-content: center;
	} */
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

	.Statistics {
		width: 88vw;
		height: 10vh;
		align-content: center;
		margin-left: 5vw;
		background-color: #ffffff;
		border: 1px solid #F2F2F2;
		border-radius: 10px 10px 10px 10px;
		text-align: center;

	}

	.search {
		width: 88vw;
		height: 30vh;
		margin-top: 6px;
		align-content: center;
		margin-left: 5vw;
		background-color: #ffffff;
		border: 1px solid #F2F2F2;
		border-radius: 10px 10px 10px 10px;
		text-align: center;
	}

	.typeface {
		font-weight: bold;
	}

	.searchButton {
		/* margin-top: 10px; */
		height: 35px;
		line-height: 35px;
		margin-right: 10px;
		font-weight: bold;
		color: #ffffff;
		background-color: #3DC520;
		border-radius: 15px;
	}

	.subButton {
		margin-top: 6px;
		color: #ffffff;
		font-weight: bold;
		background-color: #E54D42;
		border-radius: 15px;
	}

	.voteList {
		/* display: flex; */
		/* 使用 flex 布局 */
		/* justify-content: space-between; */
		/* position: relative; */
		width: 88vw;
		height: 100%;
		margin-top: 6px;
		margin-left: 5vw;
		background-color: #ffffff;
		border: 1px solid #F2F2F2;
		border-radius: 10px 10px 10px 10px;
	}

	.shopInformation {
		position: relative;
		display: inline-block;
		width: 100%;
		margin-bottom: 10px;
		text-align: center;
		border: 1px solid #F2F2F2;
		border-radius: 10px 10px 10px 10px;
	}

	.playerVote {
		color: #ffffff;
		font-weight: bold;
		background-color: #E54D42;
	}

	.active {
		width: 88vw;
		height: 100%;
		margin-top: 6px;
		margin-left: 5vw;
		background-color: #ffffff;
		border: 1px solid #F2F2F2;
		border-radius: 10px 10px 10px 10px;
	}

	.shopInformation cover-image {

		border-radius: 10px 10px 0px 0px
	}

	.published-text {
		position: absolute;
		width: 35px;
		/* right: 48px; */
		left: 0px;
		background-color: #E54D42;
		border-radius: 10px 0px 0px 0px;
		top: 0px;
		font-size: 10px;
		color: #ffffff;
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