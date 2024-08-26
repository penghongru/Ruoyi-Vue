<template>
	<div class="content" style="height: 100%;">
		<uni-row :gutter="0">
			<uni-col :span="24">
				<div style="display: flex;flex-direction: column;align-items: center;margin-top: 2vh;">
					<image style="border-radius: 50%;background-color: lightgray;width: 20vw;height: 20vw;"
						:src="playerInfo.face"></image>
				</div>
			</uni-col>
			<uni-col :span="24">
				<div style="display: flex;flex-direction: column;align-items: center;margin-top: 2vh;">
					<div style="font-size: 22px;font-weight: bold;">{{playerInfo.playerName}}</div>
				</div>
			</uni-col>
			<uni-col :span="24">
				<div
					style="color: black;font-size: 18px;display: flex;flex-direction: row;justify-content: center;margin-top: 10px;">
					<div>正在给{{playerInfo.playerNo}}号赠送</div>
					<div style="color: skyblue;margin-left: 5px;">{{selectDiamond}}钻={{selectDiamond * diamond2Note}}票
					</div>
				</div>
			</uni-col>
			<uni-col :span="12" style="margin-top: 20px;">
				<div @click="onDiamondSelect('10')" v-if="selectDiamond !== '10'"
					style="width: 100%;height: 16vh;border: 2rpx solid #dddddd;display: flex;flex-direction: column;align-items: center;justify-content: center;">
					<image src="../../static/10-01.png" style="width: 13vw;height: 10vw;"></image>
					<div style="margin-top: 10px;font-size: 24px;color: orange;">10钻</div>
				</div>
				<div v-if="selectDiamond === '10'"
					style="width: 100%;height: 16vh;border: 2rpx solid #dddddd;display: flex;flex-direction: column;align-items: center;justify-content: center;background-color: #23d3c8;">
					<image src="../../static/10-01.png" style="width: 13vw;height: 10vw;"></image>
					<div style="margin-top: 10px;font-size: 24px;color: orange;">10钻</div>
				</div>
			</uni-col>
			<uni-col :span="12" style="margin-top: 20px;">
				<div @click="onDiamondSelect('30')" v-if="selectDiamond !== '30'"
					style="width: 100%;height: 16vh;border: 2rpx solid #dddddd;display: flex;flex-direction: column;align-items: center;justify-content: center;">
					<image src="../../static/9-01.png" style="width: 13vw;height: 10vw;"></image>
					<div style="margin-top: 10px;font-size: 24px;color: orange;">30钻</div>
				</div>
				<div v-if="selectDiamond === '30'"
					style="width: 100%;height: 16vh;border: 2rpx solid #dddddd;display: flex;flex-direction: column;align-items: center;justify-content: center;background-color: #23d3c8;">
					<image src="../../static/9-01.png" style="width: 13vw;height: 10vw;"></image>
					<div style="margin-top: 10px;font-size: 24px;color: orange;">30钻</div>
				</div>
			</uni-col>
			<uni-col :span="12">
				<div @click="onDiamondSelect('50')" v-if="selectDiamond !== '50'"
					style="width: 100%;height: 16vh;border: 2rpx solid #dddddd;display: flex;flex-direction: column;align-items: center;justify-content: center;">
					<image src="../../static/6-01.png" style="width: 13vw;height: 10vw;"></image>
					<div style="margin-top: 10px;font-size: 24px;color: orange;">50钻</div>
				</div>
				<div v-if="selectDiamond === '50'"
					style="width: 100%;height: 16vh;border: 2rpx solid #dddddd;display: flex;flex-direction: column;align-items: center;justify-content: center;background-color: #23d3c8;">
					<image src="../../static/6-01.png" style="width: 13vw;height: 10vw;"></image>
					<div style="margin-top: 10px;font-size: 24px;color: orange;">50钻</div>
				</div>
			</uni-col>
			<uni-col :span="12">
				<div @click="onDiamondSelect('100')" v-if="selectDiamond !== '100'"
					style="width: 100%;height: 16vh;border: 2rpx solid #dddddd;display: flex;flex-direction: column;align-items: center;justify-content: center;">
					<image src="../../static/8-01.png" style="width: 13vw;height: 10vw;"></image>
					<div style="margin-top: 10px;font-size: 24px;color: orange;">100钻</div>
				</div>
				<div v-if="selectDiamond === '100'"
					style="width: 100%;height: 16vh;border: 2rpx solid #dddddd;display: flex;flex-direction: column;align-items: center;justify-content: center;background-color: #23d3c8;">
					<image src="../../static/8-01.png" style="width: 13vw;height: 10vw;"></image>
					<div style="margin-top: 10px;font-size: 24px;color: orange;">100钻</div>
				</div>
			</uni-col>
			<uni-col :span="12">
				<div @click="onDiamondSelect('500')" v-if="selectDiamond !== '500'"
					style="width: 100%;height: 16vh;border: 2rpx solid #dddddd;display: flex;flex-direction: column;align-items: center;justify-content: center;">
					<image src="../../static/7-01.png" style="width: 13vw;height: 10vw;"></image>
					<div style="margin-top: 10px;font-size: 24px;color: orange;">500钻</div>
				</div>
				<div v-if="selectDiamond === '500'"
					style="width: 100%;height: 16vh;border: 2rpx solid #dddddd;display: flex;flex-direction: column;align-items: center;justify-content: center;background-color: #23d3c8;">
					<image src="../../static/7-01.png" style="width: 13vw;height: 10vw;"></image>
					<div style="margin-top: 10px;font-size: 24px;color: orange;">500钻</div>
				</div>
			</uni-col>
			<uni-col :span="12">
				<div @click="onCustomerSelect()"
					style="width: 100%;height: 16vh;border: 2rpx solid #dddddd;display: flex;flex-direction: column;align-items: center;justify-content: center;">
					<image src="../../static/10-01.png" style="width: 13vw;height: 10vw;"></image>
					<div style="margin-top: 10px;font-size: 24px;color: orange;">自定义</div>
				</div>
			</uni-col>
			<uni-col :span="24" style="margin-top: 10px;">
				<button style="background-color: green;color: white;margin-left: 10vw;margin-right: 10vw;"
					@click="wechatPay">立即微信支付</button>
			</uni-col>
		</uni-row>
		<uni-popup ref="inputDialog" type="dialog">
			<uni-popup-dialog ref="inputClose" mode="input" title="自定义钻石数量" value="1000"
				:placeholder="maxDiamondPlaceHolder" @confirm="dialogInputConfirm"></uni-popup-dialog>
		</uni-popup>
	</div>
