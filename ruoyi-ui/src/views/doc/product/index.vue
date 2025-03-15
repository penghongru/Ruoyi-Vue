<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px"
             @submit.native.prevent>
      <el-form-item label="名称" prop="name">
        <el-input
          v-model.trim="queryParams.name"
          placeholder="请输入名称关键字进行模糊搜索"
          clearable
          @keyup.enter.native="handleQuery"
          class="fixed-width-input"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['doc:product:add']"
        >新增
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['doc:product:edit']"
        >修改
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['doc:product:remove']"
        >删除
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['doc:product:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="productList" @selection-change="handleSelectionChange" @row-click="onRowClick"
              border height="calc(100vh - 240px)" class="stable-table" :cell-style="{padding: '8px 0'}"
              border-width="0">
      <el-table-column type="selection" width="50" align="center"/>
      <el-table-column label="编号" align="center" prop="id" width="55"/>
      <el-table-column label="名称" align="center" prop="name" width="150"/>
      <el-table-column label="规格模板" min-width="450" align="center">
        <template slot-scope="scope">
          <div v-if="scope.row.specModal" class="spec-template-container">
            <el-tag
              v-for="(item, index) in Array.isArray(scope.row.specModal) ? scope.row.specModal : []"
              :key="index"
              size="small"
              class="spec-tag"
              :style="{ backgroundColor: getRandomLightColor(item) }">
              {{ item }}
            </el-tag>
          </div>
          <span v-else>-</span>
        </template>
      </el-table-column>
      <el-table-column label="运算公式" align="center" width="200">
        <template slot-scope="scope">
          <div v-if="scope.row.operationFormula" class="formula-display">
            <el-tag type="success" v-if="isJsonFormula(scope.row.operationFormula)" class="formula-count-tag">
              <i class="el-icon-magic-stick"></i> {{ getFormulaCount(scope.row.operationFormula) }}个公式
            </el-tag>
            <span v-else class="formula-text">{{ scope.row.operationFormula }}</span>

            <el-popover
              v-if="isJsonFormula(scope.row.operationFormula)"
              placement="top"
              width="500"
              trigger="hover"
              popper-class="formula-popover">
              <div class="formula-list">
                <div v-for="(formula, index) in parseFormulasForDisplay(scope.row.operationFormula)" :key="index"
                     class="formula-detail-item">
                  <div class="formula-header">
                    <span class="formula-title">
                      <span class="result-param-name">{{ formula.name || '未设置' }}</span> 运算公式
                    </span>
                  </div>
                  <div class="formula-exp">{{ formula.expression }}</div>
                  <div v-if="formula.description" class="formula-desc">说明: {{ formula.description }}</div>
                  <el-divider
                    v-if="index < parseFormulasForDisplay(scope.row.operationFormula).length - 1"></el-divider>
                </div>
              </div>
              <el-button slot="reference" type="text" icon="el-icon-view" class="view-formula-btn">查看详情</el-button>
            </el-popover>
          </div>
          <span v-else>-</span>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark" width="200"/>
      <el-table-column label="创建时间" align="center" prop="createTime" width="160"/>
      <el-table-column label="修改时间" align="center" prop="updateTime" width="160"/>
      <el-table-column label="操作" width="180" fixed="right" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)"
                     v-hasPermi="['doc:product:edit']">修改
          </el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)"
                     v-hasPermi="['doc:product:remove']">删除
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-row :gutter="20" v-if="multipleSelect">
      <el-col :span="1.5" :offset="22" style="margin-top: 20px">
        <el-button type="primary" @click="onMultipleSelectSure">确定</el-button>
      </el-col>
    </el-row>

    <pagination
      v-if="!multipleSelect"
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改产品对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="名称" prop="name">
              <el-input v-model="form.name" placeholder="请输入名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-tabs v-model="activeTab" type="border-card" style="margin-top: 20px"
                 @tab-click="tab => handleTabChange(tab.name)">
          <el-tab-pane label="规格模板" name="specModal" class="compact-tab-pane">
            <div class="spec-modal-container">
              <div class="spec-tags-container">
                <draggable v-model="specModalData.params" :options="{animation: 150, ghostClass: 'ghost'}"
                           handle=".el-tag"
                           @end="specChange">
                  <el-tag
                    :key="tag"
                    v-for="tag in specModalData.params"
                    closable
                    :disable-transitions="false"
                    @close="handleClose(tag)">
                    <i class="el-icon-d-caret drag-handle"></i> {{ tag }}
                  </el-tag>
                </draggable>
              </div>

              <!-- 价格字段选择 -->
              <div class="price-field-select-container" v-if="specModalData.params.length > 0">
                <span class="price-field-label">价格字段：</span>
                <el-select v-model="specModalData.priceField" placeholder="请选择价格字段" size="small">
                  <el-option
                    v-for="item in specModalData.params"
                    :key="item"
                    :label="item"
                    :value="item">
                  </el-option>
                </el-select>
              </div>

              <!-- 重量字段选择 -->
              <div class="price-field-select-container" v-if="specModalData.params.length > 0">
                <span class="price-field-label">重量字段：</span>
                <el-select v-model="specModalData.weightField" placeholder="请选择重量字段" size="small">
                  <el-option
                    v-for="item in specModalData.params"
                    :key="item"
                    :label="item"
                    :value="item">
                  </el-option>
                </el-select>
              </div>

              <!-- 体积字段选择 -->
              <div class="price-field-select-container" v-if="specModalData.params.length > 0">
                <span class="price-field-label">体积字段：</span>
                <el-select v-model="specModalData.volumeField" placeholder="请选择体积字段" size="small">
                  <el-option
                    v-for="item in specModalData.params"
                    :key="item"
                    :label="item"
                    :value="item">
                  </el-option>
                </el-select>
              </div>

              <div class="spec-input-container">
                <el-input
                  class="input-new-tag"
                  v-if="modelEditVisible"
                  v-model="modelInputValue"
                  ref="saveTagInput"
                  size="small"
                  @keyup.enter.native="handleInputConfirm"
                  @blur="handleInputConfirm"
                >
                </el-input>
                <el-button v-else class="button-new-tag" type="primary" size="small" icon="el-icon-plus"
                           @click="showInput">添加参数
                </el-button>
              </div>
            </div>
            <div v-if="specModalData.params.length === 0" class="empty-placeholder">
              <el-empty description="暂无规格参数，请点击添加参数按钮开始创建"></el-empty>
            </div>
          </el-tab-pane>

          <el-tab-pane label="运算公式" name="formula" class="compact-tab-pane">
            <div class="formula-container">
              <div class="formula-tip-container">
                <el-alert
                  title="请按照数据运算的依赖关系依次添加运算公式"
                  type="warning"
                  :closable="false"
                  show-icon
                  class="formula-tip">
                </el-alert>
              </div>
              <div v-if="formulaList.length > 0">
                <draggable v-model="formulaList"
                           :options="{animation: 150, ghostClass: 'sortable-ghost', handle: '.drag-formula-handle'}"
                           class="formula-draggable-container" @start="formulaDragging = true" @end="formulaChange">
                  <el-card v-for="(formula, index) in formulaList" :key="index" class="formula-item" shadow="hover"
                           ref="formulaCards">
                    <div class="formula-item-header">
                      <i class="el-icon-rank drag-formula-handle"></i>
                      <span v-if="formula.name" class="formula-title">
                        <span class="result-param-name">{{ formula.name }}</span> 运算公式
                      </span>
                      <span v-else>运算公式 {{ index + 1 }}</span>
                      <el-button type="danger" icon="el-icon-delete" size="mini" circle
                                 @click.prevent="removeFormula(index)"></el-button>
                    </div>
                    <el-form-item label="结果参数"
                                  :rules="[{required: true, message: '结果参数不能为空', trigger: 'change'}]">
                      <div class="formula-editor">
                        <el-input v-model="formula.name" placeholder="点击右侧参数选择" readonly></el-input>
                        <div class="formula-params">
                          <span class="param-label">必选参数:</span>
                          <el-tag
                            v-for="param in specModalData.params"
                            :key="'result-'+param"
                            size="small"
                            @click="insertResultParam(formula, param)"
                            :class="['clickable-param', formula.name === param ? 'param-selected' : '']">
                            {{ param }}
                          </el-tag>
                        </div>
                      </div>
                    </el-form-item>
                    <el-form-item label="公式内容"
                                  :rules="[{required: true, message: '公式内容不能为空', trigger: 'blur'}]">
                      <div class="formula-editor">
                        <el-input
                          v-model="formula.expression"
                          type="textarea"
                          rows="2"
                          placeholder="请输入公式内容"
                          @click="updateCursorPosition($event, index)"
                          @keyup="updateCursorPosition($event, index)"
                          @focus="updateCursorPosition($event, index)"
                          @mouseup="updateCursorPosition($event, index)"
                          :ref="`expressionInput${index}`">
                        </el-input>
                        <div class="formula-params">
                          <span class="param-label">可用参数:</span>
                          <el-tag
                            v-for="param in specModalData.params"
                            :key="param"
                            size="small"
                            @click="insertParam(formula, param, index)"
                            class="clickable-param">
                            {{ param }}
                          </el-tag>
                        </div>
                      </div>
                    </el-form-item>
                    <el-form-item label="公式说明">
                      <el-input v-model="formula.description" placeholder="请输入公式说明"></el-input>
                    </el-form-item>
                  </el-card>
                </draggable>
              </div>
              <div class="formula-add-btn-container">
                <el-button type="primary" icon="el-icon-plus" @click="addFormula">添加运算公式</el-button>
              </div>
            </div>
          </el-tab-pane>

          <el-tab-pane label="现货产品" name="productSpec" class="compact-tab-pane">
            <el-row :gutter="10" class="mb8">
              <el-col :span="1.5">
                <el-button type="primary" icon="el-icon-plus" size="mini" @click="handleAddProductSpec">添加</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" icon="el-icon-delete" size="mini" @click="handleDeleteProductSpec">删除
                </el-button>
              </el-col>
            </el-row>
            <!-- 卡片式布局替代表格 -->
            <div class="product-spec-cards-container">
              <template v-if="productSpecList.length > 0">
                <el-card v-for="(item, index) in productSpecList" :key="index" class="product-spec-card" shadow="hover">
                  <div slot="header" class="product-spec-card-header">
                    <div class="product-card-header-left">
                      <el-checkbox :value="checkedProductSpec.includes(index+1)"
                                   @change="(val) => handleSingleProductSpecSelect(val, index+1)"></el-checkbox>
                      <span class="header-name-label">规格:</span>
                      <el-input
                        v-model="item.name"
                        placeholder="请输入名称"
                        size="mini"
                        class="header-name-input"></el-input>
                    </div>
                    <el-button
                      type="danger"
                      icon="el-icon-delete"
                      circle
                      size="mini"
                      @click="handleDeleteSingleProductSpec(index)"></el-button>
                  </div>

                  <!-- 产品信息表单 -->
                  <el-form label-width="120px" size="small" class="product-spec-form">
                    <el-row :gutter="5">
                      <!-- 规格参数使用栅格布局 -->
                      <template v-for="(model, modelIndex) in specModalData.params">
                        <el-col :span="12" :key="modelIndex">
                          <el-form-item v-tabskip>
                            <template slot="label">
                              <el-tooltip :content="model" placement="top" :disabled="model.length < 8">
                                <span>{{ model }}</span>
                              </el-tooltip>
                            </template>
                            <el-input v-model="item.settleList[model]" placeholder="请输入参数"></el-input>
                          </el-form-item>
                        </el-col>
                      </template>
                    </el-row>
                  </el-form>
                </el-card>
              </template>

              <!-- 空状态 -->
              <div v-if="productSpecList.length === 0" class="empty-placeholder">
                <el-empty description="暂无现货产品，请点击添加按钮开始创建"></el-empty>
              </div>
            </div>
          </el-tab-pane>
        </el-tabs>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {addProduct, delProduct, getProduct, listProduct, updateProduct} from "@/api/doc/product";
