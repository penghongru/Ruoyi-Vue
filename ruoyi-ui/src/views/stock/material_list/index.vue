<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="材料编号" prop="code">
        <el-input
            v-model="queryParams.code"
            placeholder="请输入材料编号"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="材料名称" prop="productName">
        <el-input
            v-model="queryParams.productName"
            placeholder="请输入材料名称"
            clearable
            @keyup.enter.native="handleQuery"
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
            v-hasPermi="['stock:material_list:add']"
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
            v-hasPermi="['stock:material_list:edit']"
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
            v-hasPermi="['stock:material_list:remove']"
        >删除
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="material_listList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="材料编号" align="center" prop="code"/>
      <el-table-column label="材料名称" align="center" prop="productName"/>
      <el-table-column label="长度" align="center" prop="length"/>
      <el-table-column label="规格" align="center">
        <el-table-column label="宽度" align="center" prop="width"/>
        <el-table-column label="高度" align="center" prop="height"/>
      </el-table-column>
      <el-table-column label="展开面" align="center">
        <el-table-column label="正" align="center" prop="expandSurfaceFront"/>
        <el-table-column label="反" align="center" prop="expandSurfaceReverse"/>
      </el-table-column>
      <el-table-column label="厚度" align="center" prop="thickness"/>
      <el-table-column label="重量" align="center" prop="weight"/>
      <el-table-column label="喷涂面" align="center" prop="spraySurface"/>
      <el-table-column label="材料数量" align="center" prop="quantity">
        <template slot-scope="scope">
          <el-tag>{{ scope.row.quantity }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="合计" align="center" prop="summary"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['stock:material_list:edit']"
          >修改
          </el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['stock:material_list:remove']"
          >删除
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

    <!-- 添加或修改材料清单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20" class="basic-info-section">
          <el-col :span="24">
            <div class="section-title">基本信息</div>
          </el-col>
          <el-col :span="6">
            <el-form-item label="材料名称" prop="productName">
              <el-input v-model="form.productName" placeholder="请输入材料名称" class="custom-input"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="长度(mm)" prop="length">
              <el-input-number
                  v-model="form.length"
                  placeholder="请输入长度"
                  @change="handleFormulaCalculation"
                  :precision="2"
                  :step="1"
                  :controls="false"
                  class="custom-input-number"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="宽度(mm)" prop="width">
              <el-input-number
                  v-model="form.width"
                  placeholder="请输入宽度"
                  @change="handleFormulaCalculation"
                  :precision="2"
                  :step="1"
                  :controls="false"
                  class="custom-input-number"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="高度(mm)" prop="height">
              <el-input-number
                  v-model="form.height"
                  placeholder="请输入高度"
                  @change="handleFormulaCalculation"
                  :precision="2"
                  :step="1"
                  :controls="false"
                  class="custom-input-number"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="展开正面" prop="expandSurfaceFront">
              <el-input-number
                  v-model="form.expandSurfaceFront"
                  placeholder="请输入展开正面"
                  @change="handleFormulaCalculation"
                  :precision="2"
                  :step="1"
                  :controls="false"
                  class="custom-input-number"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="展开反面" prop="expandSurfaceReverse">
              <el-input-number
                  v-model="form.expandSurfaceReverse"
                  placeholder="请输入展开反面"
                  @change="handleFormulaCalculation"
                  :precision="2"
                  :step="1"
                  :controls="false"
                  class="custom-input-number"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="厚度" prop="thickness">
              <el-input-number
                  v-model="form.thickness"
                  placeholder="请输入厚度"
                  @change="handleFormulaCalculation"
                  :precision="2"
                  :step="0.1"
                  :controls="false"
                  class="custom-input-number"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="重量" prop="weight">
              <el-input
                  v-model="form.weight"
                  placeholder="通过公式计算"
                  disabled
                  class="custom-input disabled-input"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="喷涂面" prop="spraySurface">
              <el-input
                  v-model="form.spraySurface"
                  placeholder="通过公式计算"
                  disabled
                  class="custom-input disabled-input"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="材料数量" prop="quantity">
              <el-input-number
                  v-model="form.quantity"
                  placeholder="请输入材料数量"
                  @change="handleFormulaCalculation"
                  :precision="0"
                  :min="1"
                  :step="1"
                  :controls="true"
                  class="custom-input-number"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="合计" prop="summary">
              <el-input v-model="form.summary" placeholder="自动计算" disabled class="custom-input"/>
            </el-form-item>
          </el-col>

          <!-- 新增合计运算公式配置区域 -->
          <el-col :span="24">
            <el-divider content-position="left">公式配置</el-divider>
            <!-- 重量公式配置 -->
            <div class="formula-config-section">
              <el-form-item label="重量公式">
                <el-input
                    type="textarea"
                    v-model="weightFormula"
                    placeholder="请输入公式表达式，例如：length * width * height * thickness * 0.000001"
                    :rows="2"
                    style="width: 100%;"
                    @focus="setActiveFormulaField('weight')"
                />
                <div class="formula-action-bar">
                  <el-button type="primary" size="small" @click="testWeightFormula">测试公式</el-button>
                  <span class="formula-tips">依赖于合计的计算</span>
                </div>
                <div v-if="weightFormulaTestResult" class="formula-test-result">
                  <el-alert
                      :title="weightFormulaTestResult.success ? '公式有效' : '公式无效'"
                      :type="weightFormulaTestResult.success ? 'success' : 'error'"
                      :description="weightFormulaTestResult.message"
                      show-icon
                      :closable="false"
                      style="margin-top: 10px;"
                  ></el-alert>
                </div>
              </el-form-item>
            </div>

            <!-- 喷涂面公式配置 -->
            <div class="formula-config-section">
              <el-form-item label="喷涂面公式">
                <el-input
                    type="textarea"
                    v-model="spraySurfaceFormula"
                    placeholder="请输入公式表达式，例如：expandSurfaceFront + expandSurfaceReverse"
                    :rows="2"
                    style="width: 100%;"
                    @focus="setActiveFormulaField('spraySurface')"
                />
                <div class="formula-action-bar">
                  <el-button type="primary" size="small" @click="testSpraySurfaceFormula">测试公式</el-button>
                  <span class="formula-tips">依赖于合计和重量的计算</span>
                </div>
                <div v-if="spraySurfaceFormulaTestResult" class="formula-test-result">
                  <el-alert
                      :title="spraySurfaceFormulaTestResult.success ? '公式有效' : '公式无效'"
                      :type="spraySurfaceFormulaTestResult.success ? 'success' : 'error'"
                      :description="spraySurfaceFormulaTestResult.message"
                      show-icon
                      :closable="false"
                      style="margin-top: 10px;"
                  ></el-alert>
                </div>
              </el-form-item>
            </div>

            <!-- 合计公式配置 -->
            <div class="formula-config-section">
              <el-form-item label="合计公式">
                <el-input
                    type="textarea"
                    v-model="summaryFormula"
                    placeholder="请输入公式表达式，例如：length * quantity / 1000"
                    :rows="2"
                    style="width: 100%;"
                    @focus="setActiveFormulaField('summary')"
                />
                <div class="formula-action-bar">
                  <el-button type="primary" size="small" @click="testFormula">测试公式</el-button>
                  <span class="formula-tips">基础计算项</span>
                </div>
                <div v-if="formulaTestResult" class="formula-test-result">
                  <el-alert
                      :title="formulaTestResult.success ? '公式有效' : '公式无效'"
                      :type="formulaTestResult.success ? 'success' : 'error'"
                      :description="formulaTestResult.message"
                      show-icon
                      :closable="false"
                      style="margin-top: 10px;"
                  ></el-alert>
                </div>
              </el-form-item>
            </div>

            <div class="formula-quick-tools">
              <div class="formula-tools-header">
                <i class="el-icon-magic-stick"></i>
                <span>公式构建工具</span>
              </div>
              <el-divider></el-divider>
              <div class="tool-section">
                <div class="tool-section-title">
                  <i class="el-icon-data-line"></i>
                  点击插入字段:
                </div>
                <div class="tags-container">
                  <el-tag
                      v-for="field in formulaFields"
                      :key="field"
                      type="primary"
                      size="small"
                      effect="plain"
                      class="clickable-tag"
                      @click="insertFieldToActiveFormula(field)"
                  >
                    {{ fieldLabelMap[field] }}
                  </el-tag>
                </div>
              </div>
              <div class="tool-section">
                <div class="tool-section-title">
                  <i class="el-icon-operation"></i>
                  点击插入操作符:
                </div>
                <div class="tags-container">
                  <el-tag type="info" size="small" effect="plain" class="clickable-tag operator-tag"
                          @click="insertOperatorToActiveFormula('+')">+ 加
                  </el-tag>
                  <el-tag type="info" size="small" effect="plain" class="clickable-tag operator-tag"
                          @click="insertOperatorToActiveFormula('-')">- 减
                  </el-tag>
                  <el-tag type="info" size="small" effect="plain" class="clickable-tag operator-tag"
                          @click="insertOperatorToActiveFormula('*')">* 乘
                  </el-tag>
                  <el-tag type="info" size="small" effect="plain" class="clickable-tag operator-tag"
                          @click="insertOperatorToActiveFormula('/')">/ 除
                  </el-tag>
                  <el-tag type="info" size="small" effect="plain" class="clickable-tag operator-tag"
                          @click="insertOperatorToActiveFormula('(')">(
                  </el-tag>
                  <el-tag type="info" size="small" effect="plain" class="clickable-tag operator-tag"
                          @click="insertOperatorToActiveFormula(')')">)
                  </el-tag>
                </div>
              </div>
              <div class="formula-tips-section">
                <div class="tip-item">
                  <i class="el-icon-info"></i>
                  <span>当前编辑: <strong>{{
                      activeFormulaField === 'weight' ? '重量公式' : activeFormulaField === 'spraySurface' ? '喷涂面公式' : '合计公式'
                    }}</strong></span>
                </div>
                <div class="tip-item">
                  <i class="el-icon-info"></i>
                  <span>点击输入框可切换当前编辑的公式</span>
                </div>
              </div>
            </div>
          </el-col>

          <el-col :span="24">
            <el-form-item label="备注说明">
              <editor v-model="form.remark" :min-height="192"/>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" icon="el-icon-check" @click="submitForm">确 定</el-button>
        <el-button icon="el-icon-close" @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  addMaterial_list,
  delMaterial_list,
  getMaterial_list,
  listMaterial_list,
  updateMaterial_list
} from "@/api/stock/material_list";

