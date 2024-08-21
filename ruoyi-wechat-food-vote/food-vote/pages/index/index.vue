<template>
	<view class="content">
		<view class="notice">
			<uni-notice-bar :speed="15" :text="noteInfo.notice" background-color="#9E9E9E9E" color="#FFFFFF"
				opacity="0.2" scrollable show-icon />
		</view>
		<view style="width: 100%;">
			<view style="width: 100%;">
				<swiper :duration="500" :interval="3000" autoplay="true" circular="true" easing-function="true"
					indicator-active-color="#fff" indicator-dots='true' style="width: 100%;height: 28vh;">
					<swiper-item v-for="(item, index) in noteInfo?.banner" :key="index">
						<cover-image :src="item" mode="aspectFit" style="width: 100%;height: 28vh;"></cover-image>
					</swiper-item>
				</swiper>
			</view>
			<view class="Statistics">
				<uni-row :gutter="20" style="padding-top: 2vh;">
					<uni-col :span="8">
						<span>{{ noteInfo?.playerCount }}</span>
						<br>
						<span class="typeface">选手</span>
					</uni-col>
					<uni-col :span="8">
						<span>{{ noteInfo?.totalNote }}</span>
						<br>
						<span class="typeface">总票数</span>
					</uni-col>
					<uni-col :span="8">
						<span>{{ Math.round(noteInfo?.totalNote * 13.7564) }}</span>
						<br>
						<span class="typeface">访问量</span>
					</uni-col>
				</uni-row>
			</view>
			<view class="search">
				<view style="margin-top: 10px;">
					<span style="font-size: 14px;font-weight: 300;">时间:
						{{ noteInfo.noteStartDate }}到{{ noteInfo.noteEndDate }}</span>
				</view>
				<view style="margin-left: 14vw;margin-top: 5px;">
					<uni-row>
						<uni-col :span="6" style="font-size: 14px;color: gray;">倒计时:</uni-col>
						<uni-col :span="10">
							<uni-countdown :day="noteInfo.countDown.days" :font-size="14"
								:hour="noteInfo.countDown.hours" style="font-weight: 300;"
								:minute="noteInfo.countDown.minutes" :second="noteInfo.countDown.seconds"
								:show-colon="false" />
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
									style="font-size: 14px;font-weight: 300;">搜索
								</button>
							</view>
						</uni-col>
					</uni-row>
				</view>
				<view>
					<uni-row :gutter="20">
						<uni-col :offset="1" :span="22">
							<button class="subButton" @click="submit" style="font-size: 14px;font-weight: 300;">报名
							</button>
						</uni-col>
					</uni-row>
				</view>
			</view>
			<view class="voteList">
				<uni-row :gutter="20">
					<uni-col v-for="(player,index) in noteInfo.playerList" :key="index" :span="12"
						style="margin-bottom: 10px;margin-top: 10px;">
						<uni-row :gutter="0" style="height: 32vh; background-color: white;">
							<uni-col :span="24">
								<view class="shopInformation" @click="onPlayerVote(player,index+1)">
									<view style="height: 15vh;border-radius: 10px 10px 10px 10px;">
										<cover-image :src="player.face" style="width: 100%;height: 20vh;"></cover-image>
										<span class="published-text">{{ player.playerNo }}号</span>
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
									color: gray;">{{ player.playerName }}
									</div>
								</div>
							</uni-col>
							<uni-col :span="24">
								<div style="display: flex;flex-direction: column;align-items: center;">
									<span style="
										font-size: 16px;
										color: #E54D42;">{{ player.totalNote }}票</span>
								</div>
							</uni-col>
							<uni-col :span="24">
								<button class="playerVote" @click.stop="justNote(player,index+1)"
									style="font-size: 14px;font-weight: 300;border-radius: 0px 0px 10px 10px;">投票
								</button>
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
		getToken
	} from '../../utils/auth.js';
	import {
		getFirstPartBeforeComma,
		interceptString,
		isNull
	} from '../../utils/verify.js';
	import {
		calculateDifference,
		getLocalTime
	} from '../../utils/time_util.js';
	import {
		getVotingInformation
	} from '../../api/note.js';
	import env from '../../utils/env.js';
	import {
		getPlayerList
	} from '../../api/player.js';

	import {
		getUserInfo
	} from '../../api/user.js'
	import {
		addRecord
	} from "../../api/record";
	import {
		setShareData
	} from '../../utils/wxUtils.js';
	import {
		getConfig
	} from '../../api/system_settle.js';
	import {
		checkUserLogin,
		reactWxCode,
		startLogin
	} from "../../utils/login_utils";
	import {
		refreshNoteInfo,
		refreshUserInfo
	} from '../../utils/data_holder.js';
	import {
		jump2NoteResultPage,
		jump2PayPage,
		jump2PlayerPage
	} from '../../utils/page_utils.js';

	export default {
		data() {
			return {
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
				userInfo: {},
				playerList: [],
				backColor: '',
				publicSettle: {},
				noteInfo: {},
			};
		},
		onLoad() {
			const searchParams = new URLSearchParams(window.location.search);
			uni.setStorageSync('wxCode', searchParams.get('code'));
			reactWxCode();
			if (!checkUserLogin()) {
				startLogin(window.location.href);
			} else {
				uni.setStorageSync("noteId", searchParams.get('noteId'));
				this.initial();
			}
		},
		onShow() {},
		methods: {
			async initial() {
				this.noteInfo = await refreshNoteInfo();
				if (this.noteInfo && this.noteInfo.isVisible === 'N') {
					uni.showToast({
						title: '请确认活动是否存在!',
						icon: 'none',
						duration: this.DURATION,
					});
					return;
				}
				var now = getLocalTime();
				this.noteInfo.noteEndDate = this.noteInfo.noteEndDate.replaceAll('-', '/')
				var endDate = new Date(this.noteInfo.noteEndDate);
				if (this.noteInfo && Date.parse(now) > Date.parse(endDate)) {
					uni.navigateTo({
						url: '/pages/activity-end/activity-end',
					});
					return;
				}
				this.userInfo = await refreshUserInfo();
				setShareData({
					type: 'link',
					title: this.noteInfo.title, // 分享标题
					desc: this.noteInfo.notice, // 分享描述
					link: window.location.href, // 分享链接，该链接域名或路径必须与当前页面对应的公众号JS安全域名一致
					imgUrl: this.noteInfo.banner[0],
				});
			},
			dialogConfirm() {
				jump2PayPage(this.currentPlayer);
			},
			dialogClose() {

			},
			justNote(player, index) {
				addRecord({
					playerId: player.playerId,
					noteId: player.noteId,
					playerName: player.playerName,
					customerId: this.userInfo.userId,
				}).then(res => {
					jump2NoteResultPage(player)
				}).catch(e => {
					this.currentPlayer = player;
					this.messageText = '当前已无法再投普通票'
					this.$refs.alertDialog.open();
				})
			},
			clearAway() {
				this.initial();
			},
			onSearch() {
				let searchValue = this.searchValue.trim();
				if (isNull(searchValue)) {
					return;
				}
				let playerList = this.noteInfo.playerList.filter(item =>
					item.playerNo.toString() === searchValue || item.playerName === searchValue
				);
				if (playerList.length === 0) {
					return uni.showToast({
						title: `未找到编号${searchValue}为或名称为${searchValue}的选手`,
						icon: 'none',
						duration: 2000,
					});
				}
				this.noteInfo.playerList = playerList;
			},
			submit() {
				uni.switchTab({
					url: "/pages/signUp/signUp",
				});
			},
			onPlayerVote(player, index) {
				jump2PlayerPage(player);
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