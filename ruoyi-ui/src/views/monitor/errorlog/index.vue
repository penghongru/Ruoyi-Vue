<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" label-width="68px">
      <el-form-item label="日志路径" prop="ipaddr">
        <el-input
          style="width: 20vw"
          v-model="queryParams.logPath"
          placeholder="请输入日志路径"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
      </el-form-item>
    </el-form>
    <el-card>
      <pre v-html="logContent"/>
    </el-card>
  </div>
</template>
<script>
import {getContent} from "@/api/monitor/errorlog";

export default {
  data() {
    return {
      queryParams: {
        logPath: '/www/wwwroot/workspace/service/logs/sys-error.log',
      },
      logContent: '',
    }
  },
  methods: {
    /** 搜索按钮操作 */
    handleQuery() {
      getContent(this.queryParams.logPath).then(res => {
        this.logContent = res.msg;
      })
    },
  }
}

</script>


<style scoped lang="scss">

</style>
