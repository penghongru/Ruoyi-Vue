<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="集装箱id" prop="containerId">
                    <el-input
                        v-model="queryParams.containerId"
                        placeholder="请输入集装箱id"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="集装箱编号" prop="containerNo">
                    <el-input
                        v-model="queryParams.containerNo"
                        placeholder="请输入集装箱编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="异常说明" prop="exceptionTitle">
                    <el-input
                        v-model="queryParams.exceptionTitle"
                        placeholder="请输入异常说明"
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
            v-hasPermi="['business:container_exception:add']"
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
            v-hasPermi="['business:container_exception:edit']"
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
            v-hasPermi="['business:container_exception:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['business:container_exception:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="container_exceptionList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="集装箱异常ID" align="center" prop="containerExceptionId" />
              <el-table-column label="集装箱id" align="center" prop="containerId" />
              <el-table-column label="集装箱编号" align="center" prop="containerNo" />
              <el-table-column label="异常说明" align="center" prop="exceptionTitle" />
              <el-table-column label="异常状态: 0-未处理;1-已处理;" align="center" prop="exceptionStatus" />
              <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['business:container_exception:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['business:container_exception:remove']"
          >删除</el-button>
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

    <!-- 添加或修改集装箱异常对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="集装箱id" prop="containerId">
                              <el-input v-model="form.containerId" placeholder="请输入集装箱id" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="集装箱编号" prop="containerNo">
                              <el-input v-model="form.containerNo" placeholder="请输入集装箱编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="异常说明" prop="exceptionTitle">
                              <el-input v-model="form.exceptionTitle" placeholder="请输入异常说明" />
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
  import { listContainer_exception, getContainer_exception, delContainer_exception, addContainer_exception, updateContainer_exception } from "@/api/business/container_exception";

  export default {
    name: "Container_exception",
    props: {
      // 数量限制
      singleSelect: {
        type: Boolean,
        default: false,
      },
    },
    data() {
      return {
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
        // 集装箱异常表格数据
              container_exceptionList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        containerId: null,
                        containerNo: null,
                        exceptionTitle: null,
                        exceptionStatus: null,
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
      /** 查询集装箱异常列表 */
      getList() {
        this.loading = true;
        listContainer_exception(this.queryParams).then(response => {
          this.container_exceptionList = response.rows;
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
                        containerExceptionId: null,
                        containerId: null,
                        containerNo: null,
                        exceptionTitle: null,
                        exceptionStatus: null,
                        remark: null,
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
        this.resetForm("queryForm");
        this.handleQuery();
      },
      // 多选框选中数据
      handleSelectionChange(selection) {
        this.ids = selection.map(item => item.containerExceptionId)
        this.single = selection.length!==1
        this.multiple = !selection.length
      },
      onRowClick(row){
        if (!this.singleSelect) {
          return;
        }
        this.$emit('onSingleSelect',row)
      },
      /** 新增按钮操作 */
      handleAdd() {
        this.reset();
        this.open = true;
        this.title = "添加集装箱异常";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const containerExceptionId = row.containerExceptionId || this.ids
        getContainer_exception(containerExceptionId).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改集装箱异常";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.containerExceptionId != null) {
              updateContainer_exception(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addContainer_exception(this.form).then(response => {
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
        const containerExceptionIds = row.containerExceptionId || this.ids;
        this.$modal.confirm('是否确认删除集装箱异常编号为"' + containerExceptionIds + '"的数据项？').then(function() {
          return delContainer_exception(containerExceptionIds);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('business/container_exception/export', {
      ...this.queryParams
    }, `container_exception_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
