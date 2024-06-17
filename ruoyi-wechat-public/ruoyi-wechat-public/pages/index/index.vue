<template>
	<view class="content">
		<uni-card v-for="activity in activityList" :key="activity.activityId" @click="onCardClick(activity.activityId)"
			style="width: 90%;height: 200px; background-image: url(../../static/bg_card.png); ">
			<view style="display: flex;flex-direction: column;position: relative;">
				<text
					style="font-weight: bold;color: black; font-size: 22px;margin-top: 10px;">{{ activity.title }}</text>
				<view style="display: flex;flex-direction: row;margin-top: 10px;">
					<uni-icons type="calendar" style="margin-right: 5px; "></uni-icons>
					<text style="font-size: 16px;">活动时间：{{ activity.startDate }} 至 {{ activity.endDate }}</text>
				</view>
				<view style="display: flex;flex-direction: row;margin-top: 4px;">
					<uni-icons type="location" style="margin-right: 5px;"></uni-icons>
					<text style="font-size: 19px;">主办单位地址：{{ activity.address }}</text>
				</view>
				<view style="display: flex;flex-direction: row;">
					<uni-icons type="phone" style="margin-right: 5px;margin-top: 4px;"></uni-icons>
					<text style="font-size: 19px; margin-top: 4px;">咨询手机：{{ activity.phone }}
						微信：{{ activity.wechat }}</text>
				</view>
				<view style="display: flex;flex-direction: row;">
					<uni-icons type="gear" style="margin-right: 5px;margin-top: 4px;"></uni-icons>
					<text
						style="font-size: 19px;margin-top: 4px;">活动类型：{{ activity.type === '0' ? '室内活动' : '室外活动' }}</text>
				</view>
				<view style="display: flex;flex-direction: row;">
					<uni-icons type="flag" style="margin-right: 5px;margin-top: 4px;"></uni-icons>
					<text style="font-size: 19px;margin-top: 4px;">活动费用：男 ¥{{ activity.maleFee }}，女
						¥{{ activity.femaleFee }}</text>
				</view>
				<view style=" position: absolute; bottom: 0;
        right: 0;">
					<button type="primary" plain="true">马上报名</button>
				</view>
			</view>
		</uni-card>
		<uni-fab :pattern="fabPattern" horizontal="right" vertical="bottom" direction="direction" :popMenu="false"
			@fabClick="onFabClick"></uni-fab>
	</view>
</template>

<script>
	import {
		getActivityList
	} from '../../api/activity.js'
	import {
		nonNull
	} from '../../utils/verify.js';
	export default {
		data() {
			return {
				activityList: [],
				pageIndex: 1,
				pageSize: 10,
				total: 0,
				fabPattern: {
					buttonColor: '#aaaaff',
					iconColor: '#ffffff',
					icon: 'person'
				}
			}
		},
		onLoad() {
			this.refresh();
		},
		onPullDownRefresh() {
			this.refresh();
			setTimeout(function() {
				uni.stopPullDownRefresh();
			}, 1000);
		},
		onReachBottom() {
			if (this.pageIndex * this.pageSize >= this.total) {
				return;
			}
			getActivityList(++this.pageIndex, this.pageSize).then(res => {
				if (res.code === 200) {
					console.log('活动信息', res.rows);
					this.activityList = this.activityList.concat(res.rows);
				} else {

				}
			})
		},
		methods: {
			onFabClick() {
				//console.log('点击用户按钮')
				if (!nonNull(uni.getStorageSync('token'))) {
					uni.navigateTo({
						url: '/pages/login/login'
					})
					return;
				}
				uni.navigateTo({
					url: "/pages/user/user"
				});
			},
			onCardClick(activityId) {
				if (!nonNull(uni.getStorageSync('token'))) {
					uni.navigateTo({
						url: '/pages/login/login'
					})
					return;
				}

				uni.navigateTo({
					url: "/pages/activity_content/activity_content?activityId=" + activityId
				});
			},
			refresh() {
				this.pageIndex = 1;
				this.pageSize = 10;
				getActivityList(this.pageIndex, this.pageSize).then(res => {
					if (res.code === 200) {
						this.activityList = res.rows;
						this.total = res.total;
					} else {

					}
				}).catch(e => {
					console.log('获取信息异常', e)
				})
			}
		}
	}
</script>

<style>
	.content {
		display: flex;
		flex-direction: column;
		align-items: center;
		justify-content: center;
	}

	.logo {
		height: 200rpx;
		width: 200rpx;
		margin-top: 200rpx;
		margin-left: auto;
		margin-right: auto;
		margin-bottom: 50rpx;
	}

	.text-area {
		display: flex;
		justify-content: center;
	}

	.title {
		font-size: 36rpx;
		color: #8f8f94;
	}
</style>