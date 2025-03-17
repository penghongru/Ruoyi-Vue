<template>
  <div class="specification-template">

    <el-alert
      title="规格参数设置说明"
      type="info"
      description="1. 添加产品的规格参数（如长度、宽度、高度、材质等）；2. 设置价格、重量和体积对应的参数字段（必填）；3. 拖拽可调整参数顺序；4. 参数名称修改后，相关的运算公式会自动更新"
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
      <el-divider content-position="left">特殊字段设置（必填）</el-divider>

      <el-row style="margin-bottom: 10px">
        <el-col :span="24">
          <div class="field-tip">注意：价格字段、重量字段和体积字段为必填项，必须从参数列表中选择，否则无法保存产品</div>
        </el-col>
      </el-row>
      <el-row>
        <el-col :span="4">
          <el-form-item label="价格字段" label-width="80px" required>
            <el-select
              v-model="specData.price"
              placeholder="选择价格字段"
              style="margin-left: 10px"
              clearable
              @change="checkSpecialFields"
            >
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
          <el-form-item label="重量字段" label-width="100px" required>
            <el-select
              v-model="specData.weight"
              placeholder="选择重量字段"
              style="margin-left: 10px"
              clearable
              @change="checkSpecialFields"
            >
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
          <el-form-item label="体积字段" label-width="100px" required>
            <el-select
              v-model="specData.volume"
              placeholder="选择体积字段"
              style="margin-left: 10px"
              clearable
              @change="checkSpecialFields"
            >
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
          <el-input v-model="editingParam.name" placeholder="请输入参数名称"/>
        </el-form-item>
        <el-form-item label="参数单位">
          <el-input v-model="editingParam.unit" placeholder="请输入参数单位"/>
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
  watch: {
    // 监听参数变化，更新特殊字段
    'specData.params': {
      handler() {
        this.$nextTick(() => {
          // 只在静默模式下检查，不显示提示
          this.checkSpecialFields(true);
        });
      },
      deep: true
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

      // 触发参数添加事件，通知父组件
      this.$emit('param-added', newParam)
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
        }).catch(() => {
        })
        return
      }

      // 检查是否被公式使用
      const isUsedInFormula = this.formulas.some(formula => formula.result === param.name)
      if (isUsedInFormula) {
        this.$modal.confirm('此参数被用于运算公式中，确认删除？').then(() => {
          // 通知父组件更新公式
          this.$emit('param-removed', param.name)
          this.confirmRemoveParam(index, param)
        }).catch(() => {
        })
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
        this.$message.warning('价格字段已被清空，请重新选择')
      }
      if (param.name === updatedSpecData.weight) {
        updatedSpecData.weight = ''
        this.$message.warning('重量字段已被清空，请重新选择')
      }
      if (param.name === updatedSpecData.volume) {
        updatedSpecData.volume = ''
        this.$message.warning('体积字段已被清空，请重新选择')
      }

      // 删除参数
      updatedSpecData.params.splice(index, 1)

      // 通过事件更新父组件数据
      this.$emit('input', updatedSpecData)
      
      // 通知父组件参数被删除
      this.$emit('param-removed', param.name)
    },

    /**
     * 拖拽结束回调
     */
    handleDragEnd() {
      this.drag = false
      // 通知父组件参数顺序已更改
      this.$emit('params-reordered', this.specData.params)
    },

    /**
     * 检查特殊字段
     * @param {boolean} silent 是否静默模式，静默模式下不显示警告提示
     */
    checkSpecialFields(silent = false) {
      // 检查参数列表是否为空
      if (!this.specData.params || this.specData.params.length === 0) {
        // 只有非静默模式下才显示警告
        if (!silent) {
          this.$message.warning('请先添加规格参数，再选择特殊字段');
        }
        return false;
      }

      let isValid = true;
      let message = '';

      // 检查价格字段
      if (!this.specData.price) {
        message = '价格字段不能为空';
        isValid = false;
      } else {
        // 检查价格字段是否在参数列表中存在
        const priceExists = this.specData.params.some(param => param.name === this.specData.price);
        if (!priceExists) {
          message = '所选价格字段不存在于参数列表中';
          isValid = false;
          
          // 清空无效的价格字段
          const updatedSpecData = this.deepClone(this.specData);
          updatedSpecData.price = '';
          this.$emit('input', updatedSpecData);
        }
      }

      // 检查重量字段
      if (!this.specData.weight) {
        if (!message) message = '重量字段不能为空';
        isValid = false;
      } else {
        // 检查重量字段是否在参数列表中存在
        const weightExists = this.specData.params.some(param => param.name === this.specData.weight);
        if (!weightExists) {
          if (!message) message = '所选重量字段不存在于参数列表中';
          isValid = false;
          
          // 清空无效的重量字段
          const updatedSpecData = this.deepClone(this.specData);
          updatedSpecData.weight = '';
          this.$emit('input', updatedSpecData);
        }
      }

      // 检查体积字段
      if (!this.specData.volume) {
        if (!message) message = '体积字段不能为空';
        isValid = false;
      } else {
        // 检查体积字段是否在参数列表中存在
        const volumeExists = this.specData.params.some(param => param.name === this.specData.volume);
        if (!volumeExists) {
          if (!message) message = '所选体积字段不存在于参数列表中';
          isValid = false;
          
          // 清空无效的体积字段
          const updatedSpecData = this.deepClone(this.specData);
          updatedSpecData.volume = '';
          this.$emit('input', updatedSpecData);
        }
      }

      // 显示警告消息，仅在非静默模式且有错误时显示
      if (!isValid && message && !silent) {
        this.$message.warning(message);
      }

      return isValid;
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

.field-tip {
  font-size: 12px;
  color: #F56C6C;
  margin-top: 8px;
  margin-left: 10px;
  line-height: 1.2;
}
</style>
