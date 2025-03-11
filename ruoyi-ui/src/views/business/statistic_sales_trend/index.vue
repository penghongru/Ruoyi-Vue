<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="销售单号" prop="code">
                    <el-input
                        v-model="queryParams.code"
                        placeholder="请输入销售单号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="设备编号" prop="deviceId">
                    <el-input
                        v-model="queryParams.deviceId"
                        placeholder="请输入设备编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="设备名称" prop="deviceName">
                    <el-input
                        v-model="queryParams.deviceName"
                        placeholder="请输入设备名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="设备型号" prop="deviceModel">
                    <el-input
                        v-model="queryParams.deviceModel"
                        placeholder="请输入设备型号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="设备地址" prop="deviceAddress">
                    <el-input
                        v-model="queryParams.deviceAddress"
                        placeholder="请输入设备地址"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="销售类型" prop="salesType">
                    <el-select v-model="queryParams.salesType" placeholder="请选择销售类型" clearable>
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
                        placeholder="请输入销售人员编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="销售人员名称" prop="salesName">
                    <el-input
                        v-model="queryParams.salesName"
                        placeholder="请输入销售人员名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="销售金额" prop="salesAmount">
                    <el-input
                        v-model="queryParams.salesAmount"
                        placeholder="请输入销售金额"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="设备负责人" prop="deviceCharger">
                    <el-input
                        v-model="queryParams.deviceCharger"
                        placeholder="请输入设备负责人"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="销售时间">
                    <el-date-picker
                        v-model="dateRangeSalesDate"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="代理商编号" prop="agentId">
                    <el-input
                        v-model="queryParams.agentId"
                        placeholder="请输入代理商编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="代理商名称" prop="agentName">
                    <el-input
                        v-model="queryParams.agentName"
                        placeholder="请输入代理商名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="客户编号" prop="customerId">
                    <el-input
                        v-model="queryParams.customerId"
                        placeholder="请输入客户编号"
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
                  <el-form-item label="总公司名称" prop="rootCompanyName">
                    <el-input
                        v-model="queryParams.rootCompanyName"
                        placeholder="请输入总公司名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="行业类型" prop="industryType">
                    <el-select v-model="queryParams.industryType" placeholder="请选择行业类型" clearable>
                      <el-option
                          v-for="dict in dict.type.beta_custoemr_industry"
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
            v-hasPermi="['business:statistic_sales_trend:add']"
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
            v-hasPermi="['business:statistic_sales_trend:edit']"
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
            v-hasPermi="['business:statistic_sales_trend:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['business:statistic_sales_trend:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="statistic_sales_trendList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="销售单号" align="center" prop="code" />
              <el-table-column label="设备编号" align="center" prop="deviceId" />
              <el-table-column label="设备名称" align="center" prop="deviceName" />
              <el-table-column label="设备型号" align="center" prop="deviceModel" />
              <el-table-column label="设备地址" align="center" prop="deviceAddress" />
              <el-table-column label="销售类型" align="center" prop="salesType">
                <template slot-scope="scope">
                      <dict-tag :options="dict.type.beta_device_sales_type" :value="scope.row.salesType"/>
                </template>
              </el-table-column>
              <el-table-column label="销售人员编号" align="center" prop="salesId" />
              <el-table-column label="销售人员名称" align="center" prop="salesName" />
              <el-table-column label="销售金额" align="center" prop="salesAmount" />
              <el-table-column label="设备负责人" align="center" prop="deviceCharger" />
              <el-table-column label="销售时间" align="center" prop="salesDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.salesDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="代理商编号" align="center" prop="agentId" />
              <el-table-column label="代理商名称" align="center" prop="agentName" />
              <el-table-column label="客户编号" align="center" prop="customerId" />
              <el-table-column label="客户名称" align="center" prop="customerName" />
              <el-table-column label="总公司名称" align="center" prop="rootCompanyName" />
              <el-table-column label="行业类型" align="center" prop="industryType">
                <template slot-scope="scope">
                      <dict-tag :options="dict.type.beta_custoemr_industry" :value="scope.row.industryType"/>
                </template>
              </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['business:statistic_sales_trend:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['business:statistic_sales_trend:remove']"
          >删除</el-button>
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

    <!-- 添加或修改销售趋势统计报表对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="销售单号" prop="code">
                              <el-input v-model="form.code" placeholder="请输入销售单号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="设备编号" prop="deviceId">
                              <el-input v-model="form.deviceId" placeholder="请输入设备编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="设备名称" prop="deviceName">
                              <el-input v-model="form.deviceName" placeholder="请输入设备名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="设备型号" prop="deviceModel">
                              <el-input v-model="form.deviceModel" placeholder="请输入设备型号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="设备地址" prop="deviceAddress">
                              <el-input v-model="form.deviceAddress" placeholder="请输入设备地址" />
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
                              <el-input v-model="form.salesId" placeholder="请输入销售人员编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="销售人员名称" prop="salesName">
                              <el-input v-model="form.salesName" placeholder="请输入销售人员名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="销售金额" prop="salesAmount">
                              <el-input v-model="form.salesAmount" placeholder="请输入销售金额" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="设备负责人" prop="deviceCharger">
                              <el-input v-model="form.deviceCharger" placeholder="请输入设备负责人" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="销售时间" prop="salesDate">
                              <el-date-picker clearable
                                              v-model="form.salesDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择销售时间">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="代理商编号" prop="agentId">
                              <el-input v-model="form.agentId" placeholder="请输入代理商编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="代理商名称" prop="agentName">
                              <el-input v-model="form.agentName" placeholder="请输入代理商名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="客户编号" prop="customerId">
                              <el-input v-model="form.customerId" placeholder="请输入客户编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="客户名称" prop="customerName">
                              <el-input v-model="form.customerName" placeholder="请输入客户名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="总公司名称" prop="rootCompanyName">
                              <el-input v-model="form.rootCompanyName" placeholder="请输入总公司名称" />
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
                              <el-input v-model="form.delFlag" placeholder="请输入删除标志" />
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
  import { listStatistic_sales_trend, getStatistic_sales_trend, delStatistic_sales_trend, addStatistic_sales_trend, updateStatistic_sales_trend } from "@/api/business/statistic_sales_trend";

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
        rules: {
                        code: [
                    { required: true, message: "销售单号不能为空", trigger: "blur" }
                  ],
                        deviceId: [
                    { required: true, message: "设备编号不能为空", trigger: "blur" }
                  ],
                        deviceName: [
                    { required: true, message: "设备名称不能为空", trigger: "blur" }
                  ],
                        deviceModel: [
                    { required: true, message: "设备型号不能为空", trigger: "blur" }
                  ],
                        deviceAddress: [
                    { required: true, message: "设备地址不能为空", trigger: "blur" }
                  ],
                        salesType: [
                    { required: true, message: "销售类型不能为空", trigger: "change" }
                  ],
                        salesId: [
                    { required: true, message: "销售人员编号不能为空", trigger: "blur" }
                  ],
                        salesName: [
                    { required: true, message: "销售人员名称不能为空", trigger: "blur" }
                  ],
                        salesAmount: [
                    { required: true, message: "销售金额不能为空", trigger: "blur" }
                  ],
                        deviceCharger: [
                    { required: true, message: "设备负责人不能为空", trigger: "blur" }
                  ],
                        agentId: [
                    { required: true, message: "代理商编号不能为空", trigger: "blur" }
                  ],
                        agentName: [
                    { required: true, message: "代理商名称不能为空", trigger: "blur" }
                  ],
                        customerId: [
                    { required: true, message: "客户编号不能为空", trigger: "blur" }
                  ],
                        customerName: [
                    { required: true, message: "客户名称不能为空", trigger: "blur" }
                  ],
        }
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
        this.single = selection.length!==1
        this.multiple = !selection.length
      },
      onRowClick(row){
        if (!this.singleSelect) {
          return;
        }
        this.$emit('onSingleSelect',row)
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
        this.$modal.confirm('是否确认删除销售趋势统计报表编号为"' + ids + '"的数据项？').then(function() {
          return delStatistic_sales_trend(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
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