import draggable from 'vuedraggable';

export default {
  name: "Product",
  components: {
    draggable
  },
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
    multipleSelect: {
      type: Boolean,
      default: false,
    },
  },
  data() {
    return {
      modelEditVisible: false,
      modelInputValue: '',
      selection: [],
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 子表选中数据
      checkedProductSpec: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 产品表格数据
      productList: [],
      // 产品规格表格数据
      productSpecList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        name: null,
        specModal: null,
        operationFormula: null,
      },
      // 规格模板数据
      specModalData: {
        params: [],
        priceField: "",
        weightField: "",
        volumeField: ""
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        name: [
          {required: true, message: "名称不能为空", trigger: "blur"}
        ],
      },
      formulaList: [],
      cursorPositions: {}, // 存储每个公式的光标位置
      randomColors: {}, // 存储随机颜色
      formulaDragging: false, // 公式拖拽状态
      activeTab: 'specModal', // 默认激活的标签页
      // 防抖定时器
      searchTimeout: null,
    };
  },
  computed: {
    // 用于兼容旧代码的计算属性
    specModals() {
      return this.specModalData.params || [];
    }
  },
  created() {
    this.getList();
  },
  mounted() {
    // 处理Tab键导航问题
    this.$nextTick(() => {
      this.fixTabNavigation();
    });
  },
  watch: {},
  methods: {
    // 将公式列表转换为JSON格式
    getFormulaJson() {
      if (!this.formulaList || this.formulaList.length === 0) {
        return '';
      }
      return JSON.stringify(this.formulaList);
    },

    // 从JSON解析公式数据
    parseFormulaJson(json) {
      if (!json) {
        this.formulaList = [];
        return;
      }

      try {
        const formulas = JSON.parse(json);
        if (Array.isArray(formulas)) {
          this.formulaList = formulas;
        } else {
          // 兼容旧数据格式，将单个公式转换为列表
          this.formulaList = [{
            name: '',
            expression: json,
            description: ''
          }];
        }
      } catch (error) {
        console.error('解析运算公式JSON失败:', error);
        // 如果解析失败，可能是旧格式的公式字符串，直接作为表达式
        this.formulaList = [{
          name: '',
          expression: json,
          description: ''
        }];
      }
    },

    // 解析规格模板数据
    parseSpecModalData(json) {
      if (!json) {
        this.specModalData = {params: [], priceField: "", weightField: "", volumeField: ""};
        return;
      }

      try {
        const data = JSON.parse(json);

        // 检查是否为新格式（对象格式）
        if (data && typeof data === 'object' && !Array.isArray(data)) {
          this.specModalData = {
            params: data.params || [],
            priceField: data.priceField || "",
            weightField: data.weightField || "",
            volumeField: data.volumeField || ""
          };
        }
        // 处理旧格式（数组格式）
        else if (Array.isArray(data)) {
          this.specModalData = {
            params: data,
            priceField: data.length > 0 ? data[0] : "",
            weightField: data.length > 1 ? data[1] : "",
            volumeField: data.length > 2 ? data[2] : ""
          };
        } else {
          // 兜底处理
          this.specModalData = {params: [], priceField: "", weightField: "", volumeField: ""};
        }
      } catch (error) {
        console.error('解析规格模板JSON失败:', error);
        this.specModalData = {params: [], priceField: "", weightField: "", volumeField: ""};
      }
    },

    specChange() {
      this.$forceUpdate();
    },

    handleClose(tag) {
      // 保存删除前的参数信息，以便后续处理
      const deletedParam = tag;
      
      // 检查是否有公式引用了该参数
      const affectedFormulas = [];
      if (this.formulaList && this.formulaList.length > 0) {
        this.formulaList.forEach((formula, index) => {
          // 检查公式表达式中是否包含被删除的参数
          // 使用更安全的方式检测参数引用，处理特殊字符和中文
          if (formula.expression && this.isParamReferencedInExpression(formula.expression, deletedParam)) {
            affectedFormulas.push({
              index: index + 1,
              name: formula.name || `公式 ${index + 1}`,
              expression: formula.expression
            });
          }
        });
      }

      // 如果有公式引用了该参数，向用户确认是否继续删除
      if (affectedFormulas.length > 0) {
        const confirmMsg = `参数"${deletedParam}"被以下公式引用：\n` +
          affectedFormulas.map(f => `- ${f.name}: ${f.expression}`).join('\n') +
          '\n\n删除此参数可能导致这些公式计算错误。是否继续删除？';
        
        this.$confirm(confirmMsg, '警告', {
          confirmButtonText: '确定删除',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          // 用户确认删除，执行删除操作
          this.executeParamDeletion(deletedParam);
        }).catch(() => {
          // 用户取消删除操作
          this.$message.info('已取消删除操作');
        });
      } else {
        // 没有公式引用该参数，直接执行删除
        this.executeParamDeletion(deletedParam);
      }
    },
    
    // 执行参数删除的实际操作
    executeParamDeletion(deletedParam) {
      // 从规格模板参数列表中删除该参数
      this.specModalData.params.splice(this.specModalData.params.indexOf(deletedParam), 1);

      // 如果删除的是当前的价格字段，重置价格字段
      if (this.specModalData.priceField === deletedParam) {
        this.specModalData.priceField = this.specModalData.params.length > 0 ? this.specModalData.params[0] : "";
      }
      
      // 如果删除的是当前的重量字段，重置重量字段
      if (this.specModalData.weightField === deletedParam) {
        this.specModalData.weightField = this.specModalData.params.length > 0 ? this.specModalData.params[0] : "";
      }
      
      // 如果删除的是当前的体积字段，重置体积字段
      if (this.specModalData.volumeField === deletedParam) {
        this.specModalData.volumeField = this.specModalData.params.length > 0 ? this.specModalData.params[0] : "";
      }

      // 1. 同步删除现货产品列表中对应的参数
      if (this.productSpecList && this.productSpecList.length > 0) {
        this.productSpecList.forEach(product => {
          if (product.settleList && product.settleList[deletedParam] !== undefined) {
            // 使用Vue的响应式方法删除对象属性
            this.$delete(product.settleList, deletedParam);
          }
        });
      }

      // 2. 同步删除以该参数为结果参数的运算公式
      if (this.formulaList && this.formulaList.length > 0) {
        // 找出所有以删除参数为结果参数的公式索引
        const formulasToRemove = [];
        this.formulaList.forEach((formula, index) => {
          if (formula.name === deletedParam) {
            formulasToRemove.push(index);
          }
        });

        // 从后向前删除（避免索引变化导致的问题）
        for (let i = formulasToRemove.length - 1; i >= 0; i--) {
          this.formulaList.splice(formulasToRemove[i], 1);
        }

        // 如果删除了公式，显示提示
        if (formulasToRemove.length > 0) {
          this.$message.warning(`已删除${formulasToRemove.length}个使用参数"${deletedParam}"作为结果的公式`);
        }
      }
      
      // 提示用户删除成功
      this.$message.success(`成功删除参数"${deletedParam}"及相关数据`);
    },

    showInput() {
      this.modelEditVisible = true;
      this.$nextTick(_ => {
        this.$refs.saveTagInput.$refs.input.focus();
      });
    },

    handleInputConfirm() {
      let modelInputValue = this.modelInputValue;
      if (modelInputValue) {
        // 初始化参数数组（兼容旧数据）
        if (!this.specModalData.params) {
          this.specModalData.params = [];
        }

        // 检查是否存在重复的参数名
        if (this.specModalData.params.indexOf(modelInputValue) !== -1) {
          this.$message.warning(`规格参数 "${modelInputValue}" 已存在，请勿重复添加`);
        } else {
          this.specModalData.params.push(modelInputValue);

          // 如果是第一个参数，自动设为价格字段
          if (this.specModalData.params.length === 1) {
            this.specModalData.priceField = modelInputValue;
          }
        }
      }
      this.modelEditVisible = false;
      this.modelInputValue = '';
    },

    /** 查询产品列表 */
    getList() {
      // 先不设置loading，使用防抖后再显示loading状态
      listProduct(this.queryParams).then(response => {
        for (let i = 0; i < response.rows.length; i++) {
          try {
            // 解析规格模板数据
            const specModalJson = response.rows[i].specModal;
            if (specModalJson) {
              const specModalData = JSON.parse(specModalJson);

              // 兼容旧数据格式（数组）和新数据格式（对象）
              if (Array.isArray(specModalData)) {
                response.rows[i].specModal = specModalData;
              } else if (specModalData && typeof specModalData === 'object' && specModalData.params) {
                response.rows[i].specModal = specModalData.params;
              } else {
                response.rows[i].specModal = [];
              }
            } else {
              response.rows[i].specModal = [];
            }
          } catch (e) {
            // 如果解析失败，初始化为空数组
            console.warn('解析规格模板失败', e);
            response.rows[i].specModal = [];
          }
        }
        this.productList = response.rows;
        this.total = response.total;
        this.loading = false;
      }).catch(() => {
        this.loading = false;
      });
    },

    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },

    // 表单重置
    reset() {
      this.form = {
        id: null,
        name: null,
        specModal: null,
        operationFormula: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
        remark: null
      };
      this.productSpecList = [];
      this.specModalData = {params: [], priceField: "", weightField: "", volumeField: ""};
      this.formulaList = [];
      this.resetForm("form");
    },

    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getProduct(id).then(response => {
        this.parseSpecModalData(response.data.specModal);
        this.form = response.data;
        // 解析运算公式JSON
        this.parseFormulaJson(response.data.operationFormula);

        for (let i = 0; i < response.data.productSpecList.length; i++) {
          let settle = response.data.productSpecList[i].settle;
          if (settle === undefined || settle === null || settle === '') {
            response.data.productSpecList[i].settleList = {};
            // 使用 specModalData.params 替代旧的 specModals
            for (let j = 0; j < this.specModalData.params.length; j++) {
              response.data.productSpecList[i].settleList[this.specModalData.params[j]] = "";
            }
          } else {
            this.$set(response.data.productSpecList[i], 'settleList', JSON.parse(settle))
          }
        }
        this.productSpecList = response.data.productSpecList;
        this.open = true;
        this.title = "修改产品";
      });
    },

    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (!valid) return;

        // 验证价格字段是否已设置
        if (this.specModalData.params.length > 0 && !this.specModalData.priceField) {
          this.$modal.msgError("请选择价格字段");
          return;
        }

        // 验证重量字段是否已设置（如果参数列表不为空）
        if (this.specModalData.params.length > 0 && !this.specModalData.weightField) {
          this.$modal.msgWarning("未选择重量字段，某些功能可能无法正常使用");
        }

        // 验证体积字段是否已设置（如果参数列表不为空）
        if (this.specModalData.params.length > 0 && !this.specModalData.volumeField) {
          this.$modal.msgWarning("未选择体积字段，某些功能可能无法正常使用");
        }

        // 验证每个公式都必须有结果参数和公式内容
        let formulaValid = true;
        let errorMsg = '';

        if (this.formulaList.length === 0) {
          this.$modal.msgError("请至少添加一个运算公式");
          return;
        }

        for (let i = 0; i < this.formulaList.length; i++) {
          const formula = this.formulaList[i];
          if (!formula.name) {
            formulaValid = false;
            errorMsg = `公式 ${i + 1} 的结果参数不能为空`;
            break;
          }
          if (!formula.expression) {
            formulaValid = false;
            errorMsg = `公式 ${i + 1} 的公式内容不能为空`;
            break;
          }
        }

        if (!formulaValid) {
          this.$modal.msgError(errorMsg);
          return;
        }

        // 替换规格模板参数中的中文符号为英文符号
        if (this.specModalData.params && this.specModalData.params.length > 0) {
          for (let i = 0; i < this.specModalData.params.length; i++) {
            // 创建一个临时对象来使用 replaceChinaSymbols 方法
            const tempObj = {value: this.specModalData.params[i]};
            this.replaceChinaSymbols(tempObj, 'value');
            this.specModalData.params[i] = tempObj.value;
          }

          // 处理价格字段
          if (this.specModalData.priceField) {
            const tempPriceObj = {value: this.specModalData.priceField};
            this.replaceChinaSymbols(tempPriceObj, 'value');
            this.specModalData.priceField = tempPriceObj.value;
          }

          // 处理重量字段
          if (this.specModalData.weightField) {
            const tempWeightObj = {value: this.specModalData.weightField};
            this.replaceChinaSymbols(tempWeightObj, 'value');
            this.specModalData.weightField = tempWeightObj.value;
          }

          // 处理体积字段
          if (this.specModalData.volumeField) {
            const tempVolumeObj = {value: this.specModalData.volumeField};
            this.replaceChinaSymbols(tempVolumeObj, 'value');
            this.specModalData.volumeField = tempVolumeObj.value;
          }
        }

        // 替换所有公式中的中文符号为英文符号
        this.replaceAllChinaSymbols();

        // 将规格模板数据转为JSON保存
        this.form.specModal = JSON.stringify(this.specModalData);

        // 生成JSON格式的运算公式
        this.form.operationFormula = this.getFormulaJson();

        for (let i = 0; i < this.productSpecList.length; i++) {
          this.productSpecList[i].productName = this.form.name;
          this.productSpecList[i].settle = JSON.stringify(this.productSpecList[i].settleList);
        }
        if (valid) {
          this.form.productSpecList = this.productSpecList;
          if (this.form.id != null) {
            updateProduct(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addProduct(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },

    // 产品规格添加按钮操作
    handleAddProductSpec() {
      let obj = {};
      obj.productName = "";
      obj.name = "";
      obj.settleList = {};
      // 使用 specModalData.params 替代旧的 specModals
      for (let i = 0; i < this.specModalData.params.length; i++) {
        obj.settleList[this.specModalData.params[i]] = '';
      }
      obj.settle = "";
      obj.remark = "";
      // 将新产品规格添加到列表顶部而不是底部
      this.productSpecList.unshift(obj);
      
      // 添加代码：产品添加后修复Tab键导航
      this.$nextTick(() => {
        this.fixTabNavigation();
      });
    },

    // 检查公式中是否使用了已删除的参数
    checkFormulasForDeletedParams() {
      const availableParams = new Set(this.specModalData.params);
      let hasResultWarning = false;
      let hasExpressionWarning = false;
      const affectedFormulas = [];

      this.formulaList.forEach((formula, index) => {
        // 检查结果参数是否存在于当前规格模板参数中
        if (formula.name && !availableParams.has(formula.name)) {
          if (!hasResultWarning) {
            this.$message.warning(`有公式使用了已删除的参数作为结果参数，请检查公式设置`);
            hasResultWarning = true;
          }
          console.warn(`公式 ${index + 1} 的结果参数 "${formula.name}" 已不存在于规格模板中`);
        }
        
        // 检查公式表达式中是否引用了已删除的参数
        if (formula.expression) {
          // 找出表达式中引用的所有已删除参数
          const missingParams = this.findMissingParamsInExpression(formula.expression, availableParams);
          
          if (missingParams.length > 0) {
            affectedFormulas.push({
              index: index + 1,
              name: formula.name || `公式 ${index + 1}`,
              expression: formula.expression,
              missingParams: missingParams
            });
          }
        }
      });

      // 如果有公式表达式引用了不存在的参数，显示警告
      if (affectedFormulas.length > 0 && !hasExpressionWarning) {
        // 生成详细信息展示
        let detailMsg = `<div style="text-align:left;max-height:400px;overflow-y:auto;">
          <p>检测到以下${affectedFormulas.length}个公式中引用了已删除的参数：</p>
          <table style="width:100%;border-collapse:collapse;margin-top:10px;">
            <tr style="background-color:#f5f7fa;font-weight:bold;">
              <th style="padding:8px;border:1px solid #ebeef5;text-align:center;">序号</th>
              <th style="padding:8px;border:1px solid #ebeef5;text-align:center;">公式名称</th>
              <th style="padding:8px;border:1px solid #ebeef5;text-align:center;">被删除参数</th>
              <th style="padding:8px;border:1px solid #ebeef5;text-align:center;">公式表达式</th>
            </tr>`;
            
        affectedFormulas.forEach((formula, idx) => {
          detailMsg += `<tr${idx % 2 === 1 ? ' style="background-color:#fafafa;"' : ''}>
            <td style="padding:8px;border:1px solid #ebeef5;text-align:center;">${formula.index}</td>
            <td style="padding:8px;border:1px solid #ebeef5;">${formula.name}</td>
            <td style="padding:8px;border:1px solid #ebeef5;color:#f56c6c;font-weight:bold;">${formula.missingParams.join(', ')}</td>
            <td style="padding:8px;border:1px solid #ebeef5;font-family:monospace;word-break:break-all;">${formula.expression}</td>
          </tr>`;
        });
        
        detailMsg += `</table>
          <p style="margin-top:15px;color:#f56c6c;">这些公式引用了不存在的参数，可能会导致计算错误，请检查并修正。</p>
        </div>`;

        // 首先显示简短的警告消息
        this.$message.warning(`检测到${affectedFormulas.length}个公式中引用了已删除的参数，点击查看详情`);
        
        // 然后显示包含详细信息的对话框
        this.$alert(detailMsg, '公式参数问题详情', {
          dangerouslyUseHTMLString: true,
          confirmButtonText: '我知道了',
          callback: () => {
            console.log('用户查看了公式参数问题详情');
          }
        });
        
        hasExpressionWarning = true;
        console.warn('以下公式引用了已删除的参数:', affectedFormulas);
      }
    },
    
    // 查找表达式中引用的所有缺失参数
    findMissingParamsInExpression(expression, availableParams) {
      if (!expression) return [];
      
      // 将可用参数转换为数组，并按照长度降序排序（先检查较长的参数名）
      const availableParamsArray = Array.from(availableParams).sort((a, b) => b.length - a.length);
      
      // 查找表达式中引用的所有不在可用参数列表中的参数
      const missingParams = [];
      // 获取潜在参数名称列表（按照特定顺序从公式中提取出来）
      const potentialParams = this.extractPotentialParamsFromExpression(expression);
      
      // 检查每个潜在参数是否在可用参数列表中
      potentialParams.forEach(param => {
        if (!availableParams.has(param) && !this.isNumericConstant(param) && !this.isOperatorKeyword(param)) {
          // 避免重复添加
          if (!missingParams.includes(param)) {
            missingParams.push(param);
          }
        }
      });
      
      return missingParams;
    },
    
    // 从表达式中提取可能的参数名
    extractPotentialParamsFromExpression(expression) {
      if (!expression) return [];
      
      // 创建参数提取结果数组
      const potentialParams = [];
      // 用于跟踪已处理的部分，避免重复处理
      let processedExpression = expression;
      
      // 遍历所有规格模板参数（包括已删除的），尝试在表达式中找到它们
      // 我们使用一个内部的检查函数来防止递归调用extractPotentialParams
      const knownParams = this.getAllHistoricalParams();
      
      // 按参数长度降序排序，优先匹配最长的参数，避免部分匹配问题
      knownParams.sort((a, b) => b.length - a.length);
      
      // 对于表达式中的每个已知参数，将其提取出来
      knownParams.forEach(param => {
        if (processedExpression.includes(param)) {
          // 使用正则表达式检查这个参数是否作为独立单词出现在表达式中
          // 独立意味着它前后是空格、操作符或表达式的开始/结束
          const paramPattern = new RegExp(`(^|[\\s\\+\\-\\*\\/\\(\\)\\[\\]\\{\\}\\,\\.\\>\\<\\=\\!\\&\\|\\^\\~\\%\\?:])(${this.escapeRegExp(param)})([\\s\\+\\-\\*\\/\\(\\)\\[\\]\\{\\}\\,\\.\\>\\<\\=\\!\\&\\|\\^\\~\\%\\?:]|$)`, 'g');
          let match;
          while ((match = paramPattern.exec(processedExpression)) !== null) {
            potentialParams.push(param);
            // 在处理过的表达式中用空格替换已匹配的参数，防止重复匹配
            // 使用前后的分隔符以保持表达式结构
            const beforeMatch = match[1];
            const afterMatch = match[3];
            const replacement = beforeMatch + ' '.repeat(param.length) + afterMatch;
            processedExpression = processedExpression.substring(0, match.index) +
                                 replacement + 
                                 processedExpression.substring(match.index + match[0].length);
            // 重置正则表达式的lastIndex，因为字符串已经改变
            paramPattern.lastIndex = match.index + replacement.length;
          }
        }
      });
      
      // 处理剩余未识别的标记（可能包含未知参数）
      // 将表达式中的运算符和括号替换为空格
      const cleanedExpression = processedExpression.replace(/[\+\-\*\/\(\)\[\]\{\}\,\.\>\<\=\!\&\|\^\~\%\?\:]/g, ' ');
      // 分割剩余表达式并过滤掉纯数字和空字符串
      const remainingTokens = cleanedExpression.split(/\s+/).filter(token => 
        token && !this.isNumericConstant(token) && !this.isOperatorKeyword(token));
      
      // 将剩余标记添加到潜在参数列表
      remainingTokens.forEach(token => {
        if (!potentialParams.includes(token)) {
          potentialParams.push(token);
        }
      });
      
      return potentialParams;
    },
    
    // 获取所有历史参数列表（当前参数+可能的已删除参数）
    getAllHistoricalParams() {
      // 从当前规格模板参数开始
      const params = [...this.specModalData.params];
      
      // 添加所有公式的结果参数（可能包含已删除的参数）
      if (this.formulaList && this.formulaList.length > 0) {
        this.formulaList.forEach(formula => {
          if (formula.name && !params.includes(formula.name)) {
            params.push(formula.name);
          }
        });
      }
      
      // 还可以从公式表达式中提取潜在参数名
      // 但这可能会导致循环依赖，所以我们只使用已知的参数
      
      return params;
    },
    
    // 转义正则表达式特殊字符
    escapeRegExp(string) {
      return string.replace(/[.*+?^${}()|[\]\\]/g, '\\$&');
    },
    
    // 检查字符串是否为数字常量
    isNumericConstant(str) {
      return /^-?\d+(\.\d+)?$/.test(str);
    },
    
    // 检查字符串是否为运算符或关键字
    isOperatorKeyword(str) {
      const operators = ['and', 'or', 'not', 'if', 'else', 'for', 'while', 'function', 'return', 'true', 'false', 'null', 'undefined'];
      return operators.includes(str.toLowerCase());
    },
    
    // 检查公式表达式中是否引用了指定参数
    isParamReferencedInExpression(expression, paramName) {
      if (!expression || !paramName) return false;
      
      // 使用正则表达式检查参数是否作为独立单词出现在表达式中
      // 独立意味着它前后是空格、操作符或表达式的开始/结束
      const paramPattern = new RegExp(`(^|[\\s\\+\\-\\*\\/\\(\\)\\[\\]\\{\\}\\,\\.\\>\\<\\=\\!\\&\\|\\^\\~\\%\\?:])(${this.escapeRegExp(paramName)})([\\s\\+\\-\\*\\/\\(\\)\\[\\]\\{\\}\\,\\.\\>\\<\\=\\!\\&\\|\\^\\~\\%\\?:]|$)`);
      
      return paramPattern.test(expression);
    },
    
    // 判断一个字符串是否为常见的运算符符号
    isOperatorSymbol(str) {
      return ['+', '-', '*', '/', '=', '>', '<', '!', '&', '|', '^', '~', '%', '?', ':'].includes(str);
    },
    
    // 判断一个字符串是否为常见的运算符或保留字
    isOperator(str) {
      const operators = ['and', 'or', 'not', 'if', 'else', 'for', 'while', 'function', 'return', 'true', 'false', 'null', 'undefined'];
      return operators.includes(str.toLowerCase()) || this.isOperatorSymbol(str);
    },

    insertResultParam(formula, param) {
      // 直接设置结果参数
      formula.name = param;
    },
    insertParam(formula, param, formulaIndex) {
      // 确保formulaIndex是有效的
      if (formulaIndex === undefined || formulaIndex < 0 || formulaIndex >= this.formulaList.length) {
        console.error('Invalid formula index:', formulaIndex);
        return;
      }

      // 强制获取当前真实光标位置
      this.updateCursorPositionForced(formulaIndex);

      // 如果表达式为空，直接设置为参数值
      if (!formula.expression) {
        formula.expression = param;

        // 插入后设置光标到末尾
        this.$nextTick(() => {
          const input = this.getInputRef(formulaIndex);
          if (input) {
            input.focus();
            const len = param.length;
            if (input.$refs.textarea) {
              input.$refs.textarea.setSelectionRange(len, len);
              this.cursorPositions[formulaIndex] = len;
            }
          }
        });
        return;
      }

      // 获取当前公式的光标位置，如果未定义则使用末尾位置
      const cursorPos = this.cursorPositions[formulaIndex] !== undefined
        ? this.cursorPositions[formulaIndex]
        : formula.expression.length;

      // 插入参数到光标位置
      const before = formula.expression.substring(0, cursorPos);
      const after = formula.expression.substring(cursorPos);

      // 根据光标前的字符决定是否需要添加空格
      let insertText = param;
      if (before.length > 0 && ![' ', '+', '-', '*', '/', '(', '='].includes(before.slice(-1))) {
        insertText = ' ' + insertText;
      }

      // 更新表达式
      const newExp = before + insertText + after;
      this.$set(formula, 'expression', newExp);

      // 更新光标位置到插入参数后
      const newPosition = cursorPos + insertText.length;
      this.cursorPositions[formulaIndex] = newPosition;

      // 重新聚焦输入框并设置光标位置
      this.$nextTick(() => {
        const input = this.getInputRef(formulaIndex);
        if (input) {
          input.focus();
          if (input.$refs.textarea) {
            input.$refs.textarea.setSelectionRange(newPosition, newPosition);
          }
        }
      });
    },

    // 获取输入框引用
    getInputRef(formulaIndex) {
      if (!this.$refs[`expressionInput${formulaIndex}`] ||
        !this.$refs[`expressionInput${formulaIndex}`][0]) {
        console.warn(`Input reference not found for formula ${formulaIndex}`);
        return null;
      }
      return this.$refs[`expressionInput${formulaIndex}`][0];
    },

    // 更新光标位置
    updateCursorPosition(event, formulaIndex) {
      if (event && event.target && formulaIndex !== undefined) {
        this.cursorPositions[formulaIndex] = event.target.selectionStart;
      }
    },

    // 强制获取当前光标位置
    updateCursorPositionForced(formulaIndex) {
      const input = this.getInputRef(formulaIndex);
      if (input && input.$refs.textarea) {
        this.cursorPositions[formulaIndex] = input.$refs.textarea.selectionStart;
      }
    },
    // 公式拖拽后更新状态
    formulaChange() {
      this.$forceUpdate();
      this.formulaDragging = false;
      console.log('公式顺序已更新');
    },
    // 切换标签页
    handleTabChange(tab) {
      console.log('切换到标签页:', tab);
      // 如果切换到现货产品标签页并且是新增表单，自动检查是否需要添加一行
      if (tab === 'productSpec' && this.productSpecList.length === 0) {
        this.handleAddProductSpec();
      }

      // 如果切换到规格模板标签页，检查是否有公式使用了已被删除的参数
      if (tab === 'specModal' && this.formulaList.length > 0) {
        this.checkFormulasForDeletedParams();
      }
    },

    // 解析公式用于显示
    parseFormulasForDisplay(jsonString) {
      if (!jsonString) {
        return [];
      }

      try {
        const formulas = JSON.parse(jsonString);
        if (Array.isArray(formulas)) {
          return formulas;
        } else {
          // 兼容旧数据格式
          return [{
            name: '',
            expression: jsonString,
            description: ''
          }];
        }
      } catch (error) {
        // 解析失败，当作普通字符串处理
        return [{
          name: '',
          expression: jsonString,
          description: ''
        }];
      }
    },
    isJsonFormula(formula) {
      try {
        JSON.parse(formula);
        return true;
      } catch (e) {
        return false;
      }
    },
    getFormulaCount(formula) {
      if (this.isJsonFormula(formula)) {
        const formulas = JSON.parse(formula);
        return formulas.length;
      }
      return 1;
    },
    getRandomLightColor(seed) {
      // 使用种子值生成一个稳定的颜色，这样相同参数名总是有相同的颜色
      let hash = 0;
      for (let i = 0; i < seed.length; i++) {
        hash = seed.charCodeAt(i) + ((hash << 5) - hash);
      }

      // 生成柔和的背景色，确保文字可读性
      const h = hash % 360;
      return `hsl(${h}, 70%, 85%)`;
    },
    // 替换中文符号为英文符号
    replaceChinaSymbols(obj, field, index) {
      if (!obj[field]) return;

      // 定义中文符号和对应的英文符号映射
      const symbolMap = {
        '（': '(',
        '）': ')',
        '【': '[',
        '】': ']',
        '｛': '{',
        '｝': '}',
        '：': ':',
        '；': ';',
        '，': ',',
        '。': '.',
        '？': '?',
        '！': '!',
        '"': '"',
        '"': '"',
        '\u2018': "'", // 中文单引号（左）
        '\u2019': "'", // 中文单引号（右）
        '＋': '+',
        '－': '-',
        '＊': '*',
        '／': '/',
        '＝': '=',
        '％': '%',
        '＜': '<',
        '＞': '>',
        '＆': '&',
        '｜': '|',
        '～': '~',
        '＾': '^'
      };

      // 获取原始文本
      const originalText = obj[field];

      // 使用一种更直接的方式检查并替换文本
      let result = '';

      // 逐字符处理文本
      for (let i = 0; i < originalText.length; i++) {
        const char = originalText.charAt(i);
        if (symbolMap[char]) {
          result += symbolMap[char];
        } else {
          result += char;
        }
      }

      // 只有当内容有变化时才更新
      if (result !== originalText) {
        this.$set(obj, field, result);
      }

      return result;
    },

    // 批量替换所有公式中的中文符号
    replaceAllChinaSymbols() {
      if (!this.formulaList || this.formulaList.length === 0) return;

      // 遍历所有公式，替换expression中的中文符号
      for (let i = 0; i < this.formulaList.length; i++) {
        const formula = this.formulaList[i];
        if (formula.expression) {
          this.replaceChinaSymbols(formula, 'expression');
        }
        if (formula.description) {
          this.replaceChinaSymbols(formula, 'description');
        }
      }
    },
    /** 搜索按钮操作 */
    handleQuery() {
      // 清除之前的定时器
      if (this.searchTimeout) {
        clearTimeout(this.searchTimeout);
      }

      // 使用防抖，避免频繁触发搜索
      this.searchTimeout = setTimeout(() => {
        this.queryParams.pageNum = 1;
        // 只在真正执行搜索前设置loading状态
        this.loading = true;
        this.getList();
      }, 200);
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.selection = selection;
      this.ids = selection.map(item => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    onRowClick(row) {
      if (!this.singleSelect) {
        return;
      }
      this.$emit('onSingleSelect', row)
    },
    onMultipleSelectSure() {
      if (!this.multipleSelect) {
        return;
      }
      this.$emit('onMultipleSelect', this.selection)
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加产品";
    },

    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除产品编号为"' + ids + '"的数据项？').then(function () {
        return delProduct(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 产品规格序号 */
    rowProductSpecIndex({row, rowIndex}) {
      row.index = rowIndex + 1;
    },
    /** 单个选择产品规格 */
    handleSingleProductSpecSelect(val, index) {
      if (val) {
        // 添加到选中数组
        if (!this.checkedProductSpec.includes(index)) {
          this.checkedProductSpec.push(index);
        }
      } else {
        // 从选中数组中移除
        const idx = this.checkedProductSpec.indexOf(index);
        if (idx !== -1) {
          this.checkedProductSpec.splice(idx, 1);
        }
      }
    },
    /** 删除单个产品规格 */
    handleDeleteSingleProductSpec(index) {
      this.$modal.confirm('是否确认删除该产品规格？').then(() => {
        this.productSpecList.splice(index, 1);
        this.$message.success('删除成功');
      }).catch(() => {
      });
    },
    /** 产品规格删除按钮操作 */
    handleDeleteProductSpec() {
      if (this.checkedProductSpec.length == 0) {
        this.$modal.msgError("请先选择要删除的产品规格数据");
      } else {
        const productSpecList = this.productSpecList;
        const checkedProductSpec = this.checkedProductSpec;
        this.productSpecList = productSpecList.filter(function (item) {
          return checkedProductSpec.indexOf(item.index) == -1
        });
      }
    },
    /** 复选框选中数据 */
    handleProductSpecSelectionChange(selection) {
      this.checkedProductSpec = selection.map(item => item.index)
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('doc/product/export', {
        ...this.queryParams
      }, `product_${new Date().getTime()}.xlsx`)
    },
    addFormula() {
      this.formulaList.push({
        name: '',
        expression: '',
        description: ''
      });
      // 重置新公式的光标位置
      const newIndex = this.formulaList.length - 1;
      this.$nextTick(() => {
        this.cursorPositions[newIndex] = 0;
      });
    },
    removeFormula(index) {
      this.formulaList.splice(index, 1);
    },
    // 修复Tab键导航，确保只有输入框能通过Tab键选中
    fixTabNavigation() {
      // 获取所有表单标签元素
      const formLabels = document.querySelectorAll('.el-form-item__label, .el-form-item__label *');
      formLabels.forEach(label => {
        label.setAttribute('tabindex', '-1');
      });
      
      // 确保所有非输入元素不能通过Tab键选中
      const nonInputElements = document.querySelectorAll('.product-spec-form *:not(input):not(textarea):not(select):not(.el-input):not(.el-select)');
      nonInputElements.forEach(element => {
        if (!element.classList.contains('el-input__inner')) {
          element.setAttribute('tabindex', '-1');
        }
      });
      
      // 确保输入框可以正常接收Tab键焦点
      const inputElements = document.querySelectorAll('.product-spec-form .el-input__inner');
      inputElements.forEach(input => {
        input.removeAttribute('tabindex');
      });
    },
  }
}
</script>
<style>
.el-tag + .el-tag {
  margin-left: 10px;
  margin-bottom: 5px;
}

.button-new-tag {
  margin-left: 10px;
  height: 32px;
  line-height: 30px;
  padding: 0 15px;
}

.input-new-tag {
  width: 150px;
  margin-left: 10px;
  vertical-align: middle;
}

.formula-container {
  margin-bottom: 20px;
}

.formula-item {
  margin-bottom: 15px;
  transition: all 0.3s;
  border: 1px solid #EBEEF5;
  border-radius: 4px;
  box-shadow: 0 2px 5px rgba(0, 0, 0, 0.05);
}

.formula-item:hover {
  border-color: #d1e9ff;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

/* 增强公式卡片内部区分度 */
.formula-item .el-form-item {
  margin-bottom: 15px !important;
  padding: 10px;
  background-color: #f9f9f9;
  border-radius: 4px;
  border-left: 3px solid #409EFF;
}

.formula-item .el-form-item:last-child {
  border-left-color: #67C23A;
  background-color: #f0f9eb;
}

.formula-item .el-form-item:nth-child(2) {
  border-left-color: #E6A23C;
  background-color: #fdf6ec;
}

.formula-item .el-form-item__label {
  font-weight: bold;
  color: #303133;
}

.formula-item-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
  padding: 10px 15px;
  background-color: #ecf5ff;
  border-bottom: 1px solid #d1e9ff;
  border-radius: 4px 4px 0 0;
}

.formula-editor {
  width: 100%;
  margin-bottom: 15px;
}

.formula-params {
  margin-top: 8px;
  padding-top: 8px;
  border-top: 1px dashed #DCDFE6;
  display: flex;
  flex-wrap: wrap;
  align-items: center;
}

.param-label {
  margin-right: 10px;
  font-weight: bold;
  color: #606266;
}

.clickable-param {
  cursor: pointer;
  margin-right: 5px;
  margin-bottom: 5px;
  transition: all 0.3s;
}

.clickable-param:hover {
  transform: scale(1.05);
}

.param-selected {
  background-color: #67C23A;
  color: #fff;
  border-color: #67C23A;
}

.formula-display {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 10px;
  width: 100%;
  height: 100%;
  text-align: center;
  flex-direction: row;
  flex-wrap: nowrap;
  min-height: 30px; /* 确保高度稳定 */
}

.formula-list {
  max-height: 400px;
  overflow-y: auto;
  padding: 16px;
}

.formula-detail-item {
  margin-bottom: 16px;
  background-color: #fafafa;
  border-radius: 8px;
  padding: 12px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
}

.formula-name {
  font-weight: bold;
  margin-bottom: 8px;
  font-size: 14px;
  color: #409EFF;
}

.formula-exp {
  margin: 10px 0;
  padding: 10px;
  background-color: #f8f8f8;
  border-radius: 4px;
  font-family: monospace;
  white-space: pre-wrap;
  word-break: break-all;
  border-left: 3px solid #409EFF;
}

.formula-desc {
  margin-top: 8px;
  color: #606266;
  font-size: 13px;
  font-style: italic;
}

.drag-handle {
  cursor: move;
  margin-right: 8px;
  color: #909399;
}

.ghost {
  opacity: 0.6;
  background-color: #e6f1fc !important;
  border: 1px dashed #409EFF;
}

.sortable-ghost {
  opacity: 0.6;
  background-color: #e6f1fc !important;
  border: 1px dashed #409EFF;
}

.sortable-drag {
  background-color: #ffffff;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
  z-index: 100;
}

.spec-template-container {
  max-height: 120px;
  overflow-y: auto;
  min-height: 30px;
}

.spec-tag {
  margin: 2px !important;
  max-width: 120px;
  overflow: hidden;
  text-overflow: ellipsis;
  transition: all 0.3s;
  border: none;
  color: #606266;
  flex-shrink: 0; /* 防止标签被挤压 */
}

.spec-tag:hover {
  transform: translateY(-2px);
  box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
}

.formula-count-tag {
  padding: 6px 12px;
  border-radius: 16px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  display: inline-flex;
  align-items: center;
  justify-content: center;
  margin: 0;
}

.formula-count-tag i {
  margin-right: 4px;
}

.formula-text {
  font-family: monospace;
  background-color: #f8f8f8;
  padding: 4px 8px;
  border-radius: 4px;
  max-width: 300px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.formula-popover {
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
  border-radius: 8px;
}

.formula-header {
  display: flex;
  justify-content: center;
  align-items: center;
  margin-bottom: 10px;
}

.formula-title {
  font-weight: bold;
  color: #606266;
  font-size: 15px;
  text-align: center;
}

.result-param-name {
  background-color: #f0f9eb;
  color: #67C23A;
  padding: 2px 6px;
  border-radius: 3px;
  border: 1px solid #e1f3d8;
  font-weight: bold;
}

.view-formula-btn {
  transition: all 0.3s;
  margin: 0;
  white-space: nowrap;
}

.view-formula-btn:hover {
  color: #409EFF;
  transform: translateY(-1px);
}

.formula-tip-container {
  display: flex;
  align-items: center;
  margin-bottom: 20px;
  margin-top: 0;
  padding-bottom: 15px;
  border-bottom: 1px dashed #EBEEF5;
}

/* 添加按钮容器样式 */
.formula-add-btn-container {
  text-align: center;
  margin-top: 15px;
  padding-top: 15px;
  border-top: 1px dashed #EBEEF5;
}

.formula-add-btn-container .el-button {
  padding: 10px 20px;
  font-size: 14px;
}

.formula-tip {
  margin-right: 15px;
  flex: 1;
  border-left: 4px solid #E6A23C !important;
  padding: 15px;
  margin-bottom: 0;
}

.formula-tip .el-alert__title {
  font-size: 15px;
  font-weight: bold;
}

.formula-tip .el-alert__icon {
  font-size: 16px;
  margin-right: 10px;
}

.formula-draggable-container {
  width: 100%;
}

.drag-formula-handle {
  cursor: move;
  color: #909399;
  margin-right: 15px;
  font-size: 16px;
  transition: all 0.3s;
  background-color: rgba(255, 255, 255, 0.5);
  padding: 5px;
  border-radius: 3px;
}

.drag-formula-handle:hover {
  color: #409EFF;
  transform: scale(1.2);
  background-color: rgba(255, 255, 255, 0.8);
}

/* 标签页样式优化 */
.el-tabs--border-card {
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  border: 1px solid #EBEEF5;
}

.el-tabs__header {
  background-color: #F5F7FA;
  border-bottom: 1px solid #E4E7ED;
}

.el-tabs__item {
  height: 40px;
  line-height: 40px;
  font-size: 14px;
  font-weight: 500;
  transition: all 0.3s;
}

.el-tabs__item.is-active {
  color: #409EFF;
  background-color: #fff;
  border-right: 1px solid #DCDFE6;
  border-left: 1px solid #DCDFE6;
}

.el-tabs__item:hover {
  color: #409EFF;
}

.el-tab-pane {
  padding: 20px;
  min-height: auto;
  max-height: 600px;
  overflow-y: auto;
}

/* 紧凑型标签页样式 */
.compact-tab-pane {
  padding: 15px !important;
}

.empty-placeholder {
  margin-top: 20px;
  text-align: center;
}

/* 优化标签页整体布局，减少不必要的空间 */
.el-tabs--border-card > .el-tabs__content {
  padding: 0;
}

/* 确保现货产品表格合适的尺寸 */
.el-tabs__content .el-tab-pane[id="pane-productSpec"] {
  max-height: 500px;
  overflow-y: auto;
}

/* 现货产品卡片式布局样式 */
.product-spec-cards-container {
  display: flex;
  flex-direction: column;
  gap: 15px;
  margin-bottom: 20px;
}

.product-spec-card {
  margin-bottom: 15px !important;
  transition: all 0.3s !important;
  border-radius: 4px !important;
  overflow: hidden !important;
  border: 1px solid #EBEEF5 !important;
}

.product-spec-card:hover {
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1) !important;
  transform: translateY(-2px) !important;
  border-color: #d1e9ff !important;
}

.product-spec-card-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.product-card-header-left {
  display: flex;
  align-items: center;
  flex: 1;
}

.header-name-label {
  margin-left: 10px;
  margin-right: 5px;
  font-size: 13px;
  font-weight: bold;
  color: #606266;
}

.header-name-input {
  width: 100px;
}

.header-name-input .el-input__inner {
  height: 28px;
  line-height: 28px;
  border-radius: 4px;
  text-align: left;
}

.product-spec-index {
  font-weight: bold;
  margin-left: 10px;
}

/* 左侧区域包含复选框和序号 */
.product-spec-card-header .left-section {
  display: flex;
  align-items: center;
}

.product-spec-form .el-form-item {
  margin-bottom: 5px !important;
}

/* 优化表单项样式 */
.product-spec-form .el-form-item__label {
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
  line-height: 24px;
  font-weight: bold;
  color: #606266;
  font-size: 13px;
  padding-right: 10px;
  text-align: right;
}

/* 为超长参数名称增加背景色以便区分 */
.product-spec-form .el-tooltip span {
  display: inline-block;
  max-width: 120px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
  vertical-align: middle;
  background-color: #f5f7fa;
  padding: 0 5px;
  border-radius: 3px;
}

.product-spec-form .el-input {
  width: 95%;
  margin-right: 0;
}

.product-spec-form .el-form-item__content {
  line-height: 24px;
  margin-left: 120px !important;
}

/* 调整卡片内间距 */
/* 在较小屏幕上调整布局 */
@media screen and (min-width: 1400px) {
  .product-spec-form .el-row .el-col {
    width: 16.66% !important; /* 每行6个 */
  }
}

@media screen and (max-width: 1399px) and (min-width: 1201px) {
  .product-spec-form .el-row .el-col {
    width: 25% !important; /* 每行4个 */
  }
}

@media screen and (max-width: 1200px) and (min-width: 992px) {
  .product-spec-form .el-row .el-col {
    width: 33.33% !important; /* 每行3个 */
  }
}

@media screen and (max-width: 991px) and (min-width: 769px) {
  .product-spec-form .el-row .el-col {
    width: 50% !important; /* 每行2个 */
  }
}

@media screen and (max-width: 768px) {
  .product-spec-form .el-row .el-col {
    width: 100% !important;
  }
}

/* 优化卡片内间距和布局间距 */
.product-spec-card .el-card__body {
  padding: 5px 5px 5px;
}

.product-spec-form .el-row {
  margin-left: -5px !important;
  margin-right: -5px !important;
}

.product-spec-form .el-col {
  padding-left: 2px !important;
  padding-right: 2px !important;
}

/* 规格模板标签页样式优化 */
.spec-modal-container {
  display: flex;
  flex-direction: column;
  gap: 15px;
  margin-bottom: 20px;
}

.spec-tags-container {
  display: flex;
  flex-wrap: wrap;
  min-height: 40px;
  padding: 10px;
  background-color: #f9f9f9;
  border-radius: 4px;
  border: 1px dashed #dcdfe6;
}

.spec-input-container {
  display: flex;
  justify-content: flex-start;
  margin-top: 10px;
}

/* 拖拽图标样式优化 */
.drag-handle {
  cursor: move;
  margin-right: 8px;
  color: #909399;
}

/* 标签样式优化 */
.el-tag {
  margin: 5px;
  cursor: pointer;
  transition: all 0.2s;
}

.el-tag:hover {
  transform: translateY(-2px);
  box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
}

/* 固定宽度输入框 */
.fixed-width-input {
  width: 220px !important;
}

/* 稳定表格布局 */
.stable-table {
  min-height: 500px;
  width: 100% !important;
  table-layout: fixed !important;
}

.stable-table .el-table__header,
.stable-table .el-table__body {
  width: 100% !important;
}

/* 确保表格充满容器 */
.app-container {
  padding: 16px;
  height: calc(100vh - 84px);
  overflow-y: auto;
}

/* 价格字段选择容器样式 */
.price-field-select-container {
  display: flex;
  align-items: center;
  margin: 10px 0;
  padding: 10px;
  background-color: #f0f9eb;
  border-radius: 4px;
  border: 1px dashed #67C23A;
}

.price-field-label {
  font-weight: bold;
  margin-right: 10px;
  color: #606266;
  min-width: 70px;
}

/* 添加以下样式确保标签不可被Tab键选中 */
.el-form-item__label {
  pointer-events: none;
}

/* 确保Tab键正确工作的辅助样式 */
.product-spec-form .el-form-item {
  outline: none;
}

/* 确保输入框在获取焦点时有明显的视觉反馈 */
.product-spec-form .el-input__inner:focus {
  border-color: #409EFF;
  outline: 0;
  box-shadow: 0 0 0 2px rgba(64, 158, 255, 0.2);
}

/* 确保每个产品的表单元素在Tab键导航中保持在一起 */
.product-spec-card {
  contain: content;
}

/* 禁止标签元素获取焦点 */
.el-form-item__label,
.el-form-item__label * {
  outline: none !important;
}

/* 优化Tab键导航 */
.product-spec-form {
  display: flex;
  flex-direction: column;
}

.product-spec-form .el-row {
  display: flex;
  flex-wrap: wrap;
}

/* 确保输入框可以通过Tab键正确导航 */
.product-spec-form .el-input__inner {
  transition: all 0.2s;
}

.product-spec-form .el-input__inner:focus {
  border-color: #409EFF;
  box-shadow: 0 0 0 2px rgba(64, 158, 255, 0.2);
}
</style>

