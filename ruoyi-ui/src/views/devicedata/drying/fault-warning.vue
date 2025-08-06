<template>
  <div>
    <el-table v-loading="loading" :data="list">
      <el-table-column label="#" align="center" prop="id" width="80" />
      <!-- <el-table-column label="报警名称" align="center" prop="name" /> -->
      <!-- <el-table-column label="设备编号" align="center" prop="deviceId" /> -->
      <el-table-column label="设备名称" align="center" prop="deviceName" />
      <!-- <el-table-column label="报警编号" align="center" prop="alertNo" /> -->
      <!-- <el-table-column label="报警类型" align="center" prop="alertType" /> -->
      <el-table-column label="报警描述" align="center" prop="alertDesc" />
      <el-table-column label="报警等级" align="center" prop="alertLevel" />
      <el-table-column label="报警时间" align="center" prop="alertTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.alertTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>
<script>
import { listAlert } from "@/api/device/alert";

export default {
  name: "DryingInfo",
  components: {
  },
  props: {
    device: {
      type: Object
    },
    deviceObj: {
      type: Array
    }
  },
  data() {
    return {
      loading: false,
      list: []
    }
  },
  watch: {
    device () {
      this.refData()
    }
  },
  methods: {
    refData () {
      listAlert({ deviceId: this.device.id }).then(response => {
        this.list = response.rows
      })
    }
  },
  created() {
    this.refData()
  }
}
</script>