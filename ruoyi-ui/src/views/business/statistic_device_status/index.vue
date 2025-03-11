<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="统计日期">
                    <el-date-picker
                        v-model="dateRangeStatisticDate"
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
                  <el-form-item label="用气量" prop="gasUse">
                    <el-input
                        v-model="queryParams.gasUse"
                        placeholder="请输入用气量"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="用电量" prop="powerUse">
                    <el-input
                        v-model="queryParams.powerUse"
                        placeholder="请输入用电量"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="运行时长" prop="runningTime">
                    <el-input
                        v-model="queryParams.runningTime"
                        placeholder="请输入运行时长"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="空闲时长" prop="idleTime">
                    <el-input
                        v-model="queryParams.idleTime"
                        placeholder="请输入空闲时长"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="故障时长" prop="faultTime">
                    <el-input
                        v-model="queryParams.faultTime"
                        placeholder="请输入故障时长"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="离线时长" prop="offlineTime">
                    <el-input
                        v-model="queryParams.offlineTime"
                        placeholder="请输入离线时长"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="温度-80℃到-70℃时长" prop="temp1Time">
                    <el-input
                        v-model="queryParams.temp1Time"
                        placeholder="请输入温度-80℃到-70℃时长"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="温度-70℃到-40℃时长" prop="temp2Time">
                    <el-input
                        v-model="queryParams.temp2Time"
                        placeholder="请输入温度-70℃到-40℃时长"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="温度-40℃到-20℃时长" prop="temp3Time">
                    <el-input
                        v-model="queryParams.temp3Time"
                        placeholder="请输入温度-40℃到-20℃时长"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="温度-20℃到0℃时长" prop="temp4Time">
                    <el-input
                        v-model="queryParams.temp4Time"
                        placeholder="请输入温度-20℃到0℃时长"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="温度0℃到10℃时长" prop="temp5Time">
                    <el-input
                        v-model="queryParams.temp5Time"
                        placeholder="请输入温度0℃到10℃时长"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="温度大于10℃时长" prop="temp6Time">
                    <el-input
                        v-model="queryParams.temp6Time"
                        placeholder="请输入温度大于10℃时长"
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
            v-hasPermi="['business:statistic_device_status:add']"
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
            v-hasPermi="['business:statistic_device_status:edit']"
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
            v-hasPermi="['business:statistic_device_status:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['business:statistic_device_status:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="statistic_device_statusList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="统计日期" align="center" prop="statisticDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.statisticDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="代理商编号" align="center" prop="agentId" />
              <el-table-column label="代理商名称" align="center" prop="agentName" />
              <el-table-column label="客户编号" align="center" prop="customerId" />
              <el-table-column label="客户名称" align="center" prop="customerName" />
              <el-table-column label="设备编号" align="center" prop="deviceId" />
              <el-table-column label="设备名称" align="center" prop="deviceName" />
              <el-table-column label="用气量" align="center" prop="gasUse" />
              <el-table-column label="用电量" align="center" prop="powerUse" />
              <el-table-column label="运行时长" align="center" prop="runningTime" />
              <el-table-column label="空闲时长" align="center" prop="idleTime" />
              <el-table-column label="故障时长" align="center" prop="faultTime" />
              <el-table-column label="离线时长" align="center" prop="offlineTime" />
              <el-table-column label="温度-80℃到-70℃时长" align="center" prop="temp1Time" />
              <el-table-column label="温度-70℃到-40℃时长" align="center" prop="temp2Time" />
              <el-table-column label="温度-40℃到-20℃时长" align="center" prop="temp3Time" />
              <el-table-column label="温度-20℃到0℃时长" align="center" prop="temp4Time" />
              <el-table-column label="温度0℃到10℃时长" align="center" prop="temp5Time" />
              <el-table-column label="温度大于10℃时长" align="center" prop="temp6Time" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['business:statistic_device_status:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['business:statistic_device_status:remove']"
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

    <!-- 添加或修改设备状态统计报表对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="统计日期" prop="statisticDate">
                              <el-date-picker clearable
                                              v-model="form.statisticDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择统计日期">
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
                            <el-form-item label="用气量" prop="gasUse">
                              <el-input v-model="form.gasUse" placeholder="请输入用气量" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="用电量" prop="powerUse">
                              <el-input v-model="form.powerUse" placeholder="请输入用电量" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="运行时长" prop="runningTime">
                              <el-input v-model="form.runningTime" placeholder="请输入运行时长" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="空闲时长" prop="idleTime">
                              <el-input v-model="form.idleTime" placeholder="请输入空闲时长" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="故障时长" prop="faultTime">
                              <el-input v-model="form.faultTime" placeholder="请输入故障时长" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="离线时长" prop="offlineTime">
                              <el-input v-model="form.offlineTime" placeholder="请输入离线时长" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="温度-80℃到-70℃时长" prop="temp1Time">
                              <el-input v-model="form.temp1Time" placeholder="请输入温度-80℃到-70℃时长" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="温度-70℃到-40℃时长" prop="temp2Time">
                              <el-input v-model="form.temp2Time" placeholder="请输入温度-70℃到-40℃时长" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="温度-40℃到-20℃时长" prop="temp3Time">
                              <el-input v-model="form.temp3Time" placeholder="请输入温度-40℃到-20℃时长" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="温度-20℃到0℃时长" prop="temp4Time">
                              <el-input v-model="form.temp4Time" placeholder="请输入温度-20℃到0℃时长" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="温度0℃到10℃时长" prop="temp5Time">
                              <el-input v-model="form.temp5Time" placeholder="请输入温度0℃到10℃时长" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="温度大于10℃时长" prop="temp6Time">
                              <el-input v-model="form.temp6Time" placeholder="请输入温度大于10℃时长" />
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
  import { listStatistic_device_status, getStatistic_device_status, delStatistic_device_status, addStatistic_device_status, updateStatistic_device_status } from "@/api/business/statistic_device_status";

  export default {
    name: "Statistic_device_status",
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
        // 设备状态统计报表表格数据
        statistic_device_statusList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 删除标志时间范围
        dateRangeStatisticDate: [],
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        statisticDate: null,
                        agentId: null,
                        agentName: null,
                        customerId: null,
                        customerName: null,
                        deviceId: null,
                        deviceName: null,
                        gasUse: null,
                        powerUse: null,
                        runningTime: null,
                        idleTime: null,
                        faultTime: null,
                        offlineTime: null,
                        temp1Time: null,
                        temp2Time: null,
                        temp3Time: null,
                        temp4Time: null,
                        temp5Time: null,
                        temp6Time: null,
        },
        // 表单参数
        form: {},
        // 表单校验
        rules: {
                        statisticDate: [
                    { required: true, message: "统计日期不能为空", trigger: "blur" }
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
                        deviceId: [
                    { required: true, message: "设备编号不能为空", trigger: "blur" }
                  ],
                        deviceName: [
                    { required: true, message: "设备名称不能为空", trigger: "blur" }
                  ],
                        gasUse: [
                    { required: true, message: "用气量不能为空", trigger: "blur" }
                  ],
                        powerUse: [
                    { required: true, message: "用电量不能为空", trigger: "blur" }
                  ],
                        runningTime: [
                    { required: true, message: "运行时长不能为空", trigger: "blur" }
                  ],
                        idleTime: [
                    { required: true, message: "空闲时长不能为空", trigger: "blur" }
                  ],
                        faultTime: [
                    { required: true, message: "故障时长不能为空", trigger: "blur" }
                  ],
                        offlineTime: [
                    { required: true, message: "离线时长不能为空", trigger: "blur" }
                  ],
                        temp1Time: [
                    { required: true, message: "温度-80℃到-70℃时长不能为空", trigger: "blur" }
                  ],
                        temp2Time: [
                    { required: true, message: "温度-70℃到-40℃时长不能为空", trigger: "blur" }
                  ],
                        temp3Time: [
                    { required: true, message: "温度-40℃到-20℃时长不能为空", trigger: "blur" }
                  ],
                        temp4Time: [
                    { required: true, message: "温度-20℃到0℃时长不能为空", trigger: "blur" }
                  ],
                        temp5Time: [
                    { required: true, message: "温度0℃到10℃时长不能为空", trigger: "blur" }
                  ],
                        temp6Time: [
                    { required: true, message: "温度大于10℃时长不能为空", trigger: "blur" }
                  ],
        }
      };
    },
    created() {
      this.getList();
    },
    methods: {
      /** 查询设备状态统计报表列表 */
      getList() {
        this.loading = true;
        this.queryParams.params = {};
        if (null != this.dateRangeStatisticDate && '' != this.dateRangeStatisticDate) {
          this.queryParams.params["beginStatisticDate"] = this.dateRangeStatisticDate[0];
          this.queryParams.params["endStatisticDate"] = this.dateRangeStatisticDate[1];
        }
        listStatistic_device_status(this.queryParams).then(response => {
          this.statistic_device_statusList = response.rows;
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
                        statisticDate: null,
                        agentId: null,
                        agentName: null,
                        customerId: null,
                        customerName: null,
                        deviceId: null,
                        deviceName: null,
                        gasUse: null,
                        powerUse: null,
                        runningTime: null,
                        idleTime: null,
                        faultTime: null,
                        offlineTime: null,
                        temp1Time: null,
                        temp2Time: null,
                        temp3Time: null,
                        temp4Time: null,
                        temp5Time: null,
                        temp6Time: null,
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
        this.dateRangeStatisticDate = [];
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
        this.title = "添加设备状态统计报表";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getStatistic_device_status(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改设备状态统计报表";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              updateStatistic_device_status(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addStatistic_device_status(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除设备状态统计报表编号为"' + ids + '"的数据项？').then(function() {
          return delStatistic_device_status(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('business/statistic_device_status/export', {
      ...this.queryParams
    }, `statistic_device_status_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
