<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="运单号" prop="num">
        <el-input
          v-model="queryParams.num"
          placeholder="请输入运单号"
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
      <el-form-item label="销售订单id" prop="salesOrderId">
        <el-input
          v-model="queryParams.salesOrderId"
          placeholder="请输入销售订单id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="订车日期" prop="orderDate">
        <el-date-picker clearable
          v-model="queryParams.orderDate"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择订车日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="车队id" prop="fleetId">
        <el-input
          v-model="queryParams.fleetId"
          placeholder="请输入车队id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="集装箱id" prop="containerId">
        <el-input
          v-model="queryParams.containerId"
          placeholder="请输入集装箱id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="负责人id" prop="principal">
        <el-input
          v-model="queryParams.principal"
          placeholder="请输入负责人id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="启运点类型" prop="startType">
        <el-select v-model="queryParams.startType" placeholder="请选择启运点类型" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_transport_panel_destination_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="启运港口id" prop="startPortId">
        <el-input
          v-model="queryParams.startPortId"
          placeholder="请输入启运港口id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="启运仓库id" prop="startStoreId">
        <el-input
          v-model="queryParams.startStoreId"
          placeholder="请输入启运仓库id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="目的地类型" prop="targetType">
        <el-select v-model="queryParams.targetType" placeholder="请选择目的地类型" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_transport_panel_destination_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="目的港口id" prop="targetPortId">
        <el-input
          v-model="queryParams.targetPortId"
          placeholder="请输入目的港口id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="目的仓库id" prop="targetStoreId">
        <el-input
          v-model="queryParams.targetStoreId"
          placeholder="请输入目的仓库id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="所在区域" prop="area">
        <el-input
          v-model="queryParams.area"
          placeholder="请输入所在区域"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="运输状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择运输状态" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_land_transport_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="运费" prop="freightFee">
        <el-input
          v-model="queryParams.freightFee"
          placeholder="请输入运费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="运费类型" prop="freightFeeType">
        <el-select v-model="queryParams.freightFeeType" placeholder="请选择运费类型" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_package_fee_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="火车皮费" prop="trainLeather">
        <el-input
          v-model="queryParams.trainLeather"
          placeholder="请输入火车皮费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="装货费用" prop="packageFee">
        <el-input
          v-model="queryParams.packageFee"
          placeholder="请输入装货费用"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="卸货费用" prop="unloadFee">
        <el-input
          v-model="queryParams.unloadFee"
          placeholder="请输入卸货费用"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="其他费用" prop="extFee">
        <el-input
          v-model="queryParams.extFee"
          placeholder="请输入其他费用"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="启运港港杂费" prop="startPortChargeFee">
        <el-input
          v-model="queryParams.startPortChargeFee"
          placeholder="请输入启运港港杂费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="启运港港杂费类型" prop="startPortChargeFeeType">
        <el-select v-model="queryParams.startPortChargeFeeType" placeholder="请选择启运港港杂费类型" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_package_fee_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="启运港港杂费归属" prop="startPortChargeFeeBelongs">
        <el-select v-model="queryParams.startPortChargeFeeBelongs" placeholder="请选择启运港港杂费归属" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_belong"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="启运港打单费" prop="startPortBillFee">
        <el-input
          v-model="queryParams.startPortBillFee"
          placeholder="请输入启运港打单费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="启运港打单费类型" prop="startPortBillFeeType">
        <el-select v-model="queryParams.startPortBillFeeType" placeholder="请选择启运港打单费类型" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_package_fee_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="启运港打单费归属" prop="startPortBillFeeBelongs">
        <el-select v-model="queryParams.startPortBillFeeBelongs" placeholder="请选择启运港打单费归属" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_belong"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="启运港办单费" prop="startPortOrderFee">
        <el-input
          v-model="queryParams.startPortOrderFee"
          placeholder="请输入启运港办单费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="启运港办单费类型" prop="startPortOrderFeeType">
        <el-select v-model="queryParams.startPortOrderFeeType" placeholder="请选择启运港办单费类型" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_package_fee_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="启运港办单费归属" prop="startPortOrderFeeBelongs">
        <el-select v-model="queryParams.startPortOrderFeeBelongs" placeholder="请选择启运港办单费归属" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_belong"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="启运港开票费" prop="startPortInvoiceFee">
        <el-input
          v-model="queryParams.startPortInvoiceFee"
          placeholder="请输入启运港开票费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="启运港开票费类型" prop="startPortInvoiceFeeType">
        <el-select v-model="queryParams.startPortInvoiceFeeType" placeholder="请选择启运港开票费类型" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_package_fee_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="启运港开票费归属" prop="startPortInvoiceFeeBelongs">
        <el-select v-model="queryParams.startPortInvoiceFeeBelongs" placeholder="请选择启运港开票费归属" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_belong"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="启运港过磅费" prop="startPortPoundFee">
        <el-input
          v-model="queryParams.startPortPoundFee"
          placeholder="请输入启运港过磅费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="启运港过磅费类型" prop="startPortPoundFeeType">
        <el-select v-model="queryParams.startPortPoundFeeType" placeholder="请选择启运港过磅费类型" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_package_fee_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="启运港过磅费归属" prop="startPortPoundFeeBelongs">
        <el-select v-model="queryParams.startPortPoundFeeBelongs" placeholder="请选择启运港过磅费归属" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_belong"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="启运港滞箱费" prop="startPortDelayFee">
        <el-input
          v-model="queryParams.startPortDelayFee"
          placeholder="请输入启运港滞箱费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="启运港滞箱费类型" prop="startPortDelayFeeType">
        <el-select v-model="queryParams.startPortDelayFeeType" placeholder="请选择启运港滞箱费类型" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_package_fee_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="启运港滞箱费归属" prop="startPortDelayFeeBelongs">
        <el-select v-model="queryParams.startPortDelayFeeBelongs" placeholder="请选择启运港滞箱费归属" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_belong"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="启运港洗箱费" prop="startPortWashFee">
        <el-input
          v-model="queryParams.startPortWashFee"
          placeholder="请输入启运港洗箱费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="启运港洗箱费类型" prop="startPortWashFeeType">
        <el-select v-model="queryParams.startPortWashFeeType" placeholder="请选择启运港洗箱费类型" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_package_fee_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="启运港洗箱费归属" prop="startPortWashFeeBelongs">
        <el-select v-model="queryParams.startPortWashFeeBelongs" placeholder="请选择启运港洗箱费归属" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_belong"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="启运港修箱费" prop="startPortFixFee">
        <el-input
          v-model="queryParams.startPortFixFee"
          placeholder="请输入启运港修箱费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="启运港修箱费类型" prop="startPortFixFeeType">
        <el-select v-model="queryParams.startPortFixFeeType" placeholder="请选择启运港修箱费类型" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_package_fee_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="启运港修箱费归属" prop="startPortFixFeeBelongs">
        <el-select v-model="queryParams.startPortFixFeeBelongs" placeholder="请选择启运港修箱费归属" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_belong"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="启运港其他费" prop="startPortExtFee">
        <el-input
          v-model="queryParams.startPortExtFee"
          placeholder="请输入启运港其他费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="启运港其他费类型" prop="startPortExtFeeType">
        <el-select v-model="queryParams.startPortExtFeeType" placeholder="请选择启运港其他费类型" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_package_fee_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="启运港其他费归属" prop="startPortExtFeeBelongs">
        <el-select v-model="queryParams.startPortExtFeeBelongs" placeholder="请选择启运港其他费归属" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_belong"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="目的港港杂费" prop="targetPortChargeFee">
        <el-input
          v-model="queryParams.targetPortChargeFee"
          placeholder="请输入目的港港杂费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="目的港港杂费类型" prop="targetPortChargeFeeType">
        <el-select v-model="queryParams.targetPortChargeFeeType" placeholder="请选择目的港港杂费类型" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_package_fee_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="目的港港杂费归属" prop="targetPortChargeFeeBelongs">
        <el-select v-model="queryParams.targetPortChargeFeeBelongs" placeholder="请选择目的港港杂费归属" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_belong"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="目的港打单费" prop="targetPortBillFee">
        <el-input
          v-model="queryParams.targetPortBillFee"
          placeholder="请输入目的港打单费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="目的港打单费类型" prop="targetPortBillFeeType">
        <el-select v-model="queryParams.targetPortBillFeeType" placeholder="请选择目的港打单费类型" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_package_fee_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="目的港打单费归属" prop="targetPortBillFeeBelongs">
        <el-select v-model="queryParams.targetPortBillFeeBelongs" placeholder="请选择目的港打单费归属" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_belong"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="目的港办单费" prop="targetPortOrderFee">
        <el-input
          v-model="queryParams.targetPortOrderFee"
          placeholder="请输入目的港办单费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="目的港办单费类型" prop="targetPortOrderFeeType">
        <el-select v-model="queryParams.targetPortOrderFeeType" placeholder="请选择目的港办单费类型" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_package_fee_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="目的港办单费归属" prop="targetPortOrderFeeBelongs">
        <el-select v-model="queryParams.targetPortOrderFeeBelongs" placeholder="请选择目的港办单费归属" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_belong"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="目的港开票费" prop="targetPortInvoiceFee">
        <el-input
          v-model="queryParams.targetPortInvoiceFee"
          placeholder="请输入目的港开票费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="目的港开票费类型" prop="targetPortInvoiceFeeType">
        <el-select v-model="queryParams.targetPortInvoiceFeeType" placeholder="请选择目的港开票费类型" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_package_fee_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="目的港开票费归属" prop="targetPortInvoiceFeeBelongs">
        <el-select v-model="queryParams.targetPortInvoiceFeeBelongs" placeholder="请选择目的港开票费归属" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_belong"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="目的港过磅费" prop="targetPortPoundFee">
        <el-input
          v-model="queryParams.targetPortPoundFee"
          placeholder="请输入目的港过磅费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="目的港过磅费类型" prop="targetPortPoundFeeType">
        <el-select v-model="queryParams.targetPortPoundFeeType" placeholder="请选择目的港过磅费类型" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_package_fee_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="目的港过磅费归属" prop="targetPortPoundFeeBelongs">
        <el-select v-model="queryParams.targetPortPoundFeeBelongs" placeholder="请选择目的港过磅费归属" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_belong"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="目的港滞箱费" prop="targetPortDelayFee">
        <el-input
          v-model="queryParams.targetPortDelayFee"
          placeholder="请输入目的港滞箱费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="目的港滞箱费类型" prop="targetPortDelayFeeType">
        <el-select v-model="queryParams.targetPortDelayFeeType" placeholder="请选择目的港滞箱费类型" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_package_fee_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="目的港滞箱费归属" prop="targetPortDelayFeeBelongs">
        <el-select v-model="queryParams.targetPortDelayFeeBelongs" placeholder="请选择目的港滞箱费归属" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_belong"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="目的港洗箱费" prop="targetPortWashFee">
        <el-input
          v-model="queryParams.targetPortWashFee"
          placeholder="请输入目的港洗箱费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="目的港洗箱费类型" prop="targetPortWashFeeType">
        <el-select v-model="queryParams.targetPortWashFeeType" placeholder="请选择目的港洗箱费类型" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_package_fee_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="目的港洗箱费归属" prop="targetPortWashFeeBelongs">
        <el-select v-model="queryParams.targetPortWashFeeBelongs" placeholder="请选择目的港洗箱费归属" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_belong"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="目的港修箱费" prop="targetPortFixFee">
        <el-input
          v-model="queryParams.targetPortFixFee"
          placeholder="请输入目的港修箱费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="目的港修箱费类型" prop="targetPortFixFeeType">
        <el-select v-model="queryParams.targetPortFixFeeType" placeholder="请选择目的港修箱费类型" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_package_fee_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="目的港修箱费归属" prop="targetPortFixFeeBelongs">
        <el-select v-model="queryParams.targetPortFixFeeBelongs" placeholder="请选择目的港修箱费归属" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_belong"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="目的港还柜费" prop="targetPortReturnFee">
        <el-input
          v-model="queryParams.targetPortReturnFee"
          placeholder="请输入目的港还柜费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="目的港还柜费类型" prop="targetPortReturnFeeType">
        <el-select v-model="queryParams.targetPortReturnFeeType" placeholder="请选择目的港还柜费类型" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_package_fee_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="目的港还柜费归属" prop="targetPortReturnFeeBelongs">
        <el-select v-model="queryParams.targetPortReturnFeeBelongs" placeholder="请选择目的港还柜费归属" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_belong"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="目的港thc费" prop="targetPortThcFee">
        <el-input
          v-model="queryParams.targetPortThcFee"
          placeholder="请输入目的港thc费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="目的港thc费类型" prop="targetPortThcFeeType">
        <el-select v-model="queryParams.targetPortThcFeeType" placeholder="请选择目的港thc费类型" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_package_fee_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="目的港thc费归属" prop="targetPortThcFeeBelongs">
        <el-select v-model="queryParams.targetPortThcFeeBelongs" placeholder="请选择目的港thc费归属" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_belong"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="目的港电子信息服务费" prop="targetPortInfoFee">
        <el-input
          v-model="queryParams.targetPortInfoFee"
          placeholder="请输入目的港电子信息服务费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="目的港电子信息服务费类型" prop="targetPortInfoFeeType">
        <el-select v-model="queryParams.targetPortInfoFeeType" placeholder="请选择目的港电子信息服务费类型" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_package_fee_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="目的港电子信息服务费归属" prop="targetPortInfoFeeBelongs">
        <el-select v-model="queryParams.targetPortInfoFeeBelongs" placeholder="请选择目的港电子信息服务费归属" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_belong"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="目的港其他费" prop="targetPortExtFee">
        <el-input
          v-model="queryParams.targetPortExtFee"
          placeholder="请输入目的港其他费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="目的港其他费类型" prop="targetPortExtFeeType">
        <el-select v-model="queryParams.targetPortExtFeeType" placeholder="请选择目的港其他费类型" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_package_fee_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="目的港其他费归属" prop="targetPortExtFeeBelongs">
        <el-select v-model="queryParams.targetPortExtFeeBelongs" placeholder="请选择目的港其他费归属" clearable>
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
          v-hasPermi="['transport:land_transport:add']"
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
          v-hasPermi="['transport:land_transport:edit']"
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
          v-hasPermi="['transport:land_transport:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['transport:land_transport:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="land_transportList" @row-click="handleInfoDisplay" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="主键id" align="center" prop="id" />
      <el-table-column label="运单号" align="center" prop="num" />
      <el-table-column label="采购单id" align="center" prop="purchaseOrderId" />
      <el-table-column label="销售订单id" align="center" prop="salesOrderId" />
      <el-table-column label="订车日期" align="center" prop="orderDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.orderDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="车队id" align="center" prop="fleetId" />
      <el-table-column label="集装箱id" align="center" prop="containerId" />
      <el-table-column label="负责人id" align="center" prop="principal" />
      <el-table-column label="启运点类型" align="center" prop="startType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_transport_panel_destination_type" :value="scope.row.startType"/>
        </template>
      </el-table-column>
      <el-table-column label="启运港口id" align="center" prop="startPortId" />
      <el-table-column label="启运仓库id" align="center" prop="startStoreId" />
      <el-table-column label="目的地类型" align="center" prop="targetType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_transport_panel_destination_type" :value="scope.row.targetType"/>
        </template>
      </el-table-column>
      <el-table-column label="目的港口id" align="center" prop="targetPortId" />
      <el-table-column label="目的仓库id" align="center" prop="targetStoreId" />
      <el-table-column label="所在区域" align="center" prop="area" />
      <el-table-column label="运输状态" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_land_transport_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="运费" align="center" prop="freightFee" />
      <el-table-column label="运费类型" align="center" prop="freightFeeType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_package_fee_type" :value="scope.row.freightFeeType"/>
        </template>
      </el-table-column>
      <el-table-column label="火车皮费" align="center" prop="trainLeather" />
      <el-table-column label="装货费用" align="center" prop="packageFee" />
      <el-table-column label="卸货费用" align="center" prop="unloadFee" />
      <el-table-column label="其他费用" align="center" prop="extFee" />
      <el-table-column label="启运港港杂费" align="center" prop="startPortChargeFee" />
      <el-table-column label="启运港港杂费类型" align="center" prop="startPortChargeFeeType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_package_fee_type" :value="scope.row.startPortChargeFeeType"/>
        </template>
      </el-table-column>
      <el-table-column label="启运港港杂费归属" align="center" prop="startPortChargeFeeBelongs">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_belong" :value="scope.row.startPortChargeFeeBelongs"/>
        </template>
      </el-table-column>
      <el-table-column label="启运港打单费" align="center" prop="startPortBillFee" />
      <el-table-column label="启运港打单费类型" align="center" prop="startPortBillFeeType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_package_fee_type" :value="scope.row.startPortBillFeeType"/>
        </template>
      </el-table-column>
      <el-table-column label="启运港打单费归属" align="center" prop="startPortBillFeeBelongs">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_belong" :value="scope.row.startPortBillFeeBelongs"/>
        </template>
      </el-table-column>
      <el-table-column label="启运港办单费" align="center" prop="startPortOrderFee" />
      <el-table-column label="启运港办单费类型" align="center" prop="startPortOrderFeeType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_package_fee_type" :value="scope.row.startPortOrderFeeType"/>
        </template>
      </el-table-column>
      <el-table-column label="启运港办单费归属" align="center" prop="startPortOrderFeeBelongs">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_belong" :value="scope.row.startPortOrderFeeBelongs"/>
        </template>
      </el-table-column>
      <el-table-column label="启运港开票费" align="center" prop="startPortInvoiceFee" />
      <el-table-column label="启运港开票费类型" align="center" prop="startPortInvoiceFeeType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_package_fee_type" :value="scope.row.startPortInvoiceFeeType"/>
        </template>
      </el-table-column>
      <el-table-column label="启运港开票费归属" align="center" prop="startPortInvoiceFeeBelongs">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_belong" :value="scope.row.startPortInvoiceFeeBelongs"/>
        </template>
      </el-table-column>
      <el-table-column label="启运港过磅费" align="center" prop="startPortPoundFee" />
      <el-table-column label="启运港过磅费类型" align="center" prop="startPortPoundFeeType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_package_fee_type" :value="scope.row.startPortPoundFeeType"/>
        </template>
      </el-table-column>
      <el-table-column label="启运港过磅费归属" align="center" prop="startPortPoundFeeBelongs">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_belong" :value="scope.row.startPortPoundFeeBelongs"/>
        </template>
      </el-table-column>
      <el-table-column label="启运港滞箱费" align="center" prop="startPortDelayFee" />
      <el-table-column label="启运港滞箱费类型" align="center" prop="startPortDelayFeeType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_package_fee_type" :value="scope.row.startPortDelayFeeType"/>
        </template>
      </el-table-column>
      <el-table-column label="启运港滞箱费归属" align="center" prop="startPortDelayFeeBelongs">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_belong" :value="scope.row.startPortDelayFeeBelongs"/>
        </template>
      </el-table-column>
      <el-table-column label="启运港洗箱费" align="center" prop="startPortWashFee" />
      <el-table-column label="启运港洗箱费类型" align="center" prop="startPortWashFeeType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_package_fee_type" :value="scope.row.startPortWashFeeType"/>
        </template>
      </el-table-column>
      <el-table-column label="启运港洗箱费归属" align="center" prop="startPortWashFeeBelongs">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_belong" :value="scope.row.startPortWashFeeBelongs"/>
        </template>
      </el-table-column>
      <el-table-column label="启运港修箱费" align="center" prop="startPortFixFee" />
      <el-table-column label="启运港修箱费类型" align="center" prop="startPortFixFeeType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_package_fee_type" :value="scope.row.startPortFixFeeType"/>
        </template>
      </el-table-column>
      <el-table-column label="启运港修箱费归属" align="center" prop="startPortFixFeeBelongs">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_belong" :value="scope.row.startPortFixFeeBelongs"/>
        </template>
      </el-table-column>
      <el-table-column label="启运港其他费" align="center" prop="startPortExtFee" />
      <el-table-column label="启运港其他费类型" align="center" prop="startPortExtFeeType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_package_fee_type" :value="scope.row.startPortExtFeeType"/>
        </template>
      </el-table-column>
      <el-table-column label="启运港其他费归属" align="center" prop="startPortExtFeeBelongs">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_belong" :value="scope.row.startPortExtFeeBelongs"/>
        </template>
      </el-table-column>
      <el-table-column label="目的港港杂费" align="center" prop="targetPortChargeFee" />
      <el-table-column label="目的港港杂费类型" align="center" prop="targetPortChargeFeeType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_package_fee_type" :value="scope.row.targetPortChargeFeeType"/>
        </template>
      </el-table-column>
      <el-table-column label="目的港港杂费归属" align="center" prop="targetPortChargeFeeBelongs">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_belong" :value="scope.row.targetPortChargeFeeBelongs"/>
        </template>
      </el-table-column>
      <el-table-column label="目的港打单费" align="center" prop="targetPortBillFee" />
      <el-table-column label="目的港打单费类型" align="center" prop="targetPortBillFeeType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_package_fee_type" :value="scope.row.targetPortBillFeeType"/>
        </template>
      </el-table-column>
      <el-table-column label="目的港打单费归属" align="center" prop="targetPortBillFeeBelongs">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_belong" :value="scope.row.targetPortBillFeeBelongs"/>
        </template>
      </el-table-column>
      <el-table-column label="目的港办单费" align="center" prop="targetPortOrderFee" />
      <el-table-column label="目的港办单费类型" align="center" prop="targetPortOrderFeeType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_package_fee_type" :value="scope.row.targetPortOrderFeeType"/>
        </template>
      </el-table-column>
      <el-table-column label="目的港办单费归属" align="center" prop="targetPortOrderFeeBelongs">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_belong" :value="scope.row.targetPortOrderFeeBelongs"/>
        </template>
      </el-table-column>
      <el-table-column label="目的港开票费" align="center" prop="targetPortInvoiceFee" />
      <el-table-column label="目的港开票费类型" align="center" prop="targetPortInvoiceFeeType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_package_fee_type" :value="scope.row.targetPortInvoiceFeeType"/>
        </template>
      </el-table-column>
      <el-table-column label="目的港开票费归属" align="center" prop="targetPortInvoiceFeeBelongs">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_belong" :value="scope.row.targetPortInvoiceFeeBelongs"/>
        </template>
      </el-table-column>
      <el-table-column label="目的港过磅费" align="center" prop="targetPortPoundFee" />
      <el-table-column label="目的港过磅费类型" align="center" prop="targetPortPoundFeeType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_package_fee_type" :value="scope.row.targetPortPoundFeeType"/>
        </template>
      </el-table-column>
      <el-table-column label="目的港过磅费归属" align="center" prop="targetPortPoundFeeBelongs">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_belong" :value="scope.row.targetPortPoundFeeBelongs"/>
        </template>
      </el-table-column>
      <el-table-column label="目的港滞箱费" align="center" prop="targetPortDelayFee" />
      <el-table-column label="目的港滞箱费类型" align="center" prop="targetPortDelayFeeType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_package_fee_type" :value="scope.row.targetPortDelayFeeType"/>
        </template>
      </el-table-column>
      <el-table-column label="目的港滞箱费归属" align="center" prop="targetPortDelayFeeBelongs">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_belong" :value="scope.row.targetPortDelayFeeBelongs"/>
        </template>
      </el-table-column>
      <el-table-column label="目的港洗箱费" align="center" prop="targetPortWashFee" />
      <el-table-column label="目的港洗箱费类型" align="center" prop="targetPortWashFeeType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_package_fee_type" :value="scope.row.targetPortWashFeeType"/>
        </template>
      </el-table-column>
      <el-table-column label="目的港洗箱费归属" align="center" prop="targetPortWashFeeBelongs">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_belong" :value="scope.row.targetPortWashFeeBelongs"/>
        </template>
      </el-table-column>
      <el-table-column label="目的港修箱费" align="center" prop="targetPortFixFee" />
      <el-table-column label="目的港修箱费类型" align="center" prop="targetPortFixFeeType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_package_fee_type" :value="scope.row.targetPortFixFeeType"/>
        </template>
      </el-table-column>
      <el-table-column label="目的港修箱费归属" align="center" prop="targetPortFixFeeBelongs">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_belong" :value="scope.row.targetPortFixFeeBelongs"/>
        </template>
      </el-table-column>
      <el-table-column label="目的港还柜费" align="center" prop="targetPortReturnFee" />
      <el-table-column label="目的港还柜费类型" align="center" prop="targetPortReturnFeeType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_package_fee_type" :value="scope.row.targetPortReturnFeeType"/>
        </template>
      </el-table-column>
      <el-table-column label="目的港还柜费归属" align="center" prop="targetPortReturnFeeBelongs">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_belong" :value="scope.row.targetPortReturnFeeBelongs"/>
        </template>
      </el-table-column>
      <el-table-column label="目的港thc费" align="center" prop="targetPortThcFee" />
      <el-table-column label="目的港thc费类型" align="center" prop="targetPortThcFeeType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_package_fee_type" :value="scope.row.targetPortThcFeeType"/>
        </template>
      </el-table-column>
      <el-table-column label="目的港thc费归属" align="center" prop="targetPortThcFeeBelongs">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_belong" :value="scope.row.targetPortThcFeeBelongs"/>
        </template>
      </el-table-column>
      <el-table-column label="目的港电子信息服务费" align="center" prop="targetPortInfoFee" />
      <el-table-column label="目的港电子信息服务费类型" align="center" prop="targetPortInfoFeeType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_package_fee_type" :value="scope.row.targetPortInfoFeeType"/>
        </template>
      </el-table-column>
      <el-table-column label="目的港电子信息服务费归属" align="center" prop="targetPortInfoFeeBelongs">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_belong" :value="scope.row.targetPortInfoFeeBelongs"/>
        </template>
      </el-table-column>
      <el-table-column label="目的港其他费" align="center" prop="targetPortExtFee" />
      <el-table-column label="目的港其他费类型" align="center" prop="targetPortExtFeeType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_package_fee_type" :value="scope.row.targetPortExtFeeType"/>
        </template>
      </el-table-column>
      <el-table-column label="目的港其他费归属" align="center" prop="targetPortExtFeeBelongs">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_belong" :value="scope.row.targetPortExtFeeBelongs"/>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark" />
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />


    <!-- 陆运信息对话框 -->
    <el-dialog :visible.sync="infoDisplay.open" width="60vw"
               append-to-body>
      <el-descriptions style="margin-top: 20px" title="陆运信息" :column="4"  border>
        <template slot="extra">
          <el-button type="primary" size="small" @click="handleUpdate(form)">修改</el-button>
          <el-button type="primary" size="small" @click="handleDelete(form)">删除</el-button>
        </template>
                      <el-descriptions-item label="运单号">
                        {{form.num}}
                      </el-descriptions-item>
                      <el-descriptions-item label="采购单id">
                        {{form.purchaseOrderId}}
                      </el-descriptions-item>
                      <el-descriptions-item label="销售订单id">
                        {{form.salesOrderId}}
                      </el-descriptions-item>
                        <el-descriptions-item label="订车日期">
                          {{parseTime(form.orderDate, '{y}-{m}-{d}')}}
                        </el-descriptions-item>
                      <el-descriptions-item label="车队id">
                        {{form.fleetId}}
                      </el-descriptions-item>
                      <el-descriptions-item label="集装箱id">
                        {{form.containerId}}
                      </el-descriptions-item>
                      <el-descriptions-item label="负责人id">
                        {{form.principal}}
                      </el-descriptions-item>
                        <el-descriptions-item label="启运点类型">
                          {{form.startType}}
                        </el-descriptions-item>
                      <el-descriptions-item label="启运港口id">
                        {{form.startPortId}}
                      </el-descriptions-item>
                      <el-descriptions-item label="启运仓库id">
                        {{form.startStoreId}}
                      </el-descriptions-item>
                        <el-descriptions-item label="目的地类型">
                          {{form.targetType}}
                        </el-descriptions-item>
                      <el-descriptions-item label="目的港口id">
                        {{form.targetPortId}}
                      </el-descriptions-item>
                      <el-descriptions-item label="目的仓库id">
                        {{form.targetStoreId}}
                      </el-descriptions-item>
                      <el-descriptions-item label="所在区域">
                        {{form.area}}
                      </el-descriptions-item>
                        <el-descriptions-item label="运输状态">
                          {{form.status}}
                        </el-descriptions-item>
                      <el-descriptions-item label="运费">
                        {{form.freightFee}}
                      </el-descriptions-item>
                        <el-descriptions-item label="运费类型">
                          {{form.freightFeeType}}
                        </el-descriptions-item>
                      <el-descriptions-item label="火车皮费">
                        {{form.trainLeather}}
                      </el-descriptions-item>
                      <el-descriptions-item label="装货费用">
                        {{form.packageFee}}
                      </el-descriptions-item>
                      <el-descriptions-item label="卸货费用">
                        {{form.unloadFee}}
                      </el-descriptions-item>
                      <el-descriptions-item label="其他费用">
                        {{form.extFee}}
                      </el-descriptions-item>
                      <el-descriptions-item label="启运港港杂费">
                        {{form.startPortChargeFee}}
                      </el-descriptions-item>
                        <el-descriptions-item label="启运港港杂费类型">
                          {{form.startPortChargeFeeType}}
                        </el-descriptions-item>
                        <el-descriptions-item label="启运港港杂费归属">
                          {{form.startPortChargeFeeBelongs}}
                        </el-descriptions-item>
                      <el-descriptions-item label="启运港打单费">
                        {{form.startPortBillFee}}
                      </el-descriptions-item>
                        <el-descriptions-item label="启运港打单费类型">
                          {{form.startPortBillFeeType}}
                        </el-descriptions-item>
                        <el-descriptions-item label="启运港打单费归属">
                          {{form.startPortBillFeeBelongs}}
                        </el-descriptions-item>
                      <el-descriptions-item label="启运港办单费">
                        {{form.startPortOrderFee}}
                      </el-descriptions-item>
                        <el-descriptions-item label="启运港办单费类型">
                          {{form.startPortOrderFeeType}}
                        </el-descriptions-item>
                        <el-descriptions-item label="启运港办单费归属">
                          {{form.startPortOrderFeeBelongs}}
                        </el-descriptions-item>
                      <el-descriptions-item label="启运港开票费">
                        {{form.startPortInvoiceFee}}
                      </el-descriptions-item>
                        <el-descriptions-item label="启运港开票费类型">
                          {{form.startPortInvoiceFeeType}}
                        </el-descriptions-item>
                        <el-descriptions-item label="启运港开票费归属">
                          {{form.startPortInvoiceFeeBelongs}}
                        </el-descriptions-item>
                      <el-descriptions-item label="启运港过磅费">
                        {{form.startPortPoundFee}}
                      </el-descriptions-item>
                        <el-descriptions-item label="启运港过磅费类型">
                          {{form.startPortPoundFeeType}}
                        </el-descriptions-item>
                        <el-descriptions-item label="启运港过磅费归属">
                          {{form.startPortPoundFeeBelongs}}
                        </el-descriptions-item>
                      <el-descriptions-item label="启运港滞箱费">
                        {{form.startPortDelayFee}}
                      </el-descriptions-item>
                        <el-descriptions-item label="启运港滞箱费类型">
                          {{form.startPortDelayFeeType}}
                        </el-descriptions-item>
                        <el-descriptions-item label="启运港滞箱费归属">
                          {{form.startPortDelayFeeBelongs}}
                        </el-descriptions-item>
                      <el-descriptions-item label="启运港洗箱费">
                        {{form.startPortWashFee}}
                      </el-descriptions-item>
                        <el-descriptions-item label="启运港洗箱费类型">
                          {{form.startPortWashFeeType}}
                        </el-descriptions-item>
                        <el-descriptions-item label="启运港洗箱费归属">
                          {{form.startPortWashFeeBelongs}}
                        </el-descriptions-item>
                      <el-descriptions-item label="启运港修箱费">
                        {{form.startPortFixFee}}
                      </el-descriptions-item>
                        <el-descriptions-item label="启运港修箱费类型">
                          {{form.startPortFixFeeType}}
                        </el-descriptions-item>
                        <el-descriptions-item label="启运港修箱费归属">
                          {{form.startPortFixFeeBelongs}}
                        </el-descriptions-item>
                      <el-descriptions-item label="启运港其他费">
                        {{form.startPortExtFee}}
                      </el-descriptions-item>
                        <el-descriptions-item label="启运港其他费类型">
                          {{form.startPortExtFeeType}}
                        </el-descriptions-item>
                        <el-descriptions-item label="启运港其他费归属">
                          {{form.startPortExtFeeBelongs}}
                        </el-descriptions-item>
                      <el-descriptions-item label="目的港港杂费">
                        {{form.targetPortChargeFee}}
                      </el-descriptions-item>
                        <el-descriptions-item label="目的港港杂费类型">
                          {{form.targetPortChargeFeeType}}
                        </el-descriptions-item>
                        <el-descriptions-item label="目的港港杂费归属">
                          {{form.targetPortChargeFeeBelongs}}
                        </el-descriptions-item>
                      <el-descriptions-item label="目的港打单费">
                        {{form.targetPortBillFee}}
                      </el-descriptions-item>
                        <el-descriptions-item label="目的港打单费类型">
                          {{form.targetPortBillFeeType}}
                        </el-descriptions-item>
                        <el-descriptions-item label="目的港打单费归属">
                          {{form.targetPortBillFeeBelongs}}
                        </el-descriptions-item>
                      <el-descriptions-item label="目的港办单费">
                        {{form.targetPortOrderFee}}
                      </el-descriptions-item>
                        <el-descriptions-item label="目的港办单费类型">
                          {{form.targetPortOrderFeeType}}
                        </el-descriptions-item>
                        <el-descriptions-item label="目的港办单费归属">
                          {{form.targetPortOrderFeeBelongs}}
                        </el-descriptions-item>
                      <el-descriptions-item label="目的港开票费">
                        {{form.targetPortInvoiceFee}}
                      </el-descriptions-item>
                        <el-descriptions-item label="目的港开票费类型">
                          {{form.targetPortInvoiceFeeType}}
                        </el-descriptions-item>
                        <el-descriptions-item label="目的港开票费归属">
                          {{form.targetPortInvoiceFeeBelongs}}
                        </el-descriptions-item>
                      <el-descriptions-item label="目的港过磅费">
                        {{form.targetPortPoundFee}}
                      </el-descriptions-item>
                        <el-descriptions-item label="目的港过磅费类型">
                          {{form.targetPortPoundFeeType}}
                        </el-descriptions-item>
                        <el-descriptions-item label="目的港过磅费归属">
                          {{form.targetPortPoundFeeBelongs}}
                        </el-descriptions-item>
                      <el-descriptions-item label="目的港滞箱费">
                        {{form.targetPortDelayFee}}
                      </el-descriptions-item>
                        <el-descriptions-item label="目的港滞箱费类型">
                          {{form.targetPortDelayFeeType}}
                        </el-descriptions-item>
                        <el-descriptions-item label="目的港滞箱费归属">
                          {{form.targetPortDelayFeeBelongs}}
                        </el-descriptions-item>
                      <el-descriptions-item label="目的港洗箱费">
                        {{form.targetPortWashFee}}
                      </el-descriptions-item>
                        <el-descriptions-item label="目的港洗箱费类型">
                          {{form.targetPortWashFeeType}}
                        </el-descriptions-item>
                        <el-descriptions-item label="目的港洗箱费归属">
                          {{form.targetPortWashFeeBelongs}}
                        </el-descriptions-item>
                      <el-descriptions-item label="目的港修箱费">
                        {{form.targetPortFixFee}}
                      </el-descriptions-item>
                        <el-descriptions-item label="目的港修箱费类型">
                          {{form.targetPortFixFeeType}}
                        </el-descriptions-item>
                        <el-descriptions-item label="目的港修箱费归属">
                          {{form.targetPortFixFeeBelongs}}
                        </el-descriptions-item>
                      <el-descriptions-item label="目的港还柜费">
                        {{form.targetPortReturnFee}}
                      </el-descriptions-item>
                        <el-descriptions-item label="目的港还柜费类型">
                          {{form.targetPortReturnFeeType}}
                        </el-descriptions-item>
                        <el-descriptions-item label="目的港还柜费归属">
                          {{form.targetPortReturnFeeBelongs}}
                        </el-descriptions-item>
                      <el-descriptions-item label="目的港thc费">
                        {{form.targetPortThcFee}}
                      </el-descriptions-item>
                        <el-descriptions-item label="目的港thc费类型">
                          {{form.targetPortThcFeeType}}
                        </el-descriptions-item>
                        <el-descriptions-item label="目的港thc费归属">
                          {{form.targetPortThcFeeBelongs}}
                        </el-descriptions-item>
                      <el-descriptions-item label="目的港电子信息服务费">
                        {{form.targetPortInfoFee}}
                      </el-descriptions-item>
                        <el-descriptions-item label="目的港电子信息服务费类型">
                          {{form.targetPortInfoFeeType}}
                        </el-descriptions-item>
                        <el-descriptions-item label="目的港电子信息服务费归属">
                          {{form.targetPortInfoFeeBelongs}}
                        </el-descriptions-item>
                      <el-descriptions-item label="目的港其他费">
                        {{form.targetPortExtFee}}
                      </el-descriptions-item>
                        <el-descriptions-item label="目的港其他费类型">
                          {{form.targetPortExtFeeType}}
                        </el-descriptions-item>
                        <el-descriptions-item label="目的港其他费归属">
                          {{form.targetPortExtFeeBelongs}}
                        </el-descriptions-item>
                      <el-descriptions-item label="备注">
                        {{form.remark}}
                      </el-descriptions-item>
      </el-descriptions>
    </el-dialog>

    <!-- 添加或修改陆运对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="60vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
         <el-col :span="6">
           <el-form-item label="运单号" prop="num">
             <el-input v-model="form.num" placeholder="请输入运单号" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="采购单id" prop="purchaseOrderId">
             <el-input v-model="form.purchaseOrderId" placeholder="请输入采购单id" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="销售订单id" prop="salesOrderId">
             <el-input v-model="form.salesOrderId" placeholder="请输入销售订单id" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="订车日期" prop="orderDate">
             <el-date-picker clearable
                             v-model="form.orderDate"
                             type="date"
                             value-format="yyyy-MM-dd"
                             placeholder="请选择订车日期">
             </el-date-picker>
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="车队id" prop="fleetId">
             <el-input v-model="form.fleetId" placeholder="请输入车队id" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="集装箱id" prop="containerId">
             <el-input v-model="form.containerId" placeholder="请输入集装箱id" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="负责人id" prop="principal">
             <el-input v-model="form.principal" placeholder="请输入负责人id" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="启运点类型" prop="startType">
             <el-select v-model="form.startType" placeholder="请选择启运点类型">
               <el-option
                   v-for="dict in dict.type.jiayuhua_transport_panel_destination_type"
                   :key="dict.value"
                   :label="dict.label"
                   :value="dict.value"
               ></el-option>
             </el-select>
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="启运港口id" prop="startPortId">
             <el-input v-model="form.startPortId" placeholder="请输入启运港口id" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="启运仓库id" prop="startStoreId">
             <el-input v-model="form.startStoreId" placeholder="请输入启运仓库id" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="目的地类型" prop="targetType">
             <el-select v-model="form.targetType" placeholder="请选择目的地类型">
               <el-option
                   v-for="dict in dict.type.jiayuhua_transport_panel_destination_type"
                   :key="dict.value"
                   :label="dict.label"
                   :value="dict.value"
               ></el-option>
             </el-select>
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="目的港口id" prop="targetPortId">
             <el-input v-model="form.targetPortId" placeholder="请输入目的港口id" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="目的仓库id" prop="targetStoreId">
             <el-input v-model="form.targetStoreId" placeholder="请输入目的仓库id" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="所在区域" prop="area">
             <el-input v-model="form.area" placeholder="请输入所在区域" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="运输状态" prop="status">
             <el-select v-model="form.status" placeholder="请选择运输状态">
               <el-option
                   v-for="dict in dict.type.jiayuhua_land_transport_status"
                   :key="dict.value"
                   :label="dict.label"
                   :value="dict.value"
               ></el-option>
             </el-select>
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="运费" prop="freightFee">
             <el-input v-model="form.freightFee" placeholder="请输入运费" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="运费类型" prop="freightFeeType">
             <el-select v-model="form.freightFeeType" placeholder="请选择运费类型">
               <el-option
                   v-for="dict in dict.type.jiayuhua_package_fee_type"
                   :key="dict.value"
                   :label="dict.label"
                   :value="dict.value"
               ></el-option>
             </el-select>
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="火车皮费" prop="trainLeather">
             <el-input v-model="form.trainLeather" placeholder="请输入火车皮费" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="装货费用" prop="packageFee">
             <el-input v-model="form.packageFee" placeholder="请输入装货费用" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="卸货费用" prop="unloadFee">
             <el-input v-model="form.unloadFee" placeholder="请输入卸货费用" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="其他费用" prop="extFee">
             <el-input v-model="form.extFee" placeholder="请输入其他费用" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="启运港港杂费" prop="startPortChargeFee">
             <el-input v-model="form.startPortChargeFee" placeholder="请输入启运港港杂费" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="启运港港杂费类型" prop="startPortChargeFeeType">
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
         <el-col :span="6">
           <el-form-item label="启运港港杂费归属" prop="startPortChargeFeeBelongs">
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
         <el-col :span="6">
           <el-form-item label="启运港打单费" prop="startPortBillFee">
             <el-input v-model="form.startPortBillFee" placeholder="请输入启运港打单费" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="启运港打单费类型" prop="startPortBillFeeType">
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
         <el-col :span="6">
           <el-form-item label="启运港打单费归属" prop="startPortBillFeeBelongs">
             <el-select v-model="form.startPortBillFeeBelongs" placeholder="请选择启运港打单费归属">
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
           <el-form-item label="启运港办单费" prop="startPortOrderFee">
             <el-input v-model="form.startPortOrderFee" placeholder="请输入启运港办单费" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="启运港办单费类型" prop="startPortOrderFeeType">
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
         <el-col :span="6">
           <el-form-item label="启运港办单费归属" prop="startPortOrderFeeBelongs">
             <el-select v-model="form.startPortOrderFeeBelongs" placeholder="请选择启运港办单费归属">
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
           <el-form-item label="启运港开票费" prop="startPortInvoiceFee">
             <el-input v-model="form.startPortInvoiceFee" placeholder="请输入启运港开票费" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="启运港开票费类型" prop="startPortInvoiceFeeType">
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
         <el-col :span="6">
           <el-form-item label="启运港开票费归属" prop="startPortInvoiceFeeBelongs">
             <el-select v-model="form.startPortInvoiceFeeBelongs" placeholder="请选择启运港开票费归属">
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
           <el-form-item label="启运港过磅费" prop="startPortPoundFee">
             <el-input v-model="form.startPortPoundFee" placeholder="请输入启运港过磅费" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="启运港过磅费类型" prop="startPortPoundFeeType">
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
         <el-col :span="6">
           <el-form-item label="启运港过磅费归属" prop="startPortPoundFeeBelongs">
             <el-select v-model="form.startPortPoundFeeBelongs" placeholder="请选择启运港过磅费归属">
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
           <el-form-item label="启运港滞箱费" prop="startPortDelayFee">
             <el-input v-model="form.startPortDelayFee" placeholder="请输入启运港滞箱费" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="启运港滞箱费类型" prop="startPortDelayFeeType">
             <el-select v-model="form.startPortDelayFeeType" placeholder="请选择启运港滞箱费类型">
               <el-option
                   v-for="dict in dict.type.jiayuhua_package_fee_type"
                   :key="dict.value"
                   :label="dict.label"
                   :value="dict.value"
               ></el-option>
             </el-select>
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="启运港滞箱费归属" prop="startPortDelayFeeBelongs">
             <el-select v-model="form.startPortDelayFeeBelongs" placeholder="请选择启运港滞箱费归属">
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
           <el-form-item label="启运港洗箱费" prop="startPortWashFee">
             <el-input v-model="form.startPortWashFee" placeholder="请输入启运港洗箱费" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="启运港洗箱费类型" prop="startPortWashFeeType">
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
         <el-col :span="6">
           <el-form-item label="启运港洗箱费归属" prop="startPortWashFeeBelongs">
             <el-select v-model="form.startPortWashFeeBelongs" placeholder="请选择启运港洗箱费归属">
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
           <el-form-item label="启运港修箱费" prop="startPortFixFee">
             <el-input v-model="form.startPortFixFee" placeholder="请输入启运港修箱费" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="启运港修箱费类型" prop="startPortFixFeeType">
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
         <el-col :span="6">
           <el-form-item label="启运港修箱费归属" prop="startPortFixFeeBelongs">
             <el-select v-model="form.startPortFixFeeBelongs" placeholder="请选择启运港修箱费归属">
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
           <el-form-item label="启运港其他费" prop="startPortExtFee">
             <el-input v-model="form.startPortExtFee" placeholder="请输入启运港其他费" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="启运港其他费类型" prop="startPortExtFeeType">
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
         <el-col :span="6">
           <el-form-item label="启运港其他费归属" prop="startPortExtFeeBelongs">
             <el-select v-model="form.startPortExtFeeBelongs" placeholder="请选择启运港其他费归属">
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
           <el-form-item label="目的港港杂费" prop="targetPortChargeFee">
             <el-input v-model="form.targetPortChargeFee" placeholder="请输入目的港港杂费" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="目的港港杂费类型" prop="targetPortChargeFeeType">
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
         <el-col :span="6">
           <el-form-item label="目的港港杂费归属" prop="targetPortChargeFeeBelongs">
             <el-select v-model="form.targetPortChargeFeeBelongs" placeholder="请选择目的港港杂费归属">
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
           <el-form-item label="目的港打单费" prop="targetPortBillFee">
             <el-input v-model="form.targetPortBillFee" placeholder="请输入目的港打单费" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="目的港打单费类型" prop="targetPortBillFeeType">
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
         <el-col :span="6">
           <el-form-item label="目的港打单费归属" prop="targetPortBillFeeBelongs">
             <el-select v-model="form.targetPortBillFeeBelongs" placeholder="请选择目的港打单费归属">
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
           <el-form-item label="目的港办单费" prop="targetPortOrderFee">
             <el-input v-model="form.targetPortOrderFee" placeholder="请输入目的港办单费" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="目的港办单费类型" prop="targetPortOrderFeeType">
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
         <el-col :span="6">
           <el-form-item label="目的港办单费归属" prop="targetPortOrderFeeBelongs">
             <el-select v-model="form.targetPortOrderFeeBelongs" placeholder="请选择目的港办单费归属">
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
           <el-form-item label="目的港开票费" prop="targetPortInvoiceFee">
             <el-input v-model="form.targetPortInvoiceFee" placeholder="请输入目的港开票费" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="目的港开票费类型" prop="targetPortInvoiceFeeType">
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
         <el-col :span="6">
           <el-form-item label="目的港开票费归属" prop="targetPortInvoiceFeeBelongs">
             <el-select v-model="form.targetPortInvoiceFeeBelongs" placeholder="请选择目的港开票费归属">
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
           <el-form-item label="目的港过磅费" prop="targetPortPoundFee">
             <el-input v-model="form.targetPortPoundFee" placeholder="请输入目的港过磅费" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="目的港过磅费类型" prop="targetPortPoundFeeType">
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
         <el-col :span="6">
           <el-form-item label="目的港过磅费归属" prop="targetPortPoundFeeBelongs">
             <el-select v-model="form.targetPortPoundFeeBelongs" placeholder="请选择目的港过磅费归属">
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
           <el-form-item label="目的港滞箱费" prop="targetPortDelayFee">
             <el-input v-model="form.targetPortDelayFee" placeholder="请输入目的港滞箱费" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="目的港滞箱费类型" prop="targetPortDelayFeeType">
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
         <el-col :span="6">
           <el-form-item label="目的港滞箱费归属" prop="targetPortDelayFeeBelongs">
             <el-select v-model="form.targetPortDelayFeeBelongs" placeholder="请选择目的港滞箱费归属">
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
           <el-form-item label="目的港洗箱费" prop="targetPortWashFee">
             <el-input v-model="form.targetPortWashFee" placeholder="请输入目的港洗箱费" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="目的港洗箱费类型" prop="targetPortWashFeeType">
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
         <el-col :span="6">
           <el-form-item label="目的港洗箱费归属" prop="targetPortWashFeeBelongs">
             <el-select v-model="form.targetPortWashFeeBelongs" placeholder="请选择目的港洗箱费归属">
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
           <el-form-item label="目的港修箱费" prop="targetPortFixFee">
             <el-input v-model="form.targetPortFixFee" placeholder="请输入目的港修箱费" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="目的港修箱费类型" prop="targetPortFixFeeType">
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
         <el-col :span="6">
           <el-form-item label="目的港修箱费归属" prop="targetPortFixFeeBelongs">
             <el-select v-model="form.targetPortFixFeeBelongs" placeholder="请选择目的港修箱费归属">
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
           <el-form-item label="目的港还柜费" prop="targetPortReturnFee">
             <el-input v-model="form.targetPortReturnFee" placeholder="请输入目的港还柜费" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="目的港还柜费类型" prop="targetPortReturnFeeType">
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
         <el-col :span="6">
           <el-form-item label="目的港还柜费归属" prop="targetPortReturnFeeBelongs">
             <el-select v-model="form.targetPortReturnFeeBelongs" placeholder="请选择目的港还柜费归属">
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
           <el-form-item label="目的港thc费" prop="targetPortThcFee">
             <el-input v-model="form.targetPortThcFee" placeholder="请输入目的港thc费" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="目的港thc费类型" prop="targetPortThcFeeType">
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
         <el-col :span="6">
           <el-form-item label="目的港thc费归属" prop="targetPortThcFeeBelongs">
             <el-select v-model="form.targetPortThcFeeBelongs" placeholder="请选择目的港thc费归属">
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
           <el-form-item label="目的港电子信息服务费" prop="targetPortInfoFee">
             <el-input v-model="form.targetPortInfoFee" placeholder="请输入目的港电子信息服务费" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="目的港电子信息服务费类型" prop="targetPortInfoFeeType">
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
         <el-col :span="6">
           <el-form-item label="目的港电子信息服务费归属" prop="targetPortInfoFeeBelongs">
             <el-select v-model="form.targetPortInfoFeeBelongs" placeholder="请选择目的港电子信息服务费归属">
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
           <el-form-item label="目的港其他费" prop="targetPortExtFee">
             <el-input v-model="form.targetPortExtFee" placeholder="请输入目的港其他费" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="目的港其他费类型" prop="targetPortExtFeeType">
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
         <el-col :span="6">
           <el-form-item label="目的港其他费归属" prop="targetPortExtFeeBelongs">
             <el-select v-model="form.targetPortExtFeeBelongs" placeholder="请选择目的港其他费归属">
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
import { listLand_transport, getLand_transport, delLand_transport, addLand_transport, updateLand_transport } from "@/api/transport/land_transport";

