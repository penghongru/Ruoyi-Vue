<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="编码" prop="code">
        <el-input
          v-model="queryParams.code"
          placeholder="请输入编码"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="名称" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="请输入名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="产品状态" clearable>
          <el-option label="正常" value="正常" />
          <el-option label="禁用" value="禁用" />
        </el-select>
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
        >新增</el-button>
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
        >修改</el-button>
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
        >删除</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table
      v-loading="loading"
      :data="productList"
      @selection-change="handleSelectionChange"
      @row-click="onRowClick"
      border
    >
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="编号" align="center" prop="id" width="70" />
      <el-table-column label="编码" align="center" prop="code" width="180"/>
      <el-table-column label="名称" align="center" prop="name" min-width="120" />
      <el-table-column label="规格模板" align="center" min-width="350">
        <template slot-scope="scope">
          <div v-if="scope.row.specModal">
            <div class="spec-preview">
              <div class="spec-fields" v-if="getSpecModal(scope.row)">
                <el-tooltip effect="dark" content="价格字段（必填）" placement="top">
                  <el-tag size="mini" type="primary" class="special-field-tag">
                    <i class="el-icon-price-tag"></i> 价格: {{ getSpecModal(scope.row).price || '未设置' }}
                  </el-tag>
                </el-tooltip>
                <el-tooltip effect="dark" content="重量字段（必填）" placement="top">
                  <el-tag size="mini" type="warning" class="special-field-tag">
                    <i class="el-icon-heavy-rain"></i> 重量: {{ getSpecModal(scope.row).weight || '未设置' }}
                  </el-tag>
                </el-tooltip>
                <el-tooltip effect="dark" content="体积字段（必填）" placement="top">
                  <el-tag size="mini" type="info" class="special-field-tag">
                    <i class="el-icon-box"></i> 体积: {{ getSpecModal(scope.row).volume || '未设置' }}
                  </el-tag>
                </el-tooltip>
              </div>
              <div class="params-list" v-if="getSpecParams(scope.row).length > 0">
                <template v-if="getSpecParams(scope.row).length <= 10 || scope.row.showAllParams">
                  <el-tag
                    v-for="param in getSpecParams(scope.row)"
                    :key="param.name"
                    size="mini"
                    effect="plain"
                    class="param-tag-item"
                  >
                    {{ param.name }}{{ param.unit ? `(${param.unit})` : '' }}
                  </el-tag>
                </template>
                <template v-else>
                  <el-tag
                    v-for="param in getSpecParams(scope.row).slice(0, 8)"
                    :key="param.name"
                    size="mini"
                    effect="plain"
                    class="param-tag-item"
                  >
                    {{ param.name }}{{ param.unit ? `(${param.unit})` : '' }}
                  </el-tag>
                  <el-button
                    type="text"
                    size="mini"
                    @click="toggleParamsDisplay(scope.row)"
                  >
                    {{ scope.row.showAllParams ? '收起' : '显示全部' + getSpecParams(scope.row).length + '个参数' }}
                  </el-button>
                </template>
              </div>
            </div>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="运算公式" align="center" min-width="350">
        <template slot-scope="scope">
          <div v-if="scope.row.operationFormula">
            <div class="formula-preview">
              <div class="formula-tag-list" v-if="getFormulas(scope.row).length > 0">
                <template v-if="getFormulas(scope.row).length <= 8 || scope.row.showAllFormulas">
                  <el-tag
                    v-for="formula in getFormulas(scope.row)"
                    :key="formula.name"
                    size="mini"
                    effect="plain"
                    class="formula-tag-item"
                    :type="getFormulaTagType(formula)"
                  >
                    <el-tooltip effect="dark" :content="formula.formal" placement="top">
                      <span>{{ formula.result }}</span>
                    </el-tooltip>
                  </el-tag>
                </template>
                <template v-else>
                  <el-tag
                    v-for="formula in getFormulas(scope.row).slice(0, 6)"
                    :key="formula.name"
                    size="mini"
                    effect="plain"
                    class="formula-tag-item"
                    :type="getFormulaTagType(formula)"
                  >
                    <el-tooltip effect="dark" :content="formula.formal" placement="top">
                      <span>{{ formula.result }} </span>
                    </el-tooltip>
                  </el-tag>
                  <el-button
                    type="text"
                    size="mini"
                    @click="toggleFormulasDisplay(scope.row)"
                  >
                    {{ scope.row.showAllFormulas ? '收起' : '显示全部' + getFormulas(scope.row).length + '个公式' }}
                  </el-button>
                </template>
              </div>
              <div v-else class="no-data-hint">
                <span class="text-muted">无公式</span>
              </div>
            </div>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="状态" align="center" prop="status" width="80">
        <template slot-scope="scope">
          <el-tag :type="scope.row.status === '正常' ? 'success' : 'info'">{{ scope.row.status }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="创建时间" align="center" prop="createTime" width="160" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" min-width="50">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['doc:product:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['doc:product:remove']"
          >删除</el-button>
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

    <!-- 添加或修改产品管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="120px">
        <el-tabs v-model="activeTab">
          <el-tab-pane label="基本信息" name="basic">
            <el-row :gutter="20">
              <el-col :span="8">
                <el-form-item label="产品编码" prop="code">
                  <el-input v-model="form.code" disabled placeholder="保存后自动生成编码" />
                  <div class="form-tip">产品编码由系统自动生成，不允许手动修改</div>
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="产品名称" prop="name">
                  <el-input v-model="form.name" placeholder="请输入产品名称" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="产品状态" prop="status">
                  <el-select v-model="form.status" placeholder="请选择产品状态" style="width: 100%;">
                    <el-option label="正常" value="正常" />
                    <el-option label="禁用" value="禁用" />
                  </el-select>
                </el-form-item>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <el-form-item label="备注">
                  <editor v-model="form.remark" :min-height="192"/>
                </el-form-item>
              </el-col>
            </el-row>
          </el-tab-pane>

          <el-tab-pane label="规格模板" name="specModal" class="full-width-content">
            <specification-template
              v-model="specModalObj"
              :formulas="operationFormulaArray"
              @param-renamed="handleParamRenamed"
              @param-removed="handleParamRemoved"
              @param-added="handleParamAdded"
            />
          </el-tab-pane>

          <el-tab-pane label="运算公式" name="formula">
            <operation-formula
              v-model="operationFormulaArray"
              :params="specModalObj.params"
              ref="operationFormula"
            />
          </el-tab-pane>

          <el-tab-pane label="现货产品" name="spotProducts">
            <spot-products
              v-model="productSpecList"
              :spec-modal-obj="specModalObj"
              :operation-formula-array="operationFormulaArray"
              :parent-form="form"
              @add="onProductSpecAdded"
              @delete="onProductSpecDeleted"
              @delete-one="onProductSpecDeleted"
            />
          </el-tab-pane>
        </el-tabs>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 查看规格模板对话框 -->
    <el-dialog title="规格模板详情" :visible.sync="specModalDialogVisible" width="100%" append-to-body>
      <el-descriptions :column="1" border>
        <el-descriptions-item label="价格字段">{{ viewingSpecModal.price }}</el-descriptions-item>
        <el-descriptions-item label="重量字段">{{ viewingSpecModal.weight }}</el-descriptions-item>
        <el-descriptions-item label="体积字段">{{ viewingSpecModal.volume }}</el-descriptions-item>
      </el-descriptions>

      <el-divider content-position="left">规格参数列表</el-divider>

      <el-table :data="viewingSpecModal.params" border style="width: 100%; margin-top: 10px;">
        <el-table-column type="index" label="序号" width="70" align="center" />
        <el-table-column prop="name" label="参数名称" />
        <el-table-column prop="unit" label="参数单位" />
      </el-table>
    </el-dialog>

    <!-- 查看运算公式对话框 -->
    <el-dialog title="运算公式详情" :visible.sync="formulaDialogVisible" width="60%" append-to-body>
      <el-table :data="viewingFormula" border style="width: 100%">
        <el-table-column type="index" label="序号" width="70" align="center" />
        <el-table-column prop="name" label="公式名称" width="150" />
        <el-table-column prop="desc" label="公式说明" width="200" />
        <el-table-column prop="result" label="结果字段" width="150" />
        <el-table-column prop="formal" label="公式内容" />
      </el-table>
    </el-dialog>
  </div>
</template>

<script>
import { listProduct, getProduct, delProduct, addProduct, updateProduct } from "@/api/doc/product";
import productMixin from '@/mixins/productMixin';
import SpecificationTemplate from './components/SpecificationTemplate';
import OperationFormula from './components/OperationFormula';
import SpotProducts from './components/SpotProducts';
import { validateProduct, formatProductStatus } from '@/utils/productUtils';

export default {
  name: "Product",
  components: {
    SpecificationTemplate,
    OperationFormula,
    SpotProducts
  },
  mixins: [productMixin],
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
      drag: false,
      // 活动标签页
      activeTab: 'basic',
      // 活动公式折叠面板
      activeFormulaName: '0',
      // 规格模板对象
      specModalObj: {
        price: '',
        weight: '',
        volume: '',
        params: []
      },
      // 运算公式数组
      operationFormulaArray: [],
      // 当前编辑的现货产品参数
      currentProductParams: {},
      // 当前编辑的现货产品索引
      currentProductIndex: -1,
      // 参数设置对话框可见性
      paramsDialogVisible: false,
      // 规格模板对话框可见性
      specModalDialogVisible: false,
      // 正在查看的规格模板
      viewingSpecModal: {
        price: '',
        weight: '',
        volume: '',
        params: []
      },
      // 运算公式对话框可见性
      formulaDialogVisible: false,
      // 正在查看的运算公式
      viewingFormula: [],
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      selection: [],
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
      // 产品管理表格数据
      productList: [],
      // 产品规格管理表格数据
      productSpecList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 更新时间时间范围
      dateRangeCreateTime: [],
      // 更新时间时间范围
      dateRangeUpdateTime: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        code: null,
        name: null,
        status: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        // 编码由系统自动生成，不需要验证
        name: [
          { required: true, message: "产品名称不能为空", trigger: "blur" }
        ],
        status: [
          { required: true, message: "产品状态不能为空", trigger: "change" }
        ]
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    // 工具函数
    formatProductStatus,

    /**
     * 查询产品管理列表
     * 获取产品列表数据，处理查询参数和日期范围
     */
    getList() {
      this.loading = true;
      this.queryParams.params = {};

      // 处理日期范围
      if (this.dateRangeCreateTime && this.dateRangeCreateTime.length > 0) {
        this.queryParams.params["beginCreateTime"] = this.dateRangeCreateTime[0];
        this.queryParams.params["endCreateTime"] = this.dateRangeCreateTime[1];
      }

      if (this.dateRangeUpdateTime && this.dateRangeUpdateTime.length > 0) {
        this.queryParams.params["beginUpdateTime"] = this.dateRangeUpdateTime[0];
        this.queryParams.params["endUpdateTime"] = this.dateRangeUpdateTime[1];
      }

      listProduct(this.queryParams).then(response => {
        this.productList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },

    /**
     * 取消按钮操作
     * 关闭对话框并重置表单
     */
    cancel() {
      this.open = false;
      this.reset();
    },

    /**
     * 表单重置
     * 重置表单数据、规格模板对象和运算公式数组
     */
    reset() {
      this.form = {
        id: null,
        code: null,
        name: null,
        specModal: null,
        operationFormula: null,
        status: '正常',
        remark: null,
        metadata: null
      };

      // 重置规格模板对象
      this.specModalObj = {
        price: '',
        weight: '',
        volume: '',
        params: []
      };

      // 重置运算公式数组
      this.operationFormulaArray = [];
      this.productSpecList = [];
      this.resetForm("form");
    },

    /**
     * 搜索按钮操作
     */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },

    /**
     * 重置按钮操作
     */
    resetQuery() {
      this.dateRangeCreateTime = [];
      this.dateRangeUpdateTime = [];
      this.resetForm("queryForm");
      this.handleQuery();
    },

    /**
     * 多选框选中数据
     */
    handleSelectionChange(selection) {
      this.selection = selection;
      this.ids = selection.map(item => item.id);
      this.single = selection.length !== 1;
      this.multiple = !selection.length;
    },

    /**
     * 行点击事件
     */
    onRowClick(row) {
      if (!this.singleSelect) {
        return;
      }
      this.$emit('onSingleSelect', row);
    },

    /**
     * 多选确认
     */
    onMultipleSelectSure() {
      if (!this.multipleSelect) {
        return;
      }
      this.$emit('onMultipleSelect', this.selection);
    },

    /**
     * 新增按钮操作
     */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加产品";
      this.activeTab = 'basic';
    },

    /**
     * 修改按钮操作
     */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids;

      getProduct(id).then(response => {
        this.form = response.data;

        // 解析规格模板JSON字符串
        if (this.form.specModal) {
          this.specModalObj = this.parseJsonSafely(this.form.specModal, {
            price: '',
            weight: '',
            volume: '',
            params: []
          });
        }

        // 解析运算公式JSON字符串
        if (this.form.operationFormula) {
          this.operationFormulaArray = this.parseJsonSafely(this.form.operationFormula, []);
          if (!Array.isArray(this.operationFormulaArray)) {
            this.operationFormulaArray = [];
          }
        }

        // 设置现货产品列表
        this.productSpecList = response.data.productSpecList || [];

        // 为每个现货产品添加settleObj属性
        this.productSpecList.forEach(productSpec => {
          if (productSpec.settle) {
            try {
              productSpec.settleObj = JSON.parse(productSpec.settle);
            } catch (e) {
              console.error('解析产品规格settle字段失败:', e);
              productSpec.settleObj = {};
            }
          } else {
            productSpec.settleObj = {};
          }

          // 确保所有参数都有初始值
          if (this.specModalObj && this.specModalObj.params) {
            this.specModalObj.params.forEach(param => {
              if (productSpec.settleObj[param.name] === undefined) {
                productSpec.settleObj[param.name] = 0;
              }
            });
          }
        });

        this.open = true;
        this.title = "修改产品";
        this.activeTab = 'basic';
      });
    },

    /**
     * 提交按钮
     */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          // 验证规格模板中的特殊字段是否已填写
          if (!this.specModalObj.params || this.specModalObj.params.length === 0) {
            this.$message.error('规格模板中至少需要添加一个规格参数');
            this.activeTab = 'specModal';
            return;
          }

          if (!this.specModalObj.price) {
            this.$message.error('规格模板中的价格字段不能为空');
            this.activeTab = 'specModal';
            return;
          }

          // 验证价格字段是否在参数列表中存在
          const priceParamExists = this.specModalObj.params.some(param => param.name === this.specModalObj.price);
          if (!priceParamExists) {
            this.$message.error('规格模板中选择的价格字段不存在于参数列表中');
            this.activeTab = 'specModal';
            return;
          }

          if (!this.specModalObj.weight) {
            this.$message.error('规格模板中的重量字段不能为空');
            this.activeTab = 'specModal';
            return;
          }

          // 验证重量字段是否在参数列表中存在
          const weightParamExists = this.specModalObj.params.some(param => param.name === this.specModalObj.weight);
          if (!weightParamExists) {
            this.$message.error('规格模板中选择的重量字段不存在于参数列表中');
            this.activeTab = 'specModal';
            return;
          }

          if (!this.specModalObj.volume) {
            this.$message.error('规格模板中的体积字段不能为空');
            this.activeTab = 'specModal';
            return;
          }

          // 验证体积字段是否在参数列表中存在
          const volumeParamExists = this.specModalObj.params.some(param => param.name === this.specModalObj.volume);
          if (!volumeParamExists) {
            this.$message.error('规格模板中选择的体积字段不存在于参数列表中');
            this.activeTab = 'specModal';
            return;
          }

          // 验证运算公式
          if (this.operationFormulaArray && this.operationFormulaArray.length > 0) {
            // 首先主动验证所有公式
            let allValid = true;

            if (this.$refs.operationFormula) {
              allValid = this.$refs.operationFormula.validateAllFormulas();
            }

            // 如果验证不通过
            if (!allValid) {
              this.activeTab = 'formula'; // 切换到运算公式标签页
              return;
            }

            // 二次检查，确保所有公式都已验证
            const unverifiedFormulas = this.operationFormulaArray.filter(formula => !formula.isValidated);

            if (unverifiedFormulas.length > 0) {
              this.$message.error(`存在${unverifiedFormulas.length}个未验证的公式，请先验证所有公式后再保存`);
              this.activeTab = 'formula'; // 切换到运算公式标签页

              // 找到第一个未验证的公式，激活它的面板
              if (this.$refs.operationFormula) {
                const firstUnverifiedIndex = this.operationFormulaArray.findIndex(formula => !formula.isValidated);
                if (firstUnverifiedIndex >= 0) {
                  this.$refs.operationFormula.activeFormulaName = firstUnverifiedIndex.toString();
                }
              }

              return;
            }
          }

          // 验证产品数据完整性
          const formData = this.deepClone(this.form);

          // 新增时不提交code字段，让后端自动生成
          if (!formData.id) {
            formData.code = undefined;
          }

          // 保存规格模板和运算公式到表单
          formData.specModal = JSON.stringify(this.specModalObj);
          formData.operationFormula = JSON.stringify(this.operationFormulaArray);

          // 处理现货产品列表
          this.productSpecList.forEach(item => {
            // 确保产品ID和名称正确
            item.productId = formData.id;
            item.productName = formData.name;
          });

          formData.productSpecList = this.productSpecList;

          // 验证产品数据
          const validation = validateProduct(formData);
          if (!validation.valid) {
            this.$message.error(`表单数据不完整: ${validation.errors.join(', ')}`);
            return;
          }

          if (formData.id != null) {
            updateProduct(formData).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addProduct(formData).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },

    /**
     * 删除按钮操作
     */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除产品编号为"' + ids + '"的数据项？').then(function() {
        return delProduct(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },

    /**
     * 更多操作命令处理
     */
    handleCommand(command, row) {
      switch (command) {
        case 'viewSpecs':
          this.viewProductSpecs(row);
          break;
        case 'toggleStatus':
          this.toggleProductStatus(row);
          break;
      }
    },

    /**
     * 查看产品规格列表
     */
    viewProductSpecs(row) {
      this.reset();
      getProduct(row.id).then(response => {
        this.form = response.data;
        this.productSpecList = response.data.productSpecList || [];
        this.open = true;
        this.title = "查看现货产品";
        this.activeTab = 'spotProducts';
      });
    },

    /**
     * 切换产品状态
     */
    toggleProductStatus(row) {
      const newStatus = row.status === '正常' ? '禁用' : '正常';
      const statusText = newStatus === '正常' ? '启用' : '禁用';

      this.$modal.confirm(`确认要${statusText}该产品吗？`).then(() => {
        const data = { id: row.id, status: newStatus };
        updateProduct(data).then(() => {
          this.$modal.msgSuccess(`${statusText}成功`);
          this.getList();
        });
      }).catch(() => {});
    },

    /**
     * 现货产品序号
     */
    rowProductSpecIndex({ row, rowIndex }) {
      row.index = rowIndex + 1;
    },

    /**
     * 现货产品添加事件处理
     */
    onProductSpecAdded(productSpec) {
      console.log('现货产品添加:', productSpec);
    },

    /**
     * 现货产品删除事件处理
     */
    onProductSpecDeleted(productSpec, index) {
      console.log('现货产品删除:', productSpec, index);
    },

    /**
     * 查看规格模板
     * @param {Object} row 产品行对象
     */
    viewSpecModal(row) {
      if (row.specModal) {
        this.viewingSpecModal = this.parseJsonSafely(row.specModal, {
          price: '',
          weight: '',
          volume: '',
          params: []
        });

        this.specModalDialogVisible = true;
      } else {
        this.$message.info("该产品未设置规格模板");
      }
    },

    /**
     * 获取规格模板对象
     * 将JSON字符串解析为对象
     * @param {Object} row 产品行对象
     * @returns {Object} 规格模板对象
     */
    getSpecModal(row) {
      if (!row.specModal) return null;
      return this.parseJsonSafely(row.specModal, {
        price: '',
        weight: '',
        volume: '',
        params: []
      });
    },

    /**
     * 获取规格参数列表
     * @param {Object} row 产品行对象
     * @returns {Array} 规格参数数组
     */
    getSpecParams(row) {
      const specModal = this.getSpecModal(row);
      return specModal ? specModal.params || [] : [];
    },

    /**
     * 获取规格参数的格式化列表，用于tooltip展示
     * @param {Object} row 产品行对象
     * @returns {String} 格式化后的参数列表字符串
     */
    getSpecParamsList(row) {
      const params = this.getSpecParams(row);
      if (params.length === 0) return '无参数';

      return params.map(p => `${p.name}${p.unit ? '(' + p.unit + ')' : ''}`).join('、');
    },

    /**
     * 查看运算公式
     * @param {Object} row 产品行对象
     */
    viewOperationFormula(row) {
      if (row.operationFormula) {
        this.viewingFormula = this.parseJsonSafely(row.operationFormula, []);
        if (!Array.isArray(this.viewingFormula)) {
          this.viewingFormula = [];
        }
        this.formulaDialogVisible = true;
      } else {
        this.$message.info("该产品未设置运算公式");
      }
    },

    /**
     * 获取运算公式列表
     * @param {Object} row 产品行对象
     * @returns {Array} 运算公式数组
     */
    getFormulas(row) {
      if (!row.operationFormula) return [];
      const formulas = this.parseJsonSafely(row.operationFormula, []);
      return Array.isArray(formulas) ? formulas : [];
    },

    /**
     * 处理参数重命名 - 从SpecificationTemplate组件调用
     * 更新公式中的参数引用并重新验证相关公式
     * @param {Object} param0 包含旧名称和新名称的对象
     */
    handleParamRenamed({ oldName, newName }) {
      // 通知OperationFormula组件更新公式中的参数引用
      this.$refs.operationFormula.updateParamReferences(oldName, newName);

      // 只重置使用了旧参数名的公式的验证状态
      this.$refs.operationFormula.resetFormulasValidation(oldName);

      // 更新现货产品中的参数名称
      this.updateProductSpecParams({oldName, newName, type: 'rename'});
    },

    /**
     * 处理参数删除 - 从SpecificationTemplate组件调用
     * 移除使用了该参数的公式
     * @param {String} paramName 参数名称
     */
    handleParamRemoved(paramName) {
      // 通知OperationFormula组件移除使用了该参数的公式
      this.$refs.operationFormula.removeFormulasUsingParam(paramName);

      // 只重置使用了该参数的公式的验证状态
      this.$refs.operationFormula.resetFormulasValidation(paramName);

      // 从现货产品中移除该参数
      this.updateProductSpecParams({paramName, type: 'remove'});
    },

    /**
     * 处理参数添加 - 从SpecificationTemplate组件调用
     * 将新参数添加到现有现货产品中
     * @param {Object} newParam 新参数对象
     */
    handleParamAdded(newParam) {
      // 将新参数添加到现有现货产品中
      this.updateProductSpecParams({newParam, type: 'add'});

      // 新参数添加不需要重置任何公式的验证状态，因为现有公式中不可能使用新参数
      // 所以这里不再调用resetFormulasValidation方法
    },

    /**
     * 更新现货产品中的参数
     * 处理参数重命名、删除和添加的情况
     * @param {Object} options 更新选项
     */
    updateProductSpecParams(options) {
      if (!this.productSpecList || this.productSpecList.length === 0) {
        return;
      }

      const {type, oldName, newName, paramName, newParam} = options;

      // 更新每个现货产品规格
      this.productSpecList.forEach(productSpec => {
        // 确保settleObj存在
        if (!productSpec.settleObj) {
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

        switch (type) {
          case 'rename':
            // 重命名参数：保持原参数值，但使用新的参数名
            if (Object.prototype.hasOwnProperty.call(productSpec.settleObj, oldName)) {
              const value = productSpec.settleObj[oldName];
              productSpec.settleObj[newName] = value;
              delete productSpec.settleObj[oldName];
            }
            break;
          case 'remove':
            // 删除参数：从settleObj中移除该参数
            if (Object.prototype.hasOwnProperty.call(productSpec.settleObj, paramName)) {
              delete productSpec.settleObj[paramName];
            }
            break;
          case 'add':
            // 添加参数：在settleObj中添加该参数，默认值为0
            if (newParam && newParam.name && !Object.prototype.hasOwnProperty.call(productSpec.settleObj, newParam.name)) {
              productSpec.settleObj[newParam.name] = 0;
            }
            break;
        }

        // 更新settle字符串
        productSpec.settle = JSON.stringify(productSpec.settleObj);
      });
    },

    /**
     * 导出按钮操作
     */
    handleExport() {
      this.download('doc/product/export', {
        ...this.queryParams
      }, `product_${new Date().getTime()}.xlsx`);
    },

    /**
     * 切换参数显示
     * 控制是否显示所有参数
     * @param {Object} row 产品行对象
     */
    toggleParamsDisplay(row) {
      // 使用Vue的响应式特性，为数据添加新属性
      if (!Object.prototype.hasOwnProperty.call(row, 'showAllParams')) {
        this.$set(row, 'showAllParams', true);
      } else {
        row.showAllParams = !row.showAllParams;
      }
    },

    /**
     * 切换公式显示
     * 控制是否显示所有公式
     * @param {Object} row 产品行对象
     */
    toggleFormulasDisplay(row) {
      // 使用Vue的响应式特性，为数据添加新属性
      if (!Object.prototype.hasOwnProperty.call(row, 'showAllFormulas')) {
        this.$set(row, 'showAllFormulas', true);
      } else {
        row.showAllFormulas = !row.showAllFormulas;
      }
    },

    /**
     * 获取公式标签类型
     * 根据公式的验证状态决定标签的类型
     * @param {Object} formula 公式对象
     * @returns {String} 标签类型
     */
    getFormulaTagType(formula) {
      // 根据公式的验证状态或其他属性来决定标签的类型
      if (formula.isValidated === false) {
        return 'danger'; // 验证失败
      } else if (formula.isValidated === true) {
        return 'success'; // 验证成功
      }
      return ''; // 默认
    }
  }
};
</script>

