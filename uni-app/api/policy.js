// 引用网络请求中间件
import request from './../utils/request';

export function getPolicyList() {
    return request({
        url: '/index/policy/list',
        method: 'get',
    })
}
