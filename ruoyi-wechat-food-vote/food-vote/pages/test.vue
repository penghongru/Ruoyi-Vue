<template>
	<view class="page">
		<view class="container">
			<h1>投票成功</h1>
		</view>
		<view>
			<button type="warn" @click="toggle('bottom')">投我一票</button>

		</view>

		<!-- <view>
			
			<uni-popup ref="popup" background-color="#fff">
				<view class="popup-content" :class="{ 'popup-height': type === 'left' || type === 'right' }"><text
						class="text">popup 内容</text></view>
			</uni-popup>
		</view> -->
		<view>
			<uni-popup ref="popup" :style="{ height: 'auto' }" position="center" type="dialog">
				<view class="popup-content">
					<uni-row :gutter="20">
						<uni-col :span="6">
							<button size="mini" type="primary"><text class="button-text">10</text></button>
						</uni-col>

						<uni-col :span="6">
							<button size="mini" type="primary"><text class="button-text">50</text></button>
						</uni-col>
						<uni-col :span="6">
							<button size="mini" type="primary"><text class="button-text">100</text></button>
						</uni-col>
						<uni-col :span="6">
							<uni-easyinput v-model="customAmount" :placeholderStyle="placeholderStyle" :styles="styles"
								placeholder="自定义金额" type="digit"></uni-easyinput>
						</uni-col>
					</uni-row>

				</view>
				<view class="popup-buttons">
					<button @click="handleButtonClick('确认')">确认</button>
					<button @click="handleButtonClick('取消')">取消</button>
				</view>

			</uni-popup>
		</view>

	</view>
</template>

<script>
	import {
		prePay
	} from '../../api/pay.js'
	import env from '../../utils/env.js'
	export default {
		data() {
			return {
				payAmount: 0.1,
				customAmount: '',
				show: false,
				type: 'center',
				placeholderStyle: "color:#2979FF;font-size:14px",
				styles: {
					color: '#2979FF',
					borderColor: '#2979FF'
				}
			}
		},
		methods: {
			payment() {
				this.submitWeChatPay(this.payAmount)
			},
			toggle(type) {
				this.type = type
				// open 方法传入参数 等同在 uni-popup 组件上绑定 type属性
				this.$refs.popup.open(type)
			},

			showPopup() {
				console.log('点击');
				this.show = true;

			},
			handleButtonClick(action) {

				if (action === '确认') {

					console.log('用户点击了确认按钮');

				} else if (action === '取消') {
					this.$refs.popup.close()
					console.log('用户点击了取消按钮');

				}

				this.show = false;

			},

			submitWeChatPay(orderID, payAmount, callback) {
				if (typeof WeixinJSBridge != "undefined") {
					var param = {
						orderID: orderID,
						payAmount: payAmount
					}
					let wxOpenId = uni.getStorageSync('wxOpenId')
					prePay({
						wxOpenId: wxOpenId,
						payAmount: 1,
					}).then(res => {
						WeixinJSBridge.invoke('getBrandWCPayRequest', res.data, function(ress) {
							if (ress.err_msg == "get_brand_wcpay_request:ok") {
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
								uni.showToast({
									icon: "none",
									title: "'已取消支付"
								})
							} else {
								uni.showToast({
									icon: "none",
									title: "支付失败"
								})
							}

							console.log('支付返回', ress);
						});
						console.log('支付信息res', res);
					})

				} else {
					alert("非微信环境")
				}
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

<style scoped>
	.page {

		height: 100vh;
		width: 100%;
		font-family: Arial, sans-serif;
		margin: 0;
		padding: 0;
		background-color: #f5f5f5;
		justify-content: center;

	}

	.container {
		text-align: center;
		background-color: #ffffff;
		padding: 20px;
		margin-top: 30px;
		border-radius: 8px;
		box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
	}

	.container h1 {
		color: red;
	}

	.button-text {
		color: #fff;
		font-size: 12px;
	}

	.popup-content {

		padding: 20px;

		background-color: #fff;

		border-radius: 10px;

	}

	.custom-input {
		width: 54.84px;
		/* 设置宽度 */
		height: 29px;
		font-size: 12px;
		color: #fff;
		/* 文字颜色 */
		background-color: 007AFF;
		/* 背景颜色 */
	}

	.footer {
		position: fixed;
		bottom: 0;
		/* 靠下 */
		color: #fff;
		background-color: #ffffff;
		/* line-height: 100rpx; */
		/* flex: 0 0 100rpx; */
		/* 不放大不缩小固定100rpx */
	}

	.footer span {
		color: #8f8f94;
	}
</style>