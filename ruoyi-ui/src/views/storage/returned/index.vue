<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="退货单号" prop="returnedNo">
        <el-input
          v-model="queryParams.returnedNo"
          placeholder="请输入退货单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="仓库id" prop="storehouseId">
        <el-input
          v-model="queryParams.storehouseId"
          placeholder="请输入仓库id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="仓库名称" prop="storehouseName">
        <el-input
          v-model="queryParams.storehouseName"
          placeholder="请输入仓库名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="负责人id" prop="responseId">
        <el-input
          v-model="queryParams.responseId"
          placeholder="请输入负责人id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="负责人名称" prop="responseName">
        <el-input
          v-model="queryParams.responseName"
          placeholder="请输入负责人名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="供应商id" prop="supplierId">
        <el-input
          v-model="queryParams.supplierId"
          placeholder="请输入供应商id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="供应商名称" prop="supplierName">
        <el-input
          v-model="queryParams.supplierName"
          placeholder="请输入供应商名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="退货日期" prop="returnedDate">
        <el-date-picker clearable
                        v-model="queryParams.returnedDate"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择退货日期">
        </el-date-picker>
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
          v-hasPermi="['storage:returned:add']"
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
          v-hasPermi="['storage:returned:edit']"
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
          v-hasPermi="['storage:returned:remove']"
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
          v-hasPermi="['storage:returned:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="returnedList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="主键id" align="center" prop="id"/>
      <el-table-column label="退货单号" align="center" prop="returnedNo"/>
      <el-table-column label="仓库id" align="center" prop="storehouseId"/>
      <el-table-column label="仓库名称" align="center" prop="storehouseName"/>
      <el-table-column label="负责人id" align="center" prop="responseId"/>
      <el-table-column label="负责人名称" align="center" prop="responseName"/>
      <el-table-column label="供应商id" align="center" prop="supplierId"/>
      <el-table-column label="供应商名称" align="center" prop="supplierName"/>
      <el-table-column label="退货日期" align="center" prop="returnedDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.returnedDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['storage:returned:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['storage:returned:remove']"
          >删除
          </el-button>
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

    <!-- 添加或修改退货对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="退货单号" prop="returnedNo">
              <el-input v-model="form.returnedNo" placeholder="请输入退货单号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="仓库id" prop="storehouseId">
              <el-input v-model="form.storehouseId" placeholder="请输入仓库id"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="仓库名称" prop="storehouseName">
              <el-input v-model="form.storehouseName" placeholder="请输入仓库名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="负责人id" prop="responseId">
              <el-input v-model="form.responseId" placeholder="请输入负责人id"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="负责人名称" prop="responseName">
              <el-input v-model="form.responseName" placeholder="请输入负责人名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="供应商id" prop="supplierId">
              <el-input v-model="form.supplierId" placeholder="请输入供应商id"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="供应商名称" prop="supplierName">
              <el-input v-model="form.supplierName" placeholder="请输入供应商名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="退货日期" prop="returnedDate">
              <el-date-picker clearable
                              v-model="form.returnedDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择退货日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-divider content-position="center">退货详情信息</el-divider>
        <el-row :gutter="10" class="mb8">
          <el-col :span="1.5">
            <el-button type="primary" icon="el-icon-plus" size="mini" @click="handleAddReturnedDetail">添加</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" icon="el-icon-delete" size="mini" @click="handleDeleteReturnedDetail">删除</el-button>
          </el-col>
        </el-row>
        <el-table :data="returnedDetailList" :row-class-name="rowReturnedDetailIndex" @selection-change="handleReturnedDetailSelectionChange" ref="returnedDetail">
          <el-table-column type="selection" width="50" align="center"/>
          <el-table-column label="序号" align="center" prop="index" width="50"/>
          <el-table-column label="商品id" prop="productId" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.productId" placeholder="请输入商品id"/>
            </template>
          </el-table-column>
          <el-table-column label="店铺SKU" prop="storeSku" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.storeSku" placeholder="请输入店铺SKU"/>
            </template>
          </el-table-column>
          <el-table-column label="sku" prop="sku" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.sku" placeholder="请输入sku"/>
            </template>
          </el-table-column>
          <el-table-column label="商品编号" prop="productNo" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.productNo" placeholder="请输入商品编号"/>
            </template>
          </el-table-column>
          <el-table-column label="正规JAN" prop="jan" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.jan" placeholder="请输入正规JAN"/>
            </template>
          </el-table-column>
          <el-table-column label="单价" prop="unitPrice" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.unitPrice" placeholder="请输入单价"/>
            </template>
          </el-table-column>
          <el-table-column label="年份" prop="year" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.year" placeholder="请输入年份"/>
            </template>
          </el-table-column>
          <el-table-column label="类别id" prop="typeId" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.typeId" placeholder="请输入类别id"/>
            </template>
          </el-table-column>
          <el-table-column label="类别名称" prop="typeName" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.typeName" placeholder="请输入类别名称"/>
            </template>
          </el-table-column>
          <el-table-column label="分类id" prop="categoryId" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.categoryId" placeholder="请输入分类id"/>
            </template>
          </el-table-column>
          <el-table-column label="分类名称" prop="categoryName" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.categoryName" placeholder="请输入分类名称"/>
            </template>
          </el-table-column>
          <el-table-column label="数量" prop="count" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.count" placeholder="请输入数量"/>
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
import {listReturned, getReturned, delReturned, addReturned, updateReturned} from "@/api/storage/returned";

