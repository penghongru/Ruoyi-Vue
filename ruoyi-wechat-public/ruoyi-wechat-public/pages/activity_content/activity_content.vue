<template>
	<view style="width: 100vw;height: 100vh;">
		<!-- <rich-text :nodes="activityDetail.content"></rich-text> -->
		<view class="ql-editor" style="padding: 10px;" v-html="activityDetail.content"></view>
		<view>
			<button class="homeButton" @click="backHome">返回首页</button>
			<button class="signButton" @click="backRegistration">我要报名</button>
		</view>

		<!-- 提示信息弹窗 -->
		<uni-popup ref="message" type="message">
			<uni-popup-message :type="msgType" :message="messageText" :duration="2000"></uni-popup-message>
		</uni-popup>

	</view>
</template>

<script>
	import {
		getActivityContent
	} from '../../api/activity'

	import '../../css/quill.core.css'
	import '../../css//quill.snow.css'
	import '../../css//quill.bubble.css'

	export default {
		data() {
			return {
				activityId: null,
				activityDetail: {},
				nvueWidth: 730,
				gutter: 10,
				type: 'center',
				msgType: 'success',
				messageText: '这是一条成功提示',
				value: ''
			}
		},
		onLoad(options) {
			this.activityId = options.activityId
			this.refresh();
		},
		methods: {
			refresh() {
				getActivityContent(this.activityId).then(res => {
					console.log(res);
					this.activityDetail = res.data
					this.activityDetail.content = this.formatRichText(this.activityDetail.content);
				})
			},
			formatRichText(html) {
				let newContent = html.replace(/<img[^>]*>/gi, function(match, capture) {
					match = match.replace(/style="[^"]+"/gi, '').replace(/style='[^']+'/gi, '');
					match = match.replace(/width="[^"]+"/gi, '').replace(/width='[^']+'/gi, '');
					match = match.replace(/height="[^"]+"/gi, '').replace(/height='[^']+'/gi, '');
					return match;
				});
				newContent = newContent.replace(/style="[^"]+"/gi, function(match, capture) {
					match = match.replace(/width:[^;]+;/gi, 'max-width:100%;').replace(/width:[^;]+;/gi,
						'max-width:100%;');
					return match;
				});
				newContent = newContent.replace(/<br[^>]*\/>/gi, '');
				newContent = newContent.replace(/\<img/gi,
					'<img style="max-width:100%;height:auto;display:block;margin:10px 0;"');
				return newContent;
			},
			backHome() {
				uni.navigateTo({
					url: '/pages/index/index'
				})
			},
			backRegistration() {
				let activityId = this.activityId
				getActivityContent(activityId).then(res => {
					let Nowtime = Date.parse(new Date());
					let date = res.data.endDate
					// let date = res.data.endDate.replace(/\-/g, '/')
					console.log('date:', date);
					let endTime = new Date(date.replace(/-/g, '/')).getTime()
					console.log('endTime:', endTime);
					console.log('Nowtime:', Nowtime);
					// let endTime = new Date(date).getTime()
					if (Nowtime > endTime) {
						this.msgType = 'error'
						this.messageText = `活动已结束!`
						return this.$refs.message.open()

					} else {
						this.activityData = res.data
						uni.navigateTo({
							url: "/pages/registration_activity/registration_activity?activityId=" +
								activityId

						})
					}


				})

			}
		}
	}
</script>

<style scoped>
	.homeButton {
		position: fixed;
		bottom: 0;
		left: 10vw;
		width: 30vw;
		background-color: #ab47bc;
		color: whitesmoke;
		border-radius: 15px;
	}

	.signButton {
		position: fixed;
		bottom: 0;
		right: 10vw;
		width: 30vw;
		background-color: #ab47bc;
		color: whitesmoke;
		border-radius: 15px;
	}
</style>