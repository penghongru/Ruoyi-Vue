<template>
  <div>
    <div clearable class="user-select w100">
      <div v-if="!model" class="pl5">请选择产品</div>
      <ProductInfo v-else :product-id="model" placeholder="请选择产品" style="transform: scale(0.86)"></ProductInfo>
      <el-button slot="append" icon="el-icon-search" @click="clickOpen" size="mini"></el-button>
    </div>

    <el-dialog title="选择产品" :visible.sync="open" width="70%" append-to-body>
      <el-form class="search-box" :model="queryParams" ref="queryForm" :inline="true">
        <el-form-item label="产品编号" prop="code">
          <el-input
            v-model="queryParams.code"
            clearable
            placeholder="请输入产品编号"
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item label="产品名称" prop="name">
          <el-input
            v-model="queryParams.name"
            clearable
            placeholder="请输入产品名称"
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item label="产品标识" prop="flag">
          <el-select v-model="queryParams.flag" clearable placeholder="请选择产品标识">
            <el-option
              v-for="dict in dict.type.beta_product_flag"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            />
          </el-select>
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
        <!-- <el-table-column align="center" type="selection" width="55"/> -->
          <el-table-column align="center" label="编号" prop="id"/>
          <el-table-column align="center" label="产品编号" prop="code"/>
          <el-table-column align="center" label="产品名称" prop="name"/>
          <el-table-column align="center" label="产品标识" prop="flag">
            <template slot-scope="scope">
              <dict-tag :options="dict.type.beta_product_flag" :value="scope.row.flag"/>
            </template>
          </el-table-column>
          <el-table-column align="center" label="产品描述" prop="description"/>
          <el-table-column align="center" label="产品图片" prop="productImg" width="100">
            <template slot-scope="scope">
              <image-preview :height="50" :src="scope.row.productImg" :width="50"/>
            </template>
          </el-table-column>
          <!-- <el-table-column align="center" label="在线图片" prop="onlineImg" width="100">
            <template slot-scope="scope">
              <image-preview :height="50" :src="scope.row.onlineImg" :width="50"/>
            </template>
          </el-table-column>
          <el-table-column align="center" label="离线图片" prop="offlineImg" width="100">
            <template slot-scope="scope">
              <image-preview :height="50" :src="scope.row.offlineImg" :width="50"/>
            </template>
          </el-table-column>
          <el-table-column align="center" label="报警图片" prop="alarmImg" width="100">
            <template slot-scope="scope">
              <image-preview :height="50" :src="scope.row.alarmImg" :width="50"/>
            </template>
          </el-table-column>
          <el-table-column align="center" label="运行图片" prop="runningImg" width="100">
            <template slot-scope="scope">
              <image-preview :height="50" :src="scope.row.runningImg" :width="50"/>
            </template>
          </el-table-column> -->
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
                >选择产品</el-button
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
import { listProduct } from '@/api/business/product'
import ProductInfo from './info.vue'

export default {
  components: {
    ProductInfo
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
      listProduct(this.queryParams).then((response) => {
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
