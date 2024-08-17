import request from '@/utils/request'

// 查询操作日志列表
export function getContent(logPath) {
  return request({
    url: '/monitor/error/content',
    method: 'post',
    data: {
      logPath: logPath
    }
  })
}
