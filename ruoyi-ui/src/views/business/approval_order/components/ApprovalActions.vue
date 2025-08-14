<template>
  <div class="approval-actions">
    <el-card v-if="showActions" class="action-card">
      <div slot="header" class="clearfix">
        <span>审批操作</span>
      </div>
      
      <div class="action-content">
        <div class="current-approver">
          <el-tag type="info">当前审批人：{{ approvalOrder.currentApprovalPeopleName }}</el-tag>
        </div>
        
        <div class="action-buttons" v-if="canApprove">
          <el-button 
            type="success" 
            icon="el-icon-check"
            :loading="approving"
            @click="handleApprove"
          >
            通过
          </el-button>
          <el-button 
            type="danger" 
            icon="el-icon-close"
            :loading="rejecting"
            @click="handleReject"
          >
            驳回
          </el-button>
        </div>
        
        <div class="no-permission" v-else-if="approvalOrder.status === '审批中'">
          <el-alert
            title="您不是当前节点的审批人"
            type="warning"
            :closable="false"
            show-icon>
          </el-alert>
        </div>
      </div>
    </el-card>
    
    <!-- 审批确认对话框 -->
    <el-dialog
      :title="dialogTitle"
      :visible.sync="dialogVisible"
      width="400px"
      @close="resetDialog"
    >
      <div class="dialog-content">
        <p>{{ dialogMessage }}</p>
        <el-input
          v-if="showRemarkInput"
          v-model="remark"
          type="textarea"
          placeholder="请输入审批意见（可选）"
          :rows="3"
        />
      </div>
      <span slot="footer" class="dialog-footer">
        <el-button @click="dialogVisible = false">取 消</el-button>
        <el-button 
          :type="dialogType === 'approve' ? 'success' : 'danger'" 
          :loading="processing"
          @click="confirmAction"
        >
          确 定
        </el-button>
      </span>
    </el-dialog>
  </div>
</template>

<script>
import { approveOrder, rejectOrder } from '@/api/business/approval_order'

export default {
  name: 'ApprovalActions',
  props: {
    approvalOrder: {
      type: Object,
      required: true
    },
    currentUserId: {
      type: [String, Number],
      required: true
    }
  },
  data() {
    return {
      approving: false,
      rejecting: false,
      processing: false,
      dialogVisible: false,
      dialogType: '', // 'approve' or 'reject'
      remark: '',
      showRemarkInput: false
    }
  },
  computed: {
    showActions() {
      return this.approvalOrder.status === '审批中'
    },
    
    canApprove() {
      return this.approvalOrder.currentApprovalPeopleId == this.currentUserId
    },
    
    dialogTitle() {
      return this.dialogType === 'approve' ? '审批通过确认' : '审批驳回确认'
    },
    
    dialogMessage() {
      const action = this.dialogType === 'approve' ? '通过' : '驳回'
      return `确定要${action}审批单"${this.approvalOrder.code}"吗？`
    }
  },
  methods: {
    handleApprove() {
      this.dialogType = 'approve'
      this.showRemarkInput = false
      this.dialogVisible = true
    },
    
    handleReject() {
      this.dialogType = 'reject'
      this.showRemarkInput = true
      this.dialogVisible = true
    },
    
    async confirmAction() {
      this.processing = true
      try {
        if (this.dialogType === 'approve') {
          await approveOrder(this.approvalOrder.id)
          this.$message.success('审批通过成功')
        } else {
          await rejectOrder(this.approvalOrder.id)
          this.$message.success('审批驳回成功')
        }
        
        this.dialogVisible = false
        this.$emit('approval-success')
      } catch (error) {
        console.error('审批操作失败:', error)
        this.$message.error(error.message || '审批操作失败')
      } finally {
        this.processing = false
      }
    },
    
    resetDialog() {
      this.remark = ''
      this.dialogType = ''
      this.showRemarkInput = false
    }
  }
}
</script>

<style scoped>
.approval-actions {
  margin-top: 20px;
}

.action-card {
  border: 1px solid #e4e7ed;
}

.action-content {
  text-align: center;
}

.current-approver {
  margin-bottom: 20px;
}

.action-buttons {
  margin-top: 15px;
}

.action-buttons .el-button {
  margin: 0 10px;
  min-width: 100px;
}

.no-permission {
  margin-top: 15px;
}

.dialog-content p {
  margin-bottom: 15px;
  color: #606266;
}
</style>
