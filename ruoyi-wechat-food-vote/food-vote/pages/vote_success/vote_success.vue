<template>
	<view class="content">
		<uni-row :gutter="20">
			<uni-col :span="24">
				<div style="display: flex;flex-direction: column;align-items: center;">
					<image src="../../static/icon_sure.png" style="width: 10vw;height: 10vw;margin-top: 5vh;"></image>
				</div>
			</uni-col>
			<uni-col :span="24" style="margin-top: 10px;">
				<div style="color: black;font-size: 18px;display: flex;flex-direction: row;justify-content: center;">
					<div>恭喜! 您已给{{playerId}}号</div><div style="color: skyblue;">{{playerName}}</div><div>投票成功</div>
				</div>
			</uni-col>
			<uni-col :span="24">
				<div style="display: flex;flex-direction: column;align-items: center;">
					<image src="../../static/icon_diamond.png" style="width: 10vw;height: 10vw;margin-top: 10px;"></image>
				</div>
			</uni-col>
			<uni-col :span="24">
				<div style="display: flex;flex-direction: column;align-items: center;margin-top: 10px;">
					<button style="background-color: limegreen;color: white;">亲,再给我送个钻石呗!</button>
				</div>
			</uni-col>
			<uni-col :span="24">
				<div style="display: flex;flex-direction: column;align-items: center;margin-top: 10px;">
					<button type="default" style="padding-left: 20vw;padding-right: 20vw;">返回</button>
				</div>
			</uni-col>
		</uni-row>
		<view class="footer">
			<uni-row :gutter="50" style="margin-top: 20px;padding-bottom: 10px;">
				<uni-col :span="4" style="color: black; margin-left: 5vw;">
					<view @click="onNavigation(1)"><text class="iconfont icon-shouye" style="font-size: 30px;"></text>
						<br>
						<span>首页</span>
					</view>
				</uni-col>
				<uni-col :span="4" style="color: black;margin-left: 2vw;">
					<view @click="onNavigation(2)">
						<text class="iconfont icon-mn_paiming" style="font-size: 30px;"></text>
						<br>
						<span>排名</span>
					</view>

				</uni-col>
				<uni-col :span="4" style="color: black;margin-left: 2vw;">
					<view @click="onNavigation(3)">
						<text class="iconfont icon-jiangpin01-L" style="font-size: 30px;"></text>
						<br>
						<span>奖杯</span>
					</view>
				</uni-col>
				<uni-col :span="4" style="color: black;margin-left: 2vw;">
					<view @click="onNavigation(4)">
						<text class="iconfont icon-icon_tianjia" style="font-size: 30px;"></text>
						<br>
						<span>报名</span>
					</view>

				</uni-col>
				<uni-col :span="4" style="color: black;margin-left: 2vw;">
					<view @click="onNavigation(5)">
						<text class="iconfont icon-kefu" style="font-size: 30px;"></text>
						<br>
						<span>客服</span>
					</view>
				</uni-col>
			</uni-row>
		</view>
		<view>
			<uni-popup ref="popup" position="center" type="center">
				<view class="popup-content">
					<uni-row :gutter="20">
						<uni-col :span="5">
							<button size="mini" type="primary" @click="onPay(10)"><text
									class="button-text">10</text></button>
						</uni-col>
						<uni-col :span="6">
							<button size="mini" type="primary" @click="onPay(50)"><text
									class="button-text">50</text></button>
						</uni-col>
						<uni-col :span="6">
							<button size="mini" type="primary" @click="onPay(100)"><text
									class="button-text">100</text></button>
						</uni-col>
						<uni-col :span="7">
							<uni-easyinput v-model="customAmount" :styles="styles" placeholder="自定义金额"
								type="digit"></uni-easyinput>
						</uni-col>
					</uni-row>
				</view>
				<view class="popup-buttons">
					<button type="primary" @click="handleButtonClick('确认')">确认</button>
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
	import {
		isNull
	} from '../../utils/verify.js'
	export default {
		data() {
			return {
				playerId: 100,
				playerName: '路边甘肃麻辣烫',
				notice: null,
				payAmount: 0.1,
				customAmount: '',
				show: false,
				type: 'center',

				styles: {
					color: '#2979FF',
					borderColor: '#2979FF',
					height: '28px'
				}
			}
		},
		onLoad(options) {
			this.loadVotingInformation()
		},
		methods: {
			loadVotingInformation() {
				this.notice = uni.getStorageSync('carouselTitle');
			},
			payment() {
				this.submitWeChatPay(this.payAmount)
			},
			toggle(type) {
				this.type = type
				// open 方法传入参数 等同在 uni-popup 组件上绑定 type属性
				this.$refs.popup.open(type)
			},
			handleButtonClick(action) {
				if (action === '确认') {
					if (!isNull(this.customAmount) && this.customAmount !== '0') {
						this.submitWeChatPay(Number(this.customAmount))
					}
					return
				} else if (action === '取消') {
					this.customAmount = ''
					this.$refs.popup.close()
				}
				this.$refs.popup.close()
			},
			onPay(payAmount) {
				this.submitWeChatPay(payAmount)
			},
			submitWeChatPay(payAmount) {
				if (typeof WeixinJSBridge != "undefined") {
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
	.content {
		width: 100%;
		height: 100%;
		flex: auto;
		/* background-color: #8f8f94; */
	}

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

	.banner {
		border-bottom: 1px solid #ffffff;
	}

	.Statistics {
		width: 88vw;
		height: 10vh;
		margin-top: 15px;
		align-content: center;
		margin-left: 5vw;
		background-color: #ffffff;
		border: 1px solid #F2F2F2;
		border-radius: 10px 10px 10px 10px;
		text-align: center;

	}

	.playerInformation {
		width: 88vw;
		height: 70vh;
		margin-top: 15px;
		align-content: center;
		margin-left: 5vw;
		background-color: #ffffff;
		border: 1px solid #F2F2F2;
		border-radius: 10px 10px 10px 10px;
		/* text-align: center; */
	}

	.playerInformation .information {
		margin-left: 5px;
		margin-right: 5px;
	}

	.playerInformation .information cover-image {
		width: 100%;
		height: 40vh;
		object-fit: cover;
		mode: heightFix;
	}

	.popup-content {
		display: flex;
		padding: 20px;
		align-items: center;
		justify-content: center;
		background-color: #fff;

	}

	.playerInformation .information h2 {
		color: #E54D42;
		font-weight: bold;
		text-align: center;
	}

	.playerInformation .information .parameterName {
		color: #E54D42;
		font-weight: bold;
	}

	.playerInformation .information .argument {
		margin-bottom: 10px;
	}

	.playerInformation .information rich-text {
		color: #8f8f94;

	}

	.typefaceFont {
		font-size: 20px;
		color: #E54D42;
	}

	.typeface {
		font-weight: bold;
	}

	.footer {
		color: #fff;
		background-color: #ffffff;
		/* line-height: 100rpx; */
		flex: 0 0 100rpx;
		/* 不放大不缩小固定100rpx */
	}

	.footer span {
		color: #8f8f94;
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