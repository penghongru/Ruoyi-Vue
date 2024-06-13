<template>
	<view class="content">
		<view style="display: flex;flex-direction: column;width: 100%;height: 100%;">
			<view
				style="width: 100%;height: 20vh;background-color: #eeeeee;display: flex;flex-direction: row;align-items: center;">
				2222222222222
			</view>
			<view>
				<uni-card style="background-color:antiquewhite;" :is-shadow="false" is-full>
					<text class="uni-h6">填写资料:</text>
				</uni-card>
				<uni-forms ref="form" :modelValue="formData" label-width="80px" :rules="rules">
					<uni-forms-item style="margin-top: 10px;" :required="true" label="真实姓名" name="name">
						<uni-easyinput type="text" v-model="formData.name" placeholder="请输入" />
					</uni-forms-item>
					<uni-forms-item label="手机号码" :required="true" name="phoneNumber">
						<uni-easyinput type="text" v-model="formData.phoneNumber" placeholder="请输入" />
					</uni-forms-item>
					<uni-forms-item :required="true" label="身份证号" name="identificationCard">
						<uni-easyinput type="text" v-model="formData.identificationCard" placeholder="请输入" />
					</uni-forms-item>
					<uni-forms-item name="educational" label="学历">
						<uni-data-picker v-model="formData.educational" :localdata="educationalData"
							popup-title="请选择"></uni-data-picker>
					</uni-forms-item>
					<uni-forms-item label="职业" name="occupation">
						<uni-easyinput type="text" v-model="formData.occupation" placeholder="请输入" />
					</uni-forms-item>
					<uni-forms-item label="身高" name="height">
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
	} from '../../utils/time_util.js'
	export default {
		data() {
			return {
				avator: '../../static/default_avator.png',
				// 表单数据
				formData: {
					name: '',
					phoneNumber: '',
					wechat: '',
					qq: '',
					identificationCard: '',
					educational: '',
					height: ''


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
					// 对name字段进行必填验证
					name: {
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
					// phoneNumber: {
					// 	rules: [{
					// 		required: true,
					// 		errorMessage: '请填写手机号码',
					// 	}, {
					// 		validateFunction: function(rule, value, data, callback) {
					// 			let iphoneReg = (
					// 				/^(13[0-9]|14[1579]|15[0-3,5-9]|16[6]|17[0123456789]|18[0-9]|19[89])\d{8}$/
					// 			); //手机号码
					// 			if (!iphoneReg.test(value)) {
					// 				callback('手机号码格式不正确，请重新填写')
					// 			}
					// 		}
					// 	}]
					// },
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
		methods: {
			changeUserpic() {
				// 拍照或者选择本地图片
				uni.chooseImage({
					count: 1,
					sizeType: ["compressed"],
					sourceType: ["album", "camera"],
					success: (res) => {
						this.avator = res.tempFilePaths[0]
						// uni.uploadFile({
						//                 url: "/hospital/user/updateAvatar", // 请求地址
						//                 header: {
						//                     type: "client" // 需要带的请求头，token等等
						//                 },

						//                 success: (res) => {// 成功后的回调
						//                     console.log("上传成功");
						//                 }
						//             })


					}
				})
			},
			// 触发提交表单
			submit() {
				this.$refs.form.validate().then(res => {
					console.log('表单数据信息：', res);
				}).catch(err => {
					console.log('表单错误信息：', err);
				})
			},
		}
	}
</script>

<style scoped>
	.uni-h6 {
		font-size: 20px;
		font-weight: bold;

	}

	/* .custom-label-width {
		font-weight: bold;
	} */

	.subButton {
		background-color: #ab47bc;
		color: whitesmoke;
		border-radius: 15px;
	}
</style>