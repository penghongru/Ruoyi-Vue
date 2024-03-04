// 引用网络请求中间件
import request from './../utils/request';

export function getInfo() {
    return request({
        url: '/index/info',
        method: 'get',
    })
}
export function saveEntry(entry) {
    return request({
        url: '/index/entry/save',
        method: 'post',
		data: entry
    })
}
