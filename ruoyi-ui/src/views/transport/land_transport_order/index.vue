<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="陆运单号" prop="code">
                    <el-input
                        v-model="queryParams.code"
                        placeholder="请输入陆运单号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="物流公司编号" prop="logisticsId">
                    <el-input
                        v-model="queryParams.logisticsId"
                        placeholder="请输入物流公司编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="物流公司名称" prop="logisticsName">
                    <el-input
                        v-model="queryParams.logisticsName"
                        placeholder="请输入物流公司名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="装货地" prop="loadAddress">
                    <el-input
                        v-model="queryParams.loadAddress"
                        placeholder="请输入装货地"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="目的地" prop="startAddress">
                    <el-input
                        v-model="queryParams.startAddress"
                        placeholder="请输入目的地"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="是否开票" prop="isBill">
                    <el-input
                        v-model="queryParams.isBill"
                        placeholder="请输入是否开票"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="计价单位" prop="valuateUnit">
                    <el-input
                        v-model="queryParams.valuateUnit"
                        placeholder="请输入计价单位"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="费用单价" prop="unitPrice">
                    <el-input
                        v-model="queryParams.unitPrice"
                        placeholder="请输入费用单价"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="结算磅" prop="closePound">
                    <el-input
                        v-model="queryParams.closePound"
                        placeholder="请输入结算磅"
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
            v-hasPermi="['transport:land_transport_order:add']"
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
            v-hasPermi="['transport:land_transport_order:edit']"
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
            v-hasPermi="['transport:land_transport_order:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['transport:land_transport_order:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="land_transport_orderList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="陆运单号" align="center" prop="code" />
              <el-table-column label="物流公司编号" align="center" prop="logisticsId" />
              <el-table-column label="物流公司名称" align="center" prop="logisticsName" />
              <el-table-column label="装货地" align="center" prop="loadAddress" />
              <el-table-column label="目的地" align="center" prop="startAddress" />
              <el-table-column label="是否开票" align="center" prop="isBill" />
              <el-table-column label="计价单位" align="center" prop="valuateUnit" />
              <el-table-column label="费用单价" align="center" prop="unitPrice" />
              <el-table-column label="结算磅类型" align="center" prop="closePoundType" />
              <el-table-column label="结算磅" align="center" prop="closePound" />
              <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['transport:land_transport_order:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['transport:land_transport_order:remove']"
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

    <!-- 添加或修改陆运单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="陆运单号" prop="code">
                              <el-input v-model="form.code" placeholder="请输入陆运单号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="物流公司编号" prop="logisticsId">
                              <el-input v-model="form.logisticsId" placeholder="请输入物流公司编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="物流公司名称" prop="logisticsName">
                              <el-input v-model="form.logisticsName" placeholder="请输入物流公司名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="装货地" prop="loadAddress">
                              <el-input v-model="form.loadAddress" placeholder="请输入装货地" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="目的地" prop="startAddress">
                              <el-input v-model="form.startAddress" placeholder="请输入目的地" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="是否开票" prop="isBill">
                              <el-input v-model="form.isBill" placeholder="请输入是否开票" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="计价单位" prop="valuateUnit">
                              <el-input v-model="form.valuateUnit" placeholder="请输入计价单位" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="费用单价" prop="unitPrice">
                              <el-input v-model="form.unitPrice" placeholder="请输入费用单价" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="结算磅" prop="closePound">
                              <el-input v-model="form.closePound" placeholder="请输入结算磅" />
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
  import { listLand_transport_order, getLand_transport_order, delLand_transport_order, addLand_transport_order, updateLand_transport_order } from "@/api/transport/land_transport_order";

  export default {
    name: "Land_transport_order",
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
        // 陆运单表格数据
        land_transport_orderList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        code: null,
                        logisticsId: null,
                        logisticsName: null,
                        loadAddress: null,
                        startAddress: null,
                        isBill: null,
                        valuateUnit: null,
                        unitPrice: null,
                        closePoundType: null,
                        closePound: null,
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
      /** 查询陆运单列表 */
      getList() {
        this.loading = true;
        listLand_transport_order(this.queryParams).then(response => {
          this.land_transport_orderList = response.rows;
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
                        logisticsId: null,
                        logisticsName: null,
                        loadAddress: null,
                        startAddress: null,
                        isBill: null,
                        valuateUnit: null,
                        unitPrice: null,
                        closePoundType: null,
                        closePound: null,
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
        this.title = "添加陆运单";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getLand_transport_order(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改陆运单";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              updateLand_transport_order(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addLand_transport_order(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除陆运单编号为"' + ids + '"的数据项？').then(function() {
          return delLand_transport_order(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('transport/land_transport_order/export', {
      ...this.queryParams
    }, `land_transport_order_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
