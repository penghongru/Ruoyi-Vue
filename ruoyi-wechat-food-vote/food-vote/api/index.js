// 引用网络请求中间件
import request from './../utils/request';

export function getActivityList(pageIndex, pageSize) {
	return request({
		url: '/business/activity/list?pageNum=' + pageIndex + '&pageSize=' + pageSize,
		method: 'get',
	})
}

export function getView(noteId) {
	return request({
		url: '/business/note/view/increase/' + noteId,
		method: 'post',
	})
}