<template>
  <div class="finished-product-selector">
    <el-button type="primary" icon="el-icon-plus" @click="openSelector">选择产成品</el-button>

    <!-- 已选择的产成品列表 -->
    <el-table
      v-if="selectedProducts.length > 0"
      :data="selectedProducts"
      style="margin-top: 15px;"
      border
      max-height="300"
    >
      <el-table-column label="产成品编号" prop="finishedProductCode" width="140" />
      <el-table-column label="产成品名称" prop="finishedProductName" min-width="200" show-overflow-tooltip />
      <el-table-column label="规格" prop="spec" width="120" show-overflow-tooltip />
      <el-table-column label="市场价" prop="marketPrice" width="120" align="right">
        <template slot-scope="scope">
          <span>¥{{ parseFloat(scope.row.marketPrice).toFixed(2) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="数量" width="140" align="center">
        <template slot-scope="scope">
          <el-input-number
            v-model="scope.row.quantity"
            :min="0.01"
            :precision="2"
            size="mini"
            style="width: 120px"
            @change="handleQuantityChange(scope.row)"
          />
        </template>
      </el-table-column>
      <el-table-column label="小计" prop="totalValue" width="120" align="right">
        <template slot-scope="scope">
          <span style="color: #E6A23C; font-weight: bold;">¥{{ parseFloat(scope.row.totalValue || 0).toFixed(2) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="80" align="center">
        <template slot-scope="scope">
          <el-button
            type="text"
            size="mini"
            icon="el-icon-delete"
            style="color: #F56C6C"
            @click="removeProduct(scope.$index)"
          >删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 总计显示 -->
    <div v-if="selectedProducts.length > 0" class="total-summary">
      <div class="total-info">
        <span class="total-label">已选择 {{ selectedProducts.length }} 种产成品</span>
        <el-tag type="success" size="large" class="total-amount">
          总计：¥{{ totalAmount.toFixed(2) }}
        </el-tag>
      </div>
    </div>

    <!-- 产成品选择对话框 -->
    <el-dialog
      title="选择产成品"
      :visible.sync="selectorVisible"
      width="90%"
      append-to-body
      :close-on-click-modal="false"
    >
      <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" label-width="120px">
        <el-form-item label="产成品编号" prop="code">
          <el-input
            v-model="queryParams.code"
            placeholder="请输入产成品编号"
            clearable
            @keyup.enter.native="getProductList"
          />
        </el-form-item>
        <el-form-item label="产成品名称" prop="name">
          <el-input
            v-model="queryParams.name"
            placeholder="请输入产成品名称"
            clearable
            @keyup.enter.native="getProductList"
          />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="el-icon-search" size="mini" @click="getProductList">搜索</el-button>
          <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-form>

      <el-table
        v-loading="loading"
        :data="productList"
        @selection-change="handleSelectionChange"
        ref="productTable"
      >
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="产成品编号" prop="code" width="120" />
        <el-table-column label="产成品名称" prop="name" show-overflow-tooltip />
        <el-table-column label="规格" prop="spec" width="100" show-overflow-tooltip />
        <el-table-column label="市场价" prop="marketPrice" width="100">
          <template slot-scope="scope">
            <span>¥{{ parseFloat(scope.row.marketPrice).toFixed(2) }}</span>
          </template>
        </el-table-column>

      </el-table>

      <pagination
        v-show="total > 0"
        :total="total"
        :page.sync="queryParams.pageNum"
        :limit.sync="queryParams.pageSize"
        @pagination="getProductList"
      />

      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="confirmSelection">确 定</el-button>
        <el-button @click="selectorVisible = false">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listFinishedProduct } from "@/api/basic/finished_product";

export default {
  name: "FinishedProductSelector",
  props: {
    value: {
      type: Array,
      default: () => []
    }
  },
  data() {
    return {
      selectorVisible: false,
      loading: false,
      total: 0,
      productList: [],
      selectedProducts: [],
      tempSelectedProducts: [],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        code: null,
        name: null
      }
    };
  },
  computed: {
    totalAmount() {
      return this.selectedProducts.reduce((sum, item) => {
        return sum + (parseFloat(item.totalValue) || 0);
      }, 0);
    }
  },
  watch: {
    value: {
      handler(newVal) {
        this.selectedProducts = newVal || [];
      },
      immediate: true,
      deep: true
    },
    selectedProducts: {
      handler(newVal) {
        this.$emit('input', newVal);
        this.$emit('change', newVal);
      },
      deep: true
    }
  },
  methods: {
    openSelector() {
      this.selectorVisible = true;
      this.getProductList();
    },

    getProductList() {
      this.loading = true;
      listFinishedProduct(this.queryParams).then(response => {
        this.productList = response.rows;
        this.total = response.total;
        this.loading = false;

        // 设置已选中的产成品
        this.$nextTick(() => {
          this.productList.forEach(product => {
            const isSelected = this.selectedProducts.some(selected =>
              selected.finishedProductId === product.id
            );
            if (isSelected) {
              this.$refs.productTable.toggleRowSelection(product, true);
            }
          });
        });
      });
    },

    resetQuery() {
      this.queryParams = {
        pageNum: 1,
        pageSize: 10,
        code: null,
        name: null
      };
      this.getProductList();
    },

    handleSelectionChange(selection) {
      this.tempSelectedProducts = selection;
    },

    confirmSelection() {
      // 处理新选择的产成品
      this.tempSelectedProducts.forEach(product => {
        const existingIndex = this.selectedProducts.findIndex(item =>
          item.finishedProductId === product.id
        );

        if (existingIndex === -1) {
          // 新增产成品
          this.selectedProducts.push({
            finishedProductId: product.id,
            finishedProductCode: product.code,
            finishedProductName: product.name,
            spec: product.spec,
            marketPrice: product.marketPrice,
            quantity: 1.00,
            totalValue: product.marketPrice
          });
        }
      });

      // 移除未选中的产成品
      const selectedIds = this.tempSelectedProducts.map(item => item.id);
      this.selectedProducts = this.selectedProducts.filter(item =>
        selectedIds.includes(item.finishedProductId)
      );

      this.selectorVisible = false;
    },

    handleQuantityChange(row) {
      if (row.quantity && row.marketPrice) {
        row.totalValue = (parseFloat(row.quantity) * parseFloat(row.marketPrice)).toFixed(2);
      }
    },

    removeProduct(index) {
      this.selectedProducts.splice(index, 1);
    }
  }
};
</script>

<style scoped>
.finished-product-selector {
  width: 100%;
}

.total-summary {
  padding: 15px 0;
  border-top: 1px solid #ebeef5;
  background-color: #fafafa;
  margin-top: 10px;
}

.total-info {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 15px;
}

.total-label {
  color: #606266;
  font-size: 14px;
}

.total-amount {
  font-size: 16px;
  font-weight: bold;
}
</style>
