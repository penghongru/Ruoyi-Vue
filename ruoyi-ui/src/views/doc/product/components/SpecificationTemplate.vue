<template>
  <div class="specification-template">
    
    <el-alert
      title="规格参数设置说明"
      type="info"
      description="1. 添加产品的规格参数（如长度、宽度、高度、材质等）；2. 设置价格、重量和体积对应的参数字段；3. 拖拽可调整参数顺序；4. 参数名称修改后，相关的运算公式会自动更新"
      show-icon
      :closable="false"
      style="margin-bottom: 20px;"
    ></el-alert>
    
    <el-form-item prop="specModalObj" class="spec-form-left no-margin-padding">
      <el-divider content-position="left">规格参数</el-divider>
      
      <!-- 参数添加区域 -->
      <el-row>
        <el-col :span="24">
          <el-input
            v-model="newParamName"
            placeholder="输入参数名称"
            style="width: 15%; margin-right: 10px;"
            @keyup.enter.native="handleAddParam"
          />
          <el-input
            v-model="newParamUnit"
            placeholder="输入参数单位"
            style="width: 8%; margin-right: 10px;"
            @keyup.enter.native="handleAddParam"
          />
          <el-button type="primary" size="small" @click="handleAddParam">添加参数</el-button>
        </el-col>
      </el-row>
      
      <!-- 参数标签展示区域 -->
      <div class="param-tag-container spec-align-left">
        <draggable v-model="specData.params" group="params" @start="drag=true" @end="handleDragEnd">
          <transition-group class="tag-list">
            <el-tag
              v-for="(param, index) in specData.params"
              :key="param.name"
              closable
              :disable-transitions="false"
              @close="removeSpecParam(index)"
              class="param-tag"
            >
              <span>{{ param.name }}</span>
              <span v-if="param.unit" class="unit-text">({{ param.unit }})</span>
              <i class="el-icon-edit param-edit-icon" @click="editParam(index)"></i>
            </el-tag>
          </transition-group>
        </draggable>
      </div>
      
      <!-- 特殊字段设置区域 -->
      <el-divider content-position="left">特殊字段设置</el-divider>
      
      <el-row class="spec-align-left">
        <el-col :span="4">
          <el-form-item label="价格字段" label-width="100px" style="text-align: left;">
            <el-select v-model="specData.price" placeholder="选择价格字段" style="width: 100%; max-width: 300px;" clearable>
              <el-option
                v-for="param in specData.params"
                :key="param.name"
                :label="param.name + (param.unit ? ' (' + param.unit + ')' : '')"
                :value="param.name"
              />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="4">
          <el-form-item label="重量字段" label-width="100px" style="text-align: left;">
            <el-select v-model="specData.weight" placeholder="选择重量字段" style="width: 100%; max-width: 300px;" clearable>
              <el-option
                v-for="param in specData.params"
                :key="param.name"
                :label="param.name + (param.unit ? ' (' + param.unit + ')' : '')"
                :value="param.name"
              />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="4">
          <el-form-item label="体积字段" label-width="100px" style="text-align: left;">
            <el-select v-model="specData.volume" placeholder="选择体积字段" style="width: 100%; max-width: 300px;" clearable>
              <el-option
                v-for="param in specData.params"
                :key="param.name"
                :label="param.name + (param.unit ? ' (' + param.unit + ')' : '')"
                :value="param.name"
              />
            </el-select>
          </el-form-item>
        </el-col>
      </el-row>
    </el-form-item>
    
    <!-- 参数编辑对话框 -->
    <el-dialog title="编辑参数" :visible.sync="paramEditDialogVisible" width="30%" append-to-body>
      <el-form label-width="80px">
        <el-form-item label="参数名称">
          <el-input v-model="editingParam.name" placeholder="请输入参数名称" />
        </el-form-item>
        <el-form-item label="参数单位">
          <el-input v-model="editingParam.unit" placeholder="请输入参数单位" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="paramEditDialogVisible = false">取 消</el-button>
        <el-button type="primary" @click="saveParamEdit">确 定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import draggable from 'vuedraggable'
import productMixin from '@/mixins/productMixin'

