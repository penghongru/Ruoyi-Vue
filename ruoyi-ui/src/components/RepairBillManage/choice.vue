<template>
  <div>
    <div clearable class="user-select w100">
      <div v-if="!model" class="pl5">请选择维修单</div>
      <div v-else class="pl5">{{ selectedBillCode || '维修单ID: ' + model }}</div>
      <el-button slot="append" icon="el-icon-search" @click="clickOpen" size="mini" :disabled="disabled"></el-button>
    </div>

    <el-dialog title="选择维修单" :visible.sync="open" width="70%" append-to-body>
      <el-form class="search-box" :model="queryParams" ref="queryForm" :inline="true">
        <el-form-item label="维修单号" prop="code">
          <el-input
            v-model="queryParams.code"
            clearable
            placeholder="请输入维修单号"
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item label="设备名称" prop="deviceName">
          <el-input
            v-model="queryParams.deviceName"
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
        <el-table-column align="center" label="维修单号" prop="code" width="150"/>
        <el-table-column align="center" label="设备名称" prop="deviceName" min-width="150"/>
        <el-table-column align="center" label="客户名称" prop="customerName" min-width="150"/>
        <el-table-column align="center" label="维修类型" prop="repairType" width="100">
          <template slot-scope="scope">
            <dict-tag :options="dict.type.beta_repaire_type" :value="scope.row.repairType"/>
          </template>
        </el-table-column>
        <el-table-column align="center" label="维修状态" prop="status" width="100">
          <template slot-scope="scope">
            <dict-tag :options="dict.type.beta_repaire_status" :value="scope.row.status"/>
          </template>
        </el-table-column>
        <el-table-column
          label="操作"
          fixed="right"
          align="center"
          width="100"
          class-name="small-padding fixed-width"
        >
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-check"
              @click="setValue(scope.row)"
              >选择</el-button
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
import { listRepaire_bill } from "@/api/after/repaire_bill"

export default {
  dicts: ['beta_repaire_type', 'beta_repaire_status'],
  props: {
    value: {
      type: [Number, String, Array]
    },
    obj: {
      type: Object,
      required: false
    },
    codeKey: {
      type: String,
      default: 'repairBillCode'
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
      selectedBillCode: '',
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
      this.$emit('input', this.model)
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
      this.selectedBillCode = value.code
      if (this.obj && value.code) {
        this.obj[this.codeKey] = value.code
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
      listRepaire_bill(this.queryParams).then((response) => {
        this.dataList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
  },
  created() {
    this.model = this.value
  }
}
</script>

<style scoped>
.user-select {
  position: relative;
  display: flex;
  align-items: center;
  border: 1px solid #DCDFE6;
  border-radius: 4px;
  padding: 0 10px;
  min-height: 32px;
}

.user-select .pl5 {
  flex: 1;
  padding: 5px;
  font-size: 14px;
  color: #606266;
}

.w100 {
  width: 100%;
}
</style>

