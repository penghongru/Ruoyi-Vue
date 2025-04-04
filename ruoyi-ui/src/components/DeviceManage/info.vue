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
import { getDevice } from '@/api/business/device'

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
      this.getDevice()
    }
  },
  methods: {
    getDevice () {
      if (this.deviceId === null) {
        this.$set(this, 'deviceInfo', {
          id: -9,
          name: '未选择'
        })
      } else if (!window.deviceInfoList['device-' + this.deviceId]) {
        window.deviceInfoList['device-' + this.deviceId] = 'loading'
        getDevice(this.deviceId).then((response) => {
          console.log(response)
          if (response.code === 200) {
            window.deviceInfoList['device-' + this.deviceId] = response.data
          } else {
            window.deviceInfoList['device-' + this.deviceId] = {
              id: this.deviceId,
              name: '-'
            }
          }
          this.$set(this, 'deviceInfo', window.deviceInfoList['device-' + this.deviceId])
        })
      } else if (window.deviceInfoList['device-' + this.deviceId] === 'loading') {
        setTimeout(() => {
          this.getDevice()
        }, Math.random() * 1000)
      } else {
        this.$set(this, 'deviceInfo', window.deviceInfoList['device-' + this.deviceId])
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
      this.getDevice()
    }, Math.random() * 1000)
  }
}
</script>
