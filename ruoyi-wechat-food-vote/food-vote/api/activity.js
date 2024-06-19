// 引用网络请求中间件
import request from './../utils/request';

export function getActivityContent(activityId) {
	return request({
		url: '/business/activity/' + activityId,
		method: 'get',
	})

}

export function getUserParticipationList(userId) {
	return request({
		url: '/business/activity/owner/list/' + userId,
		method: 'get',
	})
}

//获取活动列表
export function getActivityList() {
	return request({
		url: '/business/activity/list',
		method: 'get',
	})
}


//报名活动
export function signActivity(data) {
	return request({
		url: '/business/sign',
		method: 'post',
		data: data
	})
}

// 查询报名列表
export function listSign(userId) {
	return request({
		url: '/business/sign/list?pageNum=1&pageSize=10000&userId=' + userId,
		method: 'get',

	})
}