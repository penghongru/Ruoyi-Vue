<template>
  <div>
    <div clearable class="user-select w100">
      <div v-if="!model" class="pl5">请选择销售人员</div>
      <SalesInfo v-else :sales-id="model" placeholder="请选择销售人员" style="transform: scale(0.86)"></SalesInfo>
      <el-button slot="append" icon="el-icon-search" @click="clickOpen" size="mini"></el-button>
    </div>

    <el-dialog title="选择销售人员" :visible.sync="open" width="70%" append-to-body>
      <el-form class="search-box" :model="queryParams" ref="queryForm" :inline="true">
        <el-form-item label="用户编号" prop="userId">
          <el-input
              v-model="queryParams.userId"
              placeholder="请输入用户编号"
              clearable
              @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item label="员工账号" prop="userName">
          <el-input
              v-model="queryParams.userName"
              placeholder="请输入员工账号"
              clearable
              @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item label="员工名称" prop="nickName">
          <el-input
              v-model="queryParams.nickName"
              placeholder="请输入员工名称"
              clearable
              @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item label="角色名称" prop="roleName">
          <el-input
              v-model="queryParams.roleName"
              placeholder="请输入角色名称"
              clearable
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
        height="calc(100vh - 300px)"
      >
        <el-table-column label="编号" align="center" prop="id" />
        <el-table-column label="员工账号" align="center" prop="userName" />
        <el-table-column label="员工名称" align="center" prop="nickName" />
        <el-table-column label="角色名称" align="center" prop="roleName" />
        <el-table-column label="部门名称" align="center" prop="deptName" />
        <el-table-column label="销售人员数量" align="center" prop="agentCount" />
        <el-table-column label="客户数量" align="center" prop="customerCount" />
        <el-table-column label="空压机数量" align="center" prop="airCompressCount" />
        <el-table-column label="干燥机数量" align="center" prop="dryCompressCount" />
        <el-table-column label="其他设备数量" align="center" prop="extCount" />
        <el-table-column label="公众号id" align="center" prop="wxPublicId" />
        <el-table-column label="居住地址" align="center" prop="address" />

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
              >选择销售人员</el-button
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
import { listSales } from "@/api/business/sales";
import SalesInfo from './info.vue'

export default {
  components: {
    SalesInfo
  },
  dicts: ['beta_product_flag'],
  props: {
    value: {
      type: [Number, String, Array]
    },
    obj: {
      type: Object
    },
    objKey: {
      type: String
    },
    itemKey: {
      type: String
    },
    phoneKey: {
      type: String
    },
    phoneItemKey: {
      type: String
    },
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
      // this.setValue(this.model)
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
      this.obj[this.objKey] = value[this.itemKey]
      this.obj[this.phoneKey] = value[this.phoneItemKey]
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
      listSales(this.queryParams).then((response) => {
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
