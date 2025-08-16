<template>
  <el-dialog
    :title="dialogTitle"
    :visible.sync="visible"
    width="80%"
    append-to-body
    @close="handleClose"
  >
    <!-- 搜索区域 -->
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch">
      <el-form-item label="搜索" prop="keyword">
        <el-input
          v-model="queryParams.keyword"
          placeholder="请输入关键词搜索"
          clearable
          @keyup.enter.native="handleQuery"
          style="width: 240px"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <!-- 操作按钮 -->
    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-check"
          size="mini"
          :disabled="!hasSelection"
          @click="handleBatchGrant"
        >批量授权</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-close"
          size="mini"
          :disabled="!hasSelection"
          @click="handleBatchCancel"
        >批量取消</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <!-- 数据表格 -->
    <el-table
      v-loading="loading"
      :data="dataList"
      @selection-change="handleSelectionChange"
      height="400"
    >
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="序号" type="index" width="50" align="center" />

      <!-- 员工授权模式：显示设备信息 -->
      <template v-if="mode === 'employee'">
        <el-table-column label="设备编号" align="center" prop="code" />
        <el-table-column label="设备名称" align="center" prop="name" />
        <el-table-column label="显示名称" align="center" prop="displayName" />
        <el-table-column label="设备型号" align="center" prop="model" />
        <el-table-column label="客户名称" align="center" prop="customerName" />
      </template>

      <!-- 设备授权模式：显示员工信息 -->
      <template v-else>
        <el-table-column label="用户名称" align="center" prop="userName" />
        <el-table-column label="用户昵称" align="center" prop="nickName" />
        <el-table-column label="手机号码" align="center" prop="phonenumber" />
        <el-table-column label="邮箱" align="center" prop="email" />
        <el-table-column label="部门" align="center" prop="dept.deptName" />
      </template>

      <!-- 授权状态列 -->
      <el-table-column label="授权状态" align="center" width="100">
        <template slot-scope="scope">
          <el-switch
            v-model="scope.row.authorized"
            @change="handleAuthChange(scope.row)"
            :loading="scope.row.switching"
          />
        </template>
      </el-table-column>
    </el-table>

    <!-- 分页 -->
    <pagination
      v-show="total > 0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 底部按钮 -->
    <div slot="footer" class="dialog-footer">
      <el-button @click="handleClose">关 闭</el-button>
    </div>
  </el-dialog>
</template>

<script>
import {
  getEmployeeList,
  getEmployeeListByDept,
  getEmployeeListByCustomer,
  getDeviceAuthorizedUsers,
  grantDeviceAuthorization,
  cancelDeviceAuthorization,
  batchGrantDeviceAuthorization,
  batchCancelDeviceAuthorization,
  listDevice
} from "@/api/business/device";

