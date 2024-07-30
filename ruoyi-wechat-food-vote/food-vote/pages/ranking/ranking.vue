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
			<h3 style="color: red;text-align: center;padding-bottom: 10px;">排名</h3>
			<view>
				<uni-list :border="true">
					<uni-list-chat v-for="(item, index) in playerList" :key="index" :avatar="item.face"
						:avatar-circle="true" :note="item.playerName" :title="item.TotalPlayerVotes">
						<view class="chat-custom-right">
							<text class="chat-custom-text" style="color: red;">第{{item.ranking}}名</text>
						</view>
						<view class="chat-custom-right">
							<div style="font-size: 12px" v-if="item.distance !== undefined">距离上一名差
								<text style="font-size: 12px;color: red;">{{item.distance}}</text>票</div>
						</view>
					</uni-list-chat>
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
		listPlayer
	} from '../../api/player.js';
	import env from '../../utils/env.js';
	export default {
		data() {
			return {
				playerList: [],
				avator: '../../static/default_avator.png',
				MAX_PAGE_SIZE: 100000, // 优化分页大小
				notice: null,
			}
		},
		onShow() {
			this.loadVotingInformation()
		},
		methods: {
			async loadVotingInformation() {
				const noteId = uni.getStorageSync('noteId');
				this.notice = uni.getStorageSync('carouselTitle');
				const queryParams = {
					pageNum: 1,
					pageSize: this.MAX_PAGE_SIZE,
					noteId: noteId,
				};
				const resPlayers = await listPlayer(queryParams);
				this.processPlayers(resPlayers.rows);
			},
			processPlayers(players) {
				let data = players.sort((a, b) => b.fakeNote - a.fakeNote);
				for (let i = 0; i < data.length; i++) {
					let TotalPlayerVotes = 0
					if (!isNaN(data[i].fakeNote)) { // 确保fakeNote是数字
						data[i].face = env.baseUrl + getFirstPartBeforeComma(data[i].face);
						TotalPlayerVotes += data[i].fakeNote + (data[i].realNote || 0);
						data[i].ranking = i + 1;
						data[i].totalNoteCount = TotalPlayerVotes
						data[i].TotalPlayerVotes = `${TotalPlayerVotes}票`
					}
					if (i !== 0) {
						data[i].distance = data[i-1].totalNoteCount - data[i].totalNoteCount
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