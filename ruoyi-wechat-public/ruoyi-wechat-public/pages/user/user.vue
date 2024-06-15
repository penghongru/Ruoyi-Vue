<template>
	<view class="content">
		<view style="display: flex;flex-direction: column;width: 100%;height: 100%;">
			<view
				style="width: 100%;height: 20vh;background-color: #eeeeee;display: flex;flex-direction: row;align-items: center;">
				<image style="border-radius: 50%;width: 20vw;height: 20vw;margin-left: 20px;" :src="avator" />
				<view style="display: flex;flex-direction: column;margin-left: 20px;height: 20vw;">
					<text
						style="margin-bottom: 30px;background-color: #ab47bc;padding: 8px;border-radius: 20px;font-size: 14px;color: white;font-weight: bold;width: 16vw;">普通用户
					</text>
					<text style="margin-left: 8px;">手机号码:{{phonenumber}}</text>
				</view>
			</view>
			<view
				style="width: 100%;height: 80vh;display: flex;flex-direction: column;width: 100%;height: 80vh;align-items: center;">
				<view style="width: 100%;height: 20vh;display: flex;flex-direction: row;align-items: center;">
					<view style="
						width: 25vw;
						display: flex;
						flex-direction: column;
						justify-content: center;
						align-items: center;" @click="onUserEditClick">
						<image style="width: 6vw;height: 6vw;margin-bottom: 15px;" src="../../static/person_info.png" />
						<text style="font-size: 16px;color: black;">个人信息</text>
					</view>
					<view style="
						width: 25vw;
						display: flex;
						flex-direction: column;
						justify-content: center;
						align-items: center;" @click="onFreshActivityClick">
						<image style="width: 6vw;height: 6vw;margin-bottom: 15px;"
							src="../../static/fresh_activity.png" />
						<text style="font-size: 16px;color: black;">最新活动</text>
					</view>
					<view style="
						width: 25vw;
						display: flex;
						flex-direction: column;
						justify-content: center;
						align-items: center;" @click="onJoinedActivityClick">
						<image style="width: 6vw;height: 6vw;margin-bottom: 15px;"
							src="../../static/joined_activity.png" />
						<text style="font-size: 16px;color: black;">参加过的活动</text>
					</view>
				</view>
				<text style="
					border-radius: 25px;
					padding-left: 70px;
					padding-right: 70px;
					padding-top: 10px;
					margin-top: 10px;
					padding-bottom: 10px;
					background-color: #ab47bc;
					font-size: 24px;
					color: #eeeeee;
					font-weight: bold;" @click="logout">退出账户
				</text>
			</view>
		</view>
	</view>
</template>

<script>
	import {
		removeToken
	} from '../../utils/auth.js';
	import {
		getUserInfor
	} from '../../api/user.js';
	import env from '../../utils/env.js';
	import {
		nonNull
	} from '../../utils/verify.js'
	export default {
		data() {
			return {
				avator: '../../static/default_avator.png',
				phonenumber: null,
			}
		},
		onShow() {
			let userInfor = uni.getStorageSync('userInfor')
			if (nonNull(userInfor.phonenumber)) {
				this.phonenumber = userInfor.phonenumber
			} else {
				this.getUserList()
			}
			if (nonNull(userInfor.avatar)) {
				this.avator = env.baseUrl + userInfor.avatar
			} else {
				this.getUserList()
			}

		},

		methods: {
			getUserList() {
				getUserInfor().then(res => {
					if (res.code === 200) {
						this.phonenumber = res.data.user.phonenumber
						this.avator = env.baseUrl + res.data.user.avatar

					}
				})
			},
			onUserEditClick() {
				uni.navigateTo({
					url: '/pages/user_edit/user_edit'
				})
			},
			onFreshActivityClick() {
				uni.navigateTo({
					url: '/pages/index/index'
				})
			},
			onJoinedActivityClick() {
				uni.navigateTo({
					url: '/pages/joined_activity/joined_activity'
				})
			},
			logout() {
				// 清除本地保存的用户信息，然后跳转到登录界面
				uni.removeStorageSync('token')
				removeToken()
				uni.reLaunch({
					url: '/pages/login/login'
				})
			}

		}
	}
</script>

<style>

</style>