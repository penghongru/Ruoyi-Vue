<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="终端客户编码" prop="code">
                    <el-input
                        v-model="queryParams.code"
                        placeholder="请输入终端客户编码"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="终端客户名称" prop="name">
                    <el-input
                        v-model="queryParams.name"
                        placeholder="请输入终端客户名称"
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
                  <el-form-item label="用户编号" prop="userId">
                    <el-input
                        v-model="queryParams.userId"
                        placeholder="请输入用户编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="用户名称" prop="userName">
                    <el-input
                        v-model="queryParams.userName"
                        placeholder="请输入用户名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="负责人编号" prop="chargerId">
                    <el-input
                        v-model="queryParams.chargerId"
                        placeholder="请输入负责人编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="负责人名称" prop="chargerName">
                    <el-input
                        v-model="queryParams.chargerName"
                        placeholder="请输入负责人名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="联系电话" prop="phone">
                    <el-input
                        v-model="queryParams.phone"
                        placeholder="请输入联系电话"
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
                  <el-form-item label="销售人员编号" prop="salesId">
                    <el-input
                        v-model="queryParams.salesId"
                        placeholder="请输入销售人员编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="销售人员名称" prop="salesName">
                    <el-input
                        v-model="queryParams.salesName"
                        placeholder="请输入销售人员名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="行业" prop="industry">
                    <el-select v-model="queryParams.industry" placeholder="请选择行业" clearable>
                      <el-option
                          v-for="dict in dict.type.beta_custoemr_industry"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                      />
                    </el-select>
                  </el-form-item>
                  <el-form-item label="级别" prop="level">
                    <el-select v-model="queryParams.level" placeholder="请选择级别" clearable>
                      <el-option
                          v-for="dict in dict.type.beta_end_customer_leve"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                      />
                    </el-select>
                  </el-form-item>
                  <el-form-item label="客户标识" prop="flag">
                    <el-input
                        v-model="queryParams.flag"
                        placeholder="请输入客户标识"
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
            v-hasPermi="['business:end_customer:add']"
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
            v-hasPermi="['business:end_customer:edit']"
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
            v-hasPermi="['business:end_customer:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['business:end_customer:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="end_customerList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="终端客户编码" align="center" prop="code" />
              <el-table-column label="终端客户名称" align="center" prop="name" />
              <el-table-column label="用户名称" align="center" prop="userName" />
              <el-table-column label="负责人名称" align="center" prop="chargerName" />
              <el-table-column label="联系电话" align="center" prop="phone" />
              <el-table-column label="空压机数量" align="center" prop="airCompressCount" />
              <el-table-column label="干燥机数量" align="center" prop="dryCompressCount" />
              <el-table-column label="其他件数量" align="center" prop="extCount" />
              <el-table-column label="代理商名称" align="center" prop="agentName" />
              <el-table-column label="销售人员编号" align="center" prop="salesId" />
              <el-table-column label="销售人员名称" align="center" prop="salesName" />
              <el-table-column label="行业" align="center" prop="industry">
                <template slot-scope="scope">
                      <dict-tag :options="dict.type.beta_custoemr_industry" :value="scope.row.industry"/>
                </template>
              </el-table-column>
              <el-table-column label="联系地址" align="center" prop="address" />
              <el-table-column label="描述" align="center" prop="description" />
              <el-table-column label="级别" align="center" prop="level">
                <template slot-scope="scope">
                      <dict-tag :options="dict.type.beta_end_customer_leve" :value="scope.row.level"/>
                </template>
              </el-table-column>
              <el-table-column label="客户标识" align="center" prop="flag" />
              <el-table-column label="组态图片" align="center" prop="materialImg" width="100">
                <template slot-scope="scope">
                  <image-preview :src="scope.row.materialImg" :width="50" :height="50"/>
                </template>
              </el-table-column>
              <el-table-column label="组态链接" align="center" prop="materialLink" />
              <el-table-column label="坐标" align="center" prop="coordinate" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['business:end_customer:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['business:end_customer:remove']"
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

    <!-- 添加或修改终端客户对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="终端客户名称" prop="name">
                              <el-input v-model="form.name" placeholder="请输入终端客户名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="用户名称" prop="userName">
                              <el-input v-model="form.userName" placeholder="请输入用户名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="负责人名称" prop="chargerName">
                              <el-input v-model="form.chargerName" placeholder="请输入负责人名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="联系电话" prop="phone">
                              <el-input v-model="form.phone" placeholder="请输入联系电话" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="代理商名称" prop="agentName">
                              <el-input v-model="form.agentName" placeholder="请输入代理商名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="销售人员编号" prop="salesId">
                              <el-input v-model="form.salesId" placeholder="请输入销售人员编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="销售人员名称" prop="salesName">
                              <el-input v-model="form.salesName" placeholder="请输入销售人员名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="行业" prop="industry">
                              <el-select v-model="form.industry" placeholder="请选择行业">
                                <el-option
                                    v-for="dict in dict.type.beta_custoemr_industry"
                                    :key="dict.value"
                                    :label="dict.label"
                                    :value="dict.value"
                                ></el-option>
                              </el-select>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="联系地址" prop="address">
                              <el-input v-model="form.address" placeholder="请输入联系地址" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="描述" prop="description">
                              <el-input v-model="form.description" type="textarea" placeholder="请输入内容" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="级别" prop="level">
                              <el-radio-group v-model="form.level">
                                <el-radio
                                    v-for="dict in dict.type.beta_end_customer_leve"
                                    :key="dict.value"
                                    :label="dict.value"
                                >{{dict.label}}</el-radio>
                              </el-radio-group>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="客户标识" prop="flag">
                              <el-input v-model="form.flag" placeholder="请输入客户标识" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="组态图片" prop="materialImg">
                              <image-upload v-model="form.materialImg"/>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="组态链接" prop="materialLink">
                              <el-input v-model="form.materialLink" placeholder="请输入组态链接" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="坐标" prop="coordinate">
                              <el-input v-model="form.coordinate" placeholder="请输入坐标" />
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
  import { listEnd_customer, getEnd_customer, delEnd_customer, addEnd_customer, updateEnd_customer } from "@/api/business/end_customer";

  export default {
    name: "End_customer",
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
        dicts: ['beta_custoemr_industry', 'beta_end_customer_leve'],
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
        // 终端客户表格数据
        end_customerList: [],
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
                        deptId: null,
                        deptName: null,
                        userId: null,
                        userName: null,
                        chargerId: null,
                        chargerName: null,
                        phone: null,
                        agentId: null,
                        agentName: null,
                        salesId: null,
                        salesName: null,
                        industry: null,
                        level: null,
                        flag: null,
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
      /** 查询终端客户列表 */
      getList() {
        this.loading = true;
        listEnd_customer(this.queryParams).then(response => {
          this.end_customerList = response.rows;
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
                        deptId: null,
                        deptName: null,
                        userId: null,
                        userName: null,
                        chargerId: null,
                        chargerName: null,
                        phone: null,
                        airCompressCount: null,
                        dryCompressCount: null,
                        extCount: null,
                        agentId: null,
                        agentName: null,
                        salesId: null,
                        salesName: null,
                        industry: null,
                        address: null,
                        description: null,
                        level: null,
                        flag: null,
                        materialImg: null,
                        materialLink: null,
                        coordinate: null,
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
        this.title = "添加终端客户";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getEnd_customer(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改终端客户";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              updateEnd_customer(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addEnd_customer(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除终端客户编号为"' + ids + '"的数据项？').then(function() {
          return delEnd_customer(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('business/end_customer/export', {
      ...this.queryParams
    }, `end_customer_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
