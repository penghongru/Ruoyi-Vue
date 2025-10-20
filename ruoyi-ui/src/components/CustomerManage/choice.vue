<template>
  <div>
    <div clearable class="user-select w100">
      <div v-if="!model" class="pl5">请选择客户</div>
      <CustomerInfo v-else :customer-id="model" placeholder="请选择客户" style="transform: scale(0.86)"></CustomerInfo>
      <el-button slot="append" icon="el-icon-search" @click="clickOpen" size="mini" :disabled="disabled"></el-button>
    </div>

    <el-dialog title="选择客户" :visible.sync="open" width="70%" append-to-body>
      <el-form class="search-box" :model="queryParams" ref="queryForm" :inline="true">
        <el-form-item label="客户编号" prop="code">
          <el-input
            v-model="queryParams.code"
            clearable
            placeholder="请输入客户编号"
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item label="客户名称" prop="name">
          <el-input
            v-model="queryParams.name"
            clearable
            placeholder="请输入客户名称"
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
        <el-table-column label="终端客户名称" align="center" prop="name" />
        <el-table-column label="用户名称" align="center" prop="userName" />
        <el-table-column label="负责人名称" align="center" prop="chargerName" />
        <el-table-column label="联系电话" align="center" prop="phone" />
        <el-table-column label="空压机数量" align="center" prop="airCompressCount" />
        <el-table-column label="干燥机数量" align="center" prop="dryCompressCount" />
        <el-table-column label="其他件数量" align="center" prop="extCount" />
        <el-table-column label="代理商名称" align="center" prop="agentName" />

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
              >选择客户</el-button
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
import { listEnd_customer } from "@/api/business/end_customer";
import CustomerInfo from './info.vue'

export default {
  components: {
    CustomerInfo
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
      this.model = value.id
      this.$emit('input', value.id)
      if (this.obj && value.name) {
        this.obj.customerName = value.name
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
      listEnd_customer(this.queryParams).then((response) => {
        this.dataList = response.rows
        this.total = response.total
        this.loading = false
      }).catch(() => {
        this.loading = false
      })
    },
	},
  created() {
    this.model = this.value
    // 移除 created 钩子中的 getList() 调用
    // 只在用户点击打开弹窗时才加载数据，确保租户过滤生效
	}
}
</script>
