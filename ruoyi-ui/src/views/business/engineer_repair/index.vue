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
                  <el-form-item label="登陆账号" prop="userName">
                    <el-input
                        v-model="queryParams.userName"
                        placeholder="请输入登陆账号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="用户名称" prop="nickName">
                    <el-input
                        v-model="queryParams.nickName"
                        placeholder="请输入用户名称"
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
                  <el-form-item label="公众号id" prop="wxPublicId">
                    <el-input
                        v-model="queryParams.wxPublicId"
                        placeholder="请输入公众号id"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="年龄" prop="age">
                    <el-input
                        v-model="queryParams.age"
                        placeholder="请输入年龄"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="性别" prop="gender">
                    <el-input
                        v-model="queryParams.gender"
                        placeholder="请输入性别"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="联系方式" prop="contract">
                    <el-input
                        v-model="queryParams.contract"
                        placeholder="请输入联系方式"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="居住地址" prop="address">
                    <el-input
                        v-model="queryParams.address"
                        placeholder="请输入居住地址"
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
            v-hasPermi="['business:engineer_repair:add']"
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
            v-hasPermi="['business:engineer_repair:edit']"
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
            v-hasPermi="['business:engineer_repair:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['business:engineer_repair:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="engineer_repairList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="用户编号" align="center" prop="userId" />
              <el-table-column label="登陆账号" align="center" prop="userName" />
              <el-table-column label="用户名称" align="center" prop="nickName" />
              <el-table-column label="角色编号" align="center" prop="roleId" />
              <el-table-column label="角色名称" align="center" prop="roleName" />
              <el-table-column label="部门编号" align="center" prop="deptId" />
              <el-table-column label="部门名称" align="center" prop="deptName" />
              <el-table-column label="公众号id" align="center" prop="wxPublicId" />
              <el-table-column label="年龄" align="center" prop="age" />
              <el-table-column label="性别" align="center" prop="gender" />
              <el-table-column label="联系方式" align="center" prop="contract" />
              <el-table-column label="居住地址" align="center" prop="address" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['business:engineer_repair:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['business:engineer_repair:remove']"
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

    <!-- 添加或修改维修工程师对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="用户编号" prop="userId">
                              <el-input v-model="form.userId" placeholder="请输入用户编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="登陆账号" prop="userName">
                              <el-input v-model="form.userName" placeholder="请输入登陆账号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="用户名称" prop="nickName">
                              <el-input v-model="form.nickName" placeholder="请输入用户名称" />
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
                            <el-form-item label="年龄" prop="age">
                              <el-input v-model="form.age" placeholder="请输入年龄" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="性别" prop="gender">
                              <el-input v-model="form.gender" placeholder="请输入性别" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="联系方式" prop="contract">
                              <el-input v-model="form.contract" placeholder="请输入联系方式" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="居住地址" prop="address">
                              <el-input v-model="form.address" placeholder="请输入居住地址" />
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
  import { listEngineer_repair, getEngineer_repair, delEngineer_repair, addEngineer_repair, updateEngineer_repair } from "@/api/business/engineer_repair";

  export default {
    name: "Engineer_repair",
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
        // 维修工程师表格数据
        engineer_repairList: [],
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
                        wxPublicId: null,
                        age: null,
                        gender: null,
                        contract: null,
                        address: null,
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
      /** 查询维修工程师列表 */
      getList() {
        this.loading = true;
        listEngineer_repair(this.queryParams).then(response => {
          this.engineer_repairList = response.rows;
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
                        wxPublicId: null,
                        age: null,
                        gender: null,
                        contract: null,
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
        this.title = "添加维修工程师";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getEngineer_repair(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改维修工程师";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              updateEngineer_repair(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addEngineer_repair(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除维修工程师编号为"' + ids + '"的数据项？').then(function() {
          return delEngineer_repair(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('business/engineer_repair/export', {
      ...this.queryParams
    }, `engineer_repair_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
