<template>
  <div class="app-container">
    <el-form v-show="showSearch" ref="queryForm" :inline="true" :model="queryParams" label-width="68px" size="small">
      <el-form-item label="销售单号" prop="code">
        <el-input
          v-model="queryParams.code"
          clearable
          placeholder="请输入销售单号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="设备编号" prop="deviceId">
        <el-input
          v-model="queryParams.deviceId"
          clearable
          placeholder="请输入设备编号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="设备名称" prop="deviceName">
        <el-input
          v-model="queryParams.deviceName"
          clearable
          placeholder="请输入设备名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="设备型号" prop="deviceModel">
        <el-input
          v-model="queryParams.deviceModel"
          clearable
          placeholder="请输入设备型号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="设备地址" prop="deviceAddress">
        <el-input
          v-model="queryParams.deviceAddress"
          clearable
          placeholder="请输入设备地址"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="销售类型" prop="salesType">
        <el-select v-model="queryParams.salesType" clearable placeholder="请选择销售类型">
          <el-option
            v-for="dict in dict.type.beta_device_sales_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="销售人员编号" prop="salesId">
        <el-input
          v-model="queryParams.salesId"
          clearable
          placeholder="请输入销售人员编号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="销售人员名称" prop="salesName">
        <el-input
          v-model="queryParams.salesName"
          clearable
          placeholder="请输入销售人员名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="销售金额" prop="salesAmount">
        <el-input
          v-model="queryParams.salesAmount"
          clearable
          placeholder="请输入销售金额"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="设备负责人" prop="deviceCharger">
        <el-input
          v-model="queryParams.deviceCharger"
          clearable
          placeholder="请输入设备负责人"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="销售时间">
        <el-date-picker
          v-model="dateRangeSalesDate"
          end-placeholder="结束日期"
          range-separator="-"
          start-placeholder="开始日期"
          style="width: 240px"
          type="daterange"
          value-format="yyyy-MM-dd"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="代理商编号" prop="agentId">
        <el-input
          v-model="queryParams.agentId"
          clearable
          placeholder="请输入代理商编号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="代理商名称" prop="agentName">
        <el-input
          v-model="queryParams.agentName"
          clearable
          placeholder="请输入代理商名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="客户编号" prop="customerId">
        <el-input
          v-model="queryParams.customerId"
          clearable
          placeholder="请输入客户编号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="客户名称" prop="customerName">
        <el-input
          v-model="queryParams.customerName"
          clearable
          placeholder="请输入客户名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="总公司名称" prop="rootCompanyName">
        <el-input
          v-model="queryParams.rootCompanyName"
          clearable
          placeholder="请输入总公司名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="行业类型" prop="industryType">
        <el-select v-model="queryParams.industryType" clearable placeholder="请选择行业类型">
          <el-option
            v-for="dict in dict.type.beta_custoemr_industry"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button icon="el-icon-search" size="mini" type="primary" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:statistic_sales_trend:add']"
          icon="el-icon-plus"
          plain
          size="mini"
          type="primary"
          @click="handleAdd"
        >新增
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:statistic_sales_trend:edit']"
          :disabled="single"
          icon="el-icon-edit"
          plain
          size="mini"
          type="success"
          @click="handleUpdate"
        >修改
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:statistic_sales_trend:remove']"
          :disabled="multiple"
          icon="el-icon-delete"
          plain
          size="mini"
          type="danger"
          @click="handleDelete"
        >删除
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:statistic_sales_trend:export']"
          icon="el-icon-download"
          plain
          size="mini"
          type="warning"
          :disabled="multiple"
          @click="handleExport"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="statistic_sales_trendList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column align="center" type="selection" width="55"/>
      <el-table-column align="center" label="编号" prop="id"/>
      <el-table-column align="center" label="销售单号" prop="code"/>
      <el-table-column align="center" label="设备编号" prop="deviceId"/>
      <el-table-column align="center" label="设备名称" prop="deviceName"/>
      <el-table-column align="center" label="设备型号" prop="deviceModel"/>
      <el-table-column align="center" label="设备地址" prop="deviceAddress"/>
      <el-table-column align="center" label="销售类型" prop="salesType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.beta_device_sales_type" :value="scope.row.salesType"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="销售人员编号" prop="salesId"/>
      <el-table-column align="center" label="销售人员名称" prop="salesName"/>
      <el-table-column align="center" label="销售金额" prop="salesAmount"/>
      <el-table-column align="center" label="设备负责人" prop="deviceCharger"/>
      <el-table-column align="center" label="销售时间" prop="salesDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.salesDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="代理商编号" prop="agentId"/>
      <el-table-column align="center" label="代理商名称" prop="agentName"/>
      <el-table-column align="center" label="客户编号" prop="customerId"/>
      <el-table-column align="center" label="客户名称" prop="customerName"/>
      <el-table-column align="center" label="总公司名称" prop="rootCompanyName"/>
      <el-table-column align="center" label="行业类型" prop="industryType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.beta_custoemr_industry" :value="scope.row.industryType"/>
        </template>
      </el-table-column>
      <el-table-column align="center" class-name="small-padding fixed-width" label="操作">
        <template slot-scope="scope">
          <el-button
            v-hasPermi="['business:statistic_sales_trend:edit']"
            icon="el-icon-edit"
            size="mini"
            type="text"
            @click="handleUpdate(scope.row)"
          >修改
          </el-button>
          <el-button
            v-hasPermi="['business:statistic_sales_trend:remove']"
            icon="el-icon-delete"
            size="mini"
            type="text"
            @click="handleDelete(scope.row)"
          >删除
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-row v-if="multipleSelect" :gutter="20">
      <el-col :offset="22" :span="1.5" style="margin-top: 20px">
        <el-button type="primary" @click="onMultipleSelectSure">确定</el-button>
      </el-col>
    </el-row>

    <pagination
      v-if="!multipleSelect"
      v-show="total>0"
      :limit.sync="queryParams.pageSize"
      :page.sync="queryParams.pageNum"
      :total="total"
      @pagination="getList"
    />

    <!-- 添加或修改销售趋势统计报表对话框 -->
    <el-dialog :title="title" :visible.sync="open" append-to-body width="80vw">
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="销售单号" prop="code">
              <el-input v-model="form.code" placeholder="请输入销售单号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="设备编号" prop="deviceId">
              <el-input v-model="form.deviceId" placeholder="请输入设备编号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="设备名称" prop="deviceName">
              <el-input v-model="form.deviceName" placeholder="请输入设备名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="设备型号" prop="deviceModel">
              <el-input v-model="form.deviceModel" placeholder="请输入设备型号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="设备地址" prop="deviceAddress">
              <el-input v-model="form.deviceAddress" placeholder="请输入设备地址"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="销售类型" prop="salesType">
              <el-select v-model="form.salesType" placeholder="请选择销售类型">
                <el-option
                  v-for="dict in dict.type.beta_device_sales_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="销售人员编号" prop="salesId">
              <el-input v-model="form.salesId" placeholder="请输入销售人员编号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="销售人员名称" prop="salesName">
              <el-input v-model="form.salesName" placeholder="请输入销售人员名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="销售金额" prop="salesAmount">
              <el-input v-model="form.salesAmount" placeholder="请输入销售金额"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="设备负责人" prop="deviceCharger">
              <el-input v-model="form.deviceCharger" placeholder="请输入设备负责人"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="销售时间" prop="salesDate">
              <el-date-picker v-model="form.salesDate"
                              clearable
                              placeholder="请选择销售时间"
                              type="date"
                              value-format="yyyy-MM-dd">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="代理商编号" prop="agentId">
              <el-input v-model="form.agentId" placeholder="请输入代理商编号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="代理商名称" prop="agentName">
              <el-input v-model="form.agentName" placeholder="请输入代理商名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="客户编号" prop="customerId">
              <el-input v-model="form.customerId" placeholder="请输入客户编号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="客户名称" prop="customerName">
              <el-input v-model="form.customerName" placeholder="请输入客户名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="总公司名称" prop="rootCompanyName">
              <el-input v-model="form.rootCompanyName" placeholder="请输入总公司名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="行业类型" prop="industryType">
              <el-select v-model="form.industryType" placeholder="请选择行业类型">
                <el-option
                  v-for="dict in dict.type.beta_custoemr_industry"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="删除标志" prop="delFlag">
              <el-input v-model="form.delFlag" placeholder="请输入删除标志"/>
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
  addStatistic_sales_trend,
  delStatistic_sales_trend,
  getStatistic_sales_trend,
  listStatistic_sales_trend,
  updateStatistic_sales_trend
} from "@/api/business/statistic_sales_trend";

