<template>
  <div class="app-container tenant-approval-process-container">
    <!-- 页面头部 -->
    <div class="page-header">
      <div class="header-content">
        <div class="header-left">
          <i class="el-icon-s-operation header-icon"></i>
          <div class="header-text">
            <h2 class="page-title">租户审批流程</h2>
            <p class="page-description">查看和管理租户审批流程记录</p>
          </div>
        </div>
      </div>
    </div>

    <!-- 搜索区域 -->
    <el-card class="search-card" shadow="never" v-show="showSearch">
      <el-form ref="queryForm" :model="queryParams" :inline="true" label-width="80px" size="small">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="审批单编号">
              <el-input
                v-model="queryParams.approvalOrderCode"
                placeholder="请输入审批单编号"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="步骤名称">
              <el-input
                v-model="queryParams.name"
                placeholder="请输入步骤名称"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="审批人">
              <el-input
                v-model="queryParams.approvalPeopleName"
                placeholder="请输入审批人"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="状态">
              <el-select v-model="queryParams.status" placeholder="请选择状态" clearable style="width: 100%">
                <el-option
                  v-for="dict in dict.type.tenant_approval_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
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
          <el-button
            type="info"
            icon="el-icon-download"
            size="small"
            @click="handleExport"
            v-hasPermi="['basic:tenant_approval_process:export']"
          >
            导出
          </el-button>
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
          <span>租户审批流程记录</span>
          <el-tag size="small" type="info" style="margin-left: 8px">
            共 {{ total }} 条
          </el-tag>
        </div>
      </div>

      <el-table
        v-loading="loading"
        :data="tenantApprovalProcessList"
        class="tenant-approval-process-table"
        stripe
        :header-cell-style="{ background: '#f8f9fa', color: '#606266' }"
      >
        <el-table-column label="审批单编号" prop="approvalOrderCode" width="140" show-overflow-tooltip>
          <template slot-scope="scope">
            <div class="code-cell">
              <el-tag size="small" type="primary">{{ scope.row.approvalOrderCode }}</el-tag>
            </div>
          </template>
        </el-table-column>

        <el-table-column label="步骤名称" prop="name" width="150" show-overflow-tooltip />

        <el-table-column label="审批人" prop="approvalPeopleName" width="120" align="center" />

        <el-table-column label="排序权重" prop="sortWeight" width="100" align="center" />

        <el-table-column label="状态" prop="status" width="100" align="center">
          <template slot-scope="scope">
            <dict-tag :options="dict.type.tenant_approval_status" :value="scope.row.status"/>
          </template>
        </el-table-column>

        <el-table-column label="审批时间" prop="approvalTime" width="160" align="center">
          <template slot-scope="scope">
            <div class="time-cell" v-if="scope.row.approvalTime">
              <i class="el-icon-time time-icon"></i>
              <span>{{ parseTime(scope.row.approvalTime, '{y}-{m}-{d} {h}:{i}') }}</span>
            </div>
            <span v-else class="text-muted">-</span>
          </template>
        </el-table-column>

        <el-table-column label="审批意见" prop="approvalOpinion" min-width="200" show-overflow-tooltip>
          <template slot-scope="scope">
            <span v-if="scope.row.approvalOpinion">{{ scope.row.approvalOpinion }}</span>
            <span v-else class="text-muted">-</span>
          </template>
        </el-table-column>

        <el-table-column label="创建时间" prop="createTime" width="160" align="center">
          <template slot-scope="scope">
            <div class="time-cell">
              <i class="el-icon-time time-icon"></i>
              <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d} {h}:{i}') }}</span>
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
  </div>
</template>

<script>
import { getTenantApprovalOrderProcess } from "@/api/basic/tenantApprovalOrder";

export default {
  name: "TenantApprovalProcess",
  dicts: ['tenant_approval_status'],
  data() {
    return {
      // 遮罩层
      loading: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 租户审批流程表格数据
      tenantApprovalProcessList: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        approvalOrderCode: null,
        name: null,
        approvalPeopleName: null,
        status: null
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询租户审批流程列表 */
    getList() {
      this.loading = true;
      // 这里应该调用专门的流程查询接口，暂时使用示例数据
      setTimeout(() => {
        this.tenantApprovalProcessList = [];
        this.total = 0;
        this.loading = false;
      }, 500);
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
    /** 导出按钮操作 */
    handleExport() {
      this.download('basic/tenant_approval_process/export', {
        ...this.queryParams
      }, `tenant_approval_process_${new Date().getTime()}.xlsx`);
    }
  }
};
</script>

<style lang="scss" scoped>
.tenant-approval-process-container {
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

  .tenant-approval-process-table {
    .code-cell {
      display: flex;
      align-items: center;
    }

    .time-cell {
      display: flex;
      align-items: center;

      .time-icon {
        margin-right: 4px;
        color: #909399;
      }
    }

    .text-muted {
      color: #909399;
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
</style>
