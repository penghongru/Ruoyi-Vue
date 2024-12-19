import request from '@/utils/request'

// 导入贮存设备列表
export function storageImport (data) {
  return request({
    url: '/platform/ah/storage/import',
    method: 'post',
    data: data
  })
}

// 导入危废列表
export function wasteImport (data) {
  return request({
    url: '/platform/ah/waste/import',
    method: 'post',
    data: data
  })
}

// 导入产废设施列表
export function wasteSourceImport (data) {
  return request({
    url: '/platform/ah/waste_source/import',
    method: 'post',
    data: data
  })
}
