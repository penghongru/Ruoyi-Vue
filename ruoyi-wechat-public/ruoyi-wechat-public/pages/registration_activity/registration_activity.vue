<template>
	<view class="content">
		<view style="display: flex;flex-direction: column;width: 100%;height: 100%;">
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
					<uni-forms-item :required="true" class="inButton" label="性别" name="sex">
						<uni-data-picker v-model="formData.sex" :localdata="sexSource"
							popup-title="请选择"></uni-data-picker>
					</uni-forms-item>
					<uni-forms-item class="inButton" :required="true" label="微信" name="wechat">
						<uni-easyinput type="text" v-model="formData.wechat" placeholder="请输入" />
					</uni-forms-item>
					<uni-forms-item class="inButton" label="QQ" name="qq">
						<uni-easyinput type="text" v-model="formData.qq" placeholder="请输入" />
					</uni-forms-item>
					<uni-forms-item class="inButton" label="婚姻状况" name="marry">
						<uni-data-picker v-model="formData.marry" :localdata="matrimonySource"
							popup-title="请选择"></uni-data-picker>
					</uni-forms-item>
					<uni-forms-item name="study" class="inButton" label="学历">
						<uni-data-picker v-model="formData.study" :localdata="educationalSource"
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

			<view>
				<!-- <z-pop ref="maskSuccess" :desc="popConfig.desc" :title="popConfig.title" :state="popConfig.state"
					@submit="submit" @clickImage="clickImage" :maskBg="popConfig.image"></z-pop> -->
				<!-- 输入框示例 -->
				<uni-popup ref="inputDialog" type="dialog">
					<uni-popup-dialog ref="inputClose" mode="input" title="长按二维码付款" @close="close"
						@confirm="dialogInputConfirm">
						<cover-image :src="popConfig.image" mode="widthFix"></cover-image>
					</uni-popup-dialog>
				</uni-popup>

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
		getUserInfor,
		getConfig
	} from '../../api/user.js';
	import {
		signActivity,
		getActivityContent
	} from '../../api/activity.js';
	import env from '../../utils/env.js';

	// import loginVue from '../login/login.vue.js';

	export default {
		data() {
			return {
				avator: '../../static/default_avator.png',
				modalName: null,
				popConfig: {
					desc: "上传成功",
					title: "二维码",
					state: "success",
					image: ""
				},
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
					name: null,
					phone: null,
					licence: null,
					edu: null,
					phonenumber: null,
					wechat: null,
					wxOpenId: null,
					marry: null, //婚姻状况: 0-未婚;1-离异
					qq: null,
					licenceNumber: null,
					study: null,
					job: null,
					fee: null,
					sex: null,
					height: null,


				},
				sexSource: [{
						text: '男',
						value: '0',
					},
					{
						text: '女',
						value: '1',
					},
				],

				matrimonySource: [{
						text: '未婚',
						value: '0',
					},
					{
						text: '离异',
						value: '1',
					},
				],
				// 
				educationalSource: [{
						text: '高中',
						value: '1',
					},
					{
						text: '大专',
						value: '2',
					},
					{
						text: '本科',
						value: '3',
					},
					{
						text: '硕士',
						value: '4',
					},
					{
						text: '博士',
						value: '5',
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
								minLength: 1,
								maxLength: 25,
								errorMessage: '姓名长度在 {minLength} 到 {maxLength} 个字符',
							}
						]
					},
					wechat: {
						rules: [{
							required: true,
							errorMessage: '请输入微信'
						}]
					},
					sexSource: {
						rules: [{
							required: true,
							errorMessage: '请选择性别',

						}, ]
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
				this.activityData = res.data
			})
			this.getUserList()
			this.getImage()

		},
		methods: {
			close() {
				this.$refs.inputDialog.close()
			},

			dialogInputConfirm() {
				uni.navigateTo({
					url: '/pages/user/user'
				})
			},
			getImage() {
				getConfig('9').then(res => {
					this.popConfig.image = env.baseUrl + res.data.configValue
					console.log('popConfigimage', this.popConfig.image);
				})
			},
			showModal(e) {
				this.modalName = e.currentTarget.dataset.target
			},
			hideModal(e) {
				this.modalName = null
			},
			getUserList() {
				getUserInfor().then(res => {
					this.formData = res.data.user

				})
			},
			// 触发提交表单
			submit() {
				this.$refs.form.validate().then(res => {
					this.formData.activityId = this.activityData.activityId
					this.formData.activityName = this.activityData.title
					this.formData.name = this.formData.realName
					this.formData.phone = this.formData.phonenumber
					this.formData.licence = this.formData.licenceNumber
					this.formData.edu = this.formData.study
					if (this.formData.sex === '0') {
						this.formData.fee = this.activityData.maleFee
					} else if (this.formData.sex === '1') {
						this.formData.fee = this.activityData.femaleFee
					} else {
						uni.showToast({
							title: '选择性别',
							duration: 1000
						})
						return;
					}
					signActivity(this.formData).then(res => {
						if (res.code === 200) {
							this.$refs.inputDialog.open()
						}
					})
				}).catch(err => {
					console.log('表单错误信息：', err);
				})
			},


		}
	}
</script>

<style scoped>
	.scrollBiew {
		height: 80vh;
		width: 80vw;

	}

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

	.cu-form-group .title {
		min-width: calc(4em + 15px);
	}

	.btn-submit {
		background-color: #1C2A86;
		margin: 100upx 20upx;
		color: #fff;
	}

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