<template>
  <div>
    <el-dialog :title="title" :visible.sync="open" append-to-body width="90%">
      <div class="b-all p-10 def-br df-l">
        <div class="m-l-xs">
          设备编号：
          <el-input v-model="id" style="width: 230px;" size="mini" :disabled="true" />
        </div>
        <div class="m-l-lg">
          日期：
          <el-date-picker
            v-model="date"
            type="date"
            placeholder="选择日期"
            format="yyyy-MM-dd"
            value-format="yyyy-MM-dd"
            size="mini">
          </el-date-picker>
        </div>
        <div class="m-l-lg">
          年月日：
          <el-button-group>
            <el-button :type="type === 'week' ? 'primary' : 'default'" size="mini" @click="type = 'week'">周</el-button>
            <el-button :type="type === 'day' ? 'primary' : 'default'" size="mini" @click="type = 'day'">日</el-button>
          </el-button-group>
        </div>
        <div class="m-l-lg">
          <el-button type="primary" size="mini" @click="handleSearch">查询</el-button>
          <el-button v-hasPermi="['export:' + permiKey + ':historical:data']" type="success" size="mini" icon="el-icon-download" @click="handleExport">导出</el-button>
        </div>
      </div>

      <div v-if="loading" style="height: 76vh;" class="df-c">
        <i class="el-icon-loading" size="60"></i>
      </div>
      <el-row class="m-t" v-else :gutter="10" style="height: 76vh; overflow: auto;">
        <el-col :span="12" v-for="(item, idx) in list" :key="idx" v-if="item.config.isChart === '1' && item.history && item.history.length > 0">
        <!-- <el-col :span="12" v-for="(item, idx) in list" :key="idx" v-if="item.history && item.history.length > 0"> -->
          <div class="m-b b-all p-10 def-br">
            <!-- {{ item.config }} -->
            <Property :ref="'property-' + item.code" :item="item" :date="date" :date-type="type" />
          </div>
        </el-col>
      </el-row>
    </el-dialog>
  </div>
</template>
<script>
import { getDeviceHistory } from '@/api/business/device'
import LineChart from '../../dashboard/LineChart.vue'
import Property from './property.vue'

export default {
  name: "DeviceHistory",
  components: {
    LineChart,
    Property,
  },
  props: {
    title: {
      type: String,
      default: ''
    },
    permiKey: {
      type: String
    }
  },
  data() {
    return {
      open: false,
      loading: false,
      id: '',
      date: '',
      type: 'day',
      list: []
    }
  },
  watch: {
  },
  methods: {
    setNowDay () {
      this.date = new Date().toISOString().substring(0, 10)
    },
    init () {
      this.setNowDay()
    },
    handleShow(id) {
      this.id = id
      this.open = true
      this.handleSearch()
    },
    handleSearch () {
      this.loading = true
      this.list = []
      getDeviceHistory(this.id, {
        date: this.date,
        dateType: this.type
      }).then(response => {
        this.loading = false
        this.list = response.data
      })
    },
    handleExport () {
      // 导出设备历史数据
      this.download('/business/device_data/chart/history/export', {
        deviceId: this.id,
        date: this.date,
        dateType: this.type
      }, `设备历史数据_${this.id}_${this.date}.xlsx`)
    }
  },
  created() {
    this.init()
  }
}
</script>
