<template>
	<view class="content">
		<uni-card v-for="activity in activityList" :key="activity.activityId" @click="onCardClick(activity.activityId)"
			style="width: 90%;height: 200px; background-image: url(../../static/bg_card.png); ">
			<view style="display: flex;flex-direction: column;">
				<view style="display: flex;flex-direction: row;justify-content: space-between;">
					<text style="font-weight: bold;color: black;">{{ activity.activity.title }}</text>
					<text style="font-weight: bold;font-size: 10px;color: #ff557f;"
						v-show="activity.status === '0'">待确认付款
					</text>
					<text style="font-weight: bold;font-size: 10px;color: #aaff7f;"
						v-show="activity.status === '1'">报名成功
					</text>
				</view>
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
				<view style="display: flex;flex-direction: row;justify-content: space-between;margin-top: 10px;">
					<button size="mini" type="default" style="font-size: 10px;color: black;"
						@click="showSignInfo(activity)">报名信息
					</button>
					<button size="mini" type="default" style="font-size: 10px;color: black;"
						v-show="activity.status === '0'" @click="showReceiveCode">支付
					</button>
				</view>
			</view>
		</uni-card>
		<uni-fab :pattern="fabPattern" horizontal="right" vertical="bottom" direction="direction" :popMenu="false"
			@fabClick="onFabClick"></uni-fab>
		<l-popup :radius="20" :show="signInfoShow" radius="30" @mask="closeSignInfo">
			<view style="display: flex;flex-direction: column;padding: 20px;">
				<text style="font-weight: bold;color: black;">{{ signInfo.activity.title }}</text>
				<text style="font-size: 12px;margin-top: 10px;">活动时间：{{ signInfo.activity.startDate }} 至
					{{ signInfo.activity.endDate }}
				</text>
				<text style="font-size: 12px;margin-top: 10px;">我的号码：{{ signInfo.phone }}</text>
				<text style="font-size: 12px;margin-top: 10px;">身份证：{{ signInfo.licence }}</text>
				<text v-show="signInfo.sex==='0'" style="font-size: 12px;margin-top: 10px;">性别：男</text>
				<text v-show="signInfo.sex==='1'" style="font-size: 12px;margin-top: 10px;">性别：女</text>
				<text style="font-size: 12px;margin-top: 10px;">活动费用：{{ signInfo.fee }}</text>
				<text style="font-size: 12px;margin-top: 10px;">报名时间：{{ signInfo.createTime }}</text>
			</view>
		</l-popup>
		<!-- <z-pop ref="receiveCode" :maskBg="receiveCodeUrl"></z-pop> -->
		<view>
			<!-- 输入框示例 -->
			<uni-popup ref="inputDialog" type="dialog">
				<uni-popup-dialog ref="inputClose" mode="input" title="长按二维码付款" @close="close"
					@confirm="dialogInputConfirm">
					<cover-image :src="receiveCodeUrl" mode="widthFix"></cover-image>
				</uni-popup-dialog>
			</uni-popup>
		</view>
	</view>
</template>

<script>
	import {
		getActivityContent,
		listSign
	} from '../../api/activity'
	import {
		getConfig
	} from '../../api/user.js';
	import {
		getUserInfor
	} from '../../api/user.js'
	import env from '../../utils/env.js'
	export default {
		data() {
			return {
				activityList: [],
				userdata: {
					userId: null
				},
				signInfoShow: false,
				signInfo: {},
				datas: [],
				receiveCodeUrl: '',
				pageIndex: 1,
				pageSize: 100000,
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
			getConfig('9').then(res => {
				this.receiveCodeUrl = env.baseUrl + res.data.configValue
			})
		},

		methods: {
			close() {
				this.$refs.inputDialog.close()
			},
			dialogInputConfirm() {
				uni.navigateTo({
					url: '/pages/user/user'
				})
			},
			closeSignInfo() {
				this.signInfoShow = false;
			},
			showReceiveCode() {
				this.$refs.inputDialog.open();
			},
			showSignInfo(activity) {
				this.signInfo = activity;
				this.signInfoShow = true;
			},
			getUser() {
				getUserInfor().then(res => {
					listSign(res.data.userId).then(res => {
						this.activityList = res.rows;
					})
				})
			},
			onFabClick() {
				//console.log('点击用户按钮')
				uni.navigateTo({
					url: "/pages/user/user"
				});
			},
			onCardClick(activityId) {
				//console.log(activityId)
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