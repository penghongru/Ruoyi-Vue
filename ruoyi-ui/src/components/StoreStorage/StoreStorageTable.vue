<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="120px">
      <el-form-item label="采购单" prop="purchaseOrderId" v-if="!dialog">
        <purchase-order-select v-model="queryParams.purchaseOrderId"/>
      </el-form-item>
      <el-form-item label="销售单" prop="salesOrderId" v-if="!dialog">
        <sale-order-select v-model="queryParams.salesOrderId"/>
      </el-form-item>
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
      <el-form-item label="车队" prop="fleetId">
        <fleet-select v-model="queryParams.fleetId"/>
      </el-form-item>
      <el-form-item label="负责人" prop="principal">
        <user-select v-model="queryParams.principal"/>
      </el-form-item>
      <el-form-item label="商品" prop="productId">
        <product-select v-model="queryParams.productId"/>
      </el-form-item>
      <el-form-item label="赤霉毒素负责人" prop="gibberellaPrincipal">
        <user-select v-model="queryParams.gibberellaPrincipal"/>
      </el-form-item>
      <el-form-item label="归属" prop="belongs">
        <el-select v-model="queryParams.belongs" placeholder="请选择归属" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_belong"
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
          v-hasPermi="['store:storage:add']"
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
          v-hasPermi="['store:storage:edit']"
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
          v-hasPermi="['store:storage:remove']"
        >删除
        </el-button>
      </el-col>
      <el-col :span="1.5" v-if="false">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['store:storage:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="storageList" @row-click="handleInfoDisplay"
              @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="采购单" align="center" prop="purchaseOrderInfo.orderNum" v-if="!dialog || purchaseOrderId != null"/>
      <el-table-column label="销售单" align="center" prop="salesOrderInfo.orderNum" v-if="!dialog || salesOrderId != null"/>
      <el-table-column label="入库单号" align="center" prop="num"/>
      <el-table-column label="入库日期" align="center" prop="storageDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.storageDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="仓库" align="center" prop="storeUnitInfo.name"/>
      <el-table-column label="车队" align="center" prop="fleetInfo.name"/>
      <el-table-column label="负责人" align="center" prop="principalInfo.userName"/>
      <el-table-column label="商品" align="center" prop="productInfo.name"/>
      <el-table-column label="库存" align="center" prop="stock">
        <template slot-scope="scope">
          <el-tag>{{scope.row.stock}}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="成本" align="center" prop="cost">
        <template slot-scope="scope">
          <el-tag type="success">{{parseNum(scope.row.cost)}}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="归属" align="center" prop="belongs">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_belong" :value="scope.row.belongs"/>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark"/>
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />


    <!-- 入库信息对话框 -->
    <el-dialog :visible.sync="infoDisplay.open" width="60vw"
               append-to-body>
      <el-descriptions style="margin-top: 20px" title="入库信息" :column="4" border>
        <template slot="extra">
          <el-button type="primary" size="small" @click="handleUpdate(form)">修改</el-button>
          <el-button type="primary" size="small" @click="handleDelete(form)">删除</el-button>
        </template>
        <el-descriptions-item label="采购单" v-if="!dialog || purchaseOrderId !== undefined">
          {{
            checkParam(form.purchaseOrderInfo) ? '' :  form.purchaseOrderInfo.orderNum
          }}
        </el-descriptions-item>
        <el-descriptions-item label="销售单" v-if="!dialog || salesOrderId !== undefined">
          {{ checkParam(form.salesOrderInfo) ? '' : form.salesOrderInfo.orderNum }}
        </el-descriptions-item>
        <el-descriptions-item label="入库单号">
          {{ form.num }}
        </el-descriptions-item>
        <el-descriptions-item label="入库日期">
          {{ parseTime(form.storageDate, '{y}-{m}-{d}') }}
        </el-descriptions-item>
        <el-descriptions-item label="仓库">
          {{ checkParam(form.storeUnitInfo) ? '' : form.storeUnitInfo.name }}
        </el-descriptions-item>
        <el-descriptions-item label="车队">
          {{ checkParam(form.fleetInfo) ? '' : form.fleetInfo.name }}
        </el-descriptions-item>
        <el-descriptions-item label="负责人">
          {{ checkParam(form.principalInfo) ? '' : form.principalInfo.userName }}
        </el-descriptions-item>
        <el-descriptions-item label="商品">
          {{ checkParam(form.productInfo) ? '' : form.productInfo.name }}
        </el-descriptions-item>
        <el-descriptions-item label="商品数量">
          {{ form.productCount }}
        </el-descriptions-item>
        <el-descriptions-item label="库存">
          {{ form.stock }}
        </el-descriptions-item>
        <el-descriptions-item label="商品采购单价">
          {{ form.purchaseUnitPrice }}
        </el-descriptions-item>
        <el-descriptions-item label="商品开票单价">
          {{ form.purchaseInvoicePrice }}
        </el-descriptions-item>
        <el-descriptions-item label="开票信息">
          {{ form.invoiceInfo }}
        </el-descriptions-item>
        <el-descriptions-item label="检测日期">
          {{ parseTime(form.inspectionDate, '{y}-{m}-{d}') }}
        </el-descriptions-item>
        <el-descriptions-item label="呕吐毒素检测">
          {{ form.vomit }}
        </el-descriptions-item>
        <el-descriptions-item label="赤霉毒素检测">
          {{ form.gibberella }}
        </el-descriptions-item>
        <el-descriptions-item label="赤霉毒素负责人">
          {{ checkParam(form.gibberellaPrincipalInfo) ? '' : form.gibberellaPrincipalInfo.userName }}
        </el-descriptions-item>
        <el-descriptions-item label="过磅费用类型">
          {{ form.poundFeeType }}
        </el-descriptions-item>
        <el-descriptions-item label="过磅费用">
          {{ form.poundFee }}
        </el-descriptions-item>
        <el-descriptions-item label="过筛费用类型">
          {{ form.sieveFeeType }}
        </el-descriptions-item>
        <el-descriptions-item label="过筛费用">
          {{ form.sieveFee }}
        </el-descriptions-item>
        <el-descriptions-item label="归属">
          {{ form.belongs }}
        </el-descriptions-item>
        <el-descriptions-item label="备注">
          {{ form.remark }}
        </el-descriptions-item>
      </el-descriptions>

      <el-descriptions style="margin-top: 20px" title="成本信息" :column="4" border>
        <el-descriptions-item label="过磅费">
          {{ parseNum(form.poundFeeCost) }}
        </el-descriptions-item>
        <el-descriptions-item label="过筛费">
          {{ parseNum(form.sieveFeeCost) }}
        </el-descriptions-item>
        <el-descriptions-item label="超掉量扣款">
          {{ parseNum(form.dropDeduction) }}
        </el-descriptions-item>
        <el-descriptions-item label="总成本">
          {{ parseNum(form.cost) }}
        </el-descriptions-item>

      </el-descriptions>
    </el-dialog>

    <!-- 添加或修改入库对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="60vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="120px">
        <el-row :gutter="20">
          <el-col :span="6" v-if="!dialog ||purchaseOrderId !== undefined">
            <el-form-item label="采购单" prop="purchaseOrderId">
              <purchase-order-select v-model="form.purchaseOrderId" :disable="dialog"/>
            </el-form-item>
          </el-col>
          <el-col :span="6" v-if="!dialog ||salesOrderId !== undefined">
            <el-form-item label="销售单" prop="salesOrderId">
              <sale-order-select v-model="form.salesOrderId" :disable="dialog"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="入库单号" prop="num">
              <el-input v-model="form.num" placeholder="请输入入库单号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="入库日期" prop="storageDate">
              <el-date-picker clearable
                              v-model="form.storageDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择入库日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="仓库" prop="storeUnitId">
              <store-unit-select v-model="form.storeUnitId"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="车队" prop="fleetId">
              <fleet-select v-model="form.fleetId"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="我司负责人" prop="principal">
              <user-select v-model="form.principal"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="商品" prop="productId">
              <product-select v-model="form.productId"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="商品数量" prop="productCount">
              <el-input v-model="form.productCount" placeholder="请输入商品数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="商品采购单价" prop="purchaseUnitPrice">
              <el-input v-model="form.purchaseUnitPrice" placeholder="请输入商品采购单价"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="商品开票单价" prop="purchaseInvoicePrice">
              <el-input v-model="form.purchaseInvoicePrice" placeholder="请输入商品开票单价"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="开票信息" prop="invoiceInfo">
              <el-input v-model="form.invoiceInfo" placeholder="请输入开票信息"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="超掉量扣款" prop="dropDeduction">
              <el-input v-model="form.dropDeduction" placeholder="请输入超掉量扣款"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="检测日期" prop="inspectionDate">
              <el-date-picker clearable
                              v-model="form.inspectionDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择检测日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="呕吐毒素检测" prop="vomit">
              <el-input v-model="form.vomit" placeholder="请输入呕吐毒素检测"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="赤霉毒素检测" prop="gibberella">
              <el-input v-model="form.gibberella" placeholder="请输入赤霉毒素检测"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="赤霉毒素负责人" prop="gibberellaPrincipal">
              <user-select v-model="form.gibberellaPrincipal"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="过磅费用类型" prop="poundFeeType">
              <el-select v-model="form.poundFeeType" placeholder="请选择过磅费用类型">
                <el-option
                  v-for="dict in dict.type.jiayuhua_port_related_unit_fee"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="过磅费用" prop="poundFee">
              <el-input v-model="form.poundFee" placeholder="请输入过磅费用"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="过筛费用类型" prop="sieveFeeType">
              <el-select v-model="form.sieveFeeType" placeholder="请选择过筛费用类型">
                <el-option
                  v-for="dict in dict.type.jiayuhua_port_related_unit_fee"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="过筛费用" prop="sieveFee">
              <el-input v-model="form.sieveFee" placeholder="请输入过筛费用"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="归属" prop="belongs">
              <el-select v-model="form.belongs" placeholder="请选择归属">
                <el-option
                  v-for="dict in dict.type.jiayuhua_belong"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" placeholder="请输入备注"/>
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
import {listStorage, getStorage, delStorage, addStorage, updateStorage} from "@/api/store/storage";
import PurchaseOrderSelect from "@/components/PurchaseOrder/PurchaseOrderSelect.vue";
import StoreUnitSelect from "@/components/StoreUnit/StoreUnitSelect.vue";
import FleetSelect from "@/components/Fleet/FleetSelect.vue";
import ProductSelect from "@/components/Product/ProductSelect.vue";
import UserSelect from "@/components/SysUser/UserSelect.vue";
import SaleOrderSelect from "@/components/SaleOrder/SaleOrderSelect.vue";
import {checkParam, parseNum} from "../../utils/ruoyi";

export default {
  props: {
    purchaseOrderId: {
      type: Number
    },
    salesOrderId: {
      type: Number
    },
    dialog: {
      type: Boolean,
      default: false,
    }
  },
  watch: {
    purchaseOrderId: {
      handler(newValue) {
        this.queryParams.purchaseOrderId = newValue;
        this.getList();
      }
    },
    salesOrderId: {
      handler(newValue) {
        this.queryParams.salesOrderId = newValue;
        this.getList();
      }
    },
  },
  dicts: ['jiayuhua_belong', 'jiayuhua_port_related_unit_fee'],
  components: {SaleOrderSelect, UserSelect, ProductSelect, FleetSelect, StoreUnitSelect, PurchaseOrderSelect},
  data() {
    return {
      // 信息弹窗
      infoDisplay: {
        open: false,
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
        purchaseOrderId: this.purchaseOrderId,
        salesOrderId: this.salesOrderId,
        num: null,
        storageDate: null,
        storeUnitId: null,
        fleetId: null,
        principal: null,
        productId: null,
        productCount: null,
        purchaseUnitPrice: null,
        purchaseInvoicePrice: null,
        invoiceInfo: null,
        dropDeduction: null,
        inspectionDate: null,
        vomit: null,
        gibberella: null,
        gibberellaPrincipal: null,
        poundFeeType: null,
        poundFee: null,
        sieveFeeType: null,
        sieveFee: null,
        belongs: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {}
    };
  },
  created() {
    this.getList();
  },
  methods: {
    checkParam,
    parseNum,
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
        purchaseOrderId: this.purchaseOrderId,
        salesOrderId: this.salesOrderId,
        num: null,
        storageDate: null,
        storeUnitId: null,
        fleetId: null,
        principal: null,
        productId: null,
        productCount: null,
        purchaseUnitPrice: null,
        purchaseInvoicePrice: null,
        invoiceInfo: null,
        dropDeduction: null,
        inspectionDate: null,
        vomit: null,
        gibberella: null,
        gibberellaPrincipal: null,
        poundFeeType: null,
        poundFee: null,
        sieveFeeType: null,
        sieveFee: null,
        belongs: null,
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
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 行点击按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加入库";
    },
    /** 修改按钮操作 */
    handleInfoDisplay(row) {
      this.reset();
      const id = row.id || this.ids
      getStorage(id).then(response => {
        this.form = response.data;
        this.infoDisplay.open = true;
      });
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.open = true;
      this.title = "修改入库";
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateStorage(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              getStorage(this.form.id).then(response => {
                this.form = response.data;
              });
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
      this.$modal.confirm('是否确认删除入库编号为"' + ids + '"的数据项？').then(function () {
        return delStorage(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
        this.infoDisplay.open = false;
      }).catch(() => {
      });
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
