<template>
  <div>
    <el-row>
      <el-col :span="11">
        <div class="p-20">
          <img src="@/assets/images/compressor-p.png" class="w100" />
        </div>
      </el-col>
      <el-col :span="13">
        <div class="p-20">
          <div class="t-c">
            空压机参数
          </div>
          <div class="box-card-xs lh25">
            <el-row class="m-t">
              <el-col :span="5">
                供气压力
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  {{ getHistoryValue(0) }}
                </div>
              </el-col>
              <el-col :span="3">
                {{ getHistoryUnit(0) }}
              </el-col>
              <el-col :span="5">
                排气温度
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  {{ getHistoryValue(1) }}
                </div>
              </el-col>
              <el-col :span="3">
                {{ getHistoryUnit(1) }}
              </el-col>
            </el-row>

            <el-row class="m-t">
              <el-col :span="5">
                运行时间
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  {{ getHistoryValue(2) }}
                </div>
              </el-col>
              <el-col :span="3">
                {{ getHistoryUnit(2) }}
              </el-col>
              <el-col :span="5">
                加载时间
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
                主机电流
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  {{ getHistoryValue(4) }}
                </div>
              </el-col>
              <el-col :span="3">
                {{ getHistoryUnit(4) }}
              </el-col>
              <el-col :span="5">
                主机电压
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  {{ getHistoryValue(5) }}
                </div>
              </el-col>
              <el-col :span="3">
                {{ getHistoryUnit(5) }}
              </el-col>
            </el-row>

            <el-row class="m-t">
              <el-col :span="5">
                油分使用时间
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  {{ getHistoryValue(6) }}
                </div>
              </el-col>
              <el-col :span="3">
                {{ getHistoryUnit(6) }}
              </el-col>
              <el-col :span="5">
                运行状态
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  {{ getHistoryValue(7) }}
                </div>
              </el-col>
              <el-col :span="3">
                {{ getHistoryUnit(7) }}
              </el-col>
            </el-row>

            <el-row class="m-t m-b">
              <el-col :span="5">
                启动/停止
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  {{ getHistoryValue(8) }}
                </div>
              </el-col>
              <el-col :span="3">
                {{ getHistoryUnit(8) }}
              </el-col>
              <el-col :span="5">
                加/卸载
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  {{ getHistoryValue(9) }}
                </div>
              </el-col>
              <el-col :span="3">
                {{ getHistoryUnit(9) }}
              </el-col>
            </el-row>
          </div>


          <div class="t-c m-t-lg">
            空压机参数
          </div>
          <div class="box-card-xs lh25">
            <el-row class="m-t">
              <el-col :span="5">
                A相电压
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  {{ getHistoryValue(10) }}
                </div>
              </el-col>
              <el-col :span="3">
                {{ getHistoryUnit(10) }}
              </el-col>
              <el-col :span="5">
                A相电流
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  {{ getHistoryValue(11) }}
                </div>
              </el-col>
              <el-col :span="3">
                {{ getHistoryUnit(11) }}
              </el-col>
            </el-row>
            <el-row class="m-t m-b">
              <el-col :span="5">
                总有功功率
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  {{ getHistoryValue(12) }}
                </div>
              </el-col>
              <el-col :span="3">
                {{ getHistoryUnit(12) }}
              </el-col>
              <el-col :span="5">
                总有功电能
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  {{ getHistoryValue(13) }}
                </div>
              </el-col>
              <el-col :span="3">
                {{ getHistoryUnit(13) }}
              </el-col>
            </el-row>
          </div>
        </div>
      </el-col>
    </el-row>
  </div>
</template>
<script>
export default {
  name: "CompressorInfo",
  props: {
    deviceObj: {
      type: Array
    }
  },
  data() {
    return {
    }
  },
  methods: {
    getHistoryValue (idx) {
      if (this.deviceObj.length > 0 && this.deviceObj[this.deviceObj.length - 1].history) {
        return this.deviceObj[this.deviceObj.length - 1].history[idx]
      }
      return '--'
    },
    getHistoryUnit (idx) {
      if (this.deviceObj.length > 0 && this.deviceObj[this.deviceObj.length - 1].history) {
        return this.deviceObj[this.deviceObj.length - 1].history[idx]
      }
      return 'ㅤ'
    }
  },
  created() {
  }
}
</script>