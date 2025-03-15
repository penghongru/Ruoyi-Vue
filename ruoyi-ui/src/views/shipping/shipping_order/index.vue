<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="出货单号" prop="code">
        <el-input
          v-model="queryParams.code"
          placeholder="请输入出货单号"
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
      <el-form-item label="制单日期">
        <el-date-picker
          v-model="dateRangeOrderDate"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="主管" prop="manager">
        <el-input
          v-model="queryParams.manager"
          placeholder="请输入主管"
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
          v-hasPermi="['shipping:shipping_order:add']"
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
          v-hasPermi="['shipping:shipping_order:edit']"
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
          v-hasPermi="['shipping:shipping_order:remove']"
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
          v-hasPermi="['shipping:shipping_order:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="shipping_orderList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="编号" align="center" prop="id"/>
      <el-table-column label="出货单号" align="center" prop="code"/>
      <el-table-column label="联系人" align="center" prop="contactPerson"/>
      <el-table-column label="产品类型" align="center" prop="productType"/>
      <el-table-column label="制单日期" align="center" prop="orderDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.orderDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="主管" align="center" prop="manager"/>
      <el-table-column label="制单" align="center" prop="orderCreator"/>
      <el-table-column label="问题联系人" align="center" prop="problemContact"/>
      <el-table-column label="状态" align="center" prop="status"/>
      <el-table-column label="备注" align="center" prop="remark"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['shipping:shipping_order:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['shipping:shipping_order:remove']"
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

    <!-- 添加或修改出货单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="出货单号" prop="code">
              <el-input v-model="form.code" placeholder="请输入出货单号"/>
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
            <el-form-item label="主管" prop="manager">
              <el-input v-model="form.manager" placeholder="请输入主管"/>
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
            <el-form-item label="备注">
              <editor v-model="form.remark" :min-height="192"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-divider content-position="center">出货单明细信息</el-divider>
        <el-row :gutter="10" class="mb8">
          <el-col :span="1.5">
            <el-button type="primary" icon="el-icon-plus" size="mini" @click="handleAddShippingOrderItem">添加
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" icon="el-icon-delete" size="mini" @click="handleDeleteShippingOrderItem">删除
            </el-button>
          </el-col>
        </el-row>
        <el-table :data="shippingOrderItemList" :row-class-name="rowShippingOrderItemIndex"
                  @selection-change="handleShippingOrderItemSelectionChange" ref="shippingOrderItem">
          <el-table-column type="selection" width="50" align="center"/>
          <el-table-column label="序号" align="center" prop="index" width="50"/>
          <el-table-column label="产品名称" prop="productName" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.productName" placeholder="请输入产品名称"/>
            </template>
          </el-table-column>
          <el-table-column label="产品数量" prop="quantity" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.quantity" placeholder="请输入产品数量"/>
            </template>
          </el-table-column>
          <el-table-column label="成品量" prop="completedQuantity" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.completedQuantity" placeholder="请输入成品量"/>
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
  listShipping_order,
  getShipping_order,
  delShipping_order,
  addShipping_order,
  updateShipping_order
} from "@/api/shipping/shipping_order";

export default {
  name: "Shipping_order",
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
      checkedShippingOrderItem: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 出货单表格数据
      shipping_orderList: [],
      // 出货单明细表格数据
      shippingOrderItemList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 更新时间时间范围
      dateRangeOrderDate: [],
      // 更新时间时间范围
      dateRangeCreateTime: [],
      // 更新时间时间范围
      dateRangeUpdateTime: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        code: null,
        contactPerson: null,
        productType: null,
        orderDate: null,
        manager: null,
        orderCreator: null,
        problemContact: null,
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
  },
  methods: {
    /** 查询出货单列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.dateRangeOrderDate && '' != this.dateRangeOrderDate) {
        this.queryParams.params["beginOrderDate"] = this.dateRangeOrderDate[0];
        this.queryParams.params["endOrderDate"] = this.dateRangeOrderDate[1];
      }
      if (null != this.dateRangeCreateTime && '' != this.dateRangeCreateTime) {
        this.queryParams.params["beginCreateTime"] = this.dateRangeCreateTime[0];
        this.queryParams.params["endCreateTime"] = this.dateRangeCreateTime[1];
      }
      if (null != this.dateRangeUpdateTime && '' != this.dateRangeUpdateTime) {
        this.queryParams.params["beginUpdateTime"] = this.dateRangeUpdateTime[0];
        this.queryParams.params["endUpdateTime"] = this.dateRangeUpdateTime[1];
      }
      listShipping_order(this.queryParams).then(response => {
        this.shipping_orderList = response.rows;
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
        contactPerson: null,
        productType: null,
        orderDate: null,
        manager: null,
        orderCreator: null,
        problemContact: null,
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
      this.shippingOrderItemList = [];
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.dateRangeOrderDate = [];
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
      this.title = "添加出货单";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getShipping_order(id).then(response => {
        this.form = response.data;
        this.shippingOrderItemList = response.data.shippingOrderItemList;
        this.open = true;
        this.title = "修改出货单";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.form.shippingOrderItemList = this.shippingOrderItemList;
          if (this.form.id != null) {
            updateShipping_order(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addShipping_order(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除出货单编号为"' + ids + '"的数据项？').then(function () {
        return delShipping_order(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 出货单明细序号 */
    rowShippingOrderItemIndex({row, rowIndex}) {
      row.index = rowIndex + 1;
    },
    /** 出货单明细添加按钮操作 */
    handleAddShippingOrderItem() {
      let obj = {};
      obj.productName = "";
      obj.productParams = "";
      obj.quantity = "";
      obj.completedQuantity = "";
      obj.weight = "";
      obj.responsiblePerson = "";
      obj.remark = "";
      this.shippingOrderItemList.push(obj);
    },
    /** 出货单明细删除按钮操作 */
    handleDeleteShippingOrderItem() {
      if (this.checkedShippingOrderItem.length == 0) {
        this.$modal.msgError("请先选择要删除的出货单明细数据");
      } else {
        const shippingOrderItemList = this.shippingOrderItemList;
        const checkedShippingOrderItem = this.checkedShippingOrderItem;
        this.shippingOrderItemList = shippingOrderItemList.filter(function (item) {
          return checkedShippingOrderItem.indexOf(item.index) == -1
        });
      }
    },
    /** 复选框选中数据 */
    handleShippingOrderItemSelectionChange(selection) {
      this.checkedShippingOrderItem = selection.map(item => item.index)
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('shipping/shipping_order/export', {
        ...this.queryParams
      }, `shipping_order_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
