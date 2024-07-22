<template>
	<view class="content">
		<view class="notice">
			<uni-notice-bar show-icon scrollable :speed="30" background-color="#9E9E9E9E" color="#f7f7f7f7" text="本活动由同城点评网协同全国几千家本地权威新闻媒体共同联合举办，只要是 沧州市 都可以参与，活动全程免费参加，如想报名可在链接下方处报名或者添加官方微信报名即可，如遇到海报无法打开，请联系我们工作人员重新获取！！！！！
" />
		</view>
		<view style="margin-top: 50px;">
			<uni-section padding title="活动倒计时:" type="line">
				<uni-countdown :day="1" :font-size="30" :hour="2" :minute="30" :second="0" :show-colon="false"
					background-color="#007AFF" color="#FFFFFF" />
			</uni-section>
		</view>
		<view style="margin-top: 10px;">
			<h2 style="margin-left: 10px;">请填写报名信息</H2>
			<view style="background-color: #fff;">
				<uni-forms ref="baseForm" :modelValue="baseFormData" :rules="rules" label-width="80px">
					<uni-forms-item :required="true" label="名称" name="playerName"
						style="margin-top: 10px;padding-left: 10px;padding-right: 10px;">
						<uni-easyinput v-model="baseFormData.playerName" placeholder="请输入名称或者姓名" />
					</uni-forms-item>
					<uni-forms-item :required="true" label="手机号码" name="contract"
						style="margin-top: 10px;padding-left: 10px;padding-right: 10px;">
						<uni-easyinput v-model="baseFormData.contract" placeholder="请输入真实的联系电话" />
					</uni-forms-item>
					<uni-forms-item label="介绍内容" name="introduce"
						style="margin-top: 10px;padding-left: 10px;padding-right: 10px;">
						<uni-easyinput v-model="baseFormData.introduce" placeholder="请输入介绍内容" type="textarea" />
					</uni-forms-item>
					<uni-section style="margin-left: 10px;" title="报名图片" type="line">
						<view class="example-body" style="margin-bottom: 10px;">
							<uni-file-picker ref="files" v-model="filePathsList" :auto-upload="false"
								:sizeType="sizeType" file-mediatype="image" limit="9" mode="grid" title=" "
								@delete="handleDelete" @select="select"></uni-file-picker>
						</view>
					</uni-section>
				</uni-forms>
			</view>
			<view style=" margin-top: 10px; background-color:#F2F2F2 ;">
				<button class="subButton" @click="submit">提交报名</button>
			</view>
		</view>


	</view>
</template>

<script>
	import env from '../../utils/env.js';
	export default {
		data() {
			return {

				sizeType: ['compressed'], //设置图片压缩

				// 基础表单数据
				baseFormData: {
					playerId: '', //选手id
					playerName: '', //选手名称
					noteId: '', //投票id
					contract: '', //联系方式
					introduction: '', //选手介绍
					status: '', //选手状态: 0-正常;1-取消投票资格;2-禁止钻石投票;3-禁止普通投票
					face: [], //选手图片
					token: 'eyJhbGciOiJIUzUxMiJ9.eyJsb2dpbl91c2VyX2tleSI6ImIzYjBmMjJhLTlhYjAtNGQ4MS05MGI3LWQwOWJmMWIwZmFhMyJ9.uu3i_pJlvNVzArn4fCV9BKcK9iVBpkEHYaGML1lh7cPuFQ9VNvEC_b0Lp3A-kWCZPhTPQxrpT__bJRRD4lMMIw'
				},
				filePathsList: [],
				rules: {

					playerName: {
						rules: [{
							required: true,
							errorMessage: '请输入选手名称'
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
		methods: {
			async select(e) {
				let promises = []
				for (let i = 0; i < e.tempFilePaths.length; i++) {
					const promise = this.uploadFiles(e.tempFilePaths, i)
					promises.push(promise)
				}
				Promise.all(promises).then(() => {

				})

			},
			// 上传函数
			async uploadFiles(tempFilePaths, i) {
				let that = this
				await uni.uploadFile({
					url: env.baseUrl + '/common/upload',
					filePath: tempFilePaths[i],
					name: 'file',
					header: {
						// 		// 'authorization': uni.getStorageSync('token'),
						'authorization': this.token
					},
					success: res => {
						let data = JSON.parse(res.data) //返回的是字符串，需要转成对象格式   
						if (data.code == 200) {
							that.filePathsList.push(data.data)
							if (i == tempFilePaths.length - 1)
								this.filePathsList = JSON.stringify(this.filePathsList);
						}
					},
					fail: () => {
						console.log("err");
					}
				})

			},



			handleDelete(err) { // 删除图片
				const num = this.filePathsList.findIndex(v => v.url === err.tempFilePath);
				this.filePathsList.splice(num, 1);
				console.log('filePathsList', this.filePathsList);
			},

			submit() {
				console.log(this.baseFormData);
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
	.notice {
		position: sticky;
		z-index: 100;
		top: 0;
	}

	.subButton {
		margin-top: 10px;
		margin-bottom: 20px;
		width: 94vw;
		color: #fff;
		background-color: #3DC520;
		border-radius: 15px;
	}
</style>