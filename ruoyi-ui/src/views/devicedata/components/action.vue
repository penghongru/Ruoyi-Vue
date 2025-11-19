<template>
  <div>
    <div class="m-t t-c">
      <div>
        <!-- view:compressor:historical:data -->
        <el-link v-hasPermi="['view:' + permiKey + ':historical:data']" @click="clickHistory" type="primary">
          查看历史数据
        </el-link>
      </div>
      <div>
        <el-link v-hasPermi="['view:' + permiKey + ':more']" @click="clickMore" type="primary">
          查看更多
        </el-link>
      </div>
      <div v-if="isAfterSales">
        <el-link v-hasPermi="['after:' + permiKey + ':sales']" type="primary">
          申请售后服务
        </el-link>
      </div>
      <div>
        <el-link v-hasPermi="['view:' + permiKey + ':gateway:info']" @click="clickGatewayInfo" type="primary">
          查看网卡信息
        </el-link>
      </div>
      <div>
        <el-link v-hasPermi="['view:' + permiKey + ':device:info']" @click="clickDeviceInfo" type="primary">
          查看设备信息
        </el-link>
      </div>
    </div>

    <History ref="history" :title="obj.name" :permi-key="permiKey" />
    <More ref="more" :permi-key="permiKey" :title="obj.name" :device-obj="deviceObj" />
    <GatewayEdit ref="gatewayEdit" />
    <DeviceEdit ref="deviceEdit" :has-permi-key="'view:' + permiKey + ':device:setting'" />
  </div>
</template>
<script>
import History from './history.vue'
import More from './more.vue'
import GatewayEdit from '../../business/gateway/components/edit.vue'
import DeviceEdit from '../../business/device/components/edit.vue'

export default {
  name: "Action",
  components: {
    History,
    More,
    GatewayEdit,
    DeviceEdit
  },
  props: {
    obj: {
      type: Object
    },
    permiKey: {
      type: String
    },
    deviceObj: {
      type: Array
    },
    isAfterSales: {
      type: Boolean,
      default: false
    }
  },
  data() {
    return {
    }
  },
  methods: {
    clickHistory () {
      this.$refs.history.handleShow(this.obj.id)
    },
    clickMore () {
      this.$refs.more.handleShow(this.obj.id, this.obj.productId)
    },
    clickGatewayInfo () {
      this.$refs.gatewayEdit.handleShow(this.obj.gatewayId)
    },
    clickDeviceInfo () {
      this.$refs.deviceEdit.handleShow(this.obj.id)
    }
  },
  created() {
  }
}
</script>
