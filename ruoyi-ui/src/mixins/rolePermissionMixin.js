/**
 * 角色权限管理混入
 * 提供多租户角色管理的通用权限控制逻辑
 */

export default {
  data() {
    return {
      // 权限控制相关数据
      permissionControl: {
        userType: 'system', // system, customer, agent
        customerId: null,
        agentId: null,
        permissions: [],
        roleManagePermissions: {
          canAdd: false,
          canEdit: false,
          canDelete: false,
          canExport: false,
          canManageInheritance: false,
          canCascadeUpdate: false
        }
      }
    };
  },

  computed: {
    /**
     * 是否为系统用户
     */
    isSystemUser() {
      return this.permissionControl.userType === 'system';
    },

    /**
     * 是否为终端客户用户
     */
    isCustomerUser() {
      return this.permissionControl.userType === 'customer';
    },

    /**
     * 是否为渠道伙伴用户
     */
    isAgentUser() {
      return this.permissionControl.userType === 'agent';
    },

    /**
     * 是否为多租户用户（非系统用户）
     */
    isMultiTenantUser() {
      return this.isCustomerUser || this.isAgentUser;
    },

    /**
     * 获取用户类型显示文本
     */
    userTypeDisplayText() {
      const typeMap = {
        'system': '系统管理员',
        'customer': '终端客户',
        'agent': '渠道伙伴'
      };
      return typeMap[this.permissionControl.userType] || '未知用户';
    },

    /**
     * 获取权限范围描述
     */
    permissionScopeDescription() {
      if (this.isSystemUser) {
        return '拥有全部系统权限，可管理所有角色';
      } else if (this.isCustomerUser) {
        return '仅可管理本客户下的角色，权限范围受限';
      } else if (this.isAgentUser) {
        return '仅可管理本代理商下的角色，权限范围受限';
      }
      return '权限范围未定义';
    },

    /**
     * 是否显示高级功能
     */
    showAdvancedFeatures() {
      return this.isSystemUser || this.hasPermission('basic:roleManage:advanced');
    },

    /**
     * 是否可以管理权限继承
     */
    canManageInheritance() {
      return this.permissionControl.roleManagePermissions.canManageInheritance;
    },

    /**
     * 是否可以执行级联更新
     */
    canCascadeUpdate() {
      return this.permissionControl.roleManagePermissions.canCascadeUpdate;
    }
  },

  methods: {
    /**
     * 初始化权限控制
     */
    async initPermissionControl() {
      await this.loadCurrentUserPermissions();
      this.updateRoleManagePermissions();
    },

    /**
     * 加载当前用户权限信息
     */
    async loadCurrentUserPermissions() {
      try {
        // 检查组件是否提供了 getCurrentUserInfo 方法
        if (typeof this.getCurrentUserInfo === 'function') {
          const response = await this.getCurrentUserInfo();
          if (response && response.data) {
            this.permissionControl.userType = response.data.userType || 'system';
            this.permissionControl.customerId = response.data.customerId;
            this.permissionControl.agentId = response.data.agentId;
            this.permissionControl.permissions = response.data.permissions || [];
          }
        } else {
          console.warn('组件未提供 getCurrentUserInfo 方法，使用默认权限设置');
          // 设置默认值
          this.permissionControl.userType = 'system';
        }
      } catch (error) {
        console.warn('获取用户权限信息失败:', error);
        // 设置默认值
        this.permissionControl.userType = 'system';
      }
    },

    /**
     * 更新角色管理权限
     */
    updateRoleManagePermissions() {
      const permissions = this.permissionControl.permissions;

      this.permissionControl.roleManagePermissions = {
        canAdd: this.hasPermission('basic:roleManage:add'),
        canEdit: this.hasPermission('basic:roleManage:edit'),
        canDelete: this.hasPermission('basic:roleManage:remove'),
        canExport: this.hasPermission('basic:roleManage:export'),
        canManageInheritance: this.hasPermission('basic:roleManage:auth') || this.isSystemUser,
        canCascadeUpdate: this.hasPermission('basic:roleManage:edit') || this.isSystemUser
      };
    },

    /**
     * 检查是否拥有指定权限
     * @param {string} permission 权限标识
     * @returns {boolean}
     */
    hasPermission(permission) {
      if (this.isSystemUser) {
        return true; // 系统用户拥有所有权限
      }
      return this.permissionControl.permissions.includes(permission);
    },

    /**
     * 检查是否拥有任一权限
     * @param {Array} permissions 权限标识数组
     * @returns {boolean}
     */
    hasAnyPermission(permissions) {
      return permissions.some(permission => this.hasPermission(permission));
    },

    /**
     * 检查是否拥有所有权限
     * @param {Array} permissions 权限标识数组
     * @returns {boolean}
     */
    hasAllPermissions(permissions) {
      return permissions.every(permission => this.hasPermission(permission));
    },

    /**
     * 验证角色操作权限
     * @param {Object} role 角色对象
     * @param {string} operation 操作类型：view, edit, delete
     * @returns {boolean}
     */
    validateRoleOperation(role, operation) {
      if (this.isSystemUser) {
        return true;
      }

      // 检查角色归属
      if (this.isCustomerUser) {
        if (!role.customerId || role.customerId !== this.permissionControl.customerId) {
          return false;
        }
      } else if (this.isAgentUser) {
        if (!role.agentId || role.agentId !== this.permissionControl.agentId) {
          return false;
        }
      }

      // 检查操作权限
      switch (operation) {
        case 'view':
          return this.hasPermission('basic:roleManage:query');
        case 'edit':
          return this.hasPermission('basic:roleManage:edit');
        case 'delete':
          return this.hasPermission('basic:roleManage:remove');
        default:
          return false;
      }
    },

    /**
     * 获取权限受限提示信息
     * @param {string} action 操作名称
     * @returns {string}
     */
    getPermissionDeniedMessage(action) {
      if (this.isCustomerUser) {
        return `作为终端客户，您无权执行"${action}"操作，或该操作超出您的权限范围`;
      } else if (this.isAgentUser) {
        return `作为渠道伙伴，您无权执行"${action}"操作，或该操作超出您的权限范围`;
      }
      return `您没有执行"${action}"操作的权限`;
    },

    /**
     * 显示权限不足提示
     * @param {string} action 操作名称
     */
    showPermissionDeniedMessage(action) {
      const message = this.getPermissionDeniedMessage(action);
      this.$modal.msgWarning(message);
    },

    /**
     * 过滤用户可见的角色列表
     * @param {Array} roles 角色列表
     * @returns {Array}
     */
    filterVisibleRoles(roles) {
      if (this.isSystemUser) {
        return roles;
      }

      return roles.filter(role => {
        if (this.isCustomerUser) {
          return role.customerId === this.permissionControl.customerId;
        } else if (this.isAgentUser) {
          return role.agentId === this.permissionControl.agentId;
        }
        return false;
      });
    },

    /**
     * 获取用户类型样式类
     * @returns {string}
     */
    getUserTypeClass() {
      return `user-type-${this.permissionControl.userType}`;
    },

    /**
     * 获取权限级别颜色
     * @returns {string}
     */
    getPermissionLevelColor() {
      if (this.isSystemUser) {
        return '#409eff';
      } else if (this.isCustomerUser) {
        return '#67c23a';
      } else if (this.isAgentUser) {
        return '#e6a23c';
      }
      return '#909399';
    },

    /**
     * 检查功能是否可用
     * @param {string} feature 功能名称
     * @returns {boolean}
     */
    isFeatureAvailable(feature) {
      const featurePermissions = {
        'inheritance': ['basic:roleManage:auth'],
        'cascade': ['basic:roleManage:edit'],
        'export': ['basic:roleManage:export'],
        'advanced': ['basic:roleManage:advanced']
      };

      const requiredPermissions = featurePermissions[feature];
      if (!requiredPermissions) {
        return true;
      }

      return this.hasAnyPermission(requiredPermissions);
    }
  },

  async created() {
    // 组件创建时初始化权限控制
    await this.initPermissionControl();
  }
};