export default {
  name: "Material_list",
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
      selection: [],
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 材料清单表格数据
      material_listList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 扩展元数据时间范围
      dateRangeCreateTime: [],
      // 扩展元数据时间范围
      dateRangeUpdateTime: [],
      // 当前活动公式字段
      activeFormulaField: 'summary',
      // 重量公式 - 使用中文字段名
      weightFormula: "",
      // 喷涂面公式 - 使用中文字段名
      spraySurfaceFormula: "",
      // 合计公式 - 使用中文字段名
      summaryFormula: "",
      // 基础可用字段
      baseFormulaFields: ["length", "width", "height", "expandSurfaceFront", "expandSurfaceReverse", "thickness", "quantity"],
      // 各公式可用字段 - 修改字段依赖关系
      summaryFormulaFields: ["length", "width", "height", "expandSurfaceFront", "expandSurfaceReverse", "thickness", "quantity"],
      weightFormulaFields: ["length", "width", "height", "expandSurfaceFront", "expandSurfaceReverse", "thickness", "quantity", "summary"],
      spraySurfaceFormulaFields: ["length", "width", "height", "expandSurfaceFront", "expandSurfaceReverse", "thickness", "quantity", "summary", "weight"],
      // 当前可用的公式字段列表（根据activeFormulaField动态确定）
      formulaFields: ["length", "width", "height", "expandSurfaceFront", "expandSurfaceReverse", "thickness", "quantity"],
      // 公式测试结果
      weightFormulaTestResult: null,
      spraySurfaceFormulaTestResult: null,
      formulaTestResult: null,
      // 字段中文映射
      fieldLabelMap: {
        "length": "长度(mm)",
        "width": "宽度(mm)",
        "height": "高度(mm)",
        "expandSurfaceFront": "展开正面",
        "expandSurfaceReverse": "展开反面",
        "thickness": "厚度",
        "weight": "重量",
        "spraySurface": "喷涂面",
        "quantity": "材料数量",
        "summary": "合计"
      },
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        code: null,
        productName: null,
        length: null,
        width: null,
        height: null,
        expandSurfaceFront: null,
        expandSurfaceReverse: null,
        thickness: null,
        weight: null,
        spraySurface: null,
        quantity: null,
        summary: null,
        status: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        delFlag: [
          {required: true, message: "删除标记不能为空", trigger: "blur"}
        ],
      }
    };
  },
  created() {
    this.getList();
    // 初始化formulaFields为summary对应的字段列表
    this.formulaFields = this.getAvailableFieldsForFormula('summary');
  },
  methods: {
    /** 查询材料清单列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.dateRangeCreateTime && '' != this.dateRangeCreateTime) {
        this.queryParams.params["beginCreateTime"] = this.dateRangeCreateTime[0];
        this.queryParams.params["endCreateTime"] = this.dateRangeCreateTime[1];
      }
      if (null != this.dateRangeUpdateTime && '' != this.dateRangeUpdateTime) {
        this.queryParams.params["beginUpdateTime"] = this.dateRangeUpdateTime[0];
        this.queryParams.params["endUpdateTime"] = this.dateRangeUpdateTime[1];
      }
      listMaterial_list(this.queryParams).then(response => {
        this.material_listList = response.rows;
        this.total = response.total;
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
        code: null,
        productName: null,
        length: null,
        width: null,
        height: null,
        expandSurfaceFront: null,
        expandSurfaceReverse: null,
        thickness: null,
        weight: '0.000000',
        spraySurface: '0.000000',
        quantity: 1,
        summary: '0.00',
        status: null,
        remark: null,
        metadata: null,
        tenantId: null,
        version: null,
        delFlag: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      };

      // 重置公式为默认值，展示公式之间的依赖关系
      this.weightFormula = "";
      this.spraySurfaceFormula = "";
      this.summaryFormula = "";

      // 重置活动公式字段为summary并更新可用字段
      this.activeFormulaField = 'summary';
      this.formulaFields = this.getAvailableFieldsForFormula('summary');

      // 重置测试结果
      this.weightFormulaTestResult = null;
      this.spraySurfaceFormulaTestResult = null;
      this.formulaTestResult = null;

      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.dateRangeCreateTime = [];
      this.dateRangeUpdateTime = [];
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
      this.title = "添加材料清单";
    },
    /**
     * 获取指定公式字段的可用字段列表
     * @param {string} formulaType 公式类型
     * @returns {Array} 可用字段列表
     */
    getAvailableFieldsForFormula(formulaType) {
      switch (formulaType) {
        case 'weight':
          return this.weightFormulaFields;
        case 'spraySurface':
          return this.spraySurfaceFormulaFields;
        case 'summary':
        default:
          return this.summaryFormulaFields;
      }
    },

    /** 插入字段到活动公式 */
    insertFieldToActiveFormula(field) {
      // 检查字段是否可用于当前公式
      const availableFields = this.getAvailableFieldsForFormula(this.activeFormulaField);
      if (!availableFields.includes(field)) {
        // 如果字段不可用于当前公式，提示用户并返回
        this.$message.warning(`字段"${this.fieldLabelMap[field]}"不能用于当前公式`);
        return;
      }

      // 根据当前活动公式字段，将中文标签插入到相应的公式
      const fieldLabel = this.fieldLabelMap[field];
      switch (this.activeFormulaField) {
        case 'weight':
          this.weightFormula += fieldLabel;
          break;
        case 'spraySurface':
          this.spraySurfaceFormula += fieldLabel;
          break;
        case 'summary':
        default:
          this.summaryFormula += fieldLabel;
          break;
      }
    },

    /** 插入操作符到活动公式 */
    insertOperatorToActiveFormula(operator) {
      // 根据当前活动公式字段，将操作符插入到相应的公式
      switch (this.activeFormulaField) {
        case 'weight':
          this.weightFormula += operator;
          break;
        case 'spraySurface':
          this.spraySurfaceFormula += operator;
          break;
        case 'summary':
        default:
          this.summaryFormula += operator;
          break;
      }
    },

    /** 设置当前活动公式字段 */
    setActiveFormulaField(field) {
      this.activeFormulaField = field;
      // 根据当前活动公式字段更新可用字段列表
      this.formulaFields = this.getAvailableFieldsForFormula(field);
    },

    /**
     * 获取指定公式字段的计算公式
     * @param {string} field 公式字段名称
     * @returns {string} 转换后的计算公式
     */
    getCalculableFormulaByField(field) {
      let formula = '';

      // 根据字段获取相应的公式
      switch (field) {
        case 'weight':
          formula = this.weightFormula;
          break;
        case 'spraySurface':
          formula = this.spraySurfaceFormula;
          break;
        case 'summary':
        default:
          formula = this.summaryFormula;
          break;
      }

      // 创建反向映射（中文->英文）
      const reverseLabelMap = {};
      Object.keys(this.fieldLabelMap).forEach(key => {
        reverseLabelMap[this.fieldLabelMap[key]] = key;
      });

      // 先替换带括号的特殊字段，如"长度(mm)"
      Object.keys(reverseLabelMap).forEach(cnLabel => {
        if (cnLabel.includes('(') || cnLabel.includes(')')) {
          // 转义特殊字符
          const escapedLabel = cnLabel.replace(/(\(|\))/g, '\\$1');
          const regex = new RegExp(escapedLabel, 'g');
          formula = formula.replace(regex, reverseLabelMap[cnLabel]);
        }
      });

      // 再替换其他常规字段
      Object.keys(reverseLabelMap).forEach(cnLabel => {
        if (!cnLabel.includes('(') && !cnLabel.includes(')')) {
          const regex = new RegExp(cnLabel, 'g');
          formula = formula.replace(regex, reverseLabelMap[cnLabel]);
        }
      });

      return formula;
    },

    /** 测试公式 */
    testFormula() {
      this.activeFormulaField = 'summary';
      this.testFormulaByField('summary');
    },

    /** 测试重量公式 */
    testWeightFormula() {
      // 先确保合计已经计算
      this.calculateFieldValue('summary');

      this.activeFormulaField = 'weight';
      this.testFormulaByField('weight');
    },

    /** 测试喷涂面公式 */
    testSpraySurfaceFormula() {
      // 先确保合计和重量已经计算
      this.calculateFieldValue('summary');
      this.calculateFieldValue('weight');

      this.activeFormulaField = 'spraySurface';
      this.testFormulaByField('spraySurface');
    },

    /**
     * 测试指定字段的公式
     * @param {string} field 公式字段名称
     */
    testFormulaByField(field) {
      try {
        // 获取指定字段的可计算公式
        const calculableFormula = this.getCalculableFormulaByField(field);

        // 创建测试用的参数对象
        const testParams = {};
        // 使用该字段对应的可用字段列表
        const availableFields = this.getAvailableFieldsForFormula(field);
        availableFields.forEach(f => {
          // 确保使用parseFloat转换，避免精度丢失
          testParams[f] = this.form[f] !== undefined && this.form[f] !== null
              ? parseFloat(this.form[f])
              : 0;
        });

        // 创建计算函数，确保每个操作数都是明确的数值类型
        const preciseFn = new Function(...Object.keys(testParams), `
          // 确保所有小数部分计算都保持精度
          const calc = ${calculableFormula};
          // 使用parseFloat确保返回数值
          return parseFloat(calc);
        `);

        // 调用函数并获取结果
        const result = preciseFn(...Object.values(testParams));

        // 检查结果是否有效
        if (result === undefined || result === null || isNaN(result)) {
          // 根据字段设置相应的测试结果
          switch (field) {
            case 'weight':
              this.weightFormulaTestResult = {
                success: false,
                message: "公式计算结果无效，请检查公式语法"
              };
              break;
            case 'spraySurface':
              this.spraySurfaceFormulaTestResult = {
                success: false,
                message: "公式计算结果无效，请检查公式语法"
              };
              break;
            case 'summary':
            default:
              this.formulaTestResult = {
                success: false,
                message: "公式计算结果无效，请检查公式语法"
              };
              break;
          }
        } else {
          // 显示完整精度结果
          const formattedResult = parseFloat(result).toFixed(field === 'weight' || field === 'spraySurface' ? 6 : 2);

          // 根据字段设置相应的测试结果
          switch (field) {
            case 'weight':
              this.weightFormulaTestResult = {
                success: true,
                message: `公式计算成功，结果为: ${formattedResult}`
              };
              break;
            case 'spraySurface':
              this.spraySurfaceFormulaTestResult = {
                success: true,
                message: `公式计算成功，结果为: ${formattedResult}`
              };
              break;
            case 'summary':
            default:
              this.formulaTestResult = {
                success: true,
                message: `公式计算成功，结果为: ${formattedResult}`
              };
              break;
          }

          // 更新对应字段的值
          this.form[field] = formattedResult;
        }

        // 更新其他字段
        this.handleFormulaCalculation();
      } catch (error) {
        // 根据字段设置相应的错误信息
        switch (field) {
          case 'weight':
            this.weightFormulaTestResult = {
              success: false,
              message: `公式计算出错: ${error.message}`
            };
            break;
          case 'spraySurface':
            this.spraySurfaceFormulaTestResult = {
              success: false,
              message: `公式计算出错: ${error.message}`
            };
            break;
          case 'summary':
          default:
            this.formulaTestResult = {
              success: false,
              message: `公式计算出错: ${error.message}`
            };
            break;
        }
      }
    },

    /** 根据公式计算所有值 */
    handleFormulaCalculation() {
      // 按照依赖顺序计算：先合计，再重量，最后喷涂面
      // 先计算合计
      this.calculateFieldValue('summary');

      // 再计算重量
      this.calculateFieldValue('weight');

      // 最后计算喷涂面
      this.calculateFieldValue('spraySurface');
    },

    /**
     * 计算指定字段的值
     * @param {string} field 公式字段名称
     */
    calculateFieldValue(field) {
      try {
        // 获取指定字段的可计算公式
        const calculableFormula = this.getCalculableFormulaByField(field);

        // 创建参数对象，确保使用数值类型
        const params = {};
        // 使用该字段对应的可用字段列表
        const availableFields = this.getAvailableFieldsForFormula(field);
        availableFields.forEach(f => {
          // 使用parseFloat保持数值精度
          const value = this.form[f];
          params[f] = value !== null && value !== undefined ? parseFloat(value) : 0;
        });

        // 确保计算过程中保持精度的函数
        const preciseFn = new Function(...Object.keys(params), `
          // 确保所有数值都使用明确的浮点数计算，避免整数除法问题
          const calc = ${calculableFormula};
          return parseFloat(calc) || 0;
        `);

        // 执行计算
        const result = preciseFn(...Object.values(params));

        // 更新字段值，保证计算精度
        if (result !== undefined && result !== null && !isNaN(result)) {
          // 确保结果是浮点数
          const numResult = parseFloat(result);
          // 重量和喷涂面保留6位小数，合计保留2位小数
          this.form[field] = numResult.toFixed(field === 'weight' || field === 'spraySurface' ? 6 : 2);
        }
      } catch (error) {
        console.error(`计算字段 ${field} 出错:`, error);
        // 如果计算出错，设置为0
        this.form[field] = (field === 'weight' || field === 'spraySurface') ? '0.000000' : '0.00';
      }
    },

    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          // 将公式保存到metadata
          let metadata = {};
          try {
            if (this.form.metadata) {
              metadata = JSON.parse(this.form.metadata);
            }
          } catch (error) {
            console.error("解析原有metadata失败", error);
          }

          // 将三个公式转换为英文字段名后再保存
          metadata.weightFormula = this.getCalculableFormulaByField('weight');
          metadata.spraySurfaceFormula = this.getCalculableFormulaByField('spraySurface');
          metadata.summaryFormula = this.getCalculableFormulaByField('summary');

          this.form.metadata = JSON.stringify(metadata);

          if (this.form.id != null) {
            updateMaterial_list(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addMaterial_list(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除材料清单编号为"' + ids + '"的数据项？').then(function () {
        return delMaterial_list(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('stock/material_list/export', {
        ...this.queryParams
      }, `material_list_${new Date().getTime()}.xlsx`)
    },
    /**
     * 为兼容性提供的方法，实际使用getCalculableFormulaByField
     * @returns {string} 转换后的公式
     */
    getCalculableFormula() {
      return this.getCalculableFormulaByField(this.activeFormulaField);
    },

    /** 将英文字段名转换为中文标签 */
    convertFormulaToDisplay(formula) {
      if (!formula) return formula;

      let displayFormula = formula;
      // 替换所有英文字段名为中文标签
      Object.keys(this.fieldLabelMap).forEach(enField => {
        const regex = new RegExp('\\b' + enField + '\\b', 'g'); // 使用边界匹配，避免部分替换
        displayFormula = displayFormula.replace(regex, this.fieldLabelMap[enField]);
      });

      return displayFormula;
    },

    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getMaterial_list(id).then(response => {
        this.form = response.data;
        // 解析metadata中的公式
        if (this.form.metadata) {
          try {
            const metadata = JSON.parse(this.form.metadata);
            // 读取权重公式
            if (metadata.weightFormula) {
              this.weightFormula = this.convertFormulaToDisplay(metadata.weightFormula);
            }
            // 读取喷涂面公式
            if (metadata.spraySurfaceFormula) {
              this.spraySurfaceFormula = this.convertFormulaToDisplay(metadata.spraySurfaceFormula);
            }
            // 读取合计公式
            if (metadata.summaryFormula) {
              this.summaryFormula = this.convertFormulaToDisplay(metadata.summaryFormula);
            }
          } catch (error) {
            console.error("解析metadata失败", error);
          }
        }

        // 如果没有重量、喷涂面或合计值，通过公式计算
        if (!this.form.weight || !this.form.spraySurface || !this.form.summary) {
          this.handleFormulaCalculation();
        }

        this.open = true;
        this.title = "修改材料清单";
      });
    },
  }
};
</script>

<style scoped>
/* 基础样式优化 */
.app-container {
  padding: 20px;
}

/* 表格样式优化 */
.el-table {
  margin-top: 15px;
  border-radius: 4px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.05);
}

