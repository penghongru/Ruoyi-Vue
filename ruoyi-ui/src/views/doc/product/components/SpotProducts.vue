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
                @change="updateSettleJson(productSpec)"
              />
            </div>
          </div>
          
          <div class="product-card-footer">
            <el-input v-model="productSpec.remark" type="textarea" placeholder="请输入备注" :rows="2" />
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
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
      checkedProductSpec: []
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
  methods: {
    /**
     * 更新settle字符串
     */
    updateSettleJson(productSpec) {
      // 确保settleObj对象存在
      if (!productSpec.settleObj) {
        productSpec.settleObj = {};
      }
      
      // 更新JSON字符串
      productSpec.settle = JSON.stringify(productSpec.settleObj);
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
</style> 