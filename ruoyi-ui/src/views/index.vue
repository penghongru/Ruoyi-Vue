<template>
  <div class="app-container home">
    <el-row :gutter="20">
      <el-col :span="6">
        <el-card>
          <div slot="header" class="clearfix" style="margin-bottom: 10px">
            <span style="font-weight: bold;font-size: 28px">店铺订单统计</span>
          </div>
          <el-table :data="statistics.store">
            <el-table-column label="名称" align="center" prop="name"/>
            <el-table-column label="待出库数量" align="center" prop="preCount">
              <template slot-scope="scope">
                <span>{{ scope.row.preCount || 0 }}</span>
              </template>
            </el-table-column>
          </el-table>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card>
          <div slot="header" class="clearfix" style="margin-bottom: 10px">
            <span style="font-weight: bold;font-size: 28px">供应商统计</span>
          </div>
          <el-table :data="statistics.supplier">
            <el-table-column label="名称" align="center" prop="name"/>
            <el-table-column label="待入库数量" align="center" prop="preInCount">
              <template slot-scope="scope">
                <span>{{ scope.row.preInCount || 0 }}</span>
              </template>
            </el-table-column>
          </el-table>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card>
          <div slot="header" class="clearfix" style="margin-bottom: 10px">
            <span style="font-weight: bold;font-size: 28px">库存统计</span>
            <el-button type="primary" style="margin-left: 20px" @click="handleExport">库存导出</el-button>
          </div>

          <!-- 搜索区域 -->
          <el-form :model="stockQueryParams" inline class="stock-search-form">
            <el-form-item label="产品编号">
              <el-input v-model="stockQueryParams.productNo" placeholder="请输入产品编号" clearable
                        @keyup.enter.native="handleStockQuery"/>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" icon="el-icon-search" @click="handleStockQuery">搜索</el-button>
              <el-button icon="el-icon-refresh" @click="resetStockQuery">重置</el-button>
            </el-form-item>
          </el-form>

          <el-row :gutter="12">
            <el-col :xs="12" :sm="8" :md="6" :lg="4" v-for="stock in stockStatistics.rows" :key="stock.productNo"
                    class="stock-card-container">
              <el-card shadow="hover" class="stock-card">
                <div class="stock-img-container">
                  <image-preview :src="stock.img" :width="160" :height="200" class="stock-img"/>
                  <div v-if="stock.stock <= stockThreshold.low" class="stock-label low-stock">库存偏低</div>
                  <div v-else-if="stock.stock >= stockThreshold.high" class="stock-label high-stock">库存充足</div>
                </div>
                <div class="stock-info">
                  <div class="product-no">{{ stock.productNo }}</div>
                  <div class="product-details" v-if="stock.categoryName">
                    <span class="product-category">{{ stock.categoryName }}</span>
                  </div>
                  <div class="stock-bottom">
                    <span class="price" v-if="stock.unitPrice">¥{{ stock.unitPrice }}</span>
                    <el-tag :type="getStockTagType(stock.stock)" class="stock-tag">库存: {{ stock.stock || 0 }}</el-tag>
                  </div>
                </div>
              </el-card>
            </el-col>
          </el-row>

          <!-- 分页控件 -->
          <div class="pagination-container">
            <el-pagination
              @size-change="handleSizeChange"
              @current-change="handleCurrentChange"
              :current-page="stockQueryParams.pageNum"
              :page-sizes="[12, 24, 36, 48]"
              :page-size="stockQueryParams.pageSize"
              layout="total, sizes, prev, pager, next, jumper"
              :total="stockStatistics.total">
            </el-pagination>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import {indexStatistics, stockStatistics} from "@/api/business";

