<template>
	<view class="content">
		<view class="notice">
			<uni-notice-bar :speed="15" :text="notice" background-color="#9E9E9E9E" color="#f7f7f7f7" scrollable
				show-icon />
		</view>
		<view style="margin-top: 50px;">
			<uni-section padding title="活动倒计时:" type="line">
				<uni-countdown :day="countdown.days" :font-size="30" :hour="countdown.hours" :minute="countdown.minutes"
					:second=" 0" :show-colon="false" background-color="#007AFF" color="#FFFFFF" />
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
	import {
		isNull,
		interceptString,
		getFirstPartBeforeComma
	} from '../../utils/verify.js';
	import env from '../../utils/env.js';
	import {
		getVotingInformation,
		listNote
	} from '../../api/note.js';
	import {
		calculateDifference,
		addTimeToDateString
	} from '../../utils/time_util.js';

	import {
		addPlayer
	} from '../../api/player.js'
  import {getToken} from "../../utils/auth";
	export default {
		data() {
			return {

				sizeType: ['compressed'], //设置图片压缩
				notice: null,
				countdown: {
					days: null,
					hours: null,
					minutes: null,
				},
				// 基础表单数据
				baseFormData: {
					playerId: null, //选手id
					playerName: null, //选手名称
					noteId: null, //投票id
					contract: null, //联系方式
					introduction: null, //选手介绍
					status: 0, //选手状态: 0-正常;1-取消投票资格;2-禁止钻石投票;3-禁止普通投票
					face: [], //选手图片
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

		onLoad() {
			this.getSignUp()
		},
		methods: {
			getSignUp() {
				const noteId = uni.getStorageSync('noteId');
				this.notice = uni.getStorageSync('carouselTitle');
				getVotingInformation(noteId).then(res => {
					if (!isNull(res.data.noteEndDate)) {
						let noteEndDate = addTimeToDateString(res.data.joinEndDate);
						const difference = calculateDifference(noteEndDate);
						this.countdown = difference;
					}
				})
			},
			async select(e) {
				try {
					const results = await Promise.allSettled(e.tempFilePaths.map(tempFilePath => this.uploadFiles(
						tempFilePath)));
					results.forEach(({
						status,
						value
					}) => {
						if (status === 'fulfilled') {
							this.filePathsList.push(value.fileName);
						} else {
							console.error('上传失败', value);
						}
					});
				} catch (error) {
					console.error('选择文件过程中出现错误', error);
				}
			},

			async uploadFiles(tempFilePath) {
				try {
					const res = await uni.uploadFile({
						url: env.baseUrl + '/common/upload',
						filePath: tempFilePath,
						name: 'file',
						header: {
							'authorization': getToken(),
						},
					});
					let data = JSON.parse(res.data);
					if (data.code === 200) {
						return data;
					} else {
						throw new Error(`上传成功，但服务器返回错误代码：${data.code}`);
					}
				} catch (error) {
					console.error('文件上传失败', error);
					throw error;
				}
			},
			handleDelete(err) {
				// 删除图片
				const num = this.filePathsList.findIndex(v => v.url === err.tempFilePath);
				this.filePathsList.splice(num, 1);
				console.log('filePathsList', this.filePathsList);
			},

			submit() {
				console.log('baseFormData', this.baseFormData);
				this.baseFormData.face = this.filePathsList.join()
				this.baseFormData.noteId = uni.getStorageSync('noteId');
				this.baseFormData.insertType = "1";
				this.$refs.baseForm.validate().then(res => {
					addPlayer(this.baseFormData).then(res => {
						if (res.code === 200) {
							uni.showToast({
								title: '报名成功',
								icon: 'success',
								duration: 2000, // 2秒后消失
							});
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
