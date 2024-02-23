<template>
	<view v-for="policy in policyList"
		style="margin: 3vw;background-color: #f1f1f1;width: 86vw;height: 15vh;border-radius: 10px;padding: 4vw;display: flex;flex-direction: column">
		<view style="display: flex;flex-direction: row;">
			<view style="color: #959595;font-size: 12px;">保险品牌:</view>
			<view style="color: #004a70;font-size: 12px;margin-left: 1vw;">{{policyBrand[policy.policyBrand]}}</view>
			<view style="color: #959595;font-size: 12px;margin-left: 10vw;">保险类型:</view>
			<view style="color: #008360;font-size: 12px;margin-left: 1vw;">{{policyType[policy.policyType]}}</view>
		</view>
		<view style="display: flex;flex-direction: row;margin-top: 3vw;">
			<view style="color: #959595;font-size: 12px;">保单号:</view>
			<view style="color: #707000;font-size: 12px;margin-left: 1vw;">{{policy.policyNumber}}</view>
		</view>
		<view style="display: flex;flex-direction: row;margin-top: 3vw;">
			<view style="color: #959595;font-size: 10px;">保险生效日期:</view>
			<view style="color: #004a70;font-size: 10px;margin-left: 1vw;">{{policy.policyStartTime}}</view>
			<view style="color: #959595;font-size: 10px;margin-left: 10vw;">保险截止日期:</view>
			<view style="color: #008360;font-size: 10px;margin-left: 1vw;">{{policy.policyEndTime}}</view>
		</view>
		<view style="display: flex;flex-direction: row;margin-top: 3vw;">
			<view style="color: #959595;font-size: 10px;">投保人:</view>
			<view style="color: #8f2f00;font-size: 10px;margin-left: 1vw;">{{policy.policyName}}</view>
			<view style="color: #959595;font-size: 10px;margin-left: 10vw;">被保险人:</view>
			<view style="color: #54547e;font-size: 10px;margin-left: 1vw;">{{policy.insuredName}}</view>
			<view style="color: #959595;font-size: 10px;margin-left: 10vw;">保险费用:</view>
			<view style="color: #868642;font-size: 10px;margin-left: 1vw;">{{policy.insuranceFee}} ¥</view>
		</view>
	</view>
</template>

<script>
	import {
		getPolicyList
	} from '../../api/policy'
	export default {
		data() {
			return {
				policyList: [],
				policyBrand: [
					"中国平安保险",
					"太平洋保险",
					"中国人民保险",
					"亚太财产保险",
					"阳光保险",
				],
				policyType:[
					"交强险",
					"意外险",
					"商业险"
				]
			}
		},
		onLoad() {
			this.getList()
		},
		methods: {
			getList() {
				getPolicyList().then(res => {
					this.policyList = res;
				})
			}

		},
		onPullDownRefresh() {
			this.pageIndex = 0;
			this.getList();
			uni.stopPullDownRefresh();
		},
	}
</script>

<style>

</style>