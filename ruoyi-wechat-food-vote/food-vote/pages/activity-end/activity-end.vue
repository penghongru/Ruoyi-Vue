<template>
	<view class="content">

		<view class="notice">
			<uni-notice-bar :speed="30" background-color="#9E9E9E9E" color="#f7f7f7f7" scrollable show-icon :text="notice" />
		</view>
		<view class="tidings">
			<uni-row :gutter="20">
				<uni-col :span="24">
					<cover-image class='background' mode="aspectFill" style="width: 100%;height: 30vh;"
						src="../../static/activity/activity_end.jpg"></cover-image>
				</uni-col>
				<uni-col :span="24">
					<div style="display: flex;flex-direction: column;align-items: center;margin-top: 20px;">
						<span style="font-weight: bold;font-size: 20px;">活动已结束</span>
					</div>
				</uni-col>
				<uni-col :span="24">
					<div style="display: flex;flex-direction: column;align-items: center;">
						<h2 style="color: #FFCC9D;margin-top: 10px; font-weight: bold;font-size: 26px;">热烈祝贺</h2>
					</div>
				</uni-col>
				<uni-col :span="24">
					<div style="display: flex;flex-direction: column;align-items: center;margin-top: 20px;">
						<image :src="headFace" style="border-radius: 50%;width: 20vw;height: 20vw;" />
					</div>
				</uni-col>
				<uni-col :span="24">
					<div style="display: flex;flex-direction: column;align-items: center;margin-top: 10px;">
						<h3 style="color: #FFF592;">{{headName}}</h3>
					</div>
				</uni-col>
				<uni-col :span="24">
					<div style="display: flex;flex-direction: column;align-items: center;">
						<span
							style="font-size: 18px; font-weight: bold; color: #FFCC9D;margin-top: 10px;margin-bottom: 10px;">夺得本次活动冠军</span>
					</div>
				</uni-col>
				<uni-col :span="24">
					<div style="display: flex;flex-direction: column;align-items: center;">
						<span style=" font-size:22px ; font-weight: bold;">前10名排行榜</span>
					</div>
				</uni-col>
				<uni-col :span="24" style="background-color: #FF7966; margin-top: 10px;">
					<div v-for="(item, index) in playerList" :key="index" style="padding-left: 10px;padding-right: 10px;">
						<uni-row :gutter="1" style="padding-top: 10px;">
							<uni-col :span="4">
								<image style="border-radius: 50%;width: 18vw;height: 18vw;" :src="item.face"></image>
							</uni-col>
							<uni-col :span="15" style="padding-left: 30px;margin-top: 10px;">
								<uni-row :gutter="20">
									<uni-col :span="24">
										<span style="font-size: 18px;float: left;color: #FFCC9D;">{{item.playerName}}</span>
									</uni-col>
									<uni-col :span="24">
										<span
											style="font-size: 12px;color: #FFCC9D;margin-top: 10px;float: left;">{{item.TotalPlayerVotes}}</span>
									</uni-col>
								</uni-row>
							</uni-col>
							<uni-col :span="5" style="margin-top: 10px;">
								<div
									style="display: flex;flex-direction: column;padding-right: 10px;align-items: center;">
									<span style="margin-top: 10px;color: #FFCC9D;">{{item.ranking}}</span>
								</div>
							</uni-col>
						</uni-row>
					</div>
				</uni-col>
				<uni-col :span="24">
					<view style="background-color: #fff;padding-top: 20px;">
						<view style="text-align: center;margin-top: 18px; ">
							<image :src="serviceCode" mode="heightFix"
								style="object-fit: cover;height: 30vw; width: 30vw;margin-top: 20px;"></image>
						</view>
						<view style="text-align: center;margin-top: 10px;padding-bottom: 10px;">
							<span>温馨提示：请获奖选手联系客服完成兑奖事宜。</span>
						</view>
					</view>
				</uni-col>
			</uni-row>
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
	import env from '../../utils/env.js';
	import {
		getPlayerList
	} from '../../api/player.js';
	import {
		getConfig
	} from '../../api/system_settle.js';
	export default {
		data() {
			return {
				playerList: [],
				avator: '../../static/default_avator.png',
				MAX_PAGE_SIZE: 100000, // 优化分页大小
				notice: null,
				image: '../../static/Customer.png',
				headFace: '../../static/default_avator.png',
				headName: '',
				serviceCode: '',
				publicSettle: {},
			}
		},
		onShow() {
			this.loadVotingInformation();
			getConfig(102).then(res => {
				this.publicSettle = JSON.parse(res.data.configValue);
				this.serviceCode = env.baseUrl + this.publicSettle.serviceCode;
			})
		},
		methods: {
			async loadVotingInformation() {
				const noteId = uni.getStorageSync('noteId');
				this.notice = uni.getStorageSync('carouselTitle');
				const resPlayers = await getPlayerList(noteId);
				this.processPlayers(resPlayers.rows);
			},
			processPlayers(players) {
				let data = players.sort((a, b) => (b.fakeNote + b.realNote + b.totalDiamond * this.publicSettle.diamondProp) - (a.fakeNote + a.realNote + a.totalDiamond * this.publicSettle.diamondProp));
				for (let i = 0; i < data.length; i++) {
					let TotalPlayerVotes = 0
					if (!isNaN(data[i].fakeNote)) { // 确保fakeNote是数字
						data[i].face = env.baseUrl + getFirstPartBeforeComma(data[i].face);
						TotalPlayerVotes += data[i].fakeNote + (data[i].realNote || 0);
						data[i].ranking = i + 1;
						data[i].totalNoteCount = TotalPlayerVotes
						data[i].TotalPlayerVotes = `${TotalPlayerVotes}票`
					}
				}
				this.playerList = data;
				this.headFace = this.playerList[0].face;
				this.headName = this.playerList[0].playerName;
				this.playerList = this.playerList.slice(1, 10);
			},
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
		width: 100%;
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