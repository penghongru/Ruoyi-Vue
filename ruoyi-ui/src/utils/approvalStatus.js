/**
 * 审批状态工具类
 * 用于统一处理审批状态的显示和转换
 */

/**
 * 审批状态映射
 */
export const APPROVAL_STATUS_MAP = {
  'pending': '待审批',
  'processing': '审批中', 
  'approved': '已通过',
  'rejected': '已驳回',
  'cancelled': '已撤销'
}

/**
 * 审批状态类型映射（用于el-tag的type属性）
 */
export const APPROVAL_STATUS_TYPE_MAP = {
  'pending': 'warning',
  'processing': 'primary',
  'approved': 'success', 
  'rejected': 'danger',
  'cancelled': 'info'
}

/**
 * 获取审批状态的中文显示
 * @param {string} status 审批状态英文标识
 * @returns {string} 中文显示名称
 */
export function getApprovalStatusLabel(status) {
  return APPROVAL_STATUS_MAP[status] || status || '未知'
}

/**
 * 获取审批状态的类型（用于样式）
 * @param {string} status 审批状态英文标识
 * @returns {string} 类型标识
 */
export function getApprovalStatusType(status) {
  return APPROVAL_STATUS_TYPE_MAP[status] || 'info'
}

/**
 * 判断是否可以编辑
 * @param {string} status 审批状态
 * @returns {boolean} 是否可以编辑
 */
export function canEdit(status) {
  return status === 'pending' || status === 'rejected'
}

/**
 * 判断是否可以删除
 * @param {string} status 审批状态
 * @returns {boolean} 是否可以删除
 */
export function canDelete(status) {
  return status === 'pending' || status === 'rejected'
}

/**
 * 判断是否可以提交审批
 * @param {string} status 审批状态
 * @returns {boolean} 是否可以提交审批
 */
export function canSubmitApproval(status) {
  return status === 'pending'
}

/**
 * 获取操作按钮的提示信息
 * @param {string} action 操作类型 (edit/delete/submit)
 * @param {string} status 审批状态
 * @returns {string} 提示信息
 */
export function getActionTooltip(action, status) {
  const statusLabel = getApprovalStatusLabel(status)
  
  switch (action) {
    case 'edit':
      return canEdit(status) ? '编辑' : `${statusLabel}状态不可编辑`
    case 'delete':
      return canDelete(status) ? '删除' : `${statusLabel}状态不可删除`
    case 'submit':
      return canSubmitApproval(status) ? '提交审批' : `${statusLabel}状态不可提交审批`
    default:
      return ''
  }
}

/**
 * 审批状态选项（用于下拉框）
 */
export const APPROVAL_STATUS_OPTIONS = [
  { label: '待审批', value: 'pending' },
  { label: '审批中', value: 'processing' },
  { label: '已通过', value: 'approved' },
  { label: '已驳回', value: 'rejected' },
  { label: '已撤销', value: 'cancelled' }
]

/**
 * 根据审批单状态同步基础数据状态
 * @param {string} approvalOrderStatus 审批单状态
 * @returns {string} 基础数据应该显示的状态
 */
export function syncStatusFromApprovalOrder(approvalOrderStatus) {
  // 审批单状态到基础数据状态的映射
  const statusMap = {
    'pending': 'pending',
    'processing': 'processing', 
    'approved': 'approved',
    'rejected': 'rejected',
    'cancelled': 'cancelled'
  }
  
  return statusMap[approvalOrderStatus] || 'pending'
}
