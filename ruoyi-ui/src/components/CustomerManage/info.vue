<template>
  <span>
    <span v-if="customerInfo.id" class="df-c f14">
      {{ customerInfo.name }} 
    </span>
    <span v-if="!customerInfo.id">
      <i class="el-icon-loading"></i>
      <span>
       ...
     </span>
    </span>
  </span>
</template>

<script>
import { getEnd_customer } from "@/api/business/end_customer";

export default {
  name: 'DeviceInfo',
  components: {
  },
  props: {
    customerId: {
      type: [Number, String],
      default: 0
    }
  },
  data () {
    return {
      customerInfo: {}
    }
  },
  computed: {
  },
  watch: {
    'customerId': function () {
      this.getEnd_customer()
    }
  },
  methods: {
    getEnd_customer () {
      if (this.customerId === null) {
        this.$set(this, 'customerInfo', {
          id: -9,
          name: '未选择'
        })
      } else if (!window.customerInfoList['customer-' + this.customerId]) {
        window.customerInfoList['customer-' + this.customerId] = 'loading'
        getEnd_customer(this.customerId).then((response) => {
          console.log(response)
          if (response.code === 200) {
            if (response.data) {
              window.customerInfoList['customer-' + this.customerId] = response.data
            } else {
              window.customerInfoList['customer-' + this.customerId] = {
                id: this.customerId,
                name: '-'
              }
            }
          } else {
            window.customerInfoList['customer-' + this.customerId] = {
              id: this.customerId,
              name: '-'
            }
          }
          this.$set(this, 'customerInfo', window.customerInfoList['customer-' + this.customerId])
        })
      } else if (window.customerInfoList['customer-' + this.customerId] === 'loading') {
        setTimeout(() => {
          this.getEnd_customer()
        }, Math.random() * 1000)
      } else {
        this.$set(this, 'customerInfo', window.customerInfoList['customer-' + this.customerId])
      }
    }
  },
  mounted () {
    if (!window.customerInfoList) {
      window.customerInfoList = {}
    }
    window.customerInfoList['customer-0'] = {
      id: '0',
      name: '未选择'
    }
    setTimeout(() => {
      this.getEnd_customer()
    }, Math.random() * 1000)
  }
}
</script>
