<template>
	<view class="content">

		<view class="notice">
			<uni-notice-bar :speed="30" :text="noteInfo.notice" background-color="#9E9E9E9E" color="#FFFFFF" opacity="0.2"
				scrollable show-icon />
		</view>
		<view>
			<cover-image class='background' mode="aspectFill" src="../../static/paihan_top.png"></cover-image>
		</view>
		<view class="prizeTop">
			<view>
				<uni-list :border="true">
					<div v-for="(item, index) in noteInfo?.playerList" :key="index">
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
											style="font-size: 12px;color: steelblue;margin-top: 10px;float: left;">{{item.totalNote}}</span>
									</uni-col>
								</uni-row>
							</uni-col>
							<uni-col :span="5" style="margin-top: 10px;">
								<div
									style="display: flex;flex-direction: column;padding-right: 10px;align-items: center;">
									<image style="width: 8vw;height: 8vw;" src="../../static/paihan_one.png"
										v-if="item.rank === 1"></image>
									<image style="width: 8vw;height: 8vw;" src="../../static/paihan_two.png"
										v-if="item.rank === 2"></image>
									<image style="width: 8vw;height: 8vw;" src="../../static/paihan_three.png"
										v-if="item.rank === 3"></image>
									<span style="margin-top: 10px;">{{item.rank}}</span>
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
		getCurrentNoteInfo,
		refreshNoteInfo
	} from '../../utils/data_holder.js';
import { jump2PlayerPage } from '../../utils/page_utils.js';
	export default {
		data() {
			return {
				userInfo: {},
				playerList: [],
				avator: '../../static/default_avator.png',
				MAX_PAGE_SIZE: 100000, // 优化分页大小
				notice: null,
				publicSettle: {},
				noteInfo:{},
			}
		},
		onShow() {
			this.getNoteInfo();
		},
		methods: {
			async getNoteInfo() {
				this.noteInfo = getCurrentNoteInfo();
			},
			onPlayerVote(player) {
				jump2PlayerPage(player);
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
