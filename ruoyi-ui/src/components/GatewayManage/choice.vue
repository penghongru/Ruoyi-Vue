<template>
  <div>
    <div clearable class="user-select w100">
      <div v-if="!model" class="pl5">请选择网关</div>
      <GatewayInfo v-else :gateway-id="model" placeholder="请选择网关" style="transform: scale(0.86)"></GatewayInfo>
      <el-button slot="append" icon="el-icon-search" @click="clickOpen" size="mini"></el-button>
    </div>

    <el-dialog title="选择网关" :visible.sync="open" width="70%" append-to-body>
      <el-form class="search-box" :model="queryParams" ref="queryForm" :inline="true">
        <el-form-item label="网关编号" prop="code">
          <el-input
            v-model="queryParams.code"
            clearable
            placeholder="请输入网关编号"
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item label="网关名称" prop="name">
          <el-input
            v-model="queryParams.name"
            clearable
            placeholder="请输入网关名称"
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
        <el-table-column align="center" label="编号" prop="id" width="70" />
        <el-table-column align="center" label="网关编号" prop="code"/>
        <el-table-column align="center" label="网关名称" prop="name"/>
        <el-table-column align="center" label="信号强度" prop="signStrength"/>
        <el-table-column align="center" label="物联网卡号" prop="cardNumber"/>
        <el-table-column align="center" label="物联网卡开卡时间" prop="cardOpenDate" width="180">
          <template slot-scope="scope">
            <span>{{ parseTime(scope.row.cardOpenDate, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column align="center" label="物联网卡到期时间" prop="cardExpireDate" width="180">
          <template slot-scope="scope">
            <span>{{ parseTime(scope.row.cardExpireDate, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column
            label="操作"
            align="center"
            width="80"
            class-name="small-padding fixed-width"
          >
            <template slot-scope="scope">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-product-solid"
                @click="setValue(scope.row.id)"
                >选择网关</el-button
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
import { listGateway } from "@/api/business/gateway"
import GatewayInfo from './info.vue'

export default {
  components: {
    GatewayInfo
  },
  dicts: ['beta_product_flag'],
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
      listGateway(this.queryParams).then((response) => {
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
