<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="采购单号" prop="purchaseOrderNo">
                    <el-input
                        v-model="queryParams.purchaseOrderNo"
                        placeholder="请输入采购单号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="供应商ID" prop="supplierId">
                    <el-input
                        v-model="queryParams.supplierId"
                        placeholder="请输入供应商ID"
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
                  <el-form-item label="商品ID" prop="productId">
                    <el-input
                        v-model="queryParams.productId"
                        placeholder="请输入商品ID"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="商品采购价" prop="productPrice">
                    <el-input
                        v-model="queryParams.productPrice"
                        placeholder="请输入商品采购价"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="商品名称" prop="productName">
                    <el-input
                        v-model="queryParams.productName"
                        placeholder="请输入商品名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="商品产地" prop="productLocation">
                    <el-input
                        v-model="queryParams.productLocation"
                        placeholder="请输入商品产地"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="商品生产日期" prop="productDate">
                    <el-date-picker clearable
                                    v-model="queryParams.productDate"
                                    type="date"
                                    value-format="yyyy-MM-dd"
                                    placeholder="请选择商品生产日期">
                    </el-date-picker>
                  </el-form-item>
                  <el-form-item label="吹风: 0-否;1-是" prop="airDry">
                    <el-input
                        v-model="queryParams.airDry"
                        placeholder="请输入吹风: 0-否;1-是"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="过筛: 0-否;1-是" prop="filterPass">
                    <el-input
                        v-model="queryParams.filterPass"
                        placeholder="请输入过筛: 0-否;1-是"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="签约时间" prop="signDate">
                    <el-date-picker clearable
                                    v-model="queryParams.signDate"
                                    type="date"
                                    value-format="yyyy-MM-dd"
                                    placeholder="请选择签约时间">
                    </el-date-picker>
                  </el-form-item>
                  <el-form-item label="交货时间" prop="deliveryDate">
                    <el-date-picker clearable
                                    v-model="queryParams.deliveryDate"
                                    type="date"
                                    value-format="yyyy-MM-dd"
                                    placeholder="请选择交货时间">
                    </el-date-picker>
                  </el-form-item>
                  <el-form-item label="开票时间" prop="billDate">
                    <el-date-picker clearable
                                    v-model="queryParams.billDate"
                                    type="date"
                                    value-format="yyyy-MM-dd"
                                    placeholder="请选择开票时间">
                    </el-date-picker>
                  </el-form-item>
                  <el-form-item label="付款时间" prop="paymentDate">
                    <el-date-picker clearable
                                    v-model="queryParams.paymentDate"
                                    type="date"
                                    value-format="yyyy-MM-dd"
                                    placeholder="请选择付款时间">
                    </el-date-picker>
                  </el-form-item>
                  <el-form-item label="结算时间" prop="settleDate">
                    <el-date-picker clearable
                                    v-model="queryParams.settleDate"
                                    type="date"
                                    value-format="yyyy-MM-dd"
                                    placeholder="请选择结算时间">
                    </el-date-picker>
                  </el-form-item>
                  <el-form-item label="供应商出库时间" prop="supplierOutboundDate">
                    <el-date-picker clearable
                                    v-model="queryParams.supplierOutboundDate"
                                    type="date"
                                    value-format="yyyy-MM-dd"
                                    placeholder="请选择供应商出库时间">
                    </el-date-picker>
                  </el-form-item>
                  <el-form-item label="我司入库时间" prop="storageDate">
                    <el-date-picker clearable
                                    v-model="queryParams.storageDate"
                                    type="date"
                                    value-format="yyyy-MM-dd"
                                    placeholder="请选择我司入库时间">
                    </el-date-picker>
                  </el-form-item>
                  <el-form-item label="不符合质量标准扣费" prop="deduction">
                    <el-input
                        v-model="queryParams.deduction"
                        placeholder="请输入不符合质量标准扣费"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="评分信息" prop="rankInfo">
                    <el-input
                        v-model="queryParams.rankInfo"
                        placeholder="请输入评分信息"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="评价人ID" prop="rankPersonId">
                    <el-input
                        v-model="queryParams.rankPersonId"
                        placeholder="请输入评价人ID"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="评价人名称" prop="rankPersonName">
                    <el-input
                        v-model="queryParams.rankPersonName"
                        placeholder="请输入评价人名称"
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
            v-hasPermi="['business:purchase_order:add']"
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
            v-hasPermi="['business:purchase_order:edit']"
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
            v-hasPermi="['business:purchase_order:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['business:purchase_order:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="purchase_orderList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="采购单ID" align="center" prop="purchaseOrderId" />
              <el-table-column label="采购单号" align="center" prop="purchaseOrderNo" />
              <el-table-column label="交付类型:0-装箱;1-散粮入库" align="center" prop="deliveryType" />
              <el-table-column label="采购费用信息" align="center" prop="purchaseFee" />
              <el-table-column label="供应商ID" align="center" prop="supplierId" />
              <el-table-column label="供应商名称" align="center" prop="supplierName" />
              <el-table-column label="商品ID" align="center" prop="productId" />
              <el-table-column label="商品采购价" align="center" prop="productPrice" />
              <el-table-column label="商品名称" align="center" prop="productName" />
              <el-table-column label="商品产地" align="center" prop="productLocation" />
              <el-table-column label="商品生产日期" align="center" prop="productDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.productDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="吹风: 0-否;1-是" align="center" prop="airDry" />
              <el-table-column label="过筛: 0-否;1-是" align="center" prop="filterPass" />
              <el-table-column label="签约时间" align="center" prop="signDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.signDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="交货时间" align="center" prop="deliveryDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.deliveryDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="开票时间" align="center" prop="billDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.billDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="付款时间" align="center" prop="paymentDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.paymentDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="结算时间" align="center" prop="settleDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.settleDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="供应商出库时间" align="center" prop="supplierOutboundDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.supplierOutboundDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="我司入库时间" align="center" prop="storageDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.storageDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="不符合质量标准扣费" align="center" prop="deduction" />
              <el-table-column label="评分信息" align="center" prop="rankInfo" />
              <el-table-column label="评价人ID" align="center" prop="rankPersonId" />
              <el-table-column label="评价人名称" align="center" prop="rankPersonName" />
              <el-table-column label="费用信息" align="center" prop="feeInfo" />
              <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['business:purchase_order:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['business:purchase_order:remove']"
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

    <!-- 添加或修改采购单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="采购单号" prop="purchaseOrderNo">
                              <el-input v-model="form.purchaseOrderNo" placeholder="请输入采购单号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="采购费用信息" prop="purchaseFee">
                              <el-input v-model="form.purchaseFee" type="textarea" placeholder="请输入内容" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="供应商ID" prop="supplierId">
                              <el-input v-model="form.supplierId" placeholder="请输入供应商ID" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="供应商名称" prop="supplierName">
                              <el-input v-model="form.supplierName" placeholder="请输入供应商名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="商品ID" prop="productId">
                              <el-input v-model="form.productId" placeholder="请输入商品ID" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="商品采购价" prop="productPrice">
                              <el-input v-model="form.productPrice" placeholder="请输入商品采购价" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="商品名称" prop="productName">
                              <el-input v-model="form.productName" placeholder="请输入商品名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="商品产地" prop="productLocation">
                              <el-input v-model="form.productLocation" placeholder="请输入商品产地" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="商品生产日期" prop="productDate">
                              <el-date-picker clearable
                                              v-model="form.productDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择商品生产日期">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="吹风: 0-否;1-是" prop="airDry">
                              <el-input v-model="form.airDry" placeholder="请输入吹风: 0-否;1-是" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="过筛: 0-否;1-是" prop="filterPass">
                              <el-input v-model="form.filterPass" placeholder="请输入过筛: 0-否;1-是" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="签约时间" prop="signDate">
                              <el-date-picker clearable
                                              v-model="form.signDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择签约时间">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="交货时间" prop="deliveryDate">
                              <el-date-picker clearable
                                              v-model="form.deliveryDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择交货时间">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="开票时间" prop="billDate">
                              <el-date-picker clearable
                                              v-model="form.billDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择开票时间">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="付款时间" prop="paymentDate">
                              <el-date-picker clearable
                                              v-model="form.paymentDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择付款时间">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="结算时间" prop="settleDate">
                              <el-date-picker clearable
                                              v-model="form.settleDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择结算时间">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="供应商出库时间" prop="supplierOutboundDate">
                              <el-date-picker clearable
                                              v-model="form.supplierOutboundDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择供应商出库时间">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="我司入库时间" prop="storageDate">
                              <el-date-picker clearable
                                              v-model="form.storageDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择我司入库时间">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="不符合质量标准扣费" prop="deduction">
                              <el-input v-model="form.deduction" placeholder="请输入不符合质量标准扣费" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="评分信息" prop="rankInfo">
                              <el-input v-model="form.rankInfo" placeholder="请输入评分信息" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="评价人ID" prop="rankPersonId">
                              <el-input v-model="form.rankPersonId" placeholder="请输入评价人ID" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="评价人名称" prop="rankPersonName">
                              <el-input v-model="form.rankPersonName" placeholder="请输入评价人名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="费用信息" prop="feeInfo">
                              <el-input v-model="form.feeInfo" type="textarea" placeholder="请输入内容" />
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
  import { listPurchase_order, getPurchase_order, delPurchase_order, addPurchase_order, updatePurchase_order } from "@/api/business/purchase_order";

  export default {
    name: "Purchase_order",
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
        // 非单个禁用
        single: true,
        // 非多个禁用
        multiple: true,
        // 显示搜索条件
        showSearch: true,
        // 总条数
        total: 0,
        // 采购单表格数据
              purchase_orderList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        purchaseOrderNo: null,
                        deliveryType: null,
                        purchaseFee: null,
                        supplierId: null,
                        supplierName: null,
                        productId: null,
                        productPrice: null,
                        productName: null,
                        productLocation: null,
                        productDate: null,
                        airDry: null,
                        filterPass: null,
                        signDate: null,
                        deliveryDate: null,
                        billDate: null,
                        paymentDate: null,
                        settleDate: null,
                        supplierOutboundDate: null,
                        storageDate: null,
                        deduction: null,
                        rankInfo: null,
                        rankPersonId: null,
                        rankPersonName: null,
                        feeInfo: null,
        },
        // 表单参数
        form: {},
        // 表单校验
        rules: {
        }
      };
    },
    created() {
      this.getList();
    },
    methods: {
      /** 查询采购单列表 */
      getList() {
        this.loading = true;
        listPurchase_order(this.queryParams).then(response => {
          this.purchase_orderList = response.rows;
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
                        purchaseOrderId: null,
                        purchaseOrderNo: null,
                        deliveryType: null,
                        purchaseFee: null,
                        supplierId: null,
                        supplierName: null,
                        productId: null,
                        productPrice: null,
                        productName: null,
                        productLocation: null,
                        productDate: null,
                        airDry: null,
                        filterPass: null,
                        signDate: null,
                        deliveryDate: null,
                        billDate: null,
                        paymentDate: null,
                        settleDate: null,
                        supplierOutboundDate: null,
                        storageDate: null,
                        deduction: null,
                        rankInfo: null,
                        rankPersonId: null,
                        rankPersonName: null,
                        feeInfo: null,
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
        this.ids = selection.map(item => item.purchaseOrderId)
        this.single = selection.length!==1
        this.multiple = !selection.length
      },
      onRowClick(row){
        if (!this.singleSelect) {
          return;
        }
        this.$emit('onSingleSelect',row)
      },
      /** 新增按钮操作 */
      handleAdd() {
        this.reset();
        this.open = true;
        this.title = "添加采购单";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const purchaseOrderId = row.purchaseOrderId || this.ids
        getPurchase_order(purchaseOrderId).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改采购单";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.purchaseOrderId != null) {
              updatePurchase_order(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addPurchase_order(this.form).then(response => {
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
        const purchaseOrderIds = row.purchaseOrderId || this.ids;
        this.$modal.confirm('是否确认删除采购单编号为"' + purchaseOrderIds + '"的数据项？').then(function() {
          return delPurchase_order(purchaseOrderIds);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('business/purchase_order/export', {
      ...this.queryParams
    }, `purchase_order_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
