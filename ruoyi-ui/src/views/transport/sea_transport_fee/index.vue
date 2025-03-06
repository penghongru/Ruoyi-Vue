<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="海运单编号" prop="seaTransportOrderId">
                    <el-input
                        v-model="queryParams.seaTransportOrderId"
                        placeholder="请输入海运单编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="海运单号" prop="seaTransportOrderCode">
                    <el-input
                        v-model="queryParams.seaTransportOrderCode"
                        placeholder="请输入海运单号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="目的港" prop="targetPort">
                    <el-input
                        v-model="queryParams.targetPort"
                        placeholder="请输入目的港"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="费用" prop="fee">
                    <el-input
                        v-model="queryParams.fee"
                        placeholder="请输入费用"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="计算单位编号" prop="dealCompanyId">
                    <el-input
                        v-model="queryParams.dealCompanyId"
                        placeholder="请输入计算单位编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="计算单位名称" prop="dealCompanyName">
                    <el-input
                        v-model="queryParams.dealCompanyName"
                        placeholder="请输入计算单位名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="费用名称" prop="feeName">
                    <el-input
                        v-model="queryParams.feeName"
                        placeholder="请输入费用名称"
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
            v-hasPermi="['transport:sea_transport_fee:add']"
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
            v-hasPermi="['transport:sea_transport_fee:edit']"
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
            v-hasPermi="['transport:sea_transport_fee:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['transport:sea_transport_fee:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="sea_transport_feeList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="海运单编号" align="center" prop="seaTransportOrderId" />
              <el-table-column label="海运单号" align="center" prop="seaTransportOrderCode" />
              <el-table-column label="目的港" align="center" prop="targetPort" />
              <el-table-column label="费用" align="center" prop="fee" />
              <el-table-column label="计算单位编号" align="center" prop="dealCompanyId" />
              <el-table-column label="计算单位名称" align="center" prop="dealCompanyName" />
              <el-table-column label="费用名称" align="center" prop="feeName" />
              <el-table-column label="费用类型,每单位/每箱" align="center" prop="feeType" />
              <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['transport:sea_transport_fee:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['transport:sea_transport_fee:remove']"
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

    <!-- 添加或修改海运单费用对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="海运单编号" prop="seaTransportOrderId">
                              <el-input v-model="form.seaTransportOrderId" placeholder="请输入海运单编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="海运单号" prop="seaTransportOrderCode">
                              <el-input v-model="form.seaTransportOrderCode" placeholder="请输入海运单号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="目的港" prop="targetPort">
                              <el-input v-model="form.targetPort" placeholder="请输入目的港" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="费用" prop="fee">
                              <el-input v-model="form.fee" placeholder="请输入费用" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="计算单位编号" prop="dealCompanyId">
                              <el-input v-model="form.dealCompanyId" placeholder="请输入计算单位编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="计算单位名称" prop="dealCompanyName">
                              <el-input v-model="form.dealCompanyName" placeholder="请输入计算单位名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="费用名称" prop="feeName">
                              <el-input v-model="form.feeName" placeholder="请输入费用名称" />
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
  import { listSea_transport_fee, getSea_transport_fee, delSea_transport_fee, addSea_transport_fee, updateSea_transport_fee } from "@/api/transport/sea_transport_fee";

  export default {
    name: "Sea_transport_fee",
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
        // 海运单费用表格数据
        sea_transport_feeList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        seaTransportOrderId: null,
                        seaTransportOrderCode: null,
                        targetPort: null,
                        fee: null,
                        dealCompanyId: null,
                        dealCompanyName: null,
                        feeName: null,
                        feeType: null,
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
      /** 查询海运单费用列表 */
      getList() {
        this.loading = true;
        listSea_transport_fee(this.queryParams).then(response => {
          this.sea_transport_feeList = response.rows;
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
                        seaTransportOrderId: null,
                        seaTransportOrderCode: null,
                        targetPort: null,
                        fee: null,
                        dealCompanyId: null,
                        dealCompanyName: null,
                        feeName: null,
                        feeType: null,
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
        this.title = "添加海运单费用";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getSea_transport_fee(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改海运单费用";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              updateSea_transport_fee(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addSea_transport_fee(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除海运单费用编号为"' + ids + '"的数据项？').then(function() {
          return delSea_transport_fee(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('transport/sea_transport_fee/export', {
      ...this.queryParams
    }, `sea_transport_fee_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
