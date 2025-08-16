<template>
  <div class="inheritance-visualization">
    <div class="visualization-header">
      <h3>权限继承关系图</h3>
      <div class="header-actions">
        <el-button size="mini" @click="refreshData">刷新</el-button>
        <el-button size="mini" @click="expandAll">展开全部</el-button>
        <el-button size="mini" @click="collapseAll">折叠全部</el-button>
      </div>
    </div>

    <div class="visualization-content" ref="visualizationContainer">
      <!-- 角色层级树 -->
      <div class="role-hierarchy">
        <el-tree
          ref="roleTree"
          :data="roleHierarchy"
          :props="treeProps"
          :expand-on-click-node="false"
          :default-expand-all="false"
          node-key="roleId"
          class="role-tree"
        >
          <span class="custom-tree-node" slot-scope="{ node, data }">
            <div class="role-node" :class="getRoleNodeClass(data)">
              <div class="role-info">
                <i :class="getRoleIcon(data)" style="margin-right: 5px;"></i>
                <span class="role-name">{{ data.roleName }}</span>
                <el-tag size="mini" :type="getRoleTagType(data)" style="margin-left: 5px;">
                  {{ getRoleTypeText(data) }}
                </el-tag>
              </div>
              
              <div class="role-actions">
                <el-button 
                  size="mini" 
                  type="text" 
                  @click="showRoleDetails(data)"
                  icon="el-icon-view">
                  详情
                </el-button>
                <el-button 
                  size="mini" 
                  type="text" 
                  @click="validateRoleInheritance(data)"
                  icon="el-icon-check">
                  验证
                </el-button>
                <el-button 
                  v-if="data.hasInheritanceIssues"
                  size="mini" 
                  type="text" 
                  @click="fixRoleInheritance(data)"
                  icon="el-icon-tools"
                  style="color: #F56C6C;">
                  修复
                </el-button>
              </div>
            </div>

            <!-- 权限继承状态指示器 -->
            <div class="inheritance-indicators" v-if="data.inheritanceStatus">
              <el-tooltip 
                v-for="indicator in data.inheritanceStatus" 
                :key="indicator.type"
                :content="indicator.tooltip" 
                placement="top">
                <i 
                  :class="indicator.icon" 
                  :style="{ color: indicator.color }"
                  style="margin-left: 3px;">
                </i>
              </el-tooltip>
            </div>
          </span>
        </el-tree>
      </div>

      <!-- 权限流向图 -->
      <div class="permission-flow" v-if="selectedRole">
        <h4>权限流向：{{ selectedRole.roleName }}</h4>
        <div class="flow-diagram" ref="flowDiagram">
          <!-- 这里可以集成图表库如 ECharts 或 D3.js 来绘制权限流向图 -->
          <div class="flow-placeholder">
            <p>权限流向图</p>
            <p>从 {{ getParentRoleName() }} 继承到 {{ selectedRole.roleName }}</p>
          </div>
        </div>
      </div>
    </div>

    <!-- 角色详情对话框 -->
    <el-dialog 
      title="角色详情" 
      :visible.sync="detailDialogVisible" 
      width="800px" 
      append-to-body>
      <div v-if="selectedRoleDetail">
        <el-descriptions :column="2" border>
          <el-descriptions-item label="角色名称">{{ selectedRoleDetail.roleName }}</el-descriptions-item>
          <el-descriptions-item label="权限字符">{{ selectedRoleDetail.roleKey }}</el-descriptions-item>
          <el-descriptions-item label="角色类型">{{ getRoleTypeText(selectedRoleDetail) }}</el-descriptions-item>
          <el-descriptions-item label="状态">
            <dict-tag :options="statusOptions" :value="selectedRoleDetail.status"/>
          </el-descriptions-item>
          <el-descriptions-item label="创建时间" :span="2">{{ selectedRoleDetail.createTime }}</el-descriptions-item>
        </el-descriptions>

        <el-divider content-position="left">权限继承分析</el-divider>
        <div class="inheritance-analysis">
          <el-row :gutter="20">
            <el-col :span="8">
              <el-card shadow="never">
                <div slot="header">继承权限</div>
                <div class="permission-count">{{ inheritedPermissionCount }}</div>
              </el-card>
            </el-col>
            <el-col :span="8">
              <el-card shadow="never">
                <div slot="header">自有权限</div>
                <div class="permission-count">{{ ownPermissionCount }}</div>
              </el-card>
            </el-col>
            <el-col :span="8">
              <el-card shadow="never">
                <div slot="header">总权限</div>
                <div class="permission-count">{{ totalPermissionCount }}</div>
              </el-card>
            </el-col>
          </el-row>
        </div>

        <el-divider content-position="left">权限列表</el-divider>
        <el-table :data="rolePermissions" style="width: 100%">
          <el-table-column prop="menuName" label="菜单名称" />
          <el-table-column prop="perms" label="权限标识" />
          <el-table-column label="权限来源" align="center">
            <template slot-scope="scope">
              <el-tag v-if="scope.row.isInherited" type="success" size="mini">继承</el-tag>
              <el-tag v-else type="primary" size="mini">自有</el-tag>
            </template>
          </el-table-column>
        </el-table>
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button @click="detailDialogVisible = false">关 闭</el-button>
      </div>
    </el-dialog>

    <!-- 验证结果对话框 -->
    <el-dialog 
      title="权限继承验证结果" 
      :visible.sync="validationDialogVisible" 
      width="600px" 
      append-to-body>
      <div v-if="validationResult">
        <el-alert 
          :title="validationResult.message"
          :type="validationResult.valid ? 'success' : 'error'"
          :closable="false"
          style="margin-bottom: 20px;">
        </el-alert>

        <div v-if="!validationResult.valid && validationResult.exceededPermissions">
          <h4>超出权限范围的菜单：</h4>
          <el-table :data="exceededPermissionList" style="width: 100%">
            <el-table-column prop="menuName" label="菜单名称" />
            <el-table-column prop="perms" label="权限标识" />
            <el-table-column label="操作" align="center">
              <template slot-scope="scope">
                <el-button size="mini" type="danger" @click="removePermission(scope.row)">移除</el-button>
              </template>
            </el-table-column>
          </el-table>
        </div>
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button v-if="validationResult && !validationResult.valid" type="primary" @click="fixAllIssues">一键修复</el-button>
        <el-button @click="validationDialogVisible = false">关 闭</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