/* 表格行悬停效果 */
/deep/ .el-table__row {
  transition: all 0.3s;
}

/deep/ .el-table__row:hover {
  background-color: #f0f7ff !important;
  transform: translateY(-1px);
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.09);
}

/* 表格操作按钮效果 */
/deep/ .el-button--text {
  transition: all 0.3s;
}

/deep/ .el-button--text:hover {
  transform: translateY(-1px);
  text-shadow: 0 1px 2px rgba(0, 0, 0, 0.1);
}

/* 操作按钮间距优化 */
.mb8 {
  margin-bottom: 12px;
}

.mb8 .el-button {
  margin-right: 8px;
  transition: all 0.3s;
}

.mb8 .el-button:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

/* 表单样式优化 */
.el-form-item {
  margin-bottom: 22px;
}

/* 表单中的输入控件样式 */
.el-input-number,
.el-input {
  width: 100%;
}

/* 对话框样式优化 */
/deep/ .el-dialog {
  border-radius: 6px;
  overflow: hidden;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.15);
}

/deep/ .el-dialog__header {
  background-color: #f5f7fa;
  padding: 15px 20px;
  border-bottom: 1px solid #ebeef5;
}

/deep/ .el-dialog__title {
  font-weight: 600;
  color: #303133;
}

/* 对话框内容区样式 */
.el-dialog__body {
  padding: 20px 25px;
}

