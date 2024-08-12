// 引用网络请求中间件
import request from './../utils/request';


//微信公众号登录
export function wxLogin(code) {
	return request({
		url: '/wx/public/login?code=' + code,
		method: 'post'
	})
}
//微信公众号登录
export function wxSign(url) {
	return request({
		url: '/wx/public/sign?url=' + url,
		method: 'get'
	})
}
//更新用户信息
export function updateUser(data) {
	return request({
		url: '/user/update',
		method: 'post',
		data: data
	})
}


// 查询用户个人信息
export function getUserProfile(userId) {
	return request({
		url: 'test/user/' + userId,
		method: 'get'
	})
}

// 用户参与活动
export function participateActivities(data) {
	let activityId = data.activityId
	let userId = data.userId
	return request({
		url: '/business/activity/level/' + activityId + '/' + userId,
		method: 'post',
	})
}

//获取当前用户信息
export function getUserInfor() {
	return request({
		url: '/user/user/current',
		method: 'get',

	})
}

// 查询参数详细
export function getConfig(configId) {
	return request({
		url: '/system/config/' + configId,
		method: 'get'
	})
}

// 查询用户个人信息
export function getUserInfo() {
	return request({
		url: '/system/user/profile',
		method: 'get'
	})
}