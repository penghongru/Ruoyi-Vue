<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="100px">
      <el-form-item label="采购单号" prop="contractNo">
        <el-input
          v-model="queryParams.contractNo"
          placeholder="请输入采购单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="供应商" prop="supplierName">
        <el-input
          v-model="queryParams.supplierName"
          placeholder="请输入供应商"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="产品" prop="productName">
        <el-input
          v-model="queryParams.productName"
          placeholder="请输入产品"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="单价" prop="unitPrice">
        <el-input
          v-model="queryParams.unitPrice"
          placeholder="请输入单价"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="重量" prop="weight">
        <el-input
          v-model="queryParams.weight"
          placeholder="请输入重量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="结算磅" prop="settlementPound">
        <el-select v-model="queryParams.settlementPound" placeholder="请选择结算磅" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_settlement_pound"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="箱数" prop="boxesNum">
        <el-input
          v-model="queryParams.boxesNum"
          placeholder="请输入箱数"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="是否包到港" prop="delivery">
        <el-select v-model="queryParams.delivery" placeholder="请选择是否包到港" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_yes_no"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="是否开票" prop="invoicing">
        <el-select v-model="queryParams.invoicing" placeholder="请选择是否开票" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_yes_no"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="交货开始时间">
        <el-date-picker
          v-model="daterangeDeliveryStartTime"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="交货截止时间">
        <el-date-picker
          v-model="daterangeDeliveryEndTime"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="付款时间">
        <el-date-picker
          v-model="daterangePaymentTime"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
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
          v-hasPermi="['purchase:form_detail:add']"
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
          v-hasPermi="['purchase:form_detail:edit']"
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
          v-hasPermi="['purchase:form_detail:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['purchase:form_detail:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="form_detailList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="采购单号" align="center" prop="contractNo" />
      <el-table-column label="供应商" align="center" prop="supplierName" />
      <el-table-column label="产品" align="center" prop="productName" />
      <el-table-column label="单价" align="center" prop="unitPrice" />
      <el-table-column label="重量" align="center" prop="weight" />
      <el-table-column label="结算磅" align="center" prop="settlementPound">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_settlement_pound" :value="scope.row.settlementPound"/>
        </template>
      </el-table-column>
      <el-table-column label="箱数" align="center" prop="boxesNum" />
      <el-table-column label="成本" align="center" prop="boxesNum" >
        <template slot-scope="scope" >
          <div>{{scope.row.unitPrice * scope.row.weight}}</div>
        </template>
      </el-table-column>
      <el-table-column label="是否包到港" align="center" prop="delivery">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_yes_no" :value="scope.row.delivery"/>
        </template>
      </el-table-column>
      <el-table-column label="是否开票" align="center" prop="invoicing">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_yes_no" :value="scope.row.invoicing"/>
        </template>
      </el-table-column>
      <el-table-column label="交货开始时间" align="center" prop="deliveryStartTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.deliveryStartTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="交货截止时间" align="center" prop="deliveryEndTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.deliveryEndTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="付款时间" align="center" prop="paymentTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.paymentTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['purchase:form_detail:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['purchase:form_detail:remove']"
          >删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改采购单详情对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="800px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="采购单号" prop="contractNo">
          <template>
            <section class="p-10">
              <el-select v-model="form.contractNo" placeholder="请选择采购单号" filterable
                         :filter-method="purchaseFormFilter" @change="onPurchaseFormSelect">
                <el-option v-for="item in purchaseFormList" :key="item.id" :label="item.supplierName"
                           :value="item.id">
                  <div>{{ item.contractNo }} - {{item.supplierName}}</div>
                </el-option>
              </el-select>
            </section>
          </template>
        </el-form-item>
        <el-form-item label="供应商" prop="supplierName">
          <el-input v-model="form.supplierName" placeholder="入供应商" :disabled="true"/>
        </el-form-item>
        <el-form-item label="产品" prop="productName">
          <template>
            <section class="p-10">
              <el-select v-model="form.productName" placeholder="请选择产品" filterable
                         :filter-method="productFilter" @change="onProductSelect">
                <el-option v-for="item in productList" :key="item.id" :label="item.name"
                           :value="item.id">
                  <div>{{ item.id }} - {{item.name}}</div>
                </el-option>
              </el-select>
            </section>
          </template>
        </el-form-item>
        <el-form-item label="单价" prop="unitPrice">
          <el-input v-model="form.unitPrice" placeholder="请输入单价" />
        </el-form-item>
        <el-form-item label="重量" prop="weight">
          <el-input v-model="form.weight" placeholder="请输入重量" />
        </el-form-item>
        <el-form-item label="结算磅" prop="settlementPound">
          <el-select v-model="form.settlementPound" placeholder="请选择结算磅">
            <el-option
              v-for="dict in dict.type.jiayuhua_settlement_pound"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="箱数" prop="boxesNum">
          <el-input v-model="form.boxesNum" placeholder="请输入箱数" />
        </el-form-item>
        <el-form-item label="是否包到港" prop="delivery">
          <el-select v-model="form.delivery" placeholder="请选择是否包到港">
            <el-option
              v-for="dict in dict.type.jiayuhua_yes_no"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="是否开票" prop="invoicing">
          <el-select v-model="form.invoicing" placeholder="请选择是否开票">
            <el-option
              v-for="dict in dict.type.jiayuhua_yes_no"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="交货开始时间" prop="deliveryStartTime">
          <el-date-picker clearable
            v-model="form.deliveryStartTime"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择交货开始时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="交货截止时间" prop="deliveryEndTime">
          <el-date-picker clearable
            v-model="form.deliveryEndTime"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择交货截止时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="付款时间" prop="paymentTime">
          <el-date-picker clearable
            v-model="form.paymentTime"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择付款时间">
          </el-date-picker>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listForm_detail, getForm_detail, delForm_detail, addForm_detail, updateForm_detail } from "@/api/purchase/form_detail";
