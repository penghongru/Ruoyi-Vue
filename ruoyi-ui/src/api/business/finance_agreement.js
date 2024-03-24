import request from '@/utils/request'

// 查询融资协议列表
export function listFinance_agreement(query) {
  return request({
    url: '/business/finance_agreement/list',
    method: 'get',
    params: query
  })
}
// 查询融资协议列表
export function getFinanceAgreementFeeTemplate() {
  return request({
    url: '/business/finance_agreement/feeInfo/template',
    method: 'get',
  })
}

// 查询融资协议详细
export function getFinance_agreement(financeAgreementId) {
  return request({
    url: '/business/finance_agreement/' + financeAgreementId,
    method: 'get'
  })
}

// 新增融资协议
export function addFinance_agreement(data) {
  return request({
    url: '/business/finance_agreement',
    method: 'post',
    data: data
  })
}

// 批量新增融资协议
export function addFinance_agreementBatch(data) {
  return request({
    url: '/business/finance_agreement/batch',
    method: 'post',
    data: data
  })
}

// 修改融资协议
export function updateFinance_agreement(data) {
  return request({
    url: '/business/finance_agreement',
    method: 'put',
    data: data
  })
}

// 批量修改融资协议
export function updateFinance_agreementBatch(data) {
  return request({
    url: '/business/finance_agreement/batch',
    method: 'put',
    data: data
  })
}

// 删除融资协议
export function delFinance_agreement(financeAgreementId) {
  return request({
    url: '/business/finance_agreement/' + financeAgreementId,
    method: 'delete'
  })
}
