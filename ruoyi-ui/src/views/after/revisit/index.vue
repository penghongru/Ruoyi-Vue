<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="回访巡检保养编号" prop="code">
                    <el-input
                        v-model="queryParams.code"
                        placeholder="请输入回访巡检保养编号"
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
                  <el-form-item label="回访人编号" prop="visitorId">
                    <el-input
                        v-model="queryParams.visitorId"
                        placeholder="请输入回访人编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="回访人名称" prop="visitorName">
                    <el-input
                        v-model="queryParams.visitorName"
                        placeholder="请输入回访人名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="联系方式" prop="contact">
                    <el-input
                        v-model="queryParams.contact"
                        placeholder="请输入联系方式"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="回访/巡检" prop="type">
                    <el-select v-model="queryParams.type" placeholder="请选择回访/巡检" clearable>
                      <el-option
                          v-for="dict in dict.type.beta_revisit_type"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                      />
                    </el-select>
                  </el-form-item>
                  <el-form-item label="回访方式" prop="visitMethod">
                    <el-select v-model="queryParams.visitMethod" placeholder="请选择回访方式" clearable>
                      <el-option
                          v-for="dict in dict.type.beta_revisit_method"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                      />
                    </el-select>
                  </el-form-item>
                  <el-form-item label="回访时间">
                    <el-date-picker
                        v-model="dateRangeVisitDate"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="客户评价" prop="customerRate">
                    <el-input
                        v-model="queryParams.customerRate"
                        placeholder="请输入客户评价"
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
            v-hasPermi="['after:revisit:add']"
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
            v-hasPermi="['after:revisit:edit']"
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
            v-hasPermi="['after:revisit:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['after:revisit:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="revisitList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="回访巡检保养编号" align="center" prop="code" />
              <el-table-column label="客户编号" align="center" prop="customerId" />
              <el-table-column label="客户名称" align="center" prop="customerName" />
              <el-table-column label="回访人编号" align="center" prop="visitorId" />
              <el-table-column label="回访人名称" align="center" prop="visitorName" />
              <el-table-column label="联系方式" align="center" prop="contact" />
              <el-table-column label="回访/巡检" align="center" prop="type">
                <template slot-scope="scope">
                      <dict-tag :options="dict.type.beta_revisit_type" :value="scope.row.type"/>
                </template>
              </el-table-column>
              <el-table-column label="回访方式" align="center" prop="visitMethod">
                <template slot-scope="scope">
                      <dict-tag :options="dict.type.beta_revisit_method" :value="scope.row.visitMethod"/>
                </template>
              </el-table-column>
              <el-table-column label="回访时间" align="center" prop="visitDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.visitDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="回访描述" align="center" prop="description" />
              <el-table-column label="客户评价" align="center" prop="customerRate" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['after:revisit:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['after:revisit:remove']"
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

    <!-- 添加或修改回访巡检保养对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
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
                            <el-form-item label="回访人编号" prop="visitorId">
                              <el-input v-model="form.visitorId" placeholder="请输入回访人编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="回访人名称" prop="visitorName">
                              <el-input v-model="form.visitorName" placeholder="请输入回访人名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="联系方式" prop="contact">
                              <el-input v-model="form.contact" placeholder="请输入联系方式" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="回访/巡检" prop="type">
                              <el-select v-model="form.type" placeholder="请选择回访/巡检">
                                <el-option
                                    v-for="dict in dict.type.beta_revisit_type"
                                    :key="dict.value"
                                    :label="dict.label"
                                    :value="dict.value"
                                ></el-option>
                              </el-select>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="回访方式" prop="visitMethod">
                              <el-select v-model="form.visitMethod" placeholder="请选择回访方式">
                                <el-option
                                    v-for="dict in dict.type.beta_revisit_method"
                                    :key="dict.value"
                                    :label="dict.label"
                                    :value="dict.value"
                                ></el-option>
                              </el-select>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="回访时间" prop="visitDate">
                              <el-date-picker clearable
                                              v-model="form.visitDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择回访时间">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="回访描述" prop="description">
                              <el-input v-model="form.description" type="textarea" placeholder="请输入内容" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="客户评价" prop="customerRate">
                              <el-input v-model="form.customerRate" placeholder="请输入客户评价" />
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
  import { listRevisit, getRevisit, delRevisit, addRevisit, updateRevisit } from "@/api/after/revisit";

  export default {
    name: "Revisit",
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
        dicts: ['beta_revisit_type', 'beta_revisit_method'],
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
        // 回访巡检保养表格数据
        revisitList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 客户评价时间范围
        dateRangeVisitDate: [],
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        code: null,
                        customerId: null,
                        customerName: null,
                        visitorId: null,
                        visitorName: null,
                        contact: null,
                        type: null,
                        visitMethod: null,
                        visitDate: null,
                        description: null,
                        customerRate: null,
        },
        // 表单参数
        form: {},
        // 表单校验
        rules: {
                        customerId: [
                    { required: true, message: "客户编号不能为空", trigger: "blur" }
                  ],
                        customerName: [
                    { required: true, message: "客户名称不能为空", trigger: "blur" }
                  ],
                        visitorId: [
                    { required: true, message: "回访人编号不能为空", trigger: "blur" }
                  ],
                        visitorName: [
                    { required: true, message: "回访人名称不能为空", trigger: "blur" }
                  ],
                        contact: [
                    { required: true, message: "联系方式不能为空", trigger: "blur" }
                  ],
                        type: [
                    { required: true, message: "回访/巡检不能为空", trigger: "change" }
                  ],
                        visitMethod: [
                    { required: true, message: "回访方式不能为空", trigger: "change" }
                  ],
                        description: [
                    { required: true, message: "回访描述不能为空", trigger: "blur" }
                  ],
        }
      };
    },
    created() {
      this.getList();
    },
    methods: {
      /** 查询回访巡检保养列表 */
      getList() {
        this.loading = true;
        this.queryParams.params = {};
        if (null != this.dateRangeVisitDate && '' != this.dateRangeVisitDate) {
          this.queryParams.params["beginVisitDate"] = this.dateRangeVisitDate[0];
          this.queryParams.params["endVisitDate"] = this.dateRangeVisitDate[1];
        }
        listRevisit(this.queryParams).then(response => {
          this.revisitList = response.rows;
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
                        visitorId: null,
                        visitorName: null,
                        contact: null,
                        type: null,
                        visitMethod: null,
                        visitDate: null,
                        description: null,
                        customerRate: null,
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
        this.dateRangeVisitDate = [];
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
        this.title = "添加回访巡检保养";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getRevisit(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改回访巡检保养";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              updateRevisit(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addRevisit(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除回访巡检保养编号为"' + ids + '"的数据项？').then(function() {
          return delRevisit(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('after/revisit/export', {
      ...this.queryParams
    }, `revisit_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
