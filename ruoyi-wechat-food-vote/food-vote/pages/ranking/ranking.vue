<template>
	<view class="content">

		<view class="notice">
			<uni-notice-bar :speed="30" :text="notice" background-color="#9E9E9E9E" color="#FFFFFF" opacity="0.2"
				scrollable show-icon />
		</view>
		<view>
			<cover-image class='background' mode="aspectFill" src="../../static/paihan_top.png"></cover-image>
		</view>
		<view class="prizeTop">
			<view>
				<uni-list :border="true">
					<div v-for="(item, index) in playerList" :key="index">
						<uni-row :gutter="1" style="padding-top: 10px;" @click="onPlayerVote(item)">
							<uni-col :span="4">
								<image style="border-radius: 50%;width: 18vw;height: 18vw;" :src="item.face"></image>
							</uni-col>
							<uni-col :span="15" style="padding-left: 30px;margin-top: 10px;">
								<uni-row :gutter="20">
									<uni-col :span="24">
										<span style="font-size: 18px;float: left;">{{item.playerName}}</span>
									</uni-col>
									<uni-col :span="24">
										<span
											style="font-size: 12px;color: steelblue;margin-top: 10px;float: left;">{{item.TotalPlayerVotes}}</span>
									</uni-col>
								</uni-row>
							</uni-col>
							<uni-col :span="5" style="margin-top: 10px;">
								<div
									style="display: flex;flex-direction: column;padding-right: 10px;align-items: center;">
									<image style="width: 8vw;height: 8vw;" src="../../static/paihan_one.png"
										v-if="item.ranking === 1"></image>
									<image style="width: 8vw;height: 8vw;" src="../../static/paihan_two.png"
										v-if="item.ranking === 2"></image>
									<image style="width: 8vw;height: 8vw;" src="../../static/paihan_three.png"
										v-if="item.ranking === 3"></image>
									<span style="margin-top: 10px;">{{item.ranking}}</span>
								</div>
							</uni-col>
							<uni-col :span="24" style="margin-top: 10px;">
								<div style="width: 100%;height: 1px;background-color: lightgray;"></div>
							</uni-col>
						</uni-row>
					</div>
				</uni-list>
			</view>
		</view>
	</view>
</template>

<script>
	import {
		isNull,
		interceptString,
		getFirstPartBeforeComma
	} from '../../utils/verify.js';
	import {
		getVotingInformation,
		listNote
	} from '../../api/note.js';
	import {
		getPlayerList,
		listPlayer
	} from '../../api/player.js';
	import env from '../../utils/env.js';
	import {
		getUserInfo
	} from '../../api/user.js'
	import {
		getConfig
	} from '../../api/system_settle.js';
	export default {
		data() {
			return {
				userInfo: {},
				playerList: [],
				avator: '../../static/default_avator.png',
				MAX_PAGE_SIZE: 100000, // 优化分页大小
				notice: null,
				publicSettle: {},
			}
		},
		onShow() {
			this.getPublicSettle();
			this.initUserInfo();
			this.loadVotingInformation()
		},
		methods: {
			getPublicSettle() {
				getConfig(102).then(res => {
					this.publicSettle = JSON.parse(res.data.configValue);
				})
			},
			initUserInfo() {
				getUserInfo().then(res => {
					this.userInfo = res.data;
				})
			},
			onPlayerVote(player) {
				uni.navigateTo({
					url: "/pages/vote/vote?noteId=" + player.noteId + '&playerId=' + player.playerId +
						'&customerId=' + this.userInfo.userId + '&rank=' + player.ranking,
				});
			},
			async loadVotingInformation() {
				const noteId = uni.getStorageSync('noteId');
				this.notice = uni.getStorageSync('carouselTitle');
				const resPlayers = await getPlayerList(noteId);
				this.processPlayers(resPlayers.rows);
			},
			processPlayers(players) {
				let data = players.sort((a, b) => (b.fakeNote + b.realNote + (b.totalDiamond || 0) * this.publicSettle.diamondProp) - (a.fakeNote + a.realNote + (a.totalDiamond || 0) * this.publicSettle.diamondProp));
				data = data.filter(item => '4' !== item.status)
				for (let i = 0; i < data.length; i++) {
					let TotalPlayerVotes = 0
					if (!isNaN(data[i].fakeNote)) { // 确保fakeNote是数字
						data[i].face = env.baseUrl + getFirstPartBeforeComma(data[i].face);
						TotalPlayerVotes += data[i].fakeNote;
						TotalPlayerVotes += (data[i].realNote || 0);
						TotalPlayerVotes += ((data[i].totalDiamond || 0) *  this.publicSettle.diamondProp);
						data[i].ranking = i + 1;
						data[i].totalNoteCount = TotalPlayerVotes
						data[i].TotalPlayerVotes = `${TotalPlayerVotes}票`
					}
				}
				this.playerList = data;
			},
		},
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
		height: 100%;
		margin-top: -30px;
		background-color: #3FE5FC;
		background-size: contain;
		background-repeat: no-repeat;
		z-index: -1;
	}

	.prizeTop {
		text-align: center;
		background-color: aliceblue;
		width: 94vw;
		height: 100%;
		margin-left: 3vw;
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