<template>
  <el-card class="product-card" shadow="hover">
    <div slot="header" class="product-card-header">
      <span class="product-name">{{ product.productName }}</span>
      <el-button 
        type="danger" 
        icon="el-icon-delete" 
        size="mini" 
        circle
        @click="onRemoveProduct"></el-button>
    </div>

    <div>
      <div>
        <div v-if="product.specList && product.specList.length > 0">
          <el-row :gutter="10" class="mb5">
            <el-col :span="1.5">
              <el-button 
                type="primary" 
                size="mini" 
                icon="el-icon-plus"
                @click="onAddSpec" 
                v-if="isAddSpecVisible(orderType)">添加规格</el-button>
            </el-col>
          </el-row>

          <!-- 规格列表组件 -->
          <spec-list 
            :product="product"
            :specs="product.specList"
            :spec-modals="product.specModals"
            :order-type="orderType"
            :can-delete="orderType !== '现货'"
            @spec-param-change="onSpecParamChange"
            @delete-spec="onDeleteSpec"
            @add-spec="onAddSpec"
            ref="specLists">
            <!-- 自定义头部 -->
            <template #header>
              <div class="spec-header-title">
                <!-- 删除产品名称和规格列表标题 -->
              </div>
            </template>
          </spec-list>
        </div>
      </div>
    </div>
  </el-card>
</template>

<script>
import SpecList from '@/components/ProductSpec/SpecList';
import { addSpecVisible } from '@/views/order/order/component_visible';

export default {
  name: 'ProductCard',
  
  components: {
    SpecList
  },
  
  props: {
    product: {
      type: Object,
      required: true
    },
    index: {
      type: Number,
      required: true
    },
    orderType: {
      type: String,
      default: '现货'
    }
  },
  
  data() {
    return {
      // 移除 activeSpecs
    };
  },
  
  // 移除不再需要的computed

  // 移除不再需要的watch

  methods: {
    // 移除产品
    onRemoveProduct() {
      this.$emit('remove-product', this.index);
    },
    
    // 添加规格
    onAddSpec() {
      this.$emit('add-spec', this.index);
    },
    
    // 删除规格
    onDeleteSpec(spec) {
      this.$emit('delete-spec', { productIndex: this.index, specIndex: spec.id });
    },
    
    // 规格参数变更
    onSpecParamChange(spec, field) {
      this.$emit('spec-param-change', { productIndex: this.index, specIndex: spec.id, params: field });
    },
    
    // 判断是否显示添加规格按钮
    isAddSpecVisible(orderType) {
      return addSpecVisible(orderType);
    }
  }
};
</script>

<style scoped>
.product-card {
  width: 100%;
}

.product-card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.product-name {
  font-size: 16px;
  font-weight: bold;
}

.product-specs-header {
  padding: 8px 0;
  border-bottom: 1px solid #EBEEF5;
  margin-bottom: 5px;
}

.specs-title {
  font-size: 14px;
  font-weight: bold;
  color: #303133;
}

.spec-header-title {
  padding: 5px 0;
}

.spec-header-title h4 {
  margin: 0;
  color: #303133;
}

/* 添加规格按钮下方间距缩小 */
.mb5 {
  margin-bottom: 5px !important;
}

</style> 