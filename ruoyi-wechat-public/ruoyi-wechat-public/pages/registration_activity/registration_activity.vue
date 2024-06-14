<template>
	<view class="content">
		<view style="display: flex;flex-direction: column;width: 100%;height: 100%;">
			<!-- <view
				style="width: 100%;height: 10vh;background-color: #eeeeee;display: flex;flex-direction: row;align-items: center;">
				<view class="activityTitle">{{activityData.title}}</view>
			</view> -->
			<view class="title-block">
				<view class="title">{{activityData.title}}</view>
				<view class="triangle"></view>
			</view>
			<view>
				<uni-card style="background-color:antiquewhite;" :is-shadow="false" is-full>
					<text class="uni-h6">填写资料:</text>
				</uni-card>
				<uni-forms ref="form" :modelValue="formData" label-width="80px" :rules="rules">
					<uni-forms-item style="margin-top: 10px;padding-left: 10px;padding-right: 10px;" :required="true"
						label="真实姓名" name="realName">
						<uni-easyinput type="text" v-model="formData.realName" placeholder="请输入" />
					</uni-forms-item>
					<uni-forms-item label="手机号码" class="inButton" :required="true" name="phonenumber">
						<uni-easyinput type="text" v-model="formData.phonenumber" placeholder="请输入" />
					</uni-forms-item>
					<uni-forms-item :required="true" class="inButton" label="身份证号" name="licenceNumber">
						<uni-easyinput type="text" v-model="formData.licenceNumber" placeholder="请输入" />
					</uni-forms-item>
					<uni-forms-item name="study" class="inButton" label="学历">
						<uni-data-picker v-model="formData.study" :localdata="educationalData"
							popup-title="请选择"></uni-data-picker>
					</uni-forms-item>
					<uni-forms-item class="inButton" label="职业" name="job">
						<uni-easyinput type="text" v-model="formData.job" placeholder="请输入" />
					</uni-forms-item>
					<uni-forms-item class="inButton" label="身高" name="height">
						<uni-easyinput type="text" v-model="formData.height" placeholder="请输入" />
					</uni-forms-item>
					<button class="subButton" @click="submit" style="width: 200px;">提交</button>
				</uni-forms>
			</view>
			<view
				style="width: 100%;height: 80vh;display: flex;flex-direction: column;width: 100%;height: 80vh;align-items: center;">
			</view>
		</view>
	</view>
</template>

<script>
	import {
		analyzeIDCard,
		getSex
	} from '../../utils/time_util.js';
	import {
		getUserProfile,
		getUserInfor
	} from '../../api/user.js';
	import {
		signActivity,
		getActivityContent
	} from '../../api/activity.js';

	// import loginVue from '../login/login.vue.js';

	export default {
		data() {
			return {
				avator: '../../static/default_avator.png',

				activityData: {
					activityId: null,
					title: null,
					femaleFee: null, //女生费用
					maleFee: null, //男生费用
					phone: null,
					wechat: null,
					endDate: null,
					startDate: null,
					address: null,

				},
				// 表单数据
				formData: {
					userId: null,
					activityId: null,
					activityName: null,
					realName: null,
					phonenumber: null,
					wechat: null,
					wxOpenId: null,
					qq: null,
					licenceNumber: null,
					study: null,
					job: null,
					fee: null,
					sex: null,
					height: null,


				},
				// 
				educationalData: [{
						text: '高中',
						value: '10001',
					},
					{
						text: '大专',
						value: '10002',
					},
					{
						text: '本科',
						value: '10003',
					},
					{
						text: '硕士',
						value: '10004',
					},
					{
						text: '博士',
						value: '10005',
					},
				],

				rules: {
					// 对realName字段进行必填验证
					realName: {
						rules: [{
								required: true,
								errorMessage: '请输入姓名',
							},
							{
								minLength: 3,
								maxLength: 25,
								errorMessage: '姓名长度在 {minLength} 到 {maxLength} 个字符',
							}
						]
					},
					phonenumber: {
						rules: [{
							required: true,
							errorMessage: '请填写手机号码',
						}, {
							validateFunction: function(rule, value, data, callback) {
								let iphoneReg = (
									/^(13[0-9]|14[1579]|15[0-3,5-9]|16[6]|17[0123456789]|18[0-9]|19[89])\d{8}$/
								); //手机号码
								if (!iphoneReg.test(value)) {
									callback('手机号码格式不正确，请重新填写')
								}
							}
						}]
					},
					licenceNumber: {
						rules: [{
							required: true,
							errorMessage: '请填写身份证',
						}, {
							validateFunction: function(rule, value, data, callback) {
								let iphoneReg = (
									/^[1-9]\d{5}(18|19|([23]\d))\d{2}((0[1-9])|(10|11|12))(([0-2][1-9])|10|20|30|31)\d{3}[0-9Xx]$/
								); //
								if (!iphoneReg.test(value)) {
									callback('身份证格式不正确，请重新填写')
								}
							}
						}, ]
					},

				}
			}
		},
		onLoad(option) {
			getActivityContent(option.activityId).then(res => {
				console.log('activityData', res);
				this.activityData.title = res.data.title
				this.activityData.activityId = res.data.activityId
				this.activityData.femaleFee = res.data.femaleFee
				this.activityData.maleFee = res.data.maleFee
			})
			this.getUserList()

		},
		methods: {
			getUserList() {
				getUserInfor().then(res => {
					console.log('formData', res);
					this.formData.job = res.data.user.job
					this.formData.phonenumber = res.data.user.phonenumber
					this.formData.phone = res.data.user.phonenumber
					this.formData.licenceNumber = res.data.user.licenceNumber
					this.formData.realName = res.data.user.realName
					this.formData.edu = res.data.user.study
					this.formData.userId = res.data.user.userId
					this.formData.name = res.data.user.realName
				})
			},
			// 触发提交表单
			submit() {
				console.log('报名信息data111111', this.formData);
				console.log('activityData', this.activityData);
				this.$refs.form.validate().then(res => {

					if (getSex() === 'woman') {
						this.formData.sex = '0'
						this.formData.fee = this.activityData.femaleFee

					} else if (getSex() === 'man') {
						this.formData.sex = '1'
						this.formData.fee = this.activityData.maleFee
					} else {
						this.formData.sex = '2'
					}
					this.formData.activityId = this.activityData.activityId
					this.formData.activityName = this.activityData.title
					console.log('报名信息data2222', this.formData);
					signActivity(this.formData).then(res => {
						console.log('signActivity', res);
					})
				}).catch(err => {
					console.log('表单错误信息：', err);
				})
			},
		}
	}
</script>

<style scoped>
	.title-block {
		display: inline-block;
		position: relative;
		background: #F3715D;
		color: white;
		text-align: center;
		padding: 0px 25px;

		height: 45px;
		line-height: 45px;
		border-radius: 5px 5px 5px 0px;
		letter-spacing: 2px;
	}

	.title-block .triangle {
		width: 0px;
		height: 0px;
		position: absolute;
		border: 5px solid transparent;
		border-top: 5px solid #DD6755;
		border-right: 5px solid #DD6755;
		left: 0px;
		bottom: -10px;
	}

	/* .activityTitle {
		text-align: center;
		margin: auto;
		font-size: 20px;
		height: 7vw;
		border: 1px solid #000;

	} */

	.uni-h6 {
		font-size: 20px;
		font-weight: bold;

	}

	.inButton {
		padding-left: 10px;
		padding-right: 10px;
	}

	.subButton {
		background-color: #ab47bc;
		color: whitesmoke;
		border-radius: 15px;
	}
</style>