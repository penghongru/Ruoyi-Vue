<template>
  <span>
    <span v-if="deviceInfo.id" class="df-c f14">
      {{ deviceInfo.name }} / {{ deviceInfo.code }}
    </span>
    <span v-if="!deviceInfo.id">
      <i class="el-icon-loading"></i>
      <span>
       ...
     </span>
    </span>
  </span>
</template>

<script>
import { getProduction_device } from "@/api/basic/production_device"

export default {
  name: 'DeviceInfo',
  components: {
  },
  props: {
    deviceId: {
      type: Number,
      default: 0
    }
  },
  data () {
    return {
      deviceInfo: {}
    }
  },
  computed: {
  },
  watch: {
    'deviceId': function () {
      this.getProduction_device()
    }
  },
  methods: {
    getProduction_device () {
      if (this.deviceId === null) {
        this.$set(this, 'deviceInfo', {
          id: -9,
          name: '未选择'
        })
      } else if (!window.deviceInfoList['production-device-' + this.deviceId]) {
        window.deviceInfoList['production-device-' + this.deviceId] = 'loading'
        getProduction_device(this.deviceId).then((response) => {
          console.log(response)
          if (response.code === 200) {
            window.deviceInfoList['production-device-' + this.deviceId] = response.data
          } else {
            window.deviceInfoList['production-device-' + this.deviceId] = {
              id: this.deviceId,
              name: '-'
            }
          }
          this.$set(this, 'deviceInfo', window.deviceInfoList['production-device-' + this.deviceId])
        })
      } else if (window.deviceInfoList['production-device-' + this.deviceId] === 'loading') {
        setTimeout(() => {
          this.getProduction_device()
        }, Math.random() * 1000)
      } else {
        this.$set(this, 'deviceInfo', window.deviceInfoList['production-device-' + this.deviceId])
      }
    }
  },
  mounted () {
    if (!window.deviceInfoList) {
      window.deviceInfoList = {}
    }
    window.deviceInfoList['device-0'] = {
      id: '0',
      name: '硬件'
    }
    setTimeout(() => {
      this.getProduction_device()
    }, Math.random() * 1000)
  }
}
</script>
