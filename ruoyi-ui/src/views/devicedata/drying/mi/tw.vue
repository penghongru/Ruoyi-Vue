<template>
  <div>
    <el-row :gutter="10" class="t-c df-c">
      <el-col :span="6">
        <div>A组</div>
        <div class="b-black-1">
          {{ getHistoryValue(0) }}
          {{ getHistoryUnit(0) }}
        </div>
      </el-col>
      <el-col :span="6">
        <div>A1组</div>
        <div class="b-black-1">
          {{ getHistoryValue(1) }}
          {{ getHistoryUnit(1) }}
        </div>
      </el-col>
      <el-col :span="6">
        <div>工作压力</div>
        <div class="b-black-1">
          {{ getHistoryValue(2) }}
          {{ getHistoryUnit(2) }}
        </div>
      </el-col>
      <el-col :span="6">
        <div>B组</div>
        <div class="b-black-1">
          {{ getHistoryValue(3) }}
          {{ getHistoryUnit(3) }}
        </div>
      </el-col>
    </el-row>

    <div class="m-t b-all-das def-br p-15">
      <el-row>
        <el-col :span="5">
          进气温度
        </el-col>
        <el-col :span="4">
          <div class="t-c b-black-1" style="width: 90%;">
            {{ getHistoryValue(3) }}
          </div>
        </el-col>
        <el-col :span="3">
          {{ getHistoryUnit(3) }}
        </el-col>
        <el-col :span="5" v-if="device.isPressurePoint === 1">
          压力露点
        </el-col>
        <el-col :span="4" v-if="device.isPressurePoint === 1">
          <div class="t-c b-black-1" style="width: 90%;">
            {{ getHistoryValue(3) }}
          </div>
        </el-col>
        <el-col :span="3" v-if="device.isPressurePoint === 1">
          {{ getHistoryUnit(3) }}
        </el-col>
      </el-row>

      <el-row class="m-t">
        <el-col :span="5">
          冷媒高压
        </el-col>
        <el-col :span="4">
          <div class="t-c b-black-1" style="width: 90%;">
            {{ getHistoryValue(3) }}
          </div>
        </el-col>
        <el-col :span="3">
          {{ getHistoryUnit(3) }}
        </el-col>
        <el-col :span="5">
          瞬时流量
        </el-col>
        <el-col :span="4">
          <div class="t-c b-black-1" style="width: 90%;">
            {{ getHistoryValue(3) }}
          </div>
        </el-col>
        <el-col :span="3">
          {{ getHistoryUnit(3) }}
        </el-col>
      </el-row>

      <el-row class="m-t">
        <el-col :span="5">
          冷媒低压
        </el-col>
        <el-col :span="4">
          <div class="t-c b-black-1" style="width: 90%;">
            {{ getHistoryValue(3) }}
          </div>
        </el-col>
        <el-col :span="3">
          {{ getHistoryUnit(3) }}
        </el-col>
        <el-col :span="5">
          累计流量
        </el-col>
        <el-col :span="4">
          <div class="t-c b-black-1" style="width: 90%;">
            {{ getHistoryValue(3) }}
          </div>
        </el-col>
        <el-col :span="3">
          {{ getHistoryUnit(3) }}
        </el-col>
      </el-row>
    </div>

    <el-row :gutter="10" class="m-t">
      <el-col :span="13">
        <div>
          <div class="pull-right t-c b-black-1" style="width: 50px;">
            {{ getHistoryValue(3) }}
          </div>
          模芯更换时间
          <div class="m-t-xs">
            <el-progress :percentage="0" status="exception" :show-text="false"></el-progress>
          </div>
        </div>

        <div class="m-t">
          <div class="pull-right t-c b-black-1" style="width: 50px;">
            {{ getHistoryValue(3) }}
          </div>
          滤芯、油分更换时间
          <div class="m-t-xs">
            <el-progress :percentage="0" status="exception" :show-text="false"></el-progress>
          </div>
        </div>

        <div class="m-t">
          <div class="pull-right t-c b-black-1" style="width: 50px;">
            {{ getHistoryValue(3) }}
          </div>
          消音器更换时间
          <div class="m-t-xs">
            <el-progress :percentage="0" status="exception" :show-text="false"></el-progress>
          </div>
        </div>
      </el-col>
      <el-col :span="11">
        <el-row :gutter="0">
          <el-col :span="11" v-if="device.isPressureDiff === 1">
            <div class="p-r-xs">
              压差 bar
              <div class="m-t-xs t-c small-br b-success c-white">
                {{ getHistoryValue(3) }}
              </div>
            </div>
          </el-col>
          <el-col :span="11" v-if="device.isGasRegenerate === 1">
            <div class="p-l-xs">
              再生气耗
              <div class="m-t-xs t-c small-br b-black-1">
                {{ getHistoryValue(3) }}
              </div>
            </div>
          </el-col>
          <el-col :span="2" v-if="device.isGasRegenerate === 1">
            <div style="margin-top: 27px; margin-left: 3px;">
              {{ getHistoryUnit(3) }}
            </div>
          </el-col>
        </el-row>

        <div class="m-t small-br" style="overflow: hidden;">
          <el-row>
            <el-col :span="11">
              <div v-if="device.gatewayStatus === '运行'" class="t-c b-success p-10 c-white l-h-16 f14 df-c">
                自动<br />运行
              </div>
              <div v-if="device.gatewayStatus === '停止'" class="t-c b-error p-10 c-white l-h-16 f14 df-c" style="height: 52px;">
                {{ device.gatewayStatus }}
              </div>
              <div v-if="device.gatewayStatus === '故障'" class="t-c b-orange p-10 c-white l-h-16 f14 df-c" style="height: 52px;">
                {{ device.gatewayStatus }}
              </div>
              <div v-if="device.gatewayStatus === '离线'" class="t-c b-black-3 p-10 c-white l-h-16 f14 df-c" style="height: 52px;">
                {{ device.gatewayStatus }}
              </div>
            </el-col>
            <el-col :span="13">
              <div class="t-c b-black-1 p-10 f18" style="height: 52px; line-height: 32px;">
                {{ getHistoryValue(3) }}
              </div>
            </el-col>
          </el-row>
        </div>
      </el-col>
    </el-row>

    <div class="m-t">
      <el-button size="mini" type="info">设置</el-button>
      <el-button @click="confirmOpenClose" size="mini" :type="device.gatewayStatus === '离线' ? 'info' : 'primary'" class="pull-right">
        启/停
      </el-button>
    </div>
  </div>
</template>

<script>
export default {
  components: {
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
    }
  },
  watch: {
  },
  methods: {
    confirmOpenClose () {
      this.$emit('confirmOpenClose')
    },
    getHistoryValue (idx) {
      if (this.deviceObj.length > 0 && this.deviceObj[idx].history) {
        if (this.deviceObj[idx].history[0].value) {
          return parseFloat(this.deviceObj[idx].history[0].value).toFixed(2)
        }
        return this.deviceObj[idx].history[0].value
      }
      return '--'
    },
    getHistoryUnit (idx) {
      if (this.deviceObj.length > 0 && this.deviceObj[idx].history) {
        // console.log(this.deviceObj[idx].history[idx]);
        return this.deviceObj[idx].history[0].propertyUnit
      }
      return 'ㅤ'
    }
  }
}
</script>

<style>
</style>