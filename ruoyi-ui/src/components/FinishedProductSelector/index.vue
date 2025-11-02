<template>
  <div class="finished-product-selector">
    <el-button type="primary" icon="el-icon-plus" @click="openSelector">选择产成品</el-button>
    <el-button type="success" icon="el-icon-upload2" @click="openImportDialog" style="margin-left: 10px;">一键导入</el-button>

    <!-- 已选择的产成品列表 -->
    <el-table
      v-if="selectedProducts.length > 0"
      :data="selectedProducts"
      style="margin-top: 15px;"
      border
      max-height="300"
    >
      <el-table-column label="产成品编号" prop="finishedProductCode" />
      <el-table-column label="产成品名称" prop="finishedProductName" show-overflow-tooltip />
      <el-table-column label="规格" prop="spec" show-overflow-tooltip />
      <el-table-column label="市场价" prop="marketPrice" width="120" align="right">
        <template slot-scope="scope">
          <span v-hasPermi="['basic:finished_product:price']">¥{{ parseFloat(scope.row.marketPrice).toFixed(2) }}</span>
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
          <span v-hasPermi="['basic:finished_product:price']" style="color: #E6A23C; font-weight: bold;">¥{{ parseFloat(scope.row.totalValue || 0).toFixed(2) }}</span>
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
        <el-tag type="success" size="large" class="total-amount" v-hasPermi="['basic:finished_product:price']">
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
      <el-form class="search-box" :model="queryParams" ref="queryForm" size="small" :inline="true" label-width="120px">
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
        <el-form-item label="规格" prop="spec">
          <el-input
            v-model="queryParams.spec"
            placeholder="请输入规格"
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
        <el-table-column label="产成品编号" prop="code" />
        <el-table-column label="产成品名称" prop="name" show-overflow-tooltip />
        <el-table-column label="规格" prop="spec" show-overflow-tooltip />
        <el-table-column label="市场价" prop="marketPrice">
          <template slot-scope="scope">
            <span v-hasPermi="['basic:finished_product:price']">¥{{ parseFloat(scope.row.marketPrice).toFixed(2) }}</span>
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

    <!-- 一键导入对话框 -->
    <el-dialog
      title="一键导入产成品"
      :visible.sync="importVisible"
      width="600px"
      append-to-body
      :close-on-click-modal="false"
    >
      <div class="import-content">
        <div class="import-tips">
          <el-alert
            title="导入说明"
            type="info"
            :closable="false"
            show-icon
          >
            <div slot="description">
              <p>1. 请下载模板文件，按照模板格式填写数据</p>
              <p>2. 模板包含两个字段：产成品编号、数量</p>
              <p>3. 导入时会自动去重，重复编码取第一条数据</p>
              <p>4. 导入的数据会与现有列表合并，重复编码会覆盖现有数据</p>
            </div>
          </el-alert>
        </div>

        <div class="import-actions" style="margin: 20px 0;">
          <el-button type="primary" icon="el-icon-download" @click="downloadTemplate">
            下载导入模板
          </el-button>
        </div>

        <div class="import-upload">
          <el-upload
            ref="upload"
            :limit="1"
            accept=".xlsx,.xls"
            :headers="upload.headers"
            :action="upload.url"
            :disabled="upload.isUploading"
            :on-progress="handleFileUploadProgress"
            :on-success="handleFileSuccess"
            :on-error="handleFileError"
            :auto-upload="false"
            drag
          >
            <i class="el-icon-upload"></i>
            <div class="el-upload__text">将文件拖到此处，或<em>点击上传</em></div>
            <div class="el-upload__tip" slot="tip">只能上传xlsx/xls文件，且不超过5MB</div>
          </el-upload>
        </div>
      </div>

      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitFileForm" :loading="upload.isUploading">
          确认导入
        </el-button>
        <el-button @click="importVisible = false">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listFinishedProduct } from "@/api/basic/finished_product";
