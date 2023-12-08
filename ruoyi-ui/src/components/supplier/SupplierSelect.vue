<script>
import {listSupplier} from "@/api/purchase/supplier";
import {listStore_unit} from "@/api/store/store_unit";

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
        this.selectedSupplierId = null;
        return;
      }
      listSupplier({}).then(res => {
        this.supplierList = res.rows;
        this.supplierList.forEach(port => {
          if (port.id === this.value) {
            this.selectedSupplierId = port.name;
          }
        })
      })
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
