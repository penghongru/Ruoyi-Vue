<template>
  <div class="device-monitor-body">
    <div class="left">
      <div class="p-15">
        <el-link @click="getMonitorDeviceList" class="pull-right">
          <i class="el-icon-refresh"></i>
          刷新
        </el-link>

        <div class="status-filter">
          <div class="filter-group">
            <span class="filter-label">网关:</span>
            <el-checkbox-group v-model="queryParams.gatewayStatus" size="mini">
              <el-checkbox label="离线"></el-checkbox>
              <el-checkbox label="运行"></el-checkbox>
              <el-checkbox label="空闲"></el-checkbox>
              <el-checkbox label="故障"></el-checkbox>
            </el-checkbox-group>
          </div>
        </div>

        <el-input placeholder="按编号客户名称进行搜索" v-model="queryParams.name" class="m-t" size="mini">
          <el-button @click="getMonitorDeviceList" slot="append" icon="el-icon-search"></el-button>
        </el-input>

        <div v-if="deviceList.length === 0">
          <el-empty></el-empty>
        </div>
        <el-row :gutter="10" class="device-monitor-list">
          <el-col :span="12" v-for="(device, idx) in deviceList" :key="'device-' + idx">
            <div @click="active = idx" class="box-card-xs m-t f12 pointer device-card" :style="active === idx ? 'border: 2px solid #0086e1;' : 'border: 2px solid #0086e100;'">
              <el-row :gutter="5">
                <el-col :span="8">
                  <div class="device-icon">
                    <img v-if="device.name.indexOf('干燥机') > 0" src="@/assets/images/drying-1.png" />
                    <img v-if="device.name.indexOf('一体机') > 0" src="@/assets/images/drying-2.png" />
                    <img v-if="device.name.indexOf('过滤机') > 0" src="@/assets/images/drying-3.png" />
                  </div>
                </el-col>
                <el-col :span="16">
                  <div class="f10">{{ device.code }}</div>
                  <div class="m-t-xxs ws-n">{{ device.displayName || device.name }}</div>
                  <div class="f11 m-t-xxs">{{ device.customerName }}</div>
                </el-col>
              </el-row>
              <div class="status-tags">
                <el-tag size="mini" :type="gatewayStatusArr[device.gatewayStatus]" effect="plain">网关:{{ device.gatewayStatus }}</el-tag>
                <el-tag size="mini" :type="deviceStatusArr[device.deviceStatus]" effect="plain">设备:{{ device.deviceStatus || '离线' }}</el-tag>
              </div>
            </div>
          </el-col>
        </el-row>
        <div v-if="deviceList.length === 0">
          <el-empty></el-empty>
        </div>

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
    <div class="right" v-if="deviceList[active]" v-loading="loading">
      <div class="title p-10 b-b">
        监控点基本信息
      </div>

      <div class="p-10 l-h-22">
        <el-row :gutter="10">
          <el-col :span="4" class="t-c">
            <img v-if="deviceList[active].name.indexOf('干燥机') > 0" src="@/assets/images/drying-1.png" style="height: 160px;" />
            <img v-if="deviceList[active].name.indexOf('一体机') > 0" src="@/assets/images/drying-2.png" style="height: 160px;" />
            <img v-if="deviceList[active].name.indexOf('过滤机') > 0" src="@/assets/images/drying-3.png" style="height: 160px;" />
          </el-col>
          <el-col :span="9">
            <div class="m-t l-h-30">
              <div>
                设备名称：{{ deviceList[active].displayName || deviceList[active].name }}
              </div>
              <div>
                设备编号：{{ deviceList[active].code }}
              </div>
              <div>
                铭牌型号：{{ deviceList[active].nameplate || deviceList[active].model }}
              </div>
              <div>
                项目负责人：{{ deviceList[active].chargerName }}
              </div>
            </div>
          </el-col>
          <el-col :span="6">
            <div class="m-t t-c dual-status-display">
              <el-row :gutter="10">
                <el-col :span="12">
                  <div class="status-box">
                    <div class="status-label">网关状态</div>
                    <div class="status-value">
                      <el-tag :type="gatewayStatusArr[deviceList[active].gatewayStatus]" effect="plain" style="border: 0; font-size: 24px;">
                        {{ deviceList[active].gatewayStatus }}
                      </el-tag>
                    </div>
                  </div>
                </el-col>
                <el-col :span="12">
                  <div class="status-box">
                    <div class="status-label">设备状态</div>
                    <div class="status-value">
                      <el-tag :type="deviceStatusArr[deviceList[active].deviceStatus]" effect="plain" style="border: 0; font-size: 24px;">
                        {{ deviceList[active].deviceStatus || '离线' }}
                      </el-tag>
                    </div>
                  </div>
                </el-col>
              </el-row>
              <div v-if="lastUpdateTime" class="m-t">
                {{ formatDate(lastUpdateTime) }}
              </div>
            </div>
          </el-col>
          <el-col :span="5">
            <DeviceAction :obj="deviceList[active]" :device-obj="deviceObj" :is-after-sales="true" permi-key="drying" />
          </el-col>
        </el-row>

        <el-tabs class="m-t" v-if="deviceList[active]">
          <el-tab-pane label="实时数据">
            <div v-if="loading" v-loading="loading" element-loading-text="实时数据读取中..." element-loading-spinner="el-icon-loading" element-loading-background="rgba(255, 255, 255, 0.8)" style="min-height: 400px;"></div>
            <DryingInfo
              v-else
              :device="deviceList[active]"
              :device-obj="deviceObj"
              :device-run-status="deviceRunStatus"
              @refresh-run-status="getDeviceRunStatusMethod(deviceList[active].id)"
            />
          </el-tab-pane>
          <el-tab-pane label="故障预警">
            <FaultWarning :device="deviceList[active]" :device-obj="deviceObj" />
          </el-tab-pane>
          <el-tab-pane label="维修任务">
            <RepairTask :device="deviceList[active]" :device-obj="deviceObj" />
          </el-tab-pane>
        </el-tabs>
      </div>
    </div>
    <div class="right" v-else>
      <el-empty description="请选择设备"></el-empty>
    </div>
  </div>
