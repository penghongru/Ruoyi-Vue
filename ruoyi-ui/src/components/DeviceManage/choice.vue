<template>
  <div>
    <div clearable class="user-select w100">
      <div v-if="!model" class="pl5">请选择设备</div>
      <DeviceInfo v-else :device-id="model" placeholder="请选择设备" style="transform: scale(0.86)"></DeviceInfo>
      <el-button slot="append" icon="el-icon-search" @click="clickOpen" size="mini" :disabled="disabled"></el-button>
    </div>

    <el-dialog title="选择设备" :visible.sync="open" width="70%" append-to-body>
      <el-form class="search-box" :model="queryParams" ref="queryForm" :inline="true">
        <el-form-item label="设备编号" prop="code">
          <el-input
            v-model="queryParams.code"
            clearable
            placeholder="请输入设备编号"
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item label="设备名称" prop="name">
          <el-input
            v-model="queryParams.name"
            clearable
            placeholder="请输入设备名称"
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
          <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-form>

      <el-table
        v-loading="loading"
        :data="dataList"
      >
        <el-table-column align="center" label="编号" prop="id" width="170"/>
        <el-table-column align="center" label="设备编号" prop="code" width="190"/>
        <el-table-column align="center" label="设备名称" prop="name"/>
        <el-table-column align="center" label="显示名称" prop="displayName"/>
        <el-table-column align="center" label="铭牌型号" prop="nameplate" width="110"/>
        <!-- <el-table-column align="center" label="状态" prop="status" width="110">
          <template slot-scope="scope">
            <dict-tag :options="dict.type.beta_device_status" :value="scope.row.status"/>
          </template>
        </el-table-column>
        <el-table-column align="center" label="是否测试" prop="isTest" width="110">
          <template slot-scope="scope">
            <dict-tag :options="dict.type.sys_int_yes_no" :value="scope.row.isTest"/>
          </template>
        </el-table-column>
        <el-table-column align="center" label="是否报警" prop="isAlarm" width="110">
          <template slot-scope="scope">
            <dict-tag :options="dict.type.sys_int_yes_no" :value="scope.row.isAlarm"/>
          </template>
        </el-table-column>
        <el-table-column align="center" label="是否保养中" prop="isMaintain" width="110">
          <template slot-scope="scope">
            <dict-tag :options="dict.type.sys_int_yes_no" :value="scope.row.isMaintain"/>
          </template>
        </el-table-column>
        <el-table-column align="center" label="是否维修中" prop="isFix" width="110">
          <template slot-scope="scope">
            <dict-tag :options="dict.type.sys_int_yes_no" :value="scope.row.isFix"/>
          </template>
        </el-table-column> -->
        <el-table-column
          label="操作"
          fixed="right"
          align="center"
          width="80"
          class-name="small-padding fixed-width"
        >
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-product-solid"
              @click="setValue(scope.row)"
              >选择设备</el-button
            >
          </template>
        </el-table-column>
      </el-table>

      <pagination
        v-show="total > 0"
        :total="total"
        :page.sync="queryParams.pageNum"
        :limit.sync="queryParams.pageSize"
        @pagination="getList"
      />
    </el-dialog>
  </div>
</template>

<script>
import { listDevice } from "@/api/business/device"
import DeviceInfo from './info.vue'

export default {
  components: {
    DeviceInfo
  },
  dicts: ['beta_product_flag'],
  props: {
    value: {
      type: [Number, String, Array]
    },
    obj: {
      type: Object,
      required: false
    },
    nameKey: {
      type: String,
      default: 'deviceName'
    },
    disabled: {
      type: Boolean,
      default: false
    }
  },
	data() {
		return {
      loading: false,
      model: null,
      open: false,
			dataList: [],
      total: 0,
      queryParams: {
        pageNum: 1,
        pageSize: 10
      }
		}
	},
	watch: {
    'model': function () {
      this.setValue({id: this.model})
    },
    'value': function () {
      this.model = this.value
    }
	},
	methods: {
    clickOpen () {
      this.open = true
      this.getList()
    },
    setValue (value) {
      this.$emit('input', value.id)
      if (this.obj && value.name) {
        this.obj[this.nameKey] = value.name
      }
      this.open = false
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    getList() {
      this.loading = true
      listDevice(this.queryParams).then((response) => {
        this.dataList = response.rows
        this.total = response.total - 1
        this.loading = false
      })
    },
	},
  created() {
    this.model = this.value
    this.getList()
	}
}
</script>
