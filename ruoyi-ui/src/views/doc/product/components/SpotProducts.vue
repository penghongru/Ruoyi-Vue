<template>
  <div class="spot-products-container">
    <el-alert
      title="现货产品管理"
      type="info"
      description="在这里管理该产品的具体规格的现货产品信息"
      show-icon
      :closable="false"
      style="margin-bottom: 20px;"
    />

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" icon="el-icon-plus" size="mini" @click="handleAddProductSpec">添加现货产品</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" icon="el-icon-delete" size="mini" @click="handleDeleteProductSpec">删除现货产品</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="info" icon="el-icon-view" size="mini" @click="showDependencyDetails">查看公式依赖</el-button>
      </el-col>
    </el-row>

    <!-- 卡片式现货产品列表 -->
    <el-row :gutter="20">
      <el-col v-for="(productSpec, index) in productSpecList" :key="index" :span="8" style="margin-bottom: 20px;">
        <el-card 
          shadow="hover" 
          :class="{'product-card-selected': checkedProductSpec.includes(productSpec.index)}" 
          @click.native="toggleProductSpecSelection(productSpec)"
        >
          <i class="el-icon-close product-delete-icon" @click.stop="deleteProductSpec(index)" />
          <div slot="header" class="clearfix">
            <el-input v-model="productSpec.name" placeholder="请输入规格名称" style="width: calc(100% - 200px);" />
            <el-select 
              v-model="productSpec.status" 
              placeholder="状态" 
              size="mini" 
              style="width: 80px; float: right;margin-right: 90px;"
            >
              <el-option label="正常" value="正常" />
              <el-option label="禁用" value="禁用" />
            </el-select>
          </div>
          
          <!-- 规格参数输入区域 -->
          <div v-if="specModalObj && specModalObj.params && specModalObj.params.length > 0" class="param-input-list">
            <div v-for="param in specModalObj.params" :key="param.name" class="param-input-item">
              <div class="param-label">
                <span>{{ param.name }}</span>
                <span v-if="param.unit" class="param-unit">({{ param.unit }})</span>
              </div>
              <el-input-number
                v-model="productSpec.settleObj[param.name]"
                :placeholder="'请输入' + param.name"
                :precision="2"
                :step="1"
                :controls-position="'right'"
                style="width: 100%;"
                @change="(value) => updateParamValue(index, param.name, value)"
              />
            </div>
          </div>
          
          <div class="product-card-footer">
            <el-input v-model="productSpec.remark" type="textarea" placeholder="请输入备注" :rows="2" />
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 公式依赖关系对话框 -->
    <el-dialog title="公式依赖关系" :visible.sync="dependencyDialogVisible" width="60%" append-to-body>
      <pre class="dependency-pre">{{ dependencyDescription }}</pre>
    </el-dialog>
  </div>
</template>

<script>
import { calculateFormula, extractFields, buildFormulaGraph, calculateAllFormulas, generateDependencyDescription } from '@/utils/formulaUtils';

