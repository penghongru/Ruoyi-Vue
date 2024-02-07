// 引用网络请求中间件
import request from './../utils/request';

export function wxLogin(phone) {
    return request({
        url: '/user/wxLogin/' + phone,
        method: 'get',
    })
}
