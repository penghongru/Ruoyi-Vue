<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="120px">
      <el-form-item label="采购单" prop="purchaseOrderId" v-if="!dialog">
        <purchase-order-select v-model="queryParams.purchaseOrderId"/>
      </el-form-item>
      <el-form-item label="销售单" prop="salesOrderId" v-if="!dialog">
        <sale-order-select v-model="queryParams.salesOrderId"/>
      </el-form-item>
      <el-form-item label="仓库" prop="storeUnitId">
        <store-unit-select v-model="queryParams.storeUnitId"/>
      </el-form-item>
      <el-form-item label="出库单号" prop="num">
        <el-input
          v-model="queryParams.num"
          placeholder="请输入出库单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="商品" prop="productId">
        <product-select v-model="queryParams.productId"/>
      </el-form-item>
      <el-form-item label="负责人" prop="principal">
        <user-select v-model="queryParams.principal"/>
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
          v-hasPermi="['store:outbound:add']"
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
          v-hasPermi="['store:outbound:edit']"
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
          v-hasPermi="['store:outbound:remove']"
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
          v-hasPermi="['store:outbound:export']"
        >导出
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleImport"
          v-hasPermi="['store:storage:add']"
        >导入
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="outboundList" @row-click="handleInfoDisplay"
              @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="采购单" align="center" prop="purchaseOrderInfo.orderNum"/>
      <el-table-column label="销售单" align="center" prop="salesOrderInfo.orderNum"/>
      <el-table-column label="仓库" align="center" prop="storeUnitInfo.name"/>
      <el-table-column label="出库单号" align="center" prop="num"/>
      <el-table-column label="出库日期" align="center" prop="outboundDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.outboundDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="出库形式" align="center" prop="outboundType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_outbound_type" :value="scope.row.outboundType"/>
        </template>
      </el-table-column>
      <el-table-column label="商品" align="center" prop="productInfo.name"/>
      <el-table-column label="负责人" align="center" prop="principalInfo.userName"/>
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


    <!-- 出库信息对话框 -->
    <el-dialog :visible.sync="infoDisplay.open" width="60vw"
               append-to-body>
      <el-descriptions style="margin-top: 20px" title="出库信息" :column="4" border>
        <template slot="extra">
          <el-button type="primary" size="small" @click="handleContainer(form)">集装箱</el-button>
          <el-button type="primary" size="small" @click="handleUpdate(form)">修改</el-button>
          <el-button type="primary" size="small" @click="handleDelete(form)">删除</el-button>
        </template>
        <el-descriptions-item label="采购单" v-if="!dialog || purchaseOrderId !== undefined">
          {{ checkParam(form.purchaseOrderInfo) ? '' : form.purchaseOrderInfo.orderNum }}
        </el-descriptions-item>
        <el-descriptions-item label="销售单" v-if="!dialog || salesOrderId !== undefined">
          {{ checkParam(form.salesOrderInfo) ? '' :  form.salesOrderInfo.orderNum }}
        </el-descriptions-item>
        <el-descriptions-item label="仓库">
          {{ checkParam(form.storeUnitInfo) ? '' : form.storeUnitInfo.name }}
        </el-descriptions-item>
        <el-descriptions-item label="出库单号">
          {{ form.num }}
        </el-descriptions-item>
        <el-descriptions-item label="出库日期">
          {{ parseTime(form.outboundDate, '{y}-{m}-{d}') }}
        </el-descriptions-item>
        <el-descriptions-item label="出库形式">
          {{ form.outboundType }}
        </el-descriptions-item>
        <el-descriptions-item label="商品">
          {{ checkParam(form.productInfo) ? '' : form.productInfo.name }}
        </el-descriptions-item>
        <el-descriptions-item label="商品数量">
          {{ form.productCount }}
        </el-descriptions-item>
        <el-descriptions-item label="出库集装箱数量">
          {{ form.packageCount }}
        </el-descriptions-item>
        <el-descriptions-item label="计提掉量">
          {{ form.dropCount }}
        </el-descriptions-item>
        <el-descriptions-item label="过筛费用类型">
          {{ form.sieveFeeType }}
        </el-descriptions-item>
        <el-descriptions-item label="过筛费用">
          {{ form.sieveFee }}
        </el-descriptions-item>
        <el-descriptions-item label="负责人">
          {{ checkParam(form.principalInfo) ? '' : form.principalInfo.userName }}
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
        <el-descriptions-item label="归属">
          {{ form.belongs }}
        </el-descriptions-item>
        <el-descriptions-item label="备注">
          {{ form.remark }}
        </el-descriptions-item>
      </el-descriptions>

      <el-descriptions style="margin-top: 20px" title="成本信息" :column="4" border>
        <el-descriptions-item label="过筛费">
          {{ parseNum(form.sieveFeeCost) }}
        </el-descriptions-item>
        <el-descriptions-item label="过磅费">
          {{ parseNum(form.weighingFeeCost) }}
        </el-descriptions-item>
        <el-descriptions-item label="装箱费">
          {{ parseNum(form.packageFeeCost) }}
        </el-descriptions-item>
        <el-descriptions-item label="超期费">
          {{ parseNum(form.overFeeCost) }}
        </el-descriptions-item>
        <el-descriptions-item label="租金">
          {{ parseNum(form.rentCost) }}
        </el-descriptions-item>
        <el-descriptions-item label="仓库包到港陆运费">
          {{ parseNum(form.landTransportFee) }}
        </el-descriptions-item>
        <el-descriptions-item label="仓库拖车费">
          {{ parseNum(form.trailerCost) }}
        </el-descriptions-item>
        <el-descriptions-item label="总成本">
          {{ parseNum(form.cost) }}
        </el-descriptions-item>
      </el-descriptions>

      <el-divider>商品入库单</el-divider>

      <el-table :data="form.storeStorageList">
        <el-table-column label="采购单" align="center" prop="purchaseOrderInfo.orderNum"
                         v-if="!dialog || purchaseOrderId != null"/>
        <el-table-column label="销售单" align="center" prop="salesOrderInfo.orderNum"
                         v-if="!dialog || salesOrderId != null"/>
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
        <el-table-column label="开票单价" align="center" prop="purchaseInvoicePrice"/>
        <el-table-column label="出库数量" align="center" prop="count">
          <template slot-scope="scope">
            <el-tag>{{ scope.row.count }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="归属" align="center" prop="belongs">
          <template slot-scope="scope">
            <dict-tag :options="dict.type.jiayuhua_belong" :value="scope.row.belongs"/>
          </template>
        </el-table-column>
        <el-table-column label="备注" align="center" prop="remark"/>
      </el-table>

    </el-dialog>

    <!-- 添加或修改出库对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="60vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="130px">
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
            <el-form-item label="仓库" prop="storeUnitId">
              <store-unit-select v-model="form.storeUnitId"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="出库单号" prop="num">
              <el-input v-model="form.num" placeholder="请输入出库单号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="出库日期" prop="outboundDate">
              <el-date-picker clearable
                              v-model="form.outboundDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择出库日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="出库形式" prop="outboundType">
              <el-select v-model="form.outboundType" placeholder="请选择出库形式">
                <el-option
                  v-for="dict in dict.type.jiayuhua_outbound_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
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
            <el-form-item label="出库集装箱数量" prop="productCount">
              <el-input v-model="form.packageCount" placeholder="请输入商品数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="计提掉量" prop="dropCount">
              <el-input v-model="form.dropCount" placeholder="请输入计提掉量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="仓库包到港陆运费" prop="landTransportFee">
              <el-input v-model="form.landTransportFee" placeholder="请输入仓库包到港陆运费"/>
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
            <el-form-item label="负责人" prop="principal">
              <user-select v-model="form.principal"/>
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
      <el-divider>商品入库单</el-divider>
      <el-row :gutter="20" style="margin-bottom: 20px">
        <el-col :span="1.5">
          <el-button type="primary" @click="findStorage('first_in')">按先进先出选择</el-button>
        </el-col>
        <el-col :span="1.5">
          <el-button type="primary" @click="findStorage('price_first')">按单价高选择</el-button>
        </el-col>
      </el-row>
      <el-table :data="form.storeStorageList">
        <el-table-column label="采购单" align="center" prop="purchaseOrderInfo.orderNum"
                         v-if="!dialog || purchaseOrderId != null"/>
        <el-table-column label="销售单" align="center" prop="salesOrderInfo.orderNum"
                         v-if="!dialog || salesOrderId != null"/>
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
        <el-table-column label="开票单价" align="center" prop="purchaseInvoicePrice"/>
        <el-table-column label="出库数量" align="center" prop="count">
          <template slot-scope="scope">
            <el-tag>{{ scope.row.count }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="归属" align="center" prop="belongs">
          <template slot-scope="scope">
            <dict-tag :options="dict.type.jiayuhua_belong" :value="scope.row.belongs"/>
          </template>
        </el-table-column>
        <el-table-column label="备注" align="center" prop="remark"/>
      </el-table>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <el-dialog title="集装箱信息" :visible.sync="containerDisplay.open" width="60vw" append-to-body>
      <container-table :dialog="true" :outbound-id="containerDisplay.outboundId"/>
    </el-dialog>
    <!-- 导入对话框 -->
    <el-dialog title="入库单批量导入" :visible.sync="importDisplay.open" width="80vw" append-to-body>
      <div class="app-container">
        <el-row :gutter="20">
          <el-col :span="1.5">
            <el-button type="primary" plain @click="downloadTemplate">模版下载</el-button>
          </el-col>
          <el-col :span="6" :offset="0.5">
            <file-upload
              :is-import="true"
              @importFileAdd="analysisImport"
              v-model="importDisplay.importFile"
              :limit="1"
              :file-type="['xlsx']"
            />
          </el-col>
          <el-col :span="2" :offset="14">
            <el-button @click="handleImportToService">导入</el-button>
          </el-col>
          <el-col :span="24">
            <el-table :data="importDisplay.importOutboundList">
              <el-table-column label="采购单号" align="center" prop="purchaseOrderId"/>
              <el-table-column label="销售单号" align="center" prop="salesOrderId"/>
              <el-table-column label="出库单号" align="center" prop="num"/>
              <el-table-column label="出库日期" align="center" prop="outboundDate"/>
              <el-table-column label="仓库" align="center" prop="storeUnit"/>
              <el-table-column label="出库形式" align="center" prop="outboundType"/>
              <el-table-column label="商品" align="center" prop="product"/>
              <el-table-column label="商品数量" align="center" prop="productCount"/>
              <el-table-column label="出库集装箱数量" align="center" prop="packageCount"/>
              <el-table-column label="计提掉量" align="center" prop="dropCount"/>
              <el-table-column label="过筛费用类型" align="center" prop="sieveFeeType"/>
              <el-table-column label="过筛费用" align="center" prop="sieveFee"/>
              <el-table-column label="负责人" align="center" prop="principal"/>
              <el-table-column label="检测日期" align="center" prop="inspectionDate"/>
              <el-table-column label="呕吐毒素检测" align="center" prop="vomit"/>
              <el-table-column label="赤霉毒素检测" align="center" prop="gibberella"/>
              <el-table-column label="赤霉毒素负责人" align="center" prop="gibberellaPrincipal"/>
              <el-table-column label="仓库包到港陆运费" align="center" prop="landTransportFee"/>
              <el-table-column label="归属" align="center" prop="belongs"/>
            </el-table>
          </el-col>
        </el-row>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  addOutbound,
  delOutbound,
  findStorage,
  getOutbound,
  importInfo,
  listOutbound,
  updateOutbound
} from "@/api/store/outbound";
import PurchaseOrderSelect from "@/components/PurchaseOrder/PurchaseOrderSelect.vue";
import SaleOrderSelect from "@/components/SaleOrder/SaleOrderSelect.vue";
import StoreUnitSelect from "@/components/StoreUnit/StoreUnitSelect.vue";
import ProductSelect from "@/components/Product/ProductSelect.vue";
import UserSelect from "@/components/SysUser/UserSelect.vue";
import {checkParam, parseNum} from "../../utils/ruoyi";
import ContainerTable from "@/components/Container/ContainerTable.vue";
import * as XLSX from "xlsx";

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
  components: {ContainerTable, UserSelect, ProductSelect, StoreUnitSelect, SaleOrderSelect, PurchaseOrderSelect},
  dicts: ['jiayuhua_belong', 'jiayuhua_outbound_type', 'jiayuhua_port_related_unit_fee'],
  data() {
    return {
      containerDisplay: {
        open: false,
        outboundId: null,
      },
      importDisplay: {
        open: false,
        importFile: "",
        importOutboundList: [],
      },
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
      // 出库表格数据
      outboundList: [],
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
        storeUnitId: null,
        num: null,
        outboundDate: null,
        outboundType: null,
        productId: null,
        productCount: null,
        dropCount: null,
        landTransportFee: null,
        sieveFeeType: null,
        sieveFee: null,
        principal: null,
        inspectionDate: null,
        vomit: null,
        gibberella: null,
        gibberellaPrincipal: null,
        belongs: null,
      },
      // 表单参数
      form: {
        storeStorageList: [],
      },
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
    /** 查询出库列表 */
    getList() {
      this.loading = true;
      listOutbound(this.queryParams).then(response => {
        this.outboundList = response.rows;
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
        storeUnitId: null,
        num: null,
        outboundDate: null,
        outboundType: null,
        productId: null,
        productCount: null,
        dropCount: null,
        landTransportFee: null,
        sieveFeeType: null,
        sieveFee: null,
        principal: null,
        inspectionDate: null,
        vomit: null,
        gibberella: null,
        gibberellaPrincipal: null,
        belongs: null,
        remark: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
        storeStorageList: [],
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
    findStorage(type) {
      if (this.form.productId === undefined || this.form.productId === null) {
        this.$modal.msgWarning("请先选择商品");
        return;
      }
      if (this.form.productCount === undefined || this.form.productCount === null) {
        this.$modal.msgWarning("请先设置商品数量");
        return;
      }
      findStorage(type, this.form).then(res => {
        if (this.form.storeStorageList === undefined || this.form.storeStorageList === null) {
          this.form.storeStorageList = [];
        }
        while (this.form.storeStorageList.length > 0) {
          this.form.storeStorageList.shift();
        }
        res.data.forEach(data => {
          this.form.storeStorageList.push(data);
        });
      });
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
      this.title = "添加出库";
    },
    /** 修改按钮操作 */
    handleInfoDisplay(row) {
      this.reset();
      const id = row.id || this.ids
      getOutbound(id).then(response => {
        this.form = response.data;
        this.infoDisplay.open = true;
      });
    },
    handleContainer(form) {
      this.containerDisplay.open = true;
      console.log(form.id)
      this.containerDisplay.outboundId = form.id;
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.open = true;
      this.title = "修改出库";
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateOutbound(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              getOutbound(this.form.id).then(response => {
                this.form = response.data;
              });
              this.getList();
            });
          } else {
            addOutbound(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除出库编号为"' + ids + '"的数据项？').then(function () {
        return delOutbound(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
        this.infoDisplay.open = false;
      }).catch(() => {
      });
    },
    handleImport() {
      this.importDisplay.open = true;
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('store/outbound/export', {
        ...this.queryParams
      }, `outbound_${new Date().getTime()}.xlsx`)
    },
    analysisImport(file) {
      console.log(file)
      let fileReader = new FileReader();
      fileReader.onload = ev => {
        let data = ev.target.result;
        let workbook = XLSX.read(data, {
          type: "binary"
        });

        let relDatas = XLSX.utils.sheet_to_json(workbook.Sheets[workbook.SheetNames[1]]);
        let relMap = new Map();
        relDatas.forEach(item => {
          let relList = relMap.get(item["出库单号"])
          if (relList === undefined || relList === null) {
            relList = [];
            relMap.set(item["出库单号"],relList);
          }
          relList.push({
            outbound: item["出库单号"],
            storage: item["入库单号"],
            count: item["商品数量"]
          })
        })
        let datas = XLSX.utils.sheet_to_json(workbook.Sheets[workbook.SheetNames[0]]);
        console.log(datas);
        while (this.importDisplay.importOutboundList.length > 0) {
          this.importDisplay.importOutboundList.shift();
        }
        datas.forEach(item => {
          this.importDisplay.importOutboundList.push({
            purchaseOrderId: item["采购单号"],
            salesOrderId: item["销售单号"],
            num: item["出库单号"],
            outboundDate: item["出库日期"],
            storeUnit: item["仓库"],
            outboundType: item["出库形式"],
            product: item["商品"],
            productCount: item["商品数量"],
            packageCount: item["出库集装箱数量"],
            dropCount: item["计提掉量"],
            sieveFeeType: item["过筛费用类型"],
            sieveFee: item["过筛费用"],
            principal: item["负责人"],
            inspectionDate: item["检测日期"],
            vomit: item["呕吐毒素检测"],
            gibberella: item["赤霉毒素检测"],
            gibberellaPrincipal: item["赤霉毒素负责人"],
            belongs: item["归属"],
            landTransportFee: item["仓库包到港陆运费"],
            rel: relMap.get(item["出库单号"])
          })
        });
      }
      fileReader.readAsBinaryString(file)
      this.importDisplay.importFile = file.name
    },
    handleImportToService(){
      importInfo(this.importDisplay.importOutboundList).then(res => {
        this.$modal.msgSuccess("导入成功");
        this.importDisplay.open=false;
        this.getList();
      })
    },
    downloadTemplate() {
      this.download('basic/template/download/outbound', {}, `出库单导入模版.xlsx`)
    }
  }
};
</script>
