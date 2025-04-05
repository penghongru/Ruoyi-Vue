<template>
  <span>
    <span v-if="hardwareInfo.id" class="df-c f14">
      {{ hardwareInfo.name }} / {{ hardwareInfo.code }}
    </span>
    <span v-if="!hardwareInfo.id">
      <i class="el-icon-loading"></i>
      <span>
       ...
     </span>
    </span>
  </span>
</template>

<script>
import { getHardware } from '@/api/business/hardware'

export default {
  name: 'HardwareInfo',
  components: {
  },
  props: {
    hardwareId: {
      type: Number,
      default: 0
    }
  },
  data () {
    return {
      hardwareInfo: {}
    }
  },
  computed: {
  },
  watch: {
    'hardwareId': function () {
      this.getHardware()
    }
  },
  methods: {
    getHardware () {
      if (this.hardwareId === null) {
        this.$set(this, 'hardwareInfo', {
          id: -9,
          name: '未选择'
        })
      } else if (!window.hardwareInfoList['hardware-' + this.hardwareId]) {
        window.hardwareInfoList['hardware-' + this.hardwareId] = 'loading'
        getHardware(this.hardwareId).then((response) => {
          console.log(response)
          if (response.code === 200) {
            window.hardwareInfoList['hardware-' + this.hardwareId] = response.data
          } else {
            window.hardwareInfoList['hardware-' + this.hardwareId] = {
              id: this.hardwareId,
              name: '-'
            }
          }
          this.$set(this, 'hardwareInfo', window.hardwareInfoList['hardware-' + this.hardwareId])
        })
      } else if (window.hardwareInfoList['hardware-' + this.hardwareId] === 'loading') {
        setTimeout(() => {
          this.getHardware()
        }, Math.random() * 1000)
      } else {
        this.$set(this, 'hardwareInfo', window.hardwareInfoList['hardware-' + this.hardwareId])
      }
    }
  },
  mounted () {
    if (!window.hardwareInfoList) {
      window.hardwareInfoList = {}
    }
    window.hardwareInfoList['hardware-0'] = {
      id: '0',
      name: '硬件'
    }
    setTimeout(() => {
      this.getHardware()
    }, Math.random() * 1000)
  }
}
</script>
