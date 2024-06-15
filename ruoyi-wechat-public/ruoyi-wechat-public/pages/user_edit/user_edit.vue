<template>
	<view class="content">
		<view style="display: flex;flex-direction: column;width: 100%;height: 100%;">
			<view
				style="width: 100%;height: 20vh;background-color: #eeeeee;display: flex;flex-direction: row;align-items: center;">
				<image @click="changeUserpic" style="border-radius: 50%;width: 20vw;height: 20vw;margin-left: 20px;"
					:src="avator" />
				<view style="display: flex;flex-direction: column;margin-left: 20px;height: 20vw;">
					<text
						style="margin-bottom: 30px;background-color: #ab47bc;padding: 8px;border-radius: 20px;font-size: 14px;color: white;font-weight: bold; width: 16vw;">普通用户
					</text>
					<text style="margin-left: 8px;">手机号码:{{formData.phonenumber}}</text>
				</view>
			</view>
			<view>
				<uni-card style="background-color:antiquewhite;" :is-shadow="false" is-full>
					<text class="uni-h6">温馨提示：带*星号的信息是必填项</text>
				</uni-card>
				<uni-forms ref="form" :modelValue="formData" label-width="80px" :rules="rules">
					<uni-forms-item style="margin-top: 10px;padding-left: 10px;padding-right: 10px;" :required="true"
						label="真实姓名" name="realName">
						<uni-easyinput type="text" v-model="formData.realName" placeholder="请输入" />
					</uni-forms-item>
					<uni-forms-item class="inButton" label="手机号码" :required="true" name="phonenumber">
						<uni-easyinput type="text" v-model="formData.phonenumber" placeholder="请输入" />
					</uni-forms-item>
					<uni-forms-item class="inButton" :required="true" label="身份证号" name="licenceNumber">
						<uni-easyinput type="text" v-model="formData.licenceNumber" placeholder="请输入" />
					</uni-forms-item>
					<uni-forms-item class="inButton" label="微信" name="wechat">
						<uni-easyinput type="text" v-model="formData.wechat" placeholder="请输入" />
					</uni-forms-item>
					<uni-forms-item class="inButton" label="QQ" name="qq">
						<uni-easyinput type="text" v-model="formData.qq" placeholder="请输入" />
					</uni-forms-item>

					<uni-forms-item class="inButton" name="study" label="学历">
						<uni-data-picker v-model="formData.study" :localdata="educationalData"
							popup-title="请选择"></uni-data-picker>
					</uni-forms-item>
					<uni-forms-item class="inButton" label="职业" name="job">
						<uni-easyinput type="text" v-model="formData.job" placeholder="请输入" />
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
	} from '../../utils/time_util.js'
	import {
		updateUser,
		getUserProfile,
		getUserInfor
	} from '../../api/user.js';
	import env from '../../utils/env.js';
	import {
		nonNull
	} from '../../utils/verify.js'
	let that = null
	export default {

		data() {
			return {
				avator: '../../static/default_avator.png',
				// 表单数据
				formData: {
					userId: null,
					realName: null,
					phonenumber: null,
					wechat: null,
					wxOpenId: null,
					qq: null,
					licenceNumber: null,
					study: null,
					job: null,
					sex: null,
					avatar: null,



				},
				policyUpload: {
					fileList: [],
				},
				// 
				educationalData: [{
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
		onLoad() {
			that = this
			this.getUserList()
		},
		methods: {
			getUserList() {
				getUserInfor().then(res => {
					//console.log('当前用户信息', res);
					this.formData = res.data.user
					if (nonNull(res.data.user.avatar)) {
						this.avator = env.baseUrl + res.data.user.avatar
					}

				})
			},
			changeUserpic() {

				// 拍照或者选择本地图片
				uni.chooseImage({
					count: 1,
					sizeType: ["compressed"],
					sourceType: ["album", "camera"],
					success: (res) => {
						that.avator = res.tempFilePaths[0]
						new Promise((resolve, reject) => {
							uni.uploadFile({
								url: env.baseUrl + '/common/upload',
								filePath: res.tempFilePaths[0],
								name: 'file',
								header: {
									'authorization': uni.getStorageSync('token'),
								},
								success: (res) => {
									let json = JSON.parse(res.data)
									if (json.code === 200) {
										that.formData.avatar = json.fileName
										uni.showToast({
											icon: 'success',
											title: '上传成功',
											//显示持续时间为 2秒
											duration: 1000
										})
									} else {
										resolve(res)
									}
								},

							})
						})


					}
				})
			},
			// 触发提交表单
			submit() {
				this.$refs.form.validate().then(res => {
					let licenceNumber = this.formData.licenceNumber
					if (getSex(licenceNumber) === 'woman') {
						this.formData.sex = '0'
					} else if (getSex(licenceNumber) === 'man') {
						this.formData.sex = '1'
					} else {
						this.formData.sex = '2'
					}
					updateUser(this.formData).then(res => {
						if (res.code = 200) {
							uni.setStorageSync('userInfor', this.formData)
							uni.showToast({
								title: '修改资料成功!',
								icon: 'success',
								//显示持续时间为 2秒
								duration: 1000
							})

						} else {
							this.getUserList()
							uni.showToast({
								title: '修改资料失败!',
								//显示持续时间为 2秒
								duration: 1000
							})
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
	.uni-h6 {
		color: red;
	}

	.custom-label-width {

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