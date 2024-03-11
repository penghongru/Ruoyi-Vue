<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="集装箱ID" prop="containerId">
                    <el-input
                        v-model="queryParams.containerId"
                        placeholder="请输入集装箱ID"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="集装箱箱号" prop="containerNo">
                    <el-input
                        v-model="queryParams.containerNo"
                        placeholder="请输入集装箱箱号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="磅单编号" prop="poundNo">
                    <el-input
                        v-model="queryParams.poundNo"
                        placeholder="请输入磅单编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="磅重集装箱数量" prop="poundContainerCount">
                    <el-input
                        v-model="queryParams.poundContainerCount"
                        placeholder="请输入磅重集装箱数量"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="称重时间" prop="poundDate">
                    <el-date-picker clearable
                                    v-model="queryParams.poundDate"
                                    type="date"
                                    value-format="yyyy-MM-dd"
                                    placeholder="请选择称重时间">
                    </el-date-picker>
                  </el-form-item>
                  <el-form-item label="磅重数量" prop="poundWeight">
                    <el-input
                        v-model="queryParams.poundWeight"
                        placeholder="请输入磅重数量"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="磅重异常" prop="poundException">
                    <el-input
                        v-model="queryParams.poundException"
                        placeholder="请输入磅重异常"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="负责人id" prop="principalId">
                    <el-input
                        v-model="queryParams.principalId"
                        placeholder="请输入负责人id"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="负责人名称" prop="principleName">
                    <el-input
                        v-model="queryParams.principleName"
                        placeholder="请输入负责人名称"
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
            v-hasPermi="['business:pound:add']"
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
            v-hasPermi="['business:pound:edit']"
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
            v-hasPermi="['business:pound:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['business:pound:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="poundList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="磅单ID" align="center" prop="poundId" />
              <el-table-column label="集装箱ID" align="center" prop="containerId" />
              <el-table-column label="集装箱箱号" align="center" prop="containerNo" />
              <el-table-column label="磅单编号" align="center" prop="poundNo" />
              <el-table-column label="磅重集装箱数量" align="center" prop="poundContainerCount" />
              <el-table-column label="称重时间" align="center" prop="poundDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.poundDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="磅重数量" align="center" prop="poundWeight" />
              <el-table-column label="磅重异常" align="center" prop="poundException" />
              <el-table-column label="磅单类型: 0-库磅;1-港磅;" align="center" prop="poundType" />
              <el-table-column label="异常状态: 0-未处理;1-已处理" align="center" prop="exceptionStatus" />
              <el-table-column label="负责人id" align="center" prop="principalId" />
              <el-table-column label="负责人名称" align="center" prop="principleName" />
              <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['business:pound:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['business:pound:remove']"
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

    <!-- 添加或修改磅单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="集装箱ID" prop="containerId">
                              <el-input v-model="form.containerId" placeholder="请输入集装箱ID" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="集装箱箱号" prop="containerNo">
                              <el-input v-model="form.containerNo" placeholder="请输入集装箱箱号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="磅单编号" prop="poundNo">
                              <el-input v-model="form.poundNo" placeholder="请输入磅单编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="磅重集装箱数量" prop="poundContainerCount">
                              <el-input v-model="form.poundContainerCount" placeholder="请输入磅重集装箱数量" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="称重时间" prop="poundDate">
                              <el-date-picker clearable
                                              v-model="form.poundDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择称重时间">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="磅重数量" prop="poundWeight">
                              <el-input v-model="form.poundWeight" placeholder="请输入磅重数量" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="磅重异常" prop="poundException">
                              <el-input v-model="form.poundException" placeholder="请输入磅重异常" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="负责人id" prop="principalId">
                              <el-input v-model="form.principalId" placeholder="请输入负责人id" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="负责人名称" prop="principleName">
                              <el-input v-model="form.principleName" placeholder="请输入负责人名称" />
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
  import { listPound, getPound, delPound, addPound, updatePound } from "@/api/business/pound";

  export default {
    name: "Pound",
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
        // 磅单表格数据
              poundList: [],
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
                        poundNo: null,
                        poundContainerCount: null,
                        poundDate: null,
                        poundWeight: null,
                        poundException: null,
                        poundType: null,
                        exceptionStatus: null,
                        principalId: null,
                        principleName: null,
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
      /** 查询磅单列表 */
      getList() {
        this.loading = true;
        listPound(this.queryParams).then(response => {
          this.poundList = response.rows;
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
                        poundId: null,
                        containerId: null,
                        containerNo: null,
                        poundNo: null,
                        poundContainerCount: null,
                        poundDate: null,
                        poundWeight: null,
                        poundException: null,
                        poundType: null,
                        exceptionStatus: null,
                        principalId: null,
                        principleName: null,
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
        this.ids = selection.map(item => item.poundId)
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
        this.title = "添加磅单";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const poundId = row.poundId || this.ids
        getPound(poundId).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改磅单";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.poundId != null) {
              updatePound(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addPound(this.form).then(response => {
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
        const poundIds = row.poundId || this.ids;
        this.$modal.confirm('是否确认删除磅单编号为"' + poundIds + '"的数据项？').then(function() {
          return delPound(poundIds);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('business/pound/export', {
      ...this.queryParams
    }, `pound_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
