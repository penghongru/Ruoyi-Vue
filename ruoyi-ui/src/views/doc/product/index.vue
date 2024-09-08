<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="名称" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="请输入名称"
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
          v-hasPermi="['doc:product:add']"
        >新增
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['doc:product:edit']"
        >修改
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['doc:product:remove']"
        >删除
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['doc:product:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="productList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="编号" align="center" prop="id" width="55"/>
      <el-table-column label="名称" align="center" prop="name" width="150"/>
      <el-table-column label="规格模版" align="center" width="800">
        <template slot-scope="scope">
          <el-tag
            :key="tag"
            v-for="tag in scope.row.specModals">
            {{ tag }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="运算公式" align="center" prop="operationFormula" width="800"/>
      <el-table-column label="备注" align="center" prop="remark" width="200"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['doc:product:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['doc:product:remove']"
          >删除
          </el-button>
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
            <el-form-item label="名称" prop="name">
              <el-input v-model="form.name" placeholder="请输入名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="规格模版">
              <div>
                <el-tag
                  :key="tag"
                  v-for="tag in specModals"
                  closable
                  :disable-transitions="false"
                  @close="handleClose(tag)">
                  {{ tag }}
                </el-tag>
                <el-input
                  class="input-new-tag"
                  v-if="modelEditVisible"
                  v-model="modelInputValue"
                  ref="saveTagInput"
                  size="small"
                  @keyup.enter.native="handleInputConfirm"
                  @blur="handleInputConfirm"
                >
                </el-input>
                <el-button v-else class="button-new-tag" size="small" @click="showInput">添加参数</el-button>
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="运算公式" prop="operationFormula">
              <el-input v-model="form.operationFormula" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-divider content-position="center">现货产品</el-divider>
        <el-row :gutter="10" class="mb8">
          <el-col :span="1.5">
            <el-button type="primary" icon="el-icon-plus" size="mini" @click="handleAddProductSpec">添加</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" icon="el-icon-delete" size="mini" @click="handleDeleteProductSpec">删除</el-button>
          </el-col>
        </el-row>
        <el-table :data="productSpecList" :row-class-name="rowProductSpecIndex" @selection-change="handleProductSpecSelectionChange" ref="productSpec">
          <el-table-column type="selection" width="50" align="center" :key="Math.random()"/>
          <el-table-column label="序号" align="center" prop="index" width="50" :key="Math.random()"/>
          <el-table-column label="名称" prop="name" width="150" :key="Math.random()">
            <template slot-scope="scope">
              <el-input v-model="scope.row.name" placeholder="请输入名称"/>
            </template>
          </el-table-column>
          <template v-for="model in specModals">
            <el-table-column :label="model" width="150" :key="Math.random()">
              <template slot-scope="scope">
                <el-input v-model="scope.row.settleList[model]" placeholder="请输入参数"/>
              </template>
            </el-table-column>
          </template>
          <el-table-column label="价格" prop="price" width="150" :key="Math.random()">
            <template slot-scope="scope">
              <el-input v-model="scope.row.price" placeholder="请输入价格">
                <template slot="prepend">¥</template>
              </el-input>
            </template>
          </el-table-column>
          <el-table-column label="单重" prop="unitWeight" width="150" :key="Math.random()">
            <template slot-scope="scope">
              <el-input v-model="scope.row.unitWeight" placeholder="请输入单重">
                <template slot="append">kg</template>
              </el-input>
            </template>
          </el-table-column>
        </el-table>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {addProduct, delProduct, getProduct, listProduct, updateProduct} from "@/api/doc/product";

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
  data() {
    return {
      modelEditVisible: false,
      modelInputValue: '',
      selection: [],
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 子表选中数据
      checkedProductSpec: [],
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
      // 产品规格表格数据
      productSpecList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        name: null,
        specModal: null,
        operationFormula: null,
      },
      specModals: [],
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        name: [
          {required: true, message: "名称不能为空", trigger: "blur"}
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    specChange() {
      this.$forceUpdate();
    },
    handleClose(tag) {
      this.specModals.splice(this.specModals.indexOf(tag), 1);
    },
    showInput() {
      this.modelEditVisible = true;
      this.$nextTick(_ => {
        this.$refs.saveTagInput.$refs.input.focus();
      });
    },

    handleInputConfirm() {
      let modelInputValue = this.modelInputValue;
      if (modelInputValue) {
        if (this.specModals === undefined) {
          this.specModals = [];
        }
        this.specModals.push(modelInputValue);
      }
      this.modelEditVisible = false;
      this.modelInputValue = '';
    },
    /** 查询产品列表 */
    getList() {
      this.loading = true;
      listProduct(this.queryParams).then(response => {
        for (let i = 0; i < response.rows.length; i++) {
          response.rows[i].specModals = JSON.parse(response.rows[i].specModal);
        }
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
        name: null,
        specModal: null,
        operationFormula: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
        remark: null
      };
      this.productSpecList = [];
      this.specModals = [];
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
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    onRowClick(row) {
      if (!this.singleSelect) {
        return;
      }
      this.$emit('onSingleSelect', row)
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
        if (response.data.specModal !== undefined && response.data.specModal !== null) {
          this.specModals = JSON.parse(response.data.specModal);
        }
        this.form = response.data;
        for (let i = 0; i < response.data.productSpecList.length; i++) {
          let settle = response.data.productSpecList[i].settle;
          if (settle === undefined || settle === null || settle === '') {
            response.data.productSpecList[i].settleList = {};
            for (let j = 0; j < this.specModals.length; j++) {
              response.data.productSpecList[i].settleList[this.specModals[j]] = "";
            }
          } else {
            this.$set(response.data.productSpecList[i], 'settleList', JSON.parse(settle))
          }
        }
        this.productSpecList = response.data.productSpecList;
        this.open = true;
        this.title = "修改产品";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        this.form.specModal = JSON.stringify(this.specModals);
        for (let i = 0; i < this.productSpecList.length; i++) {
          this.productSpecList[i].productName = this.form.name;
          this.productSpecList[i].settle = JSON.stringify(this.productSpecList[i].settleList);
        }
        if (valid) {
          this.form.productSpecList = this.productSpecList;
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
      this.$modal.confirm('是否确认删除产品编号为"' + ids + '"的数据项？').then(function () {
        return delProduct(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 产品规格序号 */
    rowProductSpecIndex({row, rowIndex}) {
      row.index = rowIndex + 1;
    },
    /** 产品规格添加按钮操作 */
    handleAddProductSpec() {
      let obj = {};
      obj.productName = "";
      obj.name = "";
      obj.settleList = {};
      for (let i = 0; i < this.specModals.length; i++) {
        obj.settleList[this.specModals[i]] = '';
      }
      obj.settle = "";
      obj.price = "";
      obj.unitWeight = "";
      obj.remark = "";
      this.productSpecList.push(obj);
    },
    /** 产品规格删除按钮操作 */
    handleDeleteProductSpec() {
      if (this.checkedProductSpec.length == 0) {
        this.$modal.msgError("请先选择要删除的产品规格数据");
      } else {
        const productSpecList = this.productSpecList;
        const checkedProductSpec = this.checkedProductSpec;
        this.productSpecList = productSpecList.filter(function (item) {
          return checkedProductSpec.indexOf(item.index) == -1
        });
      }
    },
    /** 复选框选中数据 */
    handleProductSpecSelectionChange(selection) {
      this.checkedProductSpec = selection.map(item => item.index)
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('doc/product/export', {
        ...this.queryParams
      }, `product_${new Date().getTime()}.xlsx`)
    }
  }
}
;
</script>
<style>

.el-tag + .el-tag {
  margin-left: 10px;
  margin-bottom: 5px;
}

.button-new-tag {
  margin-left: 10px;
  height: 32px;
  line-height: 30px;
  padding-top: 0;
  padding-bottom: 0;
}

.input-new-tag {
  width: 90px;
  margin-left: 10px;
  vertical-align: bottom;
}
</style>
