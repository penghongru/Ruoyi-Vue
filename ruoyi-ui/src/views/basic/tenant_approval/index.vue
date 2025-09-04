<template>
  <div class="app-container tenant-approval-container">
    <!-- 页面头部 -->
    <div class="page-header">
      <div class="header-content">
        <div class="header-left">
          <i class="el-icon-setting header-icon"></i>
          <div class="header-text">
            <h2 class="page-title">租户审批配置管理</h2>
            <p class="page-description">配置和管理租户专用的审批流程模板</p>
          </div>
        </div>
        <div class="header-right">
          <el-button
            type="primary"
            icon="el-icon-plus"
            size="medium"
            @click="handleAdd"
            v-hasPermi="['basic:tenant_approval:add']"
            class="add-btn"
          >
            新建审批配置
          </el-button>
        </div>
      </div>
    </div>

    <!-- 搜索区域 -->
    <el-card class="search-card" shadow="never" v-show="showSearch">
      <el-form ref="queryForm" :model="queryParams" :inline="true" label-width="80px" size="small">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="审批编号">
              <el-input
                v-model="queryParams.code"
                placeholder="请输入审批编号"
                clearable
                prefix-icon="el-icon-document"
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="审批名称">
              <el-input
                v-model="queryParams.name"
                placeholder="请输入审批名称"
                clearable
                prefix-icon="el-icon-edit-outline"
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="状态">
              <el-select v-model="queryParams.status" placeholder="请选择状态" clearable style="width: 100%">
                <el-option label="启用" value="1" />
                <el-option label="禁用" value="0" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item>
              <el-button type="primary" icon="el-icon-search" size="small" @click="handleQuery">
                搜索
              </el-button>
              <el-button icon="el-icon-refresh" size="small" @click="resetQuery">
                重置
              </el-button>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>

    <!-- 工具栏 -->
    <el-card class="toolbar-card" shadow="never">
      <div class="toolbar-content">
        <div class="toolbar-left">
          <el-button-group>
            <el-button
              v-hasPermi="['basic:tenant_approval:edit']"
              :disabled="single"
              icon="el-icon-edit"
              size="small"
              type="primary"
              @click="handleUpdate"
            >
              修改
            </el-button>
            <el-button
              v-hasPermi="['basic:tenant_approval:remove']"
              :disabled="multiple"
              icon="el-icon-delete"
              size="small"
              type="danger"
              @click="handleDelete"
            >
              删除
            </el-button>
          </el-button-group>

          <el-dropdown @command="handleBatchAction" style="margin-left: 12px">
            <el-button size="small" type="info" plain>
              批量操作<i class="el-icon-arrow-down el-icon--right"></i>
            </el-button>
            <el-dropdown-menu slot="dropdown">
              <el-dropdown-item command="enable" :disabled="multiple">
                <i class="el-icon-check"></i> 批量启用
              </el-dropdown-item>
              <el-dropdown-item command="disable" :disabled="multiple">
                <i class="el-icon-close"></i> 批量禁用
              </el-dropdown-item>
              <el-dropdown-item command="export">
                <i class="el-icon-download"></i> 导出数据
              </el-dropdown-item>
              <el-dropdown-item command="jsonExport" :disabled="multiple">
                <i class="el-icon-download"></i> JSON导出
              </el-dropdown-item>
              <el-dropdown-item command="jsonImport">
                <i class="el-icon-upload2"></i> JSON导入
              </el-dropdown-item>
            </el-dropdown-menu>
          </el-dropdown>
        </div>

        <div class="toolbar-right">
          <el-tooltip content="刷新" placement="top">
            <el-button icon="el-icon-refresh" size="small" circle @click="getList"></el-button>
          </el-tooltip>
          <el-tooltip content="显示/隐藏搜索" placement="top">
            <el-button
              icon="el-icon-search"
              size="small"
              circle
              @click="showSearch = !showSearch"
              :type="showSearch ? 'primary' : ''"
            ></el-button>
          </el-tooltip>
        </div>
      </div>
    </el-card>

    <!-- 数据表格 -->
    <el-card class="table-card" shadow="never">
      <div class="table-header">
        <div class="table-title">
          <span>租户审批配置列表</span>
          <el-tag size="small" type="info" style="margin-left: 8px">
            共 {{ total }} 条
          </el-tag>
        </div>
      </div>

      <el-table
        v-loading="loading"
        :data="tenantApprovalList"
        @selection-change="handleSelectionChange"
        @row-click="onRowClick"
        class="tenant-approval-table"
        stripe
        :header-cell-style="{ background: '#f8f9fa', color: '#606266' }"
      >
        <el-table-column type="selection" width="50" align="center"/>

        <el-table-column label="审批编号" prop="code" width="140" show-overflow-tooltip>
          <template slot-scope="scope">
            <div class="code-cell">
              <el-tag size="small" type="primary">{{ scope.row.code }}</el-tag>
            </div>
          </template>
        </el-table-column>

        <el-table-column label="审批名称" prop="name" min-width="200" show-overflow-tooltip>
          <template slot-scope="scope">
            <div class="name-cell">
              <i class="el-icon-document-checked name-icon"></i>
              <span class="name-text">{{ scope.row.name }}</span>
            </div>
          </template>
        </el-table-column>

        <el-table-column label="客户名称" prop="customerName" width="150" show-overflow-tooltip />

        <el-table-column label="代理商名称" prop="agentName" width="150" show-overflow-tooltip />

        <el-table-column label="审批步骤" width="120" align="center">
          <template slot-scope="scope">
            <el-tag size="small" type="success">
              {{ scope.row.stepCount || 0 }} 步
            </el-tag>
          </template>
        </el-table-column>

        <el-table-column label="状态" width="100" align="center">
          <template slot-scope="scope">
            <el-switch
              v-model="scope.row.status"
              active-value="1"
              inactive-value="0"
              active-color="#13ce66"
              inactive-color="#ff4949"
              @change="handleStatusChange(scope.row)"
            />
          </template>
        </el-table-column>

        <el-table-column label="创建时间" prop="createTime" width="160" align="center">
          <template slot-scope="scope">
            <div class="time-cell">
              <i class="el-icon-time time-icon"></i>
              <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d}') }}</span>
            </div>
          </template>
        </el-table-column>

        <el-table-column label="操作" width="200" align="center" fixed="right">
          <template slot-scope="scope">
            <div class="action-buttons">
              <el-tooltip content="预览" placement="top">
                <el-button
                  icon="el-icon-view"
                  size="mini"
                  type="primary"
                  circle
                  @click="handlePreview(scope.row)"
                />
              </el-tooltip>

              <el-tooltip content="编辑" placement="top">
                <el-button
                  v-hasPermi="['basic:tenant_approval:edit']"
                  icon="el-icon-edit"
                  size="mini"
                  type="success"
                  circle
                  @click="handleUpdate(scope.row)"
                />
              </el-tooltip>

              <el-tooltip content="复制" placement="top">
                <el-button
                  icon="el-icon-document-copy"
                  size="mini"
                  type="warning"
                  circle
                  @click="handleCopy(scope.row)"
                />
              </el-tooltip>

              <el-tooltip content="删除" placement="top">
                <el-button
                  v-hasPermi="['basic:tenant_approval:remove']"
                  icon="el-icon-delete"
                  size="mini"
                  type="danger"
                  circle
                  @click="handleDelete(scope.row)"
                />
              </el-tooltip>
            </div>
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
    </el-card>

    <!-- 添加或修改租户审批配置对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="800px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="120px">
        <el-row>
          <el-col :span="12">
            <el-form-item label="审批编号" prop="code">
              <el-input v-model="form.code" placeholder="系统自动生成" disabled />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="审批名称" prop="name">
              <el-input v-model="form.name" placeholder="请输入审批名称" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="客户名称" prop="customerName">
              <el-input v-model="form.customerName" placeholder="自动获取" disabled />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="代理商名称" prop="agentName">
              <el-input v-model="form.agentName" placeholder="自动获取" disabled />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="状态">
          <el-radio-group v-model="form.status">
            <el-radio label="1">启用</el-radio>
            <el-radio label="0">禁用</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="form.remark" type="textarea" placeholder="请输入内容" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  listTenantApproval,
  getTenantApproval,
  delTenantApproval,
  addTenantApproval,
  updateTenantApproval,
  updateTenantApprovalStatus,
  exportTenantApprovalJson,
  importTenantApprovalJson
} from "@/api/basic/tenantApproval";

