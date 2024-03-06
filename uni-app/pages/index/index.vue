<template>
	<view class="content" style="background-color: ghostwhite;height: 100vh;justify-content: start;">
		<view style="display: flex;flex-direction: column;">
			<view style="height: 50vh;display: flex;flex-direction: row;">
				<view @click="onEntryInfoClick()"
					style="background-color: white;border-radius: 10px;width: 35vw;margin: 2vw 2vw 2vw 2vw;padding: 3vw;display: flex;flex-direction: column;">
					<view style="display: flex;flex-direction: row;align-items: center;margin-top: 2vw;">
						<image src="../../static/_保险订单.png" style="width: 7vw;height: 7vw;" />
						<view style="margin-left: 5px;font-weight: bold;">为您保障</view>
					</view>
					<view style="margin-top: 2vw;margin-top: 5vw;color: #9e9e9e;font-size: 14px;">车牌:</view>
					<view style="font-weight: bold;margin-top: 1vw;color: #404040;">{{indexInfo.numberPlate}}</view>
					<view style="margin-top: 2vw;margin-top: 5vw;color: #9e9e9e;font-size: 14px;">当年已停留天数</view>
					<view style="font-weight: bold;margin-top: 1vw;display: flex;flex-direction: row;color: #404040;">
						<view style="color: skyblue;margin-right: 2vw;">{{ indexInfo.stayDays }}</view>天
					</view>
					<view style="margin-top: 2vw;margin-top: 5vw;color: #9e9e9e;font-size: 14px;">当年可停留天数</view>
					<view style="font-weight: bold;margin-top: 1vw;display: flex;flex-direction: row;color: #404040;">
						<view style="color: skyblue;margin-right: 2vw;">{{ indexInfo.freeDays }}</view>天
					</view>
				</view>
				<view @click="onEntryInfoClick()"
					style="background-color: white;border-radius: 10px;width: 45vw;margin: 2vw 2vw 2vw 2vw;padding: 2vw;display: flex;flex-direction: column;">
					<view style="color: skyblue;font-size: 16px;margin-top: 2vw;">入境申请信息</view>
					<view style="font-size: 12px;display: flex;flex-direction: row;margin-top: 3vw;color: #9e9e9e">车牌:
						<view style="font-size: 12px;font-weight: bold;margin-left: 2vw;color: #404040;">
							{{indexInfo.numberPlate}}
						</view>
					</view>
					<view style="font-size: 12px;display: flex;flex-direction: row;margin-top: 3vw;color: #9e9e9e">入境日期:
						<view style="font-size: 12px;font-weight: bold;margin-left: 2vw;color: #404040;">
							{{ indexInfo.entryDate }}
						</view>
					</view>
					<view style="font-size: 12px;display: flex;flex-direction: row;margin-top: 3vw;color: #9e9e9e">离境日期:
						<view style="font-size: 12px;font-weight: bold;margin-left: 2vw;color: #404040;">
							{{ indexInfo.leaveDate }}
						</view>
					</view>
					<view style="font-size: 12px;display: flex;flex-direction: row;margin-top: 3vw;color: #9e9e9e">验车状态:
						<view style="font-size: 12px;font-weight: bold;margin-left: 2vw;color: #404040;">
							{{ indexInfo.checkStatus }}
						</view>
					</view>
					<view style="font-size: 12px;display: flex;flex-direction: row;margin-top: 3vw;color: #9e9e9e">保险状态:
						<view style="font-size: 12px;font-weight: bold;margin-left: 2vw;color: #404040;">
							{{ indexInfo.policyStatus }}
						</view>
					</view>
					<view style="font-size: 12px;display: flex;flex-direction: row;margin-top: 3vw;color: #9e9e9e">保单号:
						<view style="font-size: 12px;font-weight: bold;margin-left: 2vw;color: #404040;">
							{{ indexInfo.policyNumber }}
						</view>
					</view>
					<view style="font-size: 12px;display: flex;flex-direction: row;margin-top: 3vw;color: #9e9e9e">
						保险截止日期:
						<view style="font-size: 12px;font-weight: bold;margin-left: 2vw;color: #404040;">
							{{ indexInfo.policyEndDate }}
						</view>
					</view>
					<view style="font-size: 12px;display: flex;flex-direction: row;margin-top: 3vw;color: #9e9e9e">
						下次验单日期:
						<view style="font-size: 12px;font-weight: bold;margin-left: 2vw;color: #404040;">
							{{ indexInfo.nextCheckDate }}
						</view>
					</view>
				</view>
			</view>
			<view style="display: flex;flex-direction: row;justify-content: center;margin-top: 5vw">
				<view @click="onPolicyListClick()"
					style="background-color: skyblue;border-radius: 20px;width: 30vw;height: 30vw;margin: 1vw;display: flex;flex-direction: column;align-items: center;justify-content: center;">
					<image style="width: 16vw;height: 16vw" src="../../static/保险.png"></image>
					<view style="color: white;font-size: 14px;margin-top: 1vw;">我的保险</view>
				</view>
				<view @click="onPolicyUploadClick()"
					style="background-color: mediumseagreen;border-radius: 20px;width: 30vw;height: 30vw;margin: 1vw;display: flex;flex-direction: column;align-items: center;justify-content: center;">
					<image style="width: 16vw;height: 16vw" src="../../static/上传.png"></image>
					<view style="color: white;font-size: 14px;margin-top: 1vw;">上传保单</view>
				</view>
				<view @click="onPolicyServicePhoneClick()"
					style="background-color: burlywood;border-radius: 20px;width: 30vw;height: 30vw;margin: 1vw;display: flex;flex-direction: column;align-items: center;justify-content: center;">
					<image style="width: 16vw;height: 16vw" src="../../static/客服.png"></image>
					<view style="color: white;font-size: 14px;margin-top: 1vw;">客服电话</view>
				</view>
			</view>
		</view>
		<zwy-popup :ishide="popup.upload" radius="16rpx" width="80vw" height="60vh">
			<view style="width: 72vw;height: 42vh;display: flex;flex-direction: column;padding: 4vw;">
				<uni-section title="选择保单文件" type="line">
					<view>
						<uni-file-picker limit="3" file-mediatype="all" title="最多选择3个pdf文件"
							@select="onPolicySelect"></uni-file-picker>
					</view>
				</uni-section>
			</view>
			<view style="display: flex;flex-direction: row;align-items: center;">
				<button type="primary" style="background-color: mediumseagreen;width: 30vw;"
					@click="uploadPolicyPdf">导入</button>
				<button type="primary" style="background-color: slategray;width: 30vw;"
					@click="popup.upload=false">取消</button>
			</view>
		</zwy-popup>
		<zwy-popup :ishide="popup.customerService" radius="16rpx" width="80vw" height="30vh">
			<view
				style="width: 72vw;height: 12vh;display: flex;flex-direction: row;padding: 4vw;justify-content: center;align-items: center;">
				<view style="font-size: 18px;">客服电话:</view>
				<view style="font-size: 18px;font-weight: bold;color: skyblue;margin-left: 2vw;">
					{{ indexInfo.servicePhone }}
				</view>
			</view>
			<view style="display: flex;flex-direction: row;align-items: center;">
				<button type="primary" style="background-color: mediumseagreen;width: 30vw;"
					@click="callCustomerService()">拨打</button>
				<button type="primary" style="background-color: slategray;width: 30vw;"
					@click="popup.customerService=false">取消</button>
			</view>
		</zwy-popup>
		<zwy-popup :ishide="popup.entryInfo" radius="16rpx" width="80vw" height="40vh">
			<view
				style="width: 72vw;height: 6vh;display: flex;flex-direction: row;padding: 4vw;justify-content: center;align-items: center;">
				<view style="font-size: 18px;margin-right: 2vw;font-weight: bold;">入境信息录入</view>
			</view>
			<view
				style="width: 72vw;height: 2vh;display: flex;flex-direction: row;padding: 4vw;justify-content: left;align-items: center;">
				<view style="font-size: 12px;margin-right: 2vw;">入境车牌号:</view>
				<input class="uni-input" style="font-size: 12px;" @input="onPlateInput" focus placeholder="请输入车牌号码" />
			</view>
			<view
				style="width: 72vw;height: 5vh;display: flex;flex-direction: row;padding: 4vw;justify-content: left;align-items: center;">
				<view style="font-size: 12px;margin-right: 2vw;">入离境时间:</view>
				<uni-datetime-picker v-model="submit.entryInfo.entryTimeRange" type="datetimerange"
					rangeSeparator="-" />
			</view>
			<view style="display: flex;flex-direction: row;align-items: center;">
				<button type="primary" style="background-color: mediumseagreen;width: 30vw;"
					@click="subimeEntryInfo()">提交</button>
				<button type="primary" style="background-color: slategray;width: 30vw;"
					@click="popup.entryInfo=false">取消</button>
			</view>
		</zwy-popup>
	</view>
