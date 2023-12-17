<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="出库单" prop="storeOutboundId" v-if="!dialog">
        <store-outbound-select v-model="queryParams.storeOutboundId"/>
      </el-form-item>
      <el-form-item label="入库单" prop="storeStorageId">
        <store-storage-select v-model="queryParams.storeStorageId"/>
      </el-form-item>
      <el-form-item label="商品" prop="productId">
        <product-select v-model="queryParams.productId"/>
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
          v-hasPermi="['store:outbound_detail:add']"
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
          v-hasPermi="['store:outbound_detail:edit']"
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
          v-hasPermi="['store:outbound_detail:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5" v-if="false">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['store:outbound_detail:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="outbound_detailList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="出库单" align="center" prop="storeOutboundInfo.num" >
        <template slot-scope="scope">
          <div style="color: #4AB7BD;cursor: pointer" @click="displayInfo(scope.row)">{{ scope.row.storeOutboundInfo.num }}
          </div>
        </template>
      </el-table-column>
      <el-table-column label="入库单" align="center" prop="storeStorageInfo.num" />
      <el-table-column label="仓库" align="center" prop="storeOutboundInfo.storeUnitInfo.name" />
      <el-table-column label="商品" align="center" prop="productInfo.name" />
      <el-table-column label="商品数量" align="center" prop="productCount" />
      <el-table-column label="出库日期" align="center" prop="outboundDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.outboundDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" fixed="right">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['store:outbound_detail:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['store:outbound_detail:remove']"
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

    <!-- 添加或修改出库详情对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="出库单" prop="storeOutboundId">
          <store-outbound-select v-model="form.storeOutboundId" :disable="dialog || editStatus.disable"/>
        </el-form-item>
        <el-form-item label="入库单" prop="storeStorageId">
          <store-storage-select v-model="form.storeStorageId" :disable="editStatus.disable"/>
        </el-form-item>
        <el-form-item v-if="form.storeStorageId" label="商品" prop="productId">
          <store-outbound-detail-product-select v-model="form.productId" :store-storage-id="form.storeStorageId" :disable="editStatus.disable"/>
        </el-form-item>
        <el-form-item v-if="form.productId" label="商品数量" prop="productCount">
          <el-input v-model="form.productCount" placeholder="请输入商品数量" :readonly="editStatus.disable"/>
        </el-form-item>
        <el-form-item label="出库日期" prop="outboundDate">
          <el-date-picker clearable :disabled="editStatus.disable"
                          v-model="form.outboundDate"
                          type="date"
                          value-format="yyyy-MM-dd"
                          placeholder="请选择出库日期">
          </el-date-picker>
        </el-form-item>
      </el-form>
      <div v-if="!editStatus.disable" slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listOutbound_detail, getOutbound_detail, delOutbound_detail, addOutbound_detail, updateOutbound_detail } from "@/api/store/outbound_detail";
import StoreOutboundSelect from "@/components/StoreOutbound/StoreOutboundSelect.vue";
import StoreStorageSelect from "@/components/StoreStorage/StoreStorageSelect.vue";
import ProductSelect from "@/components/Product/ProductSelect.vue";
import StoreOutboundDetailProductSelect from "@/components/StoreOutboundDetail/StoreOutboundDetailProductSelect.vue";

export default {
  props: {
    value: {
      type: Number
    },
    dialog: {
      type: Boolean,
      default: false,
    }
  },
  components: {StoreOutboundDetailProductSelect, ProductSelect, StoreStorageSelect, StoreOutboundSelect},
  data() {
    return {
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
      // 出库详情表格数据
      outbound_detailList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        storeOutboundId: this.value,
        storeStorageId: null,
        storeUnitId: null,
        outboundDate: null,
        productId: null,
        productCount: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        storeOutboundId: [
          { required: true, message: "出库单id不能为空", trigger: "blur" }
        ],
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
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询出库详情列表 */
    getList() {
      this.loading = true;
      listOutbound_detail(this.queryParams).then(response => {
        this.outbound_detailList = response.rows;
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
        storeOutboundId: this.value,
        storeStorageId: null,
        storeUnitId: null,
        outboundDate: null,
        productId: null,
        productCount: null,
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
      this.form.storeOutboundId = this.dialog ? this.value : null;
      this.editStatus.disable = false;
      this.title = "添加出库详情";
    },
    displayInfo(row){
      this.reset();
      const id = row.id || this.ids
      getOutbound_detail(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.editStatus.disable = true;
        this.title = "出库详情信息";
      });
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getOutbound_detail(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.editStatus.disable = false;
        this.title = "修改出库详情";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateOutbound_detail(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addOutbound_detail(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除出库详情编号为"' + ids + '"的数据项？').then(function() {
        return delOutbound_detail(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('store/outbound_detail/export', {
        ...this.queryParams
      }, `outbound_detail_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
