<template>
  <div class="operation-formula">
    <!-- 现货产品模式：直接展示所有参数输入 -->
    <div v-if="isSpotProduct" class="spot-product-params">
      <el-alert
        title="现货产品参数录入"
        type="info"
        description="请直接填写所有参数值"
        show-icon
        :closable="false"
        style="margin-bottom: 20px;"
      ></el-alert>

      <div class="params-grid">
        <div
          v-for="param in params"
          :key="param.name"
          class="param-input-wrapper"
        >
          <div class="param-input-label">{{ formatParamDisplay(param) }}</div>
          <el-input-number
            v-model="spotParamsValues[param.name]"
            :precision="2"
            :step="1"
            :controls-position="'right'"
            class="spot-param-input"
            @change="handleSpotParamChange"
          />
        </div>
      </div>
    </div>

    <!-- 普通产品模式：通过运算公式计算 -->
    <div v-else>
      <el-alert
        title="运算公式用于设置规格参数间的计算关系"
        type="info"
        description="可以添加多个公式，实现参数间的自动计算功能"
        show-icon
        :closable="false"
        style="margin-bottom: 20px;"
      ></el-alert>

      <el-row style="margin-bottom: 10px;">
        <el-button type="primary" size="mini" @click="handleAddFormula">添加运算公式</el-button>
        <el-button type="success" size="mini" @click="validateAllFormulasWithUI" style="margin-left: 10px;">
          验证所有公式
        </el-button>
      </el-row>

      <el-collapse accordion v-model="activeFormulaName">
        <el-collapse-item
          v-for="(formula, index) in formulas"
          :key="index"
          :name="index.toString()"
        >
          <template slot="title">
            <span>{{ formula.name || '未命名公式' }}</span>
            <el-tag v-if="formula.isValidated" type="success" size="mini" style="margin-left: 8px;">已验证</el-tag>
            <el-tag v-else type="warning" size="mini" style="margin-left: 8px;">未验证</el-tag>
          </template>
          <el-form-item label="公式说明">
            <el-input v-model="formula.desc" placeholder="请输入公式说明" />
          </el-form-item>
          <el-form-item label="运算字段">
            <div style="display: inline-block; width: 100%;">
              <div class="operation-tags-wrapper">
                <el-tag
                  v-for="param in params"
                  :key="param.name"
                  :type="formula.result === param.name ? 'success' : 'info'"
                  size="small"
                  effect="plain"
                  class="clickable-tag"
                  @click="selectResultField(param.name, index)"
                >
                  {{ formatParamDisplay(param) }}
                </el-tag>
                <el-tag v-if="params.length === 0" type="info" size="small">暂无参数</el-tag>
              </div>
            </div>
          </el-form-item>
          <el-form-item label="公式内容">
            <!-- 公式输入区域 -->
            <el-input
              type="textarea"
              v-model="formula.formal"
              placeholder="请输入公式表达式，例如：length * width"
              :rows="3"
              style="width: 100%;"
              ref="formulaInput"
            />

            <!-- 快捷工具区域 -->
            <div class="formula-quick-tools">
              <!-- 参数选择区域 -->
              <div class="tool-section">
                <div class="tool-section-title">点击插入参数:</div>
                <div class="tags-container">
                  <el-tag
                    v-for="param in params"
                    :key="param.name"
                    type="primary"
                    size="small"
                    effect="plain"
                    class="clickable-tag"
                    @click="insertParamToFormula(param.name, index)"
                  >
                    {{ formatParamDisplay(param) }}
                  </el-tag>
                  <el-tag v-if="params.length === 0" type="info" size="small">暂无参数</el-tag>
                </div>
              </div>

              <!-- 函数选择区域 -->
              <div class="tool-section">
                <div class="tool-section-title">点击插入函数:</div>
                <div class="function-groups">
                  <div class="tag-group">
                    <div class="tag-group-title">基本运算:</div>
                    <div class="tags-container">
                      <el-tag type="info" size="small" effect="plain" class="clickable-tag" @click="insertMathFunction('Math.sqrt()', index)">平方根 √</el-tag>
                      <el-tag type="info" size="small" effect="plain" class="clickable-tag" @click="insertMathFunction('Math.pow(, 2)', index)">平方 ^2</el-tag>
                      <el-tag type="info" size="small" effect="plain" class="clickable-tag" @click="insertMathFunction('Math.abs()', index)">绝对值 |x|</el-tag>
                    </div>
                  </div>
                  <div class="tag-group">
                    <div class="tag-group-title">取整函数:</div>
                    <div class="tags-container">
                      <el-tag type="info" size="small" effect="plain" class="clickable-tag" @click="insertMathFunction('Math.round()', index)">四舍五入</el-tag>
                      <el-tag type="info" size="small" effect="plain" class="clickable-tag" @click="insertMathFunction('Math.floor()', index)">向下取整</el-tag>
                      <el-tag type="info" size="small" effect="plain" class="clickable-tag" @click="insertMathFunction('Math.ceil()', index)">向上取整</el-tag>
                    </div>
                  </div>
                  <div class="tag-group">
                    <div class="tag-group-title">三角函数:</div>
                    <div class="tags-container">
                      <el-tag type="info" size="small" effect="plain" class="clickable-tag" @click="insertMathFunction('Math.sin()', index)">正弦 sin</el-tag>
                      <el-tag type="info" size="small" effect="plain" class="clickable-tag" @click="insertMathFunction('Math.cos()', index)">余弦 cos</el-tag>
                      <el-tag type="info" size="small" effect="plain" class="clickable-tag" @click="insertMathFunction('Math.tan()', index)">正切 tan</el-tag>
                    </div>
                  </div>
                  <div class="tag-group">
                    <div class="tag-group-title">其他函数:</div>
                    <div class="tags-container">
                      <el-tag type="info" size="small" effect="plain" class="clickable-tag" @click="insertMathFunction('Math.max()', index)">最大值</el-tag>
                      <el-tag type="info" size="small" effect="plain" class="clickable-tag" @click="insertMathFunction('Math.min()', index)">最小值</el-tag>
                      <el-tag type="info" size="small" effect="plain" class="clickable-tag" @click="insertMathFunction('Math.log()', index)">对数 ln</el-tag>
                      <el-tag type="info" size="small" effect="plain" class="clickable-tag" @click="insertMathFunction('Math.exp()', index)">指数 e^x</el-tag>
                    </div>
                  </div>
                </div>
              </div>
            </div>
            <div class="formula-help" v-if="showFormulaHelp">
              <p>公式支持基本数学运算符：+, -, *, /, (, )</p>
              <p>变量：直接点击下方参数标签添加到公式中</p>
              <p>函数：点击下方函数标签快速插入数学函数</p>
            </div>
          </el-form-item>
          <el-form-item>
            <el-button type="danger" size="mini" @click="handleRemoveFormula(index)">删除公式</el-button>
            <el-button type="primary" size="mini" @click="handleTestFormula(index)">测试公式</el-button>
            <el-button type="success" size="mini" @click="validateCurrentFormula(index)">验证公式</el-button>
          </el-form-item>
        </el-collapse-item>
      </el-collapse>

      <!-- 测试公式弹窗 -->
      <el-dialog
        title="测试公式计算"
        :visible.sync="testDialogVisible"
        width="900px"
        append-to-body
        :close-on-click-modal="false"
      >
        <div v-if="testingFormula" class="formula-test-container">
          <div class="formula-header">
            <p class="formula-display">
              公式: <span class="formula-text">{{ testingFormula.formal }}</span>
            </p>
          </div>

          <!-- 参数输入区域 -->
          <div class="params-input-grid">
            <div
              v-for="param in getUsedParamsInFormula(testingFormula.formal)"
              :key="param.name"
              class="param-input-item"
            >
              <div class="param-label">{{ formatParamDisplay(param) }}</div>
              <el-input-number
                v-model="testParamValues[param.name]"
                :precision="2"
                :step="1"
                :controls-position="'right'"
                class="param-input"
              />
            </div>
          </div>

          <div class="test-result" v-if="testResult">
            <el-divider content-position="left">计算结果</el-divider>
            <div v-if="testResult.error" class="error-message">
              {{ testResult.error }}
            </div>
            <div v-else>
              <p>结果: <span class="result-value">{{ testResult.value }}</span></p>
              <p>存入字段: <span class="field-name">{{ testingFormula.result }}</span></p>
            </div>
          </div>
        </div>
        <span slot="footer" class="dialog-footer">
          <el-button @click="testDialogVisible = false">关闭</el-button>
          <el-button type="primary" @click="calculateTestResult">计算</el-button>
        </span>
      </el-dialog>
    </div>
  </div>
