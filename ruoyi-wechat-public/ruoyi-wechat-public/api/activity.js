// 引用网络请求中间件
import request from './../utils/request';

export function getActivityContent(activityId) {
    return request({
        url: '/business/activity/' + activityId,
        method: 'get',
    })
}
