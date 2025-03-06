<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="水分检测结果" prop="moistureResult">
                    <el-input
                        v-model="queryParams.moistureResult"
                        placeholder="请输入水分检测结果"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="呕吐毒素检测结果" prop="vomitResult">
                    <el-input
                        v-model="queryParams.vomitResult"
                        placeholder="请输入呕吐毒素检测结果"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="霉变检测结果" prop="mildewResult">
                    <el-input
                        v-model="queryParams.mildewResult"
                        placeholder="请输入霉变检测结果"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="赤霉素毒素检测结果" prop="gibberellinsResult">
                    <el-input
                        v-model="queryParams.gibberellinsResult"
                        placeholder="请输入赤霉素毒素检测结果"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="质量检测人" prop="checkPerson">
                    <el-input
                        v-model="queryParams.checkPerson"
                        placeholder="请输入质量检测人"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="质量检测单位编号" prop="checkCompanyId">
                    <el-input
                        v-model="queryParams.checkCompanyId"
                        placeholder="请输入质量检测单位编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="质量检测单位名称" prop="checkCompanyName">
                    <el-input
                        v-model="queryParams.checkCompanyName"
                        placeholder="请输入质量检测单位名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="质量检测日期">
                    <el-date-picker
                        v-model="dateRangeCheckDate"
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
            v-hasPermi="['transport:container_quality:add']"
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
            v-hasPermi="['transport:container_quality:edit']"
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
            v-hasPermi="['transport:container_quality:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['transport:container_quality:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="container_qualityList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="集装箱号,逗号分隔" align="center" prop="containerCodes" />
              <el-table-column label="水分检测结果" align="center" prop="moistureResult" />
              <el-table-column label="呕吐毒素检测结果" align="center" prop="vomitResult" />
              <el-table-column label="霉变检测结果" align="center" prop="mildewResult" />
              <el-table-column label="赤霉素毒素检测结果" align="center" prop="gibberellinsResult" />
              <el-table-column label="其他质量检测结果信息" align="center" prop="extResultInfo" />
              <el-table-column label="质量检测人" align="center" prop="checkPerson" />
              <el-table-column label="质量检测类型" align="center" prop="checkType" />
              <el-table-column label="质量检测单位编号" align="center" prop="checkCompanyId" />
              <el-table-column label="质量检测单位名称" align="center" prop="checkCompanyName" />
              <el-table-column label="质量检测日期" align="center" prop="checkDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.checkDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['transport:container_quality:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['transport:container_quality:remove']"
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

    <!-- 添加或修改集装箱质检对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="24">
                            <el-form-item label="集装箱号,逗号分隔" prop="containerCodes">
                              <el-input v-model="form.containerCodes" type="textarea" placeholder="请输入内容" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="水分检测结果" prop="moistureResult">
                              <el-input v-model="form.moistureResult" placeholder="请输入水分检测结果" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="呕吐毒素检测结果" prop="vomitResult">
                              <el-input v-model="form.vomitResult" placeholder="请输入呕吐毒素检测结果" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="霉变检测结果" prop="mildewResult">
                              <el-input v-model="form.mildewResult" placeholder="请输入霉变检测结果" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="赤霉素毒素检测结果" prop="gibberellinsResult">
                              <el-input v-model="form.gibberellinsResult" placeholder="请输入赤霉素毒素检测结果" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="其他质量检测结果信息" prop="extResultInfo">
                              <el-input v-model="form.extResultInfo" type="textarea" placeholder="请输入内容" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="质量检测人" prop="checkPerson">
                              <el-input v-model="form.checkPerson" placeholder="请输入质量检测人" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="质量检测单位编号" prop="checkCompanyId">
                              <el-input v-model="form.checkCompanyId" placeholder="请输入质量检测单位编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="质量检测单位名称" prop="checkCompanyName">
                              <el-input v-model="form.checkCompanyName" placeholder="请输入质量检测单位名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="质量检测日期" prop="checkDate">
                              <el-date-picker clearable
                                              v-model="form.checkDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择质量检测日期">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="备注" prop="remark">
                              <el-input v-model="form.remark" placeholder="请输入备注" />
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
  import { listContainer_quality, getContainer_quality, delContainer_quality, addContainer_quality, updateContainer_quality } from "@/api/transport/container_quality";

  export default {
    name: "Container_quality",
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
        // 集装箱质检表格数据
        container_qualityList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 删除标志时间范围
        dateRangeCheckDate: [],
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        containerCodes: null,
                        moistureResult: null,
                        vomitResult: null,
                        mildewResult: null,
                        gibberellinsResult: null,
                        extResultInfo: null,
                        checkPerson: null,
                        checkType: null,
                        checkCompanyId: null,
                        checkCompanyName: null,
                        checkDate: null,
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
      /** 查询集装箱质检列表 */
      getList() {
        this.loading = true;
        this.queryParams.params = {};
        if (null != this.dateRangeCheckDate && '' != this.dateRangeCheckDate) {
          this.queryParams.params["beginCheckDate"] = this.dateRangeCheckDate[0];
          this.queryParams.params["endCheckDate"] = this.dateRangeCheckDate[1];
        }
        listContainer_quality(this.queryParams).then(response => {
          this.container_qualityList = response.rows;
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
                        containerCodes: null,
                        moistureResult: null,
                        vomitResult: null,
                        mildewResult: null,
                        gibberellinsResult: null,
                        extResultInfo: null,
                        checkPerson: null,
                        checkType: null,
                        checkCompanyId: null,
                        checkCompanyName: null,
                        checkDate: null,
                        remark: null,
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
        this.dateRangeCheckDate = [];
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
        this.title = "添加集装箱质检";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getContainer_quality(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改集装箱质检";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              updateContainer_quality(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addContainer_quality(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除集装箱质检编号为"' + ids + '"的数据项？').then(function() {
          return delContainer_quality(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('transport/container_quality/export', {
      ...this.queryParams
    }, `container_quality_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
