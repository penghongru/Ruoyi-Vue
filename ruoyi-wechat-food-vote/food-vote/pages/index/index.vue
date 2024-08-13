<template>
	<view class="content">
		<view class="notice">
			<uni-notice-bar :speed="15" :text="noteList.notice" background-color="#9E9E9E9E" color="#FFFFFF"
				opacity="0.2" scrollable show-icon />
		</view>
		<view style="width: 100%;">
			<view style="width: 100%;">
				<swiper :duration="500" :interval="3000" autoplay="true" circular="true" easing-function="true"
					indicator-active-color="#fff" indicator-dots='true' style="width: 100%;height: 28vh;">
					<swiper-item v-for="(item, index) in bannerList" :key="index">
						<cover-image :src="item" mode="aspectFit" style="width: 100%;height: 28vh;"></cover-image>
					</swiper-item>
				</swiper>
			</view>
			<view class="Statistics">
				<uni-row :gutter="20" style="padding-top: 2vh;">
					<uni-col :span="8">
						<span>{{playersNumber}}</span>
						<br>
						<span class="typeface">选手</span>
					</uni-col>
					<uni-col :span="8">
						<span>{{totalVotes}}</span>
						<br>
						<span class="typeface">总票数</span>
					</uni-col>
					<uni-col :span="8">
						<span>{{Math.round(totalVotes * 13.7564)}}</span>
						<br>
						<span class="typeface">访问量</span>
					</uni-col>
				</uni-row>
			</view>
			<view class="search">
				<view style="margin-top: 10px;">
					<span style="font-size: 14px;font-weight: 300;">时间:
						{{noteList.noteStartDate}}到{{noteList.noteEndDate}}</span>
				</view>
				<view style="margin-left: 14vw;margin-top: 5px;">
					<uni-row>
						<uni-col :span="6" style="font-size: 14px;color: gray;">倒计时:</uni-col>
						<uni-col :span="10">
							<uni-countdown :day="countdown.days" :font-size="14" :hour="countdown.hours"
								style="font-weight: 300;" :minute="countdown.minutes" :second="0" :show-colon="false" />
						</uni-col>
					</uni-row>
				</view>
				<view style="margin-top: 6px;">
					<uni-row :gutter="20">
						<uni-col :offset="1" :span="10">
							<view style="width: 60vw;">
								<uni-search-bar v-model="searchValue" cancelButton="none" placeholder="请输入选手编号或者名称"
									radius=100 @clear="clearAway">
								</uni-search-bar>
							</view>
						</uni-col>
						<uni-col :offset="6" :span="6">
							<view style="padding-top: 9px;">
								<button class="searchButton" @click="onSearch"
									style="font-size: 14px;font-weight: 300;">搜索</button>
							</view>
						</uni-col>
					</uni-row>
				</view>
				<view>
					<uni-row :gutter="20">
						<uni-col :offset="1" :span="22">
							<button class="subButton" @click="submit"
								style="font-size: 14px;font-weight: 300;">报名</button>
						</uni-col>
					</uni-row>
				</view>
			</view>
			<view class="voteList">
				<uni-row :gutter="20">
					<uni-col v-for="(player,index) in playerList" :key="index" :span="12"
						style="margin-bottom: 10px;margin-top: 10px;">
						<uni-row :gutter="0" style="height: 32vh; background-color: white;">
							<uni-col :span="24">
								<view class="shopInformation" @click="onPlayerVote(player,index+1)">
									<view style="height: 15vh;border-radius: 10px 10px 10px 10px;">
										<cover-image :src="player.face" style="width: 100%;height: 20vh;"></cover-image>
										<span class="published-text">{{player.playerNo}}号</span>
									</view>
								</view>
							</uni-col>
							<uni-col :span="24">
								<div style="display: flex;flex-direction: column;align-items: center;">
									<div style="
									font-size: 14px;
									overflow: hidden;
									-webkit-line-clamp: 1;
									text-overflow: ellipsis;
									display: -webkit-box;
									-webkit-box-orient: vertical; 
									color: gray;">{{player.playerName}}</div>
								</div>
							</uni-col>
							<uni-col :span="24">
								<div style="display: flex;flex-direction: column;align-items: center;">
									<span
										style="
										font-size: 16px;
										color: #E54D42;">{{player.fakeNote + player.realNote + player.totalDiamond * publicSettle.diamondProp}}票</span>
								</div>
							</uni-col>
							<uni-col :span="24">
								<button class="playerVote" @click.stop="justNote(player,index+1)"
									style="font-size: 14px;font-weight: 300;border-radius: 0px 0px 10px 10px;">投票</button>
							</uni-col>
						</uni-row>
					</uni-col>
				</uni-row>
			</view>
			<view class="active">
				<rich-text :nodes="formatRichText(noteList.introduce)"></rich-text>
			</view>
		</view>

		<uni-popup ref="alertDialog" type="dialog">
			<uni-popup-dialog type="info" cancelText="好的" confirmText="送钻石" title="投票提醒" content="当前已无法再投普通票"
				@confirm="dialogConfirm" @close="dialogClose"></uni-popup-dialog>
		</uni-popup>
	</view>
