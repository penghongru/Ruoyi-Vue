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
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['doc:product:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="productList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="编号" align="center" prop="id" width="80" />
      <el-table-column label="编码" align="center" prop="code" width="120" />
      <el-table-column label="名称" align="center" prop="name" width="150" />
      <el-table-column label="规格模板" align="center" width="160">
        <template slot-scope="scope">
          <el-button size="mini" type="text" @click="viewSpecModal(scope.row)">查看规格模板</el-button>
        </template>
      </el-table-column>
      <el-table-column label="运算公式" align="center" width="160">
        <template slot-scope="scope">
          <el-button size="mini" type="text" @click="viewOperationFormula(scope.row)">查看运算公式</el-button>
        </template>
      </el-table-column>
      <el-table-column label="现货产品数量" align="center" width="120">
        <template slot-scope="scope">
          <el-tag>{{ scope.row.productSpecList ? scope.row.productSpecList.length : 0 }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="状态" align="center" prop="status" width="100">
        <template slot-scope="scope">
          <el-tag :type="scope.row.status === '正常' ? 'success' : 'info'">{{ scope.row.status }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="创建时间" align="center" prop="createTime" width="180" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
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
          <el-dropdown size="mini" @command="(command) => handleCommand(command, scope.row)">
            <span class="el-dropdown-link">
              更多<i class="el-icon-arrow-down el-icon--right"></i>
            </span>
            <el-dropdown-menu slot="dropdown">
              <el-dropdown-item command="viewSpecs">查看现货产品</el-dropdown-item>
              <el-dropdown-item command="toggleStatus">{{ scope.row.status === '正常' ? '禁用' : '启用' }}</el-dropdown-item>
            </el-dropdown-menu>
          </el-dropdown>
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
            <el-alert
              title="现货产品管理"
              type="info"
              description="在这里管理该产品的具体规格的现货产品信息"
              show-icon
              :closable="false"
              style="margin-bottom: 20px;"
            ></el-alert>
            
            <el-row :gutter="10" class="mb8">
              <el-col :span="1.5">
                <el-button type="primary" icon="el-icon-plus" size="mini" @click="handleAddProductSpec">添加现货产品</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" icon="el-icon-delete" size="mini" @click="handleDeleteProductSpec">删除现货产品</el-button>
              </el-col>
            </el-row>
            
            <!-- 卡片式现货产品列表 -->
            <el-row :gutter="20">
              <el-col :span="8" v-for="(productSpec, index) in productSpecList" :key="index" style="margin-bottom: 20px;">
                <el-card shadow="hover" :class="{'product-card-selected': checkedProductSpec.includes(productSpec.index)}" @click.native="toggleProductSpecSelection(productSpec)">
                  <i class="el-icon-close product-delete-icon" @click.stop="deleteProductSpec(index)"></i>
                  <div slot="header" class="clearfix">
                    <el-input v-model="productSpec.name" placeholder="请输入规格名称" style="width: calc(100% - 200px);" />
                    <el-select v-model="productSpec.status" placeholder="状态" size="mini" style="width: 80px; float: right;margin-right: 90px;">
                      <el-option label="正常" value="正常" />
                      <el-option label="禁用" value="禁用" />
                    </el-select>
                  </div>
                  
                  <!-- 规格参数输入区域 -->
                  <div class="param-input-list" v-if="specModalObj && specModalObj.params && specModalObj.params.length > 0">
                    <div class="param-input-item" v-for="param in specModalObj.params" :key="param.name">
                      <div class="param-label">
                        <span>{{ param.name }}</span>
                        <span class="param-unit" v-if="param.unit">({{ param.unit }})</span>
                      </div>
                      <el-input-number
                        :value="getParamValue(productSpec, param.name)"
                        :placeholder="'请输入' + param.name"
                        :precision="2"
                        :step="1"
                        :controls-position="'right'"
                        style="width: 100%;"
                        @change="updateParamValue(productSpec, param.name, $event)"
                      />
                    </div>
                  </div>
                  
                  <div class="product-card-footer">
                    <el-input v-model="productSpec.remark" type="textarea" placeholder="请输入备注" :rows="2" />
                  </div>
                </el-card>
              </el-col>
            </el-row>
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
import draggable from 'vuedraggable';
import productMixin from '@/mixins/productMixin';
import SpecificationTemplate from './components/SpecificationTemplate';
import OperationFormula from './components/OperationFormula';
import { validateProduct, formatProductStatus } from '@/utils/productUtils';

export default {
  name: "Product",
  components: {
    draggable,
    SpecificationTemplate,
    OperationFormula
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
    
    /** 查询产品管理列表 */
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
    
    /** 取消按钮 */
    cancel() {
      this.open = false;
      this.reset();
    },
    
    /** 表单重置 */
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
    
    /** 多选框选中数据 */
    handleSelectionChange(selection) {
      this.selection = selection;
      this.ids = selection.map(item => item.id);
      this.single = selection.length !== 1;
      this.multiple = !selection.length;
    },
    
    /** 行点击事件 */
    onRowClick(row) {
      if (!this.singleSelect) {
        return;
      }
      this.$emit('onSingleSelect', row);
    },
    
    /** 多选确认 */
    onMultipleSelectSure() {
      if (!this.multipleSelect) {
        return;
      }
      this.$emit('onMultipleSelect', this.selection);
    },
    
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加产品";
      this.activeTab = 'basic';
    },
    
    /** 修改按钮操作 */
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
        
        this.open = true;
        this.title = "修改产品";
        this.activeTab = 'basic';
      });
    },
    
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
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
    
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除产品编号为"' + ids + '"的数据项？').then(function() {
        return delProduct(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    
    /** 更多操作命令处理 */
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
    
    /** 查看产品规格列表 */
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
    
    /** 切换产品状态 */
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
    
    /** 现货产品序号 */
    rowProductSpecIndex({ row, rowIndex }) {
      row.index = rowIndex + 1;
    },
    
    /** 添加现货产品 */
    handleAddProductSpec() {
      const obj = {
        index: this.productSpecList.length + 1,
        productId: this.form.id,
        productName: this.form.name,
        name: "",
        settle: "",
        status: "正常",
        remark: ""
      };
      this.productSpecList.push(obj);
    },
    
    /** 删除现货产品 */
    handleDeleteProductSpec() {
      if (this.checkedProductSpec.length === 0) {
        this.$modal.msgError("请先选择要删除的现货产品");
      } else {
        const productSpecList = this.productSpecList;
        const checkedProductSpec = this.checkedProductSpec;
        this.productSpecList = productSpecList.filter(function(item) {
          return checkedProductSpec.indexOf(item.index) === -1
        });
      }
    },
    
    /** 删除单个现货产品 */
    deleteProductSpec(index) {
      this.$modal.confirm('确认删除该现货产品吗？').then(() => {
        this.productSpecList.splice(index, 1);
        this.$message.success('删除成功');
      }).catch(() => {});
    },
    
    /** 编辑现货产品参数 */
    editProductParams(index) {
      this.currentProductIndex = index;
      const item = this.productSpecList[index];
      
      // 初始化参数对象
      this.currentProductParams = {};
      
      // 如果已有参数数据，解析它
      if (item.settle) {
        this.currentProductParams = this.parseJsonSafely(item.settle, {});
      }
      
      // 确保每个规格参数都有对应的字段
      this.specModalObj.params.forEach(param => {
        if (!this.currentProductParams[param.name]) {
          this.currentProductParams[param.name] = '';
        }
      });
      
      this.paramsDialogVisible = true;
    },
    
    /** 保存现货产品参数 */
    saveProductParams() {
      if (this.currentProductIndex >= 0 && this.currentProductIndex < this.productSpecList.length) {
        // 将参数对象转换为JSON字符串存储
        this.productSpecList[this.currentProductIndex].settle = JSON.stringify(this.currentProductParams);
        this.$message.success("参数设置成功");
      }
      this.paramsDialogVisible = false;
    },
    
    /** 查看规格模板 */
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
    
    /** 查看运算公式 */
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
    
    /** 处理参数重命名 - 从SpecificationTemplate组件调用 */
    handleParamRenamed({ oldName, newName }) {
      // 通知OperationFormula组件更新公式中的参数引用
      this.$refs.operationFormula.updateParamReferences(oldName, newName);
    },
    
    /** 处理参数删除 - 从SpecificationTemplate组件调用 */
    handleParamRemoved(paramName) {
      // 通知OperationFormula组件移除使用了该参数的公式
      this.$refs.operationFormula.removeFormulasUsingParam(paramName);
    },
    
    /** 导出按钮操作 */
    handleExport() {
      this.download('doc/product/export', {
        ...this.queryParams
      }, `product_${new Date().getTime()}.xlsx`)
    },
    
    /**
     * 获取参数值
     */
    getParamValue(row, paramName) {
      // 如果还没有参数数据，初始化一个空对象
      if (!row.settleObj) {
        // 尝试解析已存在的JSON字符串
        if (row.settle) {
          row.settleObj = this.parseJsonSafely(row.settle, {});
        } else {
          row.settleObj = {};
        }
      }
      
      // 返回参数值，如果不存在返回0
      return row.settleObj[paramName] !== undefined ? row.settleObj[paramName] : 0;
    },
    
    /**
     * 更新参数值
     */
    updateParamValue(row, paramName, value) {
      // 确保settleObj已初始化
      if (!row.settleObj) {
        row.settleObj = {};
      }
      
      // 更新参数值
      row.settleObj[paramName] = value;
      
      // 更新JSON字符串
      row.settle = JSON.stringify(row.settleObj);
    },
    
    /**
     * 切换现货产品选择状态
     */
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