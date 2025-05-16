<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" label-width="70px">
      <el-form-item label="商品编号" prop="productId">
        <el-input v-model="queryParams.productNo" placeholder="请输入商品编号" clearable/>
      </el-form-item>
      <el-form-item label="开始日期" prop="deliveryDate">
        <el-date-picker clearable
                        v-model="queryParams.startDate"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择开始日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="结束日期" prop="deliveryDate">
        <el-date-picker clearable
                        v-model="queryParams.endDate"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择结束日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="排序" prop="deliveryDate">
        <el-radio-group v-model="queryParams.sort">
          <el-radio :label="0">订单数量</el-radio>
          <el-radio :label="1">待出库总数</el-radio>
          <el-radio :label="2">采购单数量</el-radio>
          <el-radio :label="3">待入库总数</el-radio>
          <el-radio :label="4">库存</el-radio>
        </el-radio-group>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>
    <el-row :gutter="20">
      <el-col :span="12" v-for="data in dataList" :key="data.productId">
        <el-card style="width: 100%;margin-bottom: 10px">
          <el-row :gutter="20">
            <el-col :span="4">
              <div style="position: relative;width: 100%; height: 0;padding-bottom: 100%;">
                <image-preview
                  style="position: absolute;top: 0;left: 0;width: 100%;height: 100%;background-size: cover;background-position: center;"
                  :src="data.img"/>
              </div>
            </el-col>
            <el-col :span="20">
              <el-descriptions :column="3" border>
                <el-descriptions-item label="商品编号">
                  {{ data.productNo }}
                </el-descriptions-item>
                <el-descriptions-item label="订单数量">
                  {{ data.orderCount || 0 }}
                </el-descriptions-item>
                <el-descriptions-item label="待出库总数">
                  {{ data.preOutCount || 0 }}
                </el-descriptions-item>
                <el-descriptions-item label="采购单数量">
                  {{ data.purchaseCount || 0 }}
                </el-descriptions-item>
                <el-descriptions-item label="待入库总数">
                  {{ data.preInCount || 0 }}
                </el-descriptions-item>
                <el-descriptions-item label="库存">
                  {{ data.stockCount || 0 }}
                </el-descriptions-item>
              </el-descriptions>
            </el-col>
          </el-row>
        </el-card>
      </el-col>
    </el-row>
    <el-row :gutter="20">
      <el-col :span="24">
        <pagination
          v-show="total>0"
          :total="total"
          :page.sync="queryParams.pageNum"
          :limit.sync="queryParams.pageSize"
          @pagination="getList"
        />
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
      // 总条数
      total: 0,
      productSelect: {
        open: false,
        current: {},
      },
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,  // 默认50条每页
        productNo: null,
        startDate: null,
        endDate: null,
        sort: null
      },
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    getList() {
      this.queryStatistics();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    queryStatistics() {
      // 确保sort是字符串类型
      if (this.queryParams.sort !== null && this.queryParams.sort !== undefined) {
        this.queryParams.sort = this.queryParams.sort.toString();
      }

      businessStatistics(this.queryParams).then(response => {
        this.dataList = response.rows;
        this.total = response.total;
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