export default {
  name: 'SpecificationTemplate',
  components: {
    draggable
  },
  mixins: [productMixin],
  props: {
    // 规格模板数据
    value: {
      type: Object,
      default: () => ({
        price: '',
        weight: '',
        volume: '',
        params: []
      })
    },
    // 关联的公式数据，用于检查删除参数时的关联
    formulas: {
      type: Array,
      default: () => []
    }
  },
  data() {
    return {
      // 新参数输入
      newParamName: '',
      newParamUnit: '',
      
      // 参数编辑对话框
      paramEditDialogVisible: false,
      
      // 正在编辑的参数
      editingParam: {
        name: '',
        unit: '',
        index: -1,
        originalName: ''
      },
      
      // 拖动状态
      drag: false
    }
  },
  computed: {
    // 计算属性，用于双向绑定
    specData: {
      get() {
        return this.value || {
          price: '',
          weight: '',
          volume: '',
          params: []
        }
      },
      set(val) {
        this.$emit('input', val)
      }
    }
  },
  methods: {
    /**
     * 处理添加参数
     */
    handleAddParam() {
      if (!this.newParamName) {
        this.$message.warning('参数名称不能为空')
        return
      }
      
      // 检查是否有重复的参数名称
      if (this.checkDuplicateParamName(this.specData.params, this.newParamName)) {
        this.$message.error('已存在相同名称的参数')
        return
      }
      
      // 创建参数对象并添加到数组
      const newParam = {
        name: this.newParamName,
        unit: this.newParamUnit || ''
      }
      
      // 使用深拷贝避免直接修改props
      const updatedSpecData = this.deepClone(this.specData)
      updatedSpecData.params.push(newParam)
      
      // 通过事件更新父组件数据
      this.$emit('input', updatedSpecData)
      
      // 清空输入
      this.newParamName = ''
      this.newParamUnit = ''
      
      // 触发更新事件
      this.$emit('params-updated', updatedSpecData.params)
    },
    
    /**
     * 编辑参数
     */
    editParam(index) {
      const param = this.specData.params[index]
      this.editingParam = {
        name: param.name,
        unit: param.unit,
        index: index,
        originalName: param.name // 保存原始名称用于检查重复
      }
      this.paramEditDialogVisible = true
    },
    
    /**
     * 保存参数编辑
     */
    saveParamEdit() {
      if (!this.editingParam.name) {
        this.$message.warning('参数名称不能为空')
        return
      }
      
      // 检查是否有重复的参数名称（排除自身原有名称）
      if (this.checkDuplicateParamName(
        this.specData.params, 
        this.editingParam.name, 
        this.editingParam.originalName
      )) {
        this.$message.error('已存在相同名称的参数')
        return
      }
      
      if (this.editingParam.index >= 0) {
        // 检查是否是价格、重量或体积字段
        const originalName = this.editingParam.originalName
        
        // 使用深拷贝避免直接修改props
        const updatedSpecData = this.deepClone(this.specData)
        
        // 保存编辑
        updatedSpecData.params[this.editingParam.index] = {
          name: this.editingParam.name,
          unit: this.editingParam.unit || ''
        }
        
        // 若编辑的参数是价格、重量或体积字段，同步更新
        if (originalName === updatedSpecData.price) {
          updatedSpecData.price = this.editingParam.name
        }
        if (originalName === updatedSpecData.weight) {
          updatedSpecData.weight = this.editingParam.name
        }
        if (originalName === updatedSpecData.volume) {
          updatedSpecData.volume = this.editingParam.name
        }
        
        // 通过事件更新父组件数据
        this.$emit('input', updatedSpecData)
        
        // 发送参数更新事件，父组件可以用来更新公式中的字段引用
        this.$emit('param-renamed', {
          oldName: originalName,
          newName: this.editingParam.name
        })
        
        this.$message.success('参数更新成功')
      }
      
      this.paramEditDialogVisible = false
    },
    
    /**
     * 移除规格参数
     */
    removeSpecParam(index) {
      const param = this.specData.params[index]
      
      // 检查是否是价格、重量或体积字段
      if (param.name === this.specData.price || 
          param.name === this.specData.weight || 
          param.name === this.specData.volume) {
        this.$modal.confirm(`此参数被用作${
          param.name === this.specData.price ? '价格字段' : 
          param.name === this.specData.weight ? '重量字段' : '体积字段'
        }，确认删除？`).then(() => {
          this.confirmRemoveParam(index, param)
        }).catch(() => {})
        return
      }
      
      // 检查是否被公式使用
      const isUsedInFormula = this.formulas.some(formula => formula.result === param.name)
      if (isUsedInFormula) {
        this.$modal.confirm('此参数被用于运算公式中，确认删除？').then(() => {
          // 通知父组件更新公式
          this.$emit('param-removed', param.name)
          this.confirmRemoveParam(index, param)
        }).catch(() => {})
        return
      }
      
      // 直接删除参数
      this.confirmRemoveParam(index, param)
    },
    
    /**
     * 确认删除参数
     */
    confirmRemoveParam(index, param) {
      // 使用深拷贝避免直接修改props
      const updatedSpecData = this.deepClone(this.specData)
      
      // 清除对应的特殊字段设置
      if (param.name === updatedSpecData.price) {
        updatedSpecData.price = ''
      }
      if (param.name === updatedSpecData.weight) {
        updatedSpecData.weight = ''
      }
      if (param.name === updatedSpecData.volume) {
        updatedSpecData.volume = ''
      }
      
      // 删除参数
      updatedSpecData.params.splice(index, 1)
      
      // 通过事件更新父组件数据
      this.$emit('input', updatedSpecData)
    },
    
    /**
     * 拖拽结束回调
     */
    handleDragEnd() {
      this.drag = false
      // 通知父组件参数顺序已更改
      this.$emit('params-reordered', this.specData.params)
    }
  }
}
</script>

<style scoped>
.specification-template {
  width: 100%;
}

.specification-template >>> .el-form-item__content {
  margin-left: 0 !important;
}

.specification-template >>> .el-form-item__label {
  padding-right: 0;
}

.spec-form-left {
  text-align: left;
}

.no-margin-padding {
  margin-left: 0 !important;
  padding-left: 0 !important;
}

.spec-align-left {
  text-align: left;
  margin-left: 0;
  padding-left: 0;
}

.param-tag-container {
  margin-top: 10px;
  margin-bottom: 10px;
  padding: 10px;
  border: 1px dashed #d9d9d9;
  border-radius: 4px;
  min-height: 100px;
  width: 100%;
}

.tag-list {
  display: flex;
  flex-wrap: wrap;
  width: 100%;
}

.param-tag {
  margin: 5px;
  user-select: none;
  cursor: move;
}

.unit-text {
  margin-left: 3px;
  color: #909399;
  font-size: 12px;
}

.param-edit-icon {
  margin-left: 5px;
  cursor: pointer;
  font-size: 12px;
}

.param-edit-icon:hover {
  color: #409EFF;
}
</style> 