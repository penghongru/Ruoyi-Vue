// 租户审批单相关路由配置
export const tenantApprovalOrderRoutes = {
  path: '/basic/tenant_approval_order',
  component: () => import('@/layout'),
  hidden: true,
  permissions: ['basic:tenant_approval_order:list'],
  children: [
    {
      path: 'detail',
      component: () => import('./detail'),
      name: 'TenantApprovalOrderDetail',
      meta: { 
        title: '审批单详情', 
        activeMenu: '/basic/tenant_approval_order',
        noCache: true
      }
    }
  ]
};
