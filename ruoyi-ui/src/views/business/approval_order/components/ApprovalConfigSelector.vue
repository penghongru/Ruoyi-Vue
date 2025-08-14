<template>
  <div class="approval-config-selector">
    <el-select
      v-model="selectedConfigId"
      placeholder="请选择审批配置"
      filterable
      clearable
      @change="handleConfigChange"
      style="width: 100%"
    >
      <el-option
        v-for="config in configOptions"
        :key="config.id"
        :label="`${config.name} (${config.code})`"
        :value="config.id"
      >
        <div class="config-option">
          <div class="config-name">{{ config.name }}</div>
          <div class="config-code">{{ config.code }}</div>
          <div class="config-steps">{{ config.stepCount || 0 }} 个步骤</div>
        </div>
      </el-option>
    </el-select>
  </div>
</template>

<script>
import { listApproval } from '@/api/business/approval'

export default {
  name: 'ApprovalConfigSelector',
  props: {
    value: {
      type: [String, Number],
      default: null
    }
  },
  data() {
    return {
      selectedConfigId: this.value,
      configOptions: [],
      loading: false
    }
  },
  watch: {
    value(newVal) {
      this.selectedConfigId = newVal
    }
  },
  mounted() {
    this.loadConfigs()
  },
  methods: {
    async loadConfigs() {
      try {
        this.loading = true
        const response = await listApproval({ 
          pageNum: 1, 
          pageSize: 1000,
          status: '1' // 只获取启用的审批配置
        })
        this.configOptions = response.rows || []
      } catch (error) {
        console.error('加载审批配置失败:', error)
        this.$message.error('加载审批配置失败')
      } finally {
        this.loading = false
      }
    },
    
    handleConfigChange(configId) {
      const selectedConfig = this.configOptions.find(config => config.id === configId)
      this.$emit('input', configId)
      this.$emit('config-change', {
        configId: configId,
        config: selectedConfig
      })
    }
  }
}
</script>

<style scoped>
.approval-config-selector {
  width: 100%;
}

.config-option {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 4px 0;
}

.config-name {
  font-weight: 500;
  color: #303133;
}

.config-code {
  font-size: 12px;
  color: #909399;
}

.config-steps {
  font-size: 12px;
  color: #67c23a;
}
</style>
