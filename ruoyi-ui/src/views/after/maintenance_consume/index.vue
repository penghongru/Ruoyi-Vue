<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="故障单编号" prop="faultBillId">
                    <el-input
                        v-model="queryParams.faultBillId"
                        placeholder="请输入故障单编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="故障单号" prop="faultBillCode">
                    <el-input
                        v-model="queryParams.faultBillCode"
                        placeholder="请输入故障单号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="维修单编号" prop="repairBillId">
                    <el-input
                        v-model="queryParams.repairBillId"
                        placeholder="请输入维修单编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="维修单号" prop="repairBillCode">
                    <el-input
                        v-model="queryParams.repairBillCode"
                        placeholder="请输入维修单号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="项目编号" prop="projectId">
                    <el-input
                        v-model="queryParams.projectId"
                        placeholder="请输入项目编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="项目名称" prop="projectName">
                    <el-input
                        v-model="queryParams.projectName"
                        placeholder="请输入项目名称"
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
                  <el-form-item label="客户联系人" prop="customerContract">
                    <el-input
                        v-model="queryParams.customerContract"
                        placeholder="请输入客户联系人"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="客户联系电话" prop="customerPhone">
                    <el-input
                        v-model="queryParams.customerPhone"
                        placeholder="请输入客户联系电话"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="报修时间">
                    <el-date-picker
                        v-model="dateRangeRepairDate"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="配件编号" prop="partCode">
                    <el-input
                        v-model="queryParams.partCode"
                        placeholder="请输入配件编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="配件名称" prop="partName">
                    <el-input
                        v-model="queryParams.partName"
                        placeholder="请输入配件名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="配件数量" prop="partNum">
                    <el-input
                        v-model="queryParams.partNum"
                        placeholder="请输入配件数量"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="配件金额" prop="partAmount">
                    <el-input
                        v-model="queryParams.partAmount"
                        placeholder="请输入配件金额"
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
            v-hasPermi="['after:maintenance_consume:add']"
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
            v-hasPermi="['after:maintenance_consume:edit']"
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
            v-hasPermi="['after:maintenance_consume:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['after:maintenance_consume:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="maintenance_consumeList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="故障单编号" align="center" prop="faultBillId" />
              <el-table-column label="故障单号" align="center" prop="faultBillCode" />
              <el-table-column label="维修单编号" align="center" prop="repairBillId" />
              <el-table-column label="维修单号" align="center" prop="repairBillCode" />
              <el-table-column label="项目编号" align="center" prop="projectId" />
              <el-table-column label="项目名称" align="center" prop="projectName" />
              <el-table-column label="设备编号" align="center" prop="deviceId" />
              <el-table-column label="设备名称" align="center" prop="deviceName" />
              <el-table-column label="代理商编号" align="center" prop="agentId" />
              <el-table-column label="代理商名称" align="center" prop="agentName" />
              <el-table-column label="客户编号" align="center" prop="customerId" />
              <el-table-column label="客户名称" align="center" prop="customerName" />
              <el-table-column label="客户联系人" align="center" prop="customerContract" />
              <el-table-column label="客户联系电话" align="center" prop="customerPhone" />
              <el-table-column label="报修时间" align="center" prop="repairDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.repairDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="配件编号" align="center" prop="partCode" />
              <el-table-column label="配件名称" align="center" prop="partName" />
              <el-table-column label="配件数量" align="center" prop="partNum" />
              <el-table-column label="配件金额" align="center" prop="partAmount" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['after:maintenance_consume:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['after:maintenance_consume:remove']"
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

    <!-- 添加或修改维保耗材对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="故障单编号" prop="faultBillId">
                              <el-input v-model="form.faultBillId" placeholder="请输入故障单编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="故障单号" prop="faultBillCode">
                              <el-input v-model="form.faultBillCode" placeholder="请输入故障单号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="维修单编号" prop="repairBillId">
                              <el-input v-model="form.repairBillId" placeholder="请输入维修单编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="维修单号" prop="repairBillCode">
                              <el-input v-model="form.repairBillCode" placeholder="请输入维修单号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="项目编号" prop="projectId">
                              <el-input v-model="form.projectId" placeholder="请输入项目编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="项目名称" prop="projectName">
                              <el-input v-model="form.projectName" placeholder="请输入项目名称" />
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
                            <el-form-item label="客户联系人" prop="customerContract">
                              <el-input v-model="form.customerContract" placeholder="请输入客户联系人" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="客户联系电话" prop="customerPhone">
                              <el-input v-model="form.customerPhone" placeholder="请输入客户联系电话" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="报修时间" prop="repairDate">
                              <el-date-picker clearable
                                              v-model="form.repairDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择报修时间">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="配件编号" prop="partCode">
                              <el-input v-model="form.partCode" placeholder="请输入配件编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="配件名称" prop="partName">
                              <el-input v-model="form.partName" placeholder="请输入配件名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="配件数量" prop="partNum">
                              <el-input v-model="form.partNum" placeholder="请输入配件数量" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="配件金额" prop="partAmount">
                              <el-input v-model="form.partAmount" placeholder="请输入配件金额" />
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
  import { listMaintenance_consume, getMaintenance_consume, delMaintenance_consume, addMaintenance_consume, updateMaintenance_consume } from "@/api/after/maintenance_consume";

  export default {
    name: "Maintenance_consume",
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
        // 维保耗材表格数据
        maintenance_consumeList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 配件金额时间范围
        dateRangeRepairDate: [],
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        faultBillId: null,
                        faultBillCode: null,
                        repairBillId: null,
                        repairBillCode: null,
                        projectId: null,
                        projectName: null,
                        deviceId: null,
                        deviceName: null,
                        agentId: null,
                        agentName: null,
                        customerId: null,
                        customerName: null,
                        customerContract: null,
                        customerPhone: null,
                        repairDate: null,
                        partCode: null,
                        partName: null,
                        partNum: null,
                        partAmount: null,
        },
        // 表单参数
        form: {},
        // 表单校验
        rules: {
        }
      };
    },
    created() {
      this.getList();
    },
    methods: {
      /** 查询维保耗材列表 */
      getList() {
        this.loading = true;
        this.queryParams.params = {};
        if (null != this.dateRangeRepairDate && '' != this.dateRangeRepairDate) {
          this.queryParams.params["beginRepairDate"] = this.dateRangeRepairDate[0];
          this.queryParams.params["endRepairDate"] = this.dateRangeRepairDate[1];
        }
        listMaintenance_consume(this.queryParams).then(response => {
          this.maintenance_consumeList = response.rows;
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
                        faultBillId: null,
                        faultBillCode: null,
                        repairBillId: null,
                        repairBillCode: null,
                        projectId: null,
                        projectName: null,
                        deviceId: null,
                        deviceName: null,
                        agentId: null,
                        agentName: null,
                        customerId: null,
                        customerName: null,
                        customerContract: null,
                        customerPhone: null,
                        repairDate: null,
                        partCode: null,
                        partName: null,
                        partNum: null,
                        partAmount: null,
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
        this.dateRangeRepairDate = [];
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
        this.title = "添加维保耗材";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getMaintenance_consume(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改维保耗材";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              updateMaintenance_consume(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addMaintenance_consume(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除维保耗材编号为"' + ids + '"的数据项？').then(function() {
          return delMaintenance_consume(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('after/maintenance_consume/export', {
      ...this.queryParams
    }, `maintenance_consume_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
