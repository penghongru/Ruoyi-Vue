<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="入库单号" prop="num">
        <el-input
          v-model="queryParams.num"
          placeholder="请输入入库单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="仓库" prop="storeUnitId">
        <store-unit-select v-model="queryParams.storeUnitId"/>
      </el-form-item>
      <el-form-item label="入库日期" prop="storageDate">
        <el-date-picker clearable
          v-model="queryParams.storageDate"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择入库日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="采购单" prop="purchaseOrderId">
        <purchase-order-select v-model="queryParams.purchaseOrderId"/>
      </el-form-item>
      <el-form-item label="负责人" prop="principal">
        <user-select v-model="queryParams.principal"/>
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
          v-hasPermi="['store:storage:add']"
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
          v-hasPermi="['store:storage:edit']"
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
          v-hasPermi="['store:storage:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5" v-if="false">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['store:storage:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="storageList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="入库单号" align="center" prop="num" >
        <template slot-scope="scope">
          <div style="color: #4AB7BD;cursor: pointer" @click="displayStoreStorageInfo(scope.row)">{{ scope.row.num }}
          </div>
        </template>
      </el-table-column>
      <el-table-column label="仓库" align="center" prop="storeUnitInfo.name" />
      <el-table-column label="入库日期" align="center" prop="storageDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.storageDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="采购单" align="center" prop="purchaseOrderInfo.orderNum" />
      <el-table-column label="采购客户" align="center" prop="purchaseOrderInfo.supplierInfo.name" />
      <el-table-column label="负责人" align="center" prop="principalInfo.userName" />
      <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" fixed="right">
        <template slot-scope="scope">
            <el-row :gutter="20">
              <el-col :span="12">
                <el-button
                  size="mini"
                  type="text"
                  icon="el-icon-document"
                  @click="handleInspection(scope.row)"
                  v-hasPermi="['store:storage:edit']"
                >质检
                </el-button>
              </el-col>
              <el-col :span="12">
                <el-button
                  size="mini"
                  type="text"
                  icon="el-icon-s-order"
                  @click="handleDetail(scope.row)"
                  v-hasPermi="['store:storage:edit']"
                >详情
                </el-button>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="12">
                <el-button
                  size="mini"
                  type="text"
                  icon="el-icon-edit"
                  @click="handleUpdate(scope.row)"
                  v-hasPermi="['store:storage:edit']"
                >修改
                </el-button>
              </el-col>
              <el-col :span="12">
                <el-button
                  size="mini"
                  type="text"
                  icon="el-icon-delete"
                  @click="handleDelete(scope.row)"
                  v-hasPermi="['store:storage:remove']"
                >删除
                </el-button>
              </el-col>
            </el-row>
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

    <!-- 添加或修改入库对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="入库单号" prop="num">
          <el-input v-model="form.num" placeholder="请输入入库单号" :disabled="editStatus.disable"/>
        </el-form-item>
        <el-form-item label="仓库" prop="storeUnitId">
          <store-unit-select v-model="form.storeUnitId" :disable="editStatus.disable"/>
        </el-form-item>
        <el-form-item label="入库日期" prop="storageDate">
          <el-date-picker clearable :disabled="editStatus.disable"
            v-model="form.storageDate"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择入库日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="采购单" prop="purchaseOrderId">
          <purchase-order-select v-model="form.purchaseOrderId" :disable="editStatus.disable"/>
        </el-form-item>
        <el-form-item label="负责人" prop="principal">
          <user-select v-model="form.principal" :disable="editStatus.disable"/>
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" placeholder="请输入备注" :readonly="editStatus.disable"/>
        </el-form-item>
      </el-form>
      <div  v-if="!editStatus.disable" slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>


    <!-- 入库单详情对话框 -->
    <el-dialog :title="detail.title" :visible.sync="detail.open" width="60vw" append-to-body>
      <div style="width: 100%;height: 100%">
        <store-storage-detail-table v-model="detail.storeStorageId" :dialog="true"/>
      </div>
    </el-dialog>
    <!-- 入库单质检对话框 -->
    <el-dialog :title="inspection.title" :visible.sync="inspection.open" width="60vw" append-to-body>
      <div style="width: 100%;height: 100%">
        <store-storage-inspection-table v-model="inspection.storeStorageId" :dialog="true"/>
      </div>
    </el-dialog>

  </div>
</template>

<script>
import { listStorage, getStorage, delStorage, addStorage, updateStorage } from "@/api/store/storage";
import StoreUnitSelect from "@/components/StoreUnit/StoreUnitSelect.vue";
import PurchaseOrderSelect from "@/components/PurchaseOrder/PurchaseOrderSelect.vue";
import UserSelect from "@/components/SysUser/UserSelect.vue";
import StoreAgreementTable from "@/components/StoreUnit/StoreAgreementTable.vue";
import StoreStorageDetailTable from "@/components/StoreStorageDetail/StoreStorageDetailTable.vue";
import StoreStorageInspectionTable from "@/components/StoreStorageInspection/StoreStorageInspectionTable.vue";

export default {
  name: "Storage",
  components: {StoreStorageInspectionTable, StoreStorageDetailTable, UserSelect, PurchaseOrderSelect, StoreUnitSelect},
  data() {
    return {
      inspection: {
        open: false,
        storeStorageId: '',
        title: '',
      },
      detail: {
        open: false,
        storeStorageId: '',
        title: '',
      },
      editStatus: {
        disable: false,
      },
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
      // 入库表格数据
      storageList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        num: null,
        storeUnitId: null,
        storageDate: null,
        purchaseOrderId: null,
        supplierId: null,
        principal: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        storeUnitId: [
          { required: true, message: "仓库不能为空", trigger: "blur" }
        ],
        purchaseOrderId: [
          { required: true, message: "采购单不能为空", trigger: "blur" }
        ],
        supplierId: [
          { required: true, message: "采购客户不能为空", trigger: "blur" }
        ],
        principal: [
          { required: true, message: "负责人不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询入库列表 */
    getList() {
      this.loading = true;
      listStorage(this.queryParams).then(response => {
        this.storageList = response.rows;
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
        num: null,
        storeUnitId: null,
        storageDate: null,
        purchaseOrderId: null,
        supplierId: null,
        principal: null,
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
      this.ids = selection.map(item => item.id)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.editStatus.disable = false;
      this.title = "添加入库";
    },
    displayStoreStorageInfo(row) {
      this.reset();
      const id = row.id || this.ids
      getStorage(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.editStatus.disable = true;
        this.title = "入库信息";
      });
    },
    handleInspection(row) {
      this.inspection.open = true;
      this.inspection.storeStorageId = row.id;
      this.inspection.title = row.num + "质检信息"
    },
    handleDetail(row) {
      this.detail.open = true;
      this.detail.storeStorageId = row.id;
      this.detail.title = row.num + "详情信息"
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getStorage(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.editStatus.disable = false;
        this.title = "修改入库";
      });
    },
    /** 提交按钮 */
    submitForm() {
      console.log(this.form)
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateStorage(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addStorage(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除入库编号为"' + ids + '"的数据项？').then(function() {
        return delStorage(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('store/storage/export', {
        ...this.queryParams
      }, `storage_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
