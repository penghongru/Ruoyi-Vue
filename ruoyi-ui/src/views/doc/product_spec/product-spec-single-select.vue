<template>
  <el-dialog title="选择现货产品" :visible.sync="dialog.open" width="80vw" append-to-body>
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="产品名称" prop="productName">
        <el-input
          v-model="queryParams.productName"
          placeholder="请输入产品名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="规格" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="请输入规格名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-table v-loading="loading" :data="productSpecList" @row-click="onSelectProduct" height="450px" border>
      <el-table-column label="产品名称" align="center" prop="productName" width="150"/>
      <el-table-column label="规格名称" align="center" prop="name" width="150"/>
      <el-table-column label="规格参数" align="center" min-width="300">
        <template slot-scope="scope">
          <div v-if="scope.row.settle" class="spec-params-container">
            <template v-if="isValidJson(scope.row.settle)">
              <el-tag 
                v-for="(value, key) in parseJson(scope.row.settle)" 
                :key="key"
                size="small"
                class="spec-param-tag"
                :style="{ backgroundColor: getRandomLightColor(key) }">
                {{ key }}: {{ value }}
              </el-tag>
            </template>
            <span v-else>{{ scope.row.settle }}</span>
          </div>
          <span v-else>-</span>
        </template>
      </el-table-column>
      <el-table-column label="价格" align="center" prop="price">
        <template slot-scope="scope">
          <span class="price-display">¥ {{ scope.row._price || '0.00' }}</span>
        </template>
      </el-table-column>
      <el-table-column label="重量" align="center" prop="unitWeight">
        <template slot-scope="scope">
          <span>{{ scope.row._weight || '0' }} kg</span>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark" min-width="150"/>
      <el-table-column label="操作" align="center" width="100">
        <template slot-scope="scope">
          <el-button size="mini" type="primary" @click.stop="onSelectProduct(scope.row)">选择</el-button>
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
</template>

<script>
import { listProduct_spec } from "@/api/doc/product_spec";
import { getProduct } from "@/api/doc/product";
import Pagination from "@/components/Pagination";

