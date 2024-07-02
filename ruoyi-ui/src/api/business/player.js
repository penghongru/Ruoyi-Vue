import request from '@/utils/request'

// 查询选手列表
export function listPlayer(query) {
  return request({
    url: '/business/player/list',
    method: 'get',
    params: query
  })
}

// 查询选手详细
export function getPlayer(playerId) {
  return request({
    url: '/business/player/' + playerId,
    method: 'get'
  })
}

// 新增选手
export function addPlayer(data) {
  return request({
    url: '/business/player',
    method: 'post',
    data: data
  })
}

// 批量新增选手
export function addPlayerBatch(data) {
  return request({
    url: '/business/player/batch',
    method: 'post',
    data: data
  })
}

// 修改选手
export function updatePlayer(data) {
  return request({
    url: '/business/player',
    method: 'put',
    data: data
  })
}

// 批量修改选手
export function updatePlayerBatch(data) {
  return request({
    url: '/business/player/batch',
    method: 'put',
    data: data
  })
}

// 删除选手
export function delPlayer(playerId) {
  return request({
    url: '/business/player/' + playerId,
    method: 'delete'
  })
}
// 随机加票
export function randomAddition(noteId) {
  return request({
    url: '/business/player/random/add/total/'+noteId,
    method: 'post',

  })
}


