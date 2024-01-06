<template>
	<view class="content" style="background-color: ghostwhite;height: 100vh;justify-content: start;">
		<view style="display: flex;flex-direction: column;">
			<view style="height: 50vh;display: flex;flex-direction: row;">
				<view
					style="background-color: white;border-radius: 10px;width: 35vw;margin: 2vw 2vw 2vw 2vw;padding: 3vw;display: flex;flex-direction: column;">
					<view style="display: flex;flex-direction: row;align-items: center;margin-top: 2vw;">
						<image src="../../static/_保险订单.png" style="width: 7vw;height: 7vw;" />
						<view style="margin-left: 5px;font-weight: bold;">为您保障</view>
					</view>
					<view style="margin-top: 2vw;margin-top: 5vw;color: #9e9e9e;font-size: 14px;">车牌:</view>
					<view style="font-weight: bold;margin-top: 1vw;color: #404040;">TEST1234</view>
					<view style="margin-top: 2vw;margin-top: 5vw;color: #9e9e9e;font-size: 14px;">当年已停留天数</view>
					<view style="font-weight: bold;margin-top: 1vw;display: flex;flex-direction: row;color: #404040;">
						<view style="color: skyblue;margin-right: 2vw;">37</view>天
					</view>
					<view style="margin-top: 2vw;margin-top: 5vw;color: #9e9e9e;font-size: 14px;">当年可停留天数</view>
					<view style="font-weight: bold;margin-top: 1vw;display: flex;flex-direction: row;color: #404040;">
						<view style="color: skyblue;margin-right: 2vw;">136</view>天
					</view>
				</view>
				<view
					style="background-color: white;border-radius: 10px;width: 45vw;margin: 2vw 2vw 2vw 2vw;padding: 2vw;display: flex;flex-direction: column;">
					<view style="color: skyblue;font-size: 16px;margin-top: 2vw;">入境申请信息</view>
					<view style="font-size: 12px;display: flex;flex-direction: row;margin-top: 3vw;color: #9e9e9e">车牌:
						<view style="font-size: 12px;font-weight: bold;margin-left: 2vw;color: #404040;">TEST1234</view>
					</view>
					<view style="font-size: 12px;display: flex;flex-direction: row;margin-top: 3vw;color: #9e9e9e">入境日期:
						<view style="font-size: 12px;font-weight: bold;margin-left: 2vw;color: #404040;">2027-01-06
						</view>
					</view>
					<view style="font-size: 12px;display: flex;flex-direction: row;margin-top: 3vw;color: #9e9e9e">离境日期:
						<view style="font-size: 12px;font-weight: bold;margin-left: 2vw;color: #404040;">2027-01-15
						</view>
					</view>
					<view style="font-size: 12px;display: flex;flex-direction: row;margin-top: 3vw;color: #9e9e9e">验车状态:
						<view style="font-size: 12px;font-weight: bold;margin-left: 2vw;color: #404040;">已验车</view>
					</view>
					<view style="font-size: 12px;display: flex;flex-direction: row;margin-top: 3vw;color: #9e9e9e">保险状态:
						<view style="font-size: 12px;font-weight: bold;margin-left: 2vw;color: #404040;">已投保</view>
					</view>
					<view style="font-size: 12px;display: flex;flex-direction: row;margin-top: 3vw;color: #9e9e9e">保单号:
						<view style="font-size: 12px;font-weight: bold;margin-left: 2vw;color: #404040;">FDD512346461565
						</view>
					</view>
					<view style="font-size: 12px;display: flex;flex-direction: row;margin-top: 3vw;color: #9e9e9e">
						保险截止日期:
						<view style="font-size: 12px;font-weight: bold;margin-left: 2vw;color: #404040;">2027-01-21
						</view>
					</view>
					<view style="font-size: 12px;display: flex;flex-direction: row;margin-top: 3vw;color: #9e9e9e">
						下次验单日期:
						<view style="font-size: 12px;font-weight: bold;margin-left: 2vw;color: #404040;">2027-02-06
						</view>
					</view>
				</view>
			</view>
			<view style="display: flex;flex-direction: row;justify-content: center;margin-top: 5vw">
				<view @click="onPolicyListClick()"
					style="background-color: skyblue;border-radius: 20px;width: 30vw;height: 30vw;margin: 1vw;display: flex;flex-direction: column;align-items: center;justify-content: center;">
					<image style="width: 16vw;height: 16vw" src="../../static/保险.png"></image>
					<view style="color: white;font-size: 14px;margin-top: 1vw;">我的保险</view>
				</view>
				<view @click="onPolicyUploadClick()"
					style="background-color: mediumseagreen;border-radius: 20px;width: 30vw;height: 30vw;margin: 1vw;display: flex;flex-direction: column;align-items: center;justify-content: center;">
					<image style="width: 16vw;height: 16vw" src="../../static/上传.png"></image>
					<view style="color: white;font-size: 14px;margin-top: 1vw;">上传保单</view>
				</view>
				<view @click="onPolicyServicePhoneClick()"
					style="background-color: burlywood;border-radius: 20px;width: 30vw;height: 30vw;margin: 1vw;display: flex;flex-direction: column;align-items: center;justify-content: center;">
					<image style="width: 16vw;height: 16vw" src="../../static/客服.png"></image>
					<view style="color: white;font-size: 14px;margin-top: 1vw;">客服电话</view>
				</view>
			</view>
		</view>
		<zwy-popup :ishide="popup.upload" radius="16rpx" width="80vw" height="60vh">
			<view style="width: 72vw;height: 42vh;display: flex;flex-direction: column;padding: 4vw;">
				<uni-section title="选择保单文件" type="line">
					<view>
						<uni-file-picker limit="3" file-mediatype="all" title="最多选择3个pdf文件"></uni-file-picker>
					</view>
				</uni-section>
			</view>
			<view style="display: flex;flex-direction: row;align-items: center;">
				<button type="primary" style="background-color: mediumseagreen;width: 30vw;">导入</button>
				<button type="primary" style="background-color: slategray;width: 30vw;"
					@click="popup.upload=false">取消</button>
			</view>
		</zwy-popup>
		<zwy-popup :ishide="popup.customerService" radius="16rpx" width="80vw" height="30vh">
			<view style="width: 72vw;height: 12vh;display: flex;flex-direction: row;padding: 4vw;justify-content: center;align-items: center;">
				<view style="font-size: 18px;">客服电话:</view>
				<view style="font-size: 18px;font-weight: bold;color: skyblue;margin-left: 2vw;">07925465746</view>
			</view>
			<view style="display: flex;flex-direction: row;align-items: center;">
				<button type="primary" style="background-color: mediumseagreen;width: 30vw;" @click="callCustomerService()">拨打</button>
				<button type="primary" style="background-color: slategray;width: 30vw;"
					@click="popup.customerService=false">取消</button>
			</view>
		</zwy-popup>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				title: '保险服务',
				popup: {
					upload: false,
					customerService: false,
				},
				isLogin: false,
			}
		},
		onLoad() {
			let loginCheck = uni.getStorageSync('isLogin');
			if(loginCheck !== null && loginCheck !== undefined){
				this.isLogin = loginCheck;
			}
		},
		methods: {
			onPolicyListClick() {
				if(!this.isLogin){
					uni.navigateTo({
						url: '/pages/login/login'
					})
					return;
				}
				uni.navigateTo({
					url: '/pages/polic_list/polic_list'
				})
			},
			onPolicyUploadClick() {
				this.popup.upload = true
			},
			onPolicyServicePhoneClick() {
				this.popup.customerService = true
			},
			callCustomerService(){
				uni.makePhoneCall({
					phoneNumber: '07925465746' //仅为示例
				});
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