export default {
  name: "Land_transport",
  dicts: ['jiayuhua_belong', 'jiayuhua_package_fee_type', 'jiayuhua_transport_panel_destination_type', 'jiayuhua_land_transport_status'],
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
      // 陆运表格数据
      land_transportList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        num: null,
        purchaseOrderId: null,
        salesOrderId: null,
        orderDate: null,
        fleetId: null,
        containerId: null,
        principal: null,
        startType: null,
        startPortId: null,
        startStoreId: null,
        targetType: null,
        targetPortId: null,
        targetStoreId: null,
        area: null,
        status: null,
        freightFee: null,
        freightFeeType: null,
        trainLeather: null,
        packageFee: null,
        unloadFee: null,
        extFee: null,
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
    /** 查询陆运列表 */
    getList() {
      this.loading = true;
      listLand_transport(this.queryParams).then(response => {
        this.land_transportList = response.rows;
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
        purchaseOrderId: null,
        salesOrderId: null,
        orderDate: null,
        fleetId: null,
        containerId: null,
        principal: null,
        startType: null,
        startPortId: null,
        startStoreId: null,
        targetType: null,
        targetPortId: null,
        targetStoreId: null,
        area: null,
        status: null,
        freightFee: null,
        freightFeeType: null,
        trainLeather: null,
        packageFee: null,
        unloadFee: null,
        extFee: null,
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
    /** 行点击按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加陆运";
    },
    /** 修改按钮操作 */
    handleInfoDisplay(row) {
      this.reset();
      const id = row.id || this.ids
      getLand_transport(id).then(response => {
        this.form = response.data;
        this.infoDisplay.open = true;
      });
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.open = true;
      this.title = "修改陆运";
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateLand_transport(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
              getLand_transport(this.form.id).then(response => {
                this.form = response.data;
              });
            });
          } else {
            addLand_transport(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除陆运编号为"' + ids + '"的数据项？').then(function() {
        return delLand_transport(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
        this.infoDisplay.open = false;
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('transport/land_transport/export', {
        ...this.queryParams
      }, `land_transport_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