export default {
  name: 'InheritanceVisualization',
  props: {
    // 角色层级数据
    roleHierarchy: {
      type: Array,
      default: () => []
    },
    // 当前选中的角色
    currentRole: {
      type: Object,
      default: null
    }
  },
  data() {
    return {
      selectedRole: null,
      selectedRoleDetail: null,
      detailDialogVisible: false,
      validationDialogVisible: false,
      validationResult: null,
      rolePermissions: [],
      exceededPermissionList: [],
      inheritedPermissionCount: 0,
      ownPermissionCount: 0,
      totalPermissionCount: 0,
      statusOptions: [
        { label: '正常', value: '0' },
        { label: '停用', value: '1' }
      ],
      treeProps: {
        children: 'children',
        label: 'roleName'
      }
    };
  },
  methods: {
    // 刷新数据
    refreshData() {
      this.$emit('refresh');
    },

    // 展开全部
    expandAll() {
      this.$refs.roleTree.store._getAllNodes().forEach(node => {
        node.expanded = true;
      });
    },

    // 折叠全部
    collapseAll() {
      this.$refs.roleTree.store._getAllNodes().forEach(node => {
        node.expanded = false;
      });
    },

    // 获取角色节点样式类
    getRoleNodeClass(role) {
      const classes = ['role-node-base'];
      if (role.hasInheritanceIssues) {
        classes.push('role-node-error');
      } else {
        classes.push('role-node-normal');
      }
      return classes.join(' ');
    },

    // 获取角色图标
    getRoleIcon(role) {
      if (role.customerId) {
        return 'el-icon-user';
      } else if (role.agentId) {
        return 'el-icon-office-building';
      } else {
        return 'el-icon-setting';
      }
    },

    // 获取角色标签类型
    getRoleTagType(role) {
      if (role.customerId) {
        return 'success';
      } else if (role.agentId) {
        return 'warning';
      } else {
        return 'info';
      }
    },

    // 获取角色类型文本
    getRoleTypeText(role) {
      if (role.customerId) {
        return '终端客户';
      } else if (role.agentId) {
        return '渠道伙伴';
      } else {
        return '系统角色';
      }
    },

    // 显示角色详情
    showRoleDetails(role) {
      this.selectedRole = role;
      this.selectedRoleDetail = role;
      this.loadRolePermissions(role.roleId);
      this.detailDialogVisible = true;
    },

    // 验证角色继承
    validateRoleInheritance(role) {
      this.$emit('validate-inheritance', role.roleId, (result) => {
        this.validationResult = result;
        this.validationDialogVisible = true;
        
        if (!result.valid && result.exceededPermissions) {
          this.loadExceededPermissions(result.exceededPermissions);
        }
      });
    },

    // 修复角色继承
    fixRoleInheritance(role) {
      this.$emit('fix-inheritance', role.roleId, (result) => {
        if (result.fixed) {
          this.$message.success('权限继承关系修复成功');
          this.refreshData();
        } else {
          this.$message.error('权限继承关系修复失败：' + result.message);
        }
      });
    },

    // 加载角色权限
    loadRolePermissions(roleId) {
      this.$emit('load-permissions', roleId, (permissions) => {
        this.rolePermissions = permissions || [];
        this.calculatePermissionCounts();
      });
    },

    // 加载超出权限的详细信息
    loadExceededPermissions(exceededPermissionIds) {
      this.$emit('load-exceeded-permissions', exceededPermissionIds, (permissions) => {
        this.exceededPermissionList = permissions || [];
      });
    },

    // 计算权限数量
    calculatePermissionCounts() {
      this.inheritedPermissionCount = this.rolePermissions.filter(p => p.isInherited).length;
      this.ownPermissionCount = this.rolePermissions.filter(p => !p.isInherited).length;
      this.totalPermissionCount = this.rolePermissions.length;
    },

    // 移除权限
    removePermission(permission) {
      this.$emit('remove-permission', permission, () => {
        this.loadRolePermissions(this.selectedRole.roleId);
      });
    },

    // 一键修复所有问题
    fixAllIssues() {
      if (this.validationResult && !this.validationResult.valid) {
        this.fixRoleInheritance(this.selectedRole);
        this.validationDialogVisible = false;
      }
    },

    // 获取父角色名称
    getParentRoleName() {
      // 这里需要根据实际的层级关系来获取父角色名称
      return '上级角色';
    }
  },

  watch: {
    currentRole: {
      handler(newRole) {
        if (newRole) {
          this.selectedRole = newRole;
        }
      },
      immediate: true
    }
  }
};
</script>

