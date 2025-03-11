<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="产品编号" prop="code">
                    <el-input
                        v-model="queryParams.code"
                        placeholder="请输入产品编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="产品名称" prop="name">
                    <el-input
                        v-model="queryParams.name"
                        placeholder="请输入产品名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="产品标识" prop="flag">
                    <el-select v-model="queryParams.flag" placeholder="请选择产品标识" clearable>
                      <el-option
                          v-for="dict in dict.type.beta_product_flag"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                      />
                    </el-select>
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
            v-hasPermi="['business:product:add']"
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
            v-hasPermi="['business:product:edit']"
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
            v-hasPermi="['business:product:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['business:product:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="productList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="产品编号" align="center" prop="code" />
              <el-table-column label="产品名称" align="center" prop="name" />
              <el-table-column label="产品标识" align="center" prop="flag">
                <template slot-scope="scope">
                      <dict-tag :options="dict.type.beta_product_flag" :value="scope.row.flag"/>
                </template>
              </el-table-column>
              <el-table-column label="产品描述" align="center" prop="description" />
              <el-table-column label="产品图片" align="center" prop="productImg" width="100">
                <template slot-scope="scope">
                  <image-preview :src="scope.row.productImg" :width="50" :height="50"/>
                </template>
              </el-table-column>
              <el-table-column label="在线图片" align="center" prop="onlineImg" width="100">
                <template slot-scope="scope">
                  <image-preview :src="scope.row.onlineImg" :width="50" :height="50"/>
                </template>
              </el-table-column>
              <el-table-column label="离线图片" align="center" prop="offlineImg" width="100">
                <template slot-scope="scope">
                  <image-preview :src="scope.row.offlineImg" :width="50" :height="50"/>
                </template>
              </el-table-column>
              <el-table-column label="报警图片" align="center" prop="alarmImg" width="100">
                <template slot-scope="scope">
                  <image-preview :src="scope.row.alarmImg" :width="50" :height="50"/>
                </template>
              </el-table-column>
              <el-table-column label="运行图片" align="center" prop="runningImg" width="100">
                <template slot-scope="scope">
                  <image-preview :src="scope.row.runningImg" :width="50" :height="50"/>
                </template>
              </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['business:product:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['business:product:remove']"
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

    <!-- 添加或修改产品对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="产品编号" prop="code">
                              <el-input v-model="form.code" placeholder="请输入产品编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="产品名称" prop="name">
                              <el-input v-model="form.name" placeholder="请输入产品名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="产品标识" prop="flag">
                              <el-radio-group v-model="form.flag">
                                <el-radio
                                    v-for="dict in dict.type.beta_product_flag"
                                    :key="dict.value"
                                    :label="dict.value"
                                >{{dict.label}}</el-radio>
                              </el-radio-group>
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="产品描述" prop="description">
                              <el-input v-model="form.description" type="textarea" placeholder="请输入内容" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="产品图片" prop="productImg">
                              <image-upload v-model="form.productImg"/>
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="在线图片" prop="onlineImg">
                              <image-upload v-model="form.onlineImg"/>
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="离线图片" prop="offlineImg">
                              <image-upload v-model="form.offlineImg"/>
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="报警图片" prop="alarmImg">
                              <image-upload v-model="form.alarmImg"/>
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="运行图片" prop="runningImg">
                              <image-upload v-model="form.runningImg"/>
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
  import { listProduct, getProduct, delProduct, addProduct, updateProduct } from "@/api/business/product";

  export default {
    name: "Product",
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
        dicts: ['beta_product_flag'],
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
        // 产品表格数据
        productList: [],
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
                        flag: null,
                        description: null,
                        productImg: null,
                        onlineImg: null,
                        offlineImg: null,
                        alarmImg: null,
                        runningImg: null,
        },
        // 表单参数
        form: {},
        // 表单校验
        rules: {
                        code: [
                    { required: true, message: "产品编号不能为空", trigger: "blur" }
                  ],
                        name: [
                    { required: true, message: "产品名称不能为空", trigger: "blur" }
                  ],
                        flag: [
                    { required: true, message: "产品标识不能为空", trigger: "change" }
                  ],
                        description: [
                    { required: true, message: "产品描述不能为空", trigger: "blur" }
                  ],
                        productImg: [
                    { required: true, message: "产品图片不能为空", trigger: "blur" }
                  ],
                        onlineImg: [
                    { required: true, message: "在线图片不能为空", trigger: "blur" }
                  ],
                        offlineImg: [
                    { required: true, message: "离线图片不能为空", trigger: "blur" }
                  ],
                        alarmImg: [
                    { required: true, message: "报警图片不能为空", trigger: "blur" }
                  ],
                        runningImg: [
                    { required: true, message: "运行图片不能为空", trigger: "blur" }
                  ],
        }
      };
    },
    created() {
      this.getList();
    },
    methods: {
      /** 查询产品列表 */
      getList() {
        this.loading = true;
        listProduct(this.queryParams).then(response => {
          this.productList = response.rows;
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
                        flag: null,
                        description: null,
                        productImg: null,
                        onlineImg: null,
                        offlineImg: null,
                        alarmImg: null,
                        runningImg: null,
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
        this.title = "添加产品";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getProduct(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改产品";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              updateProduct(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addProduct(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除产品编号为"' + ids + '"的数据项？').then(function() {
          return delProduct(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('business/product/export', {
      ...this.queryParams
    }, `product_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