/* 对话框底部按钮区域 */
/deep/ .el-dialog__footer {
  border-top: 1px solid #ebeef5;
  padding: 15px 20px;
  background-color: #f9f9f9;
}

/* 基础信息区域样式 */
.basic-info-section {
  background-color: #f9fcff;
  border-radius: 4px;
  padding: 16px;
  margin-bottom: 20px;
  border: 1px solid #ebeef5;
}

.section-title {
  font-size: 16px;
  font-weight: 500;
  color: #303133;
  margin-bottom: 16px;
  border-left: 3px solid #409EFF;
  padding-left: 10px;
}

/* 自定义输入框样式 */
.custom-input,
.custom-input-number {
  transition: all 0.3s;
  border-radius: 4px;
}

.custom-input:hover,
.custom-input-number:hover {
  border-color: #409EFF;
}

.disabled-input {
  background-color: #f5f7fa;
  color: #909399;
  border: 1px dashed #dcdfe6;
}

/* 公式配置区样式优化 */
.el-divider {
  margin: 24px 0 16px;
}

.el-divider__text {
  font-size: 16px;
  font-weight: 500;
  color: #303133;
}

/* 公式输入区样式 */
.formula-config-section {
  background-color: #f9f9f9;
  border-radius: 4px;
  padding: 16px;
  margin-bottom: 20px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
  transition: all 0.3s;
}

