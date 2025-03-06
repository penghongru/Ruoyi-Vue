<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="合同号" prop="contractCode">
                    <el-input
                        v-model="queryParams.contractCode"
                        placeholder="请输入合同号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="供应商编号" prop="supplierId">
                    <el-input
                        v-model="queryParams.supplierId"
                        placeholder="请输入供应商编号"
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
                  <el-form-item label="合同签订日期">
                    <el-date-picker
                        v-model="dateRangeSignDate"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="计量单位" prop="countUnit">
                    <el-input
                        v-model="queryParams.countUnit"
                        placeholder="请输入计量单位"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="箱数" prop="containerCount">
                    <el-input
                        v-model="queryParams.containerCount"
                        placeholder="请输入箱数"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="合同数量" prop="contractCount">
                    <el-input
                        v-model="queryParams.contractCount"
                        placeholder="请输入合同数量"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="结算吨数" prop="closeCount">
                    <el-input
                        v-model="queryParams.closeCount"
                        placeholder="请输入结算吨数"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="合同单价" prop="contractUnitPrice">
                    <el-input
                        v-model="queryParams.contractUnitPrice"
                        placeholder="请输入合同单价"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="合同交货日期">
                    <el-date-picker
                        v-model="dateRangeContractDeliveryDate"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="本单位负责人编号" prop="chargerId">
                    <el-input
                        v-model="queryParams.chargerId"
                        placeholder="请输入本单位负责人编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="本单位负责人名称" prop="chargerName">
                    <el-input
                        v-model="queryParams.chargerName"
                        placeholder="请输入本单位负责人名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="产品编号" prop="productId">
                    <el-input
                        v-model="queryParams.productId"
                        placeholder="请输入产品编号"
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
                  <el-form-item label="年份" prop="productYear">
                    <el-input
                        v-model="queryParams.productYear"
                        placeholder="请输入年份"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="产地" prop="productionAddress">
                    <el-input
                        v-model="queryParams.productionAddress"
                        placeholder="请输入产地"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="税率" prop="taxRate">
                    <el-input
                        v-model="queryParams.taxRate"
                        placeholder="请输入税率"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="税额" prop="taxAmount">
                    <el-input
                        v-model="queryParams.taxAmount"
                        placeholder="请输入税额"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="不含税额金额" prop="taxOutAmount">
                    <el-input
                        v-model="queryParams.taxOutAmount"
                        placeholder="请输入不含税额金额"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="总金额" prop="totalAmount">
                    <el-input
                        v-model="queryParams.totalAmount"
                        placeholder="请输入总金额"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="容量" prop="capacity">
                    <el-input
                        v-model="queryParams.capacity"
                        placeholder="请输入容量"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="融资公司编号" prop="financeId">
                    <el-input
                        v-model="queryParams.financeId"
                        placeholder="请输入融资公司编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="融资公司名称" prop="financeName">
                    <el-input
                        v-model="queryParams.financeName"
                        placeholder="请输入融资公司名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="融资合同编号" prop="financeContractId">
                    <el-input
                        v-model="queryParams.financeContractId"
                        placeholder="请输入融资合同编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="融资合同编码" prop="financeContractCode">
                    <el-input
                        v-model="queryParams.financeContractCode"
                        placeholder="请输入融资合同编码"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="已付款金额" prop="payedAmount">
                    <el-input
                        v-model="queryParams.payedAmount"
                        placeholder="请输入已付款金额"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="水分标准" prop="moistureStand">
                    <el-input
                        v-model="queryParams.moistureStand"
                        placeholder="请输入水分标准"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="呕吐毒素标准" prop="vomitStand">
                    <el-input
                        v-model="queryParams.vomitStand"
                        placeholder="请输入呕吐毒素标准"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="霉变标准" prop="mildewStand">
                    <el-input
                        v-model="queryParams.mildewStand"
                        placeholder="请输入霉变标准"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="赤霉素毒素标准" prop="gibberellinsStand">
                    <el-input
                        v-model="queryParams.gibberellinsStand"
                        placeholder="请输入赤霉素毒素标准"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="是否过筛" prop="isFilter">
                    <el-input
                        v-model="queryParams.isFilter"
                        placeholder="请输入是否过筛"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="是否吹风" prop="isDray">
                    <el-input
                        v-model="queryParams.isDray"
                        placeholder="请输入是否吹风"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="是否包到港" prop="isArrivePort">
                    <el-input
                        v-model="queryParams.isArrivePort"
                        placeholder="请输入是否包到港"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="拖车费" prop="dragFee">
                    <el-input
                        v-model="queryParams.dragFee"
                        placeholder="请输入拖车费"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="付款日期">
                    <el-date-picker
                        v-model="dateRangePayDate"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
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
            v-hasPermi="['purchase:purchase_order:add']"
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
            v-hasPermi="['purchase:purchase_order:edit']"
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
            v-hasPermi="['purchase:purchase_order:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['purchase:purchase_order:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="purchase_orderList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="合同号" align="center" prop="contractCode" />
              <el-table-column label="供应商编号" align="center" prop="supplierId" />
              <el-table-column label="供应商名称" align="center" prop="supplierName" />
              <el-table-column label="合同签订日期" align="center" prop="signDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.signDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="计量单位" align="center" prop="countUnit" />
              <el-table-column label="箱数" align="center" prop="containerCount" />
              <el-table-column label="合同数量" align="center" prop="contractCount" />
              <el-table-column label="结算吨数" align="center" prop="closeCount" />
              <el-table-column label="合同单价" align="center" prop="contractUnitPrice" />
              <el-table-column label="合同交货日期" align="center" prop="contractDeliveryDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.contractDeliveryDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="本单位负责人编号" align="center" prop="chargerId" />
              <el-table-column label="本单位负责人名称" align="center" prop="chargerName" />
              <el-table-column label="产品编号" align="center" prop="productId" />
              <el-table-column label="产品名称" align="center" prop="productName" />
              <el-table-column label="年份" align="center" prop="productYear" />
              <el-table-column label="产地" align="center" prop="productionAddress" />
              <el-table-column label="税率" align="center" prop="taxRate" />
              <el-table-column label="税额" align="center" prop="taxAmount" />
              <el-table-column label="不含税额金额" align="center" prop="taxOutAmount" />
              <el-table-column label="总金额" align="center" prop="totalAmount" />
              <el-table-column label="容量" align="center" prop="capacity" />
              <el-table-column label="融资公司编号" align="center" prop="financeId" />
              <el-table-column label="融资公司名称" align="center" prop="financeName" />
              <el-table-column label="融资合同编号" align="center" prop="financeContractId" />
              <el-table-column label="融资合同编码" align="center" prop="financeContractCode" />
              <el-table-column label="状态" align="center" prop="status" />
              <el-table-column label="已付款金额" align="center" prop="payedAmount" />
              <el-table-column label="水分标准" align="center" prop="moistureStand" />
              <el-table-column label="呕吐毒素标准" align="center" prop="vomitStand" />
              <el-table-column label="霉变标准" align="center" prop="mildewStand" />
              <el-table-column label="赤霉素毒素标准" align="center" prop="gibberellinsStand" />
              <el-table-column label="其他质量标准信息" align="center" prop="extStandInfo" />
              <el-table-column label="是否过筛" align="center" prop="isFilter" />
              <el-table-column label="是否吹风" align="center" prop="isDray" />
              <el-table-column label="是否包到港" align="center" prop="isArrivePort" />
              <el-table-column label="拖车费" align="center" prop="dragFee" />
              <el-table-column label="其他费用信息" align="center" prop="otherFee" />
              <el-table-column label="付款日期" align="center" prop="payDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.payDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="结算磅类型" align="center" prop="closePoundType" />
              <el-table-column label="扣款情况" align="center" prop="deduceInfo" />
              <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['purchase:purchase_order:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['purchase:purchase_order:remove']"
          >删除</el-button>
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
                            <el-form-item label="合同号" prop="contractCode">
                              <el-input v-model="form.contractCode" placeholder="请输入合同号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="供应商编号" prop="supplierId">
                              <el-input v-model="form.supplierId" placeholder="请输入供应商编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="供应商名称" prop="supplierName">
                              <el-input v-model="form.supplierName" placeholder="请输入供应商名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="合同签订日期" prop="signDate">
                              <el-date-picker clearable
                                              v-model="form.signDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择合同签订日期">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="计量单位" prop="countUnit">
                              <el-input v-model="form.countUnit" placeholder="请输入计量单位" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="箱数" prop="containerCount">
                              <el-input v-model="form.containerCount" placeholder="请输入箱数" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="合同数量" prop="contractCount">
                              <el-input v-model="form.contractCount" placeholder="请输入合同数量" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="结算吨数" prop="closeCount">
                              <el-input v-model="form.closeCount" placeholder="请输入结算吨数" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="合同单价" prop="contractUnitPrice">
                              <el-input v-model="form.contractUnitPrice" placeholder="请输入合同单价" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="合同交货日期" prop="contractDeliveryDate">
                              <el-date-picker clearable
                                              v-model="form.contractDeliveryDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择合同交货日期">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="本单位负责人编号" prop="chargerId">
                              <el-input v-model="form.chargerId" placeholder="请输入本单位负责人编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="本单位负责人名称" prop="chargerName">
                              <el-input v-model="form.chargerName" placeholder="请输入本单位负责人名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="产品编号" prop="productId">
                              <el-input v-model="form.productId" placeholder="请输入产品编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="产品名称" prop="productName">
                              <el-input v-model="form.productName" placeholder="请输入产品名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="年份" prop="productYear">
                              <el-input v-model="form.productYear" placeholder="请输入年份" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="产地" prop="productionAddress">
                              <el-input v-model="form.productionAddress" placeholder="请输入产地" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="税率" prop="taxRate">
                              <el-input v-model="form.taxRate" placeholder="请输入税率" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="税额" prop="taxAmount">
                              <el-input v-model="form.taxAmount" placeholder="请输入税额" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="不含税额金额" prop="taxOutAmount">
                              <el-input v-model="form.taxOutAmount" placeholder="请输入不含税额金额" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="总金额" prop="totalAmount">
                              <el-input v-model="form.totalAmount" placeholder="请输入总金额" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="容量" prop="capacity">
                              <el-input v-model="form.capacity" placeholder="请输入容量" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="融资公司编号" prop="financeId">
                              <el-input v-model="form.financeId" placeholder="请输入融资公司编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="融资公司名称" prop="financeName">
                              <el-input v-model="form.financeName" placeholder="请输入融资公司名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="融资合同编号" prop="financeContractId">
                              <el-input v-model="form.financeContractId" placeholder="请输入融资合同编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="融资合同编码" prop="financeContractCode">
                              <el-input v-model="form.financeContractCode" placeholder="请输入融资合同编码" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="已付款金额" prop="payedAmount">
                              <el-input v-model="form.payedAmount" placeholder="请输入已付款金额" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="水分标准" prop="moistureStand">
                              <el-input v-model="form.moistureStand" placeholder="请输入水分标准" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="呕吐毒素标准" prop="vomitStand">
                              <el-input v-model="form.vomitStand" placeholder="请输入呕吐毒素标准" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="霉变标准" prop="mildewStand">
                              <el-input v-model="form.mildewStand" placeholder="请输入霉变标准" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="赤霉素毒素标准" prop="gibberellinsStand">
                              <el-input v-model="form.gibberellinsStand" placeholder="请输入赤霉素毒素标准" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="其他质量标准信息" prop="extStandInfo">
                              <el-input v-model="form.extStandInfo" type="textarea" placeholder="请输入内容" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="是否过筛" prop="isFilter">
                              <el-input v-model="form.isFilter" placeholder="请输入是否过筛" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="是否吹风" prop="isDray">
                              <el-input v-model="form.isDray" placeholder="请输入是否吹风" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="是否包到港" prop="isArrivePort">
                              <el-input v-model="form.isArrivePort" placeholder="请输入是否包到港" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="拖车费" prop="dragFee">
                              <el-input v-model="form.dragFee" placeholder="请输入拖车费" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="其他费用信息" prop="otherFee">
                              <el-input v-model="form.otherFee" type="textarea" placeholder="请输入内容" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="付款日期" prop="payDate">
                              <el-date-picker clearable
                                              v-model="form.payDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择付款日期">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="扣款情况" prop="deduceInfo">
                              <el-input v-model="form.deduceInfo" type="textarea" placeholder="请输入内容" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="备注" prop="remark">
                              <el-input v-model="form.remark" placeholder="请输入备注" />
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
  import { listPurchase_order, getPurchase_order, delPurchase_order, addPurchase_order, updatePurchase_order } from "@/api/purchase/purchase_order";

  export default {
    name: "Purchase_order",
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
        purchase_orderList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 备注时间范围
        dateRangeSignDate: [],
        // 备注时间范围
        dateRangeContractDeliveryDate: [],
        // 备注时间范围
        dateRangePayDate: [],
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        contractCode: null,
                        supplierId: null,
                        supplierName: null,
                        signDate: null,
                        countUnit: null,
                        containerCount: null,
                        contractCount: null,
                        closeCount: null,
                        contractUnitPrice: null,
                        contractDeliveryDate: null,
                        chargerId: null,
                        chargerName: null,
                        productId: null,
                        productName: null,
                        productYear: null,
                        productionAddress: null,
                        taxRate: null,
                        taxAmount: null,
                        taxOutAmount: null,
                        totalAmount: null,
                        capacity: null,
                        financeId: null,
                        financeName: null,
                        financeContractId: null,
                        financeContractCode: null,
                        status: null,
                        payedAmount: null,
                        moistureStand: null,
                        vomitStand: null,
                        mildewStand: null,
                        gibberellinsStand: null,
                        extStandInfo: null,
                        isFilter: null,
                        isDray: null,
                        isArrivePort: null,
                        dragFee: null,
                        otherFee: null,
                        payDate: null,
                        closePoundType: null,
                        deduceInfo: null,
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
        this.queryParams.params = {};
        if (null != this.dateRangeSignDate && '' != this.dateRangeSignDate) {
          this.queryParams.params["beginSignDate"] = this.dateRangeSignDate[0];
          this.queryParams.params["endSignDate"] = this.dateRangeSignDate[1];
        }
        if (null != this.dateRangeContractDeliveryDate && '' != this.dateRangeContractDeliveryDate) {
          this.queryParams.params["beginContractDeliveryDate"] = this.dateRangeContractDeliveryDate[0];
          this.queryParams.params["endContractDeliveryDate"] = this.dateRangeContractDeliveryDate[1];
        }
        if (null != this.dateRangePayDate && '' != this.dateRangePayDate) {
          this.queryParams.params["beginPayDate"] = this.dateRangePayDate[0];
          this.queryParams.params["endPayDate"] = this.dateRangePayDate[1];
        }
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
                        id: null,
                        contractCode: null,
                        supplierId: null,
                        supplierName: null,
                        signDate: null,
                        countUnit: null,
                        containerCount: null,
                        contractCount: null,
                        closeCount: null,
                        contractUnitPrice: null,
                        contractDeliveryDate: null,
                        chargerId: null,
                        chargerName: null,
                        productId: null,
                        productName: null,
                        productYear: null,
                        productionAddress: null,
                        taxRate: null,
                        taxAmount: null,
                        taxOutAmount: null,
                        totalAmount: null,
                        capacity: null,
                        financeId: null,
                        financeName: null,
                        financeContractId: null,
                        financeContractCode: null,
                        status: null,
                        payedAmount: null,
                        moistureStand: null,
                        vomitStand: null,
                        mildewStand: null,
                        gibberellinsStand: null,
                        extStandInfo: null,
                        isFilter: null,
                        isDray: null,
                        isArrivePort: null,
                        dragFee: null,
                        otherFee: null,
                        payDate: null,
                        closePoundType: null,
                        deduceInfo: null,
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
        this.dateRangeSignDate = [];
        this.dateRangeContractDeliveryDate = [];
        this.dateRangePayDate = [];
        this.resetForm("queryForm");
        this.handleQuery();
      },
      // 多选框选中数据
      handleSelectionChange(selection) {
        this.selection = selection;
        this.ids = selection.map(item => item.id)
        this.single = selection.length!==1
        this.multiple = !selection.length
      },
      onRowClick(row){
        if (!this.singleSelect) {
          return;
        }
        this.$emit('onSingleSelect',row)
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
        this.title = "添加采购单";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getPurchase_order(id).then(response => {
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
        const ids = row.id || this.ids;
        this.$modal.confirm('是否确认删除采购单编号为"' + ids + '"的数据项？').then(function() {
          return delPurchase_order(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('purchase/purchase_order/export', {
      ...this.queryParams
    }, `purchase_order_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
