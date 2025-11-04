<template>
  <div>
    <!-- {{  product }} -->
    <el-row :gutter="10">
      <el-col :span="6" v-for="(item, idx) in deviceObj" :key="'s-' + idx" v-if="isShow(item.code)">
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
            <el-link @click="handleClick(item)" type="primary" class="f12">
              查看详情
            </el-link>
          </div>
        </div>
      </el-col>
    </el-row>

    <DeviceHistory ref="deviceHistory" />
  </div>
</template>
<script>
import { getProduct } from "@/api/business/product";
import DeviceHistory from './dialog.vue'

export default {
  name: "CompressorInfo",
  components: {
    DeviceHistory
  },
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
      product: {}
    }
  },
  watch: {
    'device': function () {
      this.getProduct()
    }
    // 完全移除历史数据请求，使用父组件传递的实时数据
  },
  methods: {
    handleClick (item) {
      this.$refs.deviceHistory.handleShow(item.name, item.history[0].deviceId, item.history[0].propertyId)
    },
    getDisplayValue(item) {
      try {
        if (item && item.history && item.history.length > 0 && item.history[0] && item.history[0].value !== undefined) {
          const value = item.history[0].value;
          if (value !== null && value !== '' && !isNaN(value)) {
            // 保留3位小数，然后去除尾部的零
            const fixedValue = parseFloat(value).toFixed(3);
            // 使用parseFloat去除尾部的零，然后转回字符串
            return parseFloat(fixedValue).toString();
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
      if (this.device && this.device.productId) {
        getProduct(this.device.productId).then(response => {
          this.product = response.data
        })
      }
    }
  },
  created() {
    // 组件创建时获取产品信息
    this.getProduct()
  }
}
</script>