export default {
  name: "Index",
  data() {
    return {
      // 其他统计数据
      statistics: {
        "store": [
          {
            "name": "0",
            "preCount": 0,
            "outCount": 0
          }
        ],
        "supplier": [
          {
            "name": "",
            "productCount": 0,
            "storageCount": 0
          }
        ],
        "stock": []
      },
      // 库存统计数据
      stockStatistics: {
        total: 0,
        rows: [],
        pageNum: 1,
        pageSize: 12
      },
      // 库存查询参数
      stockQueryParams: {
        productNo: "",
        pageNum: 1,
        pageSize: 12
      },
      // 库存阈值设置
      stockThreshold: {
        low: 10,
        high: 100
      }
    };
  },
  created() {
    this.getInfo();
    this.getStockList();
  },
  methods: {
    // 获取基础统计信息
    getInfo() {
      indexStatistics().then(response => {
        console.log(response)
        this.statistics = response.data;
        // 不再包含库存数据
        this.statistics.stock = [];
      })
    },
    // 获取库存列表
    getStockList() {
      stockStatistics(this.stockQueryParams).then(response => {
        this.stockStatistics = response.data;
      })
    },
    /** 搜索按钮操作 */
    handleStockQuery() {
      this.stockQueryParams.pageNum = 1;
      this.getStockList();
    },
    /** 重置按钮操作 */
    resetStockQuery() {
      this.stockQueryParams = {
        productNo: "",
        pageNum: 1,
        pageSize: 12
      };
      this.getStockList();
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('index/stock/statistics/export', {
        ...this.stockQueryParams
      }, `stock_${new Date().getTime()}.xlsx`)
    },
    /** 每页数量改变 */
    handleSizeChange(val) {
      this.stockQueryParams.pageSize = val;
      this.getStockList();
    },
    /** 页码改变 */
    handleCurrentChange(val) {
      this.stockQueryParams.pageNum = val;
      this.getStockList();
    },
    /** 获取库存标签类型 */
    getStockTagType(stock) {
      if (stock <= this.stockThreshold.low) {
        return 'danger';
      } else if (stock >= this.stockThreshold.high) {
        return 'success';
      }
      return 'warning';
    }
  }
};
</script>

<style scoped lang="scss">
.home {
  blockquote {
    padding: 10px 20px;
    margin: 0 0 20px;
    font-size: 17.5px;
    border-left: 5px solid #eee;
  }

  hr {
    margin-top: 20px;
    margin-bottom: 20px;
    border: 0;
    border-top: 1px solid #eee;
  }

  .col-item {
    margin-bottom: 20px;
  }

  ul {
    padding: 0;
    margin: 0;
  }

  font-family: "open sans", "Helvetica Neue", Helvetica, Arial, sans-serif;
  font-size: 13px;
  color: #676a6c;
  overflow-x: hidden;

  ul {
    list-style-type: none;
  }

  h4 {
    margin-top: 0px;
  }

  h2 {
    margin-top: 10px;
    font-size: 26px;
    font-weight: 100;
  }

  p {
    margin-top: 10px;

    b {
      font-weight: 700;
    }
  }

  .update-log {
    ol {
      display: block;
      list-style-type: decimal;
      margin-block-start: 1em;
      margin-block-end: 1em;
      margin-inline-start: 0;
      margin-inline-end: 0;
      padding-inline-start: 40px;
    }
  }

  .stock-card-container {
    margin-bottom: 20px;
  }

  .stock-card {
    transition: all 0.3s;
    height: 320px;
    display: flex;
    flex-direction: column;

    &:hover {
      transform: translateY(-5px);
    }
  }

  .stock-img-container {
    position: relative;
    display: flex;
    justify-content: center;
    margin-bottom: 10px;
  }

  .stock-img {
    border-radius: 4px;
    object-fit: contain;
  }

  .stock-label {
    position: absolute;
    top: 10px;
    right: 10px;
    padding: 2px 8px;
    color: white;
    border-radius: 4px;
    font-size: 12px;
  }

  .low-stock {
    background-color: #F56C6C;
  }

  .high-stock {
    background-color: #67C23A;
  }

  .stock-info {
    padding: 0 10px;
    flex-grow: 1;
    display: flex;
    flex-direction: column;
  }

  .product-no {
    font-weight: bold;
    font-size: 14px;
    margin-bottom: 5px;
    white-space: nowrap;
    overflow: hidden;
    text-overflow: ellipsis;
  }

  .product-category {
    font-size: 12px;
    color: #909399;
  }

  .product-details {
    margin-bottom: 5px;
  }

  .stock-bottom {
    margin-top: auto;
    display: flex;
    justify-content: space-between;
    align-items: center;
  }

  .price {
    color: #F56C6C;
    font-weight: bold;
  }

  .stock-tag {
    margin-left: auto;
  }

  .stock-search-form {
    margin-bottom: 15px;
  }

  .pagination-container {
    text-align: center;
    margin-top: 20px;
  }
}
</style>

