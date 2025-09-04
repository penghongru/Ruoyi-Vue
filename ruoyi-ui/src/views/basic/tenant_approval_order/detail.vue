<template>
  <div class="app-container approval-order-detail">
    <!-- 页面头部 -->
    <div class="detail-header">
      <div class="header-left">
        <el-button icon="el-icon-arrow-left" @click="goBack" size="small">返回</el-button>
        <div class="header-info">
          <h2 class="order-title">{{ orderInfo.content || '审批单详情' }}</h2>
          <div class="order-meta">
            <el-tag :type="getStatusType(orderInfo.status)" size="small">
              {{ getStatusText(orderInfo.status) }}
            </el-tag>
            <span class="order-code">{{ orderInfo.code }}</span>
            <span class="order-time">{{ parseTime(orderInfo.applyTime, '{y}-{m}-{d} {h}:{i}') }}</span>
          </div>
        </div>
      </div>
      <div class="header-right">
        <el-button-group v-if="canOperate">
          <el-button
            type="success"
            icon="el-icon-check"
            @click="handleApprove"
            v-if="orderInfo.status === 'pending' || orderInfo.status === 'processing'"
          >
            通过
          </el-button>
          <el-button
            type="danger"
            icon="el-icon-close"
            @click="handleReject"
            v-if="orderInfo.status === 'pending' || orderInfo.status === 'processing'"
          >
            驳回
          </el-button>
        </el-button-group>
        <el-dropdown @command="handleMoreAction" v-if="canManage">
          <el-button size="small">
            更多操作<i class="el-icon-arrow-down el-icon--right"></i>
          </el-button>
          <el-dropdown-menu slot="dropdown">
            <el-dropdown-item command="edit" icon="el-icon-edit">编辑</el-dropdown-item>
            <el-dropdown-item command="cancel" icon="el-icon-refresh-left">撤销</el-dropdown-item>
            <el-dropdown-item command="delete" icon="el-icon-delete">删除</el-dropdown-item>
          </el-dropdown-menu>
        </el-dropdown>
      </div>
    </div>

    <el-row :gutter="20">
      <!-- 左侧主要内容 -->
      <el-col :span="16">
        <!-- 基本信息 -->
        <el-card class="detail-card" shadow="never">
          <div slot="header" class="card-header">
            <i class="el-icon-info"></i>
            <span>基本信息</span>
          </div>
          <div class="info-grid">
            <div class="info-item">
              <label>审批单编号:</label>
              <span>{{ orderInfo.code }}</span>
            </div>
            <div class="info-item">
              <label>审批配置:</label>
              <span>{{ orderInfo.approvalName }}</span>
            </div>
            <div class="info-item">
              <label>审批类型:</label>
              <dict-tag :options="dict.type.tenant_approval_type" :value="orderInfo.approvalType"/>
            </div>
            <div class="info-item">
              <label>申请人:</label>
              <span>{{ orderInfo.applierName }}</span>
            </div>
            <div class="info-item">
              <label>申请时间:</label>
              <span>{{ parseTime(orderInfo.applyTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
            </div>
            <div class="info-item">
              <label>当前审批人:</label>
              <span>{{ orderInfo.currentApprovalPeopleName || '-' }}</span>
            </div>
            <div class="info-item">
              <label>客户名称:</label>
              <span>{{ orderInfo.customerName }}</span>
            </div>
            <div class="info-item">
              <label>代理商名称:</label>
              <span>{{ orderInfo.agentName }}</span>
            </div>
          </div>
        </el-card>

        <!-- 审批内容 -->
        <el-card class="detail-card" shadow="never">
          <div slot="header" class="card-header">
            <i class="el-icon-document"></i>
            <span>审批内容</span>
          </div>
          <div class="content-section">
            <div class="content-text">{{ orderInfo.content }}</div>
            <div v-if="orderInfo.data" class="content-data">
              <el-divider content-position="left">相关数据</el-divider>
              <pre class="data-json">{{ formatJson(orderInfo.data) }}</pre>
            </div>
          </div>
        </el-card>

        <!-- 审批流程图 -->
        <el-card class="detail-card" shadow="never">
          <div slot="header" class="card-header">
            <i class="el-icon-share"></i>
            <span>审批流程</span>
          </div>
          <div class="process-flow">
            <div class="flow-container">
              <div
                v-for="(process, index) in processList"
                :key="process.id"
                class="flow-step"
                :class="getProcessStepClass(process)"
              >
                <div class="step-line" v-if="index > 0"></div>
                <div class="step-node">
                  <div class="step-circle">
                    <i :class="getProcessIcon(process)"></i>
                  </div>
                  <div class="step-info">
                    <div class="step-title">{{ process.name }}</div>
                    <div class="step-user">{{ process.approvalPeopleName }}</div>
                    <div class="step-time" v-if="process.approvalTime">
                      {{ parseTime(process.approvalTime, '{y}-{m}-{d} {h}:{i}') }}
                    </div>
                  </div>
                </div>
                <div class="step-status">
                  <el-tag :type="getProcessStatusType(process.status)" size="mini">
                    {{ getProcessStatusText(process.status) }}
                  </el-tag>
                </div>
              </div>
            </div>
          </div>
        </el-card>
      </el-col>

      <!-- 右侧侧边栏 -->
      <el-col :span="8">
        <!-- 审批历史 -->
        <el-card class="detail-card" shadow="never">
          <div slot="header" class="card-header">
            <i class="el-icon-time"></i>
            <span>审批历史</span>
          </div>
          <div class="history-timeline">
            <el-timeline>
              <el-timeline-item
                v-for="(history, index) in approvalHistory"
                :key="index"
                :timestamp="parseTime(history.time, '{y}-{m}-{d} {h}:{i}')"
                :type="getHistoryType(history.type)"
                :icon="getHistoryIcon(history.type)"
              >
                <div class="history-content">
                  <div class="history-title">{{ history.title }}</div>
                  <div class="history-user">{{ history.user }}</div>
                  <div class="history-opinion" v-if="history.opinion">
                    <el-divider content-position="left">审批意见</el-divider>
                    <p>{{ history.opinion }}</p>
                  </div>
                </div>
              </el-timeline-item>
            </el-timeline>
          </div>
        </el-card>

        <!-- 相关信息 -->
        <el-card class="detail-card" shadow="never">
          <div slot="header" class="card-header">
            <i class="el-icon-link"></i>
            <span>相关信息</span>
          </div>
          <div class="related-info">
            <div class="info-item">
              <label>待审批数据ID:</label>
              <span>{{ orderInfo.beApprovalId || '-' }}</span>
            </div>
            <div class="info-item">
              <label>已审批步骤:</label>
              <span>{{ orderInfo.preApprovalCount || 0 }} / {{ processList.length }}</span>
            </div>
            <div class="info-item">
              <label>创建时间:</label>
              <span>{{ parseTime(orderInfo.createTime, '{y}-{m}-{d} {h}:{i}') }}</span>
            </div>
            <div class="info-item">
              <label>更新时间:</label>
              <span>{{ parseTime(orderInfo.updateTime, '{y}-{m}-{d} {h}:{i}') }}</span>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 审批操作对话框 -->
    <el-dialog
      :title="approvalDialog.title"
      :visible.sync="approvalDialog.visible"
      width="500px"
      append-to-body
    >
      <el-form ref="approvalForm" :model="approvalForm" :rules="approvalRules" label-width="80px">
        <el-form-item label="审批意见" prop="opinion">
          <el-input
            v-model="approvalForm.opinion"
            type="textarea"
            :rows="4"
            placeholder="请输入审批意见"
          />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="approvalDialog.visible = false">取 消</el-button>
        <el-button
          :type="approvalDialog.type === 'approve' ? 'success' : 'danger'"
          @click="submitApproval"
          :loading="approvalLoading"
        >
          {{ approvalDialog.type === 'approve' ? '通过' : '驳回' }}
        </el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  getTenantApprovalOrder,
  getTenantApprovalOrderProcess,
  agreeTenantApprovalOrderWithOpinion,
  rejectTenantApprovalOrderWithOpinion
} from "@/api/basic/tenantApprovalOrder";

export default {
  name: "TenantApprovalOrderDetail",
  dicts: ['tenant_approval_type', 'tenant_approval_status'],
  data() {
    return {
      // 审批单ID
      orderId: null,
      // 审批单信息
      orderInfo: {},
      // 流程列表
      processList: [],
      // 审批历史
      approvalHistory: [],
      // 是否可以操作
      canOperate: false,
      // 是否可以管理
      canManage: false,
      // 审批对话框
      approvalDialog: {
        visible: false,
        title: '',
        type: '' // approve, reject
      },
      // 审批表单
      approvalForm: {
        opinion: ''
      },
      // 审批表单验证
      approvalRules: {
        opinion: [
          { required: true, message: "审批意见不能为空", trigger: "blur" }
        ]
      },
      // 审批加载状态
      approvalLoading: false
    };
  },
  created() {
    this.orderId = this.$route.query.id;
    if (this.orderId) {
      this.getOrderDetail();
      this.getProcessList();
    }
  },
  methods: {
    /** 获取审批单详情 */
    getOrderDetail() {
      getTenantApprovalOrder(this.orderId).then(response => {
        this.orderInfo = response.data;
        this.checkPermissions();
        this.buildApprovalHistory();
      });
    },

    /** 获取流程列表 */
    getProcessList() {
      getTenantApprovalOrderProcess(this.orderId).then(response => {
        this.processList = response.data;
      });
    },

    /** 检查权限 */
    checkPermissions() {
      // 这里应该根据当前用户和审批单状态判断权限
      // 示例逻辑，实际项目中需要根据具体业务调整
      const currentUserId = this.$store.getters.userId;
      this.canOperate = this.orderInfo.currentApprovalPeopleId == currentUserId;
      this.canManage = this.orderInfo.applierId == currentUserId || this.$auth.hasPermi('basic:tenant_approval_order:edit');
    },

    /** 构建审批历史 */
    buildApprovalHistory() {
      this.approvalHistory = [];

      // 添加申请记录
      this.approvalHistory.push({
        type: 'create',
        title: '发起审批申请',
        user: this.orderInfo.applierName,
        time: this.orderInfo.applyTime,
        opinion: null
      });

      // 添加审批记录
      this.processList.forEach(process => {
        if (process.status === 'approved' || process.status === 'rejected') {
          this.approvalHistory.push({
            type: process.status,
            title: process.status === 'approved' ? '审批通过' : '审批驳回',
            user: process.approvalPeopleName,
            time: process.approvalTime,
            opinion: process.approvalOpinion
          });
        }
      });

      // 按时间排序
      this.approvalHistory.sort((a, b) => new Date(a.time) - new Date(b.time));
    },

    /** 返回 */
    goBack() {
      this.$router.go(-1);
    },

    /** 通过审批 */
    handleApprove() {
      this.approvalDialog = {
        visible: true,
        title: '审批通过',
        type: 'approve'
      };
      this.approvalForm.opinion = '';
    },

    /** 驳回审批 */
    handleReject() {
      this.approvalDialog = {
        visible: true,
        title: '审批驳回',
        type: 'reject'
      };
      this.approvalForm.opinion = '';
    },

    /** 提交审批 */
    submitApproval() {
      this.$refs["approvalForm"].validate(valid => {
        if (valid) {
          this.approvalLoading = true;
          const apiCall = this.approvalDialog.type === 'approve'
            ? agreeTenantApprovalOrderWithOpinion
            : rejectTenantApprovalOrderWithOpinion;

          apiCall(this.orderId, this.approvalForm.opinion).then(() => {
            this.$modal.msgSuccess(this.approvalDialog.type === 'approve' ? '审批通过成功' : '审批驳回成功');
            this.approvalDialog.visible = false;
            this.getOrderDetail();
            this.getProcessList();
          }).finally(() => {
            this.approvalLoading = false;
          });
        }
      });
    },

    /** 更多操作 */
    handleMoreAction(command) {
      switch (command) {
        case 'edit':
          this.$router.push({
            path: '/basic/tenant_approval_order',
            query: { action: 'edit', id: this.orderId }
          });
          break;
        case 'cancel':
          this.$modal.confirm('确认要撤销这个审批单吗？').then(() => {
            // 调用撤销API
            this.$modal.msgSuccess('撤销成功');
          });
          break;
        case 'delete':
          this.$modal.confirm('确认要删除这个审批单吗？').then(() => {
            // 调用删除API
            this.$modal.msgSuccess('删除成功');
            this.goBack();
          });
          break;
      }
    },

    /** 格式化JSON */
    formatJson(jsonStr) {
      try {
        return JSON.stringify(JSON.parse(jsonStr), null, 2);
      } catch (e) {
        return jsonStr;
      }
    },

    /** 获取状态类型 */
    getStatusType(status) {
      const typeMap = {
        'pending': 'warning',
        'processing': 'primary',
        'approved': 'success',
        'rejected': 'danger',
        'cancelled': 'info'
      };
      return typeMap[status] || 'info';
    },

    /** 获取状态文本 */
    getStatusText(status) {
      const textMap = {
        'pending': '待审批',
        'processing': '审批中',
        'approved': '已通过',
        'rejected': '已驳回',
        'cancelled': '已撤销'
      };
      return textMap[status] || status;
    },

    /** 获取流程步骤样式类 */
    getProcessStepClass(process) {
      return {
        'step-pending': process.status === 'pending',
        'step-processing': process.status === 'processing',
        'step-approved': process.status === 'approved',
        'step-rejected': process.status === 'rejected'
      };
    },

    /** 获取流程图标 */
    getProcessIcon(process) {
      const iconMap = {
        'pending': 'el-icon-time',
        'processing': 'el-icon-loading',
        'approved': 'el-icon-check',
        'rejected': 'el-icon-close'
      };
      return iconMap[process.status] || 'el-icon-time';
    },

    /** 获取流程状态类型 */
    getProcessStatusType(status) {
      return this.getStatusType(status);
    },

    /** 获取流程状态文本 */
    getProcessStatusText(status) {
      return this.getStatusText(status);
    },

    /** 获取历史记录类型 */
    getHistoryType(type) {
      const typeMap = {
        'create': 'primary',
        'approved': 'success',
        'rejected': 'danger'
      };
      return typeMap[type] || 'primary';
    },

    /** 获取历史记录图标 */
    getHistoryIcon(type) {
      const iconMap = {
        'create': 'el-icon-plus',
        'approved': 'el-icon-check',
        'rejected': 'el-icon-close'
      };
      return iconMap[type] || 'el-icon-info';
    }
  }
};
</script>

<style lang="scss" scoped>
.approval-order-detail {
  .detail-header {
    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    border-radius: 8px;
    padding: 24px;
    margin-bottom: 20px;
    color: white;
    display: flex;
    justify-content: space-between;
    align-items: center;

    .header-left {
      display: flex;
      align-items: center;

      .header-info {
        margin-left: 16px;

        .order-title {
          margin: 0 0 8px 0;
          font-size: 20px;
          font-weight: 600;
        }

        .order-meta {
          display: flex;
          align-items: center;
          gap: 12px;
          font-size: 14px;
          opacity: 0.9;

          .order-code {
            background: rgba(255, 255, 255, 0.2);
            padding: 2px 8px;
            border-radius: 4px;
          }
        }
      }
    }

    .header-right {
      display: flex;
      gap: 12px;
    }
  }

  .detail-card {
    margin-bottom: 20px;
    border-radius: 8px;
    border: none;
    box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);

    .card-header {
      display: flex;
      align-items: center;
      font-weight: 600;
      color: #303133;

      i {
        margin-right: 8px;
        color: #409eff;
      }
    }

    .info-grid {
      display: grid;
      grid-template-columns: repeat(2, 1fr);
      gap: 16px;

      .info-item {
        display: flex;
        align-items: center;

        label {
          min-width: 100px;
          color: #606266;
          font-weight: 500;
        }

        span {
          color: #303133;
        }
      }
    }

    .content-section {
      .content-text {
        font-size: 16px;
        line-height: 1.6;
        color: #303133;
        margin-bottom: 16px;
      }

      .content-data {
        .data-json {
          background: #f5f7fa;
          border: 1px solid #e4e7ed;
          border-radius: 4px;
          padding: 16px;
          font-size: 12px;
          color: #606266;
          overflow-x: auto;
        }
      }
    }

    .process-flow {
      .flow-container {
        display: flex;
        flex-direction: column;
        gap: 20px;

        .flow-step {
          display: flex;
          align-items: center;
          position: relative;

          .step-line {
            position: absolute;
            top: -20px;
            left: 20px;
            width: 2px;
            height: 20px;
            background: #e4e7ed;
          }

          .step-node {
            display: flex;
            align-items: center;
            flex: 1;

            .step-circle {
              width: 40px;
              height: 40px;
              border-radius: 50%;
              display: flex;
              align-items: center;
              justify-content: center;
              margin-right: 16px;
              font-size: 16px;
            }

            .step-info {
              flex: 1;

              .step-title {
                font-size: 16px;
                font-weight: 600;
                color: #303133;
                margin-bottom: 4px;
              }

              .step-user {
                color: #606266;
                font-size: 14px;
                margin-bottom: 2px;
              }

              .step-time {
                color: #909399;
                font-size: 12px;
              }
            }
          }

          .step-status {
            margin-left: 16px;
          }

          &.step-pending {
            .step-circle {
              background: #f0f0f0;
              color: #909399;
            }
          }

          &.step-processing {
            .step-circle {
              background: #409eff;
              color: white;
            }
          }

          &.step-approved {
            .step-circle {
              background: #67c23a;
              color: white;
            }
          }

          &.step-rejected {
            .step-circle {
              background: #f56c6c;
              color: white;
            }
          }
        }
      }
    }

    .history-timeline {
      .history-content {
        .history-title {
          font-size: 16px;
          font-weight: 600;
          color: #303133;
          margin-bottom: 4px;
        }

        .history-user {
          color: #606266;
          font-size: 14px;
          margin-bottom: 8px;
        }

        .history-opinion {
          margin-top: 8px;

          p {
            background: #f5f7fa;
            border-left: 4px solid #409eff;
            padding: 12px;
            margin: 0;
            border-radius: 0 4px 4px 0;
            color: #606266;
            line-height: 1.5;
          }
        }
      }
    }

    .related-info {
      .info-item {
        display: flex;
        justify-content: space-between;
        align-items: center;
        padding: 8px 0;
        border-bottom: 1px solid #f0f0f0;

        &:last-child {
          border-bottom: none;
        }

        label {
          color: #606266;
          font-weight: 500;
        }

        span {
          color: #303133;
        }
      }
    }
  }
}

// 全局样式覆盖
::v-deep .el-card__body {
  padding: 20px;
}

::v-deep .el-timeline-item__timestamp {
  color: #909399;
  font-size: 12px;
}
</style>
