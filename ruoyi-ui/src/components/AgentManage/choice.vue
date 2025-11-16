<template>
  <div>
    <div clearable class="user-select w100">
      <div v-if="!model" class="pl5">请选择代理商</div>
      <AgentInfo v-else :agent-id="model" placeholder="请选择代理商" style="transform: scale(0.86)"></AgentInfo>
      <el-button slot="append" icon="el-icon-search" @click="clickOpen" size="mini" :disabled="disabled"></el-button>
    </div>

    <el-dialog title="选择代理商" :visible.sync="open" width="70%" append-to-body>
      <el-form class="search-box" :model="queryParams" ref="queryForm" :inline="true">
        <el-form-item label="代理商编号" prop="code">
          <el-input
            v-model="queryParams.code"
            clearable
            placeholder="请输入代理商编号"
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item label="代理商名称" prop="name">
          <el-input
            v-model="queryParams.name"
            clearable
            placeholder="请输入代理商名称"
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

        <el-table-column label="代理商编码" align="center" prop="code"/>
        <el-table-column label="代理商名称" align="center" prop="name"/>
        <el-table-column label="用户名称" align="center" prop="userName"/>
        <el-table-column label="负责人名称" align="center" prop="chargerName"/>
        <el-table-column label="数据统计" align="center">
          <el-table-column label="客户数量" align="center" prop="customerCount"/>
          <el-table-column label="压缩空气数量" align="center" prop="airCompressCount"/>
          <el-table-column label="干燥机数量" align="center" prop="dryCompressCount"/>
          <el-table-column label="其他件数量" align="center" prop="extCount"/>
        </el-table-column>
        <el-table-column label="销售人员名称" align="center" prop="salesName"/>
        <el-table-column label="联系电话" align="center" prop="phone"/>
        <el-table-column label="联系地址" align="center" prop="address"/>
        <el-table-column label="描述" align="center" prop="description"/>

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
              >选择代理商</el-button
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
import { listAgent } from "@/api/business/agent";
import AgentInfo from './info.vue'

export default {
  components: {
    AgentInfo
  },
  dicts: ['beta_product_flag'],
  props: {
    value: {
      type: [Number, String, Array]
    },
    disabled: {
      type: Boolean,
      default: false
    },
    obj: {
      type: Object,
      required: false
    },
    objKey: {
      type: String,
      default: ''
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
      if (this.model) {
        this.setValue({id: this.model, init: true})
      }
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
      this.open = false
      if (this.obj && this.objKey && !value.init) {
        this.obj[this.objKey] = value.name
      }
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
      listAgent(this.queryParams).then((response) => {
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
