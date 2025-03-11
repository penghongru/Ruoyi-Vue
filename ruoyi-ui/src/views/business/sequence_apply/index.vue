<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="申请单号" prop="code">
                    <el-input
                        v-model="queryParams.code"
                        placeholder="请输入申请单号"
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
                  <el-form-item label="识别号" prop="identifyCode">
                    <el-input
                        v-model="queryParams.identifyCode"
                        placeholder="请输入识别号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="序列号" prop="sequenceCode">
                    <el-input
                        v-model="queryParams.sequenceCode"
                        placeholder="请输入序列号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="状态" prop="status">
                    <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
                      <el-option
                          v-for="dict in dict.type.beta_sequence_apply_status"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                      />
                    </el-select>
                  </el-form-item>
                  <el-form-item label="回复时间">
                    <el-date-picker
                        v-model="dateRangeReplyDate"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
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
            v-hasPermi="['business:sequence_apply:add']"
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
            v-hasPermi="['business:sequence_apply:edit']"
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
            v-hasPermi="['business:sequence_apply:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['business:sequence_apply:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="sequence_applyList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="申请单号" align="center" prop="code" />
              <el-table-column label="客户编号" align="center" prop="customerId" />
              <el-table-column label="客户名称" align="center" prop="customerName" />
              <el-table-column label="设备编号" align="center" prop="deviceId" />
              <el-table-column label="设备名称" align="center" prop="deviceName" />
              <el-table-column label="识别号" align="center" prop="identifyCode" />
              <el-table-column label="序列号" align="center" prop="sequenceCode" />
              <el-table-column label="状态" align="center" prop="status">
                <template slot-scope="scope">
                      <dict-tag :options="dict.type.beta_sequence_apply_status" :value="scope.row.status"/>
                </template>
              </el-table-column>
              <el-table-column label="回复时间" align="center" prop="replyDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.replyDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['business:sequence_apply:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['business:sequence_apply:remove']"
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

    <!-- 添加或修改序列号申请对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="申请单号" prop="code">
                              <el-input v-model="form.code" placeholder="请输入申请单号" />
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
                            <el-form-item label="识别号" prop="identifyCode">
                              <el-input v-model="form.identifyCode" placeholder="请输入识别号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="序列号" prop="sequenceCode">
                              <el-input v-model="form.sequenceCode" placeholder="请输入序列号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="状态" prop="status">
                              <el-select v-model="form.status" placeholder="请选择状态">
                                <el-option
                                    v-for="dict in dict.type.beta_sequence_apply_status"
                                    :key="dict.value"
                                    :label="dict.label"
                                    :value="dict.value"
                                ></el-option>
                              </el-select>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="回复时间" prop="replyDate">
                              <el-date-picker clearable
                                              v-model="form.replyDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择回复时间">
                              </el-date-picker>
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
  import { listSequence_apply, getSequence_apply, delSequence_apply, addSequence_apply, updateSequence_apply } from "@/api/business/sequence_apply";

  export default {
    name: "Sequence_apply",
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
        dicts: ['beta_sequence_apply_status'],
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
        // 序列号申请表格数据
        sequence_applyList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 删除标志时间范围
        dateRangeReplyDate: [],
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        code: null,
                        customerId: null,
                        customerName: null,
                        deviceId: null,
                        deviceName: null,
                        identifyCode: null,
                        sequenceCode: null,
                        status: null,
                        replyDate: null,
        },
        // 表单参数
        form: {},
        // 表单校验
        rules: {
                        code: [
                    { required: true, message: "申请单号不能为空", trigger: "blur" }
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
                        identifyCode: [
                    { required: true, message: "识别号不能为空", trigger: "blur" }
                  ],
                        status: [
                    { required: true, message: "状态不能为空", trigger: "change" }
                  ],
        }
      };
    },
    created() {
      this.getList();
    },
    methods: {
      /** 查询序列号申请列表 */
      getList() {
        this.loading = true;
        this.queryParams.params = {};
        if (null != this.dateRangeReplyDate && '' != this.dateRangeReplyDate) {
          this.queryParams.params["beginReplyDate"] = this.dateRangeReplyDate[0];
          this.queryParams.params["endReplyDate"] = this.dateRangeReplyDate[1];
        }
        listSequence_apply(this.queryParams).then(response => {
          this.sequence_applyList = response.rows;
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
                        customerId: null,
                        customerName: null,
                        deviceId: null,
                        deviceName: null,
                        identifyCode: null,
                        sequenceCode: null,
                        status: null,
                        replyDate: null,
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
        this.dateRangeReplyDate = [];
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
        this.title = "添加序列号申请";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getSequence_apply(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改序列号申请";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              updateSequence_apply(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addSequence_apply(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除序列号申请编号为"' + ids + '"的数据项？').then(function() {
          return delSequence_apply(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('business/sequence_apply/export', {
      ...this.queryParams
    }, `sequence_apply_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
