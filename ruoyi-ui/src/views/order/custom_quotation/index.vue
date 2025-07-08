<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="核价单号" prop="code">
        <el-input
          v-model="queryParams.code"
          placeholder="请输入核价单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="订单编号" prop="orderId">
        <el-input
          v-model="queryParams.orderId"
          placeholder="请输入订单编号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="团队" prop="team">
        <el-input
          v-model="queryParams.team"
          placeholder="请输入团队"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="下单人" prop="orderUser">
        <el-input
          v-model="queryParams.orderUser"
          placeholder="请输入下单人"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="下单日期" prop="orderDate">
        <el-date-picker clearable
                        v-model="queryParams.orderDate"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择下单日期">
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
      <el-form-item label="生产单号" prop="productionOrderNo">
        <el-input
          v-model="queryParams.productionOrderNo"
          placeholder="请输入生产单号"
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
          v-hasPermi="['order:custom_quotation:add']"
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
          v-hasPermi="['order:custom_quotation:edit']"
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
          v-hasPermi="['order:custom_quotation:remove']"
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
          v-hasPermi="['order:custom_quotation:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="custom_quotationList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="编号" align="center" prop="id"/>
      <el-table-column label="核价单号" align="center" prop="code"/>
      <el-table-column label="订单编号" align="center" prop="orderId"/>
      <el-table-column label="团队" align="center" prop="team"/>
      <el-table-column label="下单人" align="center" prop="orderUser"/>
      <el-table-column label="下单日期" align="center" prop="orderDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.orderDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="出货日期" align="center" prop="deliveryDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.deliveryDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="生产单号" align="center" prop="productionOrderNo"/>
      <el-table-column label="货架类型" align="center" prop="shelfType"/>
      <el-table-column label="状态" align="center" prop="status"/>
      <el-table-column label="备注" align="center" prop="remark"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['order:custom_quotation:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['order:custom_quotation:remove']"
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

    <!-- 添加或修改定制核价单明细对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="核价单号" prop="code">
              <el-input v-model="form.code" placeholder="请输入核价单号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="订单编号" prop="orderId">
              <el-input v-model="form.orderId" placeholder="请输入订单编号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="团队" prop="team">
              <el-input v-model="form.team" placeholder="请输入团队"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="下单人" prop="orderUser">
              <el-input v-model="form.orderUser" placeholder="请输入下单人"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="下单日期" prop="orderDate">
              <el-date-picker clearable
                              v-model="form.orderDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择下单日期">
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
          <el-col :span="6">
            <el-form-item label="生产单号" prop="productionOrderNo">
              <el-input v-model="form.productionOrderNo" placeholder="请输入生产单号"/>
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
          <el-tab-pane label="定制核价单明细">
            <el-row :gutter="10" class="mb8">
              <el-col :span="1.5">
                <el-button type="primary" icon="el-icon-plus" size="mini" @click="handleAddCustomQuotationItem">添加
                </el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" icon="el-icon-delete" size="mini" @click="handleDeleteCustomQuotationItem">
                  删除
                </el-button>
              </el-col>
            </el-row>
            <el-table :data="customQuotationItemList" :row-class-name="rowCustomQuotationItemIndex"
                      @selection-change="handleCustomQuotationItemSelectionChange" ref="customQuotationItem">
              <el-table-column type="selection" width="50" align="center"/>
              <el-table-column label="序号" align="center" prop="index" width="50"/>
              <el-table-column label="产品编号" prop="productId" width="150">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.productId" placeholder="请输入产品编号"/>
                </template>
              </el-table-column>
              <el-table-column label="产品名称" prop="productName" width="150">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.productName" placeholder="请输入产品名称"/>
                </template>
              </el-table-column>
              <el-table-column label="名称" prop="name" width="150">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.name" placeholder="请输入名称"/>
                </template>
              </el-table-column>
              <el-table-column label="数量" prop="count" width="150">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.count" placeholder="请输入数量"/>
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
import {
  listCustom_quotation,
  getCustom_quotation,
  delCustom_quotation,
  addCustom_quotation,
  updateCustom_quotation
} from "@/api/order/custom_quotation";

export default {
  name: "Custom_quotation",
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
      checkedCustomQuotationItem: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 定制核价单明细表格数据
      custom_quotationList: [],
      // 定制核价单明细表格数据
      customQuotationItemList: [],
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
        orderId: null,
        team: null,
        orderUser: null,
        orderDate: null,
        deliveryDate: null,
        productionOrderNo: null,
        shelfType: null,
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
    /** 查询定制核价单明细列表 */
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
      listCustom_quotation(this.queryParams).then(response => {
        this.custom_quotationList = response.rows;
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
        orderId: null,
        team: null,
        orderUser: null,
        orderDate: null,
        deliveryDate: null,
        productionOrderNo: null,
        shelfType: null,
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
      this.customQuotationItemList = [];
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
      this.title = "添加定制核价单明细";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getCustom_quotation(id).then(response => {
        this.form = response.data;
        this.customQuotationItemList = response.data.customQuotationItemList;
        this.open = true;
        this.title = "修改定制核价单明细";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.form.customQuotationItemList = this.customQuotationItemList;
          if (this.form.id != null) {
            updateCustom_quotation(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addCustom_quotation(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除定制核价单明细编号为"' + ids + '"的数据项？').then(function () {
        return delCustom_quotation(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 定制核价单明细序号 */
    rowCustomQuotationItemIndex({row, rowIndex}) {
      row.index = rowIndex + 1;
    },
    /** 定制核价单明细添加按钮操作 */
    handleAddCustomQuotationItem() {
      let obj = {};
      obj.productId = "";
      obj.specModal = "";
      obj.productName = "";
      obj.name = "";
      obj.settle = "";
      obj.count = "";
      obj.status = "";
      obj.remark = "";
      this.customQuotationItemList.push(obj);
    },
    /** 定制核价单明细删除按钮操作 */
    handleDeleteCustomQuotationItem() {
      if (this.checkedCustomQuotationItem.length == 0) {
        this.$modal.msgError("请先选择要删除的定制核价单明细数据");
      } else {
        const customQuotationItemList = this.customQuotationItemList;
        const checkedCustomQuotationItem = this.checkedCustomQuotationItem;
        this.customQuotationItemList = customQuotationItemList.filter(function (item) {
          return checkedCustomQuotationItem.indexOf(item.index) == -1
        });
      }
    },
    /** 复选框选中数据 */
    handleCustomQuotationItemSelectionChange(selection) {
      this.checkedCustomQuotationItem = selection.map(item => item.index)
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('order/custom_quotation/export', {
        ...this.queryParams
      }, `custom_quotation_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