export default {
  name: "DeviceAuthDialog",
  data() {
    return {
      // 弹窗显示状态
      visible: false,
      // 加载状态
      loading: false,
      // 显示搜索条件
      showSearch: true,
      // 数据列表
      dataList: [],
      // 总条数
      total: 0,
      // 选中的数据
      selection: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        keyword: null
      },
      // 组件模式：employee(员工授权模式) 或 device(设备授权模式)
      mode: 'employee',
      // 当前操作的目标ID（员工ID或设备ID）
      targetId: null,
      // 当前操作的目标信息
      targetInfo: null
    };
  },
  computed: {
    // 弹窗标题
    dialogTitle() {
      if (this.mode === 'employee') {
        return `设备授权管理 - ${this.targetInfo?.userName || this.targetInfo?.nickName || ''}`;
      } else {
        return `员工授权管理 - ${this.targetInfo?.name || this.targetInfo?.displayName || ''}`;
      }
    },
    // 是否有选中数据
    hasSelection() {
      return this.selection.length > 0;
    }
  },
  methods: {
    /**
     * 打开弹窗
     * @param {string} mode - 模式：'employee' 或 'device'
     * @param {number} targetId - 目标ID
     * @param {object} targetInfo - 目标信息
     */
    open(mode, targetId, targetInfo) {
      this.mode = mode;
      this.targetId = targetId;
      this.targetInfo = targetInfo;
      this.visible = true;
      this.resetQuery();
      this.getList();
    },

    /** 查询数据列表 */
    getList() {
      this.loading = true;

      if (this.mode === 'employee') {
        // 员工授权模式：获取设备列表
        this.getDeviceList();
      } else {
        // 设备授权模式：获取员工列表
        this.getEmployeeListData();
      }
    },

    /** 获取设备列表（员工授权模式） */
    async getDeviceList() {
      try {
        // 获取设备列表
        const deviceResponse = await listDevice({
          pageNum: this.queryParams.pageNum,
          pageSize: this.queryParams.pageSize,
          name: this.queryParams.keyword,
          code: this.queryParams.keyword
        });

        const devices = deviceResponse.rows || [];

        // 检查每个设备是否已授权给当前员工
        this.dataList = devices.map(device => {
          const authorizeUser = device.authorizeUser || '';
          const authorizedUserIds = authorizeUser.split(',').map(id => id.trim()).filter(id => id);
          const isAuthorized = authorizedUserIds.includes(String(this.targetId));

          return {
            ...device,
            authorized: isAuthorized,
            switching: false
          };
        });

        this.total = deviceResponse.total || 0;
      } catch (error) {
        this.$modal.msgError("获取数据失败");
        console.error(error);
      } finally {
        this.loading = false;
      }
    },

    /** 获取员工列表（设备授权模式） */
    async getEmployeeListData() {
      try {
        // 获取员工列表 - 根据设备的客户ID获取
        let employeeResponse;
        if (this.targetInfo && this.targetInfo.customerId) {
          employeeResponse = await getEmployeeListByCustomer(this.targetInfo.customerId);
        } else {
          // 回退到原来的方法
          employeeResponse = await getEmployeeList();
        }
        const employees = employeeResponse.data || [];

        // 获取当前设备已授权的用户列表
        const authorizedResponse = await getDeviceAuthorizedUsers(this.targetId);
        const authorizedUserIds = (authorizedResponse.data || []).map(user => user.userId);

        // 设置授权状态和分页
        const filteredEmployees = employees.filter(emp => {
          if (!this.queryParams.keyword) return true;
          const keyword = this.queryParams.keyword.toLowerCase();
          return emp.userName?.toLowerCase().includes(keyword) ||
                 emp.nickName?.toLowerCase().includes(keyword) ||
                 emp.phonenumber?.includes(keyword);
        });

        const startIndex = (this.queryParams.pageNum - 1) * this.queryParams.pageSize;
        const endIndex = startIndex + this.queryParams.pageSize;

        this.dataList = filteredEmployees.slice(startIndex, endIndex).map(employee => ({
          ...employee,
          authorized: authorizedUserIds.includes(employee.userId),
          switching: false
        }));

        this.total = filteredEmployees.length;
      } catch (error) {
        this.$modal.msgError("获取数据失败");
        console.error(error);
      } finally {
        this.loading = false;
      }
    },

    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },

    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },

    /** 多选框选中数据 */
    handleSelectionChange(selection) {
      this.selection = selection;
    },

    /** 授权状态切换 */
    async handleAuthChange(row) {
      row.switching = true;

      try {
        if (this.mode === 'employee') {
          // 员工授权模式：切换设备授权状态
          if (row.authorized) {
            await grantDeviceAuthorization(this.targetId, row.id);
            this.$modal.msgSuccess("授权成功");
          } else {
            await cancelDeviceAuthorization(this.targetId, row.id);
            this.$modal.msgSuccess("取消授权成功");
          }
        } else {
          // 设备授权模式：切换员工授权状态
          if (row.authorized) {
            await grantDeviceAuthorization(row.userId, this.targetId);
            this.$modal.msgSuccess("授权成功");
          } else {
            await cancelDeviceAuthorization(row.userId, this.targetId);
            this.$modal.msgSuccess("取消授权成功");
          }
        }
      } catch (error) {
        // 操作失败，恢复原状态
        row.authorized = !row.authorized;
        this.$modal.msgError("操作失败");
        console.error(error);
      } finally {
        row.switching = false;
      }
    },

    /** 批量授权 */
    async handleBatchGrant() {
      if (this.selection.length === 0) {
        this.$modal.msgWarning("请选择要授权的数据");
        return;
      }

      try {
        if (this.mode === 'employee') {
          // 员工授权模式：批量授权设备
          const deviceIds = this.selection.map(item => item.id);
          await batchGrantDeviceAuthorization(this.targetId, deviceIds);
        } else {
          // 设备授权模式：批量授权员工
          const userIds = this.selection.map(item => item.userId);
          for (const userId of userIds) {
            await grantDeviceAuthorization(userId, this.targetId);
          }
        }

        this.$modal.msgSuccess("批量授权成功");
        this.getList();
      } catch (error) {
        this.$modal.msgError("批量授权失败");
        console.error(error);
      }
    },

    /** 批量取消授权 */
    async handleBatchCancel() {
      if (this.selection.length === 0) {
        this.$modal.msgWarning("请选择要取消授权的数据");
        return;
      }

      try {
        if (this.mode === 'employee') {
          // 员工授权模式：批量取消设备授权
          const deviceIds = this.selection.map(item => item.id);
          await batchCancelDeviceAuthorization(this.targetId, deviceIds);
        } else {
          // 设备授权模式：批量取消员工授权
          const userIds = this.selection.map(item => item.userId);
          for (const userId of userIds) {
            await cancelDeviceAuthorization(userId, this.targetId);
          }
        }

        this.$modal.msgSuccess("批量取消授权成功");
        this.getList();
      } catch (error) {
        this.$modal.msgError("批量取消授权失败");
        console.error(error);
      }
    },

    /** 关闭弹窗 */
    handleClose() {
      this.visible = false;
      this.dataList = [];
      this.selection = [];
      this.targetId = null;
      this.targetInfo = null;
    }
  }
};
</script>

<style scoped>
.mb8 {
  margin-bottom: 8px;
}
</style>
