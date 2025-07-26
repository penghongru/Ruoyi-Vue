<template>
  <div class="device-monitor-body">
    <div class="left">
      <div class="p-15">
        <el-link @click="getMonitorDeviceList" class="pull-right">
          <i class="el-icon-refresh"></i>
          刷新
        </el-link>

        <el-checkbox-group v-model="queryParams.gatewayStatus" size="mini">
          <el-checkbox label="离线"></el-checkbox>
          <el-checkbox label="运行"></el-checkbox>
          <el-checkbox label="空闲"></el-checkbox>
          <el-checkbox label="故障"></el-checkbox>
        </el-checkbox-group>

        <el-input placeholder="按编号客户名称进行搜索" v-model="queryParams.name" class="m-t" size="mini">
          <el-button @click="getMonitorDeviceList" slot="append" icon="el-icon-search"></el-button>
        </el-input>

        <el-row :gutter="10" class="device-monitor-list">
          <el-col :span="12" v-for="(device, idx) in deviceList" :key="'device-' + idx">
            <div @click="active = idx" class="box-card-xs m-t f12 pointer" :style="active === idx ? 'border: 2px solid #0086e1;' : 'border: 2px solid #0086e100;'">
              <el-row :gutter="5">
                <el-col :span="8" style="height: 60px;">
                  <img v-if="device.name.indexOf('流量计') > 0" src="@/assets/images/sensor-1.png" style="height: 40px;" />
                  <img v-else-if="device.name.indexOf('水表') > 0" src="@/assets/images/sensor-3.png" style="height: 30px;" />
                  <img v-else-if="device.name.indexOf('露点') > 0" src="@/assets/images/sensor-4.png" class="m-t" style="height: 20px;" />
                  <img v-else src="@/assets/images/sensor-2.png" class="w100" />
                  <el-tag size="mini" :type="gatewayStatusArr[device.gatewayStatus]" effect="plain" class="pos-a" style="left: 2px; bottom: 0px;">
                    {{ device.gatewayStatus }}
                  </el-tag>
                </el-col>
                <el-col :span="16">
                  <div class="f10">
                    {{ device.code}}
                  </div>
                  <div class="m-t-xxs ws-n">
                    {{ device.name}}
                  </div>
                </el-col>
              </el-row>
            </div>
          </el-col>
        </el-row>

        <!-- <pagination
          v-if="total > 0"
          small
          layout="prev, pager, next"
          :limit.sync="queryParams.pageSize"
          :page.sync="queryParams.pageNum"
          :total="total"
          @pagination="getMonitorDeviceList"
        /> -->
      </div>
    </div>
    <div class="right" v-if="deviceList[active]">
      <div class="title p-10 b-b">
        监控点基本信息
      </div>

      <div class="p-10 l-h-22">
        <el-row :gutter="10">
          <el-col :span="4" class="t-c">
            <img v-if="deviceList[active].name.indexOf('流量计') > 0" src="@/assets/images/sensor-1.png" class="m-t" style="height: 120px;" />
            <img v-else-if="deviceList[active].name.indexOf('水表') > 0" src="@/assets/images/sensor-3.png" class="m-t" style="height: 120px;" />
            <img v-else-if="deviceList[active].name.indexOf('露点') > 0" src="@/assets/images/sensor-4.png" class="m-t-lg2 m-b m-r" style="height: 80px;" />
            <img v-else src="@/assets/images/sensor-2.png" class="w100" />
          </el-col>
          <el-col :span="9">
            <div class="m-t l-h-30">
              <div>
                设备名称：{{ deviceList[active].name }}
              </div>
              <div>
                设备编号：{{ deviceList[active].code }}
              </div>
              <div>
                设备型号：{{ deviceList[active].model }}
              </div>
              <div>
                项目负责人：{{ deviceList[active].chargerName }}
              </div>
            </div>
          </el-col>
          <el-col :span="6">
            <div class="m-t t-c">
              <div>
                设备当前状态
              </div>
              <div class="p-20">
                <el-tag :type="gatewayStatusArr[deviceList[active].gatewayStatus]" effect="plain" style="border: 0; font-size: 38px;">
                  {{ deviceList[active].gatewayStatus }}
                </el-tag>
              </div>
              <div v-if="lastUpdateTime">
                {{ formatDate(lastUpdateTime) }}
              </div>
            </div>
          </el-col>
          <el-col :span="5">
            <DeviceAction :obj="deviceList[active]" :is-after-sales="false" />
          </el-col>
        </el-row>

        <el-tabs class="m-t">
          <el-tab-pane label="实时数据">
            <!-- {{ deviceList[active] }} -->
            <SensorInfo :device="deviceList[active]" :device-obj="deviceObj" />
          </el-tab-pane>
        </el-tabs>
      </div>
    </div>
  </div>
