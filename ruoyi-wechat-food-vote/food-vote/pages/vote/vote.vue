<template>
	<view class="content">
		<view class="notice">
			<uni-notice-bar :speed="15" :text="noteList.notice" background-color="#9E9E9E9E" color="#FFFFFF"
				opacity="0.2" scrollable show-icon />
		</view>
		<view class="text-area" style="padding-bottom: 20vh;">
			<view class="banner">
				<swiper :duration="500" :interval="3000" autoplay="true" circular="true" easing-function="true"
					indicator-active-color="#fff" indicator-dots='true' @change="swiperChange"
					@transition="onSelectRotograph">
					<swiper-item v-for="(item, index) in bannerList" :key="index">
						<cover-image :src="item" mode="aspectFit"></cover-image>
					</swiper-item>
				</swiper>
			</view>
			<view class="Statistics">
				<uni-row :gutter="20" style="padding-top: 2vh;">
					<uni-col :span="8">
						<span class="typefaceFont">{{playerData.playerNo}}</span>
						<br>
						<span class="typeface">编号</span>
					</uni-col>
					<uni-col :span="8">
						<span
							class="typefaceFont">{{playerData.fakeNote + playerData.realNote  + playerData.totalDiamond * publicSettle.diamondProp}}</span>
						<br>
						<span class="typeface">票数</span>
					</uni-col>
					<uni-col :span="8">
						<span class="typefaceFont">{{dataObject.rank}}</span>
						<br>
						<span class="typeface">排名</span>
					</uni-col>
				</uni-row>
			</view>
			<view class="playerInformation">
				<view class="information">
					<h2>选手信息</h2>
					<h3 class="parameterName">名称</h3>
					<h3 class="argument">{{playerData.playerName}}</h3>
					<h3 class="parameterName">编号</h3>
					<h3 class="argument">{{playerData.playerNo}}</h3>
					<rich-text :nodes="playerData.introduce"></rich-text>
					<cover-image :src="playerData.imgUrl" mode="heightFix"></cover-image>
				</view>
			</view>
		</view>
		<l-floating-panel :content-draggable="contentDraggable" :anchors="anchors">
			<view class="footer" style="display: flex;flex-direction: column;">
				<div style="position:absolute; width: 100%;height: 12vh;">
					<div
						style="width: 100%;height: 5vh;background-color: lightgray;display: flex;flex-direction: row;align-items: center;justify-content: center;">
						<div style="
				margin-right: 15vw;
				border-radius: 3px;
				width: 20vw;
				height: 2.5vh; 
				display: flex;
				flex-direction: row;
				align-items: center;
				background-color: white;
				justify-content: center;" @click="onVoteClick">
							<image src="../../static/icon_note.png" style="width: 4vw;height: 4vw;"></image>
							<div style="color: black;font-size: 12px;color: gray;margin-left: 5px;">投票</div>
						</div>
						<div style="
				margin-left: 15vw;
				border-radius: 3px;
				width: 20vw;
				height: 2.5vh; 
				display: flex;
				flex-direction: row;
				align-items: center;
				background-color: white;
				justify-content: center;" @click="onVoteClick">
							<image src="../../static/icon_send_diamond.png" style="width: 4vw;height: 4vw;"></image>
							<div style="color: black;font-size: 12px;color: gray;margin-left: 5px;">感谢支持</div>
						</div>
					</div>
					<div @click="dialogConfirm"
						style="width: 20vw;height: 12vh;margin-top: -12vh;margin-left: 40vw;display: flex;flex-direction: column;align-items: center;">
						<image src="../../static/gift_background_1.png" style="width: 20vw;height: 20vw;"></image>
						<div style="color: black;font-size: 14px;color: gray;">送钻石</div>

					</div>
				</div>
				<uni-row :gutter="50" style="margin-top: 12vw;padding-bottom: 10px;">
					<uni-col :span="4" style="color: black; margin-left: 5vw;">
						<view @click="onNavigation(1)"><text class="iconfont icon-shouye"
								style="font-size: 30px;"></text>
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
		</l-floating-panel>
		<uni-popup ref="alertDialog" type="dialog">
			<uni-popup-dialog type="info" cancelText="好的" confirmText="送钻石" title="投票提醒" content="当前已无法再投普通票"
				@confirm="dialogConfirm" @close="dialogClose"></uni-popup-dialog>
		</uni-popup>
	</view>
</template>

