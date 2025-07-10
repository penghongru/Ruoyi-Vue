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
            <el-table :data="productionProductList" :row-class-name="rowProductionProductIndex"
                      @selection-change="handleProductionProductSelectionChange" ref="productionProduct">
              <el-table-column type="selection" width="50" align="center"/>
              <el-table-column label="序号" align="center" prop="index" width="50"/>
              <el-table-column label="名称" prop="productName" width="150">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.productName" placeholder="请输入名称"/>
                </template>
              </el-table-column>
              <el-table-column label="数量" prop="quantity" width="150">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.quantity" placeholder="请输入数量"/>
                </template>
              </el-table-column>
              <el-table-column label="成品数量" prop="completedQuantity" width="150">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.completedQuantity" placeholder="请输入成品数量"/>
                </template>
              </el-table-column>
              <el-table-column label="下料数量" prop="materialQuantity" width="150">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.materialQuantity" placeholder="请输入下料数量"/>
                </template>
              </el-table-column>
              <el-table-column label="出货方式" prop="shippingMethod" width="150">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.shippingMethod" placeholder="请输入出货方式"/>
                </template>
              </el-table-column>
              <el-table-column label="重量" prop="weight" width="150">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.weight" placeholder="请输入重量"/>
                </template>
              </el-table-column>
              <el-table-column label="负责人" prop="responsiblePerson" width="150">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.responsiblePerson" placeholder="请输入负责人"/>
                </template>
              </el-table-column>
            </el-table>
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
      this.checkedProductionProduct = selection.map(item => item.index)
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
