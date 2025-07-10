<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="单号" prop="code">
        <el-input
          v-model="queryParams.code"
          placeholder="请输入单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="联系人" prop="contactPerson">
        <el-input
          v-model="queryParams.contactPerson"
          placeholder="请输入联系人"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="制单日期" prop="orderDate">
        <el-date-picker clearable
                        v-model="queryParams.orderDate"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择制单日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="出货日期" prop="deliveryDate">
        <el-date-picker clearable
                        v-model="queryParams.deliveryDate"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择出货日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="主管" prop="manager">
        <el-input
          v-model="queryParams.manager"
          placeholder="请输入主管"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="审核" prop="auditor">
        <el-input
          v-model="queryParams.auditor"
          placeholder="请输入审核"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="制单" prop="orderCreator">
        <el-input
          v-model="queryParams.orderCreator"
          placeholder="请输入制单"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="问题联系人" prop="problemContact">
        <el-input
          v-model="queryParams.problemContact"
          placeholder="请输入问题联系人"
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
          v-hasPermi="['production:production_order:add']"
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
          v-hasPermi="['production:production_order:edit']"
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
          v-hasPermi="['production:production_order:remove']"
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
          v-hasPermi="['production:production_order:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="production_orderList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="编号" align="center" prop="id"/>
      <el-table-column label="单号" align="center" prop="code"/>
      <el-table-column label="状态" align="center" prop="status"/>
      <el-table-column label="联系人" align="center" prop="contactPerson"/>
      <el-table-column label="产品类型" align="center" prop="productType"/>
      <el-table-column label="制单日期" align="center" prop="orderDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.orderDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="出货日期" align="center" prop="deliveryDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.deliveryDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark"/>
      <el-table-column label="主管" align="center" prop="manager"/>
      <el-table-column label="审核" align="center" prop="auditor"/>
      <el-table-column label="制单" align="center" prop="orderCreator"/>
      <el-table-column label="问题联系人" align="center" prop="problemContact"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['production:production_order:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['production:production_order:remove']"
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

    <!-- 添加或修改生产单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="单号" prop="code">
              <el-input v-model="form.code" placeholder="请输入单号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="联系人" prop="contactPerson">
              <el-input v-model="form.contactPerson" placeholder="请输入联系人"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="制单日期" prop="orderDate">
              <el-date-picker clearable
                              v-model="form.orderDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择制单日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="出货日期" prop="deliveryDate">
              <el-date-picker clearable
                              v-model="form.deliveryDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择出货日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注">
              <editor v-model="form.remark" :min-height="192"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="主管" prop="manager">
              <el-input v-model="form.manager" placeholder="请输入主管"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="审核" prop="auditor">
              <el-input v-model="form.auditor" placeholder="请输入审核"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="制单" prop="orderCreator">
              <el-input v-model="form.orderCreator" placeholder="请输入制单"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="问题联系人" prop="problemContact">
              <el-input v-model="form.problemContact" placeholder="请输入问题联系人"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="拓展元数据" prop="metadata">
              <el-input v-model="form.metadata" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-tabs type="card">
          <el-tab-pane label="生产单产品">
            <el-row :gutter="10" class="mb8">
              <el-col :span="1.5">
                <el-button type="primary" icon="el-icon-plus" size="mini" @click="handleAddProductionProduct">添加
                </el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" icon="el-icon-delete" size="mini" @click="handleDeleteProductionProduct">删除
                </el-button>
              </el-col>
            </el-row>

            <!-- 产品明细展示区域 -->
            <div v-if="productionProductList.length === 0" class="empty-state">
              <i class="el-icon-box"></i>
              <p>暂无产品明细</p>
              <p>请点击上方"添加"按钮添加生产产品</p>
            </div>

            <!-- 产品卡片式展示 -->
            <el-row :gutter="15" class="mb8" v-if="productionProductList.length > 0">
              <el-col :span="8" v-for="(productionProduct, index) in productionProductList" :key="index">
                <el-card class="box-card production-product-card" shadow="hover">
                  <div slot="header" class="clearfix">
                    <el-row :gutter="20">
                      <el-col :span="16">
                        <el-form-item label-width="0">
                          <div class="product-header">
                            <i class="el-icon-goods"></i>
                            <span class="product-name">{{
                                productionProduct && productionProduct.productName ? productionProduct.productName : '未知产品'
                              }}</span>
                          </div>
                        </el-form-item>
                      </el-col>
                      <el-col :span="8">
                        <el-checkbox v-model="productionProduct.selected"
                                     @change="handleProductionProductSelectionChange">
                          选择
                        </el-checkbox>
                      </el-col>
                    </el-row>
                  </div>

                  <el-row :gutter="20">
                    <el-col :span="12">
                      <el-form-item label="产品名称">
                        <el-input v-model="productionProduct.productName" placeholder="请输入产品名称"/>
                      </el-form-item>
                    </el-col>
                    <el-col :span="12">
                      <el-form-item label="产品类型">
                        <el-input v-model="productionProduct.productType" placeholder="请输入产品类型"/>
                      </el-form-item>
                    </el-col>
                  </el-row>

                  <el-row :gutter="20">
                    <el-col :span="12">
                      <el-form-item label="总数量">
                        <el-input v-model="productionProduct.quantity" disabled>
                          <template slot="append">件</template>
                        </el-input>
                      </el-form-item>
                    </el-col>
                    <el-col :span="12">
                      <el-form-item label="成品数量">
                        <el-input-number v-model="productionProduct.completedQuantity" :min="0" placeholder="成品数量"
                                         style="width: 100%"/>
                      </el-form-item>
                    </el-col>
                  </el-row>

                  <el-row :gutter="20">
                    <el-col :span="12">
                      <el-form-item label="下料数量">
                        <el-input-number v-model="productionProduct.materialQuantity" :min="0" placeholder="下料数量"
                                         style="width: 100%"/>
                      </el-form-item>
                    </el-col>
                    <el-col :span="12">
                      <el-form-item label="重量(kg)">
                        <el-input v-model="productionProduct.weight" placeholder="重量" type="number">
                          <template slot="append">kg</template>
                        </el-input>
                      </el-form-item>
                    </el-col>
                  </el-row>

                  <el-row :gutter="20">
                    <el-col :span="12">
                      <el-form-item label="出货方式">
                        <el-input v-model="productionProduct.shippingMethod" placeholder="出货方式"/>
                      </el-form-item>
                    </el-col>
                    <el-col :span="12">
                      <el-form-item label="负责人">
                        <el-input v-model="productionProduct.responsiblePerson" placeholder="负责人"/>
                      </el-form-item>
                    </el-col>
                  </el-row>

                  <!-- 生产工序流程展示 -->
                  <el-row>
                    <el-col :span="24">
                      <el-form-item label="生产工序流程" class="production-process-form-item">
                        <div class="process-flow-container">
                          <div class="process-flow"
                               v-if="getProductionProcessList(productionProduct) && getProductionProcessList(productionProduct).length > 0">
                            <div
                              v-for="(process, pIndex) in getProductionProcessList(productionProduct)"
                              :key="pIndex"
                              class="process-item"
                            >
                              <div class="process-content" :data-process="process">
                                <span class="process-index">{{ pIndex + 1 }}</span>
                                <span class="process-name">{{ process }}</span>
                              </div>
                              <!-- 流程箭头 -->
                              <div
                                v-if="pIndex < getProductionProcessList(productionProduct).length - 1"
                                class="process-arrow"
                              >
                                <i class="el-icon-right"></i>
                              </div>
                            </div>
                          </div>
                          <!-- 空状态 -->
                          <div v-else class="process-empty">
                            <i class="el-icon-setting"></i>
                            <span>暂无工序流程</span>
                          </div>
                        </div>
                      </el-form-item>
                    </el-col>
                  </el-row>

                  <!-- 产品规格信息 -->
                  <el-row v-if="Object.keys(getSpecificationParams(productionProduct)).length > 0">
                    <el-col :span="24">
                      <el-form-item label="产品规格" class="product-spec-form-item">
                        <div class="product-spec-container">
                          <el-tag
                            v-for="(value, key) in getSpecificationParams(productionProduct)"
                            :key="key"
                            type="info"
                            size="small"
                            class="spec-tag"
                          >
                            {{ key }}: {{
                              value
                            }}{{
                              getParamUnit(productionProduct, key) ? ' ' + getParamUnit(productionProduct, key) : ''
                            }}
                          </el-tag>
                        </div>
                      </el-form-item>
                    </el-col>
                  </el-row>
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
  </div>
</template>

<script>
import {
  listProduction_order,
  getProduction_order,
  delProduction_order,
  addProduction_order,
  updateProduction_order
} from "@/api/production/production_order";

export default {
  name: "Production_order",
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
      // 子表选中数据
      checkedProductionProduct: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 生产单表格数据
      production_orderList: [],
      // 生产单产品表格数据
      productionProductList: [],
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
        status: null,
        contactPerson: null,
        productType: null,
        orderDate: null,
        deliveryDate: null,
        manager: null,
        auditor: null,
        orderCreator: null,
        problemContact: null,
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
  },
  methods: {
    /** 查询生产单列表 */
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
      listProduction_order(this.queryParams).then(response => {
        this.production_orderList = response.rows;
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
        status: null,
        contactPerson: null,
        productType: null,
        orderDate: null,
        deliveryDate: null,
        remark: null,
        manager: null,
        auditor: null,
        orderCreator: null,
        problemContact: null,
        metadata: null,
        tenantId: null,
        version: null,
        delFlag: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      };
      this.productionProductList = [];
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
      this.title = "添加生产单";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getProduction_order(id).then(response => {
        this.form = response.data;
        this.productionProductList = response.data.productionProductList;
        this.open = true;
        this.title = "修改生产单";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.form.productionProductList = this.productionProductList;
          if (this.form.id != null) {
            updateProduction_order(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addProduction_order(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除生产单编号为"' + ids + '"的数据项？').then(function () {
        return delProduction_order(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 生产单产品序号 */
    rowProductionProductIndex({row, rowIndex}) {
      row.index = rowIndex + 1;
    },
    /** 生产单产品添加按钮操作 */
    handleAddProductionProduct() {
      let obj = {};
      obj.productName = "";
      obj.productParams = "";
      obj.quantity = "";
      obj.completedQuantity = "";
      obj.materialQuantity = "";
      obj.remark = "";
      obj.shippingMethod = "";
      obj.weight = "";
      obj.responsiblePerson = "";
      this.productionProductList.push(obj);
    },
    /** 生产单产品删除按钮操作 */
    handleDeleteProductionProduct() {
      if (this.checkedProductionProduct.length == 0) {
        this.$modal.msgError("请先选择要删除的生产单产品数据");
      } else {
        const productionProductList = this.productionProductList;
        const checkedProductionProduct = this.checkedProductionProduct;
        this.productionProductList = productionProductList.filter(function (item) {
          return checkedProductionProduct.indexOf(item.index) == -1
      });
      }
    },
    /** 复选框选中数据 */
    handleProductionProductSelectionChange(selection) {
      // 更新选中的产品列表
      this.checkedProductionProduct = [];
      this.productionProductList.forEach((item, index) => {
        if (item.selected) {
          this.checkedProductionProduct.push(index + 1);
        }
      });
    },
    /** 获取生产工序列表 */
    getProductionProcessList(productionProduct) {
      if (!productionProduct || !productionProduct.productionProcessList) {
        return [];
      }

      try {
        if (typeof productionProduct.productionProcessList === 'string') {
          return JSON.parse(productionProduct.productionProcessList);
        } else if (Array.isArray(productionProduct.productionProcessList)) {
          return productionProduct.productionProcessList;
        }
      } catch (e) {
        console.warn('解析生产工序列表失败:', e);
      }

      return [];
    },
    /** 获取规格参数 */
    getSpecificationParams(productionProduct) {
      if (!productionProduct) {
        return {};
      }

      // 优先使用 specification 字段
      if (productionProduct.specification) {
        try {
          let spec;
          if (typeof productionProduct.specification === 'string') {
            spec = JSON.parse(productionProduct.specification);
          } else if (typeof productionProduct.specification === 'object') {
            spec = productionProduct.specification;
          }

          if (spec) {
            // 处理规格参数格式，将复杂格式转换为简单显示格式
            const result = {};
            Object.keys(spec).forEach(key => {
              const value = spec[key];
              if (typeof value === 'object' && value.value !== undefined) {
                // 复杂格式：{"value": "100", "unit": "mm"}
                result[key] = value.value;
              } else {
                // 简单格式：直接是值
                result[key] = value;
              }
            });
            return result;
          }
        } catch (e) {
          console.warn('解析规格配置失败:', e);
        }
      }

      // 兼容 productParams 字段
      if (productionProduct.productParams) {
        try {
          let params;
          if (typeof productionProduct.productParams === 'string') {
            params = JSON.parse(productionProduct.productParams);
          } else if (typeof productionProduct.productParams === 'object') {
            params = productionProduct.productParams;
          }

          if (params) {
            // 处理产品参数格式
            const result = {};
            Object.keys(params).forEach(key => {
              const value = params[key];
              if (typeof value === 'object' && value.value !== undefined) {
                result[key] = value.value;
              } else {
                result[key] = value;
              }
            });
            return result;
          }
        } catch (e) {
          console.warn('解析产品参数失败:', e);
        }
      }

      return {};
    },
    /** 获取参数单位 */
    getParamUnit(productionProduct, key) {
      if (!productionProduct) {
        return '';
      }

      // 尝试从 specification 获取单位
      if (productionProduct.specification) {
        try {
          let spec;
          if (typeof productionProduct.specification === 'string') {
            spec = JSON.parse(productionProduct.specification);
          } else if (typeof productionProduct.specification === 'object') {
            spec = productionProduct.specification;
          }

          if (spec && spec[key] && typeof spec[key] === 'object' && spec[key].unit) {
            return spec[key].unit;
          }
        } catch (e) {
          // 忽略解析错误
        }
      }

      // 尝试从 productParams 获取单位
      if (productionProduct.productParams) {
        try {
          let params;
          if (typeof productionProduct.productParams === 'string') {
            params = JSON.parse(productionProduct.productParams);
          } else if (typeof productionProduct.productParams === 'object') {
            params = productionProduct.productParams;
          }

          if (params && params[key] && typeof params[key] === 'object' && params[key].unit) {
            return params[key].unit;
          }
        } catch (e) {
          // 忽略解析错误
        }
      }

      return '';
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('production/production_order/export', {
        ...this.queryParams
      }, `production_order_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>

<style scoped>
/* 生产单产品卡片样式 */
.production-product-card {
  margin-bottom: 20px;
  border: 1px solid #EBEEF5;
  transition: all 0.3s ease;
}

.production-product-card:hover {
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  border-color: #409EFF;
}

.production-product-card .el-card__header {
  background-color: #f0f9ff;
  border-bottom: 1px solid #EBEEF5;
  padding: 15px 20px;
}

.production-product-card .el-card__body {
  padding: 20px;
}

/* 产品头部样式 */
.product-header {
  display: flex;
  align-items: center;
  margin-bottom: 10px;
}

.product-header .el-icon-goods {
  font-size: 20px;
  color: #409EFF;
  margin-right: 8px;
}

.product-name {
  font-size: 16px;
  font-weight: bold;
  color: #303133;
}

/* 空状态样式 */
.empty-state {
  text-align: center;
  padding: 60px 20px;
  color: #909399;
}

.empty-state i {
  font-size: 64px;
  color: #C0C4CC;
  margin-bottom: 20px;
  display: block;
}

.empty-state p {
  margin: 8px 0;
  font-size: 14px;
}

.empty-state p:last-child {
  font-size: 12px;
  color: #C0C4CC;
}

/* 生产工序配置样式 */
.production-process-form-item .el-form-item__label {
  color: #409EFF !important;
  font-weight: bold !important;
}

/* 工序流程样式 */
.process-flow-container {
  width: 100%;
  min-height: 45px;
  border: 1px solid #EBEEF5;
  border-radius: 4px;
  padding: 6px;
  background-color: #fafafa;
}

.process-flow {
  display: flex;
  flex-wrap: wrap;
  gap: 4px;
  align-items: center;
  min-height: 24px;
  margin-bottom: 6px;
}

.process-item {
  display: flex;
  align-items: center;
  position: relative;
}

.process-content {
  display: flex;
  align-items: center;
  padding: 1px 6px;
  border-radius: 10px;
  box-shadow: 0 1px 2px rgba(0, 0, 0, 0.1);
  position: relative;
  min-width: 50px;
  transition: all 0.2s ease;
  font-size: 12px;
  color: white;
  font-weight: 500;
}

/* 工序颜色主题 */
.process-content[data-process="滚扎"] {
  background: linear-gradient(135deg, #8B5CF6, #A78BFA);
}

.process-content[data-process="冲压"] {
  background: linear-gradient(135deg, #EF4444, #F87171);
}

.process-content[data-process="剪板"] {
  background: linear-gradient(135deg, #F59E0B, #FBBF24);
}

.process-content[data-process="折弯"] {
  background: linear-gradient(135deg, #10B981, #34D399);
}

.process-content[data-process="激光切割"] {
  background: linear-gradient(135deg, #3B82F6, #60A5FA);
}

.process-content[data-process="焊接"] {
  background: linear-gradient(135deg, #F97316, #FB923C);
}

.process-content[data-process="喷涂"] {
  background: linear-gradient(135deg, #EC4899, #F472B6);
}

/* 默认颜色 */
.process-content:not([data-process]) {
  background: linear-gradient(135deg, #6B7280, #9CA3AF);
}

.process-index {
  background: rgba(255, 255, 255, 0.3);
  color: white;
  border-radius: 50%;
  width: 16px;
  height: 16px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 10px;
  font-weight: bold;
  margin-right: 4px;
}

.process-name {
  flex: 1;
  font-weight: 500;
  font-size: 11px;
  white-space: nowrap;
  color: white;
}

.process-arrow {
  margin: 0 2px;
  color: #6B7280;
  font-size: 9px;
  font-weight: bold;
}

.process-empty {
  text-align: center;
  color: #909399;
  padding: 10px;
  margin-bottom: 6px;
  font-size: 10px;
}

.process-empty i {
  font-size: 18px;
  color: #C0C4CC;
  margin-bottom: 4px;
  display: block;
}

/* 产品规格信息样式 */
.product-spec-form-item .el-form-item__label {
  color: #409EFF !important;
  font-weight: bold !important;
}

.product-spec-container {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  padding: 5px 0;
  min-height: 32px;
}

.spec-tag {
  background-color: #ecf5ff;
  border-color: #d9ecff;
  color: #409EFF;
  font-weight: 500;
  padding: 0 8px;
  height: 24px;
  line-height: 22px;
  border-radius: 4px;
  font-size: 12px;
}

/* 表单项优化 */
.el-form-item {
  margin-bottom: 15px;
}

/* 禁用输入框样式优化 */
.el-input.is-disabled .el-input__inner {
  background-color: #f5f7fa;
  border-color: #e4e7ed;
  color: #606266;
  cursor: not-allowed;
}

/* 分割线样式 */
.el-divider {
  margin: 15px 0;
}

.el-divider__text {
  color: #909399;
  font-size: 13px;
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .product-spec-container {
    gap: 6px;
  }

  .spec-tag {
    font-size: 11px;
    padding: 0 6px;
    height: 22px;
    line-height: 20px;
  }
}

@media (max-width: 768px) {
  .production-product-card {
    margin-bottom: 15px;
  }

  .production-product-card .el-card__body {
    padding: 15px;
  }

  .product-spec-container {
    gap: 4px;
  }

  .spec-tag {
    font-size: 10px;
    padding: 0 4px;
    height: 20px;
    line-height: 18px;
  }

  .process-flow {
    flex-direction: column;
    align-items: stretch;
    gap: 3px;
  }

  .process-item {
    width: 100%;
    margin-bottom: 3px;
  }

  .process-content {
    justify-content: space-between;
    min-width: auto;
    padding: 3px 6px;
  }

  .process-arrow {
    transform: rotate(90deg);
    margin: 1px 0;
  }
}
</style>
