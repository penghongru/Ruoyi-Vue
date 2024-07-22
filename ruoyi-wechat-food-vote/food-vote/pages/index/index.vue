<template>
	<view class="content">
		<view class="notice">
			<uni-notice-bar :speed="15" :text="noteList.notice" background-color="#9E9E9E9E" color="#FFFFFF"
				opacity="0.2" scrollable show-icon />
		</view>
		<view class="text-area">
			<view class="banner">
				<swiper :duration="500" :interval="3000" autoplay="true" circular="true" easing-function="true"
					indicator-active-color="#fff" indicator-dots='true'>
					<swiper-item v-for="(item, index) in bannerList" :key="index">
						<cover-image :src="item" mode="aspectFit"></cover-image>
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
				<view style="margin-top: 10px;">
					<span>时间: {{noteList.noteStartDate}}到{{noteList.noteEndDate}}</span>
				</view>
				<view style="margin-left: 14vw;margin-top: 5px;">
					<uni-row>
						<uni-col :span="6" style="font-size: 16px;">倒计时:</uni-col>
						<uni-col :span="10">
							<uni-countdown :day="countdown.days" :font-size="16" :hour="countdown.hours"
								:minute="countdown.minutes" :second="0" :show-colon="false" />
						</uni-col>
					</uni-row>
				</view>
				<view style="margin-top: 6px;">
					<uni-row :gutter="20">
						<uni-col :offset="1" :span="10">
							<view style="width: 60vw;">
								<uni-search-bar v-model="searchValue" cancelButton="none" placeholder="请输入选手编号"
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
						<uni-col v-for="(player,index) in playerList" :key="player.playerId" :span="12">
							<uni-list-item>
								<view class="shopInformation">
									<view style="height: 15vh;border-radius: 10px 10px 10px 10px;">
										<cover-image :src="player.face" mode="heightFix"></cover-image>
										<span class="published-text">{{player.playerId}}号</span>
									</view>
									<span>{{player.playerName}}</span>
									<br>
									<span
										style="font-size: 20px; font-weight: 800;color: #E54D42;">{{player.fakeNote}}票</span>
									<button class="playerVote" @click="onPlayerVote(player,index+1)">投票</button>
								</view>
							</uni-list-item>
						</uni-col>

					</uni-row>


				</uni-list>


			</view>
			<view class="active">
				<uni-card>
					<rich-text :nodes="formatRichText(noteList.introduce)"></rich-text>
				</uni-card>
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
		calculateDifference,
		addTimeToDateString
	} from '../../utils/time_util.js';
	import {
		getVotingInformation
	} from '../../api/note.js';
	import env from '../../utils/env.js';
	import {
		listPlayer
	} from '../../api/player.js';

	export default {
		data() {
			return {
				carouselTitle: '',
				gutter: 0,
				nvueWidth: 730,
				searchValue: null,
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
				countdown: {
					days: null,
					hours: null,
					minutes: null,
				},
				bannerList: [],
				playerList: [],
				backColor: '',
			};
		},
		onShow(option) {
			const urlParams = new URLSearchParams(window.location.search);
			const noteIdValue = urlParams.get('noteId');
			if (!isNull(noteIdValue)) {
				uni.setStorageSync('noteId', noteIdValue);
			}

			if (isNull(uni.getStorageSync('token'))) {
				uni.navigateTo({
					url: '/pages/login/login',
				});
				return;
			}

			const noteId = uni.getStorageSync('noteId');
			getVotingInformation(noteId).then((res) => {
				if (res.code === 200) {
					if (res.data.isVisible === 'N') {
						uni.showToast({
							title: '请确认活动是否存在!',
							icon: 'none',
							duration: 2000,
						});
						return;
					}
					this.noteList = res.data;
					let imgUrList = interceptString(res.data.banner);
					if (!isNull(res.data.noteEndDate)) {
						let noteEndDate = addTimeToDateString(res.data.noteEndDate);
						const difference = calculateDifference(noteEndDate);
						this.countdown = difference;
					}
					let queryParams = {
						noteId: noteId,
					};
					listPlayer(queryParams).then((res) => {
						const data = res.rows.sort((a, b) => b.fakeNote - a.fakeNote);
						for (let i = 0; i < data.length; i++) {
							data[i].face = env.baseUrl + getFirstPartBeforeComma(data[i].face);
						}
						this.playerList = data;
						this.bannerList = imgUrList;
					});
				}
			});
		},
		methods: {

			swiperChange(e) {
				// 省略具体实现
			},
			onSelectRotograph() {
				// 省略具体实现
			},
			onSearch() {
				let playerId = Number(this.searchValue.trim());

				if (!playerId) return;
				let queryParams = {
					pageNum: 1,
					pageSize: 10,
					playerId: playerId,
				};
				console.log('queryParams', queryParams);
				listPlayer(queryParams).then((res) => {
					const data = res.rows;
					console.log('查询选手data', data);
					for (let i = 0; i < data.length; i++) {
						data[i].face = env.baseUrl + getFirstPartBeforeComma(data[i].face);
					}
					this.playerList = data;
				});
			},
			submit() {
				uni.switchTab({
					url: "/pages/signUp/signUp",
				});
			},
			onPlayerVote(player, index) {
				if (!uni.getStorageSync('token')) {
					uni.navigateTo({
						url: "/pages/login/login",
					});
					return;
				}
				var dataObject = {
					noteId: player.noteId,
					playerId: player.playerId,
					fakeNote: player.fakeNote,
					ranking: index,
				};
				var dataObjectJson = JSON.stringify(dataObject);
				uni.navigateTo({
					url: "/pages/vote/vote?dataObjectJson=" + encodeURIComponent(dataObjectJson),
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
	/* .content {
		display: flex;
		flex-direction: column;
		align-items: center;
		justify-content: center;
	} */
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
		width: 40px;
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