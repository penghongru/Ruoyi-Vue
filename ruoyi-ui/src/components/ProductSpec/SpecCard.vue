<template>
  <el-card class="spec-card" shadow="hover" :class="customClass">
    <div slot="header" class="spec-card-header">
      <div class="spec-card-header-left">
        <slot name="header-left-prefix"></slot>
        <el-checkbox 
          v-if="selectable" 
          :value="selected" 
          @change="handleSelect">
        </el-checkbox>
        <slot name="before-name">
          <span class="header-name-label">规格:</span>
        </slot>
        <el-input
          v-if="editable"
          v-model="specData.name"
          placeholder="请输入规格名称"
          size="mini"
          class="header-name-input"
          @input="handleNameChange">
        </el-input>
        <span v-else class="spec-name">{{ specData.name }}</span>
        <slot name="after-name"></slot>
      </div>
      <div class="spec-card-header-right">
        <slot name="header-actions"></slot>
        <el-button
          v-if="deletable"
          type="danger"
          icon="el-icon-delete"
          circle
          size="mini"
          @click="handleDelete">
        </el-button>
      </div>
    </div>
    
    <slot name="before-content" :spec="specData"></slot>
    
    <!-- 规格参数表单 -->
    <spec-param-form
      v-if="showParams"
      :product="product"
      :spec="specData"
      :is-read-only="!editable"
      :all-fields-read-only="allFieldsReadOnly"
      :auto-calculate="autoCalculate"
      :show-quantity="showQuantity"
      :show-total="showTotal"
      :show-remark="showRemark"
      :order-type="orderType"
      @param-change="handleParamChange"
      @formulas-calculated="handleFormulasCalculated"
      @count-change="handleCountChange"
      @total-amount-change="handleTotalAmountChange"
      ref="specParamForm">
      <template v-for="(_, name) in $slots" v-slot:[name]="slotData">
        <slot :name="`param-${name}`" v-bind="slotData || {}"></slot>
      </template>
    </spec-param-form>
    
    <!-- 规格信息摘要 -->
    <div v-else class="spec-summary">
      <slot name="before-summary" :spec="specData"></slot>
      <div class="summary-item" v-if="priceValue !== null">
        <slot name="price-label">
          <span class="summary-label">价格:</span>
        </slot>
        <slot name="price-value">
          <span class="summary-value">{{ priceValue }}</span>
        </slot>
      </div>
      <div class="summary-item" v-if="weightValue !== null">
        <slot name="weight-label">
          <span class="summary-label">重量:</span>
        </slot>
        <slot name="weight-value">
          <span class="summary-value">{{ weightValue }}</span>
        </slot>
      </div>
      <div class="summary-item" v-if="volumeValue !== null">
        <slot name="volume-label">
          <span class="summary-label">体积:</span>
        </slot>
        <slot name="volume-value">
          <span class="summary-value">{{ volumeValue }}</span>
        </slot>
      </div>
      <slot name="summary-extra" :spec="specData"></slot>
      <el-button 
        v-if="expandable" 
        type="text" 
        @click="toggleExpand">
        {{ expanded ? '收起详情' : '查看详情' }}
      </el-button>
      <slot name="after-summary" :spec="specData"></slot>
    </div>
    
    <!-- 展开的详细信息 -->
    <div v-if="expanded && !showParams" class="spec-details">
      <slot name="before-details" :spec="specData"></slot>
      <spec-param-form
        :product="product"
        :spec="specData"
        :is-read-only="true"
        :all-fields-read-only="allFieldsReadOnly"
        :auto-calculate="false">
      </spec-param-form>
      <slot name="after-details" :spec="specData"></slot>
    </div>
    
    <slot name="after-content" :spec="specData"></slot>
    
    <!-- 底部插槽 -->
    <div class="spec-card-footer">
      <slot name="footer" :spec="specData"></slot>
    </div>
  </el-card>
</template>

<script>
import SpecParamForm from './SpecParamForm';
import { getSpecFieldValue, getSpecModalFromProduct } from '@/utils/product/productUtils';

