<script>

import SupplierSelect from "@/components/supplier/SupplierSelect.vue";
import UserSelect from "@/components/SysUser/UserSelect.vue";
import {listOrder_detail} from "@/api/purchase/order_detail";
import {getFinance_agreement, listFinance_agreement} from "@/api/purchase/finance_agreement";

export default {
  components: {UserSelect, SupplierSelect},
  props: {
    value: {
      type: String
    }
  },
  watch: {
    value(data) {
      console.log('orderId', data);
      if (data === null || data === '') {
        return;
      }
      this.refreshData();
    }
  },
  created() {
    this.refreshData();
  },
  data() {
    return {
      costInfo: {
        //总成本
        total: 0,
        // 商品采购成本
        product: {
          // 采购货款
          purchaseProduct: 0,
          // 采购商品单位总数
          productCount: 0,
        },
        // 融资成本
        finance: {
          // 融资利息
          interest: 0,
          // 融资利润
          profit: 0,
          // 融资租金
          rent: 0,
          // 融资费用(ext)
          ext: 0,
        },
        // 运输成本
        transport: {
          // 拖车费
          trailer: 0,
          // 过磅费
          // 港杂费
          // 打单费
          // 船务保险费
          // 装箱费用
          // 爆箱处理费
          // 开票费用
          // 仓储租金
          // 超期费
          // 过磅费
          // 过筛费
          // 到门拖车费
          // 海运费
        }
      },
      // 采购单详情数据
      orderDetailList: [],
      // 融资协议数据
      financeAgreementList: [],
    }
  },
  methods: {
    refreshData() {
      this.total = 0;
      this.getOrderDetail();
    },
    getOrderDetail() {
      listOrder_detail({
        orderId: this.value,
      }).then(res => {
        this.orderDetailList = res.rows;
        this.sumOrderDetail();
      })
    },
    sumOrderDetail() {
      this.costInfo.product.purchaseProduct = 0;
      this.costInfo.product.productCount = 0;
      this.orderDetailList.forEach(detail => {
        this.costInfo.product.purchaseProduct += detail.unitPrice * detail.count;
        this.costInfo.product.productCount += parseInt(detail.count);
      })
      this.total += this.costInfo.product.purchaseProduct;
      this.getFinanceAgreement();
    },
    getFinanceAgreement() {
      listFinance_agreement({
        agreementNum: this.value,
      }).then(response => {
        this.financeAgreementList = response.rows;
        this.sumFinanceAgreement();
      });
    },
    sumFinanceAgreement() {
      this.costInfo.finance.interest = 0;
      this.costInfo.finance.profit = 0;
      this.costInfo.finance.rent = 0;
      this.costInfo.finance.ext = 0;
      this.financeAgreementList.forEach(agreement => {
        let interestType = agreement.interestType;
        switch (interestType) {
          case '每单位':
            this.costInfo.finance.interest += agreement.interest * this.costInfo.product.productCount;
            break;
          case '固定值':
            this.costInfo.finance.interest += agreement.interest;
            break;
        }
        this.total += this.costInfo.finance.interest;
        let profitType = agreement.profitType;
        switch (profitType) {
          case '每单位':
            this.costInfo.finance.profit += parseInt(agreement.profit) * this.costInfo.product.productCount;
            break;
          case '固定值':
            this.costInfo.finance.profit += parseInt(agreement.profit);
            break;
        }
        this.total += this.costInfo.finance.profit;
        let rentType = agreement.rentType;
        switch (rentType) {
          case '每单位':
            this.costInfo.finance.rent += parseInt(agreement.rent) * this.costInfo.product.productCount;
            break;
          case '固定值':
            this.costInfo.finance.rent += parseInt(agreement.rent);
            break;
        }
        this.total += this.costInfo.finance.rent;
        getFinance_agreement(agreement.id).then(res => {
          let extList = res.data.financeAgreementExtList;
          extList.forEach(ext => {
            let extType = ext.type;
            switch (extType) {
              case '每单位':
                this.costInfo.finance.ext += parseInt(ext.value) * this.costInfo.product.productCount;
                break;
              case '固定值':
                this.costInfo.finance.ext += parseInt(ext.value);
                break;
            }
          })
        })
        this.total += this.costInfo.finance.ext;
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
            <el-input v-model="costInfo.product.purchaseProduct" placeholder="" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-divider>融资成本</el-divider>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="融资利息" prop="finance.interest">
            <el-input v-model="costInfo.finance.interest" placeholder="" readonly/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="融资利润" prop="finance.profit">
            <el-input v-model="costInfo.finance.profit" placeholder="" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="融资租金" prop="finance.rent">
            <el-input v-model="costInfo.finance.rent" placeholder="" readonly/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="融资费用(ext)" prop="finance.ext">
            <el-input v-model="costInfo.finance.ext" placeholder="" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-divider>运输成本</el-divider>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="拖车费" prop="transport.trailer">
            <el-input v-model="costInfo.transport.trailer" placeholder="" readonly/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="过磅费" prop="transport.trailer">
            <el-input v-model="costInfo.transport.trailer" placeholder="" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="港杂费" prop="transport.trailer">
            <el-input v-model="costInfo.transport.trailer" placeholder="" readonly/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="打单费" prop="transport.trailer">
            <el-input v-model="costInfo.transport.trailer" placeholder="" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="船务保险费" prop="transport.trailer">
            <el-input v-model="costInfo.transport.trailer" placeholder="" readonly/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="装箱费用" prop="transport.trailer">
            <el-input v-model="costInfo.transport.trailer" placeholder="" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="操作费" prop="transport.trailer">
            <el-input v-model="costInfo.transport.trailer" placeholder="" readonly/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="爆箱处理费" prop="transport.trailer">
            <el-input v-model="costInfo.transport.trailer" placeholder="" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="开票费用" prop="transport.trailer">
            <el-input v-model="costInfo.transport.trailer" placeholder="" readonly/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="仓储租金" prop="transport.trailer">
            <el-input v-model="costInfo.transport.trailer" placeholder="" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="超期费" prop="transport.trailer">
            <el-input v-model="costInfo.transport.trailer" placeholder="" readonly/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="过磅费" prop="transport.trailer">
            <el-input v-model="costInfo.transport.trailer" placeholder="" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="过筛费" prop="transport.trailer">
            <el-input v-model="costInfo.transport.trailer" placeholder="" readonly/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="到门拖车费" prop="transport.trailer">
            <el-input v-model="costInfo.transport.trailer" placeholder="" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="海运费" prop="transport.trailer">
            <el-input v-model="costInfo.transport.trailer" placeholder="" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-divider>总计</el-divider>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="总成本" prop="total">
            <el-input v-model="total" placeholder="" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
    </el-form>
  </div>
</template>

<style scoped lang="scss">

</style>
