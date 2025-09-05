<template>
  <el-dialog
    title="审批配置调试"
    :visible.sync="visible"
    width="600px"
    append-to-body
  >
    <div>
      <h3>调试信息</h3>
      <el-button @click="testApis" type="primary">测试API接口</el-button>
      
      <div style="margin-top: 20px;">
        <h4>配置列表API响应:</h4>
        <pre>{{ configResponse }}</pre>
      </div>
      
      <div style="margin-top: 20px;">
        <h4>审批配置API响应:</h4>
        <pre>{{ approvalResponse }}</pre>
      </div>
      
      <div style="margin-top: 20px;">
        <h4>处理后的数据:</h4>
        <p>配置列表数量: {{ configList.length }}</p>
        <p>审批选项数量: {{ approvalOptions.length }}</p>
        <pre>{{ { configList, approvalOptions } }}</pre>
      </div>
    </div>
    
    <div slot="footer">
      <el-button @click="$emit('update:visible', false)">关闭</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { getCurrentTenantConfigs } from '@/api/basic/moduleApprovalConfig'
import { listTenantApproval } from '@/api/basic/tenantApproval'

export default {
  name: 'ModuleApprovalConfigDebug',
  props: {
    visible: {
      type: Boolean,
      default: false
    }
  },
  data() {
    return {
      configResponse: null,
      approvalResponse: null,
      configList: [],
      approvalOptions: []
    }
  },
  methods: {
    async testApis() {
      try {
        console.log('开始测试API...')
        
        // 测试配置列表API
        const configRes = await getCurrentTenantConfigs()
        this.configResponse = configRes
        this.configList = configRes.data || []
        console.log('配置列表API响应:', configRes)
        
        // 测试审批配置API
        const approvalRes = await listTenantApproval({ status: '0' })
        this.approvalResponse = approvalRes
        this.approvalOptions = approvalRes.rows || approvalRes.data || []
        console.log('审批配置API响应:', approvalRes)
        
        this.$message.success('API测试完成，请查看控制台和页面显示的信息')
        
      } catch (error) {
        console.error('API测试失败:', error)
        this.$message.error('API测试失败: ' + error.message)
      }
    }
  }
}
</script>

<style scoped>
pre {
  background: #f5f5f5;
  padding: 10px;
  border-radius: 4px;
  max-height: 200px;
  overflow-y: auto;
  font-size: 12px;
}
</style>
