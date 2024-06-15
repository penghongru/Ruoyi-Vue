<template>
	<view class="content">
		<uni-card v-for="activity in activityList" :key="activity.activityId" @click="onCardClick(activity.activityId)"
			style="width: 90%;height: 200px; background-image: url(../../static/bg_card.png); ">
			<view style="display: flex;flex-direction: column;">
				<text style="font-weight: bold;color: black;">{{ activity.activity.title }}</text>
				<view style="display: flex;flex-direction: row;">
					<uni-icons type="calendar" style="margin-right: 5px;"></uni-icons>
					<text style="font-size: 12px;">活动时间：{{ activity.activity.startDate }} 至
						{{ activity.activity.endDate }}</text>
				</view>
				<view style="display: flex;flex-direction: row;">
					<uni-icons type="location" style="margin-right: 5px;"></uni-icons>
					<text style="font-size: 12px;">活动地址：{{ activity.activity.address }}</text>
				</view>
				<view style="display: flex;flex-direction: row;">
					<uni-icons type="phone" style="margin-right: 5px;"></uni-icons>
					<text style="font-size: 12px;">咨询手机：{{ activity.activity.phone }}
						微信：{{ activity.activity.wechat }}</text>
				</view>
				<view style="display: flex;flex-direction: row;">
					<uni-icons type="gear" style="margin-right: 5px;"></uni-icons>
					<text style="font-size: 12px;">活动类型：{{ activity.activity.type === '0' ? '室内活动' : '室外活动' }}</text>
				</view>
				<view style="display: flex;flex-direction: row;">
					<uni-icons type="flag" style="margin-right: 5px;"></uni-icons>
					<text style="font-size: 12px;">活动费用：男 ¥{{ activity.activity.maleFee }}，女
						¥{{ activity.activity.femaleFee }}</text>
				</view>
			</view>
		</uni-card>
		<uni-fab :pattern="fabPattern" horizontal="right" vertical="bottom" direction="direction" :popMenu="false"
			@fabClick="onFabClick"></uni-fab>
	</view>
</template>

<script>
	import {
		getActivityContent,
		listSign
	} from '../../api/activity'
	import {
		getUserInfor
	} from '../../api/user.js'
	export default {
		data() {
			return {
				activityList: [],
				userdata: {
					userId: null
				},
				datas: [],

				pageIndex: 1,
				pageSize: 1000000000,
				total: 0,
				fabPattern: {
					buttonColor: '#aaaaff',
					iconColor: '#ffffff',
					icon: 'person'
				}
			}
		},
		onLoad() {
			this.getUser()

		},

		methods: {
			getUser() {
				getUserInfor().then(res => {
					console.log('userdata', res);

					this.userdata.userId = res.data.userId
					listSign(res.data.userId).then(res => {
						this.activityList = res.rows;
						// this.activityList = res.rows.activity
						// this.datas.forEach(data => {
						// 	getActivityContent(data.activityId).then(res => {
						// 		this.activityMap.push(res.data.activityId,res.data);
						// 	})	
						// })

						console.log('datas', this.datas);
					})
					this.JoinedActivityList(res.data.userId)
				})
			},

			JoinedActivityList(userId) {
				listSign(userId).then(res => {
					console.log('参加报名信息', res);
				})
			},
			onFabClick() {
				console.log('点击用户按钮')
				uni.navigateTo({
					url: "/pages/user/user"
				});
			},
			onCardClick(activityId) {
				console.log(activityId)
				// uni.navigateTo({
				// 	url: "/pages/activity_content/activity_content?activityId=" + activityId
				// });
			},
			refresh() {
				this.pageIndex = 1;
				this.pageSize = 10;
				getActivityContent(this.pageIndex, this.pageSize).then(res => {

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