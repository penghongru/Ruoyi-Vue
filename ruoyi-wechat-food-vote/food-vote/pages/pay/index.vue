<template>
	<div class="content">
		<uni-row :gutter="0">
			<uni-col :span="24">
				<div style="display: flex;flex-direction: column;align-items: center;margin-top: 2vh;">
					<image style="border-radius: 50%;background-color: lightgray;width: 20vw;height: 20vw;"></image>
				</div>
			</uni-col>
			<uni-col :span="24">
				<div style="display: flex;flex-direction: column;align-items: center;margin-top: 2vh;">
					<div style="font-size: 22px;font-weight: bold;">{{playerName}}</div>
				</div>
			</uni-col>
			<uni-col :span="24">
					<div style="color: black;font-size: 18px;display: flex;flex-direction: row;justify-content: center;margin-top: 10px;">
						<div>正在给{{playerId}}号赠送</div><div style="color: skyblue;margin-left: 5px;">{{selectDiamond}}钻={{selectDiamond * diamond2Note}}票</div>
					</div>
			</uni-col>
			<uni-col :span="12" style="margin-top: 20px;">
				<div style="width: 100%;height: 16vh;border: 2rpx solid #dddddd;display: flex;flex-direction: column;align-items: center;justify-content: center;">
					<image src="../../static/icon_pay.png" style="width: 10vw;height: 10vw;"></image>
					<div style="margin-top: 10px;font-size: 24px;color: orange;">10钻</div>
				</div>
			</uni-col>
			<uni-col :span="12" style="margin-top: 20px;">
				<div style="width: 100%;height: 16vh;border: 2rpx solid #dddddd;display: flex;flex-direction: column;align-items: center;justify-content: center;">
					<image src="../../static/icon_pay.png" style="width: 10vw;height: 10vw;"></image>
					<div style="margin-top: 10px;font-size: 24px;color: orange;">30钻</div>
				</div>
			</uni-col>
			<uni-col :span="12">
				<div style="width: 100%;height: 16vh;border: 2rpx solid #dddddd;display: flex;flex-direction: column;align-items: center;justify-content: center;">
					<image src="../../static/icon_pay.png" style="width: 10vw;height: 10vw;"></image>
					<div style="margin-top: 10px;font-size: 24px;color: orange;">50钻</div>
				</div>
			</uni-col>
			<uni-col :span="12">
				<div style="width: 100%;height: 16vh;border: 2rpx solid #dddddd;display: flex;flex-direction: column;align-items: center;justify-content: center;">
					<image src="../../static/icon_pay.png" style="width: 10vw;height: 10vw;"></image>
					<div style="margin-top: 10px;font-size: 24px;color: orange;">100钻</div>
				</div>
			</uni-col>
			<uni-col :span="12">
				<div style="width: 100%;height: 16vh;border: 2rpx solid #dddddd;display: flex;flex-direction: column;align-items: center;justify-content: center;">
					<image src="../../static/icon_pay.png" style="width: 10vw;height: 10vw;"></image>
					<div style="margin-top: 10px;font-size: 24px;color: orange;">500钻</div>
				</div>
			</uni-col>
			<uni-col :span="12">
				<div style="width: 100%;height: 16vh;border: 2rpx solid #dddddd;display: flex;flex-direction: column;align-items: center;justify-content: center;">
					<image src="../../static/icon_pay.png" style="width: 10vw;height: 10vw;"></image>
					<div style="margin-top: 10px;font-size: 24px;color: orange;">自定义</div>
				</div>
			</uni-col>
			<uni-col :span="24" style="margin-top: 10px;">
				<button style="background-color: green;color: white;">立即微信支付</button>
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
	</div>
</template>

<script>
	export default {
		data() {
			return {
				playerName:'街角麻辣烫',
				playerId: '100',
				RMB2Diamond: 3,
				diamond2Note:3,
				selectDiamond: 30,
			}
		},
		methods: {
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