</template>

<script>
	import {
		getInfo,
		saveEntry
	} from "../../api";
	import {
		getToken
	} from "../../utils/auth";
	import {
		getDistanceDays
	} from "../../utils/time_util";
	import env from '../../utils/env.js';
	export default {
		data() {
			return {
				title: '保险服务',
				popup: {
					upload: false,
					customerService: false,
					entryInfo: false,
				},
				submit: {
					entryInfo: {
						numberPlate: "",
						entryDate: null,
						leaveDate: null,
						entryTimeRange: "",
					}
				},
				isLogin: false,
				indexInfo: {
					numberPlate: "",
					entryDate: "",
					leaveDate: "",
					checkStatus: "",
					policyStatus: "",
					policyNumber: "",
					policyEndDate: "",
					nextCheckDate: "",
					servicePhone: "",
					stayDays: "",
					freeDays: "",
				},
				policyUpload: {
					fileList: [],
				}
			}
		},
		onLoad() {
			this.refresh();
		},
		onPullDownRefresh() {
			this.getIndexInfo();
			setTimeout(function() {
				uni.stopPullDownRefresh();
			}, 1000);
		},
		methods: {
			refresh() {
				let loginCheck = uni.getStorageSync('isLogin');
				if (loginCheck !== null && loginCheck !== undefined) {
					this.isLogin = loginCheck;
				}
				this.getIndexInfo();
			},
			getIndexInfo() {
				if (uni.getStorageSync('isLogin') !== true) {
					uni.showToast({
						icon: 'error',
						title: '当前未登录'
					})
					return;
				}
				getInfo().then(res => {
					if (res.entry !== null) {
						this.indexInfo.numberPlate = res.entry.numberPlate;
						this.indexInfo.entryDate = res.entry.entryDate;
						this.indexInfo.leaveDate = res.entry.leaveDate;
						this.indexInfo.checkStatus = res.entry.checkStatus === '0' ? '未验车' : '已验车';
						this.indexInfo.policyStatus = res.entry.policyStatus === '0' ? '未投保' : '已投保';
						this.indexInfo.policyNumber = res.entry.policyNumber;
						this.indexInfo.policyEndDate = res.entry.policyEndDate;
						this.indexInfo.nextCheckDate = res.entry.nextCheckDate;
						this.indexInfo.servicePhone = res.servicePhone;
						this.indexInfo.stayDays = getDistanceDays(this.indexInfo.entryDate, new Date()).toFixed(0)
						this.indexInfo.freeDays = getDistanceDays(this.indexInfo.leaveDate, new Date()).toFixed(0)
					} else {
						this.indexInfo.numberPlate = '待录入入境信息';
						this.indexInfo.entryDate = '空';
						this.indexInfo.leaveDate = '空';
						this.indexInfo.checkStatus = '空';
						this.indexInfo.policyStatus = '空';
						this.indexInfo.policyNumber = '点击录入入境信息';
						this.indexInfo.policyEndDate = '空';
						this.indexInfo.nextCheckDate = '空';
						this.indexInfo.servicePhone = res.servicePhone;
						this.indexInfo.stayDays = '0'
						this.indexInfo.freeDays = '0'
					}
				}).catch(e => {
					console.log('获取信息异常', e)
					uni.setStorageSync('isLogin', false)
					uni.showToast({
						icon: 'error',
						title: '登录信息过期'
					})
				})
			},
			onPolicyListClick() {
				console.log(uni.getStorageSync('isLogin'))
				if (uni.getStorageSync('isLogin') !== true) {
					uni.navigateTo({
						url: '/pages/login/login'
					})
					return;
				}
				uni.navigateTo({
					url: '/pages/polic_list/polic_list'
				})
			},
			onPolicyUploadClick() {
				if (uni.getStorageSync('isLogin') !== true) {
					uni.navigateTo({
						url: '/pages/login/login'
					})
					return;
				}
				this.popup.upload = true
			},
			onPolicySelect(file) {
				console.log(file)
				this.policyUpload.fileList = file;
			},
			uploadPolicyPdf() {
				console.log("点击导入")
				var success = 0;
				var error = 0;
				for (var i = 0; i < this.policyUpload.fileList.tempFilePaths.length; i++) {
					new Promise((resolve, reject) => {
						uni.uploadFile({
							url: env.baseUrl + '/index/pdf/import',
							filePath: this.policyUpload.fileList.tempFilePaths[i],
							name: 'pdfFile',
							header: {
								'authorization': getToken(),
							},
							success: (res) => {
								console.log(res)
								success++;
								if (success + error === this.policyUpload.fileList.tempFilePaths
									.length) {
									this.popup.upload = false;
									uni.showToast({
										icon: 'success',
										title: '导入完成'
									})
								}
								resolve(res)
							},
							fail: (error) => {
								reject(error)
								error++;
								if (success + error === this.policyUpload.fileList.tempFilePaths
									.length) {
									this.popup.upload = false;
									uni.showToast({
										icon: 'success',
										title: '导入完成'
									})
								}
							}
						})
					})
				}
			},
			onPlateInput(event) {
				this.submit.entryInfo.numberPlate = event.target.value
			},
			onEntryInfoClick() {
				if (uni.getStorageSync('isLogin') !== true) {
					uni.navigateTo({
						url: '/pages/login/login'
					})
					return;
				}
				this.popup.entryInfo = true;
			},
			subimeEntryInfo() {
				this.submit.entryInfo.entryDate = this.submit.entryInfo.entryTimeRange[0]
				this.submit.entryInfo.leaveDate = this.submit.entryInfo.entryTimeRange[1]
				console.log('提交入境信息', this.submit.entryInfo)
				saveEntry(this.submit.entryInfo).then(res => {
					console.log('提交入境信息结果', res);
					this.popup.entryInfo = false;
					this.refresh();
				})
			},
			onPolicyServicePhoneClick() {
				this.popup.customerService = true
			},
			callCustomerService() {
				uni.makePhoneCall({
					phoneNumber: this.indexInfo.servicePhone //仅为示例
				});
			}
		}
	}
</script>

<style>
	.content {
		display: flex;
		flex-direction: column;
		align-items: center;
		justify-content: center;
	}

	.logo {
		height: 200rpx;
		width: 200rpx;
		margin-top: 200rpx;
		margin-left: auto;
		margin-right: auto;
		margin-bottom: 50rpx;
	}

	.text-area {
		display: flex;
		justify-content: center;
	}

	.title {
		font-size: 36rpx;
		color: #8f8f94;
	}
</style>