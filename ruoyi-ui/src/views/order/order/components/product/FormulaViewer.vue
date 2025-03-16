<template>
  <div class="formula-viewer" v-if="visible">
    <el-dialog
      title="公式依赖关系图"
      :visible.sync="visible"
      width="80%"
      :destroy-on-close="true"
      :close-on-click-modal="false">
      <div class="formula-viewer-content">
        <div v-if="!selectedProduct || !selectedProduct.formula" class="empty-message">
          <el-empty description="该产品没有公式依赖关系" :image-size="100"></el-empty>
        </div>
        <div v-else class="formula-graph">
          <!-- 公式依赖关系展示区域 -->
          <div class="formula-info">
            <h3>{{ selectedProduct.productName || '未命名产品' }} 公式依赖图</h3>
            <div v-if="selectedFieldName" class="field-info">
              <p>当前显示字段: <span class="field-name">{{ selectedFieldName }}</span></p>
            </div>
          </div>

          <!-- 公式列表 -->
          <div class="formula-list">
            <h4>公式列表</h4>
            <el-table
              :data="formulaList"
              stripe
              border
              style="width: 100%">
              <el-table-column label="序号" type="index" width="50"></el-table-column>
              <el-table-column label="公式名称" prop="name"></el-table-column>
              <el-table-column label="结果字段" prop="resultField"></el-table-column>
              <el-table-column label="表达式" prop="expression"></el-table-column>
            </el-table>
          </div>
        </div>
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button @click="visible = false">关闭</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { buildDependencyGraph } from '../../utils/formulaUtils';

export default {
  name: 'FormulaViewer',
  data() {
    return {
      visible: false,
      selectedProduct: null,
      selectedFieldName: '',
      formulaList: []
    };
  },
  methods: {
    /**
     * 显示公式依赖图
     * @param {String} fieldName 选定的字段名称
     * @param {Object} product 产品对象
     */
    showFormulaGraph(fieldName, product) {
      this.selectedProduct = product;
      this.selectedFieldName = fieldName || '';
      this.visible = true;
      
      // 提取公式列表
      this.extractFormulas();
    },

    /**
     * 提取公式列表
     */
    extractFormulas() {
      this.formulaList = [];
      if (!this.selectedProduct || !this.selectedProduct.formula) {
        console.warn('产品没有公式数据');
        return;
      }

      try {
        // 解析公式数据
        let formulas = [];
        if (typeof this.selectedProduct.formula === 'string') {
          formulas = JSON.parse(this.selectedProduct.formula);
        } else if (Array.isArray(this.selectedProduct.formula)) {
          formulas = this.selectedProduct.formula;
        }
        
        if (Array.isArray(formulas)) {
          this.formulaList = formulas.map(formula => ({
            name: formula.name || '未命名公式',
            resultField: formula.resultField || '',
            expression: formula.expression || ''
          }));
        }
      } catch (error) {
        console.error('解析公式数据失败:', error);
      }
    }
  }
};
</script>

<style scoped>
.formula-viewer-content {
  min-height: 400px;
}

.empty-message {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 300px;
}

.formula-info {
  margin-bottom: 20px;
}

.field-name {
  font-weight: bold;
  color: #409EFF;
}

.formula-list {
  margin-top: 30px;
}
</style> 