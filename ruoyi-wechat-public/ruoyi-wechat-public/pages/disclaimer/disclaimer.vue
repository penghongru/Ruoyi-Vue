<template>
	<view class="content">
		<view style="width: 100%;height: 100vh;">
			<h1 style="text-align: center;">签订 免责协议声明</h1>
			<pre class="currBox">
				本协议，主办方为本服务中心（称为甲方），参加相亲的男女双方（统称为乙方），乙方与乙方之间或乙方与不参加相亲会之外的其他人之间的关系（统称第三方关系）。  
				     鉴于，甲方组织了本次相亲会活动，并邀请乙方参加，在此，甲乙双方就举办相亲会活动的个人安全问题达成以下协议 ：
				     第一条、相亲会活动宗旨
				     相亲会活动是为了促进单身男女的交流，本主办方（甲方）提供一个自由、自愿、和谐的交流认识平台，使相亲男女（乙方）参会者更好地认识了解自己或对方，找到适合自己的另一半。安全提示：乙方在平台场所之外交流交往需慬慎，乙方在相亲会场所之外发生的一切行为均与本主办方无关。
				     第二条、个人身份信息和责任
				     参加相亲会的男女（乙方）需提供真实有效的个人身份信息给本主办方（甲方），乙方对自己的身份信息负责，如有虚假，由乙方人员承担相应的法律责任。
				     第三条、安全意识和责任
				     1、乙方对自身及自身的财物财产安全负责
				     2、乙方在本中心内部参加相亲会，应自行保管好自身的贵重物品，如钱包、手机、证件等，避免遗失。
				     第四条、活动过程中的安全措施
				      1、乙方应切实增强自身安全意识，对自身安全负责
				      2、参加相亲活动期间，甲方将加强对参会者的管理，及时处理各类突发事件。
				      3、乙方遇到人身威胁或其它安全问题时，应及时向甲方工作人员报告，由甲方积极协助处理，或报警处理。
				      第五条、活动中个人行为准则
				       1、乙方应自觉遵守相亲会的有关规定，共同维护相亲会的和谐氛围。
				       2、乙方不得有任何言语或行为歧视、侮辱、骚扰等，应尊重其他参会者权益。
				       第六条、免责声明
				       1、甲方将尽合理努力保证相亲会的安全与顺利进行，但不对乙方参加相亲会活动过程中出现的责任事故承担责任。
				       2、乙方参加相亲会所造成的人身伤害及财产损失，由乙方自行承担。
				       第七条、甲乙双方之间、及第三方之间行为及责任
				       1、本主办方（即称甲方）只提供平台给有需要相亲的男女（即称乙方）双方交流认识。参加相亲会的男女（乙方）双方相亲会结束离开本服务中心或相亲会场后，私下之间或与他人之间（即统称第三方关系）产生的经济财产纠纷及个人生命安全问题与本主办方（或本服务中心）无关。
				       2、若乙方与乙方之间或乙方与其他人之间（即统称第三方关系），私下约谈交易等产生的经济财产纠纷及个人生命安全问题的风险，由乙方之间或乙方与其他人之间承担，并承担相应的法律责任。
				      第八条、附则
				       1、本协议一式两份，甲乙双方各持一份，具有同等法律效力。
				       2、本协议的签订、生效、解释、争议和解决均适用于中国法律，本协议自双方签订后视为已知悉并产生法律效应。
				        3、本协议未尽事宜由甲乙双方协商解决，双方同意一致修改、补充内容作为本协议的补充条款。
				     		<view
				     			style="width: 80vw;padding: 10px 10px 10px 10px;display: flex; justify-content: center;align-items: center;">		
												<view><checkbox-group @change="onAgreeChange">
																				<label>
																					<checkbox :checked="agree" color="#000" style="transform:scale(0.7)" />
																				</label>
																			</checkbox-group>
												</view>
										
				     			<view style="font-size: 12px;color: #4ac6ff;">我已同意并知悉</view>
				     		
				     		</view>
							<view style="width: 100%;display: flex;margin-top: -75px;
    align-items: center;">
								<button style="width: 200px;background-color: #ab47bc;
		color: whitesmoke;
		border-radius: 15px;" @click="onPayment">参加</button>
							</view>
								</pre>
		</view>


	</view>
</template>

<script>
	import {
		getActivityContent
	} from '../../api/activity.js';
	import {
		isNull
	} from '../../utils/verify.js'
	export default {
		data() {
			return {
				agree: false,
				activityId: null,
				dialog: {
					type: 'center'
				},
			}
		},
		onLoad(option) {
			getActivityContent(option.activityId).then(res => {
				this.activityId = res.data.activityId
			})


		},
		methods: {
			onAgreeChange(event) {
				this.agree = event.detail.value[0];
			},
			onPayment() {

				if (this.agree === false || this.agree === undefined) {
					uni.showToast({
						title: '请勾选协议',
						duration: 1000
					})
					return;
				}
				uni.navigateTo({
					url: "/pages/registration_activity/registration_activity?activityId=" +
						this.activityId

				})
			}
		}
	}
</script>

<style scoped>
	.currBox {
		height: 80vh;
		width: 100vw;
		font-size: 20px;
		text-align: center;
		white-space: pre-line
	}
</style>