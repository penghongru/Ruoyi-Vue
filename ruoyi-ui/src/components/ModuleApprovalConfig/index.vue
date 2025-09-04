<template>
  <el-dialog
    title="基础数据模块审批配置"
    :visible.sync="visible"
    width="800px"
    append-to-body
    @close="handleClose"
  >
    <div class="config-container">
      <el-alert
        title="配置说明"
        type="info"
        :closable="false"
        show-icon
        style="margin-bottom: 20px;"
      >
        <template slot="default">
          为每个基础数据模块配置对应的审批流程。启用状态的配置将在数据创建时自动触发审批流程。
        </template>
      </el-alert>

      <el-table
        :data="configList"
        border
        style="width: 100%"
        v-loading="loading"
      >
        <el-table-column label="模块名称" align="center" width="140">
          <template slot-scope="scope">
            <span>{{ scope.row.moduleName }}</span>
          </template>
        </el-table-column>

        <el-table-column label="审批配置" align="center" width="200">
          <template slot-scope="scope">
            <el-select
              v-model="scope.row.approvalId"
              placeholder="请选择审批配置"
              clearable
              filterable
              style="width: 100%"
              @change="handleApprovalChange(scope.row)"
            >
              <el-option
                v-for="approval in approvalOptions"
                :key="approval.id"
                :label="approval.name"
                :value="approval.id"
              />
              <div v-if="approvalOptions.length === 0" slot="empty" style="padding: 10px; text-align: center; color: #999;">
                暂无可用的审批配置
              </div>
            </el-select>
          </template>
        </el-table-column>

        <el-table-column label="状态" align="center" width="160">
          <template slot-scope="scope">
            <el-switch
              v-model="scope.row.status"
              active-value="0"
              inactive-value="1"
              active-text="启用"
              inactive-text="停用"
            />
          </template>
        </el-table-column>

        <el-table-column label="备注" align="center" width="200">
          <template slot-scope="scope">
            <el-input
              v-model="scope.row.remark"
              placeholder="请输入备注"
              type="textarea"
              :rows="1"
            />
          </template>
        </el-table-column>
      </el-table>
    </div>

    <div slot="footer" class="dialog-footer">
      <el-button @click="handleClose">取 消</el-button>
      <el-button type="primary" @click="handleSave" :loading="saving">保 存</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { getCurrentTenantConfigs, batchSaveConfigs } from '@/api/basic/moduleApprovalConfig'
import { listTenantApproval } from '@/api/basic/tenantApproval'

export default {
  name: 'ModuleApprovalConfig',
  props: {
    visible: {
      type: Boolean,
      default: false
    }
  },
  data() {
    return {
      loading: false,
      saving: false,
      configList: [],
      approvalOptions: []
    }
  },
  watch: {
    visible(val) {
      if (val) {
        this.loadData()
      }
    }
  },
  methods: {
    // 加载数据
    async loadData() {
      this.loading = true
      try {
        // 加载配置列表
        const configRes = await getCurrentTenantConfigs()

        // 加载审批配置选项 - 使用分页参数获取所有数据
        const approvalRes = await listTenantApproval({
          pageNum: 1,
          pageSize: 100  // 获取足够多的数据
        })

        console.log('配置列表响应:', configRes)
        console.log('审批配置响应:', approvalRes)

        // 处理配置列表数据
        this.configList = configRes.data || []

        // 处理审批配置选项数据 - 直接使用rows数组
        this.approvalOptions = approvalRes.rows || []

        console.log('最终配置列表:', this.configList)
        console.log('最终审批配置选项:', this.approvalOptions)
        console.log('审批配置数量:', this.approvalOptions.length)

        // 设置审批配置名称
        this.configList.forEach(config => {
          if (config.approvalId) {
            const approval = this.approvalOptions.find(a => a.id === config.approvalId)
            if (approval) {
              config.approvalName = approval.name
            }
          }
        })

        // 如果没有审批配置选项，显示提示
        if (this.approvalOptions.length === 0) {
          this.$modal.msgWarning('当前租户暂无可用的审批配置，请先创建审批配置')
        }

      } catch (error) {
        this.$modal.msgError('加载数据失败: ' + (error.message || '未知错误'))
        console.error('加载数据失败:', error)
      } finally {
        this.loading = false
      }
    },

    // 审批配置变更
    handleApprovalChange(row) {
      if (row.approvalId) {
        const approval = this.approvalOptions.find(a => a.id === row.approvalId)
        if (approval) {
          row.approvalName = approval.name
        }
      } else {
        row.approvalName = null
      }
    },

    // 保存配置
    async handleSave() {
      // 验证必填项
      const invalidConfigs = this.configList.filter(config =>
        config.status === '0' && !config.approvalId
      )

      if (invalidConfigs.length > 0) {
        this.$modal.msgWarning('启用状态的配置必须选择审批配置')
        return
      }

      this.saving = true
      try {
        await batchSaveConfigs(this.configList)
        this.$modal.msgSuccess('保存成功')
        this.$emit('success')
        this.handleClose()
      } catch (error) {
        this.$modal.msgError('保存失败')
        console.error(error)
      } finally {
        this.saving = false
      }
    },

    // 关闭对话框
    handleClose() {
      this.$emit('update:visible', false)
    }
  }
}
</script>

<style scoped>
.config-container {
  max-height: 500px;
  overflow-y: auto;
}

.dialog-footer {
  text-align: right;
}

::v-deep .el-table .el-input__inner {
  border: none;
  padding: 0;
}

::v-deep .el-table .el-textarea__inner {
  border: none;
  padding: 5px 0;
  resize: none;
}

::v-deep .el-table .el-select {
  width: 100%;
}
</style>
