<template>
  <span>
    <span v-if="gatewayInfo.id" class="df-c f14">
      {{ gatewayInfo.name }} / {{ gatewayInfo.code }}
    </span>
    <span v-if="!gatewayInfo.id">
      <i class="el-icon-loading"></i>
      <span>
       ...
     </span>
    </span>
  </span>
</template>

<script>
import { getGateway } from '@/api/business/gateway'

export default {
  name: 'GatewayInfo',
  components: {
  },
  props: {
    gatewayId: {
      type: [Number, String],
      default: 0
    }
  },
  data () {
    return {
      gatewayInfo: {}
    }
  },
  computed: {
  },
  watch: {
    'gatewayId': function () {
      this.getGateway()
    }
  },
  methods: {
    getGateway () {
      if (this.gatewayId === null) {
        this.$set(this, 'gatewayInfo', {
          id: -9,
          name: '未选择'
        })
      } else if (!window.gatewayInfoList['gateway-' + this.gatewayId]) {
        window.gatewayInfoList['gateway-' + this.gatewayId] = 'loading'
        getGateway(this.gatewayId).then((response) => {
          console.log(response)
          if (response.code === 200) {
            window.gatewayInfoList['gateway-' + this.gatewayId] = response.data
          } else {
            window.gatewayInfoList['gateway-' + this.gatewayId] = {
              id: this.gatewayId,
              name: '-'
            }
          }
          this.$set(this, 'gatewayInfo', window.gatewayInfoList['gateway-' + this.gatewayId])
        })
      } else if (window.gatewayInfoList['gateway-' + this.gatewayId] === 'loading') {
        setTimeout(() => {
          this.getGateway()
        }, Math.random() * 1000)
      } else {
        this.$set(this, 'gatewayInfo', window.gatewayInfoList['gateway-' + this.gatewayId])
      }
    }
  },
  mounted () {
    if (!window.gatewayInfoList) {
      window.gatewayInfoList = {}
    }
    window.gatewayInfoList['gateway-0'] = {
      id: '0',
      name: '网关'
    }
    setTimeout(() => {
      this.getGateway()
    }, Math.random() * 1000)
  }
}
</script>
