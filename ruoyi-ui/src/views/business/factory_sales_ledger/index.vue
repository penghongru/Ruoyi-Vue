<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="生产日期">
        <el-date-picker
          v-model="dateRangeProductDate"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="出厂日期">
        <el-date-picker
          v-model="dateRangeFactoryDate"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="产品名称" prop="productName">
        <el-input
          v-model="queryParams.productName"
          placeholder="请输入产品名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="规格型号" prop="spec">
        <el-select v-model="queryParams.spec" placeholder="请选择规格型号" clearable>
          <el-option
            v-for="dict in dict.type.gw_factory_sales_ledger_spec"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="单位" prop="unit">
        <el-select v-model="queryParams.unit" placeholder="请选择单位" clearable>
          <el-option
            v-for="dict in dict.type.gw_factory_sales_ledger_unit"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="目的地" prop="shipDest">
        <el-input
          v-model="queryParams.shipDest"
          placeholder="请输入发货目的地"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="客户名称" prop="customerName">
        <el-input
          v-model="queryParams.customerName"
          placeholder="请输入客户名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="发货检查" prop="shipCheck">
        <el-input
          v-model="queryParams.shipCheck"
          placeholder="请输入发货检查"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <template>
      <div>
        <el-row :gutter="20">
          <el-col :span="6">
            <el-card>
              <el-statistic
                group-separator=","
                :precision="2"
                :value="attrs.salesCount"
                title="销售数量合计"
              ></el-statistic>
            </el-card>
          </el-col>
          <el-col :span="6">
            <el-card>
              <el-statistic
                group-separator=","
                :precision="2"
                :value="attrs.salesAmount"
                title="销售金额合计"
              ></el-statistic>
            </el-card>
          </el-col>
          <el-col :span="6">
            <el-card>
              <el-statistic
                group-separator=","
                :precision="2"
                :value="attrs.receiveAmount"
                title="收款金额合计"
              ></el-statistic>
            </el-card>
          </el-col>
        </el-row>
      </div>
    </template>
    <el-row :gutter="10" class="mb8" style="margin-top: 20px">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['business:factory_sales_ledger:add']"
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
          v-hasPermi="['business:factory_sales_ledger:edit']"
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
          v-hasPermi="['business:factory_sales_ledger:remove']"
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
          v-hasPermi="['business:factory_sales_ledger:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="factory_sales_ledgerList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="编号" align="center" prop="id"/>
      <el-table-column label="生产日期" align="center" prop="productDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.productDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="出厂日期" align="center" prop="factoryDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.factoryDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="产品名称" align="center" prop="productName"/>
      <el-table-column label="规格型号" align="center" prop="spec">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.gw_factory_sales_ledger_spec" :value="scope.row.spec"/>
        </template>
      </el-table-column>
      <el-table-column label="单位" align="center" prop="unit">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.gw_factory_sales_ledger_unit" :value="scope.row.unit"/>
        </template>
      </el-table-column>
      <el-table-column label="数量" align="center" prop="count"/>
      <el-table-column label="单价" align="center" prop="unitPrice"/>
      <el-table-column label="金额" align="center" prop="amount"/>
      <el-table-column label="发货目的地" align="center" prop="shipDest"/>
      <el-table-column label="客户名称" align="center" prop="customerName"/>
      <el-table-column label="发货检查" align="center" prop="shipCheck"/>
      <el-table-column label="备注" align="center" prop="remark"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['business:factory_sales_ledger:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['business:factory_sales_ledger:remove']"
          >删除
          </el-button>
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

    <!-- 添加或修改工厂销售收入台账对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="生产日期" prop="productDate">
              <el-date-picker clearable
                              v-model="form.productDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择生产日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="出厂日期" prop="factoryDate">
              <el-date-picker clearable
                              v-model="form.factoryDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择出厂日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="产品名称" prop="productName">
              <el-input v-model="form.productName" placeholder="请输入产品名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="规格型号" prop="spec">
              <el-select v-model="form.spec" placeholder="请选择规格型号">
                <el-option
                  v-for="dict in dict.type.gw_factory_sales_ledger_spec"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="单位" prop="unit">
              <el-select v-model="form.unit" placeholder="请选择单位">
                <el-option
                  v-for="dict in dict.type.gw_factory_sales_ledger_unit"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="数量" prop="count">
              <el-input v-model="form.count" placeholder="请输入数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="单价" prop="unitPrice">
              <el-input v-model="form.unitPrice" placeholder="请输入单价"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="金额" prop="amount">
              <el-input v-model="form.amount" placeholder="请输入金额"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="发货目的地" prop="shipDest">
              <el-input v-model="form.shipDest" placeholder="请输入发货目的地"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="客户名称" prop="customerName">
              <el-input v-model="form.customerName" placeholder="请输入客户名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="发货检查" prop="shipCheck">
              <el-input v-model="form.shipCheck" placeholder="请输入发货检查"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-divider content-position="center">工厂销售收入台账收款明细信息</el-divider>
        <el-row :gutter="10" class="mb8">
          <el-col :span="1.5">
            <el-button type="primary" icon="el-icon-plus" size="mini" @click="handleAddGwFactorySalesLedgerDetail">
              添加
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" icon="el-icon-delete" size="mini" @click="handleDeleteGwFactorySalesLedgerDetail">
              删除
            </el-button>
          </el-col>
        </el-row>
        <el-table :data="gwFactorySalesLedgerDetailList" :row-class-name="rowGwFactorySalesLedgerDetailIndex"
                  @selection-change="handleGwFactorySalesLedgerDetailSelectionChange" ref="gwFactorySalesLedgerDetail">
          <el-table-column type="selection" width="50" align="center"/>
          <el-table-column label="序号" align="center" prop="index" width="50"/>
          <el-table-column label="收款日期" prop="receiveDate" width="240">
            <template slot-scope="scope">
              <el-date-picker clearable v-model="scope.row.receiveDate" type="date" value-format="yyyy-MM-dd"
                              placeholder="请选择收款日期"/>
            </template>
          </el-table-column>
          <el-table-column label="收款金额" prop="receiveAmount" width="240">
            <template slot-scope="scope">
              <el-input v-model="scope.row.receiveAmount" placeholder="请输入收款金额"/>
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
  listFactory_sales_ledger,
  getFactory_sales_ledger,
  delFactory_sales_ledger,
  addFactory_sales_ledger,
  updateFactory_sales_ledger
} from "@/api/business/factory_sales_ledger";