</template>

<script>
	import {
		prePay
	} from '../../api/pay.js'
	import {
		isNull,
		interceptString,
		getFirstPartBeforeComma
	} from '../../utils/verify.js';
	import env from '../../utils/env.js';
	import {
		getConfig
	} from '../../api/system_settle.js';
	import {
		getUserInfo
	} from '../../api/user.js'
	import {
		addRecord
	} from '../../api/record.js';
import { getPlayerPageParams } from '../../utils/page_utils.js';
import { getPublicSettle, refreshUserInfo } from '../../utils/data_holder.js';
	export default {
		data() {
			return {
				maxDiamondPlaceHolder: 0,
				playerData: {},
				playerName: '街角麻辣烫',
				playerId: '100',
				RMB2Diamond: 3,
				diamond2Note: 3,
				selectDiamond: '30',
				maxPay: 2000,
				userInfo: {},
				playerInfo: {},
				publicSettle: {},
			}
		},
		onLoad(options) {
			this.initial();
			var jsonString = decodeURIComponent(options.playerData);
		},
		methods: {
			async initial() {
				this.playerInfo = await getPlayerPageParams();
				if (this.playerInfo.status === '2') {
					uni.showToast({
						icon: 'error',
						title: '当前用户不能钻石投票'
					})
					setTimeout(() => {
						uni.navigateBack({
							delta: 2
						})
					}, 500);
				}
				this.publicSettle = await getPublicSettle();
				this.diamond2Note = this.publicSettle.diamondProp;
				this.RMB2Diamond = this.publicSettle.RMB2Diamond;
				this.maxPay = this.publicSettle.maxPay;
				this.maxDiamondPlaceHolder = "最大" + this.maxPay * this.RMB2Diamond + "钻"
				this.userInfo = await refreshUserInfo();
			},
			wechatPay() {
				let that = this;
				if (typeof WeixinJSBridge != "undefined") {
					prePay({
						wxOpenId: this.userInfo.wxOpenId,
						payAmount: this.selectDiamond / this.RMB2Diamond,
						playerName: that.playerData.playerName,
					}).then(res => {
						WeixinJSBridge.invoke('getBrandWCPayRequest', {
							appId: res.data.appId,
							nonceStr: res.data.nonceStr,
							package: res.data.packageVal,
							paySign: res.data.paySign,
							signType: res.data.signType,
							timeStamp: res.data.timeStamp,
						}, function(ress) {
							if (ress.err_msg == "get_brand_wcpay_request:ok") {
								that.addDimondNote(res.data.packageVal.replace('prepay_id=', ''), '1')
								uni.showToast({
									icon: 'success',
									title: '支付成功'
								})
								setTimeout(() => {
									uni.navigateBack({
										delta: 2
									})
								}, 500);
							} else if (ress.err_msg == "get_brand_wcpay_request:cancel") {
								that.addDimondNote(res.data.packageVal.replace('prepay_id=', ''), '0')
								uni.showToast({
									icon: "none",
									title: "已取消支付"
								})
							} else {
								that.addDimondNote(res.data.packageVal.replace('prepay_id=', ''), '0')
								uni.showToast({
									icon: "none",
									title: "支付失败"
								})
							}
						});
					})
				} else {
					uni.showToast({
						icon: "none",
						title: "非微信环境"
					})
				}
			},
			addDimondNote(prePayId, status) {
				addRecord({
					playerId: this.playerData.playerId,
					noteId: this.playerData.noteId,
					playerName: this.playerData.playerName,
					customerId: this.userInfo.userId,
					wechatOrderId: prePayId,
					diamondCount: this.selectDiamond,
					status: status,
				}).then(res => {
					console.log(res)
					uni.navigateTo({
						url: '/pages/vote_success/vote_success?playerData=' + encodeURIComponent(JSON
							.stringify(this.playerData))
					})
				})
			},
			dialogInputConfirm(count) {
				if (count / this.RMB2Diamond > this.maxPay) {
					uni.showToast({
						icon: 'error',
						title: '最多支付' + this.maxPay * this.RMB2Diamond,
						duration: 2000
					});
				} else {
					this.selectDiamond = count;
				}
			},
			onCustomerSelect() {
				this.$refs.inputDialog.open();
			},
			onDiamondSelect(count) {
				this.selectDiamond = count;
			},
			onNavigation(type) {
				if (type === 1) {
					uni.switchTab({
						url: '/pages/index/index'
					})
				} else if (type === 2) {
					uni.switchTab({
						url: '/pages/ranking/ranking'
					})
				} else if (type === 3) {
					uni.switchTab({
						url: '/pages/prize/prize'
					})
				} else if (type === 4) {
					uni.switchTab({
						url: '/pages/signUp/signUp'
					})
				} else if (type === 5) {
					uni.switchTab({
						url: '/pages/complain/complain'
					})
				} else {
					return
				}
			}
		}
	}
</script>

<style>
</style>