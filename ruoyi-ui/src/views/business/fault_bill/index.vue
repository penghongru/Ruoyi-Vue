<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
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
                  <el-form-item label="故障状态" prop="status">
                    <el-select v-model="queryParams.status" placeholder="请选择故障状态" clearable>
                      <el-option
                          v-for="dict in dict.type.beta_fault_status"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                      />
                    </el-select>
                  </el-form-item>
                  <el-form-item label="故障开始时间">
                    <el-date-picker
                        v-model="dateRangeStartTime"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="故障结束时间">
                    <el-date-picker
                        v-model="dateRangeEndTime"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="故障持续时间" prop="duration">
                    <el-input
                        v-model="queryParams.duration"
                        placeholder="请输入故障持续时间"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="维修单编号" prop="fixId">
                    <el-input
                        v-model="queryParams.fixId"
                        placeholder="请输入维修单编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="维修单号" prop="fixCode">
                    <el-input
                        v-model="queryParams.fixCode"
                        placeholder="请输入维修单号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="维修类型" prop="fixType">
                    <el-select v-model="queryParams.fixType" placeholder="请选择维修类型" clearable>
                      <el-option
                          v-for="dict in dict.type.beta_fix_type"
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
            v-hasPermi="['business:fault_bill:add']"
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
            v-hasPermi="['business:fault_bill:edit']"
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
            v-hasPermi="['business:fault_bill:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['business:fault_bill:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="fault_billList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="设备编号" align="center" prop="deviceId" />
              <el-table-column label="设备名称" align="center" prop="deviceName" />
              <el-table-column label="代理商编号" align="center" prop="agentId" />
              <el-table-column label="代理商名称" align="center" prop="agentName" />
              <el-table-column label="客户编号" align="center" prop="customerId" />
              <el-table-column label="客户名称" align="center" prop="customerName" />
              <el-table-column label="项目编号" align="center" prop="projectId" />
              <el-table-column label="项目名称" align="center" prop="projectName" />
              <el-table-column label="故障描述" align="center" prop="description" />
              <el-table-column label="故障状态" align="center" prop="status">
                <template slot-scope="scope">
                      <dict-tag :options="dict.type.beta_fault_status" :value="scope.row.status"/>
                </template>
              </el-table-column>
              <el-table-column label="故障开始时间" align="center" prop="startTime" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.startTime, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="故障结束时间" align="center" prop="endTime" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.endTime, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="故障持续时间" align="center" prop="duration" />
              <el-table-column label="故障类型" align="center" prop="type" />
              <el-table-column label="故障图片" align="center" prop="faultImg" width="100">
                <template slot-scope="scope">
                  <image-preview :src="scope.row.faultImg" :width="50" :height="50"/>
                </template>
              </el-table-column>
              <el-table-column label="维修单编号" align="center" prop="fixId" />
              <el-table-column label="维修单号" align="center" prop="fixCode" />
              <el-table-column label="维修类型" align="center" prop="fixType">
                <template slot-scope="scope">
                      <dict-tag :options="dict.type.beta_fix_type" :value="scope.row.fixType"/>
                </template>
              </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['business:fault_bill:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['business:fault_bill:remove']"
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

    <!-- 添加或修改故障管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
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
                            <el-form-item label="项目编号" prop="projectId">
                              <el-input v-model="form.projectId" placeholder="请输入项目编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="项目名称" prop="projectName">
                              <el-input v-model="form.projectName" placeholder="请输入项目名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="故障描述" prop="description">
                              <el-input v-model="form.description" type="textarea" placeholder="请输入内容" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="故障状态" prop="status">
                              <el-select v-model="form.status" placeholder="请选择故障状态">
                                <el-option
                                    v-for="dict in dict.type.beta_fault_status"
                                    :key="dict.value"
                                    :label="dict.label"
                                    :value="dict.value"
                                ></el-option>
                              </el-select>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="故障开始时间" prop="startTime">
                              <el-date-picker clearable
                                              v-model="form.startTime"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择故障开始时间">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="故障结束时间" prop="endTime">
                              <el-date-picker clearable
                                              v-model="form.endTime"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择故障结束时间">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="故障持续时间" prop="duration">
                              <el-input v-model="form.duration" placeholder="请输入故障持续时间" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="故障图片" prop="faultImg">
                              <image-upload v-model="form.faultImg"/>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="维修单编号" prop="fixId">
                              <el-input v-model="form.fixId" placeholder="请输入维修单编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="维修单号" prop="fixCode">
                              <el-input v-model="form.fixCode" placeholder="请输入维修单号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="维修类型" prop="fixType">
                              <el-radio-group v-model="form.fixType">
                                <el-radio
                                    v-for="dict in dict.type.beta_fix_type"
                                    :key="dict.value"
                                    :label="dict.value"
                                >{{dict.label}}</el-radio>
                              </el-radio-group>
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
  import { listFault_bill, getFault_bill, delFault_bill, addFault_bill, updateFault_bill } from "@/api/business/fault_bill";

  export default {
    name: "Fault_bill",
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
        dicts: ['beta_fix_type', 'beta_fault_status'],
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
        // 故障管理表格数据
        fault_billList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 删除标志时间范围
        dateRangeStartTime: [],
        // 删除标志时间范围
        dateRangeEndTime: [],
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        deviceId: null,
                        deviceName: null,
                        agentId: null,
                        agentName: null,
                        customerId: null,
                        customerName: null,
                        projectId: null,
                        projectName: null,
                        description: null,
                        status: null,
                        startTime: null,
                        endTime: null,
                        duration: null,
                        type: null,
                        faultImg: null,
                        fixId: null,
                        fixCode: null,
                        fixType: null,
        },
        // 表单参数
        form: {},
        // 表单校验
        rules: {
                        deviceId: [
                    { required: true, message: "设备编号不能为空", trigger: "blur" }
                  ],
                        deviceName: [
                    { required: true, message: "设备名称不能为空", trigger: "blur" }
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
                        projectId: [
                    { required: true, message: "项目编号不能为空", trigger: "blur" }
                  ],
                        projectName: [
                    { required: true, message: "项目名称不能为空", trigger: "blur" }
                  ],
                        description: [
                    { required: true, message: "故障描述不能为空", trigger: "blur" }
                  ],
                        status: [
                    { required: true, message: "故障状态不能为空", trigger: "change" }
                  ],
                        startTime: [
                    { required: true, message: "故障开始时间不能为空", trigger: "blur" }
                  ],
                        endTime: [
                    { required: true, message: "故障结束时间不能为空", trigger: "blur" }
                  ],
                        duration: [
                    { required: true, message: "故障持续时间不能为空", trigger: "blur" }
                  ],
                        type: [
                    { required: true, message: "故障类型不能为空", trigger: "change" }
                  ],
                        faultImg: [
                    { required: true, message: "故障图片不能为空", trigger: "blur" }
                  ],
                        fixId: [
                    { required: true, message: "维修单编号不能为空", trigger: "blur" }
                  ],
                        fixCode: [
                    { required: true, message: "维修单号不能为空", trigger: "blur" }
                  ],
                        fixType: [
                    { required: true, message: "维修类型不能为空", trigger: "change" }
                  ],
        }
      };
    },
    created() {
      this.getList();
    },
    methods: {
      /** 查询故障管理列表 */
      getList() {
        this.loading = true;
        this.queryParams.params = {};
        if (null != this.dateRangeStartTime && '' != this.dateRangeStartTime) {
          this.queryParams.params["beginStartTime"] = this.dateRangeStartTime[0];
          this.queryParams.params["endStartTime"] = this.dateRangeStartTime[1];
        }
        if (null != this.dateRangeEndTime && '' != this.dateRangeEndTime) {
          this.queryParams.params["beginEndTime"] = this.dateRangeEndTime[0];
          this.queryParams.params["endEndTime"] = this.dateRangeEndTime[1];
        }
        listFault_bill(this.queryParams).then(response => {
          this.fault_billList = response.rows;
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
                        deviceId: null,
                        deviceName: null,
                        agentId: null,
                        agentName: null,
                        customerId: null,
                        customerName: null,
                        projectId: null,
                        projectName: null,
                        description: null,
                        status: null,
                        startTime: null,
                        endTime: null,
                        duration: null,
                        type: null,
                        faultImg: null,
                        fixId: null,
                        fixCode: null,
                        fixType: null,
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
        this.dateRangeStartTime = [];
        this.dateRangeEndTime = [];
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
        this.title = "添加故障管理";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getFault_bill(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改故障管理";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              updateFault_bill(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addFault_bill(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除故障管理编号为"' + ids + '"的数据项？').then(function() {
          return delFault_bill(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('business/fault_bill/export', {
      ...this.queryParams
    }, `fault_bill_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
