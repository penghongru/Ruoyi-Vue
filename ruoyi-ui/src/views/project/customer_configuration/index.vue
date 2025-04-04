<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="组态编号" prop="code">
                    <el-input
                        v-model="queryParams.code"
                        placeholder="请输入组态编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="组态名称" prop="name">
                    <el-input
                        v-model="queryParams.name"
                        placeholder="请输入组态名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="设备客户名称" prop="deviceCustomerName">
                    <el-input
                        v-model="queryParams.deviceCustomerName"
                        placeholder="请输入设备客户名称"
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
                  <el-form-item label="状态" prop="status">
                    <el-input
                        v-model="queryParams.status"
                        placeholder="请输入状态"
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
            v-hasPermi="['project:customer_configuration:add']"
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
            v-hasPermi="['project:customer_configuration:edit']"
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
            v-hasPermi="['project:customer_configuration:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['project:customer_configuration:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="customer_configurationList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="组态编号" align="center" prop="code" />
              <el-table-column label="组态名称" align="center" prop="name" />
              <el-table-column label="设备客户名称" align="center" prop="deviceCustomerName" />
              <el-table-column label="代理商名称" align="center" prop="agentName" />
              <el-table-column label="背景图" align="center" prop="backgroundImg" width="100">
                <template slot-scope="scope">
                  <image-preview :src="scope.row.backgroundImg" :width="50" :height="50"/>
                </template>
              </el-table-column>
              <el-table-column label="组态配置数据" align="center" prop="metadata" />
              <el-table-column label="状态" align="center" prop="status" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['project:customer_configuration:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['project:customer_configuration:remove']"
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

    <!-- 添加或修改组态管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="组态编号" prop="code">
                              <el-input v-model="form.code" placeholder="请输入组态编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="组态名称" prop="name">
                              <el-input v-model="form.name" placeholder="请输入组态名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="设备客户名称" prop="deviceCustomerName">
                              <el-input v-model="form.deviceCustomerName" placeholder="请输入设备客户名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="代理商名称" prop="agentName">
                              <el-input v-model="form.agentName" placeholder="请输入代理商名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="背景图" prop="backgroundImg">
                              <image-upload v-model="form.backgroundImg"/>
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="组态配置数据" prop="metadata">
                              <el-input v-model="form.metadata" type="textarea" placeholder="请输入内容" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="状态" prop="status">
                              <el-input v-model="form.status" placeholder="请输入状态" />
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
  import { listCustomer_configuration, getCustomer_configuration, delCustomer_configuration, addCustomer_configuration, updateCustomer_configuration } from "@/api/project/customer_configuration";

  export default {
    name: "Customer_configuration",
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
        // 组态管理表格数据
        customer_configurationList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        code: null,
                        name: null,
                        deviceCustomerName: null,
                        agentName: null,
                        backgroundImg: null,
                        metadata: null,
                        status: null,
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
      /** 查询组态管理列表 */
      getList() {
        this.loading = true;
        listCustomer_configuration(this.queryParams).then(response => {
          this.customer_configurationList = response.rows;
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
                        name: null,
                        deviceCustomerId: null,
                        deviceCustomerName: null,
                        agentId: null,
                        agentName: null,
                        backgroundImg: null,
                        metadata: null,
                        status: null,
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
        this.title = "添加组态管理";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getCustomer_configuration(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改组态管理";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              updateCustomer_configuration(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addCustomer_configuration(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除组态管理编号为"' + ids + '"的数据项？').then(function() {
          return delCustomer_configuration(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('project/customer_configuration/export', {
      ...this.queryParams
    }, `customer_configuration_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
