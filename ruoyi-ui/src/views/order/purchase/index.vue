<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="100px">
      <el-form-item label="类型" prop="type">
        <el-select v-model="queryParams.type" placeholder="请选择类型" clearable>
          <el-option
            v-for="dict in dict.type.cy_purchase_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="采购单号" prop="code">
        <el-input
          v-model="queryParams.code"
          placeholder="请输入采购单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="产品名称" prop="productName">
        <el-input
          v-model="queryParams.productName"
          placeholder="请输入产品名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="采购日期">
        <el-date-picker
          v-model="dateRangePurchaseDate"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="预计来料日期">
        <el-date-picker
          v-model="dateRangeExpectedArrival"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="来料日期">
        <el-date-picker
          v-model="dateRangeActualArrival"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="是否有库存" prop="hasStock">
        <el-select v-model="queryParams.hasStock" placeholder="请选择库存状态" clearable>
          <el-option label="有库存" value="1"/>
          <el-option label="无库存" value="0"/>
        </el-select>
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
          <el-option
            v-for="dict in dict.type.cy_purchase_status"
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
          @click="handleAddSpotProduct"
          v-hasPermi="['order:purchase:add']"
        >新增现货产品采购
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAddMaterial"
          v-hasPermi="['order:purchase:add']"
        >新增材料采购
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
          v-hasPermi="['order:purchase:edit']"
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
          v-hasPermi="['order:purchase:remove']"
        >删除
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="purchaseList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="类型" align="center" prop="type">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.cy_purchase_type" :value="scope.row.type"/>
        </template>
      </el-table-column>
      <el-table-column label="采购单号" align="center" prop="code"/>
      <el-table-column label="产品名称" align="center" prop="productName"/>
      <el-table-column label="采购日期" align="center" prop="purchaseDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.purchaseDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="预计来料日期" align="center" prop="expectedArrival" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.expectedArrival, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="来料日期" align="center" prop="actualArrival" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.actualArrival, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="采购数量" align="center" prop="quantity">
        <template slot-scope="scope">
          <el-tag>{{ scope.row.quantity }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="是否有库存" align="center" prop="hasStock">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_yes_no_01" :value="scope.row.hasStock"/>
        </template>
      </el-table-column>
      <el-table-column label="状态" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.cy_purchase_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            v-if="scope.row.status === '制单中'"
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleBillFinish(scope.row)"
            v-hasPermi="['order:purchase:edit']"
          >制单完成
          </el-button>
          <el-button
            v-if="scope.row.status === '待审核'"
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleAgree(scope.row)"
            v-hasPermi="['order:purchase:approval']"
          >同意采购
          </el-button>
          <el-button
            v-if="scope.row.status === '待审核'"
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleReject(scope.row)"
            v-hasPermi="['order:purchase:approval']"
          >驳回采购
          </el-button>
          <el-button
            v-if="scope.row.status === '采购中'"
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleFinish(scope.row)"
            v-hasPermi="['order:purchase:edit']"
          >采购完成
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['order:purchase:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['order:purchase:remove']"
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

    <!-- 添加或修改采购单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="产品名称" prop="productName">
              <div @click="selectProduct(form)">
                <el-input v-model="form.productName" placeholder="请选择采购品" readonly/>
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="采购日期" prop="purchaseDate">
              <el-date-picker clearable
                              v-model="form.purchaseDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择采购日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="预计来料日期" prop="expectedArrival">
              <el-date-picker clearable
                              v-model="form.expectedArrival"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择预计来料日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="来料日期" prop="actualArrival">
              <el-date-picker clearable
                              v-model="form.actualArrival"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择来料日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="采购数量" prop="actualArrival">
              <el-input-number v-model="form.quantity" :min="0"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="采购单据" prop="purchaseDocuments">
              <file-upload v-model="form.purchaseDocuments"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="送货单据" prop="deliveryDocuments">
              <file-upload v-model="form.deliveryDocuments"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注">
              <editor v-model="form.remark" :min-height="192"/>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
      <inventory-single-select ref="inventorySingleSelect"/>
      <material-single-select ref="materialSingleSelect"/>
    </el-dialog>
  </div>
</template>

<script>
import {
  listPurchase,
  getPurchase,
  delPurchase,
  addPurchase,
  updatePurchase,
  billFinish,
  agreePurchase, rejectPurchase, finishPurchase
} from "@/api/order/purchase";
import UserSingleSelect from "@/views/system/user/user-single-select.vue";
import ProductSpecSingleSelect from "@/views/doc/product_spec/product-spec-single-select.vue";
import MaterialSingleSelect from "@/views/stock/material_list/material-single-select.vue";
import InventorySingleSelect from "@/views/stock/inventory_stock/inventory-single-select.vue";

export default {
  name: "Purchase",
  components: {InventorySingleSelect, MaterialSingleSelect, ProductSpecSingleSelect, UserSingleSelect},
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
  dicts: ['cy_purchase_status', 'cy_purchase_type', 'sys_yes_no_01'],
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
      // 采购单表格数据
      purchaseList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 备注时间范围
      dateRangePurchaseDate: [],
      // 备注时间范围
      dateRangeExpectedArrival: [],
      // 备注时间范围
      dateRangeActualArrival: [],
      // 备注时间范围
      dateRangeCreateTime: [],
      // 备注时间范围
      dateRangeUpdateTime: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        type: null,
        code: null,
        productName: null,
        purchaseDate: null,
        expectedArrival: null,
        actualArrival: null,
        hasStock: null,
        status: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        delFlag: [
          {required: true, message: "删除标记不能为空", trigger: "blur"}
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    selectProduct(data) {
      if (data.type === '现货产品') {
        this.$refs.inventorySingleSelect.startSelect(row => {
          console.log(row)
          data.productId = row.id;
          data.productName = row.productName;
        });
      } else if (data.type === '材料') {
        this.$refs.materialSingleSelect.startSelect(row => {
          data.productId = row.id;
          data.productName = row.productName;
        });
      } else {
        this.$modal.msgWarning("请先选择采购类型")
      }
    },
    /** 查询采购单列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.dateRangePurchaseDate && '' != this.dateRangePurchaseDate) {
        this.queryParams.params["beginPurchaseDate"] = this.dateRangePurchaseDate[0];
        this.queryParams.params["endPurchaseDate"] = this.dateRangePurchaseDate[1];
      }
      if (null != this.dateRangeExpectedArrival && '' != this.dateRangeExpectedArrival) {
        this.queryParams.params["beginExpectedArrival"] = this.dateRangeExpectedArrival[0];
        this.queryParams.params["endExpectedArrival"] = this.dateRangeExpectedArrival[1];
      }
      if (null != this.dateRangeActualArrival && '' != this.dateRangeActualArrival) {
        this.queryParams.params["beginActualArrival"] = this.dateRangeActualArrival[0];
        this.queryParams.params["endActualArrival"] = this.dateRangeActualArrival[1];
      }
      if (null != this.dateRangeCreateTime && '' != this.dateRangeCreateTime) {
        this.queryParams.params["beginCreateTime"] = this.dateRangeCreateTime[0];
        this.queryParams.params["endCreateTime"] = this.dateRangeCreateTime[1];
      }
      if (null != this.dateRangeUpdateTime && '' != this.dateRangeUpdateTime) {
        this.queryParams.params["beginUpdateTime"] = this.dateRangeUpdateTime[0];
        this.queryParams.params["endUpdateTime"] = this.dateRangeUpdateTime[1];
      }
      listPurchase(this.queryParams).then(response => {
        this.purchaseList = response.rows;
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
        type: null,
        code: null,
        productName: null,
        purchaseDocuments: null,
        purchaseDate: null,
        productParams: null,
        expectedArrival: null,
        actualArrival: null,
        deliveryDocuments: null,
        hasStock: null,
        status: '制单中',
        remark: null,
        metadata: null,
        tenantId: null,
        quantity: 0,
        version: null,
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
      this.dateRangePurchaseDate = [];
      this.dateRangeExpectedArrival = [];
      this.dateRangeActualArrival = [];
      this.dateRangeCreateTime = [];
      this.dateRangeUpdateTime = [];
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
    /** 新增现货产品采购按钮操作 */
    handleAddSpotProduct() {
      this.reset();
      this.form.type = "现货产品";
      this.open = true;
      this.title = "添加现货产品采购单";
    },
    /** 新增材料采购按钮操作 */
    handleAddMaterial() {
      this.reset();
      this.form.type = "材料";
      this.open = true;
      this.title = "添加材料采购单";
    },
    /** 采购完成 */
    handleFinish(row) {
      this.reset();
      const id = row.id || this.ids
      finishPurchase(id).then(response => {
        this.$modal.msgSuccess("执行成功");
        this.getList();
      });
    },
    /** 驳回采购 */
    handleReject(row) {
      this.reset();
      const id = row.id || this.ids
      rejectPurchase(id).then(response => {
        this.$modal.msgSuccess("执行成功");
        this.getList();
      });
    },
    /** 同意采购 */
    handleAgree(row) {
      this.reset();
      const id = row.id || this.ids
      agreePurchase(id).then(response => {
        this.$modal.msgSuccess("执行成功");
        this.getList();
      });
    },
    /** 制单完成 */
    handleBillFinish(row) {
      this.reset();
      const id = row.id || this.ids
      billFinish(id).then(response => {
        if (response.code === 200) {
          this.$modal.msgSuccess("执行成功");
          this.getList();
        }
      });
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getPurchase(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改采购单";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updatePurchase(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addPurchase(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除采购单编号为"' + ids + '"的数据项？').then(function () {
        return delPurchase(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('order/purchase/export', {
        ...this.queryParams
      }, `purchase_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