export default {
  name: "Statistic_sales_trend",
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
  dicts: ['beta_custoemr_industry', 'beta_device_sales_type'],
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
      // 销售趋势统计报表表格数据
      statistic_sales_trendList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 删除标志时间范围
      dateRangeSalesDate: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        code: null,
        deviceId: null,
        deviceName: null,
        deviceModel: null,
        deviceAddress: null,
        salesType: null,
        salesId: null,
        salesName: null,
        salesAmount: null,
        deviceCharger: null,
        salesDate: null,
        agentId: null,
        agentName: null,
        customerId: null,
        customerName: null,
        rootCompanyName: null,
        industryType: null,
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
    /** 查询销售趋势统计报表列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.dateRangeSalesDate && '' != this.dateRangeSalesDate) {
        this.queryParams.params["beginSalesDate"] = this.dateRangeSalesDate[0];
        this.queryParams.params["endSalesDate"] = this.dateRangeSalesDate[1];
      }
      listStatistic_sales_trend(this.queryParams).then(response => {
        this.statistic_sales_trendList = response.rows;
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
        deviceId: null,
        deviceName: null,
        deviceModel: null,
        deviceAddress: null,
        salesType: null,
        salesId: null,
        salesName: null,
        salesAmount: null,
        deviceCharger: null,
        salesDate: null,
        agentId: null,
        agentName: null,
        customerId: null,
        customerName: null,
        rootCompanyName: null,
        industryType: null,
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
      this.dateRangeSalesDate = [];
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
      this.title = "添加销售趋势统计报表";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getStatistic_sales_trend(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改销售趋势统计报表";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateStatistic_sales_trend(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addStatistic_sales_trend(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除销售趋势统计报表编号为"' + ids + '"的数据项？').then(function () {
        return delStatistic_sales_trend(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/statistic_sales_trend/export', {
        ...this.queryParams
      }, `statistic_sales_trend_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