</template>

<script>
import productMixin from '@/mixins/productMixin'
import {
  formatParamDisplay,
  validateFormula,
  calculateFormula,
  updateFormulaReferences
} from '@/utils/productUtils'

export default {
  name: 'OperationFormula',
  mixins: [productMixin],
  props: {
    // 公式数组
    value: {
      type: Array,
      default: () => []
    },
    // 可用参数列表
    params: {
      type: Array,
      default: () => []
    },
    // 是否显示公式帮助信息
    showFormulaHelp: {
      type: Boolean,
      default: true
    },
    // 是否为现货产品模式(现货产品直接展示所有参数输入，不通过公式计算)
    isSpotProduct: {
      type: Boolean,
      default: false
    },
    // 现货产品的参数值
    paramsValues: {
      type: Object,
      default: () => ({})
    }
  },
  data() {
    return {
      // 当前活动的公式折叠面板
      activeFormulaName: '0',
      // 测试公式对话框
      testDialogVisible: false,
      // 正在测试的公式
      testingFormula: null,
      // 测试参数值
      testParamValues: {},
      // 测试结果
      testResult: null,
      // 现货产品参数值
      spotParamsValues: this.paramsValues || {}
    }
  },
  computed: {
    // 计算属性，用于双向绑定
    formulas: {
      get() {
        return this.value || []
      },
      set(val) {
        this.$emit('input', val)
      }
    },
    // 判断所有公式是否都已验证通过
    allFormulasValidated() {
      if (!this.formulas || !this.formulas.length) {
        return true
      }
      return this.formulas.every(formula => formula.isValidated)
    }
  },
  watch: {
    // 监听公式内容变化，如果变化则重置验证状态
    'formulas': {
      handler(newFormulas, oldFormulas) {
        if (!newFormulas || !oldFormulas) return

        newFormulas.forEach((formula, index) => {
          const oldFormula = oldFormulas[index]
          if (oldFormula &&
              (formula.formal !== oldFormula.formal || formula.result !== oldFormula.result)) {
            // 公式内容或运算字段发生变化，重置验证状态
            this.resetFormulaValidation(index)
          }
        })
      },
      deep: true
    },
    // 监听参数变化，在规格参数改变时更新公式依赖检查
    params: {
      handler(newParams, oldParams) {
        // 只有当参数列表实际发生变化时才执行更新
        if (this.paramsHaveChanged(newParams, oldParams)) {
          this.updateFormulaDependents();
        }
      },
      deep: true
    }
  },
  methods: {
    /**
     * 比较参数列表是否发生变化
     * @param {Array} newParams - 新参数列表
     * @param {Array} oldParams - 旧参数列表
     * @returns {Boolean} - 是否发生变化
     */
    paramsHaveChanged(newParams, oldParams) {
      // 如果参数列表为空，直接返回false
      if (!newParams || !oldParams) {
        return true;
      }

      // 检查参数数量是否变化
      if (newParams.length !== oldParams.length) {
        return true;
      }

      // 检查参数名称是否有变化
      const newNames = newParams.map(p => p.name).sort();
      const oldNames = oldParams.map(p => p.name).sort();

      for (let i = 0; i < newNames.length; i++) {
        if (newNames[i] !== oldNames[i]) {
          return true;
        }
      }

      return false;
    },

    // 公共工具函数
    formatParamDisplay,

    /**
     * 添加新公式
     */
    handleAddFormula() {
      const newFormulas = this.deepClone(this.formulas)
      newFormulas.push({
        name: '',
        desc: '',
        result: '',
        formal: '',
        isValidated: false
      })

      this.$emit('input', newFormulas)
      this.activeFormulaName = (newFormulas.length - 1).toString()
    },

    /**
     * 移除公式
     */
    handleRemoveFormula(index) {
      const newFormulas = this.deepClone(this.formulas)
      newFormulas.splice(index, 1)
      this.$emit('input', newFormulas)
    },

    /**
     * 验证当前公式语法
     */
    validateCurrentFormula(index) {
      const formula = this.formulas[index]
      if (!formula || !formula.formal) {
        this.$message.warning('公式内容不能为空')
        return false
      }

      if (!formula.result) {
        this.$message.warning('请选择运算字段')
        return false
      }

      // 清理公式中的无意义空格
      const cleanedFormula = this.cleanFormulaSpaces(formula.formal)

      // 更新清理后的公式
      if (cleanedFormula !== formula.formal) {
        const newFormulas = this.deepClone(this.formulas)
        newFormulas[index].formal = cleanedFormula
        this.$emit('input', newFormulas)
      }

      const result = validateFormula(cleanedFormula, this.params)
      if (result.valid) {
        // 验证通过，更新公式的验证状态
        const newFormulas = this.deepClone(this.formulas)
        newFormulas[index].isValidated = true
        this.$emit('input', newFormulas)

        this.$message.success('公式语法正确')
        return true
      } else {
        // 验证失败，重置验证状态
        this.resetFormulaValidation(index)
        this.$message.error(result.error)
        return false
      }
    },

    /**
     * 重置公式验证状态
     */
    resetFormulaValidation(index) {
      const newFormulas = this.deepClone(this.formulas)
      if (newFormulas[index]) {
        newFormulas[index].isValidated = false
        this.$emit('input', newFormulas)
      }
    },

    /**
     * 打开测试公式对话框
     */
    handleTestFormula(index) {
      const formula = this.formulas[index]
      if (!formula || !formula.formal) {
        this.$message.warning('公式内容不能为空')
        return
      }

      // 初始化测试数据
      this.testingFormula = this.deepClone(formula)
      this.testParamValues = {}

      // 获取公式中使用的参数，并设置初始值
      const usedParams = this.getUsedParamsInFormula(formula.formal)
      usedParams.forEach(param => {
        this.testParamValues[param.name] = 0
      })

      this.testResult = null
      this.testDialogVisible = true
    },

    /**
     * 计算测试结果
     */
    calculateTestResult() {
      if (!this.testingFormula || !this.testingFormula.formal) {
        return
      }

      const result = calculateFormula(
        this.testingFormula.formal,
        this.testParamValues
      )

      // 如果计算成功且结果是数字，则保留两位小数
      if (result && result.value !== null && !result.error && typeof result.value === 'number') {
        result.value = Number(result.value.toFixed(2))
      }

      this.testResult = result
    },

    /**
     * 获取公式中使用的参数
     */
    getUsedParamsInFormula(formula) {
      if (!formula || !this.params || !this.params.length) {
        return [];
      }

      // 创建用于存储识别到的参数的数组
      const usedParams = [];

      // 遍历参数列表，检查每个参数是否在公式中使用
      this.params.forEach(param => {
        if (!param.name) return;

        // 对于中文和带空格的参数名，使用直接字符串匹配
        if (param.name.includes(' ') || /[\u4e00-\u9fa5]/.test(param.name)) {
          if (formula.includes(param.name)) {
            usedParams.push(param);
          }
        } else {
          // 对于英文参数名，使用正则表达式边界匹配确保完整匹配
          const regex = new RegExp(`\\b${param.name}\\b`, 'g');
          if (regex.test(formula)) {
            usedParams.push(param);
          }
        }
      });

      return usedParams;
    },

    /**
     * 更新公式中的参数引用
     * 当参数名称改变时，需要同步更新公式中的引用
     */
    updateParamReferences(oldName, newName) {
      if (!oldName || !newName || oldName === newName) {
        return
      }

      const newFormulas = this.deepClone(this.formulas)

      newFormulas.forEach(formula => {
        // 更新结果字段
        if (formula.result === oldName) {
          formula.result = newName
        }

        // 更新公式内容中的引用
        if (formula.formal) {
          formula.formal = updateFormulaReferences(formula.formal, oldName, newName)
        }
      })

      this.$emit('input', newFormulas)
    },

    /**
     * 移除使用了指定参数的公式
     */
    removeFormulasUsingParam(paramName) {
      if (!paramName) {
        return
      }

      const newFormulas = this.deepClone(this.formulas).filter(formula => {
        // 过滤掉结果存入该参数的公式
        if (formula.result === paramName) {
          return false
        }

        // 检查公式内容是否引用了该参数
        if (formula.formal) {
          const regex = new RegExp(`\\b${paramName}\\b`, 'g')
          return !regex.test(formula.formal)
        }

        return true
      })

      if (newFormulas.length !== this.formulas.length) {
        this.$emit('input', newFormulas)
      }
    },

    /**
     * 插入参数到公式中
     */
    insertParamToFormula(paramName, index) {
      // 如果公式对象不存在，直接返回
      const formula = this.formulas[index]
      if (!formula) {
        return
      }

      // 创建新的公式数组，避免直接修改props
      const newFormulas = this.deepClone(this.formulas)

      // 获取文本输入框元素
      const textareaEl = this.$refs.formulaInput

      // 将参数名用引号包裹，以支持带空格的变量名
      const wrappedParamName = paramName.includes(' ') ? `["${paramName}"]` : paramName

      // 如果公式内容为空，直接设置为参数名
      if (!formula.formal) {
        newFormulas[index].formal = wrappedParamName
        // 更新公式
        this.$emit('input', newFormulas)
        return
      }

      // 当文本框存在时，在光标位置插入
      if (textareaEl && textareaEl[index]) {
        const textarea = textareaEl[index].$el.querySelector('textarea')
        if (textarea) {
          // 获取当前光标位置
          const startPos = textarea.selectionStart
          const endPos = textarea.selectionEnd

          // 在光标位置插入参数
          const textBefore = formula.formal.substring(0, startPos)
          const textAfter = formula.formal.substring(endPos)

          // 更新公式内容，在光标位置插入参数
          newFormulas[index].formal = textBefore + wrappedParamName + textAfter

          // 更新公式
          this.$emit('input', newFormulas)

          // 在下一个事件循环中设置新的光标位置
          this.$nextTick(() => {
            // 重新获取文本框，因为Vue可能会重新渲染
            const newTextarea = this.$refs.formulaInput[index].$el.querySelector('textarea')
            if (newTextarea) {
              // 设置新的光标位置到插入的参数之后
              const newCursorPos = startPos + wrappedParamName.length
              newTextarea.setSelectionRange(newCursorPos, newCursorPos)
              newTextarea.focus()
            }
          })
          return
        }
      }

      // 如果无法获取文本框元素，回退到原来的末尾添加模式
      newFormulas[index].formal += (formula.formal.endsWith(' ') ? '' : ' ') + wrappedParamName

      // 更新公式
      this.$emit('input', newFormulas)
    },

    /**
     * 插入数学函数到公式中
     */
    insertMathFunction(func, index) {
      // 如果公式对象不存在，直接返回
      const formula = this.formulas[index]
      if (!formula) {
        return
      }

      // 创建新的公式数组，避免直接修改props
      const newFormulas = this.deepClone(this.formulas)

      // 获取文本输入框元素
      const textareaEl = this.$refs.formulaInput

      // 如果公式内容为空，直接设置为函数
      if (!formula.formal) {
        newFormulas[index].formal = func
        // 更新公式
        this.$emit('input', newFormulas)
        return
      }

      // 当文本框存在时，在光标位置插入
      if (textareaEl && textareaEl[index]) {
        const textarea = textareaEl[index].$el.querySelector('textarea')
        if (textarea) {
          // 获取当前光标位置
          const startPos = textarea.selectionStart
          const endPos = textarea.selectionEnd

          // 在光标位置插入函数
          const textBefore = formula.formal.substring(0, startPos)
          const textAfter = formula.formal.substring(endPos)

          // 更新公式内容，在光标位置插入函数
          newFormulas[index].formal = textBefore + func + textAfter

          // 更新公式
          this.$emit('input', newFormulas)

          // 在下一个事件循环中设置新的光标位置
          this.$nextTick(() => {
            // 重新获取文本框，因为Vue可能会重新渲染
            const newTextarea = this.$refs.formulaInput[index].$el.querySelector('textarea')
            if (newTextarea) {
              // 对于Math.xxx()这样的函数，将光标定位到括号内
              const bracketPos = func.indexOf('(') + 1
              if (bracketPos > 0) {
                const newCursorPos = startPos + bracketPos
                newTextarea.setSelectionRange(newCursorPos, newCursorPos)
              } else {
                // 如果没有括号，则将光标定位到函数后面
                const newCursorPos = startPos + func.length
                newTextarea.setSelectionRange(newCursorPos, newCursorPos)
              }
              newTextarea.focus()
            }
          })
          return
        }
      }

      // 如果无法获取文本框元素，回退到原来的末尾添加模式
      newFormulas[index].formal += (formula.formal.endsWith(' ') ? '' : ' ') + func

      // 更新公式
      this.$emit('input', newFormulas)
    },

    /**
     * 处理运算字段变化时自动更新公式名称
     */
    handleResultFieldChange(index) {
      const formula = this.formulas[index]
      if (!formula || !formula.result) {
        return
      }

      // 根据选择的运算字段自动生成公式名称
      const fieldName = this.getFieldDisplayName(formula.result)
      formula.name = fieldName ? `${fieldName}计算公式` : ''

      // 更新公式数组
      const newFormulas = this.deepClone(this.formulas)
      newFormulas[index] = formula

      // 重置公式验证状态
      newFormulas[index].isValidated = false

      this.$emit('input', newFormulas)
    },

    /**
     * 获取字段的显示名称
     */
    getFieldDisplayName(fieldName) {
      if (!fieldName || !this.params) {
        return ''
      }

      const param = this.params.find(p => p.name === fieldName)
      return param ? param.name : fieldName
    },

    /**
     * 验证所有公式（带UI交互）
     * 提供给用户手动点击验证按钮使用
     */
    validateAllFormulasWithUI() {
      if (!this.formulas || !this.formulas.length) {
        this.$message.info('没有可验证的公式');
        return true;
      }

      // 标记是否所有公式都验证通过
      let allValid = true;
      let validatedCount = 0;
      let unvalidatedCount = 0;
      let errorMessages = [];

      // 使用深拷贝避免直接修改props
      const newFormulas = this.deepClone(this.formulas);

      // 遍历并验证每个公式
      for (let i = 0; i < this.formulas.length; i++) {
        const formula = this.formulas[i];

        // 尝试验证公式但不显示UI提示
        const isValid = this.validateFormulaSilently(i, newFormulas);

        if (isValid) {
          validatedCount++;
        } else {
          unvalidatedCount++;
          errorMessages.push(`公式 "${formula.name || '未命名公式'}" 验证失败`);

          if (allValid) {
            // 激活第一个未验证通过的面板
            this.activeFormulaName = i.toString();
            allValid = false;
          }
        }
      }

      // 更新公式数组，应用验证状态
      if (newFormulas.length > 0) {
        this.$emit('input', newFormulas);
      }

      // 显示最终的验证结果
      if (allValid) {
        this.$message.success(`所有公式已验证通过，共 ${validatedCount} 个公式`);
      } else {
        this.$message.warning(`已验证 ${validatedCount} 个公式，还有 ${unvalidatedCount} 个公式未通过验证，请检查`);
      }

      return allValid;
    },

    /**
     * 验证公式但不显示UI提示（用于批量验证）
     * @param {Number} index - 公式索引
     * @param {Array} formulas - 公式数组（可以直接修改）
     * @returns {Boolean} - 是否验证通过
     */
    validateFormulaSilently(index, formulas) {
      const formula = this.formulas[index];
      if (!formula || !formula.formal) {
        return false;
      }

      if (!formula.result) {
        return false;
      }

      // 清理公式中的无意义空格
      const cleanedFormula = this.cleanFormulaSpaces(formula.formal);

      // 更新清理后的公式
      if (cleanedFormula !== formula.formal) {
        formulas[index].formal = cleanedFormula;
      }

      // 验证公式
      const result = validateFormula(cleanedFormula, this.params);
      if (result.valid) {
        // 验证通过，更新公式的验证状态
        formulas[index].isValidated = true;
        return true;
      } else {
        // 验证失败，重置验证状态
        formulas[index].isValidated = false;
        return false;
      }
    },

    /**
     * 清理公式中的无意义空格
     * @param {String} formula - 原始公式字符串
     * @returns {String} - 清理后的公式字符串
     */
    cleanFormulaSpaces(formula) {
      if (!formula) return ''

      // 步骤1: 去除首尾空格
      let cleaned = formula.trim()

      // 步骤2: 将连续多个空格替换为单个空格
      cleaned = cleaned.replace(/\s+/g, ' ')

      // 步骤3: 删除运算符前后的空格
      cleaned = cleaned.replace(/\s*([+\-*\/(),%])\s*/g, '$1')

      // 步骤4: 删除函数前后和括号内的空格
      cleaned = cleaned.replace(/Math\s*\.\s*/g, 'Math.')
      cleaned = cleaned.replace(/\(\s+/g, '(')
      cleaned = cleaned.replace(/\s+\)/g, ')')

      return cleaned
    },

    /**
     * 处理现货产品参数值变化
     */
    handleSpotParamChange() {
      this.$emit('spot-params-change', this.spotParamsValues)
    },

    /**
     * 通过标签点击选择运算字段
     */
    selectResultField(paramName, index) {
      const formula = this.formulas[index]
      if (!formula) {
        return
      }

      // 更新选中的运算字段
      const newFormulas = this.deepClone(this.formulas)
      newFormulas[index].result = paramName

      // 根据选择的运算字段自动生成公式名称
      const fieldName = this.getFieldDisplayName(paramName)
      newFormulas[index].name = fieldName ? `${fieldName}计算公式` : ''

      // 重置公式验证状态
      newFormulas[index].isValidated = false

      // 更新数据
      this.$emit('input', newFormulas)
    },

    /**
     * 重置公式的验证状态
     * 在参数变更时调用此方法，使公式重新验证
     * @param {Array|String} affectedParams - 受影响的参数名称数组或单个参数名称，如果不提供则重置所有公式
     */
    resetFormulasValidation(affectedParams) {
      if (!this.formulas || !this.formulas.length) {
        return;
      }

      const newFormulas = this.deepClone(this.formulas);
      let hasChanges = false;

      // 遍历所有公式，重置受影响的公式验证状态
      newFormulas.forEach((formula, index) => {
        // 如果没有指定受影响的参数，重置所有公式
        if (!affectedParams) {
          formula.isValidated = false;
          hasChanges = true;
          return;
        }

        // 将单个参数名转换为数组
        const paramArray = Array.isArray(affectedParams) ? affectedParams : [affectedParams];

        // 检查公式是否使用了受影响的参数
        const formulaUsesAffectedParams = this.formulaUsesParams(formula, paramArray);

        // 如果公式使用了受影响的参数或者公式结果是受影响的参数，则重置验证状态
        if (formulaUsesAffectedParams || paramArray.includes(formula.result)) {
          formula.isValidated = false;
          hasChanges = true;
        }
      });

      // 只有在有变化时才更新
      if (hasChanges) {
        this.$emit('input', newFormulas);
      }
    },

    /**
     * 检查公式是否使用了指定的参数
     * @param {Object} formula - 公式对象
     * @param {Array} paramNames - 参数名称数组
     * @returns {Boolean} - 是否使用了任一参数
     */
    formulaUsesParams(formula, paramNames) {
      if (!formula || !formula.formal || !paramNames || !paramNames.length) {
        return false;
      }

      // 获取公式使用的所有参数
      const usedParams = this.getUsedParamsInFormula(formula.formal);

      // 检查是否有任何一个受影响的参数被公式使用
      return usedParams.some(param =>
        paramNames.includes(param.name)
      );
    },

    /**
     * 更新公式依赖
     * 检查参数变更是否影响到公式的有效性，只重置受影响的公式
     */
    updateFormulaDependents() {
      if (!this.formulas || !this.formulas.length || !this.params || !this.params.length) {
        return;
      }

      const newFormulas = this.deepClone(this.formulas);
      let hasChanges = false;
      let affectedParams = []; // 存储可能导致公式无效的参数

      // 检查每个公式
      newFormulas.forEach(formula => {
        // 先检查已验证的公式, 未验证的公式无需处理
        if (!formula.isValidated) {
          return;
        }

        // 检查结果字段是否存在于当前参数列表中
        const resultExists = this.params.some(param => param.name === formula.result);
        if (!resultExists && formula.result) {
          // 结果字段不存在，标记为无效
          formula.isValidated = false;
          hasChanges = true;
          // 记录结果字段为受影响参数
          if (formula.result && !affectedParams.includes(formula.result)) {
            affectedParams.push(formula.result);
          }
        }

        // 检查公式中使用的参数是否都存在
        if (formula.formal) {
          const usedParams = this.getUsedParamsInFormula(formula.formal);
          const missingParams = usedParams.filter(param =>
            !this.params.some(p => p.name === param.name)
          );

          if (missingParams.length > 0) {
            // 有参数不存在，标记为无效
            formula.isValidated = false;
            hasChanges = true;
            // 记录缺失的参数
            missingParams.forEach(param => {
              if (!affectedParams.includes(param.name)) {
                affectedParams.push(param.name);
              }
            });
          }
        }
      });

      // 只有在有变化时才更新
      if (hasChanges) {
        this.$emit('input', newFormulas);
        console.log('公式依赖更新：受影响的参数', affectedParams);
      }
    },

    /**
     * 外部调用方法：验证所有公式
     * 用于父组件在保存时调用
     */
    validateAllFormulas() {
      if (!this.formulas || !this.formulas.length) {
        return true;
      }

      // 标记是否所有公式都验证通过
      let allValid = true;

      // 使用深拷贝避免直接修改props
      const newFormulas = this.deepClone(this.formulas);

      // 遍历并验证每个公式
      for (let i = 0; i < this.formulas.length; i++) {
        const formula = this.formulas[i];

        // 如果已验证，跳过
        if (formula.isValidated) {
          continue;
        }

        // 如果未验证，进行验证
        const isValid = this.validateFormulaSilently(i, newFormulas);
        if (!isValid) {
          allValid = false;
          // 激活未验证通过的面板
          this.activeFormulaName = i.toString();
          break;
        }
      }

      // 更新公式数组，应用验证状态
      if (newFormulas.length > 0) {
        this.$emit('input', newFormulas);
      }

      if (!allValid) {
        this.$message.warning('存在未验证通过的公式，请检查');
      }

      return allValid;
    },
  },
  mounted() {
    // 向父组件暴露验证方法
    if (this.$parent && this.$parent.$options.name) {
      this.$parent.$refs.formulaValidator = this
    }
  },
  beforeDestroy() {
    // 清除引用
    if (this.$parent && this.$parent.$refs.formulaValidator) {
      this.$parent.$refs.formulaValidator = null
    }
  }
}
</script>

