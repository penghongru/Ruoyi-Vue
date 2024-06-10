import request from '@/utils/request'


// 查询活动参与的用户
export function getJoinCustomerList(activityId) {
  return request({
    url: '/business/activity/join/customer/'+ activityId,
    method: 'get',
  })
}
// 查询活动列表
export function listActivity(query) {
  return request({
    url: '/business/activity/list',
    method: 'get',
    params: query
  })
}


// 查询活动详细
export function getActivity(activityId) {
  return request({
    url: '/business/activity/' + activityId,
    method: 'get'
  })
}

// 新增活动
export function addActivity(data) {
  return request({
    url: '/business/activity',
    method: 'post',
    data: data
  })
}

// 批量新增活动
export function addActivityBatch(data) {
  return request({
    url: '/business/activity/batch',
    method: 'post',
    data: data
  })
}

// 修改活动
export function updateActivity(data) {
  return request({
    url: '/business/activity',
    method: 'put',
    data: data
  })
}

// 批量修改活动
export function updateActivityBatch(data) {
  return request({
    url: '/business/activity/batch',
    method: 'put',
    data: data
  })
}

// 删除活动
export function delActivity(activityId) {
  return request({
    url: '/business/activity/' + activityId,
    method: 'delete'
  })
}
