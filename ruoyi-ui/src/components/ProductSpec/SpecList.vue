<template>
  <div class="spec-list">
    <!-- 头部插槽 -->
    <slot name="header"></slot>
    
    <!-- 操作按钮 -->
    <div class="spec-list-actions" v-if="showActions">
      <slot name="before-actions"></slot>
      <el-button 
        type="primary" 
        icon="el-icon-plus" 
        size="mini" 
        @click="handleAdd"
        v-if="canAdd">
        <slot name="add-button-text">添加</slot>
      </el-button>
      <el-button 
        type="danger" 
        icon="el-icon-delete" 
        size="mini" 
        @click="handleBatchDelete"
        v-if="canDelete && selectedSpecs.length > 0">
        <slot name="delete-button-text">删除</slot>
      </el-button>
      <slot name="actions"></slot>
    </div>
    
    <!-- 规格列表 -->
    <div class="spec-cards-container">
      <slot name="before-list" :specs="specList"></slot>
      <template v-if="specList.length > 0">
        <spec-card
          v-for="(spec, index) in specList"
          :key="index"
          :product="product"
          :spec="spec"
          :selectable="selectable"
          :selected="selectedSpecs.includes(index)"
          :editable="editable"
          :deletable="canDelete"
          :expandable="expandable"
          :show-params="showParams"
          :auto-calculate="autoCalculate"
          :all-fields-read-only="allFieldsReadOnly"
          :show-quantity="showQuantity"
          :show-total="showTotal"
          :show-remark="showRemark"
          @select="(val) => handleSelect(val, index)"
          @delete="() => handleDelete(index)"
          @name-change="(val) => handleNameChange(val, index)"
          @param-change="(param, value, spec) => handleParamChange(param, value, spec, index)"
          @formulas-calculated="(spec) => handleFormulasCalculated(spec, index)"
          ref="specCards">
          <template v-slot:header-actions>
            <slot name="spec-header-actions" :spec="spec" :index="index"></slot>
          </template>
          <template v-slot:footer>
            <slot name="spec-footer" :spec="spec" :index="index"></slot>
          </template>
          <template v-for="(_, name) in $slots" v-slot:[name]="slotData">
            <slot :name="name" v-bind="slotData || {}"></slot>
          </template>
        </spec-card>
      </template>
      
      <!-- 空状态 -->
      <div v-if="specList.length === 0" class="empty-placeholder">
        <slot name="empty">
          <el-empty :description="emptyText"></el-empty>
        </slot>
      </div>
      <slot name="after-list" :specs="specList"></slot>
    </div>
    
    <!-- 底部插槽 -->
    <slot name="footer"></slot>
  </div>
</template>

<script>
import SpecCard from './SpecCard';
import { getSpecModalFromProduct } from '@/utils/product/productUtils';

