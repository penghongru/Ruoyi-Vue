<template>
  <div>
    <el-dialog :title="title" :visible.sync="open" append-to-body width="90%">
      <div class="b-all p-10 def-br">
        <div>
          <el-button-group>
            <el-button :type="setting === 'run' ? 'primary' : 'default'" size="mini" @click="setting = 'run'">运行参数</el-button>
            <el-button :type="setting === 'setting' ? 'primary' : 'default'" size="mini" @click="setting = 'setting'">设置参数</el-button>
          </el-button-group>
        </div>
        <div class="df-sb m-t">
          <div class="df-l">
            <div>
              <el-button :type="setting === 'run' ? 'primary' : 'default'" size="mini" @click="setting = 'run'">排水开关</el-button>
            </div>
            <div class="m-l">
              <el-button :type="setting === 'run' ? 'primary' : 'default'" size="mini" @click="setting = 'run'">加热开关</el-button>
            </div>
            <div class="m-l">
              <el-button :type="setting === 'run' ? 'primary' : 'default'" size="mini" @click="setting = 'run'">启停开关</el-button>
            </div>
            <div class="m-l">
              <el-button-group>
                <el-button :type="setting === 'run' ? 'primary' : 'default'" size="mini" @click="setting = 'run'">485开</el-button>
                <el-button :type="setting === 'setting' ? 'primary' : 'default'" size="mini" @click="setting = 'setting'">485关</el-button>
              </el-button-group>
            </div>
          </div>
          <div class="df-l t-r">
            <el-button-group>
              <el-button :type="setting === 'run' ? 'primary' : 'default'" size="mini" @click="setting = 'run'">自动模式</el-button>
              <el-button :type="setting === 'setting' ? 'primary' : 'default'" size="mini" @click="setting = 'setting'">允许有线远程</el-button>
              <el-button :type="setting === 'setting' ? 'primary' : 'default'" size="mini" @click="setting = 'setting'">允许无线远程</el-button>
              <el-button :type="setting === 'setting' ? 'primary' : 'default'" size="mini" @click="setting = 'setting'">允许PC远程</el-button>
            </el-button-group>
            <el-button :type="setting === 'run' ? 'primary' : 'default'" size="mini" @click="setting = 'run'" class="m-l-xs">确认下发</el-button>
          </div>
        </div>
      </div>

      <div v-if="loading" style="height: 76vh;" class="df-c">
        <i class="el-icon-loading" size="60"></i>
      </div>
      <div class="m-t" v-else :gutter="10" style="height: 76vh; overflow: auto;">
        {{ list }}
      </div>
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
    }
  },
  data() {
    return {
      open: false,
      loading: false,
      setting: 'run',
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
      getDeviceHistory(this.id).then(response => {
        this.loading = false
        this.list = []
        for (var idx in response.data) {
          if (response.data[idx].isSetter === 1) {
            this.list.push(response.data[idx])
          }
        }
      })
    }
  },
  created() {
    this.init()
  }
}
</script>