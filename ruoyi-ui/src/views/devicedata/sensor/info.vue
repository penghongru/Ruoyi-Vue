<template>
  <div>
    <!-- {{  product }} -->
    <el-row :gutter="10">
      <el-col :span="6" v-for="(item, idx) in list" :key="'s-' + idx" v-if="isShow(item.code)">
        <div class="box-card-xs m-b p-0 pos-r">
          <div class="f16 b-blue c-white p-l p-t-xs p-b-xs l-h-34">{{ item.name }}</div>
          <div class="df-c h-90 p-b-xs">
            <div class="f25">
              {{ getDisplayValue(item) }}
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
import { getProduct } from "@/api/business/product";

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
      product: {},
      list: []
    }
  },
  watch: {
    'device': function () {
      this.getProduct()
      this.getDeviceHistory()
    },
    deviceObj: {
      handler: function (newVal, oldVal) {
        // 当deviceObj发生变化时，更新设备历史数据
        if (newVal && newVal.length > 0) {
          this.getDeviceHistory()
        }
      },
      deep: true, // 深度监听数组变化
      immediate: false // 不立即执行，避免重复调用
    }
  },
  methods: {
    getDisplayValue(item) {
      try {
        if (item && item.history && item.history.length > 0 && item.history[0] && item.history[0].value !== undefined) {
          const value = item.history[0].value;
          if (value !== null && value !== '' && !isNaN(value)) {
            return parseFloat(value).toFixed(3);
          }
        }
      } catch (error) {
        console.warn('Error getting display value:', error);
      }
      return '-';
    },
    isShow (code) {
      // properties
      for (var idx in this.product.properties) {
        if (this.product.properties[idx].code === code) {
          return this.product.properties[idx].isShow
        }
      }
      return false
    },
    getProduct () {
      if (this.device.productId) {
        getProduct(this.device.productId).then(response => {
          this.product = response.data
        })
      }
    },
    getDeviceHistory() {
      getDeviceHistory(this.device.id).then(response => {
        this.list = response.data
      })
    }
  },
  created() {
    this.getProduct()
    this.getDeviceHistory()
  }
}
</script>
