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

let isLogin = false;
export function checkLogin(currentPath, callback) {
	if (isNull(getToken()) && !isLogin) {
		window.location.href =
			'https://open.weixin.qq.com/connect/oauth2/authorize?appid=' + env.appid +
			'&redirect_uri=' + encodeURIComponent(currentPath) +
			'&response_type=code&scope=snsapi_base&state=123#wechat_redirect'
	} else if (!isLogin) {
		callback();
	}
}

export function parseCode(code, currentPath, callback) {
	if (nonNull(getToken())) {
		return;
	}
	if (nonNull(code)) {
		isLogin = true;
		wxLogin(code).then(res => {
			if (res.code === 200) {
				setToken(res.token)
				isLogin = false;
				callback();
			}
		})
	}
}



export function setShareData(shareData) {
	shareData.link = removeURLParam(shareData.link,'code')
	wxSign(shareData.link).then(res => {
		console.log("res", res)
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
					console.log('配置分享成功')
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

function removeURLParam(url,name){ var e =  eval('/'+name+'=[^&]*&?/g'); return url.replace(e, ''); }