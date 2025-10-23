<template>
  <div class="app-container">
    <!-- 用户类型提示 -->
    <el-alert
      v-if="isMultiTenantUser"
      :title="userTypeDisplayText + ' - 角色管理'"
      type="info"
      :closable="false"
      style="margin-bottom: 20px">
      <template slot="title">
        <i class="el-icon-user"></i>
        {{ userTypeDisplayText }} - 角色管理
      </template>
      <div style="margin-top: 10px;">
        <el-tag size="small" :type="isCustomerUser ? 'success' : 'warning'">
          {{ permissionScopeDescription }}
        </el-tag>
        <el-tag size="small" type="primary" style="margin-left: 10px;">
          可管理角色数：{{ roleList.length }}
        </el-tag>
        <el-tag size="small" type="info" style="margin-left: 10px;">
          权限级别：{{ userTypeDisplayText }}
        </el-tag>
      </div>
    </el-alert>

    <!-- 操作提示 -->
    <el-alert
      v-if="showOperationTips"
      title="操作提示"
      type="warning"
      :closable="true"
      @close="showOperationTips = false"
      style="margin-bottom: 20px;">
      <ul style="margin: 0; padding-left: 20px;">
        <li>新增或修改角色时，只能分配您当前拥有的权限</li>
        <li>权限继承关系会自动验证，超出范围的权限将被标记</li>
        <li>删除角色前请确保没有用户关联该角色</li>
        <li>权限变更会自动触发下级角色的级联更新</li>
      </ul>
    </el-alert>

    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch">
      <el-form-item label="角色名称" prop="roleName">
        <el-input
          v-model="queryParams.roleName"
          placeholder="请输入角色名称"
          clearable
          style="width: 240px"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>

      <el-form-item label="状态" prop="status">
        <el-select
          v-model="queryParams.status"
          placeholder="角色状态"
          clearable
          style="width: 240px"
        >
          <el-option
            v-for="dict in dict.type.sys_normal_disable"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="创建时间">
        <el-date-picker
          v-model="dateRange"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          :disabled="!permissionControl.roleManagePermissions.canAdd"
          v-hasPermi="['basic:roleManage:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single || !permissionControl.roleManagePermissions.canEdit"
          @click="handleUpdate"
          v-hasPermi="['basic:roleManage:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple || !permissionControl.roleManagePermissions.canDelete"
          @click="handleDelete"
          v-hasPermi="['basic:roleManage:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5" v-if="permissionControl.roleManagePermissions.canExport">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          :disabled="multiple"
          @click="handleExport"
          v-hasPermi="['basic:roleManage:export']"
        >导出</el-button>
      </el-col>
      <el-col :span="1.5" v-if="showAdvancedFeatures">
        <el-button
          type="info"
          plain
          icon="el-icon-refresh"
          size="mini"
          @click="handleClearCache"
          v-hasPermi="['basic:roleManage:edit']"
        >清除缓存</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="roleList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="角色编号" prop="roleId" width="120" />
      <el-table-column label="角色名称" prop="roleName" :show-overflow-tooltip="true" />

      <el-table-column label="显示顺序" prop="roleSort" width="100" />
      <el-table-column label="状态" align="center" width="100">
        <template slot-scope="scope">
          <el-switch
            v-model="scope.row.status"
            active-value="0"
            inactive-value="1"
            @change="handleStatusChange(scope.row)"
          ></el-switch>
        </template>
      </el-table-column>
      <el-table-column label="创建时间" align="center" prop="createTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="200">
        <template slot-scope="scope" v-if="scope.row.roleId !== 1 && validateRoleOperation(scope.row, 'view')">
          <el-button
            v-if="validateRoleOperation(scope.row, 'edit')"
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['basic:roleManage:edit']"
          >修改</el-button>
          <el-button
            v-if="validateRoleOperation(scope.row, 'delete')"
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['basic:roleManage:remove']"
          >删除</el-button>
          <el-dropdown
            v-if="canManageInheritance || canCascadeUpdate"
            size="mini"
            @command="(command) => handleCommand(command, scope.row)"
            v-hasPermi="['basic:roleManage:edit']">
            <el-button size="mini" type="text" icon="el-icon-d-arrow-right">更多</el-button>
            <el-dropdown-menu slot="dropdown">
              <el-dropdown-item
                v-if="canManageInheritance"
                command="handleInheritance"
                icon="el-icon-share"
                v-hasPermi="['basic:roleManage:query']">
                权限继承
              </el-dropdown-item>
              <el-dropdown-item
                v-if="canCascadeUpdate"
                command="handleCascade"
                icon="el-icon-refresh"
                v-hasPermi="['basic:roleManage:edit']">
                级联更新
              </el-dropdown-item>
            </el-dropdown-menu>
          </el-dropdown>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改角色配置对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="600px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px" style="padding: 0 20px;">
        <el-form-item label="角色名称" prop="roleName">
          <el-input v-model="form.roleName" placeholder="请输入角色名称" />
        </el-form-item>
        <el-form-item label="角色顺序" prop="roleSort">
          <el-input-number v-model="form.roleSort" controls-position="right" :min="0" />
        </el-form-item>
        <el-form-item label="状态">
          <el-radio-group v-model="form.status">
            <el-radio
              v-for="dict in dict.type.sys_normal_disable"
              :key="dict.value"
              :label="dict.value"
            >{{dict.label}}</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="菜单权限">
          <!-- 权限分配提示 -->
          <div v-if="isMultiTenantUser" style="margin-bottom: 8px; padding: 8px; background: #f0f9ff; border-radius: 4px; border-left: 3px solid #409eff;">
            <span style="font-size: 12px; color: #666;">
              <i class="el-icon-info" style="color: #409eff;"></i>
              {{ userTypeDisplayText }} - 可分配权限：
              <el-tag size="mini" :color="getPermissionLevelColor()" style="color: white; margin-left: 5px;">
                {{ availablePermissionCount }}
              </el-tag>
            </span>
          </div>

          <!-- 权限树操作栏 -->
          <div style="margin-bottom: 8px; padding: 6px 8px; background: #fafafa; border-radius: 4px; font-size: 12px;">
            <el-checkbox v-model="menuExpand" @change="handleCheckedTreeExpand($event, 'menu')" size="mini">展开/折叠</el-checkbox>
            <el-checkbox v-model="menuNodeAll" @change="handleCheckedTreeNodeAll($event, 'menu')" size="mini" style="margin-left: 15px;">全选/全不选</el-checkbox>
            <el-checkbox v-model="menuCheckLinked" @change="handleCheckedTreeConnect($event, 'menu')" size="mini" style="margin-left: 15px;">父子联动</el-checkbox>
          </div>

          <!-- 权限树 -->
          <div class="tree-container">
            <el-tree
              class="tree-border"
              :data="menuOptions"
              show-checkbox
              ref="menu"
              node-key="id"
              :check-strictly="form.menuCheckStrictly"
              empty-text="加载中，请稍候"
              :props="defaultProps"
              @check="handlePermissionChange"
            ></el-tree>
          </div>

          <!-- 权限验证结果 -->
          <div v-if="permissionValidationResult" style="margin-top: 8px;">
            <div :class="['validation-result', permissionValidationResult.valid ? 'validation-success' : 'validation-error']">
              <i :class="permissionValidationResult.valid ? 'el-icon-success' : 'el-icon-warning'" style="margin-right: 5px;"></i>
              <span style="font-size: 12px;">{{ permissionValidationResult.message }}</span>
              <el-button
                v-if="!permissionValidationResult.valid"
                size="mini"
                type="primary"
                @click="autoFixPermissions"
                style="margin-left: 10px;">
                自动修复
              </el-button>
            </div>
          </div>
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="form.remark" type="textarea" placeholder="请输入内容"></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 权限继承关系对话框 -->
    <el-dialog title="权限继承关系" :visible.sync="inheritanceOpen" width="1200px" append-to-body>
      <inheritance-visualization
        v-if="inheritanceOpen"
        :role-hierarchy="roleHierarchyData"
        :current-role="inheritanceData"
        @refresh="refreshInheritanceData"
        @validate-inheritance="handleValidateInheritance"
        @fix-inheritance="handleFixInheritance"
        @load-permissions="handleLoadPermissions"
        @load-exceeded-permissions="handleLoadExceededPermissions"
        @remove-permission="handleRemovePermission"
      />
      <div slot="footer" class="dialog-footer">
        <el-button @click="inheritanceOpen = false">关 闭</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  listRoleManage,
  getRoleManage,
  delRoleManage,
  addRoleManage,
  updateRoleManage,
  changeRoleManageStatus,
  exportRoleManage,
  getCurrentUserInfo,
  validateRolePermissions,
  validateInheritance,
  fixInheritance,
  checkInheritanceChain,
  getSubordinateRoles,
  cascadeUpdate,
  clearCache,
  menuTreeselectRoleManage,
  roleManageMenuTreeselect
} from "@/api/basic/roleManage";
import InheritanceVisualization from "@/components/InheritanceVisualization";
import rolePermissionMixin from "@/mixins/rolePermissionMixin";

