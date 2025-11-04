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
          <div class="content-text">{{ filteredContent }}</div>
        </div>
      </el-card>

      <!-- 审批数据 -->
      <el-card class="data-card" shadow="never" v-if="orderData.data">
        <div slot="header">
          <div style="display: flex; justify-content: space-between; align-items: center;">
            <div>
              <i class="el-icon-data-line"></i>
              <span>审批数据</span>
            </div>
            <el-button
              v-if="canViewDetail"
              type="text"
              size="mini"
              icon="el-icon-view"
              @click="handleViewDetail"
              style="color: #409EFF;"
            >
              查看详情
            </el-button>
          </div>
        </div>
        <div class="data-section">
          <pre class="data-content">{{ filteredData }}</pre>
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

    <!-- 详情弹窗 -->
    <el-dialog
      :title="detailDialogTitle"
      :visible.sync="detailVisible"
      :width="detailDialogWidth"
      append-to-body
      :close-on-click-modal="false"
    >
      <div v-loading="detailLoading">
        <!-- 产值记录详情 -->
        <el-form v-if="orderData.approvalType === 'production_record' && detailData" label-width="100px" class="m-t-lg p-r-lg">
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="日期">
                <el-input :value="detailData.recordDay" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="12" v-if="hasViewPricePermission">
              <el-form-item label="产值">
                <el-input :value="detailData.productionValue" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="24">
              <el-form-item label="产成品选择">
                <el-table :data="detailData.itemList || []" border>
                  <el-table-column label="产成品名称" prop="finishedProductName" />
                  <el-table-column label="数量" prop="quantity" width="100" />
                  <el-table-column v-if="hasViewPricePermission" label="单价" prop="marketPrice" width="100" />
                  <el-table-column v-if="hasViewPricePermission" label="小计" prop="totalValue" width="100" />
                </el-table>
              </el-form-item>
            </el-col>
          </el-row>
        </el-form>

        <!-- 物料损耗详情 -->
        <el-form v-else-if="orderData.approvalType === 'material_cost' && detailData" label-width="100px">
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="物料编码">
                <el-input :value="detailData.name" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="增领数量">
                <el-input :value="detailData.count" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="增领原因">
                <el-input :value="formatReason(detailData.reason)" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="日期">
                <el-input :value="detailData.day" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="12" v-if="detailData.reason === '生成不良'">
              <el-form-item label="生产设备">
                <el-input :value="detailData.productionDeviceName" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="12" v-if="detailData.reason === '其他'">
              <el-form-item label="损耗原因">
                <el-input type="textarea" :value="detailData.reasonRemark" disabled :autosize="{ minRows: 2, maxRows: 4}" />
              </el-form-item>
            </el-col>
          </el-row>
        </el-form>

        <!-- 设备停机记录详情 -->
        <el-form v-else-if="orderData.approvalType === 'device_stop' && detailData" label-width="140px">
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="设备编号">
                <el-input :value="detailData.deviceName" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="关联影响设备数">
                <el-input :value="detailData.linkCount" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="记录时间">
                <el-input :value="detailData.recordTime" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="停机开始时间">
                <el-input :value="parseTime(detailData.startTime, '{y}-{m}-{d} {h}:{i}:{s}')" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="停机结束时间">
                <el-input :value="parseTime(detailData.endTime, '{y}-{m}-{d} {h}:{i}:{s}')" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="停机原因">
                <el-input :value="detailData.reason" disabled />
              </el-form-item>
            </el-col>
          </el-row>
        </el-form>

        <!-- 电耗详情 -->
        <el-form v-else-if="orderData.approvalType === 'electricity_cost' && detailData" label-width="120px" class="m-t-lg p-r-lg">
          <el-row :gutter="20">
            <el-col :span="24">
              <el-form-item label="电耗">
                <el-input :value="detailData.value" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="24">
              <el-form-item label="记录时间">
                <el-input :value="detailData.recordDay" disabled />
              </el-form-item>
            </el-col>
          </el-row>
        </el-form>

        <!-- 水耗详情 -->
        <el-form v-else-if="orderData.approvalType === 'water_cost' && detailData" label-width="120px" class="m-t-lg p-r-lg">
          <el-row :gutter="20">
            <el-col :span="24">
              <el-form-item label="水耗">
                <el-input :value="detailData.value" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="24">
              <el-form-item label="记录时间">
                <el-input :value="detailData.recordDay" disabled />
              </el-form-item>
            </el-col>
          </el-row>
        </el-form>

        <!-- FQC不良记录详情 -->
        <el-form v-else-if="orderData.approvalType === 'fqc_record' && detailData" label-width="100px" class="m-t-lg p-r-lg">
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="日期">
                <el-input :value="detailData.recordDay" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="24">
              <el-form-item label="产成品选择">
                <el-table :data="detailData.itemList || []" border>
                  <el-table-column label="产成品编号" prop="finishedProductCode" />
                  <el-table-column label="产成品名称" prop="finishedProductName" show-overflow-tooltip />
                  <el-table-column label="规格" prop="spec" show-overflow-tooltip />
                  <el-table-column label="不良原因" prop="defectReason" show-overflow-tooltip />
                  <el-table-column label="不良数量" prop="quantity" width="140" align="center" />
                  <el-table-column label="总数量" prop="totalValue" width="140" align="center" />
                </el-table>
              </el-form-item>
            </el-col>
          </el-row>
        </el-form>

        <el-empty v-else description="暂无详情数据"></el-empty>
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button @click="detailVisible = false">关 闭</el-button>
      </div>
    </el-dialog>
  </el-dialog>