</template>
<script>

import { listMonitorDevice, getDeviceRealtime, getDeviceRunStatus } from '@/api/business/device'
import DeviceAction from './components/action.vue'
import DryingInfo from './drying/info.vue'
import FaultWarning from './drying/fault-warning.vue'
import RepairTask from './drying/repair-task.vue'

export default {
  name: "Compressor",
  components: {
    DeviceAction,
    DryingInfo,
    FaultWarning,
    RepairTask,
  },
  data() {
    return {
      loading: false,
      isRun: false,
      active: null,
      deviceObj: [],
      deviceList: [],
      total: null,
      lastUpdateTime: null, // 最后更新时间
      realtimeTimer: null, // 实时数据定时器
      deviceRunStatus: null, // 设备启停状态: '运行' 或 '停止'
      deviceRunStatusRetryCount: 0, // 设备启停状态读取重试次数: 0=首次, 1-3=重试次数, -1=读取失败
      gatewayStatusArr: {
        '离线': 'info',
        '运行': 'success',
        '空闲': 'warning',
        '故障': 'danger',
      },
      deviceStatusArr: {
        '离线': 'info',
        '运行': 'success',
      },
      queryParams: {
        flag: "干燥机",
        gatewayStatus: ['离线', '运行', '空闲', '故障'],
        pageSize: 5000,
        pageNum: 1,
        productlds: ""
      }
    }
  },
  computed: {
    // 根据设备启停状态返回对应的tag类型
    deviceRunStatusType() {
      if (this.deviceRunStatus === '运行') {
        return 'success'
      } else if (this.deviceRunStatus === '停止') {
        return 'info'
      } else {
        return 'warning'  // 未知状态
      }
    },
    // 根据重试次数返回设备状态文本
    deviceRunStatusText() {
      if (this.deviceRunStatusRetryCount === 0) {
        return '读取中...'
      } else if (this.deviceRunStatusRetryCount === 1) {
        return '第二次读取中...'
      } else if (this.deviceRunStatusRetryCount === 2) {
        return '第三次读取中...'
      } else if (this.deviceRunStatusRetryCount === 3) {
        return '第四次读取中...'
      } else if (this.deviceRunStatusRetryCount === -1) {
        return '读取失败'
      } else {
        return '读取中...'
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
        // 立即清空设备数据,避免显示上一个设备的数据
        this.deviceObj = []
        // 重置设备启停状态
        this.deviceRunStatus = null
        this.deviceRunStatusRetryCount = 0  // 重置重试次数
        // 设置加载状态
        this.loading = true
        // 使用$nextTick确保DOM更新完成后再执行，避免快速切换时的重复请求
        this.$nextTick(() => {
          // 再次确认当前active值和设备存在，防止异步过程中值发生变化
          if (this.active === newVal && this.deviceList[newVal] && !this.isRun) {
            this.getDeviceRealtime(this.deviceList[newVal].id)
            // 获取设备启停状态
            this.getDeviceRunStatusMethod(this.deviceList[newVal].id)
          }
        })
      }
    },
    'queryParams.gatewayStatus': function () {
      this.getMonitorDeviceList()
    }
  },
  methods: {
    // 获取设备启停状态（带重试机制）
    getDeviceRunStatusMethod(deviceId, retryCount = 0) {
      if (!deviceId) return

      const maxRetries = 3  // 最多重试3次
      const retryDelay = 2000  // 重试延迟2秒

      // 更新重试次数显示
      this.deviceRunStatusRetryCount = retryCount

      getDeviceRunStatus(deviceId).then(response => {
        if (response.code === 200) {
          this.deviceRunStatus = response.msg  // '运行' 或 '停止'
          this.deviceRunStatusRetryCount = 0  // 重置重试次数
          console.log(`设备启停状态读取成功: ${response.msg}`)
        } else {
          // 读取失败，尝试重试
          if (retryCount < maxRetries) {
            console.warn(`读取设备启停状态失败: ${response.msg}, 将在${retryDelay/1000}秒后进行第${retryCount + 1}次重试`)
            setTimeout(() => {
              this.getDeviceRunStatusMethod(deviceId, retryCount + 1)
            }, retryDelay)
          } else {
            this.deviceRunStatus = null
            this.deviceRunStatusRetryCount = -1  // 标记为读取失败
            console.error(`读取设备启停状态失败，已重试${maxRetries}次: ${response.msg}`)
            this.$message.warning(`读取设备启停状态失败，已重试${maxRetries}次`)
          }
        }
      }).catch(error => {
        // 请求异常，尝试重试
        if (retryCount < maxRetries) {
          console.warn(`读取设备启停状态异常，将在${retryDelay/1000}秒后进行第${retryCount + 1}次重试:`, error)
          setTimeout(() => {
            this.getDeviceRunStatusMethod(deviceId, retryCount + 1)
          }, retryDelay)
        } else {
          this.deviceRunStatus = null
          this.deviceRunStatusRetryCount = -1  // 标记为读取失败
          console.error(`读取设备启停状态异常，已重试${maxRetries}次:`, error)
          this.$message.error(`读取设备启停状态失败，请稍后重试`)
        }
      })
    },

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
            if (this.deviceList[this.active]) {
              this.getDeviceRealtime(this.deviceList[this.active].id)
              this.getDeviceRunStatusMethod(this.deviceList[this.active].id)
            }
          }
          // 如果当前选中的设备仍然存在，保持不变，避免重复触发watch
        } else {
          // 没有设备时设置为null
          this.active = null
        }
      })
    },

    // 获取实时数据，每3秒执行一次
    getDeviceRealtime (id) {
      if (id !== this.deviceList[this.active].id) {
        return
      }
      // 检查设备状态，如果设备离线则不执行实时数据请求
      if (this.deviceList[this.active] && this.deviceList[this.active].gatewayStatus === '离线') {
        this.$message({
          type: 'warning',
          message: '设备当前处于离线状态，无法获取实时数据',
          duration: 3000
        });
        this.clearTimers();
        // 关闭加载状态
        this.loading = false;
        return;
      }

      // 确保清除之前的定时器，防止重复请求
      this.clearTimers()
      this.isRun = true;
      getDeviceRealtime(id).then(response => {
        if (id !== this.deviceList[this.active].id) {
          return
        }
        console.log('getDeviceRealtime', id)
        try {
          let newData = response.data || [];

          // 智能合并数据，空值属性不刷新
          if (Array.isArray(newData)) {
            const mergedData = this.mergeDeviceData(this.deviceObj, newData);
            // 清空原数组并重新赋值，确保Vue检测到变化
            this.deviceObj.splice(0, this.deviceObj.length, ...mergedData)
          } else {
            this.deviceObj = newData
          }

          // 更新最后更新时间 - 使用接口返回的 collectTime
          if (response.collectTime) {
            this.lastUpdateTime = response.collectTime
          } else {
            this.lastUpdateTime = new Date().toISOString()
          }

          // 关闭加载状态
          this.loading = false

          // 强制更新组件以确保UI刷新
          this.$forceUpdate()
        } catch (error) {
          console.error('Error processing device realtime data:', error);
          this.deviceObj = [];
          // 出错时也要关闭加载状态
          this.loading = false
        }

        // 每5秒执行一次，但需要检查设备状态
        this.realtimeTimer = setTimeout(() => {
          if (this.deviceList[this.active] && this.deviceList[this.active].gatewayStatus !== '离线') {
            this.getDeviceRealtime(this.deviceList[this.active].id)
          }
        }, 10 * 1000)
      }).catch((error) => {
        console.error('Error fetching device realtime data:', error);
        // 出错时也要关闭加载状态
        this.loading = false
        // 出错时也要继续定时任务，但需要检查设备状态
        this.realtimeTimer = setTimeout(() => {
          if (this.deviceList[this.active] && this.deviceList[this.active].gatewayStatus !== '离线') {
            this.getDeviceRealtime(this.deviceList[this.active].id)
          }
        }, 10 * 1000)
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

    // 判断属性值是否为空
    isPropertyValueEmpty(propertyHistory) {
      if (!propertyHistory || !propertyHistory.history || propertyHistory.history.length === 0) {
        return true;
      }

      const value = propertyHistory.history[0].value;
      return value === null || value === undefined || value === '' || (typeof value === 'string' && value.trim() === '');
    },

    // 智能合并设备实时数据
    mergeDeviceData(oldData, newData) {
      if (!oldData || oldData.length === 0) {
        return newData || [];
      }

      if (!newData || newData.length === 0) {
        return oldData;
      }

      // 创建旧数据的映射，以属性code为key
      const oldDataMap = {};
      oldData.forEach(item => {
        if (item.code) {
          oldDataMap[item.code] = item;
        }
      });

      // 处理新数据
      const mergedData = newData.map(newItem => {
        const oldItem = oldDataMap[newItem.code];

        // 如果新数据的属性值为空，且旧数据中有该属性，则使用旧数据的值
        if (this.isPropertyValueEmpty(newItem) && oldItem && !this.isPropertyValueEmpty(oldItem)) {
          return {
            ...newItem,
            history: oldItem.history,
            loadDate: oldItem.loadDate
          };
        }

        // 否则使用新数据
        return newItem;
      });

      return mergedData;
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

<style scoped>
.status-filter {
  margin-bottom: 5px;
}
.status-filter .filter-group {
  display: flex;
  align-items: center;
  margin-bottom: 5px;
}
.status-filter .filter-label {
  font-size: 12px;
  color: #606266;
  margin-right: 8px;
  min-width: 35px;
}
.device-card {
  height: 105px;
  display: flex;
  flex-direction: column;
}
.device-card > .el-row {
  flex: 1;
}
.device-icon {
  height: 55px;
  display: flex;
  align-items: center;
  justify-content: center;
}
.device-icon img {
  max-height: 50px;
  max-width: 90%;
  object-fit: contain;
}
.status-tags {
  display: flex;
  flex-direction: row;
  justify-content: center;
  gap: 8px;
  padding-top: 5px;
  border-top: 1px solid #ebeef5;
  margin-top: auto;
}
.status-tags .el-tag {
  padding: 0 6px;
  font-size: 10px;
  line-height: 18px;
  height: 18px;
}
.dual-status-display .status-box {
  padding: 8px 5px;
  background: #f5f7fa;
  border-radius: 4px;
  margin-bottom: 5px;
}
.dual-status-display .status-label {
  font-size: 12px;
  color: #909399;
  margin-bottom: 5px;
}
.dual-status-display .status-value {
  min-height: 28px;
}
.dual-status-display .status-value .el-tag {
  background: transparent !important;
  border: none !important;
}
</style>
