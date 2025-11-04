import request from '@/utils/request'

// 获取当前租户的预设项列表
export function getCurrentTenantPresetItems() {
  return request({
    url: '/basic/defect_reason_preset/current',
    method: 'get'
  })
}

// 保存或更新当前租户的预设项配置
export function saveOrUpdateCurrentTenantPreset(data) {
  return request({
    url: '/basic/defect_reason_preset/current',
    method: 'post',
    data: data
  })
}

