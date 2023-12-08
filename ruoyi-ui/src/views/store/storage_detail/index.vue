<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="入库单id" prop="storeStorageId">
        <el-input
          v-model="queryParams.storeStorageId"
          placeholder="请输入入库单id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="仓库id" prop="storeUnitId">
        <el-input
          v-model="queryParams.storeUnitId"
          placeholder="请输入仓库id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="入库日期" prop="storageDate">
        <el-date-picker clearable
          v-model="queryParams.storageDate"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择入库日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="商品id" prop="productId">
        <el-input
          v-model="queryParams.productId"
          placeholder="请输入商品id"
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
      <el-form-item label="商品采购单价" prop="purchaseUnitPrice">
        <el-input
          v-model="queryParams.purchaseUnitPrice"
          placeholder="请输入商品采购单价"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="商品开票单价" prop="purchaseInvoicePrice">
        <el-input
          v-model="queryParams.purchaseInvoicePrice"
          placeholder="请输入商品开票单价"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="采购单id" prop="purchaseOrderId">
        <el-input
          v-model="queryParams.purchaseOrderId"
          placeholder="请输入采购单id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="开票信息" prop="invoiceInfo">
        <el-input
          v-model="queryParams.invoiceInfo"
          placeholder="请输入开票信息"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="超掉量扣款" prop="dropDeduction">
        <el-input
          v-model="queryParams.dropDeduction"
          placeholder="请输入超掉量扣款"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="车队id" prop="fleetId">
        <el-input
          v-model="queryParams.fleetId"
          placeholder="请输入车队id"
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
          v-hasPermi="['store:storage_detail:add']"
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
          v-hasPermi="['store:storage_detail:edit']"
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
          v-hasPermi="['store:storage_detail:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['store:storage_detail:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="storage_detailList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="主键id" align="center" prop="id" />
      <el-table-column label="入库单id" align="center" prop="storeStorageId" />
      <el-table-column label="仓库id" align="center" prop="storeUnitId" />
      <el-table-column label="入库日期" align="center" prop="storageDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.storageDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="商品id" align="center" prop="productId" />
      <el-table-column label="商品数量" align="center" prop="productCount" />
      <el-table-column label="商品采购单价" align="center" prop="purchaseUnitPrice" />
      <el-table-column label="商品开票单价" align="center" prop="purchaseInvoicePrice" />
      <el-table-column label="采购单id" align="center" prop="purchaseOrderId" />
      <el-table-column label="开票信息" align="center" prop="invoiceInfo" />
      <el-table-column label="超掉量扣款" align="center" prop="dropDeduction" />
      <el-table-column label="车队id" align="center" prop="fleetId" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['store:storage_detail:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['store:storage_detail:remove']"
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

    <!-- 添加或修改入库详情对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="入库单id" prop="storeStorageId">
          <el-input v-model="form.storeStorageId" placeholder="请输入入库单id" />
        </el-form-item>
        <el-form-item label="仓库id" prop="storeUnitId">
          <el-input v-model="form.storeUnitId" placeholder="请输入仓库id" />
        </el-form-item>
        <el-form-item label="入库日期" prop="storageDate">
          <el-date-picker clearable
            v-model="form.storageDate"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择入库日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="商品id" prop="productId">
          <el-input v-model="form.productId" placeholder="请输入商品id" />
        </el-form-item>
        <el-form-item label="商品数量" prop="productCount">
          <el-input v-model="form.productCount" placeholder="请输入商品数量" />
        </el-form-item>
        <el-form-item label="商品采购单价" prop="purchaseUnitPrice">
          <el-input v-model="form.purchaseUnitPrice" placeholder="请输入商品采购单价" />
        </el-form-item>
        <el-form-item label="商品开票单价" prop="purchaseInvoicePrice">
          <el-input v-model="form.purchaseInvoicePrice" placeholder="请输入商品开票单价" />
        </el-form-item>
        <el-form-item label="采购单id" prop="purchaseOrderId">
          <el-input v-model="form.purchaseOrderId" placeholder="请输入采购单id" />
        </el-form-item>
        <el-form-item label="开票信息" prop="invoiceInfo">
          <el-input v-model="form.invoiceInfo" placeholder="请输入开票信息" />
        </el-form-item>
        <el-form-item label="超掉量扣款" prop="dropDeduction">
          <el-input v-model="form.dropDeduction" placeholder="请输入超掉量扣款" />
        </el-form-item>
        <el-form-item label="车队id" prop="fleetId">
          <el-input v-model="form.fleetId" placeholder="请输入车队id" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listStorage_detail, getStorage_detail, delStorage_detail, addStorage_detail, updateStorage_detail } from "@/api/store/storage_detail";

export default {
  name: "Storage_detail",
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
      // 入库详情表格数据
      storage_detailList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        storeStorageId: null,
        storeUnitId: null,
        storageDate: null,
        productId: null,
        productCount: null,
        purchaseUnitPrice: null,
        purchaseInvoicePrice: null,
        purchaseOrderId: null,
        invoiceInfo: null,
        dropDeduction: null,
        fleetId: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        storeStorageId: [
          { required: true, message: "入库单id不能为空", trigger: "blur" }
        ],
        storeUnitId: [
          { required: true, message: "仓库id不能为空", trigger: "blur" }
        ],
        productId: [
          { required: true, message: "商品id不能为空", trigger: "blur" }
        ],
        productCount: [
          { required: true, message: "商品数量不能为空", trigger: "blur" }
        ],
        purchaseUnitPrice: [
          { required: true, message: "商品采购单价不能为空", trigger: "blur" }
        ],
        purchaseInvoicePrice: [
          { required: true, message: "商品开票单价不能为空", trigger: "blur" }
        ],
        purchaseOrderId: [
          { required: true, message: "采购单id不能为空", trigger: "blur" }
        ],
        fleetId: [
          { required: true, message: "车队id不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询入库详情列表 */
    getList() {
      this.loading = true;
      listStorage_detail(this.queryParams).then(response => {
        this.storage_detailList = response.rows;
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
        storeStorageId: null,
        storeUnitId: null,
        storageDate: null,
        productId: null,
        productCount: null,
        purchaseUnitPrice: null,
        purchaseInvoicePrice: null,
        purchaseOrderId: null,
        invoiceInfo: null,
        dropDeduction: null,
        fleetId: null,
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
      this.ids = selection.map(item => item.id)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加入库详情";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getStorage_detail(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改入库详情";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateStorage_detail(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addStorage_detail(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除入库详情编号为"' + ids + '"的数据项？').then(function() {
        return delStorage_detail(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('store/storage_detail/export', {
        ...this.queryParams
      }, `storage_detail_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
