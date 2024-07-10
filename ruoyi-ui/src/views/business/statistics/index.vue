<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" label-width="68px">
      <el-form-item label="商品" prop="productId">
        <div @click="onProductSelectClick(queryParams)">
          <el-input
            v-model="queryParams.productId"
            placeholder="请选择商品"
            clearable
            readonly
            @keyup.enter.native="handleQuery"
          />
        </div>
      </el-form-item>
      <el-form-item label="开始日期" prop="deliveryDate">
        <el-date-picker clearable
                        v-model="queryParams.startDate"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择交货日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="结束日期" prop="deliveryDate">
        <el-date-picker clearable
                        v-model="queryParams.endDate"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择交货日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>
    <el-row :gutter="20">
      <el-col :span="12" v-for="data in dataList" :key="data.productId">
        <el-card style="width: 100%;height: 12vh">
          <el-row :gutter="20">
            <el-col :span="4">
              <image-preview :src="data.img" :width="120" :height="120"/>
            </el-col>
            <el-col :span="20">
              <el-descriptions :column="3" border>
                <el-descriptions-item label="sku">
                  {{ data.sku }}
                </el-descriptions-item>
                <el-descriptions-item label="商品编号">
                  {{ data.productNo }}
                </el-descriptions-item>
                <el-descriptions-item label="正规JAN">
                  {{ data.jan }}
                </el-descriptions-item>
                <el-descriptions-item label="单价">
                  {{ data.unitPrice }}
                </el-descriptions-item>
                <el-descriptions-item label="年份">
                  {{ data.year }}
                </el-descriptions-item>
                <el-descriptions-item label="订单数量">
                  {{ data.orderCount }}
                </el-descriptions-item>
                <el-descriptions-item label="采购单数量">
                  {{ data.purchaseCount }}
                </el-descriptions-item>
                <el-descriptions-item label="库存">
                  {{ data.stockCount }}
                </el-descriptions-item>
              </el-descriptions>
            </el-col>
          </el-row>
        </el-card>
      </el-col>
    </el-row>


    <!-- 选择商品对话框 -->
    <el-dialog title="选择商品" :visible.sync="productSelect.open" width="80vw" append-to-body>
      <product :single-select="true" @onSingleSelect="onProductResponse"/>
    </el-dialog>
  </div>
</template>

<script>

import {businessStatistics} from "@/api/business";
import Product from "@/views/doc/product/index.vue";

export default {
  name: "Statistics",
  components: {Product},
  props: {},
  data() {
    return {
      dataList: [],
      productSelect: {
        open: false,
        current: {},
      },
      // 查询参数
      queryParams: {
        productId: null,
        startDate: null,
        endDate: null,
      },
    };
  },
  created() {
  },
  methods: {
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryStatistics();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    queryStatistics() {
      businessStatistics(this.queryParams).then(response => {
        console.log(response);
        this.dataList = response.data;
      })
    },
    onProductSelectClick(row) {
      this.productSelect.current = row;
      this.productSelect.open = true;
    },
    onProductResponse(data) {
      this.productSelect.current.categoryId = data.categoryId;
      this.productSelect.current.categoryName = data.categoryName;
      this.productSelect.current.productId = data.id;
      this.productSelect.current.img = data.img;
      this.productSelect.current.jan = data.jan;
      this.productSelect.current.productNo = data.productNo;
      this.productSelect.current.sku = data.sku;
      this.productSelect.current.storeSku = data.storeSku;
      this.productSelect.current.typeId = data.typeId;
      this.productSelect.current.typeName = data.typeName;
      this.productSelect.current.unitPrice = data.unitPrice;
      this.productSelect.current.year = data.year;
      this.productSelect.open = false;
    },
  }
};
</script>
