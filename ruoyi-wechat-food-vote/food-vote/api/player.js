// 引用网络请求中间件
import request from './../utils/request';

// 用户参与活动
export function getPlayerInformation(playerId) {

	return request({
		url: '/business/player/' + playerId,
		method: 'get',
	})
}

// 查询选手列表
export function listPlayer(query) {
	return request({
		url: '/business/player/list',
		method: 'get',
		params: query
	})
}

// 查询选手列表
export function getPlayerList(noteId) {
	return request({
		url: '/business/player/list?pageNum=1&pageSize=10000&noteId=' + noteId,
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