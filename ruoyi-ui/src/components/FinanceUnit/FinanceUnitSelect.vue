<script>
import {listFinance_unit} from "@/api/purchase/finance_unit"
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
        this.selectedFinanceUnitName = null;
        return;
      }
      listFinance_unit({}).then(res => {
        this.financeUnitList = res.rows;
        this.financeUnitList.forEach(port => {
          if (port.id === this.value) {
            this.selectedFinanceUnitName = port.name;
          }
        })
      })
    }
  },
  created() {
    listFinance_unit({}).then(res => {
      this.financeUnitList = res.rows;
      this.financeUnitList.forEach(port => {
        if (port.id === this.value) {
          this.selectedFinanceUnitName = port.name;
        }
      })
    })
  },
  data() {
    return {
      selectedFinanceUnitName: '',
      queryParams: {
        belong: '',
      },
      financeUnitList: [],
    }
  },
  methods: {
    getFinanceUnitList(query) {
      listFinance_unit(query).then(res => {
        this.financeUnitList = res.rows;
      })
    },
    onSelectChange(data) {
      this.selectedFinanceUnitName = data;
      var FinanceUnitInfo = {};
      this.financeUnitList.forEach(port => {
        if (this.selectedFinanceUnitName === port.name) {
          FinanceUnitInfo = port;
        }
      })
      console.log(FinanceUnitInfo)
      this.$emit('change', FinanceUnitInfo)
      this.$emit('input',FinanceUnitInfo.id)
    },
    dataFilter(val) {
      this.selectedFinanceUnitName = val;
      this.getFinanceUnitList({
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
  <el-select v-model="selectedFinanceUnitName" placeholder="请选择融资单位" @change="onSelectChange" clearable filterable :disabled="disable"
             :filter-method="dataFilter" @clear="clear">
    <el-option v-for="financeUnit in financeUnitList" :key="financeUnit.id" :label="financeUnit.name" :value="financeUnit.name"/>
  </el-select>
</template>

<style scoped lang="scss">

</style>
