<template>
  <div class="approval-progress">
    <el-steps
      :active="currentStep"
      :process-status="processStatus"
      direction="horizontal"
      simple
    >
      <el-step
        v-for="(step, index) in steps"
        :key="index"
        :title="step.title"
        :description="step.description"
        :status="step.status"
      >
      </el-step>
    </el-steps>
  </div>
</template>

<script>
export default {
  name: 'ApprovalProgress',
  props: {
    approvalOrder: {
      type: Object,
      required: true
    },
    processList: {
      type: Array,
      default: () => []
    }
  },
  computed: {
    steps() {
      const steps = []

      // 添加申请步骤
      steps.push({
        title: '申请提交',
        description: `${this.approvalOrder.applierName} ${this.formatDate(this.approvalOrder.applyTime)}`,
        status: 'finish'
      })

      // 添加审批步骤
      if (this.processList && this.processList.length > 0) {
        this.processList.forEach(process => {
          let status = 'wait'
          let description = process.approvalPeopleName

          if (process.status === '同意') {
            status = 'finish'
            description += ` ${this.formatDate(process.approvalDate)} 已通过`
          } else if (process.status === '已拒绝') {
            status = 'error'
            description += ` ${this.formatDate(process.approvalDate)} 已拒绝`
          } else if (process.stepId === this.approvalOrder.currentProcessId) {
            status = 'process'
            description += ' 待审批'
          }

          steps.push({
            title: process.name,
            description: description,
            status: status
          })
        })
      }

      return steps
    },

    currentStep() {
      if (this.approvalOrder.status === '已通过') {
        return this.steps.length - 1
      } else if (this.approvalOrder.status === '已拒绝') {
        return this.steps.findIndex(step => step.status === 'error')
      } else {
        return this.steps.findIndex(step => step.status === 'process')
      }
    },

    processStatus() {
      if (this.approvalOrder.status === '已拒绝') {
        return 'error'
      } else if (this.approvalOrder.status === '已通过') {
        return 'success'
      } else {
        return 'process'
      }
    }
  },

  methods: {
    formatDate(date) {
      if (!date) return ''
      const d = new Date(date)
      return `${d.getMonth() + 1}/${d.getDate()}`
    }
  }
}
</script>

<style scoped>
.approval-progress {
  padding: 20px;
  background: #f8f9fa;
  border-radius: 4px;
  margin-bottom: 20px;
}

.approval-progress .el-steps {
  margin: 0;
}

.approval-progress .el-step__description {
  font-size: 12px;
  color: #666;
}
</style>
