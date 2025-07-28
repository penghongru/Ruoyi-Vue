import request from '@/utils/request'

// 查询通用附件管理列表
export function importInitial(filePath) {
  return request({
    url: '/basic/import?filePath=' + filePath,
    method: 'post',
  })
}

// 查询通用附件管理列表
export function importData(uri, filePath) {
  return request({
    url: '/basic/' + uri + '/import?filePath=' + filePath,
    method: 'post',
  })
}
