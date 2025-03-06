<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="海运单号" prop="code">
                    <el-input
                        v-model="queryParams.code"
                        placeholder="请输入海运单号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="船公司编号" prop="shipCompanyId">
                    <el-input
                        v-model="queryParams.shipCompanyId"
                        placeholder="请输入船公司编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="船公司名称" prop="shipCompanyName">
                    <el-input
                        v-model="queryParams.shipCompanyName"
                        placeholder="请输入船公司名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="起始港" prop="startPort">
                    <el-input
                        v-model="queryParams.startPort"
                        placeholder="请输入起始港"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="订舱日期">
                    <el-date-picker
                        v-model="dateRangeOrderCabinDate"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="订舱数量" prop="orderCabinCount">
                    <el-input
                        v-model="queryParams.orderCabinCount"
                        placeholder="请输入订舱数量"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="实际装舱数量" prop="loadCabinCount">
                    <el-input
                        v-model="queryParams.loadCabinCount"
                        placeholder="请输入实际装舱数量"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="是否价格保护" prop="isPriceProtect">
                    <el-input
                        v-model="queryParams.isPriceProtect"
                        placeholder="请输入是否价格保护"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="驳点基础价格" prop="moorPrice">
                    <el-input
                        v-model="queryParams.moorPrice"
                        placeholder="请输入驳点基础价格"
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
            v-hasPermi="['transport:sea_transport_order:add']"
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
            v-hasPermi="['transport:sea_transport_order:edit']"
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
            v-hasPermi="['transport:sea_transport_order:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['transport:sea_transport_order:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="sea_transport_orderList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="海运单号" align="center" prop="code" />
              <el-table-column label="船公司编号" align="center" prop="shipCompanyId" />
              <el-table-column label="船公司名称" align="center" prop="shipCompanyName" />
              <el-table-column label="起始港" align="center" prop="startPort" />
              <el-table-column label="订舱日期" align="center" prop="orderCabinDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.orderCabinDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="订舱数量" align="center" prop="orderCabinCount" />
              <el-table-column label="实际装舱数量" align="center" prop="loadCabinCount" />
              <el-table-column label="是否价格保护" align="center" prop="isPriceProtect" />
              <el-table-column label="驳点基础价格" align="center" prop="moorPrice" />
              <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['transport:sea_transport_order:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['transport:sea_transport_order:remove']"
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

    <!-- 添加或修改海运单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="海运单号" prop="code">
                              <el-input v-model="form.code" placeholder="请输入海运单号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="船公司编号" prop="shipCompanyId">
                              <el-input v-model="form.shipCompanyId" placeholder="请输入船公司编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="船公司名称" prop="shipCompanyName">
                              <el-input v-model="form.shipCompanyName" placeholder="请输入船公司名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="起始港" prop="startPort">
                              <el-input v-model="form.startPort" placeholder="请输入起始港" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="订舱日期" prop="orderCabinDate">
                              <el-date-picker clearable
                                              v-model="form.orderCabinDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择订舱日期">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="订舱数量" prop="orderCabinCount">
                              <el-input v-model="form.orderCabinCount" placeholder="请输入订舱数量" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="实际装舱数量" prop="loadCabinCount">
                              <el-input v-model="form.loadCabinCount" placeholder="请输入实际装舱数量" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="是否价格保护" prop="isPriceProtect">
                              <el-input v-model="form.isPriceProtect" placeholder="请输入是否价格保护" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="驳点基础价格" prop="moorPrice">
                              <el-input v-model="form.moorPrice" placeholder="请输入驳点基础价格" />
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
  import { listSea_transport_order, getSea_transport_order, delSea_transport_order, addSea_transport_order, updateSea_transport_order } from "@/api/transport/sea_transport_order";

  export default {
    name: "Sea_transport_order",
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
        // 海运单表格数据
        sea_transport_orderList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 删除标志时间范围
        dateRangeOrderCabinDate: [],
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        code: null,
                        shipCompanyId: null,
                        shipCompanyName: null,
                        startPort: null,
                        orderCabinDate: null,
                        orderCabinCount: null,
                        loadCabinCount: null,
                        isPriceProtect: null,
                        moorPrice: null,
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
      /** 查询海运单列表 */
      getList() {
        this.loading = true;
        this.queryParams.params = {};
        if (null != this.dateRangeOrderCabinDate && '' != this.dateRangeOrderCabinDate) {
          this.queryParams.params["beginOrderCabinDate"] = this.dateRangeOrderCabinDate[0];
          this.queryParams.params["endOrderCabinDate"] = this.dateRangeOrderCabinDate[1];
        }
        listSea_transport_order(this.queryParams).then(response => {
          this.sea_transport_orderList = response.rows;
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
                        shipCompanyId: null,
                        shipCompanyName: null,
                        startPort: null,
                        orderCabinDate: null,
                        orderCabinCount: null,
                        loadCabinCount: null,
                        isPriceProtect: null,
                        moorPrice: null,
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
        this.dateRangeOrderCabinDate = [];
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
        this.title = "添加海运单";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getSea_transport_order(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改海运单";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              updateSea_transport_order(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addSea_transport_order(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除海运单编号为"' + ids + '"的数据项？').then(function() {
          return delSea_transport_order(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('transport/sea_transport_order/export', {
      ...this.queryParams
    }, `sea_transport_order_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
