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
                  {{ getValue('K00101') }}
                </div>
              </el-col>
              <el-col :span="3">
                {{ getUnit('K00101') }}
              </el-col>
              <el-col :span="5">
                排气温度
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  {{ getValue('K001021') }}
                </div>
              </el-col>
              <el-col :span="3">
                {{ getUnit('K001021') }}
              </el-col>
            </el-row>

            <el-row class="m-t">
              <el-col :span="5">
                运行时间
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  {{ getValue('K00103') }}
                </div>
              </el-col>
              <el-col :span="3">
                {{ getUnit('K00103') }}
              </el-col>
              <el-col :span="5">
                加载时间
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  {{ getValue('K00104') }}
                </div>
              </el-col>
              <el-col :span="3">
                {{ getUnit('K00104') }}
              </el-col>
            </el-row>

            <el-row class="m-t">
              <el-col :span="5">
                主机电流
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  {{ getValue('K00105') }}
                </div>
              </el-col>
              <el-col :span="3">
                {{ getUnit('K00105') }}
              </el-col>
              <el-col :span="5">
                主机电压
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  {{ getValue('K00116') }}
                </div>
              </el-col>
              <el-col :span="3">
                {{ getUnit('K00116') }}
              </el-col>
            </el-row>

            <el-row class="m-t">
              <el-col :span="5">
                油分使用时间
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  {{ getValue('K00113') }}
                </div>
              </el-col>
              <el-col :span="3">
                {{ getUnit('K00113') }}
              </el-col>
              <el-col :span="5">
                运行状态
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  {{ getValue('K00108') }}
                </div>
              </el-col>
              <el-col :span="3">
                {{ getUnit('K00108') }}
              </el-col>
            </el-row>

            <el-row class="m-t m-b">
              <el-col :span="5">
                启动/停止
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  {{ getValue('K00702') }}
                </div>
              </el-col>
              <el-col :span="3">
                {{ getUnit('K00702') }}
              </el-col>
              <el-col :span="5">
                加/卸载
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  {{ getValue('K00701') }}
                </div>
              </el-col>
              <el-col :span="3">
                {{ getUnit('K00701') }}
              </el-col>
            </el-row>
          </div>


          <div class="t-c m-t-lg">
            智能电表参数
          </div>
          <div class="box-card-xs lh25">
            <el-row class="m-t">
              <el-col :span="5">
                A相电压
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  {{ getValue('D00001') }}
                </div>
              </el-col>
              <el-col :span="3">
                {{ getUnit('D00001') }}
              </el-col>
              <el-col :span="5">
                A相电流
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  {{ getValue('D00004') }}
                </div>
              </el-col>
              <el-col :span="3">
                {{ getUnit('D00004') }}
              </el-col>
            </el-row>
            <el-row class="m-t m-b">
              <el-col :span="5">
                总有功功率
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  {{ getValue('D00007') }}
                </div>
              </el-col>
              <el-col :span="3">
                {{ getUnit('D00007') }}
              </el-col>
              <el-col :span="5">
                总有功电能
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  {{ getValue('D00010') }}
                </div>
              </el-col>
              <el-col :span="3">
                {{ getUnit('D00010') }}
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
  watch: {
    deviceObj: {
      handler: function (newVal, oldVal) {
        // 当deviceObj发生变化时，强制更新组件
        if (newVal && newVal.length > 0) {
          this.$forceUpdate()
        }
      },
      deep: true, // 深度监听数组变化
      immediate: false // 不立即执行
    }
  },
  methods: {
    getName (key) {
      try {
        for (let i = 0; i < this.deviceObj.length; i++) {
          if (this.deviceObj[i] && this.deviceObj[i].code && this.deviceObj[i].code.indexOf(key) !== -1) {
            return this.deviceObj[i].name || '--'
          }
        }
      } catch (error) {
        console.warn('Error getting name for key:', key, error);
      }
      return '--'
    },
    getValue (key) {
      try {
        for (let i = 0; i < this.deviceObj.length; i++) {
          if (this.deviceObj[i] && this.deviceObj[i].code && this.deviceObj[i].code.indexOf(key) !== -1) {
            if (this.deviceObj[i].history && this.deviceObj[i].history.length > 0 && this.deviceObj[i].history[0] && this.deviceObj[i].history[0].value !== undefined) {
              const value = this.deviceObj[i].history[0].value;
              if (value !== null && value !== '' && !isNaN(value)) {
                return parseFloat(parseFloat(value).toFixed(2))
              }
            }
          }
        }
      } catch (error) {
        console.warn('Error getting value for key:', key, error);
      }
      return '--'
    },
    getUnit (key) {
      try {
        for (let i = 0; i < this.deviceObj.length; i++) {
          if (this.deviceObj[i] && this.deviceObj[i].code && this.deviceObj[i].code.indexOf(key) !== -1) {
            if (this.deviceObj[i].history && this.deviceObj[i].history.length > 0 && this.deviceObj[i].history[0]) {
              return this.deviceObj[i].history[0].propertyUnit || this.deviceObj[i].unit || 'ㅤ'
            }
            // 如果没有history数据，尝试从属性本身获取单位
            if (this.deviceObj[i].unit) {
              return this.deviceObj[i].unit
            }
          }
        }
      } catch (error) {
        console.warn('Error getting unit for key:', key, error);
      }
      return 'ㅤ'
    },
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
