<template>
  <div class="fqc-product-selector">
    <el-button type="primary" icon="el-icon-plus" @click="openSelector">选择产成品</el-button>
    <el-button type="default" icon="el-icon-setting" @click="openPresetConfig" style="margin-left: 10px;">不良原因配置</el-button>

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
      <el-table-column label="不良原因" width="180" align="center">
        <template slot-scope="scope">
          <el-select
            v-model="scope.row.defectReason"
            placeholder="请选择不良原因"
            size="mini"
            style="width: 160px"
            clearable
          >
            <el-option
              v-for="item in presetItems"
              :key="item"
              :label="item"
              :value="item"
            />
          </el-select>
        </template>
      </el-table-column>
      <el-table-column label="不良数量" width="140" align="center">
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
      <el-table-column label="总数量" width="140" align="center">
        <template slot-scope="scope">
          <el-input-number
            v-model="scope.row.totalValue"
            :min="0.01"
            :precision="2"
            size="mini"
            style="width: 120px"
          />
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
      </el-table>

      <pagination
        v-show="total > 0"
        :total="total"
        :page.sync="queryParams.pageNum"
        :limit.sync="queryParams.pageSize"
        @pagination="getProductList"
      />

      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="confirmSelection" :loading="confirmLoading">确 定</el-button>
        <el-button @click="selectorVisible = false">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 不良原因配置对话框 -->
    <el-dialog
      title="不良原因配置"
      :visible.sync="presetConfigVisible"
      width="600px"
      append-to-body
    >
      <el-form label-width="100px">
        <el-form-item label="预设项列表">
          <div v-for="(item, index) in editPresetItems" :key="index" style="margin-bottom: 10px;">
            <el-input
              v-model="editPresetItems[index]"
              placeholder="请输入不良原因"
              style="width: 400px; margin-right: 10px;"
            />
            <el-button
              type="danger"
              icon="el-icon-delete"
              size="mini"
              @click="removePresetItem(index)"
            />
          </div>
          <el-button
            type="primary"
            icon="el-icon-plus"
            size="mini"
            @click="addPresetItem"
          >
            添加预设项
          </el-button>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="savePresetConfig" :loading="presetSaveLoading">保 存</el-button>
        <el-button @click="presetConfigVisible = false">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listFinishedProduct } from "@/api/basic/finished_product";
import { getCurrentTenantPresetItems, saveOrUpdateCurrentTenantPreset } from "@/api/basic/defect_reason_preset";

