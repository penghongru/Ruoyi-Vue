<template>
  <div>
    <el-row :gutter="10">
      <el-col :span="6" v-for="(item, idx) in list" :key="'s-' + idx">
        <div class="box-card-xs m-b p-0 pos-r">
          <div class="f16 b-blue c-white p-l p-t-xs p-b-xs l-h-34">{{ item.name }}</div>
          <div class="df-c h-80">
            <div class="f25">
              {{ item.serialNumber }}
            </div>
            <div class="f14 m-l-xs p-t-xs" v-if="item.unit">
              {{ item.unit }}
            </div>
          </div>
          <div class="pos-a" style="right: 20px; bottom: 10px;">
            <el-link type="primary" class="f12">
              查看详情
            </el-link>
          </div>
        </div>
      </el-col>
    </el-row>
  </div>
</template>
<script>
import { getDeviceHistory } from '@/api/business/device'

export default {
  name: "CompressorInfo",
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
      list: []
    }
  },
  watch: {
    'device': function () {
      this.getDeviceHistory()
    }
  },
  methods: {
    getDeviceHistory() {
      getDeviceHistory(this.device.id).then(response => {
        this.list = response.data
      })
    }
  },
  created() {
    this.getDeviceHistory()
  }
}
</script>