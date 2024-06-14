// 引用网络请求中间件
import request from './../utils/request';

export function wxLogin(phone) {
    return request({
        url: '/user/wxLogin/' + phone,
        method: 'get',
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