<script>
	import {
		getVotingInformation,
	} from '../../api/note.js'
	import {
		getPlayerInformation,
		listPlayer
	} from '../../api/player.js';
	import {
		addRecord
	} from '../../api/record.js';
	import env from '../../utils/env.js';
	import {
		isNull,
		interceptString,
		getFirstPartBeforeComma
	} from '../../utils/verify.js'
	import {
		wxLogin
	} from '../../api/user.js';
	import {
		getToken
	} from "../../utils/auth.js";
	import {
		checkLogin,
		parseCode,
		setShareData
	} from '../../utils/wxUtils.js';
	import {
		getConfig
	} from '../../api/system_settle.js';
	export default {
		data() {
			return {
				anchors: [
					140,
				],
				contentDraggable: false,
				noteList: {
					title: null,
					joinStartDate: null,
					joinEndDate: null,
					noteStartDate: null,
					noteEndDate: null,
					personNoteMaxCount: null,
					personDayNoteMaxCount: null,
					personOneNoteMaxCount: null,
					needSure: null,
					notice: null,
					introduce: null,
					prizeSet: null,
					sortWeight: null,
					isAuto: null,
					isVisible: null,
					businessId: null,
					businessName: null,

				},
				PlayerProfile: {
					noteId: null,
					fakeNote: null, //票数
					ranking: null, //排名
					playerId: null,
				},
				gutter: 0,
				nvueWidth: 730,
				searchValue: null,
				bannerList: [],
				playerData: {},
				backColor: '',
				dataObject: {},
				shareData: {},
				publicSettle: {},
			}
		},
		onLoad(options) {
			const searchParams = new URLSearchParams(window.location.search);
			const code = searchParams.get('code');
			console.log('options', options);
			uni.setStorageSync('noteId', options.noteId);
			this.dataObject = {
				noteId: options.noteId,
				playerId: options.playerId,
				customerId: options.customerId,
			}
			this.dataObject.rank = options.rank;
			console.log('rank', this.dataObject.rank)
			parseCode(code, window.location.href, () => {
				this.votelist(this.dataObject)
			});
		},
		onShow() {
			this.getPublicSettle();
			checkLogin(window.location.href, () => {
				this.votelist(this.dataObject)
			})
		},
		methods: {
			getPublicSettle() {
				getConfig(102).then(res => {
					this.publicSettle = JSON.parse(res.data.configValue);
				})
			},
			dialogConfirm() {
				uni.navigateTo({
					url: '/pages/pay/index?playerData=' + encodeURIComponent(JSON.stringify(this.playerData))
				})
			},
			dialogClose() {

			},
			onVoteClick() {
				console.log(this.playerData);
				addRecord({
					playerId: this.playerData.playerId,
					noteId: this.playerData.noteId,
					playerName: this.playerData.playerName,
					customerId: this.dataObject.customerId,
				}).then(res => {
					console.log(res)
					uni.navigateTo({
						url: '/pages/vote_success/vote_success?playerData=' + encodeURIComponent(JSON
							.stringify(this.playerData))
					})
				}).catch(e => {
					this.messageText = '当前已无法再投普通票'
					this.$refs.alertDialog.open();
				})
			},
			votelist(dataObject) {
				var that = this;
				this.PlayerProfile = dataObject
				if (!isNull(dataObject.noteId)) {
					getVotingInformation(dataObject.noteId).then(res => {
						if (res.code === 200) {
							that.noteList = res.data
							that.bannerList = interceptString(res.data.banner)
							getPlayerInformation(dataObject.playerId).then(res => {
								that.playerData = res.data
								that.playerData.imgUrl = env.baseUrl + getFirstPartBeforeComma(res.data
									.face)
								that.playerData.face = env.baseUrl + getFirstPartBeforeComma(res.data.face)
								let shareData = {
									type: 'link',
									title: this.noteList.title, // 分享标题
									desc: this.noteList.notice, // 分享描述
									link: window.location.href, // 分享链接，该链接域名或路径必须与当前页面对应的公众号JS安全域名一致
									imgUrl: this.playerData.imgUrl, // 分享图标
									success: function() {
										console.log('配置分享成功')
									},
									fail: function(error) {
										console.log('配置分享失败', error)
									}
								}
								setShareData(shareData);
							})
						}
					})
				}
			},
			//轮播图切换修改背景色
			swiperChange(e) {
				// const index = e.detail.current;
				// this.backColor = this.bannerList[index].color;
			},
			onSelectRotograph() {},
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
		z-index: 100;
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

	.playerInformation .information rich-text {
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