<style scoped>
.inheritance-visualization {
  border: 1px solid #e5e6e7;
  border-radius: 4px;
  background: #ffffff;
}

.visualization-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 15px 20px;
  border-bottom: 1px solid #e5e6e7;
  background: #f5f5f5;
}

.visualization-header h3 {
  margin: 0;
  color: #303133;
}

.visualization-content {
  padding: 20px;
}

.role-hierarchy {
  margin-bottom: 20px;
}

.custom-tree-node {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: space-between;
  font-size: 14px;
  padding-right: 8px;
}

.role-node {
  display: flex;
  align-items: center;
  justify-content: space-between;
  width: 100%;
  padding: 5px 10px;
  border-radius: 4px;
  transition: all 0.3s;
}

.role-node-normal {
  background: #f0f9ff;
  border: 1px solid #b3d8ff;
}

.role-node-error {
  background: #fef0f0;
  border: 1px solid #fbc4c4;
}

.role-info {
  display: flex;
  align-items: center;
}

.role-name {
  font-weight: 500;
}

.role-actions {
  display: flex;
  gap: 5px;
}

.inheritance-indicators {
  margin-left: 10px;
}

.permission-flow {
  border-top: 1px solid #e5e6e7;
  padding-top: 20px;
}

.flow-diagram {
  height: 200px;
  border: 1px dashed #d9d9d9;
  border-radius: 4px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: #fafafa;
}

.flow-placeholder {
  text-align: center;
  color: #999;
}

.inheritance-analysis {
  margin: 20px 0;
}

.permission-count {
  font-size: 24px;
  font-weight: bold;
  color: #409eff;
  text-align: center;
}
</style>
