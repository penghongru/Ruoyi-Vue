<script>
import {getOrderCost} from "@/api/purchase/order";

export default {
  props: {
    value: {
      type: Number
    }
  },
  watch: {
    value(data) {
      this.refreshData();
    }
  },
  created() {
    this.refreshData();
  },
  data() {
    return {
      costInfo: {},
    }
  },
  methods: {
    refreshData() {
      if (this.value === undefined) {
        return;
      }
      getOrderCost(this.value).then(res => {
        console.log('cost',res)
        this.costInfo = res.data;
      })
    },
  }
}
</script>

<template>

  <div style="width: 100%;height: 100%">
    <el-form ref="form" :model="costInfo" label-width="120px">
      <el-divider>商品采购成本</el-divider>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="采购货款" prop="product.purchaseProduct">
            <el-input v-model="costInfo.purchaseProduct" placeholder="" readonly/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="采购商品数量" prop="product.purchaseProduct">
            <el-input v-model="costInfo.purchaseProductCount" placeholder="" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-divider>融资成本</el-divider>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="融资利息" prop="finance.interest">
            <el-input v-model="costInfo.financeInterest" placeholder="" readonly/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="融资利润" prop="finance.profit">
            <el-input v-model="costInfo.financeProfit" placeholder="" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="融资租金" prop="finance.rent">
            <el-input v-model="costInfo.financeRent" placeholder="" readonly/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="融资仓储" prop="finance.rent">
            <el-input v-model="costInfo.financeStorage" placeholder="" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="融资费用(ext)" prop="finance.ext">
            <el-input v-model="costInfo.financeExt" placeholder="" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-divider>仓储成本</el-divider>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="仓储超期" prop="finance.rent">
            <el-input v-model="costInfo.storeOver" placeholder="" readonly/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="租金" prop="finance.rent">
            <el-input v-model="costInfo.storeRent" placeholder="" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="装箱" prop="finance.rent">
            <el-input v-model="costInfo.storePackage" placeholder="" readonly/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="过磅" prop="finance.rent">
            <el-input v-model="costInfo.storeWeight" placeholder="" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="拖车" prop="finance.rent">
            <el-input v-model="costInfo.storeTrail" placeholder="" readonly/>
          </el-form-item>
        </el-col>
      </el-row>

      <el-divider>运输成本</el-divider>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="海运" prop="finance.rent">
            <el-input v-model="costInfo.transportSea" placeholder="" readonly/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="汽运" prop="finance.rent">
            <el-input v-model="costInfo.transportTruck" placeholder="" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="港杂" prop="finance.rent">
            <el-input v-model="costInfo.transportPortCharge" placeholder="" readonly/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="打单" prop="finance.rent">
            <el-input v-model="costInfo.transportBill" placeholder="" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="开票" prop="finance.rent">
            <el-input v-model="costInfo.transportOrder" placeholder="" readonly/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="保险" prop="finance.rent">
            <el-input v-model="costInfo.transportInsurance" placeholder="" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="租金" prop="finance.rent">
            <el-input v-model="costInfo.transportRent" placeholder="" readonly/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="过磅" prop="finance.rent">
            <el-input v-model="costInfo.transportOutPoundFee" placeholder="" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="仓储" prop="finance.rent">
            <el-input v-model="costInfo.transportStore" placeholder="" readonly/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="铁路" prop="finance.rent">
            <el-input v-model="costInfo.transportRail" placeholder="" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="利息" prop="finance.rent">
            <el-input v-model="costInfo.transportInterest" placeholder="" readonly/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="异常处理" prop="finance.rent">
            <el-input v-model="costInfo.exceptionDeal" placeholder="" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="陆运拖车" prop="finance.rent">
            <el-input v-model="costInfo.transportLandTrailer" placeholder="" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-divider>总计</el-divider>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="总成本" prop="total">
            <el-input v-model="costInfo.total" placeholder="" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
    </el-form>
  </div>
</template>

<style scoped lang="scss">

</style>
