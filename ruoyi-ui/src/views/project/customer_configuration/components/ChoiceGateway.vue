<template>
  <el-select
    v-model="gatewayCode"
    filterable
    remote
    reserve-keyword
    placeholder="请输入网关编码搜索"
    :remote-method="remoteMethod"
    :loading="loading"
    clearable
    @change="handleChange"
    @clear="handleClear"
  >
    <el-option
      v-for="item in gatewayList"
      :key="item.code"
      :label="`${item.code} - ${item.name}`"
      :value="item.code"
    />
  </el-select>
</template>

<script>
import { listGateway } from '@/api/business/gateway'

export default {
  name: 'ChoiceGateway',
  props: {
    value: {
      type: String,
      default: ''
    },
    placeholder: {
      type: String,
      default: '请选择网关'
    }
  },
  data() {
    return {
      gatewayCode: this.value,
      gatewayList: [],
      loading: false
    }
  },
  watch: {
    value(val) {
      this.gatewayCode = val
      if (val) {
        this.loadGateway(val)
      }
    }
  },
  mounted() {
    // 如果有初始值,加载对应的网关信息
    if (this.value) {
      this.loadGateway(this.value)
    }
  },
  methods: {
    /**
     * 远程搜索方法
     */
    remoteMethod(query) {
      if (query !== '') {
        this.loading = true
        listGateway({ code: query, pageNum: 1, pageSize: 20 }).then(response => {
          this.gatewayList = response.rows || []
          this.loading = false
        }).catch(() => {
          this.loading = false
        })
      } else {
        this.gatewayList = []
      }
    },
    /**
     * 加载指定网关信息(用于回显)
     */
    loadGateway(code) {
      listGateway({ code: code, pageNum: 1, pageSize: 1 }).then(response => {
        if (response.rows && response.rows.length > 0) {
          this.gatewayList = response.rows
        }
      })
    },
    /**
     * 选择变更事件
     */
    handleChange(val) {
      this.$emit('input', val)
      this.$emit('change', val)
    },
    /**
     * 清空事件
     */
    handleClear() {
      this.gatewayList = []
      this.$emit('input', '')
      this.$emit('change', '')
    }
  }
}
</script>

<style scoped>
</style>

