<template>
  <div>
    <el-row :gutter="10" class="t-c df-c">
      <el-col :span="6">
        <div>
          A组
          {{ getUnit('A001003') }}
        </div>
        <div class="b-black-1">
          {{ getValueZero('A001003') }}
        </div>
      </el-col>
      <el-col :span="6">
        <div>
          A1组
          {{ getUnit('A001004') }}
        </div>
        <div class="b-black-1">
          {{ getValueZero('A001004') }}
        </div>
      </el-col>
      <el-col :span="6">
        <div>
          进气
          {{ getUnit('A001010') }}
        </div>
        <div class="b-black-1">
          {{ getValueZero('A001010') }}
        </div>
      </el-col>
      <el-col :span="6">
        <div>
          B组
          {{ getUnit('A001005') }}
        </div>
        <div class="b-black-1">
          {{ getValueZero('A001005') }}
        </div>
      </el-col>
      <el-col :span="6">
        <div>
          B1组
          {{ getUnit('A001006') }}
        </div>
        <div class="b-black-1">
          {{ getValueZero('A001006') }}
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
            {{ getValue('A001007') }}
          </div>
        </el-col>
        <el-col :span="3">
          {{ getUnit('A001007') }}
        </el-col>
        <el-col :span="5" v-if="device.isPressurePoint === '1'">
          压力露点
        </el-col>
        <el-col :span="4" v-if="device.isPressurePoint === '1'">
          <div class="t-c b-black-1" style="width: 90%;">
            {{ getValue('A001008') }}
          </div>
        </el-col>
        <el-col :span="3" v-if="device.isPressurePoint === '1'">
          {{ getUnit('A001008') }}
        </el-col>
      </el-row>

      <el-row class="m-t">
        <el-col :span="5">
          冷媒高压
        </el-col>
        <el-col :span="4">
          <div class="t-c b-black-1" style="width: 90%;">
            {{ getValue('A001049') }}
          </div>
        </el-col>
        <el-col :span="3">
          {{ getUnit('A001049') }}
        </el-col>
        <el-col :span="5">
          瞬时流量
        </el-col>
        <el-col :span="4">
          <div class="t-c b-black-1" style="width: 90%;">
            {{ getValue('A001009') }}
          </div>
        </el-col>
        <el-col :span="3">
          {{ getUnit('A001009') }}
        </el-col>
      </el-row>

      <el-row class="m-t">
        <el-col :span="5">
          冷媒低压
        </el-col>
        <el-col :span="4">
          <div class="t-c b-black-1" style="width: 90%;">
            {{ getValue('A001050') }}
          </div>
        </el-col>
        <el-col :span="3">
          {{ getUnit('A001050') }}
        </el-col>
        <el-col :span="5">
          累计流量
        </el-col>
        <el-col :span="4">
          <div class="t-c b-black-1" style="width: 90%;">
            {{ getValue('A001075') }}
          </div>
        </el-col>
        <el-col :span="3">
          {{ getUnit('A001075') }}
        </el-col>
      </el-row>
    </div>

    <el-row :gutter="10" class="m-t">
      <el-col :span="13">
        <div>
          <div class="pull-right t-c b-black-1" style="width: 50px;">
            {{ getValue('A001042') }}
          </div>
          {{ getName('A001042') }}
          <div class="m-t-xs">
            <el-progress :percentage="getValuePercentage('A001042')" status="exception" :show-text="false"></el-progress>
          </div>
        </div>

        <div class="m-t">
          <div class="pull-right t-c b-black-1" style="width: 50px;">
            {{ getValue('A001043') }}
          </div>
          {{ getName('A001043') }}
          <div class="m-t-xs">
            <el-progress :percentage="getValuePercentage('A001043')" status="exception" :show-text="false"></el-progress>
          </div>
        </div>

        <div class="m-t">
          <div class="pull-right t-c b-black-1" style="width: 50px;">
            {{ getValue('A001044') }}
          </div>
          {{ getName('A001044') }}
          <div class="m-t-xs">
            <el-progress :percentage="getValuePercentage('A001044')" status="exception" :show-text="false"></el-progress>
          </div>
        </div>
      </el-col>
      <el-col :span="11">
        <el-row :gutter="0">
          <el-col :span="11" v-if="device.isPressureDiff === '1'">
            <div class="p-r-xs">
              {{ getName('A001085') }}
              {{ getUnit('A001085') }}
              <div class="m-t-xs t-c small-br b-success c-white">
                {{ getValue('A001085') }}
              </div>
            </div>
          </el-col>
          <el-col :span="11" v-if="device.isGasRegenerate === '1'">
            <div class="p-l-xs">
              再生气耗
              <div class="m-t-xs t-c small-br b-black-1">
                {{ getValue('A001086') }}
              </div>
            </div>
          </el-col>
          <el-col :span="2" v-if="device.isGasRegenerate === '1'">
            <div style="margin-top: 27px; margin-left: 3px;">
              {{ getUnit('A001086') }}
            </div>
          </el-col>
        </el-row>

        <div class="m-t small-br" style="overflow: hidden;">
          <el-row>
            <el-col :span="11">
              <div v-if="device.gatewayStatus === '运行'" class="t-c b-success p-10 c-white l-h-16 f14 df-c">
                <div v-if="getValue('A001012') === 1">
                  自动<br />运行
                </div>
                <div v-else style="color: red;">
                  --
                </div>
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
                {{ getValue('A001011') }}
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
    },
    obj: {
      type: Object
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
    getName (key) {
      for (let i = 0; i < this.deviceObj.length; i++) {
        if (this.deviceObj[i].code.indexOf(key) !== -1) {
          if (this.deviceObj[i].history && this.deviceObj[i].history.length > 0) {
            return this.deviceObj[i].name
          }
        }
      }
      return '--'
    },
    getValuePercentage (key) {
      for (let i = 0; i < this.deviceObj.length; i++) {
        if (this.deviceObj[i].code.indexOf(key) !== -1) {
          if (this.deviceObj[i].history && this.deviceObj[i].history.length > 0) {
            var ret = parseFloat(parseFloat(this.deviceObj[i].history[0].value).toFixed(2))
            if (ret) {
              return ret / 10000
            }
          }
        }
      }
      return 0
    },
    getValueZero (key) {
      for (let i = 0; i < this.deviceObj.length; i++) {
        if (this.deviceObj[i].code.indexOf(key) !== -1) {
          if (this.deviceObj[i].history && this.deviceObj[i].history.length > 0) {
            var ret = parseFloat(parseFloat(this.deviceObj[i].history[0].value).toFixed(2))
            if (ret) {
              return ret
            }
          }
        }
      }
      return '0'
    },
    getValue (key) {
      for (let i = 0; i < this.deviceObj.length; i++) {
        if (this.deviceObj[i].code.indexOf(key) !== -1) {
          if (this.deviceObj[i].history && this.deviceObj[i].history.length > 0) {
            var ret = parseFloat(parseFloat(this.deviceObj[i].history[0].value).toFixed(2))
            if (ret) {
              if (key === 'A001011') {
                this.obj[key] = ret
              }
              return ret
            }
          }
        }
      }
      return '--'
    },
    getUnit (key) {
      for (let i = 0; i < this.deviceObj.length; i++) {
        if (this.deviceObj[i].code.indexOf(key) !== -1) {
          if (this.deviceObj[i].history && this.deviceObj[i].history.length > 0) {
            return this.deviceObj[i].history[0].propertyUnit
          }
        }
      }
      return 'ㅤ'
    }
  }
}
</script>

<style>
</style>