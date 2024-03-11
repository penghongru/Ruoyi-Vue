<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="仓库id" prop="companyId">
                    <el-input
                        v-model="queryParams.companyId"
                        placeholder="请输入仓库id"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="仓库名称" prop="companyName">
                    <el-input
                        v-model="queryParams.companyName"
                        placeholder="请输入仓库名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="入库日期" prop="storageDate">
                    <el-date-picker clearable
                                    v-model="queryParams.storageDate"
                                    type="date"
                                    value-format="yyyy-MM-dd"
                                    placeholder="请选择入库日期">
                    </el-date-picker>
                  </el-form-item>
                  <el-form-item label="损耗" prop="loss">
                    <el-input
                        v-model="queryParams.loss"
                        placeholder="请输入损耗"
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
            v-hasPermi="['business:storage_order:add']"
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
            v-hasPermi="['business:storage_order:edit']"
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
            v-hasPermi="['business:storage_order:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['business:storage_order:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="storage_orderList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="协议ID" align="center" prop="storageOrderId" />
              <el-table-column label="仓库id" align="center" prop="companyId" />
              <el-table-column label="仓库名称" align="center" prop="companyName" />
              <el-table-column label="入库日期" align="center" prop="storageDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.storageDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="入库单状态:0-待入库;1-已入库;2-已出清" align="center" prop="orderStatus" />
              <el-table-column label="费用信息" align="center" prop="feeInfo" />
              <el-table-column label="损耗" align="center" prop="loss" />
              <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['business:storage_order:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['business:storage_order:remove']"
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

    <!-- 添加或修改入库单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="仓库id" prop="companyId">
                              <el-input v-model="form.companyId" placeholder="请输入仓库id" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="仓库名称" prop="companyName">
                              <el-input v-model="form.companyName" placeholder="请输入仓库名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="入库日期" prop="storageDate">
                              <el-date-picker clearable
                                              v-model="form.storageDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择入库日期">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="费用信息" prop="feeInfo">
                              <el-input v-model="form.feeInfo" type="textarea" placeholder="请输入内容" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="损耗" prop="loss">
                              <el-input v-model="form.loss" placeholder="请输入损耗" />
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
  import { listStorage_order, getStorage_order, delStorage_order, addStorage_order, updateStorage_order } from "@/api/business/storage_order";

  export default {
    name: "Storage_order",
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
        // 入库单表格数据
              storage_orderList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        companyId: null,
                        companyName: null,
                        storageDate: null,
                        orderStatus: null,
                        feeInfo: null,
                        loss: null,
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
      /** 查询入库单列表 */
      getList() {
        this.loading = true;
        listStorage_order(this.queryParams).then(response => {
          this.storage_orderList = response.rows;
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
                        storageOrderId: null,
                        companyId: null,
                        companyName: null,
                        storageDate: null,
                        orderStatus: null,
                        feeInfo: null,
                        loss: null,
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
        this.ids = selection.map(item => item.storageOrderId)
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
        this.title = "添加入库单";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const storageOrderId = row.storageOrderId || this.ids
        getStorage_order(storageOrderId).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改入库单";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.storageOrderId != null) {
              updateStorage_order(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addStorage_order(this.form).then(response => {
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
        const storageOrderIds = row.storageOrderId || this.ids;
        this.$modal.confirm('是否确认删除入库单编号为"' + storageOrderIds + '"的数据项？').then(function() {
          return delStorage_order(storageOrderIds);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('business/storage_order/export', {
      ...this.queryParams
    }, `storage_order_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
