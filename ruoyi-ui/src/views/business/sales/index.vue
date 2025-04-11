<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="用户编号" prop="userId">
                    <el-input
                        v-model="queryParams.userId"
                        placeholder="请输入用户编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="员工账号" prop="userName">
                    <el-input
                        v-model="queryParams.userName"
                        placeholder="请输入员工账号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="员工名称" prop="nickName">
                    <el-input
                        v-model="queryParams.nickName"
                        placeholder="请输入员工名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="角色编号" prop="roleId">
                    <el-input
                        v-model="queryParams.roleId"
                        placeholder="请输入角色编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="角色名称" prop="roleName">
                    <el-input
                        v-model="queryParams.roleName"
                        placeholder="请输入角色名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="部门编号" prop="deptId">
                    <el-input
                        v-model="queryParams.deptId"
                        placeholder="请输入部门编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="部门名称" prop="deptName">
                    <el-input
                        v-model="queryParams.deptName"
                        placeholder="请输入部门名称"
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
            v-hasPermi="['business:sales:add']"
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
            v-hasPermi="['business:sales:edit']"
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
            v-hasPermi="['business:sales:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['business:sales:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="salesList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="员工账号" align="center" prop="userName" />
              <el-table-column label="员工名称" align="center" prop="nickName" />
              <el-table-column label="角色名称" align="center" prop="roleName" />
              <el-table-column label="部门名称" align="center" prop="deptName" />
              <el-table-column label="代理商数量" align="center" prop="agentCount" />
              <el-table-column label="客户数量" align="center" prop="customerCount" />
              <el-table-column label="空压机数量" align="center" prop="airCompressCount" />
              <el-table-column label="干燥机数量" align="center" prop="dryCompressCount" />
              <el-table-column label="其他设备数量" align="center" prop="extCount" />
              <el-table-column label="公众号id" align="center" prop="wxPublicId" />
              <el-table-column label="居住地址" align="center" prop="address" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['business:sales:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['business:sales:remove']"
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

    <!-- 添加或修改销售人员对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="用户编号" prop="userId">
                              <el-input v-model="form.userId" placeholder="请输入用户编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="员工账号" prop="userName">
                              <el-input v-model="form.userName" placeholder="请输入员工账号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="员工名称" prop="nickName">
                              <el-input v-model="form.nickName" placeholder="请输入员工名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="角色编号" prop="roleId">
                              <el-input v-model="form.roleId" placeholder="请输入角色编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="角色名称" prop="roleName">
                              <el-input v-model="form.roleName" placeholder="请输入角色名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="部门编号" prop="deptId">
                              <el-input v-model="form.deptId" placeholder="请输入部门编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="部门名称" prop="deptName">
                              <el-input v-model="form.deptName" placeholder="请输入部门名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="公众号id" prop="wxPublicId">
                              <el-input v-model="form.wxPublicId" placeholder="请输入公众号id" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="居住地址" prop="address">
                              <el-input v-model="form.address" placeholder="请输入居住地址" />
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
  import { listSales, getSales, delSales, addSales, updateSales } from "@/api/business/sales";

  export default {
    name: "Sales",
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
        // 销售人员表格数据
        salesList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        userId: null,
                        userName: null,
                        nickName: null,
                        roleId: null,
                        roleName: null,
                        deptId: null,
                        deptName: null,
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
      /** 查询销售人员列表 */
      getList() {
        this.loading = true;
        listSales(this.queryParams).then(response => {
          this.salesList = response.rows;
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
                        userId: null,
                        userName: null,
                        nickName: null,
                        roleId: null,
                        roleName: null,
                        deptId: null,
                        deptName: null,
                        agentCount: null,
                        customerCount: null,
                        airCompressCount: null,
                        dryCompressCount: null,
                        extCount: null,
                        wxPublicId: null,
                        address: null,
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
        this.title = "添加销售人员";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getSales(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改销售人员";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              updateSales(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addSales(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除销售人员编号为"' + ids + '"的数据项？').then(function() {
          return delSales(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('business/sales/export', {
      ...this.queryParams
    }, `sales_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
