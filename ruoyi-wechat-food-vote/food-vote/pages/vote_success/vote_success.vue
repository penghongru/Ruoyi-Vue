<template>
	<view>
		<view>
			<h3>投票成功</h3>
		</view>
		<button @click="payment">支付</button>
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
				payAmount: 0.1
			}
		},
		methods: {
			payment() {
				this.submitWeChatPay(this.payAmount)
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



		}
	}
</script>

<style>

</style>