import { getToken } from "@/utils/auth";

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
      importVisible: false,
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
      },
      // 导入相关
      upload: {
        url: process.env.VUE_APP_BASE_API + "/basic/production_record/import",
        headers: { Authorization: "Bearer " + getToken() },
        isUploading: false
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
      this.tempSelectedProducts = [];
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
      for (var idx in selection) {
        this.tempSelectedProducts.push(selection[idx]);
      }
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
    },

    // 一键导入相关方法
    openImportDialog() {
      this.importVisible = true;
      this.resetUpload();
    },

    resetUpload() {
      this.upload.isUploading = false;
      this.$refs.upload && this.$refs.upload.clearFiles();
    },

    downloadTemplate() {
      this.download('basic/production_record/importTemplate', {}, `production_record_template_${new Date().getTime()}.xlsx`);
    },

    submitFileForm() {
      this.$refs.upload.submit();
    },

    handleFileUploadProgress(event, file, fileList) {
      this.upload.isUploading = true;
    },

    handleFileSuccess(response, file, fileList) {
      this.upload.isUploading = false;
      if (response.code === 200) {
        this.mergeImportedData(response.data);
        this.importVisible = false;
        this.resetUpload();
        // 不显示通用的"操作成功"提示，让详细的导入结果提示显示
      } else {
        this.$modal.msgError(response.msg || "导入失败");
      }
    },

    handleFileError(err, file, fileList) {
      this.upload.isUploading = false;
      this.$modal.msgError("导入失败，请检查文件格式");
    },

    mergeImportedData(importedData) {
      if (!importedData || !Array.isArray(importedData.items)) {
        return;
      }

      const { items, duplicateInfo, overrideInfo, notFoundCodes } = importedData;
      const overrideCodes = [];
      const newCodes = [];

      // 合并数据：导入的数据覆盖现有数据
      items.forEach(importedItem => {
        const existingIndex = this.selectedProducts.findIndex(item =>
          item.finishedProductCode === importedItem.finishedProductCode
        );

        if (existingIndex !== -1) {
          // 覆盖现有数据
          this.selectedProducts.splice(existingIndex, 1, importedItem);
          overrideCodes.push(importedItem.finishedProductCode);
        } else {
          // 新增数据
          this.selectedProducts.push(importedItem);
          newCodes.push(importedItem.finishedProductCode);
        }
      });

      // 显示提示信息
      this.showImportResult(duplicateInfo, overrideCodes, notFoundCodes, newCodes.length, overrideCodes.length);
    },

    showImportResult(duplicateInfo, overrideInfo, notFoundCodes, newCount, overrideCount) {
      let messages = [];
      let hasWarnings = false;

      // 添加成功统计信息
      if (newCount > 0 || overrideCount > 0) {
        let successMsg = `导入成功！`;
        if (newCount > 0) {
          successMsg += ` 新增 ${newCount} 个产成品`;
        }
        if (overrideCount > 0) {
          successMsg += `${newCount > 0 ? '，' : ' '}覆盖 ${overrideCount} 个产成品`;
        }
        messages.push(successMsg);
      }

      if (duplicateInfo && duplicateInfo.length > 0) {
        messages.push(`Excel中重复的产成品编码已去重：${duplicateInfo.join(', ')}`);
        hasWarnings = true;
      }

      if (notFoundCodes && notFoundCodes.length > 0) {
        messages.push(`未找到的产成品编码：${notFoundCodes.join(', ')}`);
        hasWarnings = true;
      }

      if (hasWarnings) {
        // 有警告信息时显示警告提示
        this.$modal.msgWarning(messages.join('\n'));
      } else {
        // 没有警告信息时显示成功提示
        this.$modal.msgSuccess(messages.join('\n') || "导入成功！");
      }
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

.import-content {
  padding: 10px 0;
}

.import-tips {
  margin-bottom: 20px;
}

.import-actions {
  text-align: center;
}

.import-upload {
  margin-top: 20px;
}
</style>
