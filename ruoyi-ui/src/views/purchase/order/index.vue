<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="合同号" prop="orderNum">
        <el-input
          v-model="queryParams.orderNum"
          placeholder="请输入合同号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="供应商" prop="supplierId">
        <supplier-select v-model="queryParams.supplierId"/>
      </el-form-item>
      <el-form-item label="负责人" prop="principal">
        <user-select v-model="queryParams.principal"/>
      </el-form-item>
      <el-form-item label="类型" prop="type">
        <el-select v-model="queryParams.type" placeholder="请选择类型" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_purchase_order_type"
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

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['purchase:order:add']"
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
          v-hasPermi="['purchase:order:edit']"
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
          v-hasPermi="['purchase:order:remove']"
        >删除
        </el-button>
      </el-col>
      <el-col :span="1.5" v-if="false">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['purchase:order:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="orderList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="合同号" align="center" prop="orderNum">
        <template slot-scope="scope">
          <div style="color: #4AB7BD;cursor: pointer" @click="displayPurchaseOrderInfo(scope.row)">{{
              scope.row.orderNum
            }}
          </div>
        </template>
      </el-table-column>
      <el-table-column label="供应商" align="center" prop="supplierInfo.name"/>
      <el-table-column label="我司负责人" align="center" prop="principalInfo.userName"/>
      <el-table-column label="类型" align="center" prop="type">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_purchase_order_type" :value="scope.row.type"/>
        </template>
      </el-table-column>
      <el-table-column label="成本" align="center" prop="orderNum">
        <template slot-scope="scope">
          <el-button type="primary" @click="displayPurchaseOrderCost(scope.row)">成本</el-button>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark"/>
      <el-table-column label="操作" align="center" min-width="30" fixed="right">
        <template slot-scope="scope">
          <el-row :gutter="20">
            <el-col :span="12">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-document"
                @click="handleAgreement(scope.row)"
                v-hasPermi="['purchase:supplier:edit']"
              >协议
              </el-button>
            </el-col>
            <el-col :span="12">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-s-order"
                @click="handleOrderDetail(scope.row)"
                v-hasPermi="['purchase:supplier:edit']"
              >详情
              </el-button>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="handleUpdate(scope.row)"
                v-hasPermi="['purchase:supplier:edit']"
              >修改
              </el-button>
            </el-col>
            <el-col :span="12">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-delete"
                @click="handleDelete(scope.row)"
                v-hasPermi="['purchase:supplier:remove']"
              >删除
              </el-button>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="handleRate(scope.row)"
                v-hasPermi="['purchase:supplier:edit']"
              >评分
              </el-button>
            </el-col>
          </el-row>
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

    <!-- 添加或修改采购单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="合同号" prop="orderNum">
          <el-input v-model="form.orderNum" placeholder="请输入合同号" :readonly="editStatus.disable"/>
        </el-form-item>
        <el-form-item label="供应商" prop="supplierId">
          <supplier-select v-model="form.supplierId" :disable="editStatus.disable"/>
        </el-form-item>
        <el-form-item label="负责人" prop="principal">
          <user-select v-model="form.principal" :disable="editStatus.disable"/>
        </el-form-item>
        <el-form-item label="类型" prop="type">
          <el-select v-model="form.type" placeholder="请选择类型" :disabled="editStatus.disable">
            <el-option
              v-for="dict in dict.type.jiayuhua_purchase_order_type"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" placeholder="请输入备注" :readonly="editStatus.disable"/>
        </el-form-item>
      </el-form>
      <div v-if="!editStatus.disable" slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 采购单融资协议弹窗 -->
    <el-dialog :title="agreementStatus.title" :visible.sync="agreementStatus.open" width="65vw" append-to-body>
      <div style="width: 100%;height: 100%">
        <finance_agreement_table v-model="agreementStatus.agreementId" :dialog="true"/>
      </div>
    </el-dialog>
    <!-- 采购单详情弹窗 -->
    <el-dialog :title="orderDetailStatus.title" :visible.sync="orderDetailStatus.open" width="65vw" append-to-body>
      <div style="width: 100%;height: 100%">
        <purchase-order-detail-table v-model="orderDetailStatus.orderId" :dialog="true"/>
      </div>
    </el-dialog>
    <!-- 采购单评分弹窗 -->
    <el-dialog :title="rateStatus.title" :visible.sync="rateStatus.open" width="65vw" append-to-body>
      <div style="width: 100%;height: 100%">
        <purchase-rate-table v-model="rateStatus.orderId" :dialog="true"/>
      </div>
    </el-dialog>
    <!-- 采购单成本弹窗 -->
    <el-dialog :title="costStatus.title" :visible.sync="costStatus.open" width="40vw" append-to-body>
      <div style="width: 100%;height: 100%">
        <purchase-order-cost ref="purchaseOrderCost" v-model="costStatus.orderId"/>
      </div>
    </el-dialog>

  </div>
</template>

<script>
import {listOrder, getOrder, delOrder, addOrder, updateOrder} from "@/api/purchase/order";
import SupplierSelect from "@/components/supplier/SupplierSelect.vue";
import UserSelect from "@/components/SysUser/UserSelect.vue";
import finance_agreement_table from "@/components/FinanceAgreement/FinanceAgreementTable.vue";
import PurchaseOrderDetailTable from "@/components/PurchaseOrderDetail/PurchaseOrderDetailTable.vue";
import PurchaseOrderSelect from "@/components/PurchaseOrder/PurchaseOrderSelect.vue";
import PurchaseOrderCost from "@/components/PurchaseOrder/PurchaseOrderCost.vue";
import PurchaseRateTable from "@/components/PurchaseRate/PurchaseRateTable.vue";

export default {
  name: "Order",
  components: {
    PurchaseRateTable,
    PurchaseOrderCost,
    PurchaseOrderSelect, PurchaseOrderDetailTable, finance_agreement_table, UserSelect, SupplierSelect
  },
  dicts: ['jiayuhua_purchase_order_type'],
  data() {
    return {
      costStatus: {
        open: false,
        title: '采购单成本',
        orderId: '',
      },
      editStatus: {
        disable: false,
      },
      agreementStatus: {
        open: false,
        title: '',
        agreementId: '',
      },
      orderDetailStatus: {
        open: false,
        title: '',
        orderId: '',
      },
      rateStatus: {
        open: false,
        title: '',
        orderId: '',
      },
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
      // 采购单表格数据
      orderList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        orderNum: null,
        supplierId: null,
        principal: null,
        type: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        orderNum: [
          {required: true, message: "合同号不能为空", trigger: "blur"}
        ],
        supplierId: [
          {required: true, message: "供应商不能为空", trigger: "blur"}
        ],
        principal: [
          {required: true, message: "负责人不能为空", trigger: "blur"}
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询采购单列表 */
    getList() {
      this.loading = true;
      listOrder(this.queryParams).then(response => {
        this.orderList = response.rows;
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
        orderNum: null,
        supplierId: null,
        principal: null,
        type: null,
        remark: null,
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
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加采购单";
    },
    displayPurchaseOrderCost(row) {
      this.costStatus.open = true;
      this.costStatus.orderId = row.id;
      this.costStatus.title = '合同号: ' + row.orderNum;
      if (this.$refs.purchaseOrderCost !== undefined) {
        this.$refs.purchaseOrderCost.refreshData();
      }
    },
    displayPurchaseOrderInfo(row) {
      this.reset();
      const id = row.id || this.ids
      getOrder(id).then(response => {
        this.form = response.data;
        this.title = "采购单信息";
        this.editStatus.disable = true;
        this.open = true;
      });
    },
    handleAgreement(row) {
      this.agreementStatus.agreementId = row.orderNum;
      console.log('orderNum', this.agreementStatus.agreementId)
      this.agreementStatus.title = "采购单融资协议信息";
      this.agreementStatus.open = true;
    },
    handleOrderDetail(row) {
      this.orderDetailStatus.orderId = row.id;
      this.orderDetailStatus.title = "采购单详情信息";
      this.orderDetailStatus.open = true;
    },
    handleRate(row) {
      this.rateStatus.orderId = row.id;
      this.rateStatus.title = "采购单详情信息";
      this.rateStatus.open = true;
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getOrder(id).then(response => {
        this.form = response.data;
        this.editStatus.disable = false;
        this.title = "修改采购单";
        this.open = true;
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateOrder(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addOrder(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除采购单编号为"' + ids + '"的数据项？').then(function () {
        return delOrder(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('purchase/order/export', {
        ...this.queryParams
      }, `order_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
