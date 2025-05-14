<template>
  <div class="f12 m-t lh25">
    <el-row :gutter="10" v-for="(item, idx) in list" :key="'s-' + idx" v-if="item.history">
      <el-col :span="10">
        <div>
          {{ item.name }}
        </div>
      </el-col>
      <el-col :span="14" class="d-f">
        <div class="f14">
          {{ item.history ? parseFloat(item.history[0].value).toFixed(3) : '-' }}
        </div>
        <div class="f10 m-l-xxs" v-if="item.unit">
          {{ item.unit }}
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