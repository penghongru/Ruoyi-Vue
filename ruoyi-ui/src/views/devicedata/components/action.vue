<template>
  <div>
    <div class="m-t t-c">
      <div>
        <el-link type="primary">
          查看历史数据
        </el-link>
      </div>
      <div>
        <el-link type="primary">
          查看更多
        </el-link>
      </div>
      <div v-if="isAfterSales">
        <el-link type="primary">
          申请售后服务
        </el-link>
      </div>
      <div>
        <el-link @click="clickGatewayInfo" type="primary">
          查看网卡信息
        </el-link>
      </div>
      <div>
        <el-link @click="clickDeviceInfo" type="primary">
          查看设备信息
        </el-link>
      </div>
    </div>

    <GatewayEdit ref="gatewayEdit" />
    <DeviceEdit ref="deviceEdit" />
  </div>
</template>
<script>
import GatewayEdit from '../../business/gateway/components/edit.vue'
import DeviceEdit from '../../business/device/components/edit.vue'

export default {
  name: "Action",
  components: {
    GatewayEdit,
    DeviceEdit
  },
  props: {
    obj: {
      type: Object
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