<template>
	<view class="content">
		<view class="notice">
			<uni-notice-bar :speed="15" :text="notice" background-color="#9E9E9E9E" color="#f7f7f7f7" scrollable
				show-icon />
		</view>
		<view style="text-align: center;margin-top: 18px;">
			<h3>投诉表单</h3>
		</view>
		<view class="example">
			<uni-forms ref="baseForm" :modelValue="baseFormData" label-width="80px" :rules="rules">
				<uni-forms-item label="联系电话" name="contract"
					style="margin-top: 10px;padding-left: 10px;padding-right: 10px;" :required="true">
					<uni-easyinput v-model="baseFormData.contract" placeholder="请输入联系电话,方便我们联系您" />
				</uni-forms-item>
				<uni-forms-item :required="true" label="描述问题" name="content"
					style="margin-top: 10px;padding-left: 10px;padding-right: 10px;">
					<uni-easyinput v-model="baseFormData.content" placeholder="请描述您遇到的问题" type="textarea" />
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
	import env from '../../utils/env.js'
	import {
		getVotingInformation,
		listNote
	} from '../../api/note.js';
	import {
		isNull,
		interceptString,
		getFirstPartBeforeComma
	} from '../../utils/verify.js';

	import {
		addSuggestion
	} from '../../api/suggestion.js'
	import {
		getConfig
	} from '../../api/system_settle.js';
	export default {
		data() {
			return {
				notice: null,
				image: '../../static/Customer.png',
				// 基础表单数据
				baseFormData: {
					contract: null,
					content: null,

				},
				rules: {

					content: {
						rules: [{
							required: true,
							errorMessage: '请输入您遇到的问题'
						}]
					},

					contract: {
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
		onLoad() {
			this.getComplain()
			getConfig(102).then(res => {
				var settle = JSON.parse(res.data.configValue);
				this.image= env.baseUrl + settle.serviceCode;
			})
		},

		methods: {
			getComplain() {
				const noteId = uni.getStorageSync('noteId');
				this.notice = uni.getStorageSync('carouselTitle');
			},
			submit() {
				this.$refs.baseForm.validate().then(res => {
					addSuggestion(this.baseFormData).then(res => {
						if (res.code = 200) {
							uni.showToast({
								title: '提交成功!',
								icon: 'success',
								duration: 1000
							})
							this.baseFormData.phone = null
							// this.baseFormData.introduction = null

						} else {
							return uni.showToast({
								title: '提交失败!',
								duration: 1000
							})
						}
					})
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