<style scoped>
.operation-formula {
  width: 100%;
}

.formula-quick-tools {
  margin-top: 15px;
  border-top: 1px dashed #ebeef5;
  padding-top: 15px;
}

.tool-section {
  margin-bottom: 10px;
}

.tool-section-title {
  font-size: 14px;
  font-weight: bold;
  margin-bottom: 8px;
  color: #606266;
}

.function-groups {
  display: flex;
  flex-wrap: wrap;
  gap: 20px;
}

.tags-container {
  display: flex;
  flex-wrap: wrap;
  gap: 5px;
  margin-bottom: 8px;
}

.tag-group {
  margin-bottom: 10px;
}

.tag-group-title {
  font-size: 13px;
  color: #909399;
  margin-bottom: 5px;
}

.clickable-tag {
  cursor: pointer;
  transition: all 0.2s;
}

.clickable-tag:hover {
  transform: translateY(-2px);
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.formula-help {
  margin-top: 10px;
  padding: 8px;
  background-color: #f5f7fa;
  border-radius: 4px;
  color: #606266;
  font-size: 13px;
}

.formula-help p {
  margin: 5px 0;
}

.formula-display {
  margin-bottom: 15px;
  font-size: 14px;
}

.formula-text {
  font-weight: bold;
  color: #409EFF;
}

.test-result {
  margin-top: 20px;
}

.error-message {
  color: #F56C6C;
}

.result-value {
  font-weight: bold;
  color: #67C23A;
  font-size: 18px;
}

.field-name {
  font-weight: bold;
  color: #409EFF;
}

.formula-test-container {
  max-height: 70vh;
  overflow-y: auto;
  padding: 0 5px;
}

.formula-header {
  margin-bottom: 20px;
}

.params-input-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 10px;
  margin-bottom: 20px;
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

.param-input {
  width: 100%;
}

.param-input /deep/ .el-input-number__decrease,
.param-input /deep/ .el-input-number__increase {
  width: 25px;
}

.spot-product-params {
  width: 100%;
}

.params-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 15px;
  margin-bottom: 20px;
}

.param-input-wrapper {
  display: flex;
  flex-direction: column;
  margin-bottom: 5px;
}

.param-input-label {
  font-size: 14px;
  color: #606266;
  margin-bottom: 8px;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.spot-param-input {
  width: 100%;
}

.field-quick-select {
  margin-top:9px;
}

.quick-select-title {
  font-size: 13px;
  margin-bottom: 5px;
  color: #606266;
}

.operation-tags-wrapper {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  margin-bottom: 0;
  padding: 0;
  margin-top: 0;
  width: 100%;
  line-height: normal;
}
</style>
