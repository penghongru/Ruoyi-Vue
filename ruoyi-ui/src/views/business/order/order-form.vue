<template>
  <div class="app-container">
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="编码" prop="code">
              <el-input v-model="form.code" placeholder="请输入编码"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="名称" prop="name">
              <el-input v-model="form.name" placeholder="请输入名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="下单时间" prop="orderDate">
              <el-date-picker clearable
                              v-model="form.orderDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择下单时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注">
              <editor v-model="form.remark" :min-height="192"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="拓展元数据" prop="metadata">
              <el-input v-model="form.metadata" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-tabs type="card">
          <el-tab-pane label="订单产品">
            <el-row :gutter="10" class="mb8">
              <el-col :span="1.5">
                <el-button type="primary" icon="el-icon-plus" size="mini" @click="handleAddOrderProduct">添加
                </el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" icon="el-icon-delete" size="mini" @click="handleDeleteOrderProduct">删除
                </el-button>
              </el-col>
            </el-row>
            <el-table :data="orderProductList" :row-class-name="rowOrderProductIndex"
                      @selection-change="handleOrderProductSelectionChange" ref="orderProduct">
              <el-table-column type="selection" width="50" align="center"/>
              <el-table-column label="序号" align="center" prop="index" width="50"/>
              <el-table-column label="编码" prop="code" width="150">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.code" placeholder="请输入编码"/>
                </template>
              </el-table-column>
              <el-table-column label="产品id" prop="productId" width="150">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.productId" placeholder="请输入产品id"/>
                </template>
              </el-table-column>
              <el-table-column label="产品名称" prop="productName" width="150">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.productName" placeholder="请输入产品名称"/>
                </template>
              </el-table-column>
              <el-table-column label="状态" prop="status" width="150">
                <template slot-scope="scope">
                  <el-select v-model="scope.row.status" placeholder="请选择状态">
                    <el-option label="请选择字典生成" value=""/>
                  </el-select>
                </template>
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane label="订单付款">
            <el-row :gutter="10" class="mb8">
              <el-col :span="1.5">
                <el-button type="primary" icon="el-icon-plus" size="mini" @click="handleAddOrderPayment">添加
                </el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" icon="el-icon-delete" size="mini" @click="handleDeleteOrderPayment">删除
                </el-button>
              </el-col>
            </el-row>
            <el-table :data="orderPaymentList" :row-class-name="rowOrderPaymentIndex"
                      @selection-change="handleOrderPaymentSelectionChange" ref="orderPayment">
              <el-table-column type="selection" width="50" align="center"/>
              <el-table-column label="序号" align="center" prop="index" width="50"/>
              <el-table-column label="编码" prop="code" width="150">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.code" placeholder="请输入编码"/>
                </template>
              </el-table-column>
              <el-table-column label="付款人" prop="payment" width="150">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.payment" placeholder="请输入付款人"/>
                </template>
              </el-table-column>
              <el-table-column label="付款时间" prop="payDate" width="240">
                <template slot-scope="scope">
                  <el-date-picker clearable v-model="scope.row.payDate" type="date" value-format="yyyy-MM-dd"
                                  placeholder="请选择付款时间"/>
                </template>
              </el-table-column>
              <el-table-column label="金额" prop="amount" width="150">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.amount" placeholder="请输入金额"/>
                </template>
              </el-table-column>
              <el-table-column label="状态" prop="status" width="150">
                <template slot-scope="scope">
                  <el-select v-model="scope.row.status" placeholder="请选择状态">
                    <el-option label="请选择字典生成" value=""/>
                  </el-select>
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
import {addOrder, getOrder, updateOrder} from "@/api/business/order";

export default {
  name: "OrderForm",
  props: {},
  data() {
    return {
      // 表单参数
      form: {},
      // 新增修改回调
      callback: () => {
      },
      // 表单校验
      rules: {
        delFlag: [
          {required: true, message: "删除标记: 0-正常;2-删除不能为空", trigger: "blur"}
        ],
      },
      // 是否显示表单
      open: false,
      // 表单标题
      title: "",
      // 订单产品表格数据
      orderProductList: [],
      // 订单付款表格数据
      orderPaymentList: [],
      // 订单产品选中数据
      checkedOrderProduct: [],
      // 订单付款选中数据
      checkedOrderPayment: [],
    }
  },
  methods: {
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.form.orderProductList = this.orderProductList;
          this.form.orderPaymentList = this.orderPaymentList;
          if (this.form.id != null) {
            updateOrder(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.callback()
            });
          } else {
            addOrder(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.callback()
            });
          }
        }
      });
    },
    // 表单新增
    handleAdd(callback) {
      this.callback = callback;
      this.reset();
      this.open = true;
      this.title = "添加订单";
    },
    // 表单修改
    handleUpdate(row,callback) {
      this.callback = callback;
      this.reset();
      const id = row.id || this.ids
      getOrder(id).then(response => {
        this.form = response.data;
        this.orderProductList = response.data.orderProductList;
        this.orderPaymentList = response.data.orderPaymentList;
        this.open = true;
        this.title = "修改订单";
      });
    },
    // 表单重置
    reset() {
      this.form = {
        id: null,
        code: null,
        name: null,
        orderDate: null,
        status: null,
        remark: null,
        metadata: null,
        tenantId: null,
        version: null,
        delFlag: 0,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      };
      this.orderProductList = [];
      this.orderPaymentList = [];
      this.resetForm("form");
    },
    // 复选框选中数据
    handleOrderPaymentSelectionChange(selection) {
      this.checkedOrderPayment = selection.map(item => item.index)
    },
    // 订单付款序号
    rowOrderPaymentIndex({row, rowIndex}) {
      row.index = rowIndex + 1;
    },
    // 订单付款添加按钮操作
    handleAddOrderPayment() {
      let obj = {};
      obj.code = "";
      obj.payment = "";
      obj.payDate = "";
      obj.amount = "";
      obj.status = "";
      obj.remark = "";
      obj.delFlag = 0;
      this.orderPaymentList.push(obj);
    },
    // 订单付款删除按钮操作
    handleDeleteOrderPayment() {
      if (this.checkedOrderPayment.length === 0) {
        this.$modal.msgError("请先选择要删除的订单付款数据");
      } else {
        const orderPaymentList = this.orderPaymentList;
        const checkedOrderPayment = this.checkedOrderPayment;
        this.orderPaymentList = orderPaymentList.filter(function (item) {
          return checkedOrderPayment.indexOf(item.index) === -1
        });
      }
    },
    // 复选框选中数据
    handleOrderProductSelectionChange(selection) {
      this.checkedOrderProduct = selection.map(item => item.index)
    },
    // 订单产品序号
    rowOrderProductIndex({row, rowIndex}) {
      row.index = rowIndex + 1;
    },
    // 订单产品删除按钮操作
    handleDeleteOrderProduct() {
      if (this.checkedOrderProduct.length === 0) {
        this.$modal.msgError("请先选择要删除的订单产品数据");
      } else {
        const orderProductList = this.orderProductList;
        const checkedOrderProduct = this.checkedOrderProduct;
        this.orderProductList = orderProductList.filter(function (item) {
          return checkedOrderProduct.indexOf(item.index) === -1
        });
      }
    },
    // 订单产品添加按钮操作
    handleAddOrderProduct() {
      let obj = {};
      obj.code = "";
      obj.productId = "";
      obj.productName = "";
      obj.status = "";
      obj.remark = "";
      obj.delFlag = 0;
      this.orderProductList.push(obj);
    },
  }
}
</script>

<style scoped lang="scss">

</style>