</template>

<script>
import { parseTime } from '@/utils/ruoyi'
import { getProduction_record } from '@/api/basic/production_record'
import { getMaterial_cost_record } from '@/api/basic/material_cost_record'
import { getDevice_stop_record } from '@/api/basic/device_stop_record'
import { getElectricity_cost } from '@/api/basic/electricity_cost'
import { getWater_cost } from '@/api/basic/water_cost'
import { getFqc_record } from '@/api/basic/fqc_record'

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
      loading: false,
      detailVisible: false,
      detailLoading: false,
      detailData: null,
      // 价格查看权限
      hasViewPricePermission: false
    }
  },
  created() {
    // 检查价格查看权限
    this.checkViewPricePermission()
  },
  computed: {
    visible: {
      get() {
        return this.value
      },
      set(val) {
        this.$emit('input', val)
      }
    },

    /** 是否可以查看详情 */
    canViewDetail() {
      // 只有当有审批类型和待审批数据ID时才显示查看详情按钮
      return this.orderData.approvalType && this.orderData.beApprovalId
    },

    /** 详情弹窗标题 */
    detailDialogTitle() {
      const titleMap = {
        'production_record': '产值记录详情',
        'material_cost': '物料损耗详情',
        'device_stop': '设备停机记录详情',
        'electricity_cost': '电耗详情',
        'water_cost': '水耗详情',
        'fqc_record': 'FQC不良记录详情'
      }
      return titleMap[this.orderData.approvalType] || '审批对象详情'
    },

    /** 详情弹窗宽度 */
    detailDialogWidth() {
      const widthMap = {
        'production_record': '1200px',
        'material_cost': '80vw',
        'device_stop': '80vw',
        'electricity_cost': '620px',
        'water_cost': '620px',
        'fqc_record': '1200px'
      }
      return widthMap[this.orderData.approvalType] || '800px'
    },

    /** 过滤后的审批内容 */
    filteredContent() {
      if (!this.orderData || !this.orderData.content) {
        return ''
      }

      // 如果有价格查看权限，直接返回原内容
      if (this.hasViewPricePermission) {
        return this.orderData.content
      }

      // 根据审批类型过滤价格信息
      let content = this.orderData.content
      const approvalType = this.orderData.approvalType

      if (approvalType === 'production_record') {
        // 产值记录：移除"产值：xxx"部分
        content = content.replace(/产值：[0-9.]+元?，?/g, '')
        content = content.replace(/产值金额：[0-9.]+元?，?/g, '')
      } else if (approvalType === 'material_cost') {
        // 物料损耗：移除价格相关信息
        content = content.replace(/单价：[0-9.]+，?/g, '')
        content = content.replace(/总金额：[0-9.]+，?/g, '')
        content = content.replace(/价格：[0-9.]+元?，?/g, '')
        content = content.replace(/金额：[0-9.]+元?，?/g, '')
      }

      return content
    },

    /** 过滤后的审批数据 */
    filteredData() {
      if (!this.orderData || !this.orderData.data) {
        return ''
      }

      // 如果有价格查看权限，直接返回原数据
      if (this.hasViewPricePermission) {
        return this.orderData.data
      }

      try {
        // 尝试解析JSON数据
        const dataObj = JSON.parse(this.orderData.data)
        const approvalType = this.orderData.approvalType

        if (approvalType === 'production_record') {
          // 产值记录：移除价格字段
          delete dataObj.marketPrice
          delete dataObj.totalValue
          delete dataObj.productionValue

          // 处理子表数据
          if (dataObj.itemList && Array.isArray(dataObj.itemList)) {
            dataObj.itemList.forEach(item => {
              delete item.marketPrice
              delete item.totalValue
            })
          }
        } else if (approvalType === 'material_cost') {
          // 物料损耗：移除价格字段
          delete dataObj.price
        }

        // 格式化JSON输出
        return JSON.stringify(dataObj, null, 2)
      } catch (e) {
        // 如果不是JSON格式（纯文本格式），使用正则过滤价格信息
        const approvalType = this.orderData.approvalType
        let filteredData = this.orderData.data

        if (approvalType === 'production_record') {
          // 产值记录：移除"产值: xxx元"这样的行
          filteredData = filteredData.replace(/产值:\s*[0-9.]+元?\n?/g, '')
        } else if (approvalType === 'material_cost') {
          // 物料损耗：移除价格相关的行
          filteredData = filteredData.replace(/单价:\s*[0-9.]+\n?/g, '')
          filteredData = filteredData.replace(/价格:\s*[0-9.]+元?\n?/g, '')
          filteredData = filteredData.replace(/总金额:\s*[0-9.]+\n?/g, '')
        }

        return filteredData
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
        'fqc_record': 'FQC不良记录',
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
    },

    /** 查看详情 */
    async handleViewDetail() {
      const { approvalType, beApprovalId } = this.orderData

      if (!approvalType || !beApprovalId) {
        this.$message.warning('缺少必要的审批信息')
        return
      }

      // 根据审批类型调用对应的API
      const apiMap = {
        'production_record': getProduction_record,
        'material_cost': getMaterial_cost_record,
        'device_stop': getDevice_stop_record,
        'electricity_cost': getElectricity_cost,
        'water_cost': getWater_cost,
        'fqc_record': getFqc_record
      }

      const apiFunc = apiMap[approvalType]

      if (!apiFunc) {
        this.$message.warning('暂不支持查看该类型的详情')
        return
      }

      try {
        this.detailLoading = true
        this.detailVisible = true

        const response = await apiFunc(beApprovalId)
        this.detailData = response.data

        // 调试：打印详情数据
        console.log('详情数据:', this.detailData)
        console.log('审批类型:', approvalType)
        console.log('itemList:', this.detailData.itemList)
      } catch (error) {
        console.error('获取详情失败:', error)
        this.$message.error('获取详情失败，请稍后重试')
        this.detailVisible = false
      } finally {
        this.detailLoading = false
      }
    },

    /** 格式化原因 */
    formatReason(reason) {
      const reasonMap = {
        '生成不良': '生成不良',
        '其他': '其他'
      }
      return reasonMap[reason] || reason
    },

    /** 检查价格查看权限 */
    checkViewPricePermission() {
      // 使用Vue的权限检查方法
      this.hasViewPricePermission = this.$auth.hasPermi('basic:tenant_approval_order:view_price')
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
