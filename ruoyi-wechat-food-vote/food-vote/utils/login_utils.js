import jweixin from "weixin-js-sdk";
import {
	wxLogin
} from '../api/user.js';
import {
	getToken, setToken
} from "./auth";
import env from "./env";
import {
	isNull, nonNull
} from "./verify";

// 判断当前是否登录
export function checkUserLogin() {
	let token = getToken();
	if (isNull(token)) {
		return false;
	} else {
		return true;
	}
}

// 开始登录
export function startLogin(currentUrl) {
	let login = uni.getStorageSync('isLogin');
	if(login === true) {
		return;
	}
	uni.setStorageSync('isLogin', true);
	window.location.href =
		'https://open.weixin.qq.com/connect/oauth2/authorize?appid=' + env.appid +
		'&redirect_uri=' + encodeURIComponent(removeLoginParams(currentUrl)) +
		'&response_type=code&scope=snsapi_base&state=123#wechat_redirect'
}

// 相应微信返回的code
export async function reactWxCode() {
	let token = getToken();
	if (nonNull(token)) {
		return;
	}
	let wxCode = uni.getStorageSync("wxCode");
	if (isNull(wxCode)) {
		return;
	}
	let res = await wxLogin(wxCode);
	setToken(res.token);
	uni.setStorageSync('isLogin', false);
	window.location.reload();
}


// 移除微信登录的参数信息
export function removeLoginParams(url) {
	url = url.replaceAll(/&?[?&]code=[^&]*/g, '');
	url = url.replaceAll(/&[?&]state=[^&]*/g, '');
	return url;
}
