<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="集装箱编号" prop="containerNo">
                    <el-input
                        v-model="queryParams.containerNo"
                        placeholder="请输入集装箱编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="商品id" prop="productId">
                    <el-input
                        v-model="queryParams.productId"
                        placeholder="请输入商品id"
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
                  <el-form-item label="商品数量" prop="productCount">
                    <el-input
                        v-model="queryParams.productCount"
                        placeholder="请输入商品数量"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="商品采购价" prop="productPurchasePrice">
                    <el-input
                        v-model="queryParams.productPurchasePrice"
                        placeholder="请输入商品采购价"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="商品销售价" prop="productSalesPrice">
                    <el-input
                        v-model="queryParams.productSalesPrice"
                        placeholder="请输入商品销售价"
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
            v-hasPermi="['business:container:add']"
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
            v-hasPermi="['business:container:edit']"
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
            v-hasPermi="['business:container:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['business:container:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="containerList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="集装箱ID" align="center" prop="containerId" />
              <el-table-column label="集装箱编号" align="center" prop="containerNo" />
              <el-table-column label="商品id" align="center" prop="productId" />
              <el-table-column label="商品名称" align="center" prop="productName" />
              <el-table-column label="商品数量" align="center" prop="productCount" />
              <el-table-column label="商品采购价" align="center" prop="productPurchasePrice" />
              <el-table-column label="商品销售价" align="center" prop="productSalesPrice" />
              <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['business:container:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['business:container:remove']"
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

    <!-- 添加或修改集装箱对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="集装箱编号" prop="containerNo">
                              <el-input v-model="form.containerNo" placeholder="请输入集装箱编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="商品id" prop="productId">
                              <el-input v-model="form.productId" placeholder="请输入商品id" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="商品名称" prop="productName">
                              <el-input v-model="form.productName" placeholder="请输入商品名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="商品数量" prop="productCount">
                              <el-input v-model="form.productCount" placeholder="请输入商品数量" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="商品采购价" prop="productPurchasePrice">
                              <el-input v-model="form.productPurchasePrice" placeholder="请输入商品采购价" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="商品销售价" prop="productSalesPrice">
                              <el-input v-model="form.productSalesPrice" placeholder="请输入商品销售价" />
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
  import { listContainer, getContainer, delContainer, addContainer, updateContainer } from "@/api/business/container";

  export default {
    name: "Container",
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
        // 集装箱表格数据
              containerList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        containerNo: null,
                        productId: null,
                        productName: null,
                        productCount: null,
                        productPurchasePrice: null,
                        productSalesPrice: null,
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
      /** 查询集装箱列表 */
      getList() {
        this.loading = true;
        listContainer(this.queryParams).then(response => {
          this.containerList = response.rows;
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
                        containerId: null,
                        containerNo: null,
                        productId: null,
                        productName: null,
                        productCount: null,
                        productPurchasePrice: null,
                        productSalesPrice: null,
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
        this.ids = selection.map(item => item.containerId)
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
        this.title = "添加集装箱";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const containerId = row.containerId || this.ids
        getContainer(containerId).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改集装箱";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.containerId != null) {
              updateContainer(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addContainer(this.form).then(response => {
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
        const containerIds = row.containerId || this.ids;
        this.$modal.confirm('是否确认删除集装箱编号为"' + containerIds + '"的数据项？').then(function() {
          return delContainer(containerIds);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('business/container/export', {
      ...this.queryParams
    }, `container_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
