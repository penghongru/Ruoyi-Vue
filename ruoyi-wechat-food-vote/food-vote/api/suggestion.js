// 引用网络请求中间件
import request from './../utils/request';


// 新增投诉
export function addSuggestion(data) {
	return request({
		url: '/business/suggestion',
		method: 'post',
		data: data
	})
}