<template>
  <div class="product-list">
    <!-- 工具栏 -->
    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5" v-if="orderType === '定制'">
        <el-button 
          type="primary" 
          icon="el-icon-plus" 
          size="mini"
          @click="selectCustomizedProduct">选择定制产品</el-button>
      </el-col>
      <el-col :span="1.5" v-if="orderType === '现货'">
        <el-button 
          type="primary" 
          icon="el-icon-plus" 
          size="mini"
          @click="selectSpotProduct">选择现货产品</el-button>
      </el-col>
    </el-row>

    <!-- 产品卡片列表 -->
    <div class="product-cards-container">
      <product-card
        v-for="(product, productIndex) in productList" 
        :key="'product-' + productIndex"
        :product="product"
        :index="productIndex"
        :order-type="orderType"
        :active-names.sync="activeSpecs"
        @remove-product="removeProduct"
        @add-spec="$emit('add-spec', $event)"
        @delete-spec="$emit('delete-spec', $event)"
        @spec-param-change="$emit('spec-param-change', $event)">
      </product-card>
    </div>
    
    <!-- 引用产品选择组件 -->
    <product-single-select ref="productSingleSelect"></product-single-select>
    <product-spec-single-select ref="productSpecSingleSelect"></product-spec-single-select>
  </div>
</template>

<script>
import ProductCard from './ProductCard';
import ProductSingleSelect from '@/views/doc/product/product-single-select.vue';
import ProductSpecSingleSelect from '@/views/doc/product_spec/product-spec-single-select.vue';

export default {
  name: 'ProductList',
  
  components: {
    ProductCard,
    ProductSingleSelect,
    ProductSpecSingleSelect
  },
  
  props: {
    // 产品列表
    value: {
      type: Array,
      default: () => []
    },
    // 订单类型
    orderType: {
      type: String,
      default: '现货'
    }
  },
  
  data() {
    return {
      productList: this.value,
      activeSpecs: []
    };
  },
  
  watch: {
    value: {
      handler(val) {
        if (val) {
          this.productList = val;
        }
      },
      immediate: true,
      deep: true
    },
    productList: {
      handler(val) {
        this.$emit('input', val);
      },
      deep: true
    }
  },
  
  methods: {
    // 选择现货产品
    selectSpotProduct() {
      this.$emit('select-spot-product');
    },
    
    // 选择定制产品
    selectCustomizedProduct() {
      this.$emit('select-customized-product');
    },
    
    // 移除产品
    removeProduct(productIndex) {
      this.$confirm('确认删除该产品及其所有规格?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.productList.splice(productIndex, 1);
        // 从activeSpecs中移除该产品的折叠面板
        this.activeSpecs = this.activeSpecs.filter(name => name !== 'spec-' + productIndex);
        // 重新调整后续产品的折叠面板索引
        this.activeSpecs = this.activeSpecs.map(name => {
          const parts = name.split('-');
          const index = parseInt(parts[1]);
          if (index > productIndex) {
            return 'spec-' + (index - 1);
          }
          return name;
        });
        this.$emit('product-removed', productIndex);
      }).catch(() => {});
    },
    
    // 获取产品选择组件的引用
    getProductSingleSelectRef() {
      return this.$refs.productSingleSelect;
    },
    
    // 获取产品规格选择组件的引用
    getProductSpecSingleSelectRef() {
      return this.$refs.productSpecSingleSelect;
    }
  }
};
</script>

<style scoped>
.product-list {
  margin-bottom: 20px;
}

.product-cards-container {
  display: flex;
  flex-direction: column;
  gap: 20px;
  margin-top: 20px;
}
</style> 