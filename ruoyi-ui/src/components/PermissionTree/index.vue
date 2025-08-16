<template>
  <div class="permission-tree">
    <div class="tree-header">
      <el-row :gutter="10">
        <el-col :span="6">
          <el-checkbox v-model="expandAll" @change="handleExpandAll">展开/折叠</el-checkbox>
        </el-col>
        <el-col :span="6">
          <el-checkbox v-model="selectAll" @change="handleSelectAll">全选/全不选</el-checkbox>
        </el-col>
        <el-col :span="6">
          <el-checkbox v-model="checkStrictly" @change="handleCheckStrictly">父子联动</el-checkbox>
        </el-col>
        <el-col :span="6">
          <el-button size="mini" type="primary" @click="validatePermissions">验证权限</el-button>
        </el-col>
      </el-row>
    </div>
    
    <div class="tree-content">
      <el-tree
        ref="tree"
        :data="treeData"
        :props="defaultProps"
        :check-strictly="!checkStrictly"
        :default-checked-keys="defaultCheckedKeys"
        :default-expanded-keys="defaultExpandedKeys"
        show-checkbox
        node-key="id"
        class="permission-tree-main"
        @check="handleNodeCheck"
      >
        <span class="custom-tree-node" slot-scope="{ node, data }">
          <span class="node-label">
            <i :class="getNodeIcon(data)" style="margin-right: 5px;"></i>
            {{ node.label }}
          </span>
          <span class="node-actions" v-if="showActions">
            <el-tooltip v-if="data.perms" :content="data.perms" placement="top">
              <el-tag size="mini" type="info">{{ data.perms }}</el-tag>
            </el-tooltip>
            <el-tooltip v-if="isInheritedPermission(data.id)" content="继承权限" placement="top">
              <i class="el-icon-share" style="color: #67C23A; margin-left: 5px;"></i>
            </el-tooltip>
            <el-tooltip v-if="isExceededPermission(data.id)" content="超出权限范围" placement="top">
              <i class="el-icon-warning" style="color: #F56C6C; margin-left: 5px;"></i>
            </el-tooltip>
          </span>
        </span>
      </el-tree>
    </div>

    <div class="tree-footer" v-if="showValidation">
      <el-alert
        v-if="validationResult"
        :title="validationResult.message"
        :type="validationResult.valid ? 'success' : 'warning'"
        :closable="false"
        style="margin-top: 10px;">
        <div v-if="!validationResult.valid && validationResult.exceededPermissions">
          <p>超出权限范围的菜单：</p>
          <el-tag 
            v-for="menuId in validationResult.exceededPermissions" 
            :key="menuId" 
            type="danger" 
            size="mini" 
            style="margin: 2px;">
            {{ getMenuNameById(menuId) }}
          </el-tag>
        </div>
      </el-alert>
    </div>
  </div>
</template>