</template>
<script>
import { listMonitorDevice, getDeviceRealtime } from '@/api/business/device'
import DeviceAction from './components/action.vue'
import SensorInfo from './sensor/info.vue'

export default {
  name: "Compressor",
  components: {
    DeviceAction,
    SensorInfo
  },
  data() {
    return {
      loading: false,
      isRun: false, // 添加标志位防止重复请求
      active: null,
      deviceObj: [],
      deviceList: [],
      total: null,
      lastUpdateTime: null, // 最后更新时间
      realtimeTimer: null, // 实时数据定时器
      gatewayStatusArr: {
        '离线': 'info',
        '运行': 'success',
        '空闲': 'warning',
        '故障': 'danger',
      },
      queryParams: {
        flag: "传感器",
        gatewayStatus: ['离线', '运行', '空闲', '故障'],
        pageSize: 5000,
        pageNum: 1,
        productlds: ""
      }
    }
  },
  watch: {
    active: function (newVal, oldVal) {
      // 避免重复触发，只有当值真正改变且不为null时才执行
      if (newVal === oldVal || newVal === null) {
        return
      }

      if (this.deviceList[newVal]) {
        // 清除之前的定时器
        this.clearTimers()
        // 重置更新时间
        this.lastUpdateTime = null
        // 使用$nextTick确保DOM更新完成后再执行，避免快速切换时的重复请求
        this.$nextTick(() => {
          // 再次确认当前active值和设备存在，防止异步过程中值发生变化
          if (this.active === newVal && this.deviceList[newVal] && !this.isRun) {
            this.getDeviceRealtime(this.deviceList[newVal].id)
          }
        })
      }
    },
    'queryParams.gatewayStatus': function () {
      this.getMonitorDeviceList()
    }
  },
  methods: {
    getMonitorDeviceList () {
      // 先清除定时器，避免旧的定时器继续运行
      this.clearTimers()

      var queryParams = JSON.parse(JSON.stringify(this.queryParams))
      queryParams.gatewayStatus = queryParams.gatewayStatus.join(',')
      listMonitorDevice(queryParams).then(response => {
        this.total = response.total;
        this.deviceList = response.rows;

        // 优化active设置逻辑，避免不必要的watch触发
        if (this.total > 0) {
          // 如果当前没有选中设备或选中的设备索引超出范围，才设置为0
          if (this.active === null || this.active >= this.deviceList.length) {
            this.active = 0
          }
          // 如果当前选中的设备仍然存在，保持不变，避免重复触发watch
        } else {
          // 没有设备时设置为null
          this.active = null
        }
      })
    },

    // 检查传感器数据是否需要过滤
    shouldFilterSensorData(data) {
      if (!data || !Array.isArray(data)) {
        return false;
      }

      // 定义需要检查的属性名称
      const targetProperties = ['A相电流', 'B相电流', 'C相电流', '总有功功率'];

      // 查找目标属性
      const foundProperties = {};
      data.forEach(item => {
        if (item && item.name && targetProperties.includes(item.name)) {
          foundProperties[item.name] = item;
        }
      });

      // 如果没有找到这些属性，不需要过滤
      const foundPropertyNames = Object.keys(foundProperties);
      if (foundPropertyNames.length === 0) {
        return false;
      }

      // 检查过滤条件
      for (const propertyName of foundPropertyNames) {
        const property = foundProperties[propertyName];
        const value = this.getPropertyValue(property);

        if (value !== null && value !== undefined) {
          // 条件1: 检查任意属性值的小数点前位数是否大于5
          const integerPart = Math.floor(Math.abs(value)).toString();
          if (integerPart.length > 5) {
            console.log(`传感器数据过滤: ${propertyName} 值 ${value} 的整数部分位数(${integerPart.length})大于5`);
            return true;
          }
        }
      }

      // 条件2: A/B/C相电流不全为0但总有功功率为0
      const aPhase = this.getPropertyValue(foundProperties['A相电流']);
      const bPhase = this.getPropertyValue(foundProperties['B相电流']);
      const cPhase = this.getPropertyValue(foundProperties['C相电流']);
      const totalPower = this.getPropertyValue(foundProperties['总有功功率']);

      if (aPhase !== null && bPhase !== null && cPhase !== null && totalPower !== null) {
        // 检查A/B/C相电流是否不全为0
        const hasNonZeroCurrent = aPhase !== 0 || bPhase !== 0 || cPhase !== 0;
        // 检查总有功功率是否为0
        const isPowerZero = totalPower === 0;

        if (hasNonZeroCurrent && isPowerZero) {
          console.log(`传感器数据过滤: A/B/C相电流不全为0(${aPhase}, ${bPhase}, ${cPhase})但总有功功率为0(${totalPower})`);
          return true;
        }
      }

      return false;
    },

    // 获取属性值的辅助方法
    getPropertyValue(property) {
      try {
        if (property && property.history && property.history.length > 0 &&
            property.history[0] && property.history[0].value !== undefined) {
          const value = property.history[0].value;
          if (value !== null && value !== '' && !isNaN(value)) {
            return parseFloat(value);
          }
        }
      } catch (error) {
        console.warn('Error getting property value:', error);
      }
      return null;
    },

    // 获取实时数据，每3秒执行一次
    getDeviceRealtime (id) {
      // 检查设备状态，如果设备离线则不执行实时数据请求
      if (this.deviceList[this.active] && this.deviceList[this.active].gatewayStatus === '离线') {
        this.$message({
          type: 'warning',
          message: '设备当前处于离线状态，无法获取实时数据',
          duration: 3000
        });
        this.clearTimers();
        return;
      }

      // 确保清除之前的定时器，防止重复请求
      this.clearTimers()
      this.isRun = true;
      getDeviceRealtime(id).then(response => {
        try {
          let newData = response.data || [];

          // 检查是否需要过滤数据
          if (this.shouldFilterSensorData(newData)) {
            console.log('传感器数据被过滤，不更新界面显示');
            // 数据被过滤，不更新界面，但继续定时任务
          } else {
            // 数据正常，更新界面
            if (Array.isArray(newData)) {
              // 清空原数组并重新赋值，确保Vue检测到变化
              this.deviceObj.splice(0, this.deviceObj.length, ...newData)
            } else {
              this.deviceObj = newData
            }

            // 更新最后更新时间
            this.lastUpdateTime = new Date().toISOString()

            // 强制更新组件以确保UI刷新
            this.$forceUpdate()
          }
        } catch (error) {
          console.error('Error processing device realtime data:', error);
          this.deviceObj = [];
        }

        // 每3秒执行一次，但需要检查设备状态
        this.realtimeTimer = setTimeout(() => {
          if (this.deviceList[this.active] && this.deviceList[this.active].gatewayStatus !== '离线') {
            this.getDeviceRealtime(this.deviceList[this.active].id)
          }
        }, 3 * 1000)
      }).catch((error) => {
        console.error('Error fetching device realtime data:', error);
        this.loading = false;
        // 出错时也要继续定时任务，但需要检查设备状态
        this.realtimeTimer = setTimeout(() => {
          if (this.deviceList[this.active] && this.deviceList[this.active].gatewayStatus !== '离线') {
            this.getDeviceRealtime(this.deviceList[this.active].id)
          }
        }, 3 * 1000)
      })
    },
    // 清除定时器
    clearTimers() {
      this.isRun = false
      if (this.realtimeTimer) {
        clearTimeout(this.realtimeTimer)
        this.realtimeTimer = null
      }
    },
    // 格式化日期
    formatDate(dateStr) {
      if (!dateStr) return ''
      const date = new Date(dateStr)
      const year = date.getFullYear()
      const month = String(date.getMonth() + 1).padStart(2, '0')
      const day = String(date.getDate()).padStart(2, '0')
      const hours = String(date.getHours()).padStart(2, '0')
      const minutes = String(date.getMinutes()).padStart(2, '0')
      const seconds = String(date.getSeconds()).padStart(2, '0')
      return `${year}-${month}-${day} ${hours}:${minutes}:${seconds}`
    }
  },
  created() {
    this.getMonitorDeviceList()
  },
  // keep-alive 组件激活时
  activated() {
    // 页面激活时重新开始定时任务（如果有选中的设备）
    if (this.active !== null && this.deviceList[this.active]) {
      this.getDeviceRealtime(this.deviceList[this.active].id)
    }
  },
  // keep-alive 组件失活时
  deactivated() {
    // 页面失活时清除定时器，防止后台继续请求
    this.clearTimers()
  },
  beforeDestroy() {
    // 组件销毁前清除定时器
    this.clearTimers()
  }
}
</script>
