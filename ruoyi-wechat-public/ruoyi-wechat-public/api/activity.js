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

export function getActivityList() {
	return request({
		url: '/business/activity/list',
		method: 'get',
	})
}

export function signActivity(data) {
	return request({
		url: '/business/sign',
		method: 'post',
	})
}