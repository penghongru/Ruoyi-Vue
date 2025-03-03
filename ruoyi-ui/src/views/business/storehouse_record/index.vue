<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="仓库编号" prop="storehouseId">
                    <el-input
                        v-model="queryParams.storehouseId"
                        placeholder="请输入仓库编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="商品编号" prop="productId">
                    <el-input
                        v-model="queryParams.productId"
                        placeholder="请输入商品编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="商品名称" prop="productName">
                    <el-input
                        v-model="queryParams.productName"
                        placeholder="请输入商品名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="商品单位" prop="productUnit">
                    <el-input
                        v-model="queryParams.productUnit"
                        placeholder="请输入商品单位"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="入库单编号" prop="storageOrderId">
                    <el-input
                        v-model="queryParams.storageOrderId"
                        placeholder="请输入入库单编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="入库单编码" prop="storageOrderCode">
                    <el-input
                        v-model="queryParams.storageOrderCode"
                        placeholder="请输入入库单编码"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="出库单编号" prop="outboundOrderId">
                    <el-input
                        v-model="queryParams.outboundOrderId"
                        placeholder="请输入出库单编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="出库单编码" prop="outboundOrderCode">
                    <el-input
                        v-model="queryParams.outboundOrderCode"
                        placeholder="请输入出库单编码"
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
            v-hasPermi="['business:storehouse_record:add']"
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
            v-hasPermi="['business:storehouse_record:edit']"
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
            v-hasPermi="['business:storehouse_record:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['business:storehouse_record:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="storehouse_recordList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="仓库编号" align="center" prop="storehouseId" />
              <el-table-column label="商品编号" align="center" prop="productId" />
              <el-table-column label="商品名称" align="center" prop="productName" />
              <el-table-column label="商品单位" align="center" prop="productUnit" />
              <el-table-column label="类型" align="center" prop="type" />
              <el-table-column label="入库单编号" align="center" prop="storageOrderId" />
              <el-table-column label="入库单编码" align="center" prop="storageOrderCode" />
              <el-table-column label="出库单编号" align="center" prop="outboundOrderId" />
              <el-table-column label="出库单编码" align="center" prop="outboundOrderCode" />
              <el-table-column label="采购价格" align="center" prop="purchasePrice" />
              <el-table-column label="销售价格" align="center" prop="salePrice" />
              <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['business:storehouse_record:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['business:storehouse_record:remove']"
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

    <!-- 添加或修改出入库明细对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="仓库编号" prop="storehouseId">
                              <el-input v-model="form.storehouseId" placeholder="请输入仓库编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="商品编号" prop="productId">
                              <el-input v-model="form.productId" placeholder="请输入商品编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="商品名称" prop="productName">
                              <el-input v-model="form.productName" placeholder="请输入商品名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="商品单位" prop="productUnit">
                              <el-input v-model="form.productUnit" placeholder="请输入商品单位" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="入库单编号" prop="storageOrderId">
                              <el-input v-model="form.storageOrderId" placeholder="请输入入库单编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="入库单编码" prop="storageOrderCode">
                              <el-input v-model="form.storageOrderCode" placeholder="请输入入库单编码" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="出库单编号" prop="outboundOrderId">
                              <el-input v-model="form.outboundOrderId" placeholder="请输入出库单编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="出库单编码" prop="outboundOrderCode">
                              <el-input v-model="form.outboundOrderCode" placeholder="请输入出库单编码" />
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
  import { listStorehouse_record, getStorehouse_record, delStorehouse_record, addStorehouse_record, updateStorehouse_record } from "@/api/business/storehouse_record";

  export default {
    name: "Storehouse_record",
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
        // 出入库明细表格数据
        storehouse_recordList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        storehouseId: null,
                        productId: null,
                        productName: null,
                        productUnit: null,
                        type: null,
                        storageOrderId: null,
                        storageOrderCode: null,
                        outboundOrderId: null,
                        outboundOrderCode: null,
                        purchasePrice: null,
                        salePrice: null,
        },
        // 表单参数
        form: {},
        // 表单校验
        rules: {
                        storehouseId: [
                    { required: true, message: "仓库编号不能为空", trigger: "blur" }
                  ],
                        productId: [
                    { required: true, message: "商品编号不能为空", trigger: "blur" }
                  ],
                        productName: [
                    { required: true, message: "商品名称不能为空", trigger: "blur" }
                  ],
                        type: [
                    { required: true, message: "类型不能为空", trigger: "change" }
                  ],
        }
      };
    },
    created() {
      this.getList();
    },
    methods: {
      /** 查询出入库明细列表 */
      getList() {
        this.loading = true;
        listStorehouse_record(this.queryParams).then(response => {
          this.storehouse_recordList = response.rows;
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
                        storehouseId: null,
                        productId: null,
                        productName: null,
                        productUnit: null,
                        type: null,
                        storageOrderId: null,
                        storageOrderCode: null,
                        outboundOrderId: null,
                        outboundOrderCode: null,
                        purchasePrice: null,
                        salePrice: null,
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
        this.title = "添加出入库明细";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getStorehouse_record(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改出入库明细";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              updateStorehouse_record(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addStorehouse_record(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除出入库明细编号为"' + ids + '"的数据项？').then(function() {
          return delStorehouse_record(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('business/storehouse_record/export', {
      ...this.queryParams
    }, `storehouse_record_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