export default {
  name: "Returned",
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
      // 子表选中数据
      checkedReturnedDetail: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 退货表格数据
      returnedList: [],
      // 退货详情表格数据
      returnedDetailList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        returnedNo: null,
        storehouseId: null,
        storehouseName: null,
        responseId: null,
        responseName: null,
        supplierId: null,
        supplierName: null,
        returnedDate: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        returnedNo: [
          {required: true, message: "退货单号不能为空", trigger: "blur"}
        ],
        storehouseId: [
          {required: true, message: "仓库id不能为空", trigger: "blur"}
        ],
        storehouseName: [
          {required: true, message: "仓库名称不能为空", trigger: "blur"}
        ],
        responseId: [
          {required: true, message: "负责人id不能为空", trigger: "blur"}
        ],
        responseName: [
          {required: true, message: "负责人名称不能为空", trigger: "blur"}
        ],
        supplierId: [
          {required: true, message: "供应商id不能为空", trigger: "blur"}
        ],
        supplierName: [
          {required: true, message: "供应商名称不能为空", trigger: "blur"}
        ],
        returnedDate: [
          {required: true, message: "退货日期不能为空", trigger: "blur"}
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询退货列表 */
    getList() {
      this.loading = true;
      listReturned(this.queryParams).then(response => {
        this.returnedList = response.rows;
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
        returnedNo: null,
        storehouseId: null,
        storehouseName: null,
        responseId: null,
        responseName: null,
        supplierId: null,
        supplierName: null,
        returnedDate: null,
        remark: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      };
      this.returnedDetailList = [];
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
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加退货";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getReturned(id).then(response => {
        this.form = response.data;
        this.returnedDetailList = response.data.returnedDetailList;
        this.open = true;
        this.title = "修改退货";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.form.returnedDetailList = this.returnedDetailList;
          if (this.form.id != null) {
            updateReturned(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addReturned(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除退货编号为"' + ids + '"的数据项？').then(function () {
        return delReturned(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 退货详情序号 */
    rowReturnedDetailIndex({row, rowIndex}) {
      row.index = rowIndex + 1;
    },
    /** 退货详情添加按钮操作 */
    handleAddReturnedDetail() {
      let obj = {};
      obj.productId = "";
      obj.storeSku = "";
      obj.sku = "";
      obj.productNo = "";
      obj.jan = "";
      obj.unitPrice = "";
      obj.year = "";
      obj.typeId = "";
      obj.typeName = "";
      obj.categoryId = "";
      obj.categoryName = "";
      obj.img = "";
      obj.count = "";
      obj.remark = "";
      this.returnedDetailList.push(obj);
    },
    /** 退货详情删除按钮操作 */
    handleDeleteReturnedDetail() {
      if (this.checkedReturnedDetail.length == 0) {
        this.$modal.msgError("请先选择要删除的退货详情数据");
      } else {
        const returnedDetailList = this.returnedDetailList;
        const checkedReturnedDetail = this.checkedReturnedDetail;
        this.returnedDetailList = returnedDetailList.filter(function (item) {
          return checkedReturnedDetail.indexOf(item.index) == -1
        });
      }
    },
    /** 复选框选中数据 */
    handleReturnedDetailSelectionChange(selection) {
      this.checkedReturnedDetail = selection.map(item => item.index)
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('storage/returned/export', {
        ...this.queryParams
      }, `returned_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
