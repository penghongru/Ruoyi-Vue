import request from '@/utils/request'

// 查询仓储协议列表
export function listStorage_agreement(query) {
  return request({
    url: '/business/storage_agreement/list',
    method: 'get',
    params: query
  })
}

// 查询仓储协议详细
export function getStorage_agreement(storageAgreementId) {
  return request({
    url: '/business/storage_agreement/' + storageAgreementId,
    method: 'get'
  })
}

// 新增仓储协议
export function addStorage_agreement(data) {
  return request({
    url: '/business/storage_agreement',
    method: 'post',
    data: data
  })
}

// 批量新增仓储协议
export function addStorage_agreementBatch(data) {
  return request({
    url: '/business/storage_agreement/batch',
    method: 'post',
    data: data
  })
}

// 修改仓储协议
export function updateStorage_agreement(data) {
  return request({
    url: '/business/storage_agreement',
    method: 'put',
    data: data
  })
}

// 批量修改仓储协议
export function updateStorage_agreementBatch(data) {
  return request({
    url: '/business/storage_agreement/batch',
    method: 'put',
    data: data
  })
}

// 删除仓储协议
export function delStorage_agreement(storageAgreementId) {
  return request({
    url: '/business/storage_agreement/' + storageAgreementId,
    method: 'delete'
  })
}

//获取仓储协议费用模版
export function getStorageAgreementTemplate() {
  return request({
    url: '/business/storage_agreement/feeInfo/template',
    method: 'get',
  })
}