</template>

<script>
	import {
		setToken,
		getToken
	} from '../../utils/auth.js';
	import {
		isNull,
		interceptString,
		getFirstPartBeforeComma
	} from '../../utils/verify.js';
	import {
		calculateDifference,
		addTimeToDateString,
		getLocalTime
	} from '../../utils/time_util.js';
	import {
		getVotingInformation,
		listNote
	} from '../../api/note.js';
	import env from '../../utils/env.js';
	import {
		getPlayerList
	} from '../../api/player.js';

	import {
		getUserInfo
	} from '../../api/user.js'
	import {
		wxLogin
	} from '../../api/user.js';
	import {
		addRecord
	} from "../../api/record";
	import {
		nonNull
	} from '../../utils/verify.js';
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
				isLogin: false,
				currentPlayer: {},
				messageText: '',
				noteErrorMsg: '',
				carouselTitle: '',
				gutter: 0,
				nvueWidth: 730,
				searchValue: null,
				viewPages: null,
				totalVotes: 0,
				playersNumber: 0,
				// 假设这些是已定义的常量
				MAX_PAGE_SIZE: 100000, // 优化分页大小
				DURATION: 2000,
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
					totalNote: null,
					introduce: null,
					prizeSet: null,
					sortWeight: null,
					isAuto: null,
					isVisible: null,
					businessId: null,
					businessName: null,
				},
				userInfo: {},
				countdown: {
					days: null,
					hours: null,
					minutes: null,
				},
				bannerList: [],
				playerList: [],
				backColor: '',
				publicSettle: {},
			};
		},
		onLoad() {
			let that = this;
			const searchParams = new URLSearchParams(window.location.search);
			const code = searchParams.get('code');
			parseCode(code, window.location.href, () => {
				that.initUserInfo();
				that.loadVotingInformation();
			});
			const noteId = searchParams.get('noteId');
			// 增加了对noteIdValue的校验，确保其为安全有效的值
			if (noteId && /^[a-zA-Z0-9\-_]+$/.test(noteId)) {
				uni.setStorageSync('noteId', noteId);
			}
		},
		onShow() {
			let that = this;
			checkLogin(window.location.href, () => {
				this.getPublicSettle();
				that.initUserInfo();
				that.loadVotingInformation();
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
					url: '/pages/pay/index?playerData=' + encodeURIComponent(JSON.stringify(this.currentPlayer))
				})
			},
			dialogClose() {

			},
			initUserInfo() {
				getUserInfo().then(res => {
					this.userInfo = res.data;
				})
			},
			justNote(player, index) {
				addRecord({
					playerId: player.playerId,
					noteId: player.noteId,
					playerName: player.playerName,
					customerId: this.userInfo.userId,
				}).then(res => {
					uni.navigateTo({
						url: '/pages/vote_success/vote_success?playerData=' + encodeURIComponent(JSON
							.stringify(player))
					})
				}).catch(e => {
					this.currentPlayer = player;
					this.messageText = '当前已无法再投普通票'
					this.$refs.alertDialog.open();
				})
			},
			loadVotingInformation() {
				const noteId = uni.getStorageSync('noteId');
				try {
					getVotingInformation(noteId).then(res => {
						uni.setStorageSync('carouselTitle', res.data.notice);
						console.log('res', res);
						if (res.code === 200) {
							if (res.data && res.data.isVisible === 'N') {
								uni.showToast({
									title: '请确认活动是否存在!',
									icon: 'none',
									duration: this.DURATION,
								});
								return;
							}
							var now = getLocalTime();
							res.data.noteEndDate = res.data.noteEndDate.replaceAll('-', '/')
							var endDate = new Date(res.data.noteEndDate);
							if (res.data && Date.parse(now) > Date.parse(endDate)) {
								uni.navigateTo({
									url: '/pages/activity-end/activity-end',
								});
								return;
							}
							getPlayerList(noteId).then(resPlayer => {
								this.processPlayers(resPlayer.rows);
							})
							this.noteList = res.data;
							this.processBanner(res.data.banner);
							this.processEndDate(res.data.noteEndDate);
							let shareData = {
								type: 'link',
								title: this.noteList.title, // 分享标题
								desc: this.noteList.notice, // 分享描述
								link: window.location.href, // 分享链接，该链接域名或路径必须与当前页面对应的公众号JS安全域名一致
								imgUrl: this.bannerList[0],
							}
							setShareData(shareData);
						}
					})
				} catch (error) {}
			},
			processBanner(banner) {
				let imgUrList = interceptString(banner);
				this.bannerList = imgUrList;
			},
			processEndDate(noteEndDate) {
				if (noteEndDate) {
					let noteEndDateObj = addTimeToDateString(noteEndDate);
					const difference = calculateDifference(noteEndDateObj);
					this.countdown = difference;
				}
			},
			processPlayers(players) {
				let totalVotes = 0;
				let playerList = players.sort((a, b) => (b.fakeNote + b.realNote + b.totalDiamond * this.publicSettle
					.diamondProp) - (a.fakeNote + a.realNote + a.totalDiamond * this.publicSettle.diamondProp));
				playerList = playerList.filter(item => '4' !== item.status)
				for (let i = 0; i < playerList.length; i++) {
					if (!isNaN(playerList[i].fakeNote)) { // 确保fakeNote是数字
						playerList[i].face = env.baseUrl + getFirstPartBeforeComma(playerList[i].face);
						totalVotes += playerList[i].fakeNote + (playerList[i].realNote || 0);
						playerList[i].ranking = i + 1;
					}
				}
				console.log("playerList", playerList)
				this.totalVotes = totalVotes;
				this.playersNumber = playerList.length;
				var new_arr = playerList.filter(item => item.status !== '4');
				this.playerList = new_arr;
			},
			clearAway() {
				this.loadVotingInformation();
			},
			onSearch() {
				let searchValue = this.searchValue.trim();
				if (isNull(searchValue)) {
					return;
				}
				let playerList = this.playerList.filter(item =>
					item.playerNo.toString() === searchValue || item.playerName === searchValue
				);
				if (playerList.length === 0) {
					return uni.showToast({
						title: `未找到编号${searchValue}为或名称为${searchValue}的选手`,
						icon: 'none',
						duration: 2000,
					});
				}
				this.playerList = playerList;
			},
			submit() {
				uni.switchTab({
					url: "/pages/signUp/signUp",
				});
			},
			onPlayerVote(player, index) {
				if (!getToken()) {
					this.getWechatCode()
					return;
				}
				uni.navigateTo({
					url: "/pages/vote/vote?noteId=" + player.noteId + '&playerId=' + player.playerId +
						'&customerId=' + this.userInfo.userId + '&rank=' + player.ranking,
				});
			},
			formatRichText(html) { // 富文本内容格式化
				return html && html.replace(/<img[^>]*>/gi, function(match, capture) {
					return match.replace(/style=".*"/gi, '').replace(/style='.*'/gi, '')
				}).replace(/\<img/gi, '<img style="width:100%;"').replace(/  /g,
					'<span style="margin-left: 8px"></span>')
			},
		},
	};
</script>

<style scoped>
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

	.popup-content {
		display: flex;
		padding: 20px;
		align-items: center;
		justify-content: center;
		background-color: #fff;

	}

	.search {
		width: 88vw;
		height: 24vh;
		margin-top: 6px;
		align-content: center;
		margin-left: 5vw;
		background-color: #ffffff;
		border: 1px solid #F2F2F2;
		border-radius: 10px 10px 10px 10px;
		text-align: center;
	}

	.typeface {
		color: gray;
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
		width: 88vw;
		height: 100%;
		margin-top: 6px;
		margin-left: 5vw;
		background-color: #ffffff;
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
		width: 40px;
		/* right: 48px; */
		left: 0px;
		background-color: #E54D42;
		border-radius: 10px 0px 0px 0px;
		top: 0px;
		font-size: 10px;
		color: #ffffff;
	}

	.title {
		font-size: 36rpx;
		color: #8f8f94;
	}
</style>