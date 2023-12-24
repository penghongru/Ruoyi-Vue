<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="120px">
      <el-form-item label="集装箱编号" prop="num">
        <el-input
          v-model="queryParams.num"
          placeholder="请输入集装箱编号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="集装箱状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择集装箱状态" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_package_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="海运" prop="seaTransportId" v-if="!dialog || checkParam(seaTransportId)">
        <sea-transport-select v-model="queryParams.seaTransportId"/>
      </el-form-item>
      <el-form-item label="商品" prop="productId">
        <product-select v-model="queryParams.productId"/>
      </el-form-item>
      <el-form-item label="出库单" prop="outboundId" v-if="!dialog || checkParam(outboundId)">
        <store-outbound-select v-model="queryParams.outboundId"/>
      </el-form-item>
      <el-form-item label="装箱负责人" prop="packagePrincipal">
        <user-select v-model="queryParams.packagePrincipal"/>
      </el-form-item>
      <el-form-item label="质检负责人" prop="inspectPrincipal">
        <user-select v-model="queryParams.inspectPrincipal"/>
      </el-form-item>
      <el-form-item label="启运仓库" prop="startStoreId">
        <store-unit-select v-model="queryParams.startStoreId"/>
      </el-form-item>
      <el-form-item label="启运仓陆运" prop="startLandTransportId" v-if="!dialog || checkParam(startLandTransportId)">
        <land-transport-select v-model="queryParams.startLandTransportId"/>
      </el-form-item>
      <el-form-item label="启运港磅负责人" prop="startPortPoundPrincipal">
        <user-select v-model="queryParams.startPortPoundPrincipal"/>
      </el-form-item>
      <el-form-item label="启运港口" prop="startPortId">
        <port-select v-model="queryParams.startPortId"/>
      </el-form-item>
      <el-form-item label="目的港口" prop="targetPortId">
        <port-select v-model="queryParams.targetPortId"/>
      </el-form-item>
      <el-form-item label="目的港磅负责人" prop="targetPortPoundPrincipal">
        <user-select v-model="queryParams.targetPortPoundPrincipal"/>
      </el-form-item>
      <el-form-item label="卸船负责人" prop="unloadPrincipal">
        <user-select v-model="queryParams.unloadPrincipal"/>
      </el-form-item>
      <el-form-item label="目的仓库" prop="targetStoreId">
        <store-unit-select v-model="queryParams.targetStoreId"/>
      </el-form-item>
      <el-form-item label="目的仓陆运" prop="targetLandTransportId">
        <land-transport-select v-model="queryParams.targetLandTransportId"/>
      </el-form-item>
      <el-form-item label="入库单" prop="storageId" v-if="!dialog || checkParam(storageId)">
        <store-storage-select v-model="queryParams.storageId"/>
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
          v-hasPermi="['transport:package:add']"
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
          v-hasPermi="['transport:package:edit']"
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
          v-hasPermi="['transport:package:remove']"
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
          v-hasPermi="['transport:package:export']"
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

    <el-table v-loading="loading" :data="packageList" @row-click="handleInfoDisplay"
              @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="集装箱编号" align="center" prop="num"/>
      <el-table-column label="集装箱状态" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_package_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="商品" align="center" prop="productInfo.name"/>
      <el-table-column label="商品数量" align="center" prop="productCount"/>
      <el-table-column label="商品开票价" align="center" prop="productInvoicePrice"/>
      <el-table-column label="出库单" align="center" prop="outboundInfo.num"/>
      <el-table-column label="质检封号" align="center" prop="inspectSealNum.voyage"/>
      <el-table-column label="启运仓库" align="center" prop="startStoreInfo.name"/>
      <el-table-column label="船名航次" align="center" prop="seaTransportInfo.voyage"/>
      <el-table-column label="启运仓陆运" align="center" prop="startLandTransportInfo.num"/>
      <el-table-column label="目的港口" align="center" prop="targetPortInfo.name"/>
      <el-table-column label="目的仓库" align="center" prop="targetStoreInfo.name"/>
      <el-table-column label="目的仓陆运" align="center" prop="targetLandTransportInfo.num"/>
      <el-table-column label="入库单" align="center" prop="storageInfo.num"/>
      <el-table-column label="成本" align="center" prop="storageInfo.num">
        <template slot-scope="scope">
          <el-tag type="success">{{ parseNum(scope.row.feeCost.cost)}}</el-tag>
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


    <!-- 集装箱信息对话框 -->
    <el-dialog :visible.sync="infoDisplay.open" width="70vw"
               append-to-body>
      <el-descriptions style="margin-top: 20px" title="集装箱信息" :column="6" border>
        <template slot="extra">
          <el-button type="primary" size="small" @click="handleException(form)">异常</el-button>
          <el-button type="primary" size="small" @click="handleUpdate(form)">修改</el-button>
          <el-button type="primary" size="small" @click="handleDelete(form)">删除</el-button>
        </template>
        <el-descriptions-item label="集装箱编号">
          {{ form.num }}
        </el-descriptions-item>
        <el-descriptions-item label="集装箱状态">
          {{ form.status }}
        </el-descriptions-item>
        <el-descriptions-item label="海运">
          {{ checkParam(form.seaTransportInfo) ? '' : form.seaTransportInfo.voyage }}
        </el-descriptions-item>
        <el-descriptions-item label="商品">
          {{ checkParam(form.productInfo) ? '' : form.productInfo.name }}
        </el-descriptions-item>
        <el-descriptions-item label="商品数量">
          {{ form.productCount }}
        </el-descriptions-item>
        <el-descriptions-item label="商品开票价">
          {{ form.productInvoicePrice }}
        </el-descriptions-item>
        <el-descriptions-item label="运输损失">
          {{form.dropCount}}
        </el-descriptions-item>
      </el-descriptions>
      <el-tabs style="margin-top: 20px">
        <el-tab-pane label="出库信息">
          <el-descriptions :column="6" border>
            <el-descriptions-item label="出库单">
              {{ checkParam(form.outboundInfo) ? '' : form.outboundInfo.num }}
            </el-descriptions-item>
            <el-descriptions-item label="装箱日期">
              {{ parseTime(form.packageDate, '{y}-{m}-{d}') }}
            </el-descriptions-item>
            <el-descriptions-item label="天气">
              {{ form.weather }}
            </el-descriptions-item>
            <el-descriptions-item label="装箱地址">
              {{ form.packageAddress }}
            </el-descriptions-item>
            <el-descriptions-item label="装箱负责人">
              {{ checkParam(form.packagePrincipalInfo) ? '' : form.packagePrincipalInfo.userName }}
            </el-descriptions-item>
            <el-descriptions-item label="装箱备注">
              {{ form.packageRemark }}
            </el-descriptions-item>
          </el-descriptions>
        </el-tab-pane>
        <el-tab-pane label="质检信息">
          <el-descriptions :column="6" border>
            <el-descriptions-item label="质检日期">
              {{ parseTime(form.inspectDate, '{y}-{m}-{d}') }}
            </el-descriptions-item>
            <el-descriptions-item label="质检封号">
              {{ form.inspectSealNum }}
            </el-descriptions-item>
            <el-descriptions-item label="集装箱容量">
              {{ form.inspectPackageCapacity }}
            </el-descriptions-item>
            <el-descriptions-item label="集装箱重量">
              {{ form.inspectPackageWeight }}
            </el-descriptions-item>
            <el-descriptions-item label="进港小号">
              {{ form.inspectInboundTrumpet }}
            </el-descriptions-item>
            <el-descriptions-item label="水分含量">
              {{ form.inspectMoistureContent }}
            </el-descriptions-item>
            <el-descriptions-item label="霉变与坏死率%">
              {{ form.inspectDamageRatio }}
            </el-descriptions-item>
            <el-descriptions-item label="其他粮质情况">
              {{ form.inspectExtQualityStatus }}
            </el-descriptions-item>
            <el-descriptions-item label="粮质分类">
              {{ form.inspectQualityType }}
            </el-descriptions-item>
            <el-descriptions-item label="产地">
              {{ form.inspectOrigin }}
            </el-descriptions-item>
            <el-descriptions-item label="是否粘贴">
              {{ form.inspectStick }}
            </el-descriptions-item>
            <el-descriptions-item label="是否打发泡">
              {{ form.inspectFoam }}
            </el-descriptions-item>
            <el-descriptions-item label="是否投药">
              {{ form.inspectMedic }}
            </el-descriptions-item>
            <el-descriptions-item label="呕吐毒素">
              {{ form.inspectVomitoxin }}
            </el-descriptions-item>
            <el-descriptions-item label="赤霉毒素">
              {{ form.inspectGibberellins }}
            </el-descriptions-item>
            <el-descriptions-item label="质检负责人">
              {{ checkParam(form.inspectPrincipalInfo) ? '' : form.inspectPrincipalInfo.userName }}
            </el-descriptions-item>
            <el-descriptions-item label="质检备注">
              {{ form.inspectRemark }}
            </el-descriptions-item>
          </el-descriptions>
        </el-tab-pane>
        <el-tab-pane label="启运仓库信息">
          <el-descriptions :column="6" border>
            <el-descriptions-item label="启运仓库">
              {{ checkParam(form.startStoreInfo) ? '' : form.startStoreInfo.name }}
            </el-descriptions-item>
            <el-descriptions-item label="启运仓陆运">
              {{ checkParam(form.startLandTransportInfo) ? '' : form.startLandTransportInfo.num }}
            </el-descriptions-item>
          </el-descriptions>
        </el-tab-pane>
        <el-tab-pane label="启运港磅信息">
          <el-descriptions :column="6" border>
            <el-descriptions-item label="磅重日期">
              {{ parseTime(form.startPortPoundDate, '{y}-{m}-{d}') }}
            </el-descriptions-item>
            <el-descriptions-item label="磅单编号">
              {{ form.startPortPoundNum }}
            </el-descriptions-item>
            <el-descriptions-item label="磅重">
              {{ form.startPortPoundWeight }}
            </el-descriptions-item>
            <el-descriptions-item label="港磅负责人">
              {{ checkParam(form.startPortPoundPrincipalInfo) ? '' : form.startPortPoundPrincipalInfo.userName }}
            </el-descriptions-item>
            <el-descriptions-item label="港磅备注">
              {{ form.startPortPoundRemark }}
            </el-descriptions-item>
          </el-descriptions>
        </el-tab-pane>
        <el-tab-pane label="启运港信息/费用">
          <el-descriptions :column="6" border>
            <el-descriptions-item label="启运港口">
              {{ checkParam(form.startPortInfo) ? '' : form.startPortInfo.name }}
            </el-descriptions-item>
            <el-descriptions-item label="港杂费">
              {{ form.startPortChargeFee }}
            </el-descriptions-item>
            <el-descriptions-item label="港杂费类型">
              {{ form.startPortChargeFeeType }}
            </el-descriptions-item>
            <el-descriptions-item label="港杂费归属">
              {{ form.startPortChargeFeeBelongs }}
            </el-descriptions-item>
            <el-descriptions-item label="打单费">
              {{ form.startPortBillFee }}
            </el-descriptions-item>
            <el-descriptions-item label="打单费类型">
              {{ form.startPortBillFeeType }}
            </el-descriptions-item>
            <el-descriptions-item label="打单费归属">
              {{ form.startPortBillFeeBelongs }}
            </el-descriptions-item>
            <el-descriptions-item label="办单费">
              {{ form.startPortOrderFee }}
            </el-descriptions-item>
            <el-descriptions-item label="办单费类型">
              {{ form.startPortOrderFeeType }}
            </el-descriptions-item>
            <el-descriptions-item label="办单费归属">
              {{ form.startPortOrderFeeBelongs }}
            </el-descriptions-item>
            <el-descriptions-item label="开票费">
              {{ form.startPortInvoiceFee }}
            </el-descriptions-item>
            <el-descriptions-item label="开票费类型">
              {{ form.startPortInvoiceFeeType }}
            </el-descriptions-item>
            <el-descriptions-item label="开票费归属">
              {{ form.startPortInvoiceFeeBelongs }}
            </el-descriptions-item>
            <el-descriptions-item label="过磅费">
              {{ form.startPortPoundFee }}
            </el-descriptions-item>
            <el-descriptions-item label="过磅费类型">
              {{ form.startPortPoundFeeType }}
            </el-descriptions-item>
            <el-descriptions-item label="过磅费归属">
              {{ form.startPortPoundFeeBelongs }}
            </el-descriptions-item>
            <el-descriptions-item label="洗箱费">
              {{ form.startPortWashFee }}
            </el-descriptions-item>
            <el-descriptions-item label="洗箱费类型">
              {{ form.startPortWashFeeType }}
            </el-descriptions-item>
            <el-descriptions-item label="洗箱费归属">
              {{ form.startPortWashFeeBelongs }}
            </el-descriptions-item>
            <el-descriptions-item label="修箱费">
              {{ form.startPortFixFee }}
            </el-descriptions-item>
            <el-descriptions-item label="修箱费类型">
              {{ form.startPortFixFeeType }}
            </el-descriptions-item>
            <el-descriptions-item label="修箱费归属">
              {{ form.startPortFixFeeBelongs }}
            </el-descriptions-item>
            <el-descriptions-item label="其他费用">
              {{ form.startPortExtFee }}
            </el-descriptions-item>
            <el-descriptions-item label="其他费用类型">
              {{ form.startPortExtFeeType }}
            </el-descriptions-item>
            <el-descriptions-item label="其他费用归属">
              {{ form.startPortExtFeeBelongs }}
            </el-descriptions-item>
          </el-descriptions>
        </el-tab-pane>
        <el-tab-pane label="目的港信息/费用">
          <el-descriptions :column="6" border>
            <el-descriptions-item label="目的港口">
              {{ checkParam(form.targetPortInfo) ? '' : form.targetPortInfo.name }}
            </el-descriptions-item>
            <el-descriptions-item label="港杂费">
              {{ form.targetPortChargeFee }}
            </el-descriptions-item>
            <el-descriptions-item label="港杂费类型">
              {{ form.targetPortChargeFeeType }}
            </el-descriptions-item>
            <el-descriptions-item label="港杂费归属">
              {{ form.targetPortChargeFeeBelongs }}
            </el-descriptions-item>
            <el-descriptions-item label="打单费">
              {{ form.targetPortBillFee }}
            </el-descriptions-item>
            <el-descriptions-item label="打单费类型">
              {{ form.targetPortBillFeeType }}
            </el-descriptions-item>
            <el-descriptions-item label="打单费归属">
              {{ form.targetPortBillFeeBelongs }}
            </el-descriptions-item>
            <el-descriptions-item label="办单费">
              {{ form.targetPortOrderFee }}
            </el-descriptions-item>
            <el-descriptions-item label="办单费类型">
              {{ form.targetPortOrderFeeType }}
            </el-descriptions-item>
            <el-descriptions-item label="办单费归属">
              {{ form.targetPortOrderFeeBelongs }}
            </el-descriptions-item>
            <el-descriptions-item label="开票费">
              {{ form.targetPortInvoiceFee }}
            </el-descriptions-item>
            <el-descriptions-item label="开票费类型">
              {{ form.targetPortInvoiceFeeType }}
            </el-descriptions-item>
            <el-descriptions-item label="开票费归属">
              {{ form.targetPortInvoiceFeeBelongs }}
            </el-descriptions-item>
            <el-descriptions-item label="过磅费">
              {{ form.targetPortPoundFee }}
            </el-descriptions-item>
            <el-descriptions-item label="过磅费类型">
              {{ form.targetPortPoundFeeType }}
            </el-descriptions-item>
            <el-descriptions-item label="过磅费归属">
              {{ form.targetPortPoundFeeBelongs }}
            </el-descriptions-item>
            <el-descriptions-item label="滞箱费">
              {{ form.targetPortDelayFee }}
            </el-descriptions-item>
            <el-descriptions-item label="滞箱费类型">
              {{ form.targetPortDelayFeeType }}
            </el-descriptions-item>
            <el-descriptions-item label="滞箱费归属">
              {{ form.targetPortDelayFeeBelongs }}
            </el-descriptions-item>
            <el-descriptions-item label="洗箱费">
              {{ form.targetPortWashFee }}
            </el-descriptions-item>
            <el-descriptions-item label="洗箱费类型">
              {{ form.targetPortWashFeeType }}
            </el-descriptions-item>
            <el-descriptions-item label="洗箱费归属">
              {{ form.targetPortWashFeeBelongs }}
            </el-descriptions-item>
            <el-descriptions-item label="修箱费">
              {{ form.targetPortFixFee }}
            </el-descriptions-item>
            <el-descriptions-item label="修箱费类型">
              {{ form.targetPortFixFeeType }}
            </el-descriptions-item>
            <el-descriptions-item label="修箱费归属">
              {{ form.targetPortFixFeeBelongs }}
            </el-descriptions-item>
            <el-descriptions-item label="还柜费">
              {{ form.targetPortReturnFee }}
            </el-descriptions-item>
            <el-descriptions-item label="还柜费类型">
              {{ form.targetPortReturnFeeType }}
            </el-descriptions-item>
            <el-descriptions-item label="还柜费归属">
              {{ form.targetPortReturnFeeBelongs }}
            </el-descriptions-item>
            <el-descriptions-item label="thc费">
              {{ form.targetPortThcFee }}
            </el-descriptions-item>
            <el-descriptions-item label="thc费类型">
              {{ form.targetPortThcFeeType }}
            </el-descriptions-item>
            <el-descriptions-item label="thc费归属">
              {{ form.targetPortThcFeeBelongs }}
            </el-descriptions-item>
            <el-descriptions-item label="电子信息服务费">
              {{ form.targetPortInfoFee }}
            </el-descriptions-item>
            <el-descriptions-item label="电子信息服务费类型">
              {{ form.targetPortInfoFeeType }}
            </el-descriptions-item>
            <el-descriptions-item label="电子信息服务费归属">
              {{ form.targetPortInfoFeeBelongs }}
            </el-descriptions-item>
            <el-descriptions-item label="其他费用">
              {{ form.targetPortExtFee }}
            </el-descriptions-item>
            <el-descriptions-item label="其他费用类型">
              {{ form.targetPortExtFeeType }}
            </el-descriptions-item>
            <el-descriptions-item label="其他费用归属">
              {{ form.targetPortExtFeeBelongs }}
            </el-descriptions-item>
          </el-descriptions>
        </el-tab-pane>
        <el-tab-pane label="目的港磅信息">
          <el-descriptions :column="6" border>
            <el-descriptions-item label="磅重日期">
              {{ parseTime(form.targetPortPoundDate, '{y}-{m}-{d}') }}
            </el-descriptions-item>
            <el-descriptions-item label="磅单编号">
              {{ form.targetPortPoundNum }}
            </el-descriptions-item>
            <el-descriptions-item label="磅重">
              {{ form.targetPortPoundWeight }}
            </el-descriptions-item>
            <el-descriptions-item label="港磅负责人">
              {{ checkParam(form.targetPortPoundPrincipalInfo) ? '' : form.targetPortPoundPrincipalInfo.userName }}
            </el-descriptions-item>
            <el-descriptions-item label="港磅备注">
              {{ form.targetPortPoundRemark }}
            </el-descriptions-item>
          </el-descriptions>
        </el-tab-pane>
        <el-tab-pane label="卸船信息">
          <el-descriptions :column="6" border>
            <el-descriptions-item label="卸船日期">
              {{ parseTime(form.unloadDate, '{y}-{m}-{d}') }}
            </el-descriptions-item>
            <el-descriptions-item label="免堆期(天)">
              {{ form.unloadFreeDays }}
            </el-descriptions-item>
            <el-descriptions-item label="卸船负责人">
              {{ checkParam(form.unloadPrincipalInfo) ? '' : form.unloadPrincipalInfo.userName }}
            </el-descriptions-item>
          </el-descriptions>
        </el-tab-pane>
        <el-tab-pane label="目的仓库信息">
          <el-descriptions :column="6" border>
            <el-descriptions-item label="目的仓库">
              {{ checkParam(form.targetStoreInfo) ? '' : form.targetStoreInfo.name }}
            </el-descriptions-item>
            <el-descriptions-item label="目的仓陆运">
              {{ checkParam(form.targetLandTransportInfo) ? '' : form.targetLandTransportInfo.num }}
            </el-descriptions-item>
            <el-descriptions-item label="入库单">
              {{ checkParam(form.storageInfo) ? '' : form.storageInfo.num }}
            </el-descriptions-item>
            <el-descriptions-item label="备注">
              {{ form.remark }}
            </el-descriptions-item>
          </el-descriptions>
        </el-tab-pane>
        <el-tab-pane label="成本">
          <el-descriptions title="北方成本" :column="6" border>
            <el-descriptions-item label="启运港港杂费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.northStartPortChargeCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="启运港打单费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.northStartPortBillCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="启运港办单费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.northStartPortOrderCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="启运港开票费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.northStartPortInvoiceCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="启运港过磅费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.northStartPortPoundCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="启运港洗箱费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.northStartPortWashCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="启运港修箱费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.northStartPortFixCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="启运港其他费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.northStartPortExtCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="目的港港杂费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.northTargetPortChargeCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="目的港打单费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.northTargetPortBillCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="目的港办单费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.northTargetPortOrderCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="目的港开票费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.northTargetPortInvoiceCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="目的港过磅费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.northTargetPortPoundCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="目的港滞箱费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.northTargetPortDelayCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="目的港洗箱费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.northTargetPortWashCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="目的港修箱费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.northTargetPortFixCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="目的港还柜费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.northTargetPortReturnCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="目的港滞箱费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.northTargetPortDelayCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="目的港thc费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.northTargetPortThcCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="目的港电子信息服务费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.northTargetPortInfoCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="目的港其他费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.northTargetPortExtCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="总计">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.northCost) }}
            </el-descriptions-item>
          </el-descriptions>
          <el-descriptions style="margin-top: 20px" title="南方成本" :column="6" border>
            <el-descriptions-item label="启运港港杂费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.southStartPortChargeCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="启运港打单费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.southStartPortBillCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="启运港办单费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.southStartPortOrderCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="启运港开票费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.southStartPortInvoiceCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="启运港过磅费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.southStartPortPoundCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="启运港洗箱费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.southStartPortWashCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="启运港修箱费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.southStartPortFixCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="启运港其他费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.southStartPortExtCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="目的港港杂费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.southTargetPortChargeCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="目的港打单费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.southTargetPortBillCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="目的港办单费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.southTargetPortOrderCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="目的港开票费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.southTargetPortInvoiceCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="目的港过磅费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.southTargetPortPoundCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="目的港滞箱费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.southTargetPortDelayCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="目的港洗箱费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.southTargetPortWashCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="目的港修箱费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.southTargetPortFixCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="目的港还柜费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.southTargetPortReturnCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="目的港滞箱费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.southTargetPortDelayCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="目的港thc费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.southTargetPortThcCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="目的港电子信息服务费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.southTargetPortInfoCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="目的港其他费">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.southTargetPortExtCost) }}
            </el-descriptions-item>
            <el-descriptions-item label="总计">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.southCost) }}
            </el-descriptions-item>
          </el-descriptions>
          <el-descriptions style="margin-top: 20px" title="总成本" :column="6" border>
            <el-descriptions-item label="总计">
              {{ parseNum(checkParam(form.feeCost) ? '' : form.feeCost.cost) }}
            </el-descriptions-item>
          </el-descriptions>
        </el-tab-pane>
      </el-tabs>
    </el-dialog>

    <!-- 添加或修改集装箱对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="90vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="140px">
        <el-row :gutter="20">
          <el-col :span="4">
            <el-form-item label="集装箱编号" prop="num">
              <el-input v-model="form.num" placeholder="请输入集装箱编号"/>
            </el-form-item>
          </el-col>
          <el-col :span="4">
            <el-form-item label="集装箱状态" prop="status">
              <el-select v-model="form.status" placeholder="请选择集装箱状态">
                <el-option
                  v-for="dict in dict.type.jiayuhua_package_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="4">
            <el-form-item label="海运" prop="seaTransportId">
              <sea-transport-select v-model="form.seaTransportId" :disable="dialog && !checkParam(form.seaTransportId)"/>
            </el-form-item>
          </el-col>
          <el-col :span="4">
            <el-form-item label="商品" prop="productId">
              <product-select v-model="form.productId"/>
            </el-form-item>
          </el-col>
          <el-col :span="4">
            <el-form-item label="商品数量" prop="productCount">
              <el-input v-model="form.productCount" placeholder="请输入商品数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="4">
            <el-form-item label="商品开票价" prop="productInvoicePrice">
              <el-input v-model="form.productInvoicePrice" placeholder="请输入商品开票价"/>
            </el-form-item>
          </el-col>
          <el-col :span="4">
            <el-form-item label="运输损失" prop="productInvoicePrice">
              <el-input v-model="form.dropCount" placeholder="请输入运输损失"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-tabs>
              <el-tab-pane label="出库信息">
                <el-row :gutter="20">
                  <el-col :span="4">
                    <el-form-item label="出库单" prop="outboundId">
                      <store-outbound-select v-model="form.outboundId" :disable="dialog && !checkParam(form.outboundId)"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="装箱日期" prop="packageDate">
                      <el-date-picker clearable
                                      v-model="form.packageDate"
                                      type="date"
                                      value-format="yyyy-MM-dd"
                                      placeholder="请选择装箱日期">
                      </el-date-picker>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="天气" prop="weather">
                      <el-input v-model="form.weather" placeholder="请输入天气"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="装箱地址" prop="packageAddress">
                      <el-input v-model="form.packageAddress" placeholder="请输入装箱地址"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="装箱负责人" prop="packagePrincipal">
                      <user-select v-model="form.packagePrincipal"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="24">
                    <el-form-item label="装箱备注" prop="packageRemark">
                      <el-input v-model="form.packageRemark" type="textarea" placeholder="请输入内容"/>
                    </el-form-item>
                  </el-col>
                </el-row>
              </el-tab-pane>
              <el-tab-pane label="质检信息">
                <el-row :gutter="20">
                  <el-col :span="4">
                    <el-form-item label="质检日期" prop="inspectDate">
                      <el-date-picker clearable
                                      v-model="form.inspectDate"
                                      type="date"
                                      value-format="yyyy-MM-dd"
                                      placeholder="请选择质检日期">
                      </el-date-picker>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="质检封号" prop="inspectSealNum">
                      <el-input v-model="form.inspectSealNum" placeholder="请输入质检封号"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="集装箱容量" prop="inspectPackageCapacity">
                      <el-input v-model="form.inspectPackageCapacity" placeholder="请输入集装箱容量"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="集装箱重量" prop="inspectPackageWeight">
                      <el-input v-model="form.inspectPackageWeight" placeholder="请输入集装箱重量"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="进港小号" prop="inspectInboundTrumpet">
                      <el-input v-model="form.inspectInboundTrumpet" placeholder="请输入进港小号"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="水分含量">
                      <el-input v-model="form.inspectMoistureContent" placeholder="请输入水分含量"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="霉变与坏死率%" prop="inspectDamageRatio">
                      <el-input v-model="form.inspectDamageRatio" placeholder="请输入霉变与坏死率%"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="其他粮质情况" prop="inspectExtQualityStatus">
                      <el-input v-model="form.inspectExtQualityStatus" placeholder="请输入其他粮质情况"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="粮质分类" prop="inspectQualityType">
                      <el-input v-model="form.inspectQualityType" placeholder="请输入粮质分类"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="产地" prop="inspectOrigin">
                      <el-input v-model="form.inspectOrigin" placeholder="请输入产地"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="是否粘贴" prop="inspectStick">
                      <el-select v-model="form.inspectStick" placeholder="请选择是否粘贴">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_yes_no"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="是否打发泡" prop="inspectFoam">
                      <el-select v-model="form.inspectFoam" placeholder="请选择是否打发泡">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_yes_no"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="是否投药" prop="inspectMedic">
                      <el-select v-model="form.inspectMedic" placeholder="请选择是否投药">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_yes_no"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="呕吐毒素" prop="inspectVomitoxin">
                      <el-input v-model="form.inspectVomitoxin" placeholder="请输入呕吐毒素"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="赤霉毒素" prop="inspectGibberellins">
                      <el-input v-model="form.inspectGibberellins" placeholder="请输入赤霉毒素"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="质检负责人" prop="inspectPrincipal">
                      <user-select v-model="form.inspectPrincipal"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="24">
                    <el-form-item label="质检备注" prop="inspectRemark">
                      <el-input v-model="form.inspectRemark" type="textarea" placeholder="请输入内容"/>
                    </el-form-item>
                  </el-col>
                </el-row>
              </el-tab-pane>
              <el-tab-pane label="启运仓库信息">
                <el-row :gutter="20">
                  <el-col :span="4">
                    <el-form-item label="启运仓库" prop="startStoreId">
                      <store-unit-select v-model="form.startStoreId"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="启运仓陆运" prop="startLandTransportId">
                      <land-transport-select v-model="form.startLandTransportId"
                                             :disable="dialog && !checkParam(form.startLandTransportId)"/>
                    </el-form-item>
                  </el-col>
                </el-row>
              </el-tab-pane>
              <el-tab-pane label="启运港信息/费用">
                <el-row :gutter="20">
                  <el-col :span="4">
                    <el-form-item label="启运港口" prop="startPortId">
                      <port-select v-model="form.startPortId"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="24"/>
                  <el-col :span="4">
                    <el-form-item label="港杂费" prop="startPortChargeFee">
                      <el-input v-model="form.startPortChargeFee" placeholder="请输入启运港港杂费"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="港杂费类型" prop="startPortChargeFeeType">
                      <el-select v-model="form.startPortChargeFeeType" placeholder="请选择启运港港杂费类型">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_package_fee_type"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="港杂费归属" prop="startPortChargeFeeBelongs">
                      <el-select v-model="form.startPortChargeFeeBelongs" placeholder="请选择启运港港杂费归属">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_belong"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="打单费" prop="startPortBillFee">
                      <el-input v-model="form.startPortBillFee" placeholder="请输入启运港打单费"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="打单费类型" prop="startPortBillFeeType">
                      <el-select v-model="form.startPortBillFeeType" placeholder="请选择启运港打单费类型">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_package_fee_type"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="打单费归属" prop="startPortBillFeeBelongs">
                      <el-select v-model="form.startPortBillFeeBelongs" placeholder="请输入启运港打单费归属">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_belong"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="办单费" prop="startPortOrderFee">
                      <el-input v-model="form.startPortOrderFee" placeholder="请输入启运港办单费"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="办单费类型" prop="startPortOrderFeeType">
                      <el-select v-model="form.startPortOrderFeeType" placeholder="请选择启运港办单费类型">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_package_fee_type"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="办单费归属" prop="startPortOrderFeeBelongs">
                      <el-select v-model="form.startPortOrderFeeBelongs" placeholder="请输入启运港办单费归属">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_belong"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="开票费" prop="startPortInvoiceFee">
                      <el-input v-model="form.startPortInvoiceFee" placeholder="请输入启运港开票费"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="开票费类型" prop="startPortInvoiceFeeType">
                      <el-select v-model="form.startPortInvoiceFeeType" placeholder="请选择启运港开票费类型">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_package_fee_type"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="开票费归属" prop="startPortInvoiceFeeBelongs">
                      <el-select v-model="form.startPortInvoiceFeeBelongs" placeholder="请输入启运港开票费归属">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_belong"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="过磅费" prop="startPortPoundFee">
                      <el-input v-model="form.startPortPoundFee" placeholder="请输入启运港过磅费"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="过磅费类型" prop="startPortPoundFeeType">
                      <el-select v-model="form.startPortPoundFeeType" placeholder="请选择启运港过磅费类型">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_package_fee_type"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="过磅费归属" prop="startPortPoundFeeBelongs">
                      <el-select v-model="form.startPortPoundFeeBelongs" placeholder="请输入启运港过磅费归属">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_belong"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="洗箱费" prop="startPortWashFee">
                      <el-input v-model="form.startPortWashFee" placeholder="请输入启运港洗箱费"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="洗箱费类型" prop="startPortWashFeeType">
                      <el-select v-model="form.startPortWashFeeType" placeholder="请选择启运港洗箱费类型">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_package_fee_type"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="洗箱费归属" prop="startPortWashFeeBelongs">
                      <el-select v-model="form.startPortWashFeeBelongs" placeholder="请输入启运港洗箱费归属">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_belong"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="修箱费" prop="startPortFixFee">
                      <el-input v-model="form.startPortFixFee" placeholder="请输入启运港修箱费"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="修箱费类型" prop="startPortFixFeeType">
                      <el-select v-model="form.startPortFixFeeType" placeholder="请选择启运港修箱费类型">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_package_fee_type"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="修箱费归属" prop="startPortFixFeeBelongs">
                      <el-select v-model="form.startPortFixFeeBelongs" placeholder="请输入启运港修箱费归属">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_belong"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="其他费用" prop="startPortExtFee">
                      <el-input v-model="form.startPortExtFee" placeholder="请输入启运港其他费"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="其他费用类型" prop="startPortExtFeeType">
                      <el-select v-model="form.startPortExtFeeType" placeholder="请选择启运港其他费类型">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_package_fee_type"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="其他费用归属" prop="startPortExtFeeBelongs">
                      <el-select v-model="form.startPortExtFeeBelongs" placeholder="请输入启运港其他费归属">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_belong"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                </el-row>
              </el-tab-pane>
              <el-tab-pane label="启运港磅信息">
                <el-row :gutter="20">
                  <el-col :span="4">
                    <el-form-item label="磅重日期" prop="startPortPoundDate">
                      <el-date-picker clearable
                                      v-model="form.startPortPoundDate"
                                      type="date"
                                      value-format="yyyy-MM-dd"
                                      placeholder="请选择启运磅重日期">
                      </el-date-picker>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="磅单编号" prop="startPortPoundNum">
                      <el-input v-model="form.startPortPoundNum" placeholder="请输入启运磅单编号"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="磅重" prop="startPortPoundWeight">
                      <el-input v-model="form.startPortPoundWeight" placeholder="请输入启运磅重"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="港磅负责人" prop="startPortPoundPrincipal">
                      <user-select v-model="form.startPortPoundPrincipal"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="24">
                    <el-form-item label="港磅备注" prop="startPortPoundRemark">
                      <el-input v-model="form.startPortPoundRemark" type="textarea" placeholder="请输入内容"/>
                    </el-form-item>
                  </el-col>
                </el-row>
              </el-tab-pane>
              <el-tab-pane label="目的港信息/费用">
                <el-row :gutter="20">
                  <el-col :span="4">
                    <el-form-item label="目的港口" prop="targetPortId">
                      <port-select v-model="form.targetPortId"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="24"/>
                  <el-col :span="4">
                    <el-form-item label="港杂费" prop="targetPortChargeFee">
                      <el-input v-model="form.targetPortChargeFee" placeholder="请输入目的港港杂费"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="港杂费类型" prop="targetPortChargeFeeType">
                      <el-select v-model="form.targetPortChargeFeeType" placeholder="请选择目的港港杂费类型">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_package_fee_type"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="港杂费归属" prop="targetPortChargeFeeBelongs">
                      <el-select v-model="form.targetPortChargeFeeBelongs" placeholder="请输入目的港港杂费归属">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_belong"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="打单费" prop="targetPortBillFee">
                      <el-input v-model="form.targetPortBillFee" placeholder="请输入目的港打单费"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="打单费类型" prop="targetPortBillFeeType">
                      <el-select v-model="form.targetPortBillFeeType" placeholder="请选择目的港打单费类型">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_package_fee_type"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="打单费归属" prop="targetPortBillFeeBelongs">
                      <el-select v-model="form.targetPortBillFeeBelongs" placeholder="请输入目的港打单费归属">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_belong"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="办单费" prop="targetPortOrderFee">
                      <el-input v-model="form.targetPortOrderFee" placeholder="请输入目的港办单费"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="办单费类型" prop="targetPortOrderFeeType">
                      <el-select v-model="form.targetPortOrderFeeType" placeholder="请选择目的港办单费类型">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_package_fee_type"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="办单费归属" prop="targetPortOrderFeeBelongs">
                      <el-select v-model="form.targetPortOrderFeeBelongs" placeholder="请输入目的港办单费归属">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_belong"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="开票费" prop="targetPortInvoiceFee">
                      <el-input v-model="form.targetPortInvoiceFee" placeholder="请输入目的港开票费"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="开票费类型" prop="targetPortInvoiceFeeType">
                      <el-select v-model="form.targetPortInvoiceFeeType" placeholder="请选择目的港开票费类型">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_package_fee_type"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="开票费归属" prop="targetPortInvoiceFeeBelongs">
                      <el-select v-model="form.targetPortInvoiceFeeBelongs" placeholder="请输入目的港开票费归属">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_belong"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="过磅费" prop="targetPortPoundFee">
                      <el-input v-model="form.targetPortPoundFee" placeholder="请输入目的港过磅费"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="过磅费类型" prop="targetPortPoundFeeType">
                      <el-select v-model="form.targetPortPoundFeeType" placeholder="请选择目的港过磅费类型">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_package_fee_type"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="过磅费归属" prop="targetPortPoundFeeBelongs">
                      <el-select v-model="form.targetPortPoundFeeBelongs" placeholder="请输入目的港过磅费归属">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_belong"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="滞箱费" prop="targetPortDelayFee">
                      <el-input v-model="form.targetPortDelayFee" placeholder="请输入目的港滞箱费"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="滞箱费类型" prop="targetPortDelayFeeType">
                      <el-select v-model="form.targetPortDelayFeeType" placeholder="请选择目的港滞箱费类型">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_package_fee_type"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="滞箱费归属" prop="targetPortDelayFeeBelongs">
                      <el-select v-model="form.targetPortDelayFeeBelongs" placeholder="请输入目的港滞箱费归属">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_belong"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="洗箱费" prop="targetPortWashFee">
                      <el-input v-model="form.targetPortWashFee" placeholder="请输入目的港洗箱费"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="洗箱费类型" prop="targetPortWashFeeType">
                      <el-select v-model="form.targetPortWashFeeType" placeholder="请选择目的港洗箱费类型">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_package_fee_type"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="洗箱费归属" prop="targetPortWashFeeBelongs">
                      <el-select v-model="form.targetPortWashFeeBelongs" placeholder="请输入目的港洗箱费归属">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_belong"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="修箱费" prop="targetPortFixFee">
                      <el-input v-model="form.targetPortFixFee" placeholder="请输入目的港修箱费"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="修箱费类型" prop="targetPortFixFeeType">
                      <el-select v-model="form.targetPortFixFeeType" placeholder="请选择目的港修箱费类型">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_package_fee_type"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="修箱费归属" prop="targetPortFixFeeBelongs">
                      <el-select v-model="form.targetPortFixFeeBelongs" placeholder="请输入目的港修箱费归属">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_belong"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="还柜费" prop="targetPortReturnFee">
                      <el-input v-model="form.targetPortReturnFee" placeholder="请输入目的港还柜费"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="还柜费类型" prop="targetPortReturnFeeType">
                      <el-select v-model="form.targetPortReturnFeeType" placeholder="请选择目的港还柜费类型">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_package_fee_type"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="还柜费归属" prop="targetPortReturnFeeBelongs">
                      <el-select v-model="form.targetPortReturnFeeBelongs" placeholder="请输入目的港还柜费归属">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_belong"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="thc费" prop="targetPortThcFee">
                      <el-input v-model="form.targetPortThcFee" placeholder="请输入目的港thc费"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="thc费类型" prop="targetPortThcFeeType">
                      <el-select v-model="form.targetPortThcFeeType" placeholder="请选择目的港thc费类型">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_package_fee_type"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="thc费归属" prop="targetPortThcFeeBelongs">
                      <el-select v-model="form.targetPortThcFeeBelongs" placeholder="请输入目的港thc费归属">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_belong"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="电子信息服务费" prop="targetPortInfoFee">
                      <el-input v-model="form.targetPortInfoFee" placeholder="请输入目的港电子信息服务费"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="电子信息服务费类型" prop="targetPortInfoFeeType">
                      <el-select v-model="form.targetPortInfoFeeType" placeholder="请选择目的港电子信息服务费类型">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_package_fee_type"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="电子信息服务费归属" prop="targetPortInfoFeeBelongs">
                      <el-select v-model="form.targetPortInfoFeeBelongs" placeholder="请输入目的港电子信息服务费归属">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_belong"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="其他费用" prop="targetPortExtFee">
                      <el-input v-model="form.targetPortExtFee" placeholder="请输入目的港其他费"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="其他费用类型" prop="targetPortExtFeeType">
                      <el-select v-model="form.targetPortExtFeeType" placeholder="请选择目的港其他费类型">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_package_fee_type"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="其他费用归属" prop="targetPortExtFeeBelongs">
                      <el-select v-model="form.targetPortExtFeeBelongs" placeholder="请输入目的港其他费归属">
                        <el-option
                          v-for="dict in dict.type.jiayuhua_belong"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        ></el-option>
                      </el-select>
                    </el-form-item>
                  </el-col>
                </el-row>
              </el-tab-pane>
              <el-tab-pane label="目的港磅信息">
                <el-row :gutter="20">
                  <el-col :span="4">
                    <el-form-item label="磅重日期" prop="targetPortPoundDate">
                      <el-date-picker clearable
                                      v-model="form.targetPortPoundDate"
                                      type="date"
                                      value-format="yyyy-MM-dd"
                                      placeholder="请选择目的磅重日期">
                      </el-date-picker>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="磅单编号" prop="targetPortPoundNum">
                      <el-input v-model="form.targetPortPoundNum" placeholder="请输入目的磅单编号"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="磅重" prop="targetPortPoundWeight">
                      <el-input v-model="form.targetPortPoundWeight" placeholder="请输入目的磅重"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="港磅负责人" prop="targetPortPoundPrincipal">
                      <user-select v-model="form.targetPortPoundPrincipal"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="24">
                    <el-form-item label="港磅备注" prop="targetPortPoundRemark">
                      <el-input v-model="form.targetPortPoundRemark" type="textarea" placeholder="请输入内容"/>
                    </el-form-item>
                  </el-col>
                </el-row>
              </el-tab-pane>
              <el-tab-pane label="卸船信息">
                <el-row :gutter="20">
                  <el-col :span="4">
                    <el-form-item label="卸船日期" prop="unloadDate">
                      <el-date-picker clearable
                                      v-model="form.unloadDate"
                                      type="date"
                                      value-format="yyyy-MM-dd"
                                      placeholder="请选择卸船日期">
                      </el-date-picker>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="免堆期(天)" prop="unloadFreeDays">
                      <el-input v-model="form.unloadFreeDays" placeholder="请输入免堆期(天)"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="卸船负责人" prop="unloadPrincipal">
                      <user-select v-model="form.unloadPrincipal"/>
                    </el-form-item>
                  </el-col>
                </el-row>
              </el-tab-pane>
              <el-tab-pane label="目的仓库信息">
                <el-row :gutter="20">
                  <el-col :span="4">
                    <el-form-item label="目的仓库" prop="targetStoreId">
                      <store-unit-select v-model="form.targetStoreId"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="目的仓陆运" prop="targetLandTransportId">
                      <land-transport-select v-model="form.targetLandTransportId"
                                             :disable="!checkParam(form.targetLandTransportId)"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-form-item label="入库单" prop="storageId">
                      <store-storage-select v-model="form.storageId" :disable="!checkParam(form.storageId)"/>
                    </el-form-item>
                  </el-col>
                  <el-col :span="24">
                    <el-form-item label="备注" prop="remark">
                      <el-input v-model="form.remark" type="textarea" placeholder="请输入内容"/>
                    </el-form-item>
                  </el-col>
                </el-row>
              </el-tab-pane>
            </el-tabs>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <el-dialog title="异常信息" :visible.sync="exceptionDisplay.open" width="60vw" append-to-body>
      <ship-package-exception-table v-model="exceptionDisplay.packageId"/>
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
            <el-table :data="importDisplay.importStorageList">
              <el-table-column label="集装箱编号" align="center" prop="num"/>
              <el-table-column label="集装箱状态" align="center" prop="status"/>
              <el-table-column label="海运" align="center" prop="seaTransport"/>
              <el-table-column label="商品" align="center" prop="product"/>
              <el-table-column label="商品数量" align="center" prop="productCount"/>
              <el-table-column label="商品开票价" align="center" prop="productInvoicePrice"/>
              <el-table-column label="出库单" align="center" prop="outbound"/>
              <el-table-column label="装箱日期" align="center" prop="packageDate"/>
              <el-table-column label="质检日期" align="center" prop="inspectDate"/>
              <el-table-column label="启运仓库" align="center" prop="startStore"/>
              <el-table-column label="启运港启运仓陆运" align="center" prop="startLandTransport"/>
              <el-table-column label="启运港磅重" align="center" prop="startPortPoundWeight"/>
              <el-table-column label="启运港口" align="center" prop="startPort"/>
              <el-table-column label="目的港口" align="center" prop="targetPort"/>
              <el-table-column label="目的港磅重" align="center" prop="targetPortPoundWeight"/>
              <el-table-column label="卸船日期" align="center" prop="unloadDate"/>
              <el-table-column label="目的仓库" align="center" prop="targetStore"/>
              <el-table-column label="目的仓陆运" align="center" prop="targetLandTransport"/>
              <el-table-column label="入库单" align="center" prop="storage"/>
            </el-table>
          </el-col>
        </el-row>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {addPackage, delPackage, getPackage, importInfo, listPackage, updatePackage} from "@/api/transport/package";
