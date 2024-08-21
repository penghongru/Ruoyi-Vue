// 引用网络请求中间件
import request from './../utils/request';


//投票信息
export function getVotingInformation(noteId) {
	return request({
		url: '/business/note/' + noteId,
		method: 'get',
	})
}

export function listNote(query) {
	return request({
		url: '/business/note/list',
		method: 'get',
		params: query
	})
}




//投票信息
export function getNoteInfoById(noteId) {
	return request({
		url: '/business/note/' + noteId,
		method: 'get',
	})
}
