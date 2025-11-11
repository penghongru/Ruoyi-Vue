<template>
  <div>
    <el-dialog :title="title" :visible.sync="open" append-to-body width="90%">
      <div class="b-all p-10 def-br">
        <div>
          <el-button-group>
            <el-button v-hasPermi="['more:' + permiKey + ':run:parameters']" :type="setting === 'run' ? 'primary' : 'default'" size="mini" @click="setting = 'run'">运行参数</el-button>
            <el-button v-hasPermi="['more:' + permiKey + ':set:parameters']" :type="setting === 'setting' ? 'primary' : 'default'" size="mini" @click="setting = 'setting'">设置参数</el-button>
          </el-button-group>
        </div>
        <div class="df-sb m-t" v-hasPermi="['more:' + permiKey + ':other']">
          <div class="df-l">
            <div>
              <el-button :type="run === 'run' ? 'primary' : 'default'" size="mini" @click="run = 'run1'">排水开关</el-button>
            </div>
            <div class="m-l">
              <el-button :type="run === 'run' ? 'primary' : 'default'" size="mini" @click="run = 'run2'">加热开关</el-button>
            </div>
            <div class="m-l">
              <el-button :type="run === 'run' ? 'primary' : 'default'" size="mini" @click="run = 'run3'">启停开关</el-button>
            </div>
            <div class="m-l">
              <el-button-group>
                <el-button :type="run === 'run' ? 'primary' : 'default'" size="mini" @click="run = 'run4'">485开</el-button>
                <el-button :type="run === 'setting' ? 'primary' : 'default'" size="mini" @click="run = 'setting5'">485关</el-button>
              </el-button-group>
            </div>
          </div>
          <div class="df-l t-r">
            <el-button-group>
              <el-button :type="run === 'run' ? 'primary' : 'default'" size="mini" @click="run = 'run'">自动模式</el-button>
              <el-button :type="run === 'setting' ? 'primary' : 'default'" size="mini" @click="run = 'setting'">允许有线远程</el-button>
              <el-button :type="run === 'setting' ? 'primary' : 'default'" size="mini" @click="run = 'setting'">允许无线远程</el-button>
              <el-button :type="run === 'setting' ? 'primary' : 'default'" size="mini" @click="run = 'setting'">允许PC远程</el-button>
            </el-button-group>
            <el-button type="primary" size="mini" @click="setting = 'run'" class="m-l-xs">确认下发</el-button>
          </div>
        </div>
      </div>

      <div v-if="loading" style="height: 76vh;" class="df-c">
        <i class="el-icon-loading" size="60"></i>
      </div>
      <div class="m-t" v-else :gutter="10" style="height: 76vh; overflow: auto;">
        <el-table :data="propertiesList" v-if="setting === 'run'">
          <el-table-column align="center" label="#" width="70">
            <template slot-scope="scope">
              {{ scope.$index + 1 }}
            </template>
          </el-table-column>
          <el-table-column align="center" label="属性编号" prop="code" />
          <el-table-column align="center" label="属性名称" prop="name" />
          <el-table-column align="center" label="属性单位" prop="unit" />
          <el-table-column align="center" label="原始数据" width="120">
            <template slot-scope="scope">
              {{ getOriginValue(scope.row.code) }}
              <!-- {{ scope.row.history.length > 0 ? scope.row.history[0].value : '-' }} -->
            </template>
          </el-table-column>
          <el-table-column align="center" label="实际数据" prop="value" width="120">
            <template slot-scope="scope">
              {{ getValue(scope.row.code) }}
              <!-- {{ scope.row.history.length > 0 ? scope.row.history[0].value : '-' }} -->
            </template>
          </el-table-column>
          <el-table-column align="center" label="操作" width="120">
            <template slot-scope="scope">
              <!-- <el-button type="primary" size="mini" @click="handleEdit(scope.row)">编辑</el-button> -->
            </template>
          </el-table-column>
        </el-table>

        <el-table :data="setterList" v-if="setting === 'setting'">
          <el-table-column align="center" label="#" width="70">
            <template slot-scope="scope">
              {{ scope.$index + 1 }}
            </template>
          </el-table-column>
          <el-table-column align="center" label="属性编号" prop="code" />
          <el-table-column align="center" label="属性名称" prop="name" />
          <el-table-column align="center" label="属性单位" prop="unit" />
          <el-table-column align="center" label="原始数据" prop="value" width="120"/>
          <el-table-column align="center" label="实际数据" prop="value" width="120"/>
          <el-table-column align="center" label="设置值" prop="value" width="220">
            <template slot-scope="scope">
              <el-input v-model="scope.row.value" placeholder="请输入设置值" />
            </template>
          </el-table-column>
          <el-table-column align="center" label="操作" width="120">
            <template slot-scope="scope">
              <el-button type="primary" size="mini" @click="handleConfirm(scope.row)">确认下发</el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>
    </el-dialog>
  </div>
</template>
<script>
import { getDeviceHistory, setDeviceProperty } from '@/api/business/device'
import { getProduct } from "@/api/business/product";
import LineChart from '../../dashboard/LineChart.vue'
import Property from './property.vue'

export default {
  name: "DeviceHistory",
  components: {
    LineChart,
    Property,
  },
  props: {
    title: {
      type: String,
      default: ''
    },
    permiKey: {
      type: String
    },
    deviceObj: {
      type: Array
    }
  },
  data() {
    return {
      open: false,
      loading: false,
      setting: 'run',
      run: 'run',
      id: '',
      date: '',
      type: 'day',
      propertiesList: [],
      setterList: [],
      list: []
    }
  },
  watch: {
  },
  methods: {
    getOriginValue (key) {
      for (let i = 0; i < this.deviceObj.length; i++) {
        if (this.deviceObj[i].code.indexOf(key) !== -1) {
          if (this.deviceObj[i].history && this.deviceObj[i].history.length > 0) {
            var ret = parseFloat(parseFloat(this.deviceObj[i].history[0].originValue).toFixed(2))
            if (ret) {
              return ret
            }
          }
        }
      }
      return '--'
    },
    getValue (key) {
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
    },
    handleConfirm (data) {
      console.log(data)
      setDeviceProperty(this.id, data.id, data.value).then(response => {
        console.log(response)
        if (response.code === 200) {
          this.$message({
            message: '设置成功',
            type: 'success'
          })
        }
      })
    },
    setNowDay () {
      this.date = new Date().toISOString().substring(0, 10)
    },
    init () {
      this.setNowDay()
    },
    handleShow(id, productId) {
      this.id = id
      this.open = true
      this.handleSearch()
      this.getProduct(productId)
    },
    handleSearch () {
      this.loading = true
      getDeviceHistory(this.id).then(response => {
        this.loading = false
        this.list = []
        for (var idx in response.data) {
          if (response.data[idx].isSetter === 1) {
            this.list.push(response.data[idx])
          }
        }
      })
    },
    getProduct (productId) {
      getProduct(productId).then(response => {
        console.log(response.data)
        this.propertiesList = response.data.properties
        this.setterList = []
        for (var idx in response.data.properties) {
          if (response.data.properties[idx].isSetter === '1') {
            this.setterList.push(response.data.properties[idx])
          }
        }
      })
    }
  },
  created() {
    this.init()
  }
}
</script>