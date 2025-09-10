<template>
  <el-dialog
    title="审批单预览"
    :visible.sync="visible"
    width="900px"
    append-to-body
    :close-on-click-modal="false"
    @close="handleClose"
  >
    <div class="order-preview" v-loading="loading">
      <!-- 基本信息 -->
      <el-card class="info-card" shadow="never">
        <div slot="header">
          <i class="el-icon-info"></i>
          <span>基本信息</span>
        </div>
        <div class="info-content">
          <el-row :gutter="20">
            <el-col :span="8">
              <div class="info-item">
                <label>审批单编号:</label>
                <el-tag type="primary" size="small">{{ orderData.code || '系统自动生成' }}</el-tag>
              </div>
            </el-col>
            <el-col :span="8">
              <div class="info-item">
                <label>审批配置:</label>
                <span>{{ orderData.approvalName }}</span>
              </div>
            </el-col>
            <el-col :span="8">
              <div class="info-item">
                <label>审批类型:</label>
                <el-tag type="success" size="small">{{ getApprovalTypeLabel(orderData.approvalType) }}</el-tag>
              </div>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="8">
              <div class="info-item">
                <label>申请人:</label>
                <span>{{ orderData.applierName }}</span>
              </div>
            </el-col>
            <el-col :span="8">
              <div class="info-item">
                <label>申请时间:</label>
                <span>{{ parseTime(orderData.applyTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
              </div>
            </el-col>
            <el-col :span="8">
              <div class="info-item">
                <label>审批状态:</label>
                <el-tag :type="getStatusType(orderData.status)" size="small">{{ getStatusText(orderData.status) }}</el-tag>
              </div>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="8">
              <div class="info-item">
                <label>当前审批人:</label>
                <span>{{ orderData.currentApprovalPeopleName || '-' }}</span>
              </div>
            </el-col>
            <el-col :span="8">
              <div class="info-item">
                <label>客户名称:</label>
                <span>{{ orderData.customerName }}</span>
              </div>
            </el-col>
            <el-col :span="8">
              <div class="info-item">
                <label>代理商:</label>
                <span>{{ orderData.agentName || '-' }}</span>
              </div>
            </el-col>
          </el-row>
        </div>
      </el-card>

      <!-- 审批内容 -->
      <el-card class="content-card" shadow="never">
        <div slot="header">
          <i class="el-icon-document"></i>
          <span>审批内容</span>
        </div>
        <div class="content-section">
          <div class="content-text">{{ orderData.content }}</div>
        </div>
      </el-card>

      <!-- 审批数据 -->
      <el-card class="data-card" shadow="never" v-if="orderData.data">
        <div slot="header">
          <i class="el-icon-data-line"></i>
          <span>审批数据</span>
        </div>
        <div class="data-section">
          <pre class="data-content">{{ orderData.data }}</pre>
        </div>
      </el-card>

      <!-- 审批流程 -->
      <el-card class="process-card" shadow="never" v-if="processList.length > 0">
        <div slot="header">
          <i class="el-icon-share"></i>
          <span>审批流程</span>
        </div>
        <div class="process-section">
          <el-timeline>
            <el-timeline-item
              v-for="(process, index) in processList"
              :key="index"
              :type="getProcessType(process.status)"
              :timestamp="parseTime(process.approvalDate, '{y}-{m}-{d} {h}:{i}:{s}')"
            >
              <div class="process-item">
                <div class="process-title">{{ process.name }}</div>
                <div class="process-approver">审批人：{{ process.approvalPeopleName }}</div>
                <div class="process-status">
                  <el-tag :type="getProcessStatusType(process.status)" size="mini">
                    {{ getProcessStatusText(process.status) }}
                  </el-tag>
                </div>
                <div v-if="process.opinion" class="process-opinion">
                  审批意见：{{ process.opinion }}
                </div>
              </div>
            </el-timeline-item>
          </el-timeline>
        </div>
      </el-card>
    </div>

    <div slot="footer" class="dialog-footer">
      <el-button @click="handleClose">关 闭</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { parseTime } from '@/utils/ruoyi'

export default {
  name: 'OrderPreview',
  props: {
    value: {
      type: Boolean,
      default: false
    },
    orderData: {
      type: Object,
      default: () => ({})
    },
    processList: {
      type: Array,
      default: () => []
    }
  },
  data() {
    return {
      loading: false
    }
  },
  computed: {
    visible: {
      get() {
        return this.value
      },
      set(val) {
        this.$emit('input', val)
      }
    }
  },
  methods: {
    parseTime,

    /** 获取审批类型标签 */
    getApprovalTypeLabel(type) {
      const typeMap = {
        'production_record': '产值记录',
        'material_cost': '物料损耗',
        'device_stop': '设备停机记录',
        'electricity_cost': '电耗',
        'water_cost': '水耗',
        'dispatch_repair': '派工审批',
        // 兼容旧的类型名称
        'material_loss': '物料损耗',
        'device_downtime': '设备停机记录',
        'power_consumption': '电耗',
        'water_consumption': '水耗'
      }
      return typeMap[type] || type
    },

    /** 获取状态文本 */
    getStatusText(status) {
      const statusMap = {
        'pending': '待审批',
        'processing': '审批中',
        'approved': '已通过',
        'rejected': '已驳回',
        'cancelled': '已撤销'
      }
      return statusMap[status] || status
    },

    /** 获取状态类型 */
    getStatusType(status) {
      const statusMap = {
        'pending': 'warning',
        'processing': 'primary',
        'approved': 'success',
        'rejected': 'danger',
        'cancelled': 'info',
        '待审批': 'warning',
        '审批中': 'primary',
        '已通过': 'success',
        '已驳回': 'danger',
        '已撤销': 'info'
      }
      return statusMap[status] || 'info'
    },

    /** 获取流程类型 */
    getProcessType(status) {
      if (status === '同意' || status === '已通过') {
        return 'success'
      } else if (status === '拒绝' || status === '已驳回') {
        return 'danger'
      } else {
        return 'primary'
      }
    },

    /** 获取流程状态文本 */
    getProcessStatusText(status) {
      const statusMap = {
        'pending': '待审批',
        'processing': '审批中',
        'approved': '已通过',
        'rejected': '已驳回',
        'cancelled': '已撤销'
      }
      return statusMap[status] || status || '待审批'
    },

    /** 获取流程状态类型 */
    getProcessStatusType(status) {
      const statusMap = {
        'pending': 'warning',
        'processing': 'primary',
        'approved': 'success',
        'rejected': 'danger',
        'cancelled': 'info'
      }
      if (statusMap[status]) {
        return statusMap[status]
      }
      // 兼容中文状态
      if (status === '同意' || status === '已通过') {
        return 'success'
      } else if (status === '拒绝' || status === '已驳回') {
        return 'danger'
      } else {
        return 'warning'
      }
    },

    /** 关闭对话框 */
    handleClose() {
      this.visible = false
    }
  }
}
</script>

<style lang="scss" scoped>
.order-preview {
  .info-card, .content-card, .data-card, .process-card {
    margin-bottom: 20px;

    &:last-child {
      margin-bottom: 0;
    }

    ::v-deep .el-card__header {
      background-color: #f8f9fa;
      border-bottom: 1px solid #e9ecef;

      i {
        margin-right: 8px;
        color: #409eff;
      }
    }
  }

  .info-content {
    .info-item {
      margin-bottom: 15px;
      display: flex;
      align-items: center;

      label {
        font-weight: 600;
        color: #606266;
        margin-right: 8px;
        min-width: 80px;
      }

      span {
        color: #303133;
      }
    }
  }

  .content-section {
    .content-text {
      line-height: 1.8;
      color: #303133;
      background-color: #f8f9fa;
      padding: 15px;
      border-radius: 4px;
      border-left: 4px solid #409eff;
    }
  }

  .data-section {
    .data-content {
      background-color: #f8f9fa;
      padding: 15px;
      border-radius: 4px;
      border: 1px solid #e9ecef;
      font-family: 'Courier New', monospace;
      font-size: 13px;
      line-height: 1.6;
      color: #303133;
      white-space: pre-wrap;
      word-break: break-all;
      max-height: 200px;
      overflow-y: auto;
    }
  }

  .process-section {
    .process-item {
      .process-title {
        font-weight: 600;
        color: #303133;
        margin-bottom: 5px;
      }

      .process-approver {
        color: #606266;
        font-size: 13px;
        margin-bottom: 5px;
      }

      .process-status {
        margin-bottom: 5px;
      }

      .process-opinion {
        color: #909399;
        font-size: 13px;
        font-style: italic;
        background-color: #f8f9fa;
        padding: 8px;
        border-radius: 4px;
        margin-top: 8px;
      }
    }
  }
}

.dialog-footer {
  text-align: center;
}
</style>
