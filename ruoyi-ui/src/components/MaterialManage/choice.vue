<template>
  <div>
    <div clearable class="user-select w100">
      <div v-if="!model" class="pl5">请选择物料</div>
      <div v-else class="pl5" style="color: #606266;">{{ model }}</div>
      <el-button slot="append" icon="el-icon-search" @click="clickOpen" size="mini"></el-button>
    </div>

    <el-dialog title="选择物料" :visible.sync="open" width="70%" top="20vh !important" append-to-body>
      <el-form class="search-box" :model="queryParams" ref="queryForm" :inline="true">
        <el-form-item label="物料配置编号" prop="code">
          <el-input
            v-model="queryParams.code"
            placeholder="请输入物料配置编号"
            clearable
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item label="物料名称" prop="name">
          <el-input
            v-model="queryParams.name"
            placeholder="请输入物料名称"
            clearable
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <!-- <el-form-item label="物料价格" prop="price">
          <el-input
            v-model="queryParams.price"
            placeholder="请输入物料价格"
            clearable
            @keyup.enter.native="handleQuery"
          />
        </el-form-item> -->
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
          <el-table-column type="selection" width="55" align="center"/>
          <el-table-column label="编号" align="center" prop="id" width="120" />
          <el-table-column label="物料配置编号" align="center" prop="code"/>
          <el-table-column label="物料名称" align="center" prop="name"/>
          <!-- <el-table-column label="物料价格" align="center" prop="price"/> -->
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
                @click="setValue(scope.row)"
                >选择物料</el-button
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
import { listMaterial_config } from "@/api/basic/material_config";

export default {
  props: {
    value: {
      type: [Number, String, Array]
    },
    obj: {
      type: Object
    },
    pKey: {
      type: String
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
    setValue (item) {
      // 设置物料名称到name字段，而不是ID
      this.$emit('input', item.name)
      // 同时设置物料ID到materialId字段（如果需要的话）
      if (this.obj) {
        this.obj.materialId = item.id
      }
      // 设置物料价格
      if (this.pKey) {
        this.obj[this.pKey] = item.price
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
      listMaterial_config(this.queryParams).then((response) => {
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