export default {
  name: "TenantApproval",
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
      // 总条数
      total: 0,
      // 租户审批配置表格数据
      tenantApprovalList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        code: null,
        name: null,
        status: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        name: [
          { required: true, message: "审批名称不能为空", trigger: "blur" }
        ]
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询租户审批配置列表 */
    getList() {
      this.loading = true;
      listTenantApproval(this.queryParams).then(response => {
        this.tenantApprovalList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        id: null,
        code: null,
        name: null,
        customerId: null,
        customerName: null,
        agentId: null,
        agentName: null,
        status: "1",
        delFlag: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
        remark: null,
        bsTenantApprovalStepList: []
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
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id);
      this.single = selection.length !== 1;
      this.multiple = !selection.length;
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加租户审批配置";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids;
      getTenantApproval(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改租户审批配置";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateTenantApproval(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addTenantApproval(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除租户审批配置编号为"' + ids + '"的数据项？').then(function() {
        return delTenantApproval(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 状态修改 */
    handleStatusChange(row) {
      let text = row.status === "1" ? "启用" : "停用";
      this.$modal.confirm('确认要"' + text + '""' + row.name + '"吗？').then(function() {
        return updateTenantApprovalStatus(row.id, row.status);
      }).then(() => {
        this.$modal.msgSuccess(text + "成功");
      }).catch(function() {
        row.status = row.status === "0" ? "1" : "0";
      });
    },
    /** 批量操作 */
    handleBatchAction(command) {
      switch (command) {
        case 'enable':
          this.handleBatchStatus('1');
          break;
        case 'disable':
          this.handleBatchStatus('0');
          break;
        case 'export':
          this.handleExport();
          break;
        case 'jsonExport':
          this.handleJsonExport();
          break;
        case 'jsonImport':
          this.handleJsonImport();
          break;
      }
    },
    /** 批量状态修改 */
    handleBatchStatus(status) {
      const text = status === "1" ? "启用" : "停用";
      this.$modal.confirm('确认要' + text + '选中的数据项吗？').then(() => {
        const promises = this.ids.map(id => updateTenantApprovalStatus(id, status));
        Promise.all(promises).then(() => {
          this.$modal.msgSuccess(text + "成功");
          this.getList();
        });
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('basic/tenant_approval/export', {
        ...this.queryParams
      }, `tenant_approval_${new Date().getTime()}.xlsx`);
    },
    /** JSON导出 */
    handleJsonExport() {
      if (this.ids.length === 0) {
        this.$modal.msgError("请选择要导出的数据");
        return;
      }
      exportTenantApprovalJson(this.ids).then(response => {
        const jsonData = response.data;
        const blob = new Blob([jsonData], { type: 'application/json' });
        const url = window.URL.createObjectURL(blob);
        const link = document.createElement('a');
        link.href = url;
        link.download = `tenant_approval_${new Date().getTime()}.json`;
        link.click();
        window.URL.revokeObjectURL(url);
        this.$modal.msgSuccess("导出成功");
      });
    },
    /** JSON导入 */
    handleJsonImport() {
      const input = document.createElement('input');
      input.type = 'file';
      input.accept = '.json';
      input.onchange = (event) => {
        const file = event.target.files[0];
        if (file) {
          const reader = new FileReader();
          reader.onload = (e) => {
            try {
              const jsonData = e.target.result;
              // 这里需要获取当前租户信息，实际项目中应该从store或其他地方获取
              const formData = new FormData();
              formData.append('jsonData', jsonData);
              formData.append('customerId', 1); // 示例值
              formData.append('customerName', '示例客户'); // 示例值
              formData.append('agentId', 1); // 示例值
              formData.append('agentName', '示例代理商'); // 示例值

              importTenantApprovalJson(formData).then(response => {
                this.$modal.msgSuccess(response.msg);
                this.getList();
              });
            } catch (error) {
              this.$modal.msgError("JSON格式错误");
            }
          };
          reader.readAsText(file);
        }
      };
      input.click();
    },
    /** 预览 */
    handlePreview(row) {
      this.$modal.msgInfo("预览功能待开发");
    },
    /** 复制 */
    handleCopy(row) {
      this.reset();
      this.form = { ...row };
      this.form.id = null;
      this.form.code = null;
      this.form.name = row.name + "_副本";
      this.open = true;
      this.title = "复制租户审批配置";
    },
    /** 行点击事件 */
    onRowClick(row) {
      // 可以添加行点击逻辑
    }
  }
};
</script>

<style lang="scss" scoped>
.tenant-approval-container {
  .page-header {
    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    border-radius: 8px;
    padding: 24px;
    margin-bottom: 20px;
    color: white;

    .header-content {
      display: flex;
      justify-content: space-between;
      align-items: center;

      .header-left {
        display: flex;
        align-items: center;

        .header-icon {
          font-size: 32px;
          margin-right: 16px;
          opacity: 0.9;
        }

        .header-text {
          .page-title {
            margin: 0 0 4px 0;
            font-size: 24px;
            font-weight: 600;
          }

          .page-description {
            margin: 0;
            opacity: 0.8;
            font-size: 14px;
          }
        }
      }

      .add-btn {
        background: rgba(255, 255, 255, 0.2);
        border: 1px solid rgba(255, 255, 255, 0.3);
        color: white;

        &:hover {
          background: rgba(255, 255, 255, 0.3);
          border-color: rgba(255, 255, 255, 0.5);
        }
      }
    }
  }

  .search-card, .toolbar-card, .table-card {
    margin-bottom: 16px;
    border-radius: 8px;
    border: none;
    box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  }

  .toolbar-content {
    display: flex;
    justify-content: space-between;
    align-items: center;
  }

  .table-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 16px;

    .table-title {
      display: flex;
      align-items: center;
      font-size: 16px;
      font-weight: 600;
      color: #303133;
    }
  }

  .tenant-approval-table {
    .code-cell {
      display: flex;
      align-items: center;
    }

    .name-cell {
      display: flex;
      align-items: center;

      .name-icon {
        margin-right: 8px;
        color: #409eff;
      }

      .name-text {
        font-weight: 500;
      }
    }

    .time-cell {
      display: flex;
      align-items: center;

      .time-icon {
        margin-right: 4px;
        color: #909399;
      }
    }

    .action-buttons {
      display: flex;
      gap: 4px;
      justify-content: center;
    }
  }
}

// 全局样式覆盖
::v-deep .el-card__body {
  padding: 20px;
}

::v-deep .el-table {
  .el-table__header-wrapper {
    .el-table__header {
      th {
        background-color: #f8f9fa !important;
        color: #606266;
        font-weight: 600;
      }
    }
  }
}

::v-deep .el-dialog {
  border-radius: 8px;

  .el-dialog__header {
    background-color: #f8f9fa;
    border-radius: 8px 8px 0 0;
    padding: 20px 24px;

    .el-dialog__title {
      font-size: 18px;
      font-weight: 600;
      color: #303133;
    }
  }

  .el-dialog__body {
    padding: 24px;
  }
}
</style>
