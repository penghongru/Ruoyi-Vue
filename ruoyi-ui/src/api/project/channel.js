import request from '@/utils/request'

// 查询渠道列表
export function listChannel(query) {
  return request({
    url: '/project/channel/list',
    method: 'get',
    params: query
  })
}

// 查询渠道详细
export function getChannel(channelId) {
  return request({
    url: '/project/channel/' + channelId,
    method: 'get'
  })
}

// 新增渠道
export function addChannel(data) {
  return request({
    url: '/project/channel',
    method: 'post',
    data: data
  })
}

// 批量新增渠道
export function addChannelBatch(data) {
  return request({
    url: '/project/channel/batch',
    method: 'post',
    data: data
  })
}

// 修改渠道
export function updateChannel(data) {
  return request({
    url: '/project/channel',
    method: 'put',
    data: data
  })
}

// 批量修改渠道
export function updateChannelBatch(data) {
  return request({
    url: '/project/channel/batch',
    method: 'put',
    data: data
  })
}

// 删除渠道
export function delChannel(channelId) {
  return request({
    url: '/project/channel/' + channelId,
    method: 'delete'
  })
}
