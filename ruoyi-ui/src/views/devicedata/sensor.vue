<template>
  <div class="device-monitor-body">
    <div class="left">
      <div class="p-15">
        <!-- <el-link class="pull-right">
          <i class="el-icon-refresh"></i>
          刷新
        </el-link> -->

        <el-checkbox :indeterminate="isIndeterminate" v-model="checkAll" @change="handleCheckAllChange">全选</el-checkbox>
        <el-checkbox-group v-model="queryParams.type" @change="handleCheckedCitiesChange">
          <el-checkbox v-for="type in typeList" :label="type" :key="type">{{type}}</el-checkbox>
        </el-checkbox-group>

        <el-input placeholder="按编号客户名称进行搜索" v-model="queryParams.searchValue" class="m-t" size="mini">
          <el-button slot="append" icon="el-icon-search"></el-button>
        </el-input>

        <el-row :gutter="10">
          <el-col :span="12" v-for="(device, idx) in deviceList" :key="'device-' + idx">
            <div @click="active = idx" class="box-card-xs m-t f12 pointer" :style="active === idx ? 'border: 2px solid #0086e1;' : 'border: 2px solid #0086e100;'">
              <el-row :gutter="5">
                <el-col :span="8">
                  <img src="@/assets/images/sensor.png" class="w100" />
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
      </div>

    </div>
    <div class="right" v-if="deviceList[active]">
      <div class="title p-10 b-b">
        监控点基本信息
      </div>

      <div class="p-10 l-h-22">
        <el-row :gutter="10">
          <el-col :span="4" class="t-c">
            <img src="@/assets/images/sensor.png" style="height: 160px;" />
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
              <div class="p-15 f25">
                运行
              </div>
              <div>
                2025-04-03 17:22:39
              </div>
            </div>
          </el-col>
          <el-col :span="5">
            <DeviceAction :obj="deviceList[active]" />
          </el-col>
        </el-row>

        <el-tabs class="m-t">
          <el-tab-pane label="实时数据">
            <SensorInfo />
          </el-tab-pane>
        </el-tabs>
      </div>
    </div>
  </div>
</template>
<script>
import { listMonitorDevice } from '@/api/business/device'
import DeviceAction from './components/action.vue'
import SensorInfo from './sensor/info.vue'

export default {
  name: "Sensor",
  components: {
    DeviceAction,
    SensorInfo
  },
  data() {
    return {
      checkAll: false,
      isIndeterminate: true,
      deviceType: "Sensor",
      active: null,
      deviceList: [],
      typeList: [
        '三相电子式4P电能表',
        '单相电子式电能表',
        '流量计',
        '露点传感器F113',
        '智能水表'
      ],
      queryParams: {
        type: [],
        searchValue: ""
      }
    }
  },
  methods: {
    handleCheckAllChange(val) {
      this.queryParams.type = val ? this.typeList : [];
      this.isIndeterminate = false;
    },
    handleCheckedCitiesChange(value) {
      let checkedCount = value.length;
      this.checkAll = checkedCount === this.typeList.length;
      this.isIndeterminate = checkedCount > 0 && checkedCount < this.typeList.length;
    },
    getMonitorDeviceList () {
      listMonitorDevice(this.queryParams).then(response => {
        this.active = 0
        this.deviceList = response.rows;
      })
    }
  },
  created() {
    this.getMonitorDeviceList()
  }
}
</script>