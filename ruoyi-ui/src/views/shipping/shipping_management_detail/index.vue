<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="主表ID" prop="managementId">
        <el-input
          v-model="queryParams.managementId"
          placeholder="请输入主表ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="出货单号" prop="shippingOrderCode">
        <el-input
          v-model="queryParams.shippingOrderCode"
          placeholder="请输入出货单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="接单时间">
        <el-date-picker
          v-model="dateRangeReceiveTime"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="暂停计时" prop="pauseTimer">
        <el-input
          v-model="queryParams.pauseTimer"
          placeholder="请输入暂停计时"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="出货方式" prop="shippingMethod">
        <el-input
          v-model="queryParams.shippingMethod"
          placeholder="请输入出货方式"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="出货时间">
        <el-date-picker
          v-model="dateRangeShippingTime"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="完成时间">
        <el-date-picker
          v-model="dateRangeCompleteTime"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="是否确认完成" prop="isConfirmed">
        <el-input
          v-model="queryParams.isConfirmed"
          placeholder="请输入是否确认完成"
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
      <el-form-item label="金额" prop="amount">
        <el-input
          v-model="queryParams.amount"
          placeholder="请输入金额"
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
          v-hasPermi="['shipping:shipping_management_detail:add']"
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
          v-hasPermi="['shipping:shipping_management_detail:edit']"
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
          v-hasPermi="['shipping:shipping_management_detail:remove']"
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
          v-hasPermi="['shipping:shipping_management_detail:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="shipping_management_detailList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="编号" align="center" prop="id"/>
      <el-table-column label="主表ID" align="center" prop="managementId"/>
      <el-table-column label="出货单号" align="center" prop="shippingOrderCode"/>
      <el-table-column label="接单时间" align="center" prop="receiveTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.receiveTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="转单信息" align="center" prop="transferInfo"/>
      <el-table-column label="暂停计时" align="center" prop="pauseTimer"/>
      <el-table-column label="出货方式" align="center" prop="shippingMethod"/>
      <el-table-column label="出货时间" align="center" prop="shippingTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.shippingTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="完成时间" align="center" prop="completeTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.completeTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="是否确认完成" align="center" prop="isConfirmed"/>
      <el-table-column label="重量" align="center" prop="weight"/>
      <el-table-column label="金额" align="center" prop="amount"/>
      <el-table-column label="备注" align="center" prop="remark"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['shipping:shipping_management_detail:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['shipping:shipping_management_detail:remove']"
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

    <!-- 添加或修改出货管理明细对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="主表ID" prop="managementId">
              <el-input v-model="form.managementId" placeholder="请输入主表ID"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="出货单号" prop="shippingOrderCode">
              <el-input v-model="form.shippingOrderCode" placeholder="请输入出货单号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="接单时间" prop="receiveTime">
              <el-date-picker clearable
                              v-model="form.receiveTime"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择接单时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="转单信息" prop="transferInfo">
              <el-input v-model="form.transferInfo" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="暂停计时" prop="pauseTimer">
              <el-input v-model="form.pauseTimer" placeholder="请输入暂停计时"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="出货方式" prop="shippingMethod">
              <el-input v-model="form.shippingMethod" placeholder="请输入出货方式"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="出货时间" prop="shippingTime">
              <el-date-picker clearable
                              v-model="form.shippingTime"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择出货时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="完成时间" prop="completeTime">
              <el-date-picker clearable
                              v-model="form.completeTime"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择完成时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="是否确认完成" prop="isConfirmed">
              <el-input v-model="form.isConfirmed" placeholder="请输入是否确认完成"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="重量" prop="weight">
              <el-input v-model="form.weight" placeholder="请输入重量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="金额" prop="amount">
              <el-input v-model="form.amount" placeholder="请输入金额"/>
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
  listShipping_management_detail,
  getShipping_management_detail,
  delShipping_management_detail,
  addShipping_management_detail,
  updateShipping_management_detail
} from "@/api/shipping/shipping_management_detail";

export default {
  name: "Shipping_management_detail",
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
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 出货管理明细表格数据
      shipping_management_detailList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 拓展元数据时间范围
      dateRangeReceiveTime: [],
      // 拓展元数据时间范围
      dateRangeShippingTime: [],
      // 拓展元数据时间范围
      dateRangeCompleteTime: [],
      // 拓展元数据时间范围
      dateRangeCreateTime: [],
      // 拓展元数据时间范围
      dateRangeUpdateTime: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        managementId: null,
        shippingOrderCode: null,
        receiveTime: null,
        transferInfo: null,
        pauseTimer: null,
        shippingMethod: null,
        shippingTime: null,
        completeTime: null,
        isConfirmed: null,
        weight: null,
        amount: null,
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
    /** 查询出货管理明细列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.dateRangeReceiveTime && '' != this.dateRangeReceiveTime) {
        this.queryParams.params["beginReceiveTime"] = this.dateRangeReceiveTime[0];
        this.queryParams.params["endReceiveTime"] = this.dateRangeReceiveTime[1];
      }
      if (null != this.dateRangeShippingTime && '' != this.dateRangeShippingTime) {
        this.queryParams.params["beginShippingTime"] = this.dateRangeShippingTime[0];
        this.queryParams.params["endShippingTime"] = this.dateRangeShippingTime[1];
      }
      if (null != this.dateRangeCompleteTime && '' != this.dateRangeCompleteTime) {
        this.queryParams.params["beginCompleteTime"] = this.dateRangeCompleteTime[0];
        this.queryParams.params["endCompleteTime"] = this.dateRangeCompleteTime[1];
      }
      if (null != this.dateRangeCreateTime && '' != this.dateRangeCreateTime) {
        this.queryParams.params["beginCreateTime"] = this.dateRangeCreateTime[0];
        this.queryParams.params["endCreateTime"] = this.dateRangeCreateTime[1];
      }
      if (null != this.dateRangeUpdateTime && '' != this.dateRangeUpdateTime) {
        this.queryParams.params["beginUpdateTime"] = this.dateRangeUpdateTime[0];
        this.queryParams.params["endUpdateTime"] = this.dateRangeUpdateTime[1];
      }
      listShipping_management_detail(this.queryParams).then(response => {
        this.shipping_management_detailList = response.rows;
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
        managementId: null,
        shippingOrderCode: null,
        receiveTime: null,
        transferInfo: null,
        pauseTimer: null,
        shippingMethod: null,
        shippingTime: null,
        completeTime: null,
        isConfirmed: null,
        weight: null,
        amount: null,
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
      this.dateRangeReceiveTime = [];
      this.dateRangeShippingTime = [];
      this.dateRangeCompleteTime = [];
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
      this.title = "添加出货管理明细";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getShipping_management_detail(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改出货管理明细";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateShipping_management_detail(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addShipping_management_detail(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除出货管理明细编号为"' + ids + '"的数据项？').then(function () {
        return delShipping_management_detail(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('shipping/shipping_management_detail/export', {
        ...this.queryParams
      }, `shipping_management_detail_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
