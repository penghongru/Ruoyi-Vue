<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="产品编号" prop="productId">
                    <el-input
                        v-model="queryParams.productId"
                        placeholder="请输入产品编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="属性编号" prop="code">
                    <el-input
                        v-model="queryParams.code"
                        placeholder="请输入属性编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="属性名称" prop="name">
                    <el-input
                        v-model="queryParams.name"
                        placeholder="请输入属性名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="属性单位" prop="unit">
                    <el-input
                        v-model="queryParams.unit"
                        placeholder="请输入属性单位"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="最大值" prop="max">
                    <el-input
                        v-model="queryParams.max"
                        placeholder="请输入最大值"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="最小值" prop="min">
                    <el-input
                        v-model="queryParams.min"
                        placeholder="请输入最小值"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="属性图标" prop="icon">
                    <el-input
                        v-model="queryParams.icon"
                        placeholder="请输入属性图标"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="属性分组" prop="gro">
                    <el-input
                        v-model="queryParams.gro"
                        placeholder="请输入属性分组"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="是否累计" prop="isAccumulate">
                    <el-input
                        v-model="queryParams.isAccumulate"
                        placeholder="请输入是否累计"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="是否显示" prop="isShow">
                    <el-input
                        v-model="queryParams.isShow"
                        placeholder="请输入是否显示"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="是否图表" prop="isChart">
                    <el-input
                        v-model="queryParams.isChart"
                        placeholder="请输入是否图表"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="是否设置值" prop="isSetter">
                    <el-input
                        v-model="queryParams.isSetter"
                        placeholder="请输入是否设置值"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="是否组态显示" prop="isGroup">
                    <el-input
                        v-model="queryParams.isGroup"
                        placeholder="请输入是否组态显示"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="是否报警" prop="isAlarm">
                    <el-input
                        v-model="queryParams.isAlarm"
                        placeholder="请输入是否报警"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="1级报警值" prop="alarm1">
                    <el-input
                        v-model="queryParams.alarm1"
                        placeholder="请输入1级报警值"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="2级报警值" prop="alarm2">
                    <el-input
                        v-model="queryParams.alarm2"
                        placeholder="请输入2级报警值"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="3级报警值" prop="alarm3">
                    <el-input
                        v-model="queryParams.alarm3"
                        placeholder="请输入3级报警值"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="报警标识" prop="errorFlag">
                    <el-input
                        v-model="queryParams.errorFlag"
                        placeholder="请输入报警标识"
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
            v-hasPermi="['business:product_property:add']"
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
            v-hasPermi="['business:product_property:edit']"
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
            v-hasPermi="['business:product_property:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['business:product_property:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="product_propertyList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="产品编号" align="center" prop="productId" />
              <el-table-column label="属性编号" align="center" prop="code" />
              <el-table-column label="属性名称" align="center" prop="name" />
              <el-table-column label="属性单位" align="center" prop="unit" />
              <el-table-column label="最大值" align="center" prop="max" />
              <el-table-column label="最小值" align="center" prop="min" />
              <el-table-column label="属性图标" align="center" prop="icon" />
              <el-table-column label="属性分组" align="center" prop="gro" />
              <el-table-column label="属性类型" align="center" prop="type" />
              <el-table-column label="是否累计" align="center" prop="isAccumulate" />
              <el-table-column label="是否显示" align="center" prop="isShow" />
              <el-table-column label="是否图表" align="center" prop="isChart" />
              <el-table-column label="是否设置值" align="center" prop="isSetter" />
              <el-table-column label="是否组态显示" align="center" prop="isGroup" />
              <el-table-column label="是否报警" align="center" prop="isAlarm" />
              <el-table-column label="1级报警值" align="center" prop="alarm1" />
              <el-table-column label="2级报警值" align="center" prop="alarm2" />
              <el-table-column label="3级报警值" align="center" prop="alarm3" />
              <el-table-column label="报警标识" align="center" prop="errorFlag" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['business:product_property:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['business:product_property:remove']"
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

    <!-- 添加或修改产品属性对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="产品编号" prop="productId">
                              <el-input v-model="form.productId" placeholder="请输入产品编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="属性编号" prop="code">
                              <el-input v-model="form.code" placeholder="请输入属性编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="属性名称" prop="name">
                              <el-input v-model="form.name" placeholder="请输入属性名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="属性单位" prop="unit">
                              <el-input v-model="form.unit" placeholder="请输入属性单位" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="最大值" prop="max">
                              <el-input v-model="form.max" placeholder="请输入最大值" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="最小值" prop="min">
                              <el-input v-model="form.min" placeholder="请输入最小值" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="属性图标" prop="icon">
                              <el-input v-model="form.icon" placeholder="请输入属性图标" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="属性分组" prop="gro">
                              <el-input v-model="form.gro" placeholder="请输入属性分组" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="是否累计" prop="isAccumulate">
                              <el-input v-model="form.isAccumulate" placeholder="请输入是否累计" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="是否显示" prop="isShow">
                              <el-input v-model="form.isShow" placeholder="请输入是否显示" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="是否图表" prop="isChart">
                              <el-input v-model="form.isChart" placeholder="请输入是否图表" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="是否设置值" prop="isSetter">
                              <el-input v-model="form.isSetter" placeholder="请输入是否设置值" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="是否组态显示" prop="isGroup">
                              <el-input v-model="form.isGroup" placeholder="请输入是否组态显示" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="是否报警" prop="isAlarm">
                              <el-input v-model="form.isAlarm" placeholder="请输入是否报警" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="1级报警值" prop="alarm1">
                              <el-input v-model="form.alarm1" placeholder="请输入1级报警值" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="2级报警值" prop="alarm2">
                              <el-input v-model="form.alarm2" placeholder="请输入2级报警值" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="3级报警值" prop="alarm3">
                              <el-input v-model="form.alarm3" placeholder="请输入3级报警值" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="报警标识" prop="errorFlag">
                              <el-input v-model="form.errorFlag" placeholder="请输入报警标识" />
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
  import { listProduct_property, getProduct_property, delProduct_property, addProduct_property, updateProduct_property } from "@/api/business/product_property";

  export default {
    name: "Product_property",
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
        // 产品属性表格数据
        product_propertyList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        productId: null,
                        code: null,
                        name: null,
                        unit: null,
                        max: null,
                        min: null,
                        icon: null,
                        gro: null,
                        type: null,
                        isAccumulate: null,
                        isShow: null,
                        isChart: null,
                        isSetter: null,
                        isGroup: null,
                        isAlarm: null,
                        alarm1: null,
                        alarm2: null,
                        alarm3: null,
                        errorFlag: null,
        },
        // 表单参数
        form: {},
        // 表单校验
        rules: {
                        productId: [
                    { required: true, message: "产品编号不能为空", trigger: "blur" }
                  ],
                        code: [
                    { required: true, message: "属性编号不能为空", trigger: "blur" }
                  ],
                        name: [
                    { required: true, message: "属性名称不能为空", trigger: "blur" }
                  ],
                        unit: [
                    { required: true, message: "属性单位不能为空", trigger: "blur" }
                  ],
                        max: [
                    { required: true, message: "最大值不能为空", trigger: "blur" }
                  ],
                        min: [
                    { required: true, message: "最小值不能为空", trigger: "blur" }
                  ],
                        icon: [
                    { required: true, message: "属性图标不能为空", trigger: "blur" }
                  ],
                        gro: [
                    { required: true, message: "属性分组不能为空", trigger: "blur" }
                  ],
                        type: [
                    { required: true, message: "属性类型不能为空", trigger: "change" }
                  ],
                        alarm1: [
                    { required: true, message: "1级报警值不能为空", trigger: "blur" }
                  ],
                        alarm2: [
                    { required: true, message: "2级报警值不能为空", trigger: "blur" }
                  ],
                        alarm3: [
                    { required: true, message: "3级报警值不能为空", trigger: "blur" }
                  ],
        }
      };
    },
    created() {
      this.getList();
    },
    methods: {
      /** 查询产品属性列表 */
      getList() {
        this.loading = true;
        listProduct_property(this.queryParams).then(response => {
          this.product_propertyList = response.rows;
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
                        productId: null,
                        code: null,
                        name: null,
                        unit: null,
                        max: null,
                        min: null,
                        icon: null,
                        gro: null,
                        type: null,
                        isAccumulate: null,
                        isShow: null,
                        isChart: null,
                        isSetter: null,
                        isGroup: null,
                        isAlarm: null,
                        alarm1: null,
                        alarm2: null,
                        alarm3: null,
                        errorFlag: null,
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
        this.title = "添加产品属性";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getProduct_property(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改产品属性";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              updateProduct_property(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addProduct_property(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除产品属性编号为"' + ids + '"的数据项？').then(function() {
          return delProduct_property(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('business/product_property/export', {
      ...this.queryParams
    }, `product_property_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
