<template>
	<view class="content">
		<view class="notice">
			<uni-notice-bar show-icon scrollable :speed="30" background-color="#9E9E9E9E" color="#f7f7f7f7" text="本活动由同城点评网协同全国几千家本地权威新闻媒体共同联合举办，只要是 沧州市 都可以参与，活动全程免费参加，如想报名可在链接下方处报名或者添加官方微信报名即可，如遇到海报无法打开，请联系我们工作人员重新获取！！！！！
" />
		</view>
		<view style="text-align: center;margin-top: 18px;">
			<h3>投诉表单</h3>
		</view>
		<view class="example">
			<uni-forms ref="baseForm" :modelValue="baseFormData" label-width="80px" :rules="rules">
				<uni-forms-item label="联系电话" name="phone"
					style="margin-top: 10px;padding-left: 10px;padding-right: 10px;" :required="true">
					<uni-easyinput v-model="baseFormData.phone" placeholder="请输入联系电话,方便我们联系您" />
				</uni-forms-item>
				<uni-forms-item label="描述问题" :required="true" name="introduction"
					style="margin-top: 10px;padding-left: 10px;padding-right: 10px;">
					<uni-easyinput type="textarea" v-model="baseFormData.introduction" placeholder="请描述您遇到的问题" />
				</uni-forms-item>
				<button class="subButton" @click="submit" style="color: #fff; background-color: #3DC520;">提交</button>
			</uni-forms>
		</view>
		<view style="text-align: center;margin-top: 18px;">
			<h3>联系客服</h3>
		</view>
		<view style="text-align: center;margin-top: 18px; ">
			<image :src="image" mode="heightFix" style="object-fit: cover;height: 20vw; width: 20vw;"></image>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {

				image: '../../static/Customer.png',
				// 基础表单数据
				baseFormData: {
					phone: '',
					introduction: '',

				},
				rules: {

					introduction: {
						rules: [{
							required: true,
							errorMessage: '请输入您遇到的问题'
						}]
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


				}
			}

		},
		methods: {
			submit() {
				this.$refs.baseForm.validate().then(res => {
					// 	updateUser(this.baseFormData).then(res => {
					// 		if (res.code = 200) {
					// 			uni.setStorageSync('userInfor', this.formData)
					// 			uni.showToast({
					// 				title: '修改资料成功!',
					// 				icon: 'success',
					// 				//显示持续时间为 2秒
					// 				duration: 1000
					// 			})

					// 		} else {
					// 			this.getUserList()
					// 			uni.showToast({
					// 				title: '修改资料失败!',
					// 				//显示持续时间为 2秒
					// 				duration: 1000
					// 			})
					// 		}
					// 	})
				}).catch(err => {
					console.log('表单错误信息：', err);
				})
			}
		}
	}
</script>

<style scoped>
	.content {
		width: 100%;

	}
</style>