.formula-config-section:hover {
  box-shadow: 0 3px 8px rgba(0, 0, 0, 0.09);
}

.formula-config-section .el-form-item {
  margin-bottom: 0;
}

.formula-action-bar {
  display: flex;
  align-items: center;
  margin-top: 10px;
}

.formula-tips {
  margin-left: 10px;
  font-size: 13px;
  color: #909399;
  font-style: italic;
}

/* 公式测试结果区域样式 */
.formula-test-result {
  margin-top: 12px;
}

/* 公式工具区样式优化 */
.formula-quick-tools {
  margin-top: 16px;
  border: 1px solid #ebeef5;
  padding: 16px;
  border-radius: 4px;
  background-color: #fafafa;
  box-shadow: 0 2px 6px rgba(0, 0, 0, 0.04);
}

.formula-tools-header {
  font-size: 16px;
  font-weight: 500;
  color: #303133;
  display: flex;
  align-items: center;
}

.formula-tools-header i {
  margin-right: 6px;
  color: #409EFF;
}

.formula-tips-section {
  margin-top: 16px;
  padding: 10px;
  background-color: #ecf5ff;
  border-radius: 4px;
  font-size: 13px;
  color: #606266;
}

.tip-item {
  display: flex;
  align-items: center;
  margin-bottom: 6px;
}

