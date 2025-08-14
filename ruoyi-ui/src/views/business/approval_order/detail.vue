<template>
  <div class="app-container">
    <!-- 页面头部 -->
    <div class="detail-header">
      <el-page-header @back="goBack" :content="pageTitle">
        <template slot="content">
          <span class="page-title">{{ pageTitle }}</span>
          <el-tag 
            :type="getStatusType(approvalOrder.status)" 
            size="medium" 
            style="margin-left: 12px"
          >
            {{ approvalOrder.status }}
          </el-tag>
        </template>
      </el-page-header>
    </div>

    <div v-loading="loading" class="detail-content">
      <!-- 基本信息 -->
      <el-card class="detail-card" shadow="never">
        <div slot="header" class="card-header">
          <span>基本信息</span>
        </div>
        <el-row :gutter="20">
          <el-col :span="8">
            <div class="info-item">
              <label>审批单编号：</label>
              <span>{{ approvalOrder.code }}</span>
            </div>
          </el-col>
          <el-col :span="8">
            <div class="info-item">
              <label>审批配置：</label>
              <span>{{ approvalOrder.approvalName }}</span>
            </div>
          </el-col>
          <el-col :span="8">
            <div class="info-item">
              <label>申请人：</label>
              <span>{{ approvalOrder.applierName }}</span>
            </div>
          </el-col>
          <el-col :span="8">
            <div class="info-item">
              <label>申请时间：</label>
              <span>{{ formatDate(approvalOrder.applyTime) }}</span>
            </div>
          </el-col>
          <el-col :span="8">
            <div class="info-item">
              <label>当前审批人：</label>
              <span>{{ approvalOrder.currentApprovalPeopleName || '-' }}</span>
            </div>
          </el-col>
          <el-col :span="8">
            <div class="info-item">
              <label>待审批人数：</label>
              <span>{{ approvalOrder.preApprovalCount || 0 }}</span>
            </div>
          </el-col>
        </el-row>
        
        <el-divider></el-divider>
        
        <div class="info-item">
          <label>审批内容：</label>
          <div class="content-text">{{ approvalOrder.content }}</div>
        </div>
        
        <div v-if="approvalOrder.data" class="info-item">
          <label>审批数据：</label>
          <div class="content-text">{{ approvalOrder.data }}</div>
        </div>
      </el-card>

      <!-- 审批进度 -->
      <approval-progress 
        v-if="approvalOrder.id"
        :approval-order="approvalOrder"
        :process-list="processList"
      />

      <!-- 审批操作 -->
      <approval-actions
        v-if="approvalOrder.id"
        :approval-order="approvalOrder"
        :current-user-id="currentUserId"
        @approval-success="handleApprovalSuccess"
      />

      <!-- 审批历史 -->
      <el-card class="detail-card" shadow="never">
        <div slot="header" class="card-header">
          <span>审批历史</span>
        </div>
        
        <el-timeline v-if="processList.length > 0">
          <el-timeline-item
            v-for="(process, index) in processList"
            :key="index"
            :timestamp="formatDateTime(process.approvalDate)"
            :type="getProcessType(process.status)"
            :icon="getProcessIcon(process.status)"
          >
            <el-card class="timeline-card">
              <div class="process-header">
                <span class="process-name">{{ process.name }}</span>
                <el-tag 
                  :type="getProcessTagType(process.status)" 
                  size="small"
                >
                  {{ process.status }}
                </el-tag>
              </div>
              <div class="process-content">
                <p><strong>审批人：</strong>{{ process.approvalPeopleName }}</p>
                <p v-if="process.amount"><strong>审批金额：</strong>{{ process.amount }}</p>
                <p v-if="process.approvalDate"><strong>审批时间：</strong>{{ formatDateTime(process.approvalDate) }}</p>
              </div>
            </el-card>
          </el-timeline-item>
        </el-timeline>
        
        <el-empty v-else description="暂无审批历史" />
      </el-card>
    </div>
  </div>
</template>

<script>
import { getApproval_order } from '@/api/business/approval_order'
import { listApproval_order_process } from '@/api/business/approval_order_process'
import ApprovalProgress from './components/ApprovalProgress.vue'
import ApprovalActions from './components/ApprovalActions.vue'

export default {
  name: 'ApprovalOrderDetail',
  components: {
    ApprovalProgress,
    ApprovalActions
  },
  data() {
    return {
      loading: false,
      approvalOrder: {},
      processList: [],
      currentUserId: this.$store.state.user.id
    }
  },
  computed: {
    pageTitle() {
      return this.approvalOrder.code ? `审批单详情 - ${this.approvalOrder.code}` : '审批单详情'
    }
  },
  created() {
    this.getDetail()
  },
  methods: {
    async getDetail() {
      const id = this.$route.query.id
      if (!id) {
        this.$message.error('缺少审批单ID')
        this.goBack()
        return
      }

      this.loading = true
      try {
        // 获取审批单详情
        const response = await getApproval_order(id)
        this.approvalOrder = response.data
        
        // 获取审批流程列表
        const processResponse = await listApproval_order_process({ approvalOrderId: id })
        this.processList = processResponse.rows || []
      } catch (error) {
        console.error('获取详情失败:', error)
        this.$message.error('获取详情失败')
      } finally {
        this.loading = false
      }
    },
    
    goBack() {
      this.$router.go(-1)
    },
    
    handleApprovalSuccess() {
      this.getDetail() // 重新加载数据
    },
    
    getStatusType(status) {
      const statusMap = {
        '审批中': 'warning',
        '已通过': 'success',
        '已拒绝': 'danger',
        '草稿': 'info'
      }
      return statusMap[status] || 'info'
    },
    
    getProcessType(status) {
      const typeMap = {
        '同意': 'success',
        '已拒绝': 'danger',
        '待审批': 'warning'
      }
      return typeMap[status] || 'primary'
    },
    
    getProcessIcon(status) {
      const iconMap = {
        '同意': 'el-icon-check',
        '已拒绝': 'el-icon-close',
        '待审批': 'el-icon-time'
      }
      return iconMap[status] || 'el-icon-info'
    },
    
    getProcessTagType(status) {
      const typeMap = {
        '同意': 'success',
        '已拒绝': 'danger',
        '待审批': 'warning'
      }
      return typeMap[status] || 'info'
    },
    
    formatDate(date) {
      if (!date) return '-'
      return this.parseTime(date, '{y}-{m}-{d}')
    },
    
    formatDateTime(date) {
      if (!date) return '-'
      return this.parseTime(date, '{y}-{m}-{d} {h}:{i}:{s}')
    }
  }
}
</script>

<style scoped>
.detail-header {
  margin-bottom: 20px;
}

.page-title {
  font-size: 20px;
  font-weight: 500;
}

.detail-content {
  min-height: 400px;
}

.detail-card {
  margin-bottom: 20px;
}

.card-header {
  font-weight: 500;
  font-size: 16px;
}

.info-item {
  margin-bottom: 16px;
}

.info-item label {
  font-weight: 500;
  color: #606266;
  margin-right: 8px;
}

.content-text {
  margin-top: 8px;
  padding: 12px;
  background: #f5f7fa;
  border-radius: 4px;
  line-height: 1.6;
  white-space: pre-wrap;
}

.timeline-card {
  margin-bottom: 0;
}

.process-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
}

.process-name {
  font-weight: 500;
  font-size: 14px;
}

.process-content p {
  margin: 4px 0;
  color: #606266;
  font-size: 13px;
}
</style>
