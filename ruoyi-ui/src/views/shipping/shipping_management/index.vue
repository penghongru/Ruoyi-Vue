<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="管理单号" prop="code">
        <el-input
          v-model="queryParams.code"
          placeholder="请输入管理单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="接单人" prop="receiver">
        <el-input
          v-model="queryParams.receiver"
          placeholder="请输入接单人"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="工资基数" prop="salaryBase">
        <el-input
          v-model="queryParams.salaryBase"
          placeholder="请输入工资基数"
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
          v-hasPermi="['shipping:shipping_management:add']"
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
          v-hasPermi="['shipping:shipping_management:edit']"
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
          v-hasPermi="['shipping:shipping_management:remove']"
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
          v-hasPermi="['shipping:shipping_management:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="shipping_managementList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="编号" align="center" prop="id"/>
      <el-table-column label="管理单号" align="center" prop="code"/>
      <el-table-column label="接单人" align="center" prop="receiver"/>
      <el-table-column label="工资基数" align="center" prop="salaryBase"/>
      <el-table-column label="状态" align="center" prop="status"/>
      <el-table-column label="备注" align="center" prop="remark"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['shipping:shipping_management:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['shipping:shipping_management:remove']"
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

    <!-- 添加或修改出货管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="管理单号" prop="code">
              <el-input v-model="form.code" placeholder="请输入管理单号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="接单人" prop="receiver">
              <el-input v-model="form.receiver" placeholder="请输入接单人"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="工资基数" prop="salaryBase">
              <el-input v-model="form.salaryBase" placeholder="请输入工资基数"/>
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
        <el-divider content-position="center">出货管理明细信息</el-divider>
        <el-row :gutter="10" class="mb8">
          <el-col :span="1.5">
            <el-button type="primary" icon="el-icon-plus" size="mini" @click="handleAddShippingManagementDetail">添加
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" icon="el-icon-delete" size="mini" @click="handleDeleteShippingManagementDetail">
              删除
            </el-button>
          </el-col>
        </el-row>
        <el-table :data="shippingManagementDetailList" :row-class-name="rowShippingManagementDetailIndex"
                  @selection-change="handleShippingManagementDetailSelectionChange" ref="shippingManagementDetail">
          <el-table-column type="selection" width="50" align="center"/>
          <el-table-column label="序号" align="center" prop="index" width="50"/>
          <el-table-column label="出货单号" prop="shippingOrderCode" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.shippingOrderCode" placeholder="请输入出货单号"/>
            </template>
          </el-table-column>
          <el-table-column label="接单时间" prop="receiveTime" width="240">
            <template slot-scope="scope">
              <el-date-picker clearable v-model="scope.row.receiveTime" type="date" value-format="yyyy-MM-dd"
                              placeholder="请选择接单时间"/>
            </template>
          </el-table-column>
          <el-table-column label="暂停计时" prop="pauseTimer" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.pauseTimer" placeholder="请输入暂停计时"/>
            </template>
          </el-table-column>
          <el-table-column label="出货方式" prop="shippingMethod" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.shippingMethod" placeholder="请输入出货方式"/>
            </template>
          </el-table-column>
          <el-table-column label="出货时间" prop="shippingTime" width="240">
            <template slot-scope="scope">
              <el-date-picker clearable v-model="scope.row.shippingTime" type="date" value-format="yyyy-MM-dd"
                              placeholder="请选择出货时间"/>
            </template>
          </el-table-column>
          <el-table-column label="完成时间" prop="completeTime" width="240">
            <template slot-scope="scope">
              <el-date-picker clearable v-model="scope.row.completeTime" type="date" value-format="yyyy-MM-dd"
                              placeholder="请选择完成时间"/>
            </template>
          </el-table-column>
          <el-table-column label="是否确认完成" prop="isConfirmed" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.isConfirmed" placeholder="请输入是否确认完成"/>
            </template>
          </el-table-column>
          <el-table-column label="重量" prop="weight" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.weight" placeholder="请输入重量"/>
            </template>
          </el-table-column>
          <el-table-column label="金额" prop="amount" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.amount" placeholder="请输入金额"/>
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
  listShipping_management,
  getShipping_management,
  delShipping_management,
  addShipping_management,
  updateShipping_management
} from "@/api/shipping/shipping_management";

export default {
  name: "Shipping_management",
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
      checkedShippingManagementDetail: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 出货管理表格数据
      shipping_managementList: [],
      // 出货管理明细表格数据
      shippingManagementDetailList: [],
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
        receiver: null,
        salaryBase: null,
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
    /** 查询出货管理列表 */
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
      listShipping_management(this.queryParams).then(response => {
        this.shipping_managementList = response.rows;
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
        receiver: null,
        salaryBase: null,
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
      this.shippingManagementDetailList = [];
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
      this.title = "添加出货管理";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getShipping_management(id).then(response => {
        this.form = response.data;
        this.shippingManagementDetailList = response.data.shippingManagementDetailList;
        this.open = true;
        this.title = "修改出货管理";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.form.shippingManagementDetailList = this.shippingManagementDetailList;
          if (this.form.id != null) {
            updateShipping_management(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addShipping_management(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除出货管理编号为"' + ids + '"的数据项？').then(function () {
        return delShipping_management(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 出货管理明细序号 */
    rowShippingManagementDetailIndex({row, rowIndex}) {
      row.index = rowIndex + 1;
    },
    /** 出货管理明细添加按钮操作 */
    handleAddShippingManagementDetail() {
      let obj = {};
      obj.shippingOrderCode = "";
      obj.receiveTime = "";
      obj.transferInfo = "";
      obj.pauseTimer = "";
      obj.shippingMethod = "";
      obj.shippingTime = "";
      obj.completeTime = "";
      obj.isConfirmed = "";
      obj.weight = "";
      obj.amount = "";
      obj.remark = "";
      this.shippingManagementDetailList.push(obj);
    },
    /** 出货管理明细删除按钮操作 */
    handleDeleteShippingManagementDetail() {
      if (this.checkedShippingManagementDetail.length == 0) {
        this.$modal.msgError("请先选择要删除的出货管理明细数据");
      } else {
        const shippingManagementDetailList = this.shippingManagementDetailList;
        const checkedShippingManagementDetail = this.checkedShippingManagementDetail;
        this.shippingManagementDetailList = shippingManagementDetailList.filter(function (item) {
          return checkedShippingManagementDetail.indexOf(item.index) == -1
        });
      }
    },
    /** 复选框选中数据 */
    handleShippingManagementDetailSelectionChange(selection) {
      this.checkedShippingManagementDetail = selection.map(item => item.index)
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('shipping/shipping_management/export', {
        ...this.queryParams
      }, `shipping_management_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
