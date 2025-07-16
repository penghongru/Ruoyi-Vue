// 供应商用户管理路由配置
export default {
  path: '/system/supplier-user',
  component: () => import('@/views/system/supplier-user/index'),
  name: 'SupplierUser',
  meta: {
    title: '供应商用户管理',
    icon: 'peoples',
    roles: ['admin', 'system:user:list']
  }
}
