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

    <div class="product-specs">
      <el-collapse v-model="activeSpecs">
        <el-collapse-item 
          :title="`产品规格列表 (${product.specList ? product.specList.length : 0}个规格)`"
          :name="collapseName">
          <div v-if="product.specList && product.specList.length > 0">
            <el-row :gutter="10" class="mb8">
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
                  <h4>{{ product.productName }} - 规格列表</h4>
                </div>
              </template>
            </spec-list>
          </div>
        </el-collapse-item>
      </el-collapse>
    </div>
  </el-card>
</template>

<script>
import SpecList from '@/components/ProductSpec/SpecList';
import { isAddSpecVisible } from '@/views/order/order/component_visible';

export default {
  name: 'ProductCard',
  
  components: {
    SpecList
  },
  
  props: {
    // 产品对象
    product: {
      type: Object,
      required: true
    },
    // 产品在列表中的索引
    index: {
      type: Number,
      required: true
    },
    // 订单类型
    orderType: {
      type: String,
      default: '现货'
    },
    // 当前活动的规格面板
    activeNames: {
      type: Array,
      default: () => []
    }
  },
  
  data() {
    return {
      activeSpecs: this.activeNames
    };
  },
  
  computed: {
    collapseName() {
      return `spec-${this.index}`;
    }
  },
  
  watch: {
    activeNames(val) {
      this.activeSpecs = val;
    },
    activeSpecs(val) {
      this.$emit('update:activeNames', val);
    }
  },
  
  methods: {
    // 移除产品
    onRemoveProduct() {
      this.$emit('remove-product', this.index);
    },
    
    // 添加规格
    onAddSpec() {
      this.$emit('add-spec', this.product);
    },
    
    // 删除规格
    onDeleteSpec(spec) {
      this.$emit('delete-spec', { product: this.product, spec });
    },
    
    // 规格参数变更
    onSpecParamChange(spec, field) {
      this.$emit('spec-param-change', { product: this.product, spec, field });
    },
    
    // 判断是否显示添加规格按钮
    isAddSpecVisible(orderType) {
      return isAddSpecVisible(orderType);
    }
  }
};
</script>

<style scoped>
.product-card {
  width: 100%;
  margin-bottom: 20px;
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

.product-specs {
  margin-top: 10px;
}

.spec-header-title {
  padding: 10px 0;
}

.spec-header-title h4 {
  margin: 0;
  color: #303133;
}
</style> 