export default {
  name: 'SpotProducts',
  props: {
    value: {
      type: Array,
      default: () => []
    },
    specModalObj: {
      type: Object,
      default: () => ({})
    },
    operationFormulaArray: {
      type: Array,
      default: () => []
    },
    parentForm: {
      type: Object,
      default: () => ({})
    }
  },
  data() {
    return {
      // 子表选中数据
      checkedProductSpec: [],
      // 依赖图缓存
      dependencyGraph: null,
      // 公式映射缓存
      formulaMap: null,
      // 依赖关系对话框
      dependencyDialogVisible: false,
      // 依赖关系描述
      dependencyDescription: ''
    };
  },
  computed: {
    productSpecList: {
      get() {
        return this.value;
      },
      set(val) {
        this.$emit('input', val);
      }
    }
  },
  watch: {
    operationFormulaArray: {
      handler() {
        // 当公式变化时，重置依赖图
        this.resetDependencyGraph();
      },
      deep: true
    }
  },
  created() {
    // 确保每个产品规格都有settleObj
    this.initializeSettleObjects();
    // 构建初始的依赖图
    this.buildDependencyGraph();
  },
  methods: {
    /**
     * 初始化所有产品规格的settleObj
     */
    initializeSettleObjects() {
      this.productSpecList.forEach(productSpec => {
        if (!productSpec.settleObj) {
          // 如果有settle字段，尝试解析
          if (productSpec.settle) {
            try {
              productSpec.settleObj = JSON.parse(productSpec.settle);
            } catch (e) {
              productSpec.settleObj = {};
            }
          } else {
            productSpec.settleObj = {};
          }
        }
        
        // 确保所有参数都有初始值
        if (this.specModalObj && this.specModalObj.params) {
          this.specModalObj.params.forEach(param => {
            if (productSpec.settleObj[param.name] === undefined) {
              productSpec.settleObj[param.name] = 0;
            }
          });
        }
        
        // 更新JSON字符串
        productSpec.settle = JSON.stringify(productSpec.settleObj);
      });
    },
    
    /**
     * 重置依赖图
     */
    resetDependencyGraph() {
      this.dependencyGraph = null;
      this.formulaMap = null;
      this.buildDependencyGraph();
    },
    
    /**
     * 构建公式依赖关系图
     */
    buildDependencyGraph() {
      if (!this.operationFormulaArray || !this.operationFormulaArray.length) {
        return;
      }
      
      // 使用formulaUtils中的方法构建依赖图
      const { formulaMap, dependencyGraph } = buildFormulaGraph(this.operationFormulaArray);
      this.formulaMap = formulaMap;
      this.dependencyGraph = dependencyGraph;
      
      // 输出依赖关系日志
      this.logDependencyGraph();
    },
    
    /**
     * 输出依赖图的日志
     */
    logDependencyGraph() {
      console.log('公式依赖关系图:');
      if (this.dependencyGraph) {
        this.dependencyGraph.forEach((dependents, field) => {
          console.log(`字段"${field}"被以下结果字段引用: ${dependents.join(', ')}`);
        });
      }
    },
    
    /**
     * 从公式表达式中提取字段名
     */
    extractFieldsFromFormula(formula) {
      return extractFields(formula);
    },
    
    /**
     * 修改参数值
     */
    updateParamValue(productSpecIndex, paramName, paramValue) {
      const productSpec = this.productSpecList[productSpecIndex];
      
      // 确保settleObj对象存在
      if (!productSpec.settleObj) {
        productSpec.settleObj = {};
      }
      
      // 记录旧值
      const oldValue = productSpec.settleObj[paramName];
      
      // 设置新值
      productSpec.settleObj[paramName] = paramValue;
      
      // 如果值发生变化，则触发公式计算
      if (oldValue !== paramValue) {
        console.log(`参数 "${paramName}" 的值从 ${oldValue} 变更为 ${paramValue}，触发公式计算`);
        const calculationResults = this.calculateFormulasForProduct(productSpec, paramName);
        
        // 有计算结果时强制刷新视图
        if (calculationResults && calculationResults.length > 0) {
          this.forceUpdateView(productSpec);
        }
      }
      
      // 更新JSON字符串
      productSpec.settle = JSON.stringify(productSpec.settleObj);
    },
    
    /**
     * 强制更新视图
     * 使用Vue的内部机制确保响应式更新
     */
    forceUpdateView(productSpec) {
      // 使用 $nextTick 和 $forceUpdate 确保视图更新
      this.$nextTick(() => {
        // 创建临时副本
        const tempObj = {...productSpec.settleObj};
        
        // 应用更改
        this.$set(productSpec, 'settleObj', tempObj);
        
        // 更新字符串表示
        productSpec.settle = JSON.stringify(tempObj);
        
        // 额外的强制刷新 (以防万一)
        this.$forceUpdate();
      });
    },
    
    /**
     * 计算产品相关的所有公式
     */
    calculateFormulasForProduct(productSpec, changedField) {
      // 确保依赖图已构建
      this.buildDependencyGraph();
      
      if (!this.dependencyGraph || !this.formulaMap) {
        console.log('未找到公式依赖图，无法计算公式');
        return;
      }
      
      // 如果没有参数值，则无法计算
      if (!productSpec.settleObj) {
        productSpec.settleObj = {};
      }
      
      // 使用formulaUtils中的方法计算所有相关公式
      const calculationResults = calculateAllFormulas(
        productSpec.settleObj,
        changedField,
        this.dependencyGraph,
        this.formulaMap
      );
      
      // 更新JSON字符串
      productSpec.settle = JSON.stringify(productSpec.settleObj);
      
      // 如果有计算结果，打印日志
      if (calculationResults && calculationResults.length > 0) {
        console.log('公式计算完成，以下结果已更新到对应字段:');
        calculationResults.forEach(result => {
          console.log(`公式"${result.formulaName}"的结果${result.value}已存入字段"${result.resultField}"`);
        });
      }
      
      return calculationResults;
    },
    
    /** 添加现货产品 */
    handleAddProductSpec() {
      const obj = {
        index: this.productSpecList.length + 1,
        productId: this.parentForm.id,
        productName: this.parentForm.name,
        name: '',
        status: '正常',
        remark: '',
        settleObj: {}
      };
      
      // 确保每个参数都有默认值0
      if (this.specModalObj && this.specModalObj.params) {
        this.specModalObj.params.forEach(param => {
          obj.settleObj[param.name] = 0;
        });
        
        // 将settleObj保存到settle字段
        obj.settle = JSON.stringify(obj.settleObj);
      }
      
      this.productSpecList.push(obj);
      this.$emit('add', obj);
    },
    
    /** 删除现货产品 */
    handleDeleteProductSpec() {
      if (this.checkedProductSpec.length === 0) {
        this.$modal.msgError('请先选择要删除的现货产品');
      } else {
        const productSpecList = this.productSpecList;
        const checkedProductSpec = this.checkedProductSpec;
        this.productSpecList = productSpecList.filter(function(item) {
          return checkedProductSpec.indexOf(item.index) === -1;
        });
        this.$emit('delete', this.checkedProductSpec);
        this.checkedProductSpec = [];
      }
    },
    
    /** 删除单个现货产品 */
    deleteProductSpec(index) {
      this.$modal.confirm('确认删除该现货产品吗？').then(() => {
        const deleted = this.productSpecList.splice(index, 1);
        this.$message.success('删除成功');
        this.$emit('delete-one', deleted[0], index);
      }).catch(() => {});
    },
    
    /** 切换现货产品选择状态 */
    toggleProductSpecSelection(productSpec) {
      const index = this.checkedProductSpec.indexOf(productSpec.index);
      if (index > -1) {
        // 如果已选中，则取消选中
        this.checkedProductSpec.splice(index, 1);
      } else {
        // 如果未选中，则选中
        this.checkedProductSpec.push(productSpec.index);
      }
    },
    
    /**
     * 显示公式依赖关系详情
     */
    showDependencyDetails() {
      if (!this.operationFormulaArray || this.operationFormulaArray.length === 0) {
        this.$message.info('没有可用的公式依赖关系');
        return;
      }
      
      // 生成依赖关系描述
      this.dependencyDescription = generateDependencyDescription(this.operationFormulaArray);
      
      // 显示对话框
      this.dependencyDialogVisible = true;
    }
  }
};
</script>

