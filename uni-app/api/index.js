// 引用网络请求中间件
import request from './../utils/request';
import {getToken} from "../utils/auth";

export function getInfo() {
    return request({
        url: '/index/info',
        method: 'get',
    })
}
