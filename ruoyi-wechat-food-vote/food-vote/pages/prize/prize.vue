<template>
	<view class="content">

		<view class="notice">
			<uni-notice-bar :speed="20" :text="noteList.notice" background-color="#9E9E9E9E" color="#f7f7f7f7" scrollable
				show-icon />
		</view>
		<view>
			<cover-image class='background' mode="aspectFill" src="../../static/prize_top.png"></cover-image>
		</view>
		<view class="prizeTop">
			<h3 style="color: red;text-align: center;">活动奖品</h3>
			<view class="active">
				<rich-text :nodes="formatRichText(noteList.prizeSet)"></rich-text>
			</view>
		</view>
	</view>


</template>

<script>
	import {
		getVotingInformation,
		listNote
	} from '../../api/note.js';
	import {
		listPlayer
	} from "../../api/player";
	export default {
		data() {
			return {
				noteList: {},
			}
		},
		onLoad() {
			this.loadVotingInformation()
		},
		methods: {
			async loadVotingInformation() {
				const noteId = uni.getStorageSync('noteId');
				try {
					const res = await getVotingInformation(noteId);
					if (res.code === 200) {
						if (res.data && res.data.isVisible === 'N') {
							uni.showToast({
								title: '请确认活动是否存在!',
								icon: 'none',
								duration: this.DURATION,
							});
							return;
						}
						this.noteList = res.data;
					}
				} catch (error) {
					console.error('加载投票信息失败', error);
					uni.showToast({
						title: '加载失败，请稍后重试',
						icon: 'none',
					});
				}
			},
			formatRichText(html) { // 富文本内容格式化

				return html && html.replace(/<img[^>]*>/gi, function(match, capture) {
					return match.replace(/style=".*"/gi, '').replace(/style='.*'/gi, '')
				}).replace(/\<img/gi, '<img style="width:100%;"').replace(/  /g,
					'<span style="margin-left: 8px"></span>')
			},

		}
	}
</script>



<style scoped>
	.content {
		background-color: #F68902;
	}

	.notice {
		position: sticky;
		top: 0;
		z-index: 100;
		/* 或者其它相应的距离值 */
	}

	.background {
		width: 100%;
		height: 100%;
		background-size: contain;
		background-repeat: no-repeat;
		z-index: -1;
	}

	.prizeTop {

		background-color: aliceblue;
		width: 95vw;
		height: 100%;
		margin-left: 3vw;
		border-radius: 15px;
	}



	.active {
		width: 96vw;
		margin-top: 6px;
		background-color: #ffffff;
		border: 1px solid #F2F2F2;
		border-radius: 10px 10px 10px 10px;
	}
</style>