<script>
export default {
  name: 'PermissionTree',
  props: {
    // 树形数据
    treeData: {
      type: Array,
      default: () => []
    },
    // 默认选中的节点
    defaultCheckedKeys: {
      type: Array,
      default: () => []
    },
    // 默认展开的节点
    defaultExpandedKeys: {
      type: Array,
      default: () => []
    },
    // 继承的权限ID列表
    inheritedPermissions: {
      type: Array,
      default: () => []
    },
    // 是否显示操作按钮
    showActions: {
      type: Boolean,
      default: true
    },
    // 是否显示验证结果
    showValidation: {
      type: Boolean,
      default: true
    },
    // 权限验证函数
    validateFunction: {
      type: Function,
      default: null
    }
  },
  data() {
    return {
      expandAll: false,
      selectAll: false,
      checkStrictly: true,
      validationResult: null,
      defaultProps: {
        children: 'children',
        label: 'label'
      }
    };
  },
  methods: {
    // 展开/折叠所有节点
    handleExpandAll(value) {
      this.expandAll = value;
      this.setTreeExpanded(this.treeData, value);
    },
    
    // 全选/全不选
    handleSelectAll(value) {
      this.selectAll = value;
      if (value) {
        this.$refs.tree.setCheckedNodes(this.getAllNodes(this.treeData));
      } else {
        this.$refs.tree.setCheckedKeys([]);
      }
      this.emitChange();
    },
    
    // 父子联动切换
    handleCheckStrictly(value) {
      this.checkStrictly = value;
      // 重新设置选中状态
      const checkedKeys = this.$refs.tree.getCheckedKeys();
      this.$nextTick(() => {
        this.$refs.tree.setCheckedKeys(checkedKeys);
      });
    },
    
    // 节点选中事件
    handleNodeCheck(data, checked) {
      this.emitChange();
      
      // 自动验证权限
      if (this.validateFunction) {
        this.validatePermissions();
      }
    },
    
    // 验证权限
    validatePermissions() {
      if (!this.validateFunction) {
        return;
      }
      
      const checkedKeys = this.getCheckedKeys();
      this.validateFunction(checkedKeys).then(response => {
        this.validationResult = {
          valid: true,
          message: '权限验证通过'
        };
      }).catch(error => {
        this.validationResult = {
          valid: false,
          message: '权限验证失败：' + (error.msg || '未知错误'),
          exceededPermissions: this.getExceededPermissions(checkedKeys)
        };
      });
    },
    
    // 获取选中的节点键值
    getCheckedKeys() {
      const checkedKeys = this.$refs.tree.getCheckedKeys();
      const halfCheckedKeys = this.$refs.tree.getHalfCheckedKeys();
      return [...checkedKeys, ...halfCheckedKeys];
    },
    
    // 设置选中的节点
    setCheckedKeys(keys) {
      this.$refs.tree.setCheckedKeys(keys);
    },
    
    // 获取所有节点
    getAllNodes(nodes) {
      let allNodes = [];
      nodes.forEach(node => {
        allNodes.push(node);
        if (node.children && node.children.length > 0) {
          allNodes = allNodes.concat(this.getAllNodes(node.children));
        }
      });
      return allNodes;
    },
    
    // 设置树的展开状态
    setTreeExpanded(nodes, expanded) {
      nodes.forEach(node => {
        this.$refs.tree.store.nodesMap[node.id].expanded = expanded;
        if (node.children && node.children.length > 0) {
          this.setTreeExpanded(node.children, expanded);
        }
      });
    },
    
    // 获取节点图标
    getNodeIcon(data) {
      if (data.menuType === 'M') {
        return 'el-icon-folder';
      } else if (data.menuType === 'C') {
        return 'el-icon-document';
      } else if (data.menuType === 'F') {
        return 'el-icon-key';
      }
      return 'el-icon-menu';
    },
    
    // 判断是否为继承权限
    isInheritedPermission(nodeId) {
      return this.inheritedPermissions.includes(nodeId);
    },
    
    // 判断是否为超出权限范围的权限
    isExceededPermission(nodeId) {
      if (!this.validationResult || this.validationResult.valid) {
        return false;
      }
      return this.validationResult.exceededPermissions && 
             this.validationResult.exceededPermissions.includes(nodeId);
    },
    
    // 获取超出权限范围的权限
    getExceededPermissions(checkedKeys) {
      // 这里需要根据实际业务逻辑实现
      // 比较选中的权限与允许的权限范围
      return [];
    },
    
    // 根据菜单ID获取菜单名称
    getMenuNameById(menuId) {
      const findNode = (nodes, id) => {
        for (let node of nodes) {
          if (node.id === id) {
            return node.label;
          }
          if (node.children) {
            const found = findNode(node.children, id);
            if (found) return found;
          }
        }
        return null;
      };
      return findNode(this.treeData, menuId) || `菜单${menuId}`;
    },
    
    // 发出变更事件
    emitChange() {
      const checkedKeys = this.getCheckedKeys();
      this.$emit('change', checkedKeys);
    }
  },
  
  watch: {
    defaultCheckedKeys: {
      handler(newVal) {
        if (newVal && newVal.length > 0) {
          this.$nextTick(() => {
            this.$refs.tree.setCheckedKeys(newVal);
          });
        }
      },
      immediate: true
    }
  }
};
</script>

<style scoped>
.permission-tree {
  border: 1px solid #e5e6e7;
  border-radius: 4px;
  background: #ffffff;
}

.tree-header {
  padding: 10px;
  border-bottom: 1px solid #e5e6e7;
  background: #f5f5f5;
}

.tree-content {
  padding: 10px;
  max-height: 400px;
  overflow-y: auto;
}

.permission-tree-main {
  width: 100%;
}

.custom-tree-node {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: space-between;
  font-size: 14px;
  padding-right: 8px;
}

.node-label {
  display: flex;
  align-items: center;
}

.node-actions {
  display: flex;
  align-items: center;
}

.tree-footer {
  padding: 10px;
  border-top: 1px solid #e5e6e7;
}
</style>
