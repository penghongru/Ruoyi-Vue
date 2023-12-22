<template>
  <div class="app-container">
    <el-descriptions :column="6" border>
      <el-descriptions-item label="集装箱编号">
        {{ data.num }}
      </el-descriptions-item>
      <el-descriptions-item label="集装箱状态">
        {{ data.status }}
      </el-descriptions-item>
      <el-descriptions-item label="海运">
        {{ checkParam(data.seaTransportInfo) ? '' : data.seaTransportInfo.voyage }}
      </el-descriptions-item>
      <el-descriptions-item label="商品">
        {{ checkParam(data.productInfo) ? '' : data.productInfo.name }}
      </el-descriptions-item>
      <el-descriptions-item label="商品数量">
        {{ data.productCount }}
      </el-descriptions-item>
      <el-descriptions-item label="商品开票价">
        {{ data.productInvoicePrice }}
      </el-descriptions-item>
      <el-descriptions-item label="运输损失">
        {{data.dropCount}}
      </el-descriptions-item>
    </el-descriptions>
    <el-tabs style="margin-top: 20px">
      <el-tab-pane label="出库信息">
        <el-descriptions :column="6" border>
          <el-descriptions-item label="出库单">
            {{ checkParam(data.outboundInfo) ? '' : data.outboundInfo.num }}
          </el-descriptions-item>
          <el-descriptions-item label="装箱日期">
            {{ parseTime(data.packageDate, '{y}-{m}-{d}') }}
          </el-descriptions-item>
          <el-descriptions-item label="天气">
            {{ data.weather }}
          </el-descriptions-item>
          <el-descriptions-item label="装箱地址">
            {{ data.packageAddress }}
          </el-descriptions-item>
          <el-descriptions-item label="装箱负责人">
            {{ checkParam(data.packagePrincipalInfo) ? '' : data.packagePrincipalInfo.userName }}
          </el-descriptions-item>
          <el-descriptions-item label="装箱备注">
            {{ data.packageRemark }}
          </el-descriptions-item>
        </el-descriptions>
      </el-tab-pane>
      <el-tab-pane label="质检信息">
        <el-descriptions :column="6" border>
          <el-descriptions-item label="质检日期">
            {{ parseTime(data.inspectDate, '{y}-{m}-{d}') }}
          </el-descriptions-item>
          <el-descriptions-item label="质检封号">
            {{ data.inspectSealNum }}
          </el-descriptions-item>
          <el-descriptions-item label="集装箱容量">
            {{ data.inspectPackageCapacity }}
          </el-descriptions-item>
          <el-descriptions-item label="集装箱重量">
            {{ data.inspectPackageWeight }}
          </el-descriptions-item>
          <el-descriptions-item label="进港小号">
            {{ data.inspectInboundTrumpet }}
          </el-descriptions-item>
          <el-descriptions-item label="水分含量">
            {{ data.inspectMoistureContent }}
          </el-descriptions-item>
          <el-descriptions-item label="霉变与坏死率%">
            {{ data.inspectDamageRatio }}
          </el-descriptions-item>
          <el-descriptions-item label="其他粮质情况">
            {{ data.inspectExtQualityStatus }}
          </el-descriptions-item>
          <el-descriptions-item label="粮质分类">
            {{ data.inspectQualityType }}
          </el-descriptions-item>
          <el-descriptions-item label="产地">
            {{ data.inspectOrigin }}
          </el-descriptions-item>
          <el-descriptions-item label="是否粘贴">
            {{ data.inspectStick }}
          </el-descriptions-item>
          <el-descriptions-item label="是否打发泡">
            {{ data.inspectFoam }}
          </el-descriptions-item>
          <el-descriptions-item label="是否投药">
            {{ data.inspectMedic }}
          </el-descriptions-item>
          <el-descriptions-item label="呕吐毒素">
            {{ data.inspectVomitoxin }}
          </el-descriptions-item>
          <el-descriptions-item label="赤霉毒素">
            {{ data.inspectGibberellins }}
          </el-descriptions-item>
          <el-descriptions-item label="质检负责人">
            {{ checkParam(data.inspectPrincipalInfo) ? '' : data.inspectPrincipalInfo.userName }}
          </el-descriptions-item>
          <el-descriptions-item label="质检备注">
            {{ data.inspectRemark }}
          </el-descriptions-item>
        </el-descriptions>
      </el-tab-pane>
      <el-tab-pane label="启运仓库信息">
        <el-descriptions :column="6" border>
          <el-descriptions-item label="启运仓库">
            {{ checkParam(data.startStoreInfo) ? '' : data.startStoreInfo.name }}
          </el-descriptions-item>
          <el-descriptions-item label="启运仓陆运">
            {{ checkParam(data.startLandTransportInfo) ? '' : data.startLandTransportInfo.num }}
          </el-descriptions-item>
        </el-descriptions>
      </el-tab-pane>
      <el-tab-pane label="启运港磅信息">
        <el-descriptions :column="6" border>
          <el-descriptions-item label="磅重日期">
            {{ parseTime(data.startPortPoundDate, '{y}-{m}-{d}') }}
          </el-descriptions-item>
          <el-descriptions-item label="磅单编号">
            {{ data.startPortPoundNum }}
          </el-descriptions-item>
          <el-descriptions-item label="磅重">
            {{ data.startPortPoundWeight }}
          </el-descriptions-item>
          <el-descriptions-item label="港磅负责人">
            {{ checkParam(data.startPortPoundPrincipalInfo) ? '' : data.startPortPoundPrincipalInfo.userName }}
          </el-descriptions-item>
          <el-descriptions-item label="港磅备注">
            {{ data.startPortPoundRemark }}
          </el-descriptions-item>
        </el-descriptions>
      </el-tab-pane>
      <el-tab-pane label="启运港信息/费用">
        <el-descriptions :column="6" border>
          <el-descriptions-item label="启运港口">
            {{ checkParam(data.startPortInfo) ? '' : data.startPortInfo.name }}
          </el-descriptions-item>
          <el-descriptions-item label="港杂费">
            {{ data.startPortChargeFee }}
          </el-descriptions-item>
          <el-descriptions-item label="港杂费类型">
            {{ data.startPortChargeFeeType }}
          </el-descriptions-item>
          <el-descriptions-item label="港杂费归属">
            {{ data.startPortChargeFeeBelongs }}
          </el-descriptions-item>
          <el-descriptions-item label="打单费">
            {{ data.startPortBillFee }}
          </el-descriptions-item>
          <el-descriptions-item label="打单费类型">
            {{ data.startPortBillFeeType }}
          </el-descriptions-item>
          <el-descriptions-item label="打单费归属">
            {{ data.startPortBillFeeBelongs }}
          </el-descriptions-item>
          <el-descriptions-item label="办单费">
            {{ data.startPortOrderFee }}
          </el-descriptions-item>
          <el-descriptions-item label="办单费类型">
            {{ data.startPortOrderFeeType }}
          </el-descriptions-item>
          <el-descriptions-item label="办单费归属">
            {{ data.startPortOrderFeeBelongs }}
          </el-descriptions-item>
          <el-descriptions-item label="开票费">
            {{ data.startPortInvoiceFee }}
          </el-descriptions-item>
          <el-descriptions-item label="开票费类型">
            {{ data.startPortInvoiceFeeType }}
          </el-descriptions-item>
          <el-descriptions-item label="开票费归属">
            {{ data.startPortInvoiceFeeBelongs }}
          </el-descriptions-item>
          <el-descriptions-item label="过磅费">
            {{ data.startPortPoundFee }}
          </el-descriptions-item>
          <el-descriptions-item label="过磅费类型">
            {{ data.startPortPoundFeeType }}
          </el-descriptions-item>
          <el-descriptions-item label="过磅费归属">
            {{ data.startPortPoundFeeBelongs }}
          </el-descriptions-item>
          <el-descriptions-item label="滞箱费">
            {{ data.startPortDelayFee }}
          </el-descriptions-item>
          <el-descriptions-item label="滞箱费类型">
            {{ data.startPortDelayFeeType }}
          </el-descriptions-item>
          <el-descriptions-item label="滞箱费归属">
            {{ data.startPortDelayFeeBelongs }}
          </el-descriptions-item>
          <el-descriptions-item label="洗箱费">
            {{ data.startPortWashFee }}
          </el-descriptions-item>
          <el-descriptions-item label="洗箱费类型">
            {{ data.startPortWashFeeType }}
          </el-descriptions-item>
          <el-descriptions-item label="洗箱费归属">
            {{ data.startPortWashFeeBelongs }}
          </el-descriptions-item>
          <el-descriptions-item label="修箱费">
            {{ data.startPortFixFee }}
          </el-descriptions-item>
          <el-descriptions-item label="修箱费类型">
            {{ data.startPortFixFeeType }}
          </el-descriptions-item>
          <el-descriptions-item label="修箱费归属">
            {{ data.startPortFixFeeBelongs }}
          </el-descriptions-item>
          <el-descriptions-item label="其他费用">
            {{ data.startPortExtFee }}
          </el-descriptions-item>
          <el-descriptions-item label="其他费用类型">
            {{ data.startPortExtFeeType }}
          </el-descriptions-item>
          <el-descriptions-item label="其他费用归属">
            {{ data.startPortExtFeeBelongs }}
          </el-descriptions-item>
        </el-descriptions>
      </el-tab-pane>
      <el-tab-pane label="目的港信息/费用">
        <el-descriptions :column="6" border>
          <el-descriptions-item label="目的港口">
            {{ checkParam(data.targetPortInfo) ? '' : data.targetPortInfo.name }}
          </el-descriptions-item>
          <el-descriptions-item label="港杂费">
            {{ data.targetPortChargeFee }}
          </el-descriptions-item>
          <el-descriptions-item label="港杂费类型">
            {{ data.targetPortChargeFeeType }}
          </el-descriptions-item>
          <el-descriptions-item label="港杂费归属">
            {{ data.targetPortChargeFeeBelongs }}
          </el-descriptions-item>
          <el-descriptions-item label="打单费">
            {{ data.targetPortBillFee }}
          </el-descriptions-item>
          <el-descriptions-item label="打单费类型">
            {{ data.targetPortBillFeeType }}
          </el-descriptions-item>
          <el-descriptions-item label="打单费归属">
            {{ data.targetPortBillFeeBelongs }}
          </el-descriptions-item>
          <el-descriptions-item label="办单费">
            {{ data.targetPortOrderFee }}
          </el-descriptions-item>
          <el-descriptions-item label="办单费类型">
            {{ data.targetPortOrderFeeType }}
          </el-descriptions-item>
          <el-descriptions-item label="办单费归属">
            {{ data.targetPortOrderFeeBelongs }}
          </el-descriptions-item>
          <el-descriptions-item label="开票费">
            {{ data.targetPortInvoiceFee }}
          </el-descriptions-item>
          <el-descriptions-item label="开票费类型">
            {{ data.targetPortInvoiceFeeType }}
          </el-descriptions-item>
          <el-descriptions-item label="开票费归属">
            {{ data.targetPortInvoiceFeeBelongs }}
          </el-descriptions-item>
          <el-descriptions-item label="过磅费">
            {{ data.targetPortPoundFee }}
          </el-descriptions-item>
          <el-descriptions-item label="过磅费类型">
            {{ data.targetPortPoundFeeType }}
          </el-descriptions-item>
          <el-descriptions-item label="过磅费归属">
            {{ data.targetPortPoundFeeBelongs }}
          </el-descriptions-item>
          <el-descriptions-item label="滞箱费">
            {{ data.targetPortDelayFee }}
          </el-descriptions-item>
          <el-descriptions-item label="滞箱费类型">
            {{ data.targetPortDelayFeeType }}
          </el-descriptions-item>
          <el-descriptions-item label="滞箱费归属">
            {{ data.targetPortDelayFeeBelongs }}
          </el-descriptions-item>
          <el-descriptions-item label="洗箱费">
            {{ data.targetPortWashFee }}
          </el-descriptions-item>
          <el-descriptions-item label="洗箱费类型">
            {{ data.targetPortWashFeeType }}
          </el-descriptions-item>
          <el-descriptions-item label="洗箱费归属">
            {{ data.targetPortWashFeeBelongs }}
          </el-descriptions-item>
          <el-descriptions-item label="修箱费">
            {{ data.targetPortFixFee }}
          </el-descriptions-item>
          <el-descriptions-item label="修箱费类型">
            {{ data.targetPortFixFeeType }}
          </el-descriptions-item>
          <el-descriptions-item label="修箱费归属">
            {{ data.targetPortFixFeeBelongs }}
          </el-descriptions-item>
          <el-descriptions-item label="还柜费">
            {{ data.targetPortReturnFee }}
          </el-descriptions-item>
          <el-descriptions-item label="还柜费类型">
            {{ data.targetPortReturnFeeType }}
          </el-descriptions-item>
          <el-descriptions-item label="还柜费归属">
            {{ data.targetPortReturnFeeBelongs }}
          </el-descriptions-item>
          <el-descriptions-item label="thc费">
            {{ data.targetPortThcFee }}
          </el-descriptions-item>
          <el-descriptions-item label="thc费类型">
            {{ data.targetPortThcFeeType }}
          </el-descriptions-item>
          <el-descriptions-item label="thc费归属">
            {{ data.targetPortThcFeeBelongs }}
          </el-descriptions-item>
          <el-descriptions-item label="电子信息服务费">
            {{ data.targetPortInfoFee }}
          </el-descriptions-item>
          <el-descriptions-item label="电子信息服务费类型">
            {{ data.targetPortInfoFeeType }}
          </el-descriptions-item>
          <el-descriptions-item label="电子信息服务费归属">
            {{ data.targetPortInfoFeeBelongs }}
          </el-descriptions-item>
          <el-descriptions-item label="其他费用">
            {{ data.targetPortExtFee }}
          </el-descriptions-item>
          <el-descriptions-item label="其他费用类型">
            {{ data.targetPortExtFeeType }}
          </el-descriptions-item>
          <el-descriptions-item label="其他费用归属">
            {{ data.targetPortExtFeeBelongs }}
          </el-descriptions-item>
        </el-descriptions>
      </el-tab-pane>
      <el-tab-pane label="目的港磅信息">
        <el-descriptions :column="6" border>
          <el-descriptions-item label="磅重日期">
            {{ parseTime(data.targetPortPoundDate, '{y}-{m}-{d}') }}
          </el-descriptions-item>
          <el-descriptions-item label="磅单编号">
            {{ data.targetPortPoundNum }}
          </el-descriptions-item>
          <el-descriptions-item label="磅重">
            {{ data.targetPortPoundWeight }}
          </el-descriptions-item>
          <el-descriptions-item label="港磅负责人">
            {{ checkParam(data.targetPortPoundPrincipalInfo) ? '' : data.targetPortPoundPrincipalInfo.userName }}
          </el-descriptions-item>
          <el-descriptions-item label="港磅备注">
            {{ data.targetPortPoundRemark }}
          </el-descriptions-item>
        </el-descriptions>
      </el-tab-pane>
      <el-tab-pane label="卸船信息">
        <el-descriptions :column="6" border>
          <el-descriptions-item label="卸船日期">
            {{ parseTime(data.unloadDate, '{y}-{m}-{d}') }}
          </el-descriptions-item>
          <el-descriptions-item label="免堆期(天)">
            {{ data.unloadFreeDays }}
          </el-descriptions-item>
          <el-descriptions-item label="卸船负责人">
            {{ checkParam(data.unloadPrincipalInfo) ? '' : data.unloadPrincipalInfo.userName }}
          </el-descriptions-item>
        </el-descriptions>
      </el-tab-pane>
      <el-tab-pane label="目的仓库信息">
        <el-descriptions :column="6" border>
          <el-descriptions-item label="目的仓库">
            {{ checkParam(data.targetStoreInfo) ? '' : data.targetStoreInfo.name }}
          </el-descriptions-item>
          <el-descriptions-item label="目的仓陆运">
            {{ checkParam(data.targetLandTransportInfo) ? '' : data.targetLandTransportInfo.num }}
          </el-descriptions-item>
          <el-descriptions-item label="入库单">
            {{ checkParam(data.storageInfo) ? '' : data.storageInfo.num }}
          </el-descriptions-item>
          <el-descriptions-item label="备注">
            {{ data.remark }}
          </el-descriptions-item>
        </el-descriptions>
      </el-tab-pane>
      <el-tab-pane label="成本">
        <el-descriptions title="北方成本" :column="6" border>
          <el-descriptions-item label="启运港港杂费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.northStartPortChargeCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="启运港打单费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.northStartPortBillCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="启运港办单费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.northStartPortOrderCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="启运港开票费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.northStartPortInvoiceCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="启运港过磅费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.northStartPortPoundCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="启运港洗箱费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.northStartPortWashCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="启运港修箱费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.northStartPortFixCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="启运港其他费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.northStartPortExtCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="目的港港杂费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.northTargetPortChargeCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="目的港打单费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.northTargetPortBillCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="目的港办单费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.northTargetPortOrderCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="目的港开票费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.northTargetPortInvoiceCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="目的港过磅费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.northTargetPortPoundCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="目的港滞箱费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.northTargetPortDelayCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="目的港洗箱费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.northTargetPortWashCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="目的港修箱费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.northTargetPortFixCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="目的港还柜费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.northTargetPortReturnCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="目的港thc费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.northTargetPortThcCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="目的港电子信息服务费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.northTargetPortInfoCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="目的港其他费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.northTargetPortExtCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="总计">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.northCost) }}
          </el-descriptions-item>
        </el-descriptions>
        <el-descriptions style="margin-top: 20px" title="南方成本" :column="6" border>
          <el-descriptions-item label="启运港港杂费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.southStartPortChargeCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="启运港打单费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.southStartPortBillCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="启运港办单费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.southStartPortOrderCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="启运港开票费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.southStartPortInvoiceCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="启运港过磅费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.southStartPortPoundCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="启运港洗箱费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.southStartPortWashCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="启运港修箱费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.southStartPortFixCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="启运港其他费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.southStartPortExtCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="目的港港杂费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.southTargetPortChargeCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="目的港打单费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.southTargetPortBillCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="目的港办单费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.southTargetPortOrderCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="目的港开票费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.southTargetPortInvoiceCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="目的港过磅费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.southTargetPortPoundCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="目的港滞箱费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.southTargetPortDelayCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="目的港洗箱费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.southTargetPortWashCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="目的港修箱费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.southTargetPortFixCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="目的港还柜费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.southTargetPortReturnCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="目的港thc费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.southTargetPortThcCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="目的港电子信息服务费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.southTargetPortInfoCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="目的港其他费">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.southTargetPortExtCost) }}
          </el-descriptions-item>
          <el-descriptions-item label="总计">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.southCost) }}
          </el-descriptions-item>
        </el-descriptions>
        <el-descriptions style="margin-top: 20px" title="总成本" :column="6" border>
          <el-descriptions-item label="总计">
            {{ parseNum(checkParam(data.feeCost) ? '' : data.feeCost.cost) }}
          </el-descriptions-item>
        </el-descriptions>
      </el-tab-pane>
    </el-tabs>
  </div>
</template>

<script>
import {checkParam, parseNum} from "../../utils/ruoyi";

export default {
  methods: {parseNum, checkParam},
  props: {
    data: {
      type: Object,
      default: function () {
        return {
          num: '',
          status: '',
          seaTransportInfo: {
            voyage: '',
          },
          productInfo: {
            name: '',
          },
          productCount: '',
          productInvoicePrice: '',
        };
      }
    },
  },
  dicts: ['jiayuhua_belong', 'jiayuhua_package_fee_type', 'jiayuhua_package_status', 'jiayuhua_yes_no'],
};
</script>