<style scoped>
.spot-products-container {
  width: 100%;
}

/* 现货产品卡片样式 */
.product-card-selected {
  border: 2px solid #409EFF;
}

.product-delete-icon {
  position: absolute;
  top: 10px;
  right: 10px;
  font-size: 16px;
  color: #F56C6C;
  cursor: pointer;
  z-index: 100;
  width: 20px;
  height: 20px;
  line-height: 20px;
  text-align: center;
  border-radius: 50%;
}

.product-delete-icon:hover {
  background-color: #F56C6C;
  color: #fff;
}

.param-input-list {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 10px;
  margin-bottom: 15px;
}

.param-input-item {
  display: flex;
  flex-direction: column;
  margin-bottom: 5px;
}

.param-label {
  font-size: 13px;
  color: #606266;
  margin-bottom: 5px;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.param-unit {
  color: #909399;
  margin-left: 2px;
}

.product-card-footer {
  margin-top: 15px;
  border-top: 1px solid #EBEEF5;
  padding-top: 15px;
}

.dependency-pre {
  font-family: 'Courier New', monospace;
  white-space: pre-wrap;
  background-color: #f5f7fa;
  padding: 15px;
  border-radius: 4px;
  border: 1px solid #dfe4ed;
  overflow: auto;
  max-height: 500px;
}
</style> 