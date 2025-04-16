<template>
  <div>
    <div clearable class="user-select w100">
      <div v-if="!model" class="pl5">请选择销售客户</div>
      <CustomerInfo v-else :user-id="model" placeholder="请选择销售客户" style="transform: scale(0.86)"></CustomerInfo>
      <el-button slot="append" icon="el-icon-search" @click="clickOpen" size="mini"></el-button>
    </div>

    <el-dialog title="选择销售客户" :visible.sync="open" width="70%" append-to-body>
      <el-form class="search-box" :model="queryParams" ref="queryForm" :inline="true">
        <el-form-item label="销售客户编码" prop="code">
          <el-input
              v-model="queryParams.code"
              placeholder="请输入销售客户编码"
              clearable
              @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item label="销售客户名称" prop="name">
          <el-input
              v-model="queryParams.name"
              placeholder="请输入销售客户名称"
              clearable
              @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item label="业务联系人" prop="businessCharger">
          <el-input
              v-model="queryParams.businessCharger"
              placeholder="请输入业务联系人"
              clearable
              @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item label="业务联系电话" prop="businessPhone">
          <el-input
              v-model="queryParams.businessPhone"
              placeholder="请输入业务联系电话"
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
        >
          <el-table-column label="销售客户编码" align="center" prop="code" />
          <el-table-column label="销售客户名称" align="center" prop="name" />
          <el-table-column label="业务联系人" align="center" prop="businessCharger" />
          <el-table-column label="备注" align="center" prop="remark" />
          <el-table-column
            label="操作"
            align="center"
            width="160"
            class-name="small-padding fixed-width"
          >
            <template slot-scope="scope">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-user-solid"
                @click="setValue(scope.row.userId)"
                >选择销售客户</el-button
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
import { listCustomer } from "@/api/sales/customer";
import CustomerInfo from './info.vue'

export default {
  components: {
    CustomerInfo
  },
  props: {
    value: {
      type: [Number, String, Array]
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
      this.setValue(this.model)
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
      this.$emit('input', value)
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
      listCustomer(this.queryParams).then((response) => {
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