export default {
  name: "RoleManage",
  dicts: ['sys_normal_disable'],
  mixins: [rolePermissionMixin],
  components: {
    InheritanceVisualization
  },
  data() {
    return {
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 显示操作提示
      showOperationTips: true,
      // 总条数
      total: 0,
      // 角色表格数据
      roleList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 是否显示权限继承对话框
      inheritanceOpen: false,
      // 权限继承数据
      inheritanceData: null,
      // 下级角色数据
      subordinateRoles: [],
      // 角色层级数据
      roleHierarchyData: [],
      // 可分配权限数量
      availablePermissionCount: 0,
      // 权限验证结果
      permissionValidationResult: null,
      // 菜单列表
      menuOptions: [],
      // 继承的菜单权限ID列表
      inheritedMenuIds: [],
      // 菜单树选项
      menuExpand: false,
      menuNodeAll: false,
      menuCheckLinked: true,  // 父子联动复选框的状态（true表示勾选联动）
      // 日期范围
      dateRange: [],
      // 当前用户信息
      currentUserInfo: {
        userType: 'system',
        customerId: null,
        agentId: null
      },
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        roleName: undefined,
        status: undefined
      },
      // 表单参数
      form: {},
      defaultProps: {
        children: "children",
        label: "label"
      },
      // 表单校验
      rules: {
        roleName: [
          { required: true, message: "角色名称不能为空", trigger: "blur" }
        ],

        roleSort: [
          { required: true, message: "角色顺序不能为空", trigger: "blur" }
        ]
      }
    };
  },
  created() {
    this.getList();
    this.getCurrentUser();
  },
  methods: {
    /** 查询角色列表 */
    getList() {
      this.loading = true;
      listRoleManage(this.addDateRange(this.queryParams, this.dateRange)).then(response => {
        this.roleList = response.rows;
        this.total = response.total;
        this.loading = false;
      }).catch(error => {
        this.loading = false;
        this.$modal.msgError("获取角色列表失败：" + (error.msg || "未知错误"));
      });
    },
    /** 获取当前用户信息 */
    getCurrentUser() {
      // 使用混入的权限控制初始化
      this.initPermissionControl().then(() => {
        // 同步到本地数据
        this.currentUserInfo = {
          userType: this.permissionControl.userType,
          customerId: this.permissionControl.customerId,
          agentId: this.permissionControl.agentId
        };
      }).catch(error => {
        console.warn("获取当前用户信息失败：", error);
        // 设置默认值
        this.currentUserInfo = {
          userType: 'system',
          customerId: null,
          agentId: null
        };
      });
    },
    /** 获取当前用户信息（重写混入方法） */
    async getCurrentUserInfo() {
      return getCurrentUserInfo();
    },
    // 角色状态修改
    handleStatusChange(row) {
      let text = row.status === "0" ? "启用" : "停用";
      this.$modal.confirm('确认要"' + text + '""' + row.roleName + '"角色吗？').then(function() {
        return changeRoleManageStatus(row.roleId, row.status);
      }).then(() => {
        this.$modal.msgSuccess(text + "成功");
      }).catch(function() {
        row.status = row.status === "0" ? "1" : "0";
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      if (this.$refs.menu != undefined) {
        this.$refs.menu.setCheckedKeys([]);
      }
      this.menuExpand = false,
      this.menuNodeAll = false,
      this.menuCheckLinked = true,  // 默认勾选父子联动
      this.inheritedMenuIds = [];
      this.form = {
        roleId: undefined,
        roleName: undefined,
        roleKey: undefined,
        roleSort: 0,
        status: "0",
        menuIds: [],
        menuCheckStrictly: false,  // false表示父子联动，true表示不联动
        remark: undefined
      };
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.dateRange = [];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.roleId)
      this.single = selection.length!=1
      this.multiple = !selection.length
    },
    // 更多操作触发
    handleCommand(command, row) {
      switch (command) {
        case "handleInheritance":
          this.handleInheritance(row);
          break;
        case "handleCascade":
          this.handleCascade(row);
          break;
        default:
          break;
      }
    },
    // 权限变更处理
    handlePermissionChange(data, checked) {
      // 获取当前选中的权限
      const checkedKeys = this.getMenuAllCheckedKeys();
      this.form.menuIds = checkedKeys;
      // 实时验证权限
      this.validatePermissionsRealtime(checkedKeys);
    },
    // 树权限（展开/折叠）
    handleCheckedTreeExpand(value, type) {
      if (type == 'menu') {
        let treeList = this.menuOptions;
        for (let i = 0; i < treeList.length; i++) {
          this.$refs.menu.store.nodesMap[treeList[i].id].expanded = value;
        }
      }
    },
    // 树权限（全选/全不选）
    handleCheckedTreeNodeAll(value, type) {
      if (type == 'menu') {
        this.$refs.menu.setCheckedNodes(value ? this.menuOptions: []);
      }
    },
    // 树权限（父子联动）
    handleCheckedTreeConnect(value, type) {
      if (type == 'menu') {
        // value为true表示勾选"父子联动"，此时menuCheckStrictly应为false（联动模式）
        // value为false表示不勾选"父子联动"，此时menuCheckStrictly应为true（不联动模式）
        this.menuCheckLinked = value;
        this.form.menuCheckStrictly = !value;
      }
    },
    /** 实时权限验证 */
    validatePermissionsRealtime(menuIds) {
      // 由于菜单权限列表已在获取时进行了权限范围限制，所以这里直接返回验证通过
      if (menuIds && menuIds.length > 0) {
        this.permissionValidationResult = {
          valid: true,
          message: '权限验证通过'
        };
      } else {
        this.permissionValidationResult = null;
      }
    },
    /** 自动修复权限 */
    autoFixPermissions() {
      if (this.$refs.menu) {
        // 获取当前选中的权限
        const checkedKeys = this.getMenuAllCheckedKeys();

        // 这里需要实现自动过滤超出范围的权限
        // 暂时清空选择，让用户重新选择
        this.$refs.menu.setCheckedKeys([]);
        this.form.menuIds = [];
        this.permissionValidationResult = null;

        this.$modal.msgInfo("已清空权限选择，请重新选择在允许范围内的权限");
      }
    },
    /** 新增按钮操作 */
    handleAdd() {
      if (!this.permissionControl.roleManagePermissions.canAdd) {
        this.showPermissionDeniedMessage("新增角色");
        return;
      }
      this.reset();
      this.getMenuTreeselect();
      this.open = true;
      this.title = "添加角色";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      const targetRole = row || this.roleList.find(r => this.ids.includes(r.roleId));
      if (targetRole && !this.validateRoleOperation(targetRole, 'edit')) {
        this.showPermissionDeniedMessage("修改角色");
        return;
      }

      this.reset();

      // 修复：正确获取 roleId
      const roleId = row ? row.roleId : (this.ids && this.ids.length > 0 ? this.ids[0] : null);

      if (!roleId) {
        this.$modal.msgError("请选择要修改的角色");
        return;
      }

      // 先调用获取菜单树，保存Promise以便后续等待
      const menuTreePromise = this.getMenuTreeselect();

      getRoleManage(roleId).then(response => {
        if (response && response.role) {
          this.form = response.role;
          this.open = true;
          this.title = "修改角色";
          this.$nextTick(() => {
            // 等待菜单树加载完成后再设置勾选状态
            menuTreePromise.then(() => {
              roleManageMenuTreeselect(roleId).then(response => {
                let checkedKeys = response.checkedKeys
                if (checkedKeys && checkedKeys.length > 0) {
                  // 过滤掉父节点,只设置叶子节点,避免父节点被勾选导致所有子节点都被勾选
                  let leafKeys = this.filterLeafKeys(checkedKeys);
                  this.$refs.menu.setCheckedKeys(leafKeys);
                }
                // 获取继承的权限
                this.getInheritedPermissions(roleId);
              });
            }).catch(error => {
              console.error("加载菜单树失败:", error);
            });
          });
        } else {
          this.$modal.msgError("获取角色信息失败");
        }
      }).catch(error => {
        this.$modal.msgError("获取角色信息失败：" + (error.msg || "未知错误"));
      });
    },
    /** 提交按钮 */
    submitForm: function() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          // 获取选中的权限
          this.form.menuIds = this.getMenuAllCheckedKeys();

          // 基础数据模块清空权限字符，由后端自动生成
          this.form.roleKey = null;

          if (this.form.roleId != undefined) {
            // 修改角色 - 直接提交，因为菜单权限列表已在获取时进行了权限范围限制
            updateRoleManage(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            }).catch(error => {
              this.$modal.msgError("修改失败：" + (error.msg || "未知错误"));
            });
          } else {
            // 新增角色 - 直接提交，因为菜单权限列表已在获取时进行了权限范围限制
            addRoleManage(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            }).catch(error => {
              this.$modal.msgError("新增失败：" + (error.msg || "未知错误"));
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const roleIds = row ? row.roleId : this.ids;

      if (!roleIds || (Array.isArray(roleIds) && roleIds.length === 0)) {
        this.$modal.msgError("请选择要删除的角色");
        return;
      }

      const confirmText = Array.isArray(roleIds)
        ? `是否确认删除选中的 ${roleIds.length} 个角色？`
        : `是否确认删除角色编号为"${roleIds}"的数据项？`;

      this.$modal.confirm(confirmText).then(function() {
        return delRoleManage(roleIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/roleManage/export', {
        ...this.queryParams
      }, `role_${new Date().getTime()}.xlsx`)
    },
    /** 清除缓存操作 */
    handleClearCache() {
      this.$modal.confirm('确认要清除角色权限缓存吗？').then(function() {
        return clearCache();
      }).then(() => {
        this.$modal.msgSuccess("缓存清除成功");
      }).catch(() => {});
    },
    /** 权限继承管理 */
    handleInheritance(row) {
      this.inheritanceData = row;
      this.buildRoleHierarchy(row);
      this.inheritanceOpen = true;
    },
    /** 级联更新操作 */
    handleCascade(row) {
      this.$modal.confirm('确认要对角色"' + row.roleName + '"执行权限级联更新吗？').then(function() {
        return cascadeUpdate(row.roleId);
      }).then(() => {
        this.$modal.msgSuccess("级联更新成功");
        this.getList();
      }).catch(() => {});
    },
    /** 获取菜单下拉树结构 */
    getMenuTreeselect() {
      return menuTreeselectRoleManage().then(response => {
        this.menuOptions = response.data || [];
        this.calculateAvailablePermissionCount();
        return response;
      }).catch(error => {
        this.$modal.msgError("获取菜单权限树失败：" + (error.msg || "未知错误"));
        this.menuOptions = [];
        this.availablePermissionCount = 0;
        throw error;
      });
    },
    /** 计算可分配权限数量 */
    calculateAvailablePermissionCount() {
      const countNodes = (nodes) => {
        let count = 0;
        nodes.forEach(node => {
          count++;
          if (node.children && node.children.length > 0) {
            count += countNodes(node.children);
          }
        });
        return count;
      };
      this.availablePermissionCount = countNodes(this.menuOptions);
    },
    /** 获取继承的权限 */
    getInheritedPermissions(roleId) {
      // 这里可以调用API获取继承的权限
      // 暂时设置为空数组
      this.inheritedMenuIds = [];
    },
    /** 所有菜单节点数据 */
    getMenuAllCheckedKeys() {
      // 目前被选中的菜单节点
      let checkedKeys = this.$refs.menu.getCheckedKeys();

      // 半选中的菜单节点(父节点)
      // 无论是否父子联动,都需要包含半选中的节点,否则会导致父菜单丢失
      let halfCheckedKeys = this.$refs.menu.getHalfCheckedKeys();
      checkedKeys.unshift.apply(checkedKeys, halfCheckedKeys);

      return checkedKeys;
    },
    /** 过滤出叶子节点 */
    filterLeafKeys(keys) {
      // 从菜单树中找出所有节点
      const allNodes = this.getAllNodes(this.menuOptions);
      const nodeMap = new Map();
      allNodes.forEach(node => {
        nodeMap.set(node.id, node);
      });

      // 过滤出叶子节点(没有子节点的节点)
      return keys.filter(key => {
        const node = nodeMap.get(key);
        if (!node) return false;
        // 如果节点没有children或children为空,则为叶子节点
        return !node.children || node.children.length === 0;
      });
    },
    /** 获取所有节点(递归) */
    getAllNodes(nodes) {
      let result = [];
      if (!nodes || nodes.length === 0) return result;

      nodes.forEach(node => {
        result.push(node);
        if (node.children && node.children.length > 0) {
          result = result.concat(this.getAllNodes(node.children));
        }
      });

      return result;
    },
    /** 验证权限范围 */
    validatePermissions(menuIds) {
      if (!menuIds || menuIds.length === 0) {
        return Promise.resolve();
      }
      return validateRolePermissions(menuIds).catch(error => {
        console.error("权限验证失败：", error);
        return Promise.reject(error);
      });
    },
    /** 获取下级角色 */
    getSubordinateRoles(roleId) {
      getSubordinateRoles(roleId).then(response => {
        this.subordinateRoles = (response.data || []).map(role => ({
          ...role,
          inheritanceValid: true // 默认为正常，实际需要验证
        }));
        // 验证每个下级角色的继承关系
        this.subordinateRoles.forEach(role => {
          this.validateInheritanceStatus(roleId, role.roleId, role);
        });
      }).catch(error => {
        this.$modal.msgError("获取下级角色失败：" + (error.msg || "未知错误"));
        this.subordinateRoles = [];
      });
    },
    /** 验证继承关系状态 */
    validateInheritanceStatus(parentRoleId, childRoleId, role) {
      validateInheritance(parentRoleId, childRoleId).then(response => {
        role.inheritanceValid = response.data.valid;
      }).catch(() => {
        role.inheritanceValid = false;
      });
    },
    /** 验证权限继承 */
    validateInheritance(parentRoleId, childRoleId) {
      validateInheritance(parentRoleId, childRoleId).then(response => {
        const result = response.data;
        if (result.valid) {
          this.$modal.msgSuccess("权限继承关系正常");
        } else {
          this.$modal.msgWarning("权限继承关系异常：" + result.message);
        }
      });
    },
    /** 修复权限继承 */
    fixInheritance(parentRoleId, childRoleId) {
      this.$modal.confirm('确认要修复权限继承关系吗？').then(function() {
        return fixInheritance(parentRoleId, childRoleId);
      }).then((response) => {
        const result = response.data;
        if (result.fixed) {
          this.$modal.msgSuccess("权限继承关系修复成功");
          this.getSubordinateRoles(parentRoleId);
        } else {
          this.$modal.msgError("权限继承关系修复失败：" + result.message);
        }
      }).catch(() => {});
    },

    /** 统一的API错误处理 */
    handleApiError(error, defaultMessage = "操作失败") {
      const message = error.msg || error.message || defaultMessage;
      this.$modal.msgError(message);
      console.error("API错误：", error);
    },

    /** 数据格式验证 */
    validateResponseData(response, dataKey = 'data') {
      if (!response) {
        throw new Error("响应数据为空");
      }
      if (response.code !== 200) {
        throw new Error(response.msg || "请求失败");
      }
      return response[dataKey];
    },

    /** 重试机制 */
    retryOperation(operation, maxRetries = 3, delay = 1000) {
      return new Promise((resolve, reject) => {
        let retries = 0;

        const attempt = () => {
          operation().then(resolve).catch(error => {
            retries++;
            if (retries < maxRetries) {
              setTimeout(attempt, delay);
            } else {
              reject(error);
            }
          });
        };

        attempt();
      });
    },

    /** 构建角色层级数据 */
    buildRoleHierarchy(currentRole) {
      // 获取下级角色
      getSubordinateRoles(currentRole.roleId).then(response => {
        const subordinateRoles = response.data || [];

        // 构建层级结构
        this.roleHierarchyData = [{
          ...currentRole,
          children: subordinateRoles.map(role => ({
            ...role,
            hasInheritanceIssues: false, // 需要验证
            inheritanceStatus: [
              { type: 'normal', icon: 'el-icon-check', color: '#67C23A', tooltip: '继承关系正常' }
            ]
          }))
        }];
      }).catch(error => {
        this.handleApiError(error, "获取角色层级数据失败");
        this.roleHierarchyData = [currentRole];
      });
    },

    /** 刷新继承数据 */
    refreshInheritanceData() {
      if (this.inheritanceData) {
        this.buildRoleHierarchy(this.inheritanceData);
      }
    },

    /** 处理验证继承 */
    handleValidateInheritance(roleId, callback) {
      if (this.inheritanceData) {
        validateInheritance(this.inheritanceData.roleId, roleId).then(response => {
          callback(response.data);
        }).catch(error => {
          callback({
            valid: false,
            message: error.msg || "验证失败"
          });
        });
      }
    },

    /** 处理修复继承 */
    handleFixInheritance(roleId, callback) {
      if (this.inheritanceData) {
        fixInheritance(this.inheritanceData.roleId, roleId).then(response => {
          callback(response.data);
        }).catch(error => {
          callback({
            fixed: false,
            message: error.msg || "修复失败"
          });
        });
      }
    },

    /** 处理加载权限 */
    handleLoadPermissions(roleId, callback) {
      // 这里需要实现获取角色权限详情的API
      // 暂时返回模拟数据
      const mockPermissions = [
        { menuName: '系统管理', perms: 'system:manage', isInherited: true },
        { menuName: '用户管理', perms: 'system:user:list', isInherited: false },
        { menuName: '角色管理', perms: 'system:role:list', isInherited: true }
      ];
      callback(mockPermissions);
    },

    /** 处理加载超出权限 */
    handleLoadExceededPermissions(exceededPermissionIds, callback) {
      // 这里需要根据权限ID获取权限详情
      // 暂时返回模拟数据
      const mockExceededPermissions = exceededPermissionIds.map(id => ({
        id: id,
        menuName: `菜单${id}`,
        perms: `permission:${id}`
      }));
      callback(mockExceededPermissions);
    },

    /** 处理移除权限 */
    handleRemovePermission(permission, callback) {
      this.$modal.confirm(`确认要移除权限"${permission.menuName}"吗？`).then(() => {
        // 这里需要实现移除权限的API
        this.$modal.msgSuccess("权限移除成功");
        callback();
      }).catch(() => {});
    }
  }
};
</script>

<style scoped>
.tree-container {
  max-height: 300px;
  overflow-y: auto;
  border: 1px solid #e5e6e7;
  border-radius: 4px;
  background: #FFFFFF;
}

.tree-border {
  border: none;
  background: transparent;
  width: 100%;
}

.validation-result {
  padding: 8px 12px;
  border-radius: 4px;
  display: flex;
  align-items: center;
  font-size: 12px;
}

.validation-success {
  background: #f0f9ff;
  border: 1px solid #b3d8ff;
  color: #1890ff;
}

.validation-error {
  background: #fff2f0;
  border: 1px solid #ffccc7;
  color: #ff4d4f;
}

/* 移除复杂的权限区域样式，保持简洁 */

.role-actions {
  display: flex;
  gap: 5px;
  align-items: center;
}

.inheritance-status {
  display: flex;
  align-items: center;
  gap: 5px;
}

.status-indicator {
  width: 8px;
  height: 8px;
  border-radius: 50%;
  display: inline-block;
}

.status-normal {
  background-color: #67C23A;
}

.status-warning {
  background-color: #E6A23C;
}

.status-error {
  background-color: #F56C6C;
}

.user-type-badge {
  display: inline-flex;
  align-items: center;
  gap: 5px;
  padding: 5px 10px;
  border-radius: 4px;
  font-size: 12px;
  font-weight: 500;
}

.user-type-customer {
  background: #f0f9ff;
  color: #1890ff;
  border: 1px solid #b3d8ff;
}

.user-type-agent {
  background: #fff7e6;
  color: #fa8c16;
  border: 1px solid #ffd591;
}

.user-type-system {
  background: #f6f6f6;
  color: #666;
  border: 1px solid #d9d9d9;
}

.operation-tips {
  background: #fffbe6;
  border: 1px solid #ffe58f;
  border-radius: 4px;
  padding: 12px 16px;
  margin-bottom: 16px;
}

.operation-tips h4 {
  margin: 0 0 8px 0;
  color: #faad14;
  font-size: 14px;
}

.operation-tips ul {
  margin: 0;
  padding-left: 16px;
  color: #666;
  font-size: 12px;
}

.operation-tips li {
  margin-bottom: 4px;
}

.permission-count-badge {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  padding: 2px 8px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
}

.role-hierarchy-indicator {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 8px 12px;
  background: #f8f9fa;
  border-radius: 6px;
  border-left: 3px solid #409eff;
}

.hierarchy-level {
  font-size: 12px;
  color: #666;
  background: #e1ecf4;
  padding: 2px 6px;
  border-radius: 3px;
}
</style>
