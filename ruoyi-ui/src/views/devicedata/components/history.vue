<template>
  <div>
    <el-dialog :title="title" :visible.sync="open" append-to-body width="90%">
      <div class="b-all p-5 def-br">
        设备编号：
      </div>

      <div v-if="loading" style="height: 80vh;" class="df-c">
        <i class="el-icon-loading" size="60"></i>
      </div>
      <el-row class="m-t" v-else :gutter="10" style="height: 80vh; overflow: auto;">
        <el-col :span="12" v-for="(item, idx) in list" :key="idx" v-if="item.config.isChart === '1'">
          <div class="m-b">
            <div>
              {{ item.name }}
            </div>

            <LineChart :chart-data="{}" height="275px" />
          </div>
        </el-col>
      </el-row>
    </el-dialog>
  </div>
</template>
<script>
import { getDeviceHistory } from '@/api/business/device'
import LineChart from '../../dashboard/LineChart.vue'

export default {
  name: "DeviceHistory",
  components: {
    LineChart
  },
  props: {
    title: {
      type: String,
      default: ''
    }
  },
  data() {
    return {
      open: false,
      loading: false,
      list: []
    }
  },
  watch: {
  },
  methods: {
    handleShow(id) {
      this.open = true
      this.loading = true
      getDeviceHistory(id).then(response => {
        this.loading = false
        this.list = response.data
      })
    }
  },
  created() {
  }
}
</script>