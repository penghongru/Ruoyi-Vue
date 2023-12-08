<script>
import {listOrder} from "@/api/purchase/order";
export default {
  props: {
    value: {
      type: Number
    },
    disable: {
      type: Boolean,
      default: false,
    }
  },
  watch:{
    value(data) {
      if (data === null) {
        this.selectedPortId = null;
        return;
      }
      listOrder({}).then(res => {
        this.purchaseOrderList = res.rows;
        this.purchaseOrderList.forEach(purchaseOrder => {
          if (purchaseOrder.id === this.value) {
            this.selectedPortId = purchaseOrder.orderNum;
          }
        })
      })
    }
  },
  created() {
    listOrder({}).then(res => {
      this.purchaseOrderList = res.rows;
      this.purchaseOrderList.forEach(purchaseOrder => {
        if (purchaseOrder.id === this.value) {
          this.selectedPortId = purchaseOrder.orderNum;
        }
      })
    })
  },
  data() {
    return {
      selectedPortId: '',
      queryParams: {
        belong: '',
      },
      purchaseOrderList: [],
    }
  },
  methods: {
    getPurchaseOrderList(query) {
      listOrder(query).then(res => {
        this.purchaseOrderList = res.rows;
      })
    },
    onSelectChange(data) {
      this.selectedPortId = data;
      var purchaseOrderInfo = {};
      this.purchaseOrderList.forEach(purchaseOrder => {
        if (this.selectedPortId === purchaseOrder.orderNum) {
          purchaseOrderInfo = purchaseOrder;
        }
      })
      console.log(purchaseOrderInfo)
      this.$emit('change', purchaseOrderInfo)
      this.$emit('input',purchaseOrderInfo.id)
    },
    dataFilter(val) {
      this.selectedPortId = val;
      this.getPurchaseOrderList({
        orderNum: val
      });
    },
    clear(){
      this.dataFilter('')
    }
  }
}
</script>

<template>
  <el-select v-model="selectedPortId" placeholder="请选择采购单" @change="onSelectChange" clearable filterable :disabled="disable"
             :filter-method="dataFilter" @clear="clear">
    <el-option v-for="purchaseOrder in purchaseOrderList" :key="purchaseOrder.id" :label="purchaseOrder.orderNum" :value="purchaseOrder.id"/>
  </el-select>
</template>

<style scoped lang="scss">

</style>