import {listForm} from "@/api/purchase/form";
import {listProduct_name} from "@/api/basic/product_name";

export default {
  dicts: ['jiayuhua_settlement_pound', 'jiayuhua_yes_no'],
  data() {
    return {
      purchaseFormList: [],
      productList: [],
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
      // 采购单详情表格数据
      form_detailList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 付款时间时间范围
      daterangeDeliveryStartTime: [],
      // 付款时间时间范围
      daterangeDeliveryEndTime: [],
      // 付款时间时间范围
      daterangePaymentTime: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        contractNo: null,
        supplierName: null,
        productName: null,
        unitPrice: null,
        weight: null,
        settlementPound: null,
        boxesNum: null,
        delivery: null,
        invoicing: null,
        deliveryStartTime: null,
        deliveryEndTime: null,
        paymentTime: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        contractNo: [
          { required: true, message: "采购单号不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.queryParams.contractNo = this.$route.query.contractNo;
    this.getList();
    this.getProductList('');
    this.getPurchaseFormList('');
  },
  methods: {
    onPurchaseFormSelect(data) {
      this.purchaseFormList.forEach(purchaseForm => {
          if (purchaseForm.id === data){
            this.form.contractNo = purchaseForm.contractNo
            this.form.supplierId = purchaseForm.supplier;
            this.form.supplierName = purchaseForm.supplierName;
          }
      })
    },
    onProductSelect(data) {
      this.productList.forEach(product => {
        this.form.productId = product.id
        this.form.productName = product.name;
      })
    },
    productFilter(val) {
      this.form.productName = val;
      this.getProductList(val);
    },
    purchaseFormFilter(val) {
      this.form.contractNo = val;
      this.getPurchaseFormList(val);
    },
    getProductList(keyword) {
      listProduct_name({
          name: keyword
      }).then(res => {
        this.productList = res.rows;
      })
    },
    /** 查询采购单数据 **/
    getPurchaseFormList(keyword) {
      listForm({
          contractNo: keyword
      }).then(res => {
        this.purchaseFormList = res.rows;
      })
    },
    /** 查询采购单详情列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.daterangeDeliveryStartTime && '' != this.daterangeDeliveryStartTime) {
        this.queryParams.params["beginDeliveryStartTime"] = this.daterangeDeliveryStartTime[0];
        this.queryParams.params["endDeliveryStartTime"] = this.daterangeDeliveryStartTime[1];
      }
      if (null != this.daterangeDeliveryEndTime && '' != this.daterangeDeliveryEndTime) {
        this.queryParams.params["beginDeliveryEndTime"] = this.daterangeDeliveryEndTime[0];
        this.queryParams.params["endDeliveryEndTime"] = this.daterangeDeliveryEndTime[1];
      }
      if (null != this.daterangePaymentTime && '' != this.daterangePaymentTime) {
        this.queryParams.params["beginPaymentTime"] = this.daterangePaymentTime[0];
        this.queryParams.params["endPaymentTime"] = this.daterangePaymentTime[1];
      }
      listForm_detail(this.queryParams).then(response => {
        this.form_detailList = response.rows;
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
        contractNo: null,
        supplierId: null,
        supplierName: null,
        productId: null,
        productName: null,
        unitPrice: null,
        weight: null,
        settlementPound: null,
        boxesNum: null,
        delivery: null,
        invoicing: null,
        deliveryStartTime: null,
        deliveryEndTime: null,
        paymentTime: null,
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
      this.daterangeDeliveryStartTime = [];
      this.daterangeDeliveryEndTime = [];
      this.daterangePaymentTime = [];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加采购单详情";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getForm_detail(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改采购单详情";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateForm_detail(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addForm_detail(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除采购单详情编号为"' + ids + '"的数据项？').then(function() {
        return delForm_detail(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('purchase/form_detail/export', {
        ...this.queryParams
      }, `form_detail_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