export default {
  name: "SpecList",
  components: {
    SpecCard
  },
  props: {
    // 产品数据
    product: {
      type: Object,
      required: true
    },
    // 规格列表
    specs: {
      type: Array,
      default: () => []
    },
    // 是否可选择
    selectable: {
      type: Boolean,
      default: false
    },
    // 是否可编辑
    editable: {
      type: Boolean,
      default: false
    },
    // 是否可添加
    canAdd: {
      type: Boolean,
      default: false
    },
    // 是否可删除
    canDelete: {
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
    // 是否显示操作按钮
    showActions: {
      type: Boolean,
      default: true
    },
    // 空状态文本
    emptyText: {
      type: String,
      default: '暂无规格数据'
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
    }
  },
  data() {
    return {
      // 本地规格列表
      specList: [],
      // 已选择的规格索引
      selectedSpecs: []
    };
  },
  watch: {
    // 监听规格列表变化
    specs: {
      handler(newVal) {
        if (newVal) {
          this.initSpecList();
        }
      },
      immediate: true,
      deep: true
    }
  },
  methods: {
    // 初始化规格列表
    initSpecList() {
      this.specList = [...this.specs];
      // 清空选择
      this.selectedSpecs = [];
    },
    // 处理添加规格
    handleAdd() {
      try {
        // 如果所有字段只读，不允许添加
        if (this.allFieldsReadOnly) {
          return;
        }
        
        // 创建新规格
        const newSpec = {
          name: '新规格',
          settle: '{}',
          settleList: {}
        };
        
        // 添加到列表
        this.specList.push(newSpec);
        
        // 触发添加事件
        this.$emit('add', newSpec, this.specList);
        
        // 自动选中新添加的规格
        const newIndex = this.specList.length - 1;
        this.handleSelect(true, newIndex);
      } catch (error) {
        console.error('添加规格失败:', error);
      }
    },
    // 处理选择规格
    handleSelect(selected, index) {
      if (selected) {
        // 添加到选中列表
        if (!this.selectedSpecs.includes(index)) {
          this.selectedSpecs.push(index);
        }
      } else {
        // 从选中列表移除
        const idx = this.selectedSpecs.indexOf(index);
        if (idx !== -1) {
          this.selectedSpecs.splice(idx, 1);
        }
      }
      
      // 触发选择事件
      this.$emit('select', this.selectedSpecs, this.specList);
    },
    // 处理删除规格
    handleDelete(index) {
      try {
        // 如果所有字段只读，不允许删除
        if (this.allFieldsReadOnly) {
          return;
        }
        
        // 获取要删除的规格
        const spec = this.specList[index];
        
        // 从列表中移除
        this.specList.splice(index, 1);
        
        // 更新选中列表
        const selectedIdx = this.selectedSpecs.indexOf(index);
        if (selectedIdx !== -1) {
          this.selectedSpecs.splice(selectedIdx, 1);
        }
        
        // 更新大于删除索引的选中项
        for (let i = 0; i < this.selectedSpecs.length; i++) {
          if (this.selectedSpecs[i] > index) {
            this.selectedSpecs[i]--;
          }
        }
        
        // 触发删除事件
        this.$emit('delete', spec, index, this.specList);
      } catch (error) {
        console.error('删除规格失败:', error);
      }
    },
    // 处理批量删除
    handleBatchDelete() {
      try {
        // 如果所有字段只读，不允许删除
        if (this.allFieldsReadOnly) {
          return;
        }
        
        // 排序选中索引（从大到小）
        const sortedIndices = [...this.selectedSpecs].sort((a, b) => b - a);
        
        // 获取要删除的规格
        const deletedSpecs = sortedIndices.map(index => this.specList[index]);
        
        // 从列表中移除
        sortedIndices.forEach(index => {
          this.specList.splice(index, 1);
        });
        
        // 清空选中列表
        this.selectedSpecs = [];
        
        // 触发批量删除事件
        this.$emit('batch-delete', deletedSpecs, this.specList);
      } catch (error) {
        console.error('批量删除规格失败:', error);
      }
    },
    // 处理名称变更
    handleNameChange(val, index) {
      try {
        // 如果所有字段只读，不处理名称变更
        if (this.allFieldsReadOnly) {
          return;
        }
        
        // 更新规格名称
        this.specList[index].name = val;
        
        // 触发名称变更事件
        this.$emit('name-change', val, this.specList[index], index, this.specList);
      } catch (error) {
        console.error('更新规格名称失败:', error);
      }
    },
    // 处理参数变更
    handleParamChange(param, value, spec, index) {
      // 如果所有字段只读，不处理参数变更
      if (this.allFieldsReadOnly) {
        return;
      }
      
      // 触发参数变更事件
      this.$emit('param-change', param, value, spec, index, this.specList);
    },
    // 处理公式计算完成
    handleFormulasCalculated(spec, index) {
      // 触发公式计算完成事件
      this.$emit('formulas-calculated', spec, index, this.specList);
    },
    // 手动触发计算
    triggerCalculate(index) {
      if (this.$refs.specCards && this.$refs.specCards[index]) {
        this.$refs.specCards[index].triggerCalculate();
      }
    },
    // 触发所有规格计算
    triggerCalculateAll() {
      if (this.$refs.specCards) {
        this.$refs.specCards.forEach(card => {
          if (card && card.triggerCalculate) {
            card.triggerCalculate();
          }
        });
      }
    },
    // 获取当前规格列表
    getSpecList() {
      return [...this.specList];
    },
    // 获取选中的规格
    getSelectedSpecs() {
      return this.selectedSpecs.map(index => this.specList[index]);
    },
    // 更新布局
    updateLayout() {
      // 强制更新组件重新渲染
      this.$forceUpdate();
      
      // 延迟操作，确保DOM已更新
      this.$nextTick(() => {
        // 更新SpecCard组件布局
        if (this.$refs.specCards) {
          this.$refs.specCards.forEach(card => {
            if (card && card.$el) {
              // 触发布局计算，如果有需要
              if (typeof card.triggerCalculate === 'function') {
                card.triggerCalculate();
              }
            }
          });
        }
        // 触发布局更新完成事件
        this.$emit('layout-updated');
      });
    }
  }
};
</script>

<style scoped>
.spec-list {
  margin-bottom: 20px;
}

.spec-list-actions {
  margin-bottom: 15px;
}

.spec-cards-container {
  margin-top: 10px;
}

.empty-placeholder {
  margin: 20px 0;
}
</style> 