<template>
  <span>
    <span v-if="salesInfo.id" class="df-c f14 p-l">
      {{ salesInfo.nickName }}
    </span>
    <span v-if="!salesInfo.id">
      <i class="el-icon-loading"></i>
      <span>
       ...
     </span>
    </span>
  </span>
</template>

<script>
import { getSales } from "@/api/business/sales";

export default {
  name: 'DeviceInfo',
  components: {
  },
  props: {
    salesId: {
      type: Number,
      default: 0
    }
  },
  data () {
    return {
      salesInfo: {}
    }
  },
  computed: {
  },
  watch: {
    'salesId': function () {
      this.getSales()
    }
  },
  methods: {
    getSales () {
      if (this.salesId === null) {
        this.$set(this, 'salesInfo', {
          id: -9,
          name: '未选择'
        })
      } else if (!window.salesInfoList['sales-' + this.salesId]) {
        window.salesInfoList['sales-' + this.salesId] = 'loading'
        getSales(this.salesId).then((response) => {
          console.log(response)
          if (response.code === 200) {
            window.salesInfoList['sales-' + this.salesId] = response.data
          } else {
            window.salesInfoList['sales-' + this.salesId] = {
              id: this.salesId,
              name: '-'
            }
          }
          this.$set(this, 'salesInfo', window.salesInfoList['sales-' + this.salesId])
        })
      } else if (window.salesInfoList['sales-' + this.salesId] === 'loading') {
        setTimeout(() => {
          this.getSales()
        }, Math.random() * 1000)
      } else {
        this.$set(this, 'salesInfo', window.salesInfoList['sales-' + this.salesId])
      }
    }
  },
  mounted () {
    if (!window.salesInfoList) {
      window.salesInfoList = {}
    }
    window.salesInfoList['sales-0'] = {
      id: '0',
      name: '未选择'
    }
    setTimeout(() => {
      this.getSales()
    }, Math.random() * 1000)
  }
}
</script>
