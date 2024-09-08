<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="120px">
      <el-form-item label="名称" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="请输入名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="电话" prop="phone">
        <el-input
          v-model="queryParams.phone"
          placeholder="请输入电话"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="咨询产品" prop="productName">
        <el-input
          v-model="queryParams.productName"
          placeholder="请输入咨询产品"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="店铺" prop="storeName">
        <el-input
          v-model="queryParams.storeName"
          placeholder="请输入店铺"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="旺旺" prop="wangName">
        <el-input
          v-model="queryParams.wangName"
          placeholder="请输入旺旺"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="单号" prop="orderNo">
        <el-input
          v-model="queryParams.orderNo"
          placeholder="请输入单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="交易状态" prop="dealStatus">
        <el-row :gutter="20">
          <el-col :span="16">
            <el-select v-model="queryParams.dealStatus" placeholder="请选择交易状态" clearable>
              <el-option
                v-for="dict in dict.type.cw_customer_deal_status"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-col>
          <el-col :span="8">
            <dict-data-edit :dict-id="11"/>
          </el-col>
        </el-row>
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
          v-hasPermi="['business:customer:add']"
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
          v-hasPermi="['business:customer:edit']"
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
          v-hasPermi="['business:customer:remove']"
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
          v-hasPermi="['business:customer:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="customerList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="编号" align="center" prop="id"/>
      <el-table-column label="名称" align="center" prop="name"/>
      <el-table-column label="电话" align="center" prop="phone"/>
      <el-table-column label="地址" align="center" prop="address"/>
      <el-table-column label="咨询产品" align="center" prop="productName"/>
      <el-table-column label="店铺" align="center" prop="storeName"/>
      <el-table-column label="旺旺" align="center" prop="wangName"/>
      <el-table-column label="单号" align="center" prop="orderNo"/>
      <el-table-column label="交易状态" align="center" prop="dealStatus">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.cw_customer_deal_status" :value="scope.row.dealStatus"/>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark"/>
      <el-table-column label="操作" align="center" width="250">
        <template slot-scope="scope">
          <el-row :gutter="20">
            <el-col :span="8">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="displayCustomerFollow(scope.row.id)"
              >跟进记录
              </el-button>
            </el-col>
            <el-col :span="8">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="displayCustomerAfter(scope.row.id)"
              >售后记录
              </el-button>
            </el-col>
            <el-col :span="8">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="displayCustomerRefund(scope.row.id)"
              >回访记录
              </el-button>
            </el-col>
            <el-col :span="8">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="handleUpdate(scope.row)"
                v-hasPermi="['business:customer:edit']"
              >修改
              </el-button>
            </el-col>
            <el-col :span="8">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-delete"
                @click="handleDelete(scope.row)"
                v-hasPermi="['business:customer:remove']"
              >删除
              </el-button>
            </el-col>
          </el-row>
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

    <!-- 添加或修改客户对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="名称" prop="name">
              <el-input v-model="form.name" placeholder="请输入名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="电话" prop="phone">
              <el-input v-model="form.phone" placeholder="请输入电话"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="地址" prop="address">
              <el-input v-model="form.address" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="咨询产品" prop="productId">
              <div @click="selectProduct(form)">
                <el-input v-model="form.productName" placeholder="请选择产品" readonly/>
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="店铺" prop="storeName">
              <el-input v-model="form.storeName" placeholder="请输入店铺"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="旺旺" prop="wangName">
              <el-input v-model="form.wangName" placeholder="请输入旺旺"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="单号" prop="orderNo">
              <el-input v-model="form.orderNo" placeholder="请输入单号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="交易状态" prop="dealStatus">
              <el-row :gutter="20">
                <el-col :span="12">
                  <el-select v-model="form.dealStatus" placeholder="请选择交易状态">
                    <el-option
                      v-for="dict in dict.type.cw_customer_deal_status"
                      :key="dict.value"
                      :label="dict.label"
                      :value="dict.value"
                    ></el-option>
                  </el-select>
                </el-col>
                <el-col :span="8">
                  <dict-data-edit :dict-id="11"/>
                </el-col>
              </el-row>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <product-single-select ref="productSelector"/>
    <customer_after_display ref="customerAfterDisplay"/>
    <customer_follow_display ref="customerFollowDisplay"/>
    <customer_refund_display ref="customerRefundDisplay"/>
  </div>
</template>

<script>
import {addCustomer, delCustomer, getCustomer, listCustomer, updateCustomer} from "@/api/business/customer";
import DictDataEdit from "@/views/system/dict/dict-data-edit.vue";
import UserSingleSelect from "@/views/system/user/user-single-select.vue";
import ProductSingleSelect from "@/views/doc/product/product-single-select.vue";
import Customer_follow from "@/views/doc/customer_follow/index.vue";
import Customer_after_display from "@/views/doc/customer_after/customer_after_display.vue";
import Customer_follow_display from "@/views/doc/customer_follow/customer_follow_display.vue";
import Customer_refund_display from "@/views/doc/customer_refund/customer_refund_display.vue";

export default {
  name: "Customer",
  components: {Customer_refund_display, Customer_follow_display, Customer_after_display, Customer_follow, ProductSingleSelect, UserSingleSelect, DictDataEdit},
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
  dicts: ['cw_customer_deal_status'],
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
      // 客户表格数据
      customerList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        name: null,
        phone: null,
        address: null,
        productId: null,
        productName: null,
        storeName: null,
        wangName: null,
        orderNo: null,
        dealStatus: null,
        statusRemark: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {}
    };
  },
  created() {
    this.getList();
  },
  methods: {
    displayCustomerRefund(customerId) {
      this.$refs.customerRefundDisplay.display(customerId);
    },
    displayCustomerFollow(customerId) {
      this.$refs.customerFollowDisplay.display(customerId);
    },
    displayCustomerAfter(customerId) {
      this.$refs.customerAfterDisplay.display(customerId);
    },
    selectProduct(data) {
      this.$refs.productSelector.startSelect(res => {
        data.productId = res.id;
        data.productName = res.name;
      })
    },
    /** 查询客户列表 */
    getList() {
      this.loading = true;
      listCustomer(this.queryParams).then(response => {
        this.customerList = response.rows;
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
        name: null,
        phone: null,
        address: null,
        productId: null,
        productName: null,
        storeName: null,
        wangName: null,
        orderNo: null,
        dealStatus: null,
        statusRemark: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
        remark: null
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
      this.title = "添加客户";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getCustomer(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改客户";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateCustomer(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addCustomer(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除客户编号为"' + ids + '"的数据项？').then(function () {
        return delCustomer(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/customer/export', {
        ...this.queryParams
      }, `customer_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
