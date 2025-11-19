<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="采购单号" prop="purchaseOrder">
        <el-input
          v-model="queryParams.purchaseOrder"
          placeholder="请输入采购单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="供应商" prop="supplierName">
        <div @click="onSupplierSelectClick(queryParams)">
          <el-input
            v-model="queryParams.supplierName"
            placeholder="请选择供应商"
            clearable
            readonly
            @keyup.enter.native="handleQuery"
          />
        </div>
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
          <el-option
            v-for="dict in dict.type.ym_puchase_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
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
      <el-form-item label="交货日期">
        <el-date-picker
          v-model="dateRangeDeliveryDate"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="sku" prop="sku">
        <el-input
          v-model="queryParams.sku"
          placeholder="请输入sku"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="店铺sku" prop="storeSku">
        <el-input
          v-model="queryParams.storeSku"
          placeholder="请输入店铺sku"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="商品编号" prop="productNo">
        <el-input
          v-model="queryParams.productNo"
          placeholder="请输入商品编号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="正规JAN" prop="jan">
        <el-input
          v-model="queryParams.jan"
          placeholder="请输入正规JAN"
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
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['order:purchase:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="purchaseList" :default-sort="{prop: 'purchaseDate', order: 'ascending'}">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="下单日期" align="center" prop="purchaseDate" width="120" sortable>
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.purchaseDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="供应商名称" align="center" prop="supplierName"/>
      <el-table-column label="产品图片" align="center" width="80">
        <template slot-scope="scope">
          <el-image
            v-if="scope.row.img"
            :src="scope.row.img"
            :preview-src-list="[scope.row.img]"
            style="width: 50px; height: 50px; border-radius: 4px;"
            fit="cover"
            :lazy="true"
          >
            <div slot="error" class="image-slot">
              <i class="el-icon-picture-outline"></i>
            </div>
          </el-image>
          <div v-else class="image-placeholder">
            <i class="el-icon-picture-outline"></i>
            <div style="font-size: 12px; color: #999;">暂无图片</div>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="sku" align="center" prop="sku"/>
      <el-table-column label="店铺SKU" align="center" prop="storeSku"/>
      <el-table-column label="商品编号" align="center" prop="productNo"/>
      <el-table-column label="JAN码" align="center" prop="jan"/>
      <el-table-column label="颜色尺码" align="center" prop="colorSize"/>
      <el-table-column label="交货日期" align="center" prop="deliveryDate" width="120">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.deliveryDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="采购单数量" align="center" prop="purchaseCount"/>
      <el-table-column label="入库数量" align="center">
        <template slot-scope="scope">
          <span>{{ (scope.row.purchaseCount - scope.row.preInCount) || 0 }}</span>
        </template>
      </el-table-column>
      <el-table-column label="未完成采购数量" align="center" prop="preInCount">
        <template slot-scope="scope">
          <span>{{ scope.row.preInCount || 0 }}</span>
        </template>
      </el-table-column>
      <el-table-column label="未完成订单数量" align="center" prop="unFinishOrderCount">
        <template slot-scope="scope">
          <span>{{ scope.row.unFinishOrderCount || 0 }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-view"
            @click="handleViewRelatedPurchases(scope.row)"
          >查看相关采购单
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

    <!-- 选择供应商对话框 -->
    <el-dialog title="选择供应商" :visible.sync="supplierSelect.open" width="80vw" append-to-body>
      <supplier :single-select="true" @onSingleSelect="onSupplierResponse"/>
    </el-dialog>
    <!-- 选择商品对话框 -->
    <el-dialog title="选择商品" :visible.sync="productSelect.open" width="80vw" append-to-body>
      <product :single-select="true" @onSingleSelect="onProductResponse"/>
    </el-dialog>

    <!-- 相关采购单列表弹窗 -->
    <el-dialog title="相关采购单列表" :visible.sync="relatedPurchasesDialog.open" width="80vw" append-to-body>
      <el-table v-loading="relatedPurchasesDialog.loading" :data="relatedPurchasesDialog.list">
        <el-table-column label="采购单号" align="center" prop="purchaseOrder" width="180"/>
        <el-table-column label="采购日期" align="center" prop="purchaseDate" width="100"/>
        <el-table-column label="供应商" align="center" prop="supplierName" width="150"/>
        <el-table-column label="状态" align="center" prop="status" width="100">
          <template slot-scope="scope">
            <dict-tag :options="dict.type.ym_puchase_status" :value="scope.row.status"/>
          </template>
        </el-table-column>
        <el-table-column label="完成状态" align="center" prop="isCompleted" width="100">
          <template slot-scope="scope">
            <dict-tag :options="dict.type.ym_completed_status" :value="scope.row.isCompleted"/>
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="150">
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleEditPurchase(scope.row)"
            >编辑
            </el-button>
          </template>
        </el-table-column>
      </el-table>
      <pagination
        v-show="relatedPurchasesDialog.total>0"
        :total="relatedPurchasesDialog.total"
        :page.sync="relatedPurchasesDialog.pageNum"
        :limit.sync="relatedPurchasesDialog.pageSize"
        @pagination="getRelatedPurchases"
      />
    </el-dialog>

    <!-- 采购单编辑弹窗 - 复用采购单模块的表单 -->
    <el-dialog :title="purchaseEditDialog.title" :visible.sync="purchaseEditDialog.open" width="80vw" append-to-body
               @close="handlePurchaseEditClose">
      <el-form ref="purchaseEditForm" :model="purchaseEditDialog.form" :rules="purchaseEditDialog.rules"
               label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="采购日期" prop="purchaseDate">
              <el-date-picker clearable
                              v-model="purchaseEditDialog.form.purchaseDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择采购日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="单号" prop="purchaseOrder">
              <el-input v-model="purchaseEditDialog.form.purchaseOrder" placeholder="为空时自动生成"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="供应商" prop="supplierName">
              <div @click="onSupplierSelectClick(purchaseEditDialog.form)">
                <el-input v-model="purchaseEditDialog.form.supplierName" placeholder="请选择供应商" readonly/>
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="状态" prop="status">
              <el-select v-model="purchaseEditDialog.form.status" placeholder="请选择状态">
                <el-option
                  v-for="dict in dict.type.ym_puchase_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="purchaseEditDialog.form.remark" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-divider content-position="center">采购单详情信息</el-divider>
        <div class="purchase-detail-container">
          <el-row :gutter="10" class="mb8">
            <el-col :span="1.5">
              <el-button type="success" icon="el-icon-circle-plus-outline" size="mini" @click="selectProduct">添加产品
              </el-button>
            </el-col>
            <el-col :span="1.5">
              <el-button type="danger" icon="el-icon-delete" size="mini" @click="handleDeletePurchaseDetail">删除
              </el-button>
            </el-col>
          </el-row>
          <el-table :data="purchaseEditDialog.purchaseDetailList" :row-class-name="getPurchaseDetailRowClass"
                    @selection-change="handlePurchaseDetailSelectionChange" ref="purchaseDetail" max-height="400">
            <el-table-column type="selection" width="50" align="center"/>
            <el-table-column label="序号" align="center" prop="index" width="50"/>
            <el-table-column label="sku" prop="sku" width="150">
              <template slot-scope="scope">
                <el-input v-model="scope.row.sku" placeholder="请输入sku"/>
              </template>
            </el-table-column>
            <el-table-column label="店铺SKU" prop="storeSku" width="150">
              <template slot-scope="scope">
                <el-input v-model="scope.row.storeSku" placeholder="请输入店铺SKU"/>
              </template>
            </el-table-column>
            <el-table-column label="商品编号" prop="productNo" width="150">
              <template slot-scope="scope">
                <el-input v-model="scope.row.productNo" placeholder="请输入商品编号"/>
              </template>
            </el-table-column>
            <el-table-column label="JAN" prop="jan" width="150">
              <template slot-scope="scope">
                <el-input v-model="scope.row.jan" placeholder="请输入JAN"/>
              </template>
            </el-table-column>
            <el-table-column label="单价" prop="unitPrice" width="150">
              <template slot-scope="scope">
                <el-input v-model="scope.row.unitPrice" placeholder="请输入单价"/>
              </template>
            </el-table-column>
            <el-table-column label="交货日期" prop="deliveryDate" width="230">
              <template slot-scope="scope">
                <el-date-picker clearable
                                v-model="scope.row.deliveryDate"
                                type="date"
                                value-format="yyyy-MM-dd"
                                placeholder="请选择交货日期">
                </el-date-picker>
              </template>
            </el-table-column>
            <el-table-column label="数量" prop="count" width="250">
              <template slot-scope="scope">
                <el-input-number v-model="scope.row.count" placeholder="请输入数量"/>
              </template>
            </el-table-column>
            <el-table-column label="待入库数量" prop="preInCount" width="250">
              <template slot-scope="scope">
                <el-input-number v-model="scope.row.preInCount" placeholder="请输入待入库数量"/>
              </template>
            </el-table-column>
          </el-table>
        </div>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitPurchaseEdit">确 定</el-button>
        <el-button @click="cancelPurchaseEdit">取 消</el-button>
      </div>
    </el-dialog>

  </div>
</template>

<script>
import {
  listPurchase,
  listPurchaseByAnalyzeCondition,
  getPurchase,
  delPurchase,
  addPurchase,
  updatePurchase
} from "@/api/order/purchase";
import Supplier from "@/views/doc/supplier/index.vue";
import Product from "@/views/doc/product/index.vue";
import {purchaseAnalyze, purchaseStatistics} from "@/api/business";

export default {
  name: "Purchase_analyze",
  components: {Product, Supplier},
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
  },
  dicts: ['ym_puchase_status', 'ym_puchase_detail_status', 'ym_completed_status'],
  data() {
    return {
      supplierSelect: {
        open: false,
        current: {},
      },
      productSelect: {
        open: false,
        current: {},
      },
      // 相关采购单列表弹窗
      relatedPurchasesDialog: {
        open: false,
        loading: false,
        list: [],
        total: 0,
        pageNum: 1,
        pageSize: 10,
        queryParams: {}
      },
      // 采购单编辑弹窗
      purchaseEditDialog: {
        open: false,
        title: "编辑采购单",
        form: {},
        purchaseDetailList: [],
        highlightCondition: {}, // 用于高亮匹配的商品行
        rules: {
          purchaseDate: [
            {required: true, message: "采购日期不能为空", trigger: "blur"}
          ],
          supplierName: [
            {required: true, message: "供应商不能为空", trigger: "blur"}
          ],
          status: [
            {required: true, message: "状态不能为空", trigger: "change"}
          ]
        }
      },
      // 采购单详情选中数据
      checkedPurchaseDetail: [],
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 子表选中数据
      checkedPurchaseDetail: [],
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
      // 采购单详情表格数据
      purchaseDetailList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 更新时间时间范围
      dateRangePurchaseDate: [],
      // 图片时间范围
      dateRangeDeliveryDate: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        purchaseDate: null,
        purchaseOrder: null,
        supplierId: null,
        supplierName: null,
        status: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        purchaseDate: [
          {required: true, message: "采购日期不能为空", trigger: "blur"}
        ],
        purchaseOrder: [
          {required: true, message: "采购单号不能为空", trigger: "blur"}
        ],
        supplierId: [
          {required: true, message: "供应商id不能为空", trigger: "blur"}
        ],
        supplierName: [
          {required: true, message: "供应商名称不能为空", trigger: "blur"}
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    onSupplierSelectClick(row) {
      this.supplierSelect.current = row;
      this.supplierSelect.open = true;
    },
    onSupplierResponse(data) {
      this.supplierSelect.current.supplierId = data.id;
      this.supplierSelect.current.supplierName = data.name;
      this.supplierSelect.open = false;
    },
    onProductSelectClick(row) {
      this.productSelect.current = row;
      this.productSelect.open = true;
    },
    onProductResponse(data) {
      // 添加产品到采购单编辑表单
      const newDetail = {
        categoryId: data.categoryId,
        categoryName: data.categoryName,
        productId: data.id,
        img: data.img,
        jan: data.jan,
        productNo: data.productNo,
        sku: data.sku,
        storeSku: data.storeSku,
        typeId: data.typeId,
        typeName: data.typeName,
        unitPrice: data.unitPrice,
        year: data.year,
        count: 1,
        preInCount: 1,
        deliveryDate: null
      };
      this.purchaseEditDialog.purchaseDetailList.push(newDetail);
      this.productSelect.open = false;
    },
    /** 查询采购单列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.dateRangePurchaseDate && '' != this.dateRangePurchaseDate) {
        this.queryParams.params["beginPurchaseDate"] = this.dateRangePurchaseDate[0];
        this.queryParams.params["endPurchaseDate"] = this.dateRangePurchaseDate[1];
      }
      if (null != this.dateRangeDeliveryDate && '' != this.dateRangeDeliveryDate) {
        this.queryParams.params["beginDeliveryDate"] = this.dateRangeDeliveryDate[0];
        this.queryParams.params["endDeliveryDate"] = this.dateRangeDeliveryDate[1];
      }
      purchaseAnalyze(this.queryParams).then(response => {
        this.purchaseList = response.data;
        this.total = response.data.length;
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
        purchaseDate: null,
        purchaseOrder: null,
        supplierId: null,
        supplierName: null,
        status: null,
        remark: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      };
      this.purchaseDetailList = [];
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
    /** 导出按钮操作 */
    handleExport() {
      this.download('index/purchase/analyze/export', {
        ...this.queryParams
      }, `purchase_${new Date().getTime()}.xlsx`)
    },
    /** 查看相关采购单 */
    handleViewRelatedPurchases(row) {
      // 保存查询条件
      this.relatedPurchasesDialog.queryParams = {
        sku: row.sku,
        storeSku: row.storeSku,
        productNo: row.productNo,
        jan: row.jan,
        supplierName: this.queryParams.supplierName,
        params: {}
      };
      if (null != this.dateRangePurchaseDate && '' != this.dateRangePurchaseDate) {
        this.relatedPurchasesDialog.queryParams.params["beginPurchaseDate"] = this.dateRangePurchaseDate[0];
        this.relatedPurchasesDialog.queryParams.params["endPurchaseDate"] = this.dateRangePurchaseDate[1];
      }
      if (null != this.dateRangeDeliveryDate && '' != this.dateRangeDeliveryDate) {
        this.relatedPurchasesDialog.queryParams.params["beginDeliveryDate"] = this.dateRangeDeliveryDate[0];
        this.relatedPurchasesDialog.queryParams.params["endDeliveryDate"] = this.dateRangeDeliveryDate[1];
      }
      // 重置分页
      this.relatedPurchasesDialog.pageNum = 1;
      this.relatedPurchasesDialog.pageSize = 10;
      // 打开弹窗
      this.relatedPurchasesDialog.open = true;
      // 加载数据
      this.getRelatedPurchases();
    },
    /** 获取相关采购单列表 */
    getRelatedPurchases() {
      this.relatedPurchasesDialog.loading = true;
      const params = {
        ...this.relatedPurchasesDialog.queryParams,
        pageNum: this.relatedPurchasesDialog.pageNum,
        pageSize: this.relatedPurchasesDialog.pageSize
      };
      listPurchaseByAnalyzeCondition(params).then(response => {
        this.relatedPurchasesDialog.list = response.rows;
        this.relatedPurchasesDialog.total = response.total;
        this.relatedPurchasesDialog.loading = false;
      });
    },
    /** 编辑采购单 */
    handleEditPurchase(row) {
      // 保存当前的查询条件,用于高亮匹配的商品行
      this.purchaseEditDialog.highlightCondition = {
        sku: this.relatedPurchasesDialog.queryParams.sku,
        storeSku: this.relatedPurchasesDialog.queryParams.storeSku,
        productNo: this.relatedPurchasesDialog.queryParams.productNo,
        jan: this.relatedPurchasesDialog.queryParams.jan
      };

      getPurchase(row.id).then(response => {
        this.purchaseEditDialog.form = response.data;
        this.purchaseEditDialog.purchaseDetailList = response.data.purchaseDetailList || [];
        this.purchaseEditDialog.open = true;

        // 等待DOM更新后,滚动到匹配的行
        this.$nextTick(() => {
          this.scrollToMatchedRow();
        });
      });
    },
    /** 提交采购单编辑 */
    submitPurchaseEdit() {
      this.$refs["purchaseEditForm"].validate(valid => {
        if (valid) {
          this.purchaseEditDialog.form.purchaseDetailList = this.purchaseEditDialog.purchaseDetailList;
          updatePurchase(this.purchaseEditDialog.form).then(response => {
            this.$modal.msgSuccess("修改成功");
            this.purchaseEditDialog.open = false;
            // 刷新相关采购单列表
            this.getRelatedPurchases();
            // 刷新采购单分析数据
            this.getList();
          }).catch(error => {
            console.error("更新采购单失败:", error);
            this.$modal.msgError("修改失败,请检查数据是否正确");
          });
        } else {
          this.$modal.msgError("请完善必填信息");
          return false;
        }
      });
    },
    /** 取消采购单编辑 */
    cancelPurchaseEdit() {
      this.purchaseEditDialog.open = false;
      this.resetPurchaseEditForm();
    },
    /** 关闭采购单编辑弹窗 */
    handlePurchaseEditClose() {
      this.resetPurchaseEditForm();
    },
    /** 重置采购单编辑表单 */
    resetPurchaseEditForm() {
      this.purchaseEditDialog.form = {};
      this.purchaseEditDialog.purchaseDetailList = [];
      this.purchaseEditDialog.highlightCondition = {};
      this.checkedPurchaseDetail = [];
      this.$nextTick(() => {
        if (this.$refs.purchaseEditForm) {
          this.$refs.purchaseEditForm.resetFields();
        }
      });
    },
    /** 获取采购单详情行的class */
    getPurchaseDetailRowClass({row, rowIndex}) {
      // 设置序号
      row.index = rowIndex + 1;

      // 检查是否匹配查询条件
      const condition = this.purchaseEditDialog.highlightCondition;
      if (!condition || Object.keys(condition).length === 0) {
        return '';
      }

      // 匹配逻辑:任意一个条件匹配即高亮
      let isMatch = false;
      if (condition.sku && row.sku && row.sku.includes(condition.sku)) {
        isMatch = true;
      }
      if (condition.storeSku && row.storeSku && row.storeSku.includes(condition.storeSku)) {
        isMatch = true;
      }
      if (condition.productNo && row.productNo && row.productNo.includes(condition.productNo)) {
        isMatch = true;
      }
      if (condition.jan && row.jan && row.jan.includes(condition.jan)) {
        isMatch = true;
      }

      return isMatch ? 'highlight-row' : '';
    },
    /** 滚动到匹配的行 */
    scrollToMatchedRow() {
      const condition = this.purchaseEditDialog.highlightCondition;
      if (!condition || Object.keys(condition).length === 0) {
        return;
      }

      // 查找第一个匹配的行索引
      const matchedIndex = this.purchaseEditDialog.purchaseDetailList.findIndex(item => {
        if (condition.sku && item.sku && item.sku.includes(condition.sku)) {
          return true;
        }
        if (condition.storeSku && item.storeSku && item.storeSku.includes(condition.storeSku)) {
          return true;
        }
        if (condition.productNo && item.productNo && item.productNo.includes(condition.productNo)) {
          return true;
        }
        if (condition.jan && item.jan && item.jan.includes(condition.jan)) {
          return true;
        }
        return false;
      });

      if (matchedIndex !== -1) {
        // 使用setTimeout确保表格已经渲染完成
        setTimeout(() => {
          const table = this.$refs.purchaseDetail;
          if (table && table.$el) {
            // 找到匹配行的DOM元素
            const rows = table.$el.querySelectorAll('.el-table__body-wrapper tbody tr');
            if (rows[matchedIndex]) {
              // 滚动到该行
              rows[matchedIndex].scrollIntoView({
                behavior: 'smooth',
                block: 'center'
              });
            }
          }
        }, 300);
      }
    },
    /** 添加产品 */
    selectProduct() {
      this.productSelect.open = true;
    },
    /** 删除采购单详情 */
    handleDeletePurchaseDetail() {
      if (this.checkedPurchaseDetail.length == 0) {
        this.$modal.msgError("请先选择要删除的采购单详情数据");
      } else {
        const purchaseDetailList = this.purchaseEditDialog.purchaseDetailList;
        const checkedPurchaseDetail = this.checkedPurchaseDetail;
        this.purchaseEditDialog.purchaseDetailList = purchaseDetailList.filter(function (item) {
          return checkedPurchaseDetail.indexOf(item) == -1
        });
      }
    },
    /** 采购单详情选择 */
    handlePurchaseDetailSelectionChange(selection) {
      this.checkedPurchaseDetail = selection;
    }
  }
};
</script>

<style scoped>
.image-placeholder {
  width: 50px;
  height: 50px;
  border: 1px dashed #d9d9d9;
  border-radius: 4px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  color: #999;
  font-size: 12px;
}

.image-placeholder i {
  font-size: 20px;
  margin-bottom: 2px;
}

.image-slot {
  display: flex;
  justify-content: center;
  align-items: center;
  width: 100%;
  height: 100%;
  background: #f5f7fa;
  color: #909399;
  font-size: 20px;
}

/* 采购单详情容器 - 固定高度并内部滚动 */
.purchase-detail-container {
  max-height: 450px;
  overflow-y: auto;
  padding-right: 10px;
}

/* 高亮匹配的采购单详情行 */
::v-deep .el-table .highlight-row {
  background-color: #ecf5ff !important;
  font-weight: bold;
}

::v-deep .el-table .highlight-row:hover > td {
  background-color: #d9ecff !important;
}
</style>