export default {
  name: "FqcProductSelector",
  props: {
    value: {
      type: Array,
      default: () => []
    }
  },
  data() {
    return {
      // 已选择的产成品列表
      selectedProducts: [],
      // 产成品选择对话框
      selectorVisible: false,
      // 产成品列表
      productList: [],
      // 加载状态
      loading: false,
      // 确认按钮加载状态
      confirmLoading: false,
      // 总条数
      total: 0,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        code: null,
        name: null
      },
      // 临时选中的产成品
      tempSelection: [],
      // 不良原因预设项列表
      presetItems: [],
      // 不良原因配置对话框
      presetConfigVisible: false,
      // 编辑中的预设项列表
      editPresetItems: [],
      // 预设项保存加载状态
      presetSaveLoading: false
    };
  },
  watch: {
    value: {
      handler(val) {
        // 避免死循环：只在外部值真正改变时才更新内部状态
        const valStr = JSON.stringify(val || []);
        const currentStr = JSON.stringify(this.selectedProducts || []);
        if (valStr !== currentStr) {
          if (val && val.length > 0) {
            this.selectedProducts = JSON.parse(JSON.stringify(val));
          } else {
            this.selectedProducts = [];
          }
        }
      },
      immediate: true,
      deep: true
    },
    selectedProducts: {
      handler(val) {
        // 避免死循环：只在内部值真正改变时才emit
        const valStr = JSON.stringify(val || []);
        const propStr = JSON.stringify(this.value || []);
        if (valStr !== propStr) {
          this.$emit('input', val);
        }
      },
      deep: true
    }
  },
  created() {
    // 加载不良原因预设项
    this.loadPresetItems();
  },
  methods: {
    // 加载不良原因预设项
    loadPresetItems() {
      getCurrentTenantPresetItems().then(response => {
        this.presetItems = response.data || [];
      });
    },
    // 打开产成品选择器
    openSelector() {
      this.selectorVisible = true;
      this.getProductList();
    },
    // 打开不良原因配置对话框
    openPresetConfig() {
      this.editPresetItems = [...this.presetItems];
      this.presetConfigVisible = true;
    },
    // 添加预设项
    addPresetItem() {
      this.editPresetItems.push('');
    },
    // 删除预设项
    removePresetItem(index) {
      this.editPresetItems.splice(index, 1);
    },
    // 保存预设项配置
    savePresetConfig() {
      // 过滤掉空字符串
      const items = this.editPresetItems.filter(item => item && item.trim() !== '');

      if (items.length === 0) {
        this.$modal.msgWarning('请至少添加一个预设项');
        return;
      }

      this.presetSaveLoading = true;
      saveOrUpdateCurrentTenantPreset(items).then(response => {
        this.$modal.msgSuccess('保存成功');
        this.presetItems = items;
        this.presetConfigVisible = false;
      }).finally(() => {
        this.presetSaveLoading = false;
      });
    },

    // 获取产成品列表
    getProductList() {
      this.loading = true;
      listFinishedProduct(this.queryParams).then(response => {
        this.productList = response.rows;
        this.total = response.total;
        this.loading = false;

        // 恢复已选中状态
        this.$nextTick(() => {
          this.productList.forEach(product => {
            const isSelected = this.selectedProducts.some(
              selected => selected.finishedProductId === product.id
            );
            if (isSelected) {
              this.$refs.productTable.toggleRowSelection(product, true);
            }
          });
        });
      });
    },

    // 重置查询
    resetQuery() {
      this.queryParams = {
        pageNum: 1,
        pageSize: 10,
        code: null,
        name: null
      };
      this.getProductList();
    },

    // 处理选择变化
    handleSelectionChange(selection) {
      this.tempSelection = selection;
    },

    // 确认选择
    confirmSelection() {
      if (this.confirmLoading) {
        return; // 防止重复点击
      }

      if (this.tempSelection.length === 0) {
        this.$modal.msgWarning('请至少选择一个产成品');
        return;
      }

      this.confirmLoading = true;

      try {
        // 创建新数组，避免直接修改导致watch触发问题
        const newProducts = [...this.selectedProducts];

        // 将选中的产成品添加到已选列表
        this.tempSelection.forEach(product => {
          const exists = newProducts.some(
            item => item.finishedProductId === product.id
          );

          if (!exists) {
            newProducts.push({
              finishedProductId: product.id,
              finishedProductCode: product.code,
              finishedProductName: product.name,
              spec: product.spec || '',
              defectReason: null,
              quantity: 1,
              totalValue: 1
            });
          }
        });

        // 使用 $nextTick 确保DOM更新完成后再关闭对话框
        this.$nextTick(() => {
          this.selectedProducts = newProducts;
          this.selectorVisible = false;
          this.confirmLoading = false;
        });
      } catch (error) {
        console.error('确认选择失败:', error);
        this.confirmLoading = false;
        this.$modal.msgError('操作失败，请重试');
      }
    },

    // 数量变化处理
    handleQuantityChange(row) {
      // FQC不需要计算小计，只需要确保数量有效
      if (!row.quantity || row.quantity <= 0) {
        row.quantity = 1;
      }
    },

    // 删除产成品
    removeProduct(index) {
      this.selectedProducts.splice(index, 1);
    }
  }
};
</script>

<style scoped>
.fqc-product-selector {
  width: 100%;
}

.total-summary {
  margin-top: 15px;
  padding: 15px;
  background-color: #f5f7fa;
  border-radius: 4px;
}

.total-info {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.total-label {
  font-size: 14px;
  color: #606266;
}
</style>

