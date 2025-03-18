<template>
  <div class="app-container">
    <el-tabs v-model="activeTab" type="card">
      <el-tab-pane label="表格视图" name="table">
        <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="80px">
          <el-form-item label="库存编号" prop="code">
            <el-input
              v-model="queryParams.code"
              placeholder="请输入库存编号"
              clearable
              @keyup.enter.native="handleQuery"
            />
          </el-form-item>
          <el-form-item label="产品名称" prop="productName">
            <el-input
              v-model="queryParams.productName"
              placeholder="请输入产品名称"
              clearable
              @keyup.enter.native="handleQuery"
            />
          </el-form-item>
          <el-form-item label="规格名称" prop="specName">
            <el-input
              v-model="queryParams.specName"
              placeholder="请输入规格名称"
              clearable
              @keyup.enter.native="handleQuery"
            />
          </el-form-item>
          <el-form-item label="库存状态" prop="status">
            <el-select v-model="queryParams.status" placeholder="请选择库存状态" clearable>
              <el-option
                v-for="dict in statusOptions"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
          <el-form-item label="库存数量">
            <el-input-number
              v-model="queryParams.stockQuantity"
              placeholder="最小库存"
              :min="0"
              :controls="false"
              style="width: 100px"
            ></el-input-number>
            <span style="margin: 0 5px">-</span>
            <el-input-number
              v-model="queryParams.maxStockQuantity"
              placeholder="最大库存"
              :min="0"
              :controls="false"
              style="width: 100px"
            ></el-input-number>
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
              v-hasPermi="['stock:inventory_stock:add']"
            >新增库存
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
              v-hasPermi="['stock:inventory_stock:edit']"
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
              v-hasPermi="['stock:inventory_stock:remove']"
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
              v-hasPermi="['stock:inventory_stock:export']"
            >导出
            </el-button>
          </el-col>
          <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
        </el-row>

        <el-table
          v-loading="loading"
          :data="inventory_stockList"
          @selection-change="handleSelectionChange"
          @row-click="onRowClick"
          border
          stripe
          highlight-current-row
        >
          <el-table-column type="selection" width="55" align="center"/>
          <el-table-column label="库存编号" align="center" prop="code"/>
          <el-table-column label="产品名称" align="center" prop="productName"/>
          <el-table-column label="规格名称" align="center" prop="specName" width="150"/>
          <el-table-column label="库存数量" align="center" prop="stockQuantity">
            <template slot-scope="scope">
              <el-tag 
                :type="scope.row.stockQuantity <= 5 ? 'danger' : (scope.row.stockQuantity <= 20 ? 'warning' : 'success')"
                effect="plain"
              >
                {{ scope.row.stockQuantity }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column label="状态" align="center" prop="status">
            <template slot-scope="scope">
              <el-tag 
                :type="scope.row.status === '正常' ? 'success' : (scope.row.status === '警告' ? 'warning' : 'danger')"
              >
                {{ scope.row.status || '正常' }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column label="创建时间" align="center" prop="createTime" width="180">
            <template slot-scope="scope">
              <span>{{ parseTime(scope.row.createTime) }}</span>
            </template>
          </el-table-column>
          <el-table-column label="产品参数" align="center" prop="productParams" min-width="300">
            <template slot-scope="scope">
              <div v-if="scope.row.productParams" class="param-tags-container">
                <template v-if="isValidJson(scope.row.productParams)">
                  <el-popover
                    placement="top"
                    width="300"
                    trigger="hover"
                    v-if="Object.keys(parseParams(scope.row.productParams)).length > 3"
                  >
                    <div class="param-popover-content">
                      <div 
                        v-for="(value, key) in parseParams(scope.row.productParams)" 
                        :key="key"
                        class="param-popover-item"
                      >
                        <span class="param-key">{{ key }}:</span>
                        <span class="param-value">{{ value }}</span>
                      </div>
                    </div>
                    <div slot="reference" class="param-tags-group">
                      <el-tag
                        v-for="(value, key, index) in limitObjectKeys(parseParams(scope.row.productParams), 3)"
                        :key="key"
                        size="mini"
                        class="param-tag"
                        :style="{ backgroundColor: getParamTypeColor(key, value) }"
                      >
                        {{ key }}: {{ formatParamValue(value) }}
                      </el-tag>
                      <el-tag size="mini" type="info" class="param-more-tag">
                        +{{ Object.keys(parseParams(scope.row.productParams)).length - 3 }} 更多
                      </el-tag>
                    </div>
                  </el-popover>
                  <template v-else>
                    <div class="param-tags-group">
                      <el-tag
                        v-for="(value, key) in parseParams(scope.row.productParams)"
                        :key="key"
                        size="mini"
                        class="param-tag"
                        :style="{ backgroundColor: getParamTypeColor(key, value) }"
                      >
                        {{ key }}: {{ formatParamValue(value) }}
                      </el-tag>
                    </div>
                  </template>
                </template>
                <span v-else>{{ scope.row.productParams }}</span>
              </div>
              <span v-else>-</span>
            </template>
          </el-table-column>
          <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="160">
            <template slot-scope="scope">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-plus-circle"
                @click="handleAdjustStock(scope.row, 'add')"
                v-hasPermi="['stock:inventory_stock:edit']"
              >入库
              </el-button>
              <el-button
                size="mini"
                type="text"
                icon="el-icon-remove-outline"
                @click="handleAdjustStock(scope.row, 'reduce')"
                v-hasPermi="['stock:inventory_stock:edit']"
              >出库
              </el-button>
              <el-button
                size="mini"
                type="text"
                icon="el-icon-delete"
                @click="handleDelete(scope.row)"
                v-hasPermi="['stock:inventory_stock:remove']"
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
      </el-tab-pane>
      
      <el-tab-pane label="卡片视图" name="card">
        <el-form :model="queryParams" ref="queryFormCard" size="small" :inline="true" v-show="showSearch" label-width="80px">
          <el-form-item label="产品名称" prop="productName">
            <el-input
              v-model="queryParams.productName"
              placeholder="请输入产品名称"
              clearable
              @keyup.enter.native="handleQuery"
            />
          </el-form-item>
          <el-form-item label="规格名称" prop="specName">
            <el-input
              v-model="queryParams.specName"
              placeholder="请输入规格名称"
              clearable
              @keyup.enter.native="handleQuery"
            />
          </el-form-item>
          <el-form-item label="库存状态" prop="status">
            <el-select v-model="queryParams.status" placeholder="请选择库存状态" clearable>
              <el-option
                v-for="dict in statusOptions"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
            <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
          </el-form-item>
        </el-form>
        
        <el-row :gutter="20" class="card-container">
          <el-col :xs="24" :sm="12" :md="8" :lg="6" v-for="(item, index) in inventory_stockList" :key="index" class="card-item">
            <el-card shadow="hover" :body-style="{ padding: '0' }" class="inventory-card">
              <div class="card-header-simple" :class="getStockStatusClass(item.stockQuantity)">
                <span class="product-name">{{ item.productName }}</span>
                <span class="stock-tag">库存: {{ item.stockQuantity }}</span>
              </div>
              <div class="card-content">
                <div class="info-group">
                  <div class="info-row">
                    <div class="info-label">编号:</div>
                    <div class="info-value">{{ item.code }}</div>
                  </div>
                  <div class="info-row">
                    <div class="info-label">规格:</div>
                    <div class="info-value">{{ item.specName }}</div>
                  </div>
                  <div class="info-row">
                    <div class="info-label">状态:</div>
                    <div class="info-value">
                      <el-tag 
                        :type="item.status === '正常' ? 'success' : (item.status === '警告' ? 'warning' : 'danger')"
                        size="mini"
                      >{{ item.status || '正常' }}</el-tag>
                    </div>
                  </div>
                  <div class="info-row">
                    <div class="info-label">创建时间:</div>
                    <div class="info-value time-value">{{ parseTime(item.createTime) }}</div>
                  </div>
                </div>
              </div>
              <div class="card-footer">
                <el-button type="success" size="mini" icon="el-icon-plus" @click="handleAdjustStock(item, 'add')">入库</el-button>
                <el-button type="warning" size="mini" icon="el-icon-minus" @click="handleAdjustStock(item, 'reduce')">出库</el-button>
              </div>
            </el-card>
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
      </el-tab-pane>
    </el-tabs>

    <!-- 添加或修改现货库存对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="50%" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="库存编号" prop="code">
              <el-input v-model="form.code" placeholder="请输入库存编号" :disabled="form.id != null"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="库存数量" prop="stockQuantity">
              <el-input-number v-model="form.stockQuantity" :min="0" :precision="0" style="width: 100%"></el-input-number>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="产品规格" prop="productName">
              <div class="product-spec-display" v-if="form.productName && form.specName">
                <span>{{ form.productName }} - {{ form.specName }}</span>
                <el-button type="text" @click="openProductSpecSelect">修改</el-button>
              </div>
              <el-button v-else type="primary" @click="openProductSpecSelect">选择产品规格</el-button>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="产品参数" prop="productParams">
              <div v-if="form.productParams" class="param-tags-form">
                <template v-if="isValidJson(form.productParams)">
                  <div class="param-form-container">
                    <el-tag
                      v-for="(value, key) in parseParams(form.productParams)"
                      :key="key"
                      size="small"
                      class="param-tag-form"
                      :style="{ backgroundColor: getParamTypeColor(key, value) }"
                    >
                      {{ key }}: {{ formatParamValue(value) }}
                    </el-tag>
                  </div>
                </template>
                <el-input v-else v-model="form.productParams" type="textarea" placeholder="请输入产品参数" :rows="3"/>
              </div>
              <el-input v-else v-model="form.productParams" type="textarea" placeholder="请输入产品参数" :rows="3"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="状态" prop="status">
              <el-select v-model="form.status" placeholder="请选择状态" style="width: 100%">
                <el-option
                  v-for="dict in statusOptions"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入备注" :rows="3"/>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    
    <!-- 产品规格选择组件 -->
    <product-spec-single-select ref="productSpecSelect"/>
    
    <!-- 库存调整对话框 -->
    <el-dialog :title="adjustTitle" :visible.sync="adjustOpen" width="400px" append-to-body custom-class="stock-adjust-dialog">
      <div class="adjust-dialog-header">
        <div class="stock-info">
          <div class="product-info">
            <span class="product-name-text">{{ adjustForm.productName }}</span>
            <el-tag size="small" effect="plain">{{ adjustForm.specName }}</el-tag>
          </div>
          <div class="stock-status">
            <div class="stock-label">当前库存</div>
            <div class="stock-value">
              <el-tag 
                :type="adjustForm.currentStock <= 5 ? 'danger' : (adjustForm.currentStock <= 20 ? 'warning' : 'success')"
                effect="dark"
                size="medium"
              >
                {{ adjustForm.currentStock }}
              </el-tag>
            </div>
          </div>
        </div>
      </div>
      
      <el-divider content-position="center">
        <i :class="adjustForm.adjustType === 'add' ? 'el-icon-top' : 'el-icon-bottom'"></i>
        {{ adjustForm.adjustType === 'add' ? '入库数量' : '出库数量' }}
      </el-divider>
      
      <el-form ref="adjustForm" :model="adjustForm" :rules="adjustRules" label-width="0px">
        <el-form-item prop="adjustAmount" class="adjust-amount-item">
          <el-input-number 
            v-model="adjustForm.adjustAmount" 
            :min="1" 
            :precision="0" 
            size="large"
            controls-position="right"
            :class="adjustForm.adjustType === 'add' ? 'add-input' : 'reduce-input'"
          ></el-input-number>
        </el-form-item>
        
        <div class="stock-preview">
          <div class="preview-label">{{ adjustForm.adjustType === 'add' ? '入库' : '出库' }}后库存:</div>
          <div class="preview-value">
            <span class="preview-number">
              {{ adjustForm.adjustType === 'add' 
                ? adjustForm.currentStock + adjustForm.adjustAmount 
                : Math.max(0, adjustForm.currentStock - adjustForm.adjustAmount) }}
            </span>
          </div>
        </div>
      </el-form>
      
      <div slot="footer" class="dialog-footer">
        <el-button @click="cancelAdjust" plain>取 消</el-button>
        <el-button 
          type="primary" 
          @click="submitAdjustForm"
          :class="adjustForm.adjustType === 'add' ? 'confirm-add-btn' : 'confirm-reduce-btn'"
        >{{ adjustForm.adjustType === 'add' ? '确认入库' : '确认出库' }}</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  listInventory_stock,
  getInventory_stock,
  delInventory_stock,
  addInventory_stock,
  updateInventory_stock
} from "@/api/stock/inventory_stock";
import ProductSpecSingleSelect from "@/views/doc/product_spec/product-spec-single-select.vue";

export default {
  name: "Inventory_stock",
  components: {
    ProductSpecSingleSelect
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
      activeTab: "table",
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
      // 现货库存表格数据
      inventory_stockList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 拓展元数据时间范围
      dateRangeCreateTime: [],
      // 拓展元数据时间范围
      dateRangeUpdateTime: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        code: null,
        productName: null,
        specName: null,
        productParams: null,
        stockQuantity: null,
        maxStockQuantity: null,
        status: null,
      },
      // 状态选项
      statusOptions: [
        { value: "正常", label: "正常" },
        { value: "警告", label: "警告" },
        { value: "缺货", label: "缺货" }
      ],
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        productName: [
          { required: true, message: "请选择产品和规格", trigger: "change" }
        ],
        stockQuantity: [
          { required: true, message: "库存数量不能为空", trigger: "blur" }
        ],
      },
      // 调整库存相关
      adjustOpen: false,
      adjustTitle: "",
      adjustForm: {
        id: null,
        productName: "",
        specName: "",
        currentStock: 0,
        adjustAmount: 1,
        adjustType: "add" // 'add' 或 'reduce'
      },
      adjustRules: {
        adjustAmount: [
          { required: true, message: "调整数量不能为空", trigger: "blur" }
        ]
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询现货库存列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      
      // 处理时间范围
      if (null != this.dateRangeCreateTime && '' != this.dateRangeCreateTime) {
        this.queryParams.params["beginCreateTime"] = this.dateRangeCreateTime[0];
        this.queryParams.params["endCreateTime"] = this.dateRangeCreateTime[1];
      }
      if (null != this.dateRangeUpdateTime && '' != this.dateRangeUpdateTime) {
        this.queryParams.params["beginUpdateTime"] = this.dateRangeUpdateTime[0];
        this.queryParams.params["endUpdateTime"] = this.dateRangeUpdateTime[1];
      }
      
      // 处理库存数量范围查询
      if (this.queryParams.stockQuantity != null && this.queryParams.stockQuantity !== '') {
        this.queryParams.params["minStockQuantity"] = this.queryParams.stockQuantity;
      }
      if (this.queryParams.maxStockQuantity != null && this.queryParams.maxStockQuantity !== '') {
        this.queryParams.params["maxStockQuantity"] = this.queryParams.maxStockQuantity;
      }
      
      // 删除主参数中的stockQuantity和maxStockQuantity，避免与精确查询冲突
      const tempParams = { ...this.queryParams };
      delete tempParams.stockQuantity;
      delete tempParams.maxStockQuantity;
      
      listInventory_stock(tempParams).then(response => {
        this.inventory_stockList = response.rows;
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
        specName: null,
        productId: null,
        specId: null,
        productParams: null,
        stockQuantity: 0,
        status: "正常",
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
      this.resetForm("queryFormCard");
      this.queryParams = {
        pageNum: 1,
        pageSize: 10,
        code: null,
        productName: null,
        specName: null,
        productParams: null,
        stockQuantity: null,
        maxStockQuantity: null,
        status: null,
      };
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
      // 自动生成编号
      const randomCode = 'INV' + new Date().getTime().toString().slice(-8);
      this.form.code = randomCode;
      this.form.stockQuantity = 0;
      this.form.status = "正常";
      this.open = true;
      this.title = "添加现货库存";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getInventory_stock(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改现货库存";
      });
    },
    /** 打开产品规格选择对话框 */
    openProductSpecSelect() {
      this.$refs.productSpecSelect.startSelect(this.handleProductSpecSelected);
    },
    /** 处理产品规格选择 */
    handleProductSpecSelected(data) {
      console.log('选择产品规格:', data);
      if (data) {
        this.form.productId = data.productId;
        this.form.specId = data.id;
        this.form.productName = data.productName;
        this.form.specName = data.name;
        // 如果产品参数有数据，也可以赋值
        if (data.settle) {
          this.form.productParams = data.settle;
        }
      }
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          // 根据库存数量自动设置状态
          if (this.form.stockQuantity <= 0) {
            this.form.status = "缺货";
          } else if (this.form.stockQuantity <= 5) {
            this.form.status = "警告";
          } else {
            this.form.status = "正常";
          }
          
          const loadingInstance = this.$loading({
            lock: true,
            text: '保存中...',
            spinner: 'el-icon-loading',
            background: 'rgba(0, 0, 0, 0.7)'
          });
          
          if (this.form.id != null) {
            // 修改库存，先获取完整对象再更新
            getInventory_stock(this.form.id).then(response => {
              if (response.code === 200 && response.data) {
                // 获取完整的库存对象
                const fullStockData = response.data;
                
                // 更新需要修改的字段
                fullStockData.productName = this.form.productName;
                fullStockData.specName = this.form.specName;
                fullStockData.productId = this.form.productId;
                fullStockData.specId = this.form.specId;
                fullStockData.productParams = this.form.productParams;
                fullStockData.stockQuantity = this.form.stockQuantity;
                fullStockData.status = this.form.status;
                fullStockData.remark = this.form.remark;
                
                // 调用更新API
                updateInventory_stock(fullStockData).then(updateResponse => {
                  this.$modal.msgSuccess("修改成功");
                  this.open = false;
                  // 延迟200ms再获取列表，确保后端数据已更新
                  setTimeout(() => {
                    this.resetQuery(); // 重置查询条件并重新获取数据
                    loadingInstance.close();
                  }, 200);
                }).catch(error => {
                  console.error('修改失败:', error);
                  loadingInstance.close();
                  this.$modal.msgError(`修改失败: ${error.message || '请重试'}`);
                });
              } else {
                loadingInstance.close();
                this.$modal.msgError("获取库存详情失败，无法更新");
              }
            }).catch(error => {
              console.error('获取库存详情失败:', error);
              loadingInstance.close();
              this.$modal.msgError("获取库存详情失败，请重试");
            });
          } else {
            // 新增库存前检查是否存在相同产品规格的库存
            this.checkDuplicateStock(loadingInstance);
          }
        }
      });
    },
    /**
     * 检查是否存在相同产品规格的库存
     * @param {Object} loadingInstance 加载实例
     */
    checkDuplicateStock(loadingInstance) {
      // 构造查询参数，按产品名称和规格名称精确查询
      const params = {
        productName: this.form.productName,
        specName: this.form.specName,
        pageSize: 10,
        pageNum: 1
      };
      
      // 查询是否已存在相同产品规格的库存
      listInventory_stock(params).then(response => {
        if (response.rows && response.rows.length > 0) {
          // 找到相同产品名称和规格名称的记录
          const existingStocks = response.rows.filter(item => 
            item.productName === this.form.productName && 
            item.specName === this.form.specName
          );
          
          if (existingStocks.length > 0) {
            // 已存在相同产品规格的库存，提示用户
            loadingInstance.close();
            const existingStock = existingStocks[0];
            
            this.$confirm(
              `已存在相同产品规格的库存记录：<br>
               <strong>库存编号:</strong> ${existingStock.code}<br>
               <strong>当前库存:</strong> ${existingStock.stockQuantity}<br>
               您是否要更新该库存，而不是创建新记录？`, 
              '库存记录已存在', 
              {
                confirmButtonText: '更新现有库存',
                cancelButtonText: '取消操作',
                type: 'warning',
                dangerouslyUseHTMLString: true
              }
            ).then(() => {
              // 用户选择更新现有库存
              this.handleUpdateExistingStock(existingStock, loadingInstance);
            }).catch(() => {
              // 用户取消操作
              this.$message({
                type: 'info',
                message: '已取消添加'
              });
            });
          } else {
            // 未找到重复，可以安全添加
            this.addNewStock(loadingInstance);
          }
        } else {
          // 未找到重复，可以安全添加
          this.addNewStock(loadingInstance);
        }
      }).catch(error => {
        console.error('检查重复库存失败:', error);
        loadingInstance.close();
        // 出错时也允许添加，避免阻塞用户操作
        this.addNewStock(loadingInstance);
      });
    },
    /**
     * 处理更新已存在的库存记录
     * @param {Object} existingStock 已存在的库存记录
     * @param {Object} loadingInstance 加载实例
     */
    handleUpdateExistingStock(existingStock, loadingInstance) {
      // 创建一个新的加载实例
      const updateLoadingInstance = this.$loading({
        lock: true,
        text: '更新库存中...',
        spinner: 'el-icon-loading',
        background: 'rgba(0, 0, 0, 0.7)'
      });
      
      // 先获取完整的库存对象，避免缺少字段导致的后端空指针异常
      getInventory_stock(existingStock.id).then(response => {
        if (response.code === 200 && response.data) {
          // 使用完整的库存对象作为基础
          const stockData = response.data;
          
          // 只更新需要变动的字段
          stockData.productName = this.form.productName;
          stockData.specName = this.form.specName;
          stockData.productId = this.form.productId;
          stockData.specId = this.form.specId;
          stockData.productParams = this.form.productParams;
          
          // 更新库存数量，累加新的库存量
          stockData.stockQuantity = existingStock.stockQuantity + this.form.stockQuantity;
          
          // 合并备注信息
          if (this.form.remark) {
            stockData.remark = this.form.remark;
          }
          
          // 根据库存数量自动设置状态
          if (stockData.stockQuantity <= 0) {
            stockData.status = "缺货";
          } else if (stockData.stockQuantity <= 5) {
            stockData.status = "警告";
          } else {
            stockData.status = "正常";
          }
          
          // 调用更新API
          updateInventory_stock(stockData).then(updateResponse => {
            this.$modal.msgSuccess("库存更新成功");
            this.open = false;
            // 延迟200ms再获取列表，确保后端数据已更新
            setTimeout(() => {
              this.resetQuery(); // 重置查询条件并重新获取数据
              updateLoadingInstance.close();
            }, 200);
          }).catch(error => {
            console.error('更新库存失败:', error);
            updateLoadingInstance.close();
            this.$modal.msgError(`更新库存失败: ${error.message || '请重试'}`);
          });
        } else {
          updateLoadingInstance.close();
          this.$modal.msgError("获取库存详情失败，无法更新");
        }
      }).catch(error => {
        console.error('获取库存详情失败:', error);
        updateLoadingInstance.close();
        this.$modal.msgError("获取库存详情失败，请重试");
      });
      
      // 关闭原加载实例
      if (loadingInstance) loadingInstance.close();
    },
    /**
     * 添加新的库存记录
     * @param {Object} loadingInstance 加载实例
     */
    addNewStock(loadingInstance) {
      addInventory_stock(this.form).then(response => {
        this.$modal.msgSuccess("新增成功");
        this.open = false;
        // 延迟200ms再获取列表，确保后端数据已更新
        setTimeout(() => {
          this.resetQuery(); // 重置查询条件并重新获取数据
          if (loadingInstance) loadingInstance.close();
        }, 200);
      }).catch(error => {
        console.error('新增失败:', error);
        if (loadingInstance) loadingInstance.close();
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除现货库存编号为"' + ids + '"的数据项？').then(function() {
        return delInventory_stock(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('stock/inventory_stock/export', {
        ...this.queryParams
      }, `inventory_stock_${new Date().getTime()}.xlsx`)
    },
    
    /** 处理库存调整 */
    handleAdjustStock(row, type) {
      this.adjustForm = {
        id: row.id,
        productName: row.productName,
        specName: row.specName,
        currentStock: row.stockQuantity,
        adjustAmount: 1,
        adjustType: type,
        reason: ""
      };
      this.adjustTitle = type === 'add' ? "入库操作" : "出库操作";
      this.adjustOpen = true;
    },
    
    // 取消库存调整
    cancelAdjust() {
      this.adjustOpen = false;
      this.adjustForm = {
        id: null,
        productName: "",
        specName: "",
        currentStock: 0,
        adjustAmount: 1,
        adjustType: "add"
      };
    },
    
    // 提交库存调整
    submitAdjustForm() {
      this.$refs["adjustForm"].validate(valid => {
        if (valid) {
          const newQuantity = this.adjustForm.adjustType === 'add' 
            ? this.adjustForm.currentStock + this.adjustForm.adjustAmount
            : Math.max(0, this.adjustForm.currentStock - this.adjustForm.adjustAmount);
            
          const stockItem = {
            id: this.adjustForm.id,
            stockQuantity: newQuantity,
            // 自动生成一个操作记录，代替手动输入的原因
            remark: `系统自动${this.adjustForm.adjustType === 'add' ? '入库' : '出库'}${this.adjustForm.adjustAmount}个单位`
          };
          
          // 根据库存数量自动设置状态
          if (stockItem.stockQuantity <= 0) {
            stockItem.status = "缺货";
          } else if (stockItem.stockQuantity <= 5) {
            stockItem.status = "警告";
          } else {
            stockItem.status = "正常";
          }
          
          const loadingInstance = this.$loading({
            lock: true,
            text: this.adjustForm.adjustType === 'add' ? '入库中...' : '出库中...',
            spinner: 'el-icon-loading',
            background: 'rgba(0, 0, 0, 0.7)'
          });
          
          updateInventory_stock(stockItem).then(response => {
            this.$modal.msgSuccess(this.adjustForm.adjustType === 'add' ? "入库成功" : "出库成功");
            this.adjustOpen = false;
            // 延迟200ms再获取列表，确保后端数据已更新
            setTimeout(() => {
              this.resetQuery(); // 重置查询条件并重新获取数据
              loadingInstance.close();
            }, 200);
          }).catch(error => {
            console.error('库存调整失败:', error);
            loadingInstance.close();
            this.$modal.msgError(`${this.adjustForm.adjustType === 'add' ? '入库' : '出库'}失败: ${error.message || '未知错误'}`);
          });
        }
      });
    },
    // 判断是否为有效的JSON字符串
    isValidJson(str) {
      if (typeof str !== 'string') return false;
      try {
        const obj = JSON.parse(str);
        return typeof obj === 'object' && obj !== null;
      } catch (e) {
        return false;
      }
    },
    // 解析产品参数
    parseParams(paramsStr) {
      try {
        const params = JSON.parse(paramsStr);
        // 提取specParams内的参数，如果存在的话
        if (params.specParams && typeof params.specParams === 'object') {
          return params.specParams;
        }
        return params;
      } catch (e) {
        console.error('解析产品参数失败:', e);
        return {};
      }
    },
    // 根据文本生成随机浅色背景色
    getRandomLightColor(text) {
      if (!text) return '#f0f0f0';

      // 使用文本的哈希值生成固定颜色
      let hash = 0;
      for (let i = 0; i < text.length; i++) {
        hash = text.charCodeAt(i) + ((hash << 5) - hash);
      }

      // 确保生成的是浅色调
      const h = Math.abs(hash) % 360;
      const s = 25 + Math.abs(hash) % 20; // 低饱和度
      const l = 80 + Math.abs(hash) % 15; // 高亮度

      return `hsl(${h}, ${s}%, ${l}%)`;
    },
    // 限制对象键值对数量，返回前N个
    limitObjectKeys(obj, limit) {
      if (!obj || typeof obj !== 'object') return {};
      const keys = Object.keys(obj).slice(0, limit);
      return keys.reduce((result, key) => {
        result[key] = obj[key];
        return result;
      }, {});
    },
    // 格式化参数值显示
    formatParamValue(value) {
      if (value === null || value === undefined) return '-';
      // 数组或对象显示为"[复杂数据]"
      if (typeof value === 'object') return '[复杂数据]';
      // 字符串过长时截断
      if (typeof value === 'string' && value.length > 15) {
        return value.substring(0, 12) + '...';
      }
      return value;
    },
    // 根据参数类型返回不同的颜色
    getParamTypeColor(key, value) {
      // 根据键名分类
      const keyLower = key.toLowerCase();
      
      // 尺寸、规格相关
      if (keyLower.includes('尺寸') || keyLower.includes('大小') || 
          keyLower.includes('规格') || keyLower.includes('型号') ||
          keyLower.includes('size') || keyLower.includes('dimension')) {
        return 'rgba(64, 158, 255, 0.15)'; // 蓝色
      }
      
      // 颜色相关
      if (keyLower.includes('颜色') || keyLower.includes('color')) {
        return 'rgba(230, 162, 60, 0.15)'; // 橙色
      }
      
      // 价格、金额相关
      if (keyLower.includes('价格') || keyLower.includes('金额') || 
          keyLower.includes('价') || keyLower.includes('元') || 
          keyLower.includes('price') || keyLower.includes('cost')) {
        return 'rgba(103, 194, 58, 0.15)'; // 绿色
      }
      
      // 材质相关
      if (keyLower.includes('材质') || keyLower.includes('材料') || 
          keyLower.includes('material')) {
        return 'rgba(144, 147, 153, 0.15)'; // 灰色
      }
      
      // 数量相关
      if (keyLower.includes('数量') || keyLower.includes('个数') || 
          keyLower.includes('count') || keyLower.includes('quantity')) {
        return 'rgba(245, 108, 108, 0.15)'; // 红色
      }
      
      // 默认颜色 - 根据键名生成固定的轻色调
      return this.getRandomLightColor(key);
    },
    /** 获取库存水平样式类 */
    getStockLevelClass(quantity) {
      if (quantity <= 5) return 'stock-level-low';
      if (quantity <= 20) return 'stock-level-medium';
      return 'stock-level-high';
    },
    /** 获取库存状态样式类 */
    getStockStatusClass(quantity) {
      if (quantity <= 5) return 'stock-low';
      if (quantity <= 20) return 'stock-medium';
      return 'stock-normal';
    },
  }
};
</script>

<style scoped>
.card-container {
  margin-top: 15px;
}
.card-item {
  margin-bottom: 15px;
}
.inventory-card {
  border-radius: 4px;
  overflow: hidden;
  height: 100%;
}

/* 卡片头部 - 简化版 */
.card-header-simple {
  padding: 12px 15px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  border-bottom: 1px solid #ebeef5;
  background-color: #f5f7fa;
}

.stock-low {
  background-color: #fef0f0;
  border-bottom: 2px solid #f56c6c;
}

.stock-medium {
  background-color: #fdf6ec;
  border-bottom: 2px solid #e6a23c;
}

.stock-normal {
  background-color: #f0f9eb;
  border-bottom: 2px solid #67c23a;
}

.product-name {
  font-size: 15px;
  font-weight: bold;
  color: #303133;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
  max-width: 70%;
}

.stock-tag {
  font-size: 14px;
  font-weight: bold;
  color: #303133;
}

/* 卡片内容 - 简化版 */
.card-content {
  padding: 15px;
  background-color: #fff;
}

.info-group {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.info-row {
  display: flex;
  align-items: center;
}

.info-label {
  width: 80px;
  color: #606266;
  font-size: 13px;
}

.info-value {
  flex: 1;
  color: #303133;
  font-size: 13px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.time-value {
  color: #909399;
  font-size: 12px;
}

/* 卡片底部 - 简化版 */
.card-footer {
  display: flex;
  justify-content: space-around;
  padding: 10px 15px;
  background-color: #f5f7fa;
  border-top: 1px solid #ebeef5;
}

.card-footer .el-button {
  padding: 7px 15px;
}

/* 库存调整弹窗样式 */
.stock-adjust-dialog {
  border-radius: 8px;
  overflow: hidden;
}

.stock-adjust-dialog .el-dialog__header {
  padding: 15px 20px;
  background-color: #f5f7fa;
  border-bottom: 1px solid #ebeef5;
}

.stock-adjust-dialog .el-dialog__body {
  padding: 20px;
}

.adjust-dialog-header {
  margin-bottom: 15px;
}

.stock-info {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.product-info {
  display: flex;
  align-items: center;
  gap: 10px;
}

.product-name-text {
  font-size: 16px;
  font-weight: 600;
  color: #303133;
}

.stock-status {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 10px 15px;
  background-color: #f5f7fa;
  border-radius: 6px;
}

.stock-label {
  font-size: 14px;
  color: #606266;
}

.stock-value {
  font-weight: 600;
}

.adjust-amount-item {
  display: flex;
  justify-content: center;
  margin: 25px 0;
}

.add-input .el-input-number__increase {
  background-color: #67c23a !important;
  color: white !important;
  border-color: #67c23a !important;
}

.reduce-input .el-input-number__decrease {
  background-color: #f56c6c !important;
  color: white !important;
  border-color: #f56c6c !important;
}

.stock-adjust-dialog .el-input-number.is-controls-right .el-input__inner {
  font-size: 20px;
  text-align: center;
  font-weight: bold;
  padding-left: 15px;
  padding-right: 15px;
}

.el-divider__text {
  background-color: white;
  font-size: 14px;
  color: #606266;
}

.stock-preview {
  display: flex;
  align-items: center;
  justify-content: space-between;
  background-color: #f5f7fa;
  padding: 10px 15px;
  border-radius: 6px;
  margin-bottom: 10px;
}

.preview-label {
  font-size: 14px;
  color: #606266;
}

.preview-value {
  font-weight: 600;
}

.preview-number {
  font-size: 16px;
  color: #409eff;
  font-weight: bold;
}

.confirm-add-btn {
  background-color: #67c23a;
  border-color: #67c23a;
}

.confirm-add-btn:hover, .confirm-add-btn:focus {
  background-color: #85ce61;
  border-color: #85ce61;
}

.confirm-reduce-btn {
  background-color: #f56c6c;
  border-color: #f56c6c;
}

.confirm-reduce-btn:hover, .confirm-reduce-btn:focus {
  background-color: #f78989;
  border-color: #f78989;
}
</style>