export default {
  name: "Factory_sales_ledger",
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
  },
  dicts: ['gw_factory_sales_ledger_spec', 'gw_factory_sales_ledger_unit'],
  data() {
    return {
      attrs: {
        salesCount: 0,
        salesAmount: 0,
        receiveAmount: 0,
      },
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 子表选中数据
      checkedGwFactorySalesLedgerDetail: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 工厂销售收入台账表格数据
      factory_sales_ledgerList: [],
      // 工厂销售收入台账收款明细表格数据
      gwFactorySalesLedgerDetailList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 更新时间时间范围
      dateRangeProductDate: [],
      // 更新时间时间范围
      dateRangeFactoryDate: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        productDate: null,
        factoryDate: null,
        productName: null,
        spec: null,
        unit: null,
        count: null,
        unitPrice: null,
        amount: null,
        shipDest: null,
        shipCheck: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        productDate: [
          {required: true, message: "生产日期不能为空", trigger: "blur"}
        ],
        factoryDate: [
          {required: true, message: "出厂日期不能为空", trigger: "blur"}
        ],
        productName: [
          {required: true, message: "产品名称不能为空", trigger: "blur"}
        ],
        spec: [
          {required: true, message: "规格型号不能为空", trigger: "change"}
        ],
        unit: [
          {required: true, message: "单位不能为空", trigger: "change"}
        ],
        shipDest: [
          {required: true, message: "发货目的地不能为空", trigger: "blur"}
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询工厂销售收入台账列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.dateRangeProductDate && '' != this.dateRangeProductDate) {
        this.queryParams.params["beginProductDate"] = this.dateRangeProductDate[0];
        this.queryParams.params["endProductDate"] = this.dateRangeProductDate[1];
      }
      if (null != this.dateRangeFactoryDate && '' != this.dateRangeFactoryDate) {
        this.queryParams.params["beginFactoryDate"] = this.dateRangeFactoryDate[0];
        this.queryParams.params["endFactoryDate"] = this.dateRangeFactoryDate[1];
      }
      listFactory_sales_ledger(this.queryParams).then(response => {
        this.attrs = response.attrs;
        this.factory_sales_ledgerList = response.rows;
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
        productDate: null,
        factoryDate: null,
        productName: null,
        spec: null,
        unit: null,
        count: null,
        unitPrice: null,
        amount: null,
        shipDest: null,
        shipCheck: null,
        remark: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      };
      this.gwFactorySalesLedgerDetailList = [];
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.dateRangeProductDate = [];
      this.dateRangeFactoryDate = [];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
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
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加工厂销售收入台账";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getFactory_sales_ledger(id).then(response => {
        this.form = response.data;
        this.gwFactorySalesLedgerDetailList = response.data.gwFactorySalesLedgerDetailList;
        this.open = true;
        this.title = "修改工厂销售收入台账";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.form.gwFactorySalesLedgerDetailList = this.gwFactorySalesLedgerDetailList;
          if (this.form.id != null) {
            updateFactory_sales_ledger(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addFactory_sales_ledger(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除工厂销售收入台账编号为"' + ids + '"的数据项？').then(function () {
        return delFactory_sales_ledger(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 工厂销售收入台账收款明细序号 */
    rowGwFactorySalesLedgerDetailIndex({row, rowIndex}) {
      row.index = rowIndex + 1;
    },
    /** 工厂销售收入台账收款明细添加按钮操作 */
    handleAddGwFactorySalesLedgerDetail() {
      let obj = {};
      obj.receiveDate = "";
      obj.receiveAmount = "";
      this.gwFactorySalesLedgerDetailList.push(obj);
    },
    /** 工厂销售收入台账收款明细删除按钮操作 */
    handleDeleteGwFactorySalesLedgerDetail() {
      if (this.checkedGwFactorySalesLedgerDetail.length == 0) {
        this.$modal.msgError("请先选择要删除的工厂销售收入台账收款明细数据");
      } else {
        const gwFactorySalesLedgerDetailList = this.gwFactorySalesLedgerDetailList;
        const checkedGwFactorySalesLedgerDetail = this.checkedGwFactorySalesLedgerDetail;
        this.gwFactorySalesLedgerDetailList = gwFactorySalesLedgerDetailList.filter(function (item) {
          return checkedGwFactorySalesLedgerDetail.indexOf(item.index) == -1
        });
      }
    },
    /** 复选框选中数据 */
    handleGwFactorySalesLedgerDetailSelectionChange(selection) {
      this.checkedGwFactorySalesLedgerDetail = selection.map(item => item.index)
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/factory_sales_ledger/export', {
        ...this.queryParams
      }, `factory_sales_ledger_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