export default {
  name: "SpecCard",
  components: {
    SpecParamForm
  },
  props: {
    // 产品数据
    product: {
      type: Object,
      required: true
    },
    // 规格数据
    spec: {
      type: Object,
      required: true
    },
    // 是否可选择
    selectable: {
      type: Boolean,
      default: false
    },
    // 是否已选中
    selected: {
      type: Boolean,
      default: false
    },
    // 是否可编辑
    editable: {
      type: Boolean,
      default: false
    },
    // 是否可删除
    deletable: {
      type: Boolean,
      default: false
    },
    // 是否可展开
    expandable: {
      type: Boolean,
      default: false
    },
    // 是否显示参数表单
    showParams: {
      type: Boolean,
      default: true
    },
    // 是否自动计算公式
    autoCalculate: {
      type: Boolean,
      default: true
    },
    // 是否所有字段都只读（用于现货产品）
    allFieldsReadOnly: {
      type: Boolean,
      default: false
    },
    // 自定义类名
    customClass: {
      type: String,
      default: ''
    },
    // 是否显示数量字段
    showQuantity: {
      type: Boolean,
      default: true
    },
    // 是否显示总价字段
    showTotal: {
      type: Boolean,
      default: true
    },
    // 是否显示备注字段
    showRemark: {
      type: Boolean,
      default: true
    },
    // 订单类型
    orderType: {
      type: String,
      default: '现货'
    }
  },
  data() {
    return {
      // 本地规格数据
      specData: {},
      // 是否展开详情
      expanded: false,
      // 特殊字段名称
      specialFields: {
        price: '',
        weight: '',
        volume: ''
      }
    };
  },
  computed: {
    // 价格值
    priceValue() {
      return getSpecFieldValue(this.product, this.specData, 'price');
    },
    // 重量值
    weightValue() {
      return getSpecFieldValue(this.product, this.specData, 'weight');
    },
    // 体积值
    volumeValue() {
      return getSpecFieldValue(this.product, this.specData, 'volume');
    }
  },
  watch: {
    // 监听规格数据变化
    spec: {
      handler(newVal) {
        if (newVal) {
          this.initSpecData();
        }
      },
      immediate: true,
      deep: true
    },
    // 监听产品数据变化
    product: {
      handler(newVal) {
        if (newVal) {
          this.initSpecialFields();
        }
      },
      immediate: true,
      deep: true
    }
  },
  methods: {
    // 初始化规格数据
    initSpecData() {
      this.specData = { ...this.spec };
    },
    // 初始化特殊字段
    initSpecialFields() {
      try {
        const specModal = getSpecModalFromProduct(this.product);
        this.specialFields = {
          price: specModal.priceField || '',
          weight: specModal.weightField || '',
          volume: specModal.volumeField || ''
        };
      } catch (error) {
        console.error('初始化特殊字段失败:', error);
      }
    },
    // 处理选择
    handleSelect(val) {
      this.$emit('select', val, this.specData);
    },
    // 处理删除
    handleDelete() {
      this.$emit('delete', this.specData);
    },
    // 处理名称变更
    handleNameChange(val) {
      // 如果所有字段只读，不处理名称变更
      if (this.allFieldsReadOnly) {
        return;
      }
      this.$emit('name-change', val, this.specData);
    },
    // 处理参数变更
    handleParamChange(param, value, spec) {
      this.$emit('param-change', param, value, spec);
    },
    // 处理公式计算完成
    handleFormulasCalculated(spec) {
      this.$emit('formulas-calculated', spec);
    },
    // 切换展开状态
    toggleExpand() {
      this.expanded = !this.expanded;
    },
    // 手动触发计算
    triggerCalculate() {
      if (this.$refs.specParamForm) {
        this.$refs.specParamForm.triggerCalculate();
      }
    },
    // 获取当前规格数据
    getSpecData() {
      return { ...this.specData };
    },
    // 处理数量变更
    handleCountChange(count, spec) {
      this.$emit('count-change', count, spec);
    },
    // 处理总金额变更
    handleTotalAmountChange(totalAmount, spec) {
      this.$emit('total-amount-change', totalAmount, spec);
    }
  }
};
</script>

<style scoped>
.spec-card {
  margin-bottom: 5px;
}

.spec-card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding-bottom: 5px;
}

.spec-card-header-left {
  display: flex;
  align-items: center;
}

.header-name-label {
  margin: 0 10px;
  font-weight: bold;
}

.header-name-input {
  width: 200px;
}

.spec-name {
  font-weight: bold;
  margin-left: 5px;
}

.spec-summary {
  display: flex;
  flex-wrap: wrap;
  margin-bottom: 10px;
}

.summary-item {
  margin-right: 20px;
  margin-bottom: 5px;
}

.summary-label {
  font-weight: bold;
  margin-right: 5px;
}

.spec-details {
  margin-top: 8px;
  padding-top: 8px;
  border-top: 1px dashed #dcdfe6;
}

.spec-card-footer {
  margin-top: 2px;
}
</style> 