.tip-item:last-child {
  margin-bottom: 0;
}

.tip-item i {
  color: #409EFF;
  margin-right: 6px;
}

.tool-section {
  margin-bottom: 16px;
}

.tool-section:last-child {
  margin-bottom: 0;
}

.tool-section-title {
  font-size: 14px;
  color: #606266;
  margin-bottom: 10px;
  font-weight: 500;
  display: flex;
  align-items: center;
}

.tool-section-title i {
  margin-right: 6px;
  color: #409EFF;
}

.tags-container {
  display: flex;
  flex-wrap: wrap;
}

/* 可点击标签样式优化 */
.clickable-tag {
  cursor: pointer;
  margin-right: 8px;
  margin-bottom: 8px;
  transition: all 0.2s;
}

.clickable-tag:hover {
  transform: translateY(-2px);
  box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
}

.operator-tag {
  background-color: #f0f2f5;
  font-weight: bold;
  min-width: 50px;
  text-align: center;
}

/* 按钮样式优化 */
.dialog-footer {
  margin-top: 10px;
}

.dialog-footer .el-button {
  min-width: 90px;
  transition: all 0.3s;
}

.dialog-footer .el-button:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

/* 列间距调整 */
.el-row {
  margin-bottom: 0 !important;
}

.el-col {
  padding-bottom: 8px;
}

/* 动画效果 */
@keyframes fadeIn {
  from {
    opacity: 0;
    transform: translateY(10px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.el-alert {
  animation: fadeIn 0.3s ease-out;
}
</style>
