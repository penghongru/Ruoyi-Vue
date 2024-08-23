import jweixin from "weixin-js-sdk";
import {
	wxLogin,
	wxSign
} from '../api/user.js';
import {
	getToken,
	setToken
} from "./auth.js";
import {
	isNull,
	nonNull
} from "./verify.js";
import env from "./env.js";
import {
	removeLoginParams
} from "./login_utils.js";

// 检查当前用户是否登录, 若未登录则跳转登录
export function checkLogin(currentPath, callback) {
	if (isNull(getToken()) && !(uni.getStorageSync('isLogin') || false)) {
	currentPath = currentPath.replaceAll(/&?[?&]code=[^&]*/g, '');
	currentPath = currentPath.replaceAll(/&[?&]state=[^&]*/g, '');
	uni.setStorageSync('isLogin', true);
	window.location.href =
		'https://open.weixin.qq.com/connect/oauth2/authorize?appid=' + env.appid +
		'&redirect_uri=' + encodeURIComponent(currentPath) +
		'&response_type=code&scope=snsapi_base&state=123#wechat_redirect'
} else if (!uni.setStorageSync('isLogin', true)) {
	callback();
}
}

// 解析微信返回的code并登录
export function parseCode(code, currentPath, callback) {
	if (uni.getStorageSync('isLogin')) {
		return;
	}
	if (nonNull(getToken())) {
		return;
	}
	if (nonNull(code)) {
		wxLogin(code).then(res => {
			if (res.code === 200) {
				setToken(res.token)
				callback();
				uni.setStorageSync('isLogin', false);
			}
		})
	}
}

// 配置微信分享
export function setShareData(shareData) {
	shareData.link = removeWxLoginParams(shareData.link);
	wxSign(shareData.link).then(res => {
		if (res.code == 200) {
			jweixin.config({
				debug: false, //测试时候用true 能看见wx.config的状态是否是config:ok
				appId: res.data.appId, // 必填，公众号的唯一标识（公众号的APPid）
				timestamp: res.data.timestamp, // 必填，生成签名的时间戳
				nonceStr: res.data.nonceStr, // 必填，生成签名的随机串
				signature: res.data.signature, // 必填，签名
				jsApiList: [
					'updateAppMessageShareData',
					'updateTimelineShareData'
				]
			});
			jweixin.ready(function() {
				shareData.success = () => {
	
				};
				shareData.fail = (error) => {
					console.log('配置分享失败', error)
				};
				jweixin.updateAppMessageShareData(shareData)
				jweixin.updateTimelineShareData(shareData)
			})
		}
	})
}

function removeURLParam(url, name) {
	var e = eval('/' + name + '=[^&]*&?/g');
	return url.replace(e, '');
}


// 移除微信登录的参数信息
export function removeWxLoginParams(url) {
	url = url.replaceAll(/&?[?&]code=[^&]*/g, '');
	url = url.replaceAll(/&[?&]state=[^&]*/g, '');
	return url;
}