<style scoped>
.el-dropdown-link {
  cursor: pointer;
  color: #409EFF;
}

.form-tip {
  font-size: 12px;
  color: #909399;
  line-height: 1.2;
  padding-top: 4px;
}

/* 规格模板和运算公式预览样式 */
.spec-preview, .formula-preview {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 5px;
}

.spec-fields {
  display: flex;
  flex-wrap: wrap;
  justify-content: center;
  gap: 5px;
  margin: 5px 0;
}

.params-list {
  display: flex;
  flex-wrap: wrap;
  justify-content: center;
  gap: 5px;
  margin: 5px 0;
  width: 100%;
}

.param-tag-item {
  margin: 2px;
  max-width: 100px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.formula-list {
  width: 100%;
  max-width: 280px;
  margin: 5px 0;
  text-align: left;
}

.formula-item {
  display: flex;
  justify-content: space-between;
  padding: 2px 0;
  border-bottom: 1px dashed #eee;
  overflow: hidden;
  white-space: nowrap;
  text-overflow: ellipsis;
}

.formula-name {
  font-weight: bold;
  color: #606266;
  cursor: pointer;
  max-width: 120px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.formula-result {
  color: #909399;
  font-size: 12px;
}

.formula-more {
  text-align: center;
  color: #909399;
  padding: 2px 0;
}

/* 修复标签页中的内容左侧空白问题 */
:deep(.el-tab-pane) {
  padding-left: 0;
}

:deep(.el-form-item__content) {
  margin-left: 0 !important;
}

/* 规格模板特定样式 */
.full-width-content {
  padding-left: 0 !important;
  margin-left: 0 !important;
}

.param-tag-container {
  margin-top: 10px;
  margin-bottom: 10px;
  padding: 10px;
  border: 1px dashed #d9d9d9;
  border-radius: 4px;
  min-height: 100px;
}

.tag-list {
  display: flex;
  flex-wrap: wrap;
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

.special-field-tag {
  display: flex;
  align-items: center;
  margin: 3px;
  min-width: 90px;
}

.special-field-tag i {
  margin-right: 5px;
}

.params-list {
  display: flex;
  flex-wrap: wrap;
  justify-content: center;
  gap: 5px;
  margin: 5px 0;
  width: 100%;
  max-width: 450px;
}

.formula-tag-list {
  display: flex;
  flex-wrap: wrap;
  justify-content: center;
  gap: 5px;
  margin: 5px 0;
  width: 100%;
}

.formula-tag-item {
  margin: 2px;
  max-width: 150px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
  display: flex;
  align-items: center;
}

.formula-tag-item i {
  margin: 0 3px;
  font-size: 12px;
}

.no-data-hint {
  color: #909399;
  font-size: 12px;
  font-style: italic;
  margin: 5px 0;
}

.text-muted {
  color: #909399;
}
</style>