export default {
  components: {
    Pagination
  },
  data() {
    return {
      dialog: {
        open: false,
      },
      callback: null,
      // 遮罩层
      loading: false,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 产品规格列表
      productSpecList: [],
      // 产品信息缓存
      productMap: {},
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        productName: null,
        name: null,
      }
    }
  },
  methods: {
    startSelect(callback) {
      this.callback = callback;
      this.dialog.open = true;
      this.getList();
    },
    onSelectProduct(row) {
      this.callback(row);
      this.dialog.open = false;
    },
    /** 查询产品规格列表 */
    async getList() {
      this.loading = true;
      try {
        const response = await listProduct_spec(this.queryParams);
        this.productSpecList = response.rows;
        this.total = response.total;
        
        // 确保在初始化完成后才结束loading状态
        await this.initSpecValues();
      } catch(error) {
        console.error('获取规格列表失败:', error);
      } finally {
        this.loading = false;
      }
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.queryParams = {
        pageNum: 1,
        pageSize: 10,
        productName: null,
        name: null,
      };
      this.getList();
    },
    // 重置表单
    resetForm(formRef) {
      if (this.$refs[formRef]) {
        this.$refs[formRef].resetFields();
      }
    },
    // 判断是否为有效的JSON字符串
    isValidJson(str) {
      if (typeof str !== 'string') return false;
      try {
        const obj = JSON.parse(str);
        return typeof obj === 'object' && obj !== null;
      } catch (e) {
        return false;
      }
    },
    // 解析JSON字符串
    parseJson(str) {
      try {
        return JSON.parse(str);
      } catch (e) {
        return {};
      }
    },
    // 根据文本生成随机浅色背景色
    getRandomLightColor(text) {
      if (!text) return '#f0f0f0';
      
      // 使用文本的哈希值生成固定颜色
      let hash = 0;
      for (let i = 0; i < text.length; i++) {
        hash = text.charCodeAt(i) + ((hash << 5) - hash);
      }
      
      // 确保生成的是浅色调
      const h = Math.abs(hash) % 360;
      const s = 25 + Math.abs(hash) % 20; // 低饱和度
      const l = 80 + Math.abs(hash) % 15; // 高亮度
      
      return `hsl(${h}, ${s}%, ${l}%)`;
    },
    // 获取产品规格模板信息
    async getProductSpecTemplate(productId) {
      try {
        // 检查是否已经有缓存的产品信息
        if (this.productMap && this.productMap[productId]) {
          return this.productMap[productId];
        }

        // 如果没有缓存，则请求API获取产品信息
        const response = await getProduct(productId);
        if (response.code === 200 && response.data) {
          // 缓存产品信息
          if (!this.productMap) {
            this.productMap = {};
          }
          this.productMap[productId] = response.data;
          return response.data;
        } else {
          this.$message.error('获取产品信息失败');
          return null;
        }
      } catch (error) {
        console.error('获取产品信息失败:', error);
        this.$message.error('获取产品信息失败');
        return null;
      }
    },
    // 初始化规格价格和重量
    async initSpecValues() {
      const productIds = [...new Set(this.productSpecList.map(item => item.productId))];
      
      // 预先加载所有产品信息
      const productPromises = productIds.map(id => this.getProductSpecTemplate(id));
      await Promise.all(productPromises);
      
      // 处理每个规格
      for (const row of this.productSpecList) {
        try {
          // 获取价格和重量，使用this.$set确保响应式
          const price = await this.calculateSpecValue(row, 'price');
          const weight = await this.calculateSpecValue(row, 'weight');
          this.$set(row, '_price', price);
          this.$set(row, '_weight', weight);
        } catch (error) {
          console.error('初始化规格值失败:', error);
          this.$set(row, '_price', '0.00');
          this.$set(row, '_weight', '0');
        }
      }
    },
    
    // 计算规格的特定值
    async calculateSpecValue(row, fieldType) {
      try {
        // 获取产品信息
        const productInfo = this.productMap[row.productId];
        if (!productInfo || !productInfo.specModal) {
          console.log(`未找到产品信息或规格模板，productId: ${row.productId}`);
          return fieldType === 'price' ? '0.00' : '0';
        }
        
        // 解析规格参数(settle)
        let settleData;
        try {
          settleData = typeof row.settle === 'string'
            ? JSON.parse(row.settle)
            : row.settle;
        } catch (e) {
          console.log(`解析规格参数失败: ${e.message}`);
          return fieldType === 'price' ? '0.00' : '0';
        }
        
        // 解析规格模板(specModal)
        let specModalData;
        try {
          specModalData = typeof productInfo.specModal === 'string'
            ? JSON.parse(productInfo.specModal)
            : productInfo.specModal;
        } catch (e) {
          console.log(`解析规格模板失败: ${e.message}`);
          return fieldType === 'price' ? '0.00' : '0';
        }
        
        // 直接获取字段名
        const fieldName = fieldType === 'price' 
          ? specModalData.priceField
          : specModalData.weightField;
          
        console.log(`${fieldType}字段名: ${fieldName}`);
        
        // 从规格参数中获取对应字段值
        if (fieldName && settleData && settleData[fieldName] !== undefined) {
          const value = parseFloat(settleData[fieldName]) || 0;
          console.log(`找到${fieldType}值: ${value}, 来自字段: ${fieldName}`);
          return value.toFixed(2);
        }
        
        // 如果未找到对应字段值，则返回默认值
        console.log(`未找到${fieldType}字段值`);
        return fieldType === 'price' ? '0.00' : '0';
      } catch (e) {
        console.error(`计算${fieldType}值失败:`, e);
      }
      
      return fieldType === 'price' ? '0.00' : '0';
    },
    // 获取规格价格 - 使用缓存值
    getSpecPrice(row) {
      return row._price || '0.00';
    },
    // 获取规格重量 - 使用缓存值
    getSpecWeight(row) {
      return row._weight || '0';
    }
  }
}
</script>

<style scoped>
.spec-params-container {
  display: flex;
  flex-wrap: wrap;
  gap: 4px;
  justify-content: center;
  padding: 0 8px;
}

.spec-param-tag {
  margin: 2px;
  border-radius: 4px;
}

.price-display {
  font-weight: bold;
  color: #67C23A;
}
</style>
