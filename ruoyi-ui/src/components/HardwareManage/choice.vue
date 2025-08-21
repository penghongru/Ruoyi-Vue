<template>
  <div>
    <div clearable class="user-select w100">
      <div v-if="!model" class="pl5">请选择硬件</div>
      <HardwareInfo v-else :hardware-id="model" placeholder="请选择硬件" style="transform: scale(0.86)"></HardwareInfo>
      <el-button slot="append" icon="el-icon-search" @click="clickOpen" size="mini"></el-button>
    </div>

    <el-dialog title="选择硬件" :visible.sync="open" width="70%" append-to-body>
      <el-form class="search-box" :model="queryParams" ref="queryForm" :inline="true">
        <el-form-item label="硬件编号" prop="code">
          <el-input
            v-model="queryParams.code"
            clearable
            placeholder="请输入硬件编号"
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item label="硬件名称" prop="name">
          <el-input
            v-model="queryParams.name"
            clearable
            placeholder="请输入硬件名称"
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
      <el-table-column align="center" label="编号" prop="id" width="75"/>
      <el-table-column align="center" label="硬件编号" prop="code"/>
      <el-table-column align="center" label="硬件名称" prop="name"/>
      <el-table-column align="center" label="产品" prop="productId"/>
      <el-table-column align="center" label="厂商名称" prop="factoryName"/>
      <el-table-column align="center" label="硬件描述" prop="description"/>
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
              >选择硬件</el-button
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
import { listHardware } from "@/api/business/hardware"
import HardwareInfo from './info.vue'

export default {
  components: {
    HardwareInfo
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
      listHardware(this.queryParams).then((response) => {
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
