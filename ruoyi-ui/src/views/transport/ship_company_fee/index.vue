<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="海运公司编号" prop="shipCompanyId">
                    <el-input
                        v-model="queryParams.shipCompanyId"
                        placeholder="请输入海运公司编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="海运公司名称" prop="shipCompanyName">
                    <el-input
                        v-model="queryParams.shipCompanyName"
                        placeholder="请输入海运公司名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="港口编号" prop="portId">
                    <el-input
                        v-model="queryParams.portId"
                        placeholder="请输入港口编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="港口名称" prop="portName">
                    <el-input
                        v-model="queryParams.portName"
                        placeholder="请输入港口名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="港杂费" prop="chargeFee">
                    <el-input
                        v-model="queryParams.chargeFee"
                        placeholder="请输入港杂费"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="打单费" prop="billFee">
                    <el-input
                        v-model="queryParams.billFee"
                        placeholder="请输入打单费"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="附加费1" prop="extra1Fee">
                    <el-input
                        v-model="queryParams.extra1Fee"
                        placeholder="请输入附加费1"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="附加费2" prop="extra2Fee">
                    <el-input
                        v-model="queryParams.extra2Fee"
                        placeholder="请输入附加费2"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="附加费3" prop="extra3Fee">
                    <el-input
                        v-model="queryParams.extra3Fee"
                        placeholder="请输入附加费3"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="附加费4" prop="extra4Fee">
                    <el-input
                        v-model="queryParams.extra4Fee"
                        placeholder="请输入附加费4"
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
            v-hasPermi="['transport:ship_company_fee:add']"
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
            v-hasPermi="['transport:ship_company_fee:edit']"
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
            v-hasPermi="['transport:ship_company_fee:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['transport:ship_company_fee:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="ship_company_feeList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="费用编号" align="center" prop="id" />
              <el-table-column label="海运公司编号" align="center" prop="shipCompanyId" />
              <el-table-column label="海运公司名称" align="center" prop="shipCompanyName" />
              <el-table-column label="港口编号" align="center" prop="portId" />
              <el-table-column label="港口名称" align="center" prop="portName" />
              <el-table-column label="港杂费" align="center" prop="chargeFee" />
              <el-table-column label="打单费" align="center" prop="billFee" />
              <el-table-column label="附加费1" align="center" prop="extra1Fee" />
              <el-table-column label="附加费2" align="center" prop="extra2Fee" />
              <el-table-column label="附加费3" align="center" prop="extra3Fee" />
              <el-table-column label="附加费4" align="center" prop="extra4Fee" />
              <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['transport:ship_company_fee:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['transport:ship_company_fee:remove']"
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

    <!-- 添加或修改海运公司启运港固定费用对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="海运公司编号" prop="shipCompanyId">
                              <el-input v-model="form.shipCompanyId" placeholder="请输入海运公司编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="海运公司名称" prop="shipCompanyName">
                              <el-input v-model="form.shipCompanyName" placeholder="请输入海运公司名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="港口编号" prop="portId">
                              <el-input v-model="form.portId" placeholder="请输入港口编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="港口名称" prop="portName">
                              <el-input v-model="form.portName" placeholder="请输入港口名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="港杂费" prop="chargeFee">
                              <el-input v-model="form.chargeFee" placeholder="请输入港杂费" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="打单费" prop="billFee">
                              <el-input v-model="form.billFee" placeholder="请输入打单费" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="附加费1" prop="extra1Fee">
                              <el-input v-model="form.extra1Fee" placeholder="请输入附加费1" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="附加费2" prop="extra2Fee">
                              <el-input v-model="form.extra2Fee" placeholder="请输入附加费2" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="附加费3" prop="extra3Fee">
                              <el-input v-model="form.extra3Fee" placeholder="请输入附加费3" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="附加费4" prop="extra4Fee">
                              <el-input v-model="form.extra4Fee" placeholder="请输入附加费4" />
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
  import { listShip_company_fee, getShip_company_fee, delShip_company_fee, addShip_company_fee, updateShip_company_fee } from "@/api/transport/ship_company_fee";

  export default {
    name: "Ship_company_fee",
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
        // 海运公司启运港固定费用表格数据
        ship_company_feeList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        shipCompanyId: null,
                        shipCompanyName: null,
                        portId: null,
                        portName: null,
                        chargeFee: null,
                        billFee: null,
                        extra1Fee: null,
                        extra2Fee: null,
                        extra3Fee: null,
                        extra4Fee: null,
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
      /** 查询海运公司启运港固定费用列表 */
      getList() {
        this.loading = true;
        listShip_company_fee(this.queryParams).then(response => {
          this.ship_company_feeList = response.rows;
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
                        shipCompanyId: null,
                        shipCompanyName: null,
                        portId: null,
                        portName: null,
                        chargeFee: null,
                        billFee: null,
                        extra1Fee: null,
                        extra2Fee: null,
                        extra3Fee: null,
                        extra4Fee: null,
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
        this.title = "添加海运公司启运港固定费用";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getShip_company_fee(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改海运公司启运港固定费用";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              updateShip_company_fee(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addShip_company_fee(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除海运公司启运港固定费用编号为"' + ids + '"的数据项？').then(function() {
          return delShip_company_fee(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('transport/ship_company_fee/export', {
      ...this.queryParams
    }, `ship_company_fee_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
