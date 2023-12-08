<script>
import {listSupplier} from "@/api/purchase/supplier";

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
  created() {
    listSupplier({}).then(res => {
      this.supplierList = res.rows;
      this.supplierList.forEach(port => {
        if (port.id === this.value) {
          this.selectedSupplierId = port.name;
        }
      })
    })
  },
  data() {
    return {
      selectedSupplierId: '',
      supplierList: [],
    }
  },
  methods: {
    getsupplierList(query) {
      listSupplier(query).then(res => {
        this.supplierList = res.rows;
      })
    },
    onSelectChange(data) {
      this.selectedSupplierId = data;
      var supplierInfo = {};
      this.supplierList.forEach(port => {
        if (this.selectedSupplierId === port.name) {
          supplierInfo = port;
        }
      })
      console.log(supplierInfo)
      this.$emit('change', supplierInfo)
      this.$emit('input',supplierInfo.id)
    },
    dataFilter(val) {
      this.selectedSupplierId = val;
      this.getsupplierList({
        name: val
      });
    },
    clear(){
      this.dataFilter('')
    }
  }
}
</script>

<template>
  <el-select v-model="selectedSupplierId" placeholder="请选择供应商" @change="onSelectChange" clearable filterable :disabled="disable"
             :filter-method="dataFilter" @clear="clear">
    <el-option v-for="supplier in supplierList" :key="supplier.id" :label="supplier.name" :value="supplier.name"/>
  </el-select>
</template>

<style scoped lang="scss">

</style>
