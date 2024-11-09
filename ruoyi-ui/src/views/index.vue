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
          <el-table :data="statistics.stock">
            <el-table-column label="图片" align="center" prop="img" width="100">
              <template slot-scope="scope">
                <image-preview :src="scope.row.img" :width="50" :height="50"/>
              </template>
            </el-table-column>
            <el-table-column label="产品编号" align="center" prop="productNo"/>
            <el-table-column label="库存数量" align="center" prop="stock">
              <template slot-scope="scope">
                <span>{{ scope.row.stock || 0 }}</span>
              </template>
            </el-table-column>
          </el-table>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import {indexStatistics} from "@/api/business";

export default {
  name: "Index",
  data() {
    return {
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
        "stock": [
          {
            "createBy": "0",
            "createTime": "0",
            "updateBy": "0",
            "updateTime": "0",
            "remark": "",
            "id": 0,
            "storeSku": "0",
            "sku": "0",
            "productNo": "0",
            "jan": "0",
            "unitPrice": 0,
            "year": "0",
            "typeId": 0,
            "typeName": "0",
            "categoryId": 0,
            "categoryName": "0",
            "img": "",
            "stock": 0
          }
        ]
      }

    };
  },
  created() {
    this.getInfo();
  },
  methods: {
    getInfo() {
      indexStatistics().then(response => {
        console.log(response)
        this.statistics = response.data;
      })
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('index/stock/statistics/export', {
        ...this.queryParams
      }, `stock_${new Date().getTime()}.xlsx`)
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
}
</style>

