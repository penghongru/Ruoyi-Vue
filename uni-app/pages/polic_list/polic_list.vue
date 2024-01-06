<template>
	<scroll-view style="background-color: ghostwhite;height: 100vh;">
		<view style="margin: 3vw;background-color: white;width: 86vw;height: 15vh;border-radius: 10px;padding: 4vw;display: flex;flex-direction: column">
			<view style="display: flex;flex-direction: row;">
				<view style="color: #959595;font-size: 12px;">保险品牌:</view>
				<view style="color: #004a70;font-size: 12px;margin-left: 1vw;">中国平安</view>
				<view style="color: #959595;font-size: 12px;margin-left: 10vw;">保险类型:</view>
				<view style="color: #008360;font-size: 12px;margin-left: 1vw;">交强险</view>
			</view>
			<view style="display: flex;flex-direction: row;margin-top: 3vw;">
				<view style="color: #959595;font-size: 12px;">保单号:</view>
				<view style="color: #707000;font-size: 12px;margin-left: 1vw;">PDD6541563156</view>
			</view>
			<view style="display: flex;flex-direction: row;margin-top: 3vw;">
				<view style="color: #959595;font-size: 10px;">保险生效日期:</view>
				<view style="color: #004a70;font-size: 10px;margin-left: 1vw;">2024-01-06</view>
				<view style="color: #959595;font-size: 10px;margin-left: 10vw;">保险截止日期:</view>
				<view style="color: #008360;font-size: 10px;margin-left: 1vw;">2024-02-06</view>
			</view>
			<view style="display: flex;flex-direction: row;margin-top: 3vw;">
				<view style="color: #959595;font-size: 10px;">投保人:</view>
				<view style="color: #8f2f00;font-size: 10px;margin-left: 1vw;">张三</view>
				<view style="color: #959595;font-size: 10px;margin-left: 10vw;">被保险人:</view>
				<view style="color: #54547e;font-size: 10px;margin-left: 1vw;">李四</view>
				<view style="color: #959595;font-size: 10px;margin-left: 10vw;">保险费用:</view>
				<view style="color: #868642;font-size: 10px;margin-left: 1vw;">965.00 ¥</view>
			</view>
		</view>
	</scroll-view>
</template>

<script>
	export default {
		data() {
			return {
				
			}
		},
		methods: {
			
		},
		onPullDownRefresh() {
			console.log('下拉刷新');
			uni.stopPullDownRefresh();
		},
		onReachBottom() {
			console.log('上拉加载更多');
		}
	}
</script>

<style>

</style>
