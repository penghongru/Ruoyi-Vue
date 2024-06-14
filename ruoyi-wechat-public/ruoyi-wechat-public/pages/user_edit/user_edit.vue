<template>
	<view class="content">
		<view style="display: flex;flex-direction: column;width: 100%;height: 100%;">
			<view
				style="width: 100%;height: 20vh;background-color: #eeeeee;display: flex;flex-direction: row;align-items: center;">
				<image @click="changeUserpic" style="border-radius: 50%;width: 20vw;height: 20vw;margin-left: 20px;"
					:src="avator" />
				<view style="display: flex;flex-direction: column;margin-left: 20px;height: 20vw;">
					<text
						style="margin-bottom: 30px;background-color: #545464;padding: 8px;border-radius: 20px;font-size: 14px;color: white;font-weight: bold;">普通用户
					</text>
					<text style="margin-left: 8px;">手机号码</text>
				</view>
			</view>
			<view>
				<uni-card style="background-color:antiquewhite;" :is-shadow="false" is-full>
					<text class="uni-h6">温馨提示：带*星号的信息是必填项</text>
				</uni-card>
				<uni-forms ref="form" :modelValue="formData" label-width="80px" :rules="rules">
					<uni-forms-item style="margin-top: 10px;" :required="true" label="真实姓名" name="userName">
						<uni-easyinput type="text" v-model="formData.userName" placeholder="请输入" />
					</uni-forms-item>
					<uni-forms-item label="手机号码" :required="true" name="phone">
						<uni-easyinput type="text" v-model="formData.phone" placeholder="请输入" />
					</uni-forms-item>
					<uni-forms-item label="微信" name="wechat">
						<uni-easyinput type="text" v-model="formData.wechat" placeholder="请输入" />
					</uni-forms-item>
					<!-- <uni-forms-item label="QQ" name="qq">
						<uni-easyinput type="text" v-model="formData.qq" placeholder="请输入" />
					</uni-forms-item> -->
					<!-- <uni-forms-item :required="true" label="身份证号" name="identificationCard">
						<uni-easyinput type="text" v-model="formData.identificationCard" placeholder="请输入" />
					</uni-forms-item> -->
					<uni-forms-item name="educational" label="学历">
						<uni-data-picker v-model="formData.educational" :localdata="educationalData"
							popup-title="请选择"></uni-data-picker>
					</uni-forms-item>
					<uni-forms-item label="职业" name="occupation">
						<uni-easyinput type="text" v-model="formData.occupation" placeholder="请输入" />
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
	} from '../../api/user.js'

	export default {

		data() {
			return {
				avator: '../../static/default_avator.png',
				// 表单数据
				formData: {
					userId: '',
					userName: '',
					phone: '',
					wechat: '',
					qq: '',
					identificationCard: '',
					educational: '',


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
					// 对userName字段进行必填验证
					userName: {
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
					phone: {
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
					// identificationCard: {
					// 	rules: [{
					// 		required: true,
					// 		errorMessage: '请填写身份证',
					// 	}, {
					// 		validateFunction: function(rule, value, data, callback) {
					// 			let iphoneReg = (
					// 				/^[1-9]\d{5}(18|19|([23]\d))\d{2}((0[1-9])|(10|11|12))(([0-2][1-9])|10|20|30|31)\d{3}[0-9Xx]$/
					// 			); //
					// 			if (!iphoneReg.test(value)) {
					// 				callback('身份证格式不正确，请重新填写')
					// 			}
					// 		}
					// 	}, ]
					// },

				}
			}
		},
		onLoad() {
			getUserInfor().then(res => {
				console.log('当前用户信息', res);
				// if(res.code===200){

				// }
			})
			// getUserProfile(userInfo.id).then(res => {
			// 	console.log(res);
			// 	this.formData = res.data
			// })
		},
		methods: {
			changeUserpic() {
				// 拍照或者选择本地图片
				uni.chooseImage({
					count: 1,
					sizeType: ["compressed"],
					sourceType: ["album", "camera"],
					success: (res) => {
						this.avator = res.tempFilePaths[0]
						uni.uploadFile({
							url: "/hospital/user/updateAvatar", // 请求地址
							header: {
								token: uni.getStorageSync('token') // 需要带的请求头，token等等
							},

							success: (res) => { // 成功后的回调
								console.log("上传成功");
							}
						})


					}
				})
			},
			// 触发提交表单
			submit() {
				this.$refs.form.validate().then(res => {
					console.log('表单数据信息：', res);
					updateUser(this.formData)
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

	.subButton {
		background-color: #ab47bc;
		color: whitesmoke;
		border-radius: 15px;
	}
</style>