import ProductSelect from "@/components/Product/ProductSelect.vue";
import StoreOutboundSelect from "@/components/StoreOutbound/StoreOutboundSelect.vue";
import UserSelect from "@/components/SysUser/UserSelect.vue";
import StoreUnitSelect from "@/components/StoreUnit/StoreUnitSelect.vue";
import PortSelect from "@/components/port/PortSelect.vue";
import StoreStorageSelect from "@/components/StoreStorage/StoreStorageSelect.vue";
import LandTransportSelect from "@/components/LandTransport/LandTransportSelect.vue";
import SeaTransportSelect from "@/components/SeaTransport/SeaTransportSelect.vue";
import {checkParam, parseNum} from "../../utils/ruoyi";
import ShipPackageExceptionTable from "@/components/ShipPackageException/ShipPackageExceptionTable.vue";
import * as XLSX from "xlsx";

export default {
  props: {
    value: {
      type: Number
    },
    dialog: {
      type: Boolean,
      default: false,
    },
    seaTransportId: {
      type: Number
    },
    startLandTransportId: {
      type: Number
    },
    targetLandTransportId: {
      type: Number
    },
    outboundId: {
      type: Number
    },
    storageId: {
      type: Number
    },
  },
  watch: {
    seaTransportId: {
      handler(newValue) {
        this.queryParams.seaTransportId = newValue;
        this.getList();
      }
    },
    startLandTransportId: {
      handler(newValue) {
        this.queryParams.startLandTransportId = newValue;
        this.getList();
      }
    },
    targetLandTransportId: {
      handler(newValue) {
        this.queryParams.targetLandTransportId = newValue;
        this.getList();
      }
    },
    outboundId: {
      handler(newValue) {
        this.queryParams.outboundId = newValue;
        this.getList();
      }
    },
    storageId: {
      handler(newValue) {
        this.queryParams.storageId = newValue;
        this.getList();
      }
    },
  },
  components: {
    ShipPackageExceptionTable,
    SeaTransportSelect,
    LandTransportSelect,
    StoreStorageSelect, PortSelect, StoreUnitSelect, UserSelect, StoreOutboundSelect, ProductSelect
  },
  dicts: ['jiayuhua_belong', 'jiayuhua_package_fee_type', 'jiayuhua_package_status', 'jiayuhua_yes_no'],
  data() {
    return {
      exceptionDisplay: {
        open: false,
        packageId: null,
      },
      importDisplay: {
        open: false,
        importFile: "",
        importStorageList: [],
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
      // 集装箱表格数据
      packageList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 备注时间范围
      daterangePackageDate: [],
      // 备注时间范围
      daterangeInspectDate: [],
      // 备注时间范围
      daterangeUnloadDate: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        parentId: null,
        num: null,
        weather: null,
        status: null,
        seaTransportId: this.seaTransportId,
        productId: null,
        productCount: null,
        productInvoicePrice: null,
        outboundId: this.outboundId,
        packageDate: null,
        packageAddress: null,
        packagePrincipal: null,
        packageRemark: null,
        inspectDate: null,
        inspectSealNum: null,
        inspectPackageCapacity: null,
        inspectPackageWeight: null,
        inspectInboundTrumpet: null,
        inspectMoistureContent: null,
        inspectDamageRatio: null,
        inspectExtQualityStatus: null,
        inspectQualityType: null,
        inspectOrigin: null,
        inspectStick: null,
        inspectFoam: null,
        inspectMedic: null,
        inspectVomitoxin: null,
        inspectGibberellins: null,
        inspectPrincipal: null,
        inspectRemark: null,
        startStoreId: null,
        startLandTransportId: this.startLandTransportId,
        startPortPoundDate: null,
        startPortPoundNum: null,
        startPortPoundWeight: null,
        startPortPoundPrincipal: null,
        startPortPoundRemark: null,
        startPortId: null,
        startPortChargeFee: null,
        startPortChargeFeeType: null,
        startPortChargeFeeBelongs: null,
        startPortBillFee: null,
        startPortBillFeeType: null,
        startPortBillFeeBelongs: null,
        startPortOrderFee: null,
        startPortOrderFeeType: null,
        startPortOrderFeeBelongs: null,
        startPortInvoiceFee: null,
        startPortInvoiceFeeType: null,
        startPortInvoiceFeeBelongs: null,
        startPortPoundFee: null,
        startPortPoundFeeType: null,
        startPortPoundFeeBelongs: null,
        startPortDelayFee: null,
        startPortDelayFeeType: null,
        startPortDelayFeeBelongs: null,
        startPortWashFee: null,
        startPortWashFeeType: null,
        startPortWashFeeBelongs: null,
        startPortFixFee: null,
        startPortFixFeeType: null,
        startPortFixFeeBelongs: null,
        startPortExtFee: null,
        startPortExtFeeType: null,
        startPortExtFeeBelongs: null,
        targetPortId: null,
        targetPortChargeFee: null,
        targetPortChargeFeeType: null,
        targetPortChargeFeeBelongs: null,
        targetPortBillFee: null,
        targetPortBillFeeType: null,
        targetPortBillFeeBelongs: null,
        targetPortOrderFee: null,
        targetPortOrderFeeType: null,
        targetPortOrderFeeBelongs: null,
        targetPortInvoiceFee: null,
        targetPortInvoiceFeeType: null,
        targetPortInvoiceFeeBelongs: null,
        targetPortPoundFee: null,
        targetPortPoundFeeType: null,
        targetPortPoundFeeBelongs: null,
        targetPortDelayFee: null,
        targetPortDelayFeeType: null,
        targetPortDelayFeeBelongs: null,
        targetPortWashFee: null,
        targetPortWashFeeType: null,
        targetPortWashFeeBelongs: null,
        targetPortFixFee: null,
        targetPortFixFeeType: null,
        targetPortFixFeeBelongs: null,
        targetPortReturnFee: null,
        targetPortReturnFeeType: null,
        targetPortReturnFeeBelongs: null,
        targetPortThcFee: null,
        targetPortThcFeeType: null,
        targetPortThcFeeBelongs: null,
        targetPortInfoFee: null,
        targetPortInfoFeeType: null,
        targetPortInfoFeeBelongs: null,
        targetPortExtFee: null,
        targetPortExtFeeType: null,
        targetPortExtFeeBelongs: null,
        targetPortPoundDate: null,
        targetPortPoundNum: null,
        targetPortPoundWeight: null,
        targetPortPoundPrincipal: null,
        targetPortPoundRemark: null,
        unloadDate: null,
        unloadFreeDays: null,
        unloadPrincipal: null,
        targetStoreId: null,
        targetLandTransportId: this.targetLandTransportId,
        storageId: this.storageId,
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
    parseNum,
    checkParam,
    /** 查询集装箱列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.daterangePackageDate && '' !== this.daterangePackageDate) {
        this.queryParams.params["beginPackageDate"] = this.daterangePackageDate[0];
        this.queryParams.params["endPackageDate"] = this.daterangePackageDate[1];
      }
      if (null != this.daterangeInspectDate && '' !== this.daterangeInspectDate) {
        this.queryParams.params["beginInspectDate"] = this.daterangeInspectDate[0];
        this.queryParams.params["endInspectDate"] = this.daterangeInspectDate[1];
      }
      if (null != this.daterangeUnloadDate && '' !== this.daterangeUnloadDate) {
        this.queryParams.params["beginUnloadDate"] = this.daterangeUnloadDate[0];
        this.queryParams.params["endUnloadDate"] = this.daterangeUnloadDate[1];
      }
      listPackage(this.queryParams).then(response => {
        this.packageList = response.rows;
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
        parentId: null,
        num: null,
        weather: null,
        status: null,
        seaTransportId: this.seaTransportId,
        productId: null,
        productCount: null,
        productInvoicePrice: null,
        outboundId: this.outboundId,
        packageDate: null,
        packageAddress: null,
        packagePrincipal: null,
        packageRemark: null,
        inspectDate: null,
        inspectSealNum: null,
        inspectPackageCapacity: null,
        inspectPackageWeight: null,
        inspectInboundTrumpet: null,
        inspectMoistureContent: null,
        inspectDamageRatio: null,
        inspectExtQualityStatus: null,
        inspectQualityType: null,
        inspectOrigin: null,
        inspectStick: null,
        inspectFoam: null,
        inspectMedic: null,
        inspectVomitoxin: null,
        inspectGibberellins: null,
        inspectPrincipal: null,
        inspectRemark: null,
        startStoreId: null,
        startLandTransportId: this.startLandTransportId,
        startPortPoundDate: null,
        startPortPoundNum: null,
        startPortPoundWeight: null,
        startPortPoundPrincipal: null,
        startPortPoundRemark: null,
        startPortId: null,
        startPortChargeFee: null,
        startPortChargeFeeType: null,
        startPortChargeFeeBelongs: null,
        startPortBillFee: null,
        startPortBillFeeType: null,
        startPortBillFeeBelongs: null,
        startPortOrderFee: null,
        startPortOrderFeeType: null,
        startPortOrderFeeBelongs: null,
        startPortInvoiceFee: null,
        startPortInvoiceFeeType: null,
        startPortInvoiceFeeBelongs: null,
        startPortPoundFee: null,
        startPortPoundFeeType: null,
        startPortPoundFeeBelongs: null,
        startPortDelayFee: null,
        startPortDelayFeeType: null,
        startPortDelayFeeBelongs: null,
        startPortWashFee: null,
        startPortWashFeeType: null,
        startPortWashFeeBelongs: null,
        startPortFixFee: null,
        startPortFixFeeType: null,
        startPortFixFeeBelongs: null,
        startPortExtFee: null,
        startPortExtFeeType: null,
        startPortExtFeeBelongs: null,
        targetPortId: null,
        targetPortChargeFee: null,
        targetPortChargeFeeType: null,
        targetPortChargeFeeBelongs: null,
        targetPortBillFee: null,
        targetPortBillFeeType: null,
        targetPortBillFeeBelongs: null,
        targetPortOrderFee: null,
        targetPortOrderFeeType: null,
        targetPortOrderFeeBelongs: null,
        targetPortInvoiceFee: null,
        targetPortInvoiceFeeType: null,
        targetPortInvoiceFeeBelongs: null,
        targetPortPoundFee: null,
        targetPortPoundFeeType: null,
        targetPortPoundFeeBelongs: null,
        targetPortDelayFee: null,
        targetPortDelayFeeType: null,
        targetPortDelayFeeBelongs: null,
        targetPortWashFee: null,
        targetPortWashFeeType: null,
        targetPortWashFeeBelongs: null,
        targetPortFixFee: null,
        targetPortFixFeeType: null,
        targetPortFixFeeBelongs: null,
        targetPortReturnFee: null,
        targetPortReturnFeeType: null,
        targetPortReturnFeeBelongs: null,
        targetPortThcFee: null,
        targetPortThcFeeType: null,
        targetPortThcFeeBelongs: null,
        targetPortInfoFee: null,
        targetPortInfoFeeType: null,
        targetPortInfoFeeBelongs: null,
        targetPortExtFee: null,
        targetPortExtFeeType: null,
        targetPortExtFeeBelongs: null,
        targetPortPoundDate: null,
        targetPortPoundNum: null,
        targetPortPoundWeight: null,
        targetPortPoundPrincipal: null,
        targetPortPoundRemark: null,
        unloadDate: null,
        unloadFreeDays: null,
        unloadPrincipal: null,
        targetStoreId: null,
        targetLandTransportId: this.targetLandTransportId,
        storageId: this.storageId,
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
      this.daterangePackageDate = [];
      this.daterangeInspectDate = [];
      this.daterangeUnloadDate = [];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加集装箱";
    },
    /** 行点击按钮操作 */
    handleInfoDisplay(row) {
      this.reset();
      const id = row.id || this.ids
      getPackage(id).then(response => {
        this.form = response.data;
        this.infoDisplay.open = true;
      });
    },
    /** 异常按钮操作 */
    handleException(row) {
      this.exceptionDisplay.open = true;
      this.exceptionDisplay.packageId = row.id;
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.open = true;
      this.title = "修改集装箱";
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updatePackage(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
              getPackage(this.form.id).then(response => {
                this.form = response.data;
              });
            });
          } else {
            addPackage(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除集装箱编号为"' + ids + '"的数据项？').then(function () {
        return delPackage(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
        this.infoDisplay.open = false;
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('transport/package/export', {
        ...this.queryParams
      }, `package_${new Date().getTime()}.xlsx`)
    },
    handleImport() {
      this.importDisplay.open = true;
    },
    analysisImport(file) {
      console.log(file)
      let fileReader = new FileReader();
      fileReader.onload = ev => {
        let data = ev.target.result;
        let workbook = XLSX.read(data, {
          type: "binary"
        });
        let datas = XLSX.utils.sheet_to_json(workbook.Sheets[workbook.SheetNames[0]]);
        console.log(datas);
        while (this.importDisplay.importStorageList.length > 0) {
          this.importDisplay.importStorageList.shift();
        }
        datas.forEach(item => {
          this.importDisplay.importStorageList.push({
            num: item["集装箱编号"],
            status: item["集装箱状态"],
            seaTransport: item["海运"],
            product: item["商品"],
            productCount: item["商品数量"],
            productInvoicePrice: item["商品开票价"],
            dropCount: item["运输损失"],
            outbound: item["出库单"],
            packageDate: item["装箱日期"],
            weather: item["天气"],
            packageAddress: item["装箱地址"],
            packagePrincipal: item["装箱负责人"],
            inspectDate: item["质检日期"],
            inspectSealNum: item["质检封号"],
            inspectPackageCapacity: item["集装箱容量"],
            inspectPackageWeight: item["集装箱重量"],
            inspectInboundTrumpet: item["进港小号"],
            inspectMoistureContent: item["水分含量"],
            inspectDamageRatio: item["霉变与坏死率%"],
            inspectExtQualityStatus: item["其他粮质情况"],
            inspectQualityType: item["粮质分类"],
            inspectOrigin: item["产地"],
            inspectStick: item["是否粘贴"],
            inspectFoam: item["是否打发泡"],
            inspectMedic: item["是否投药"],
            inspectVomitoxin: item["呕吐毒素"],
            inspectGibberellins: item["赤霉毒素"],
            inspectPrincipal: item["质检负责人"],
            startStore: item["启运仓库"],
            startLandTransport: item["启运港启运仓陆运"],
            startPortPoundDate: item["启运港磅重日期"],
            startPortPoundNum: item["启运港磅单编号"],
            startPortPoundWeight: item["启运港磅重"],
            startPortPoundPrincipal: item["启运港港磅负责人"],
            startPort: item["启运港口"],
            startPortChargeFee: item["启运港港杂费"],
            startPortChargeFeeType: item["启运港港杂费类型"],
            startPortChargeFeeBelongs: item["启运港港杂费归属"],
            startPortBillFee: item["启运港打单费"],
            startPortBillFeeType: item["启运港打单费类型"],
            startPortBillFeeBelongs: item["启运港打单费归属"],
            startPortOrderFee: item["启运港办单费"],
            startPortOrderFeeType: item["启运港办单费类型"],
            startPortOrderFeeBelongs: item["启运港办单费归属"],
            startPortInvoiceFee: item["启运港开票费"],
            startPortInvoiceFeeType: item["启运港开票费类型"],
            startPortInvoiceFeeBelongs: item["启运港开票费归属"],
            startPortPoundFee: item["启运港过磅费"],
            startPortPoundFeeType: item["启运港过磅费类型"],
            startPortPoundFeeBelongs: item["启运港过磅费归属"],
            startPortWashFee: item["启运港洗箱费"],
            startPortWashFeeType: item["启运港洗箱费类型"],
            startPortWashFeeBelongs: item["启运港洗箱费归属"],
            startPortFixFee: item["启运港修箱费"],
            startPortFixFeeType: item["启运港修箱费类型"],
            startPortFixFeeBelongs: item["启运港修箱费归属"],
            startPortExtFee: item["启运港其他费用"],
            startPortExtFeeType: item["启运港其他费用类型"],
            startPortExtFeeBelongs: item["启运港其他费用归属"],
            targetPort: item["目的港口"],
            targetPortChargeFee: item["目的港港杂费"],
            targetPortChargeFeeType: item["目的港港杂费类型"],
            targetPortChargeFeeBelongs: item["目的港港杂费归属"],
            targetPortBillFee: item["目的港打单费"],
            targetPortBillFeeType: item["目的港打单费类型"],
            targetPortBillFeeBelongs: item["目的港打单费归属"],
            targetPortOrderFee: item["目的港办单费"],
            targetPortOrderFeeType: item["目的港办单费类型"],
            targetPortOrderFeeBelongs: item["目的港办单费归属"],
            targetPortInvoiceFee: item["目的港开票费"],
            targetPortInvoiceFeeType: item["目的港开票费类型"],
            targetPortInvoiceFeeBelongs: item["目的港开票费归属"],
            targetPortPoundFee: item["目的港过磅费"],
            targetPortPoundFeeType: item["目的港过磅费类型"],
            targetPortPoundFeeBelongs: item["目的港过磅费归属"],
            targetPortDelayFee: item["目的港滞箱费"],
            targetPortDelayFeeType: item["目的港滞箱费类型"],
            targetPortDelayFeeBelongs: item["目的港滞箱费归属"],
            targetPortWashFee: item["目的港洗箱费"],
            targetPortWashFeeType: item["目的港洗箱费类型"],
            targetPortWashFeeBelongs: item["目的港洗箱费归属"],
            targetPortFixFee: item["目的港修箱费"],
            targetPortFixFeeType: item["目的港修箱费类型"],
            targetPortFixFeeBelongs: item["目的港修箱费归属"],
            targetPortReturnFee: item["目的港还柜费"],
            targetPortReturnFeeType: item["目的港还柜费类型"],
            targetPortReturnFeeBelongs: item["目的港还柜费归属"],
            targetPortThcFee: item["目的港thc费"],
            targetPortThcFeeType: item["目的港thc费类型"],
            targetPortThcFeeBelongs: item["目的港thc费归属"],
            targetPortInfoFee: item["目的港电子信息服务费"],
            targetPortInfoFeeType: item["目的港电子信息服务费类型"],
            targetPortInfoFeeBelongs: item["目的港电子信息服务费归属"],
            targetPortExtFee: item["目的港其他费用"],
            targetPortExtFeeType: item["目的港其他费用类型"],
            targetPortExtFeeBelongs: item["目的港其他费用归属"],
            targetPortPoundDate: item["目的港磅重日期"],
            targetPortPoundNum: item["目的港磅单编号"],
            targetPortPoundWeight: item["目的港磅重"],
            targetPortPoundPrincipal: item["目的港港磅负责人"],
            unloadDate: item["卸船日期"],
            unloadFreeDays: item["免堆期(天)"],
            unloadPrincipal: item["卸船负责人"],
            targetStore: item["目的仓库"],
            targetLandTransport: item["目的仓陆运"],
            storage: item["入库单"],
          })
        })
      }
      fileReader.readAsBinaryString(file)
      this.importDisplay.importFile = file.name
    },
    handleImportToService(){
      importInfo(this.importDisplay.importStorageList).then(res => {
        this.$modal.msgSuccess("导入成功");
        this.importDisplay.open=false;
        this.getList();
      })
    },
    downloadTemplate() {
      this.download('basic/template/download/container', {}, `集装箱导入模版.xlsx`)
    }
  }
};
</script>
