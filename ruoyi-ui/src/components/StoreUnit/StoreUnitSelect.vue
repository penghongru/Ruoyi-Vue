<script>
import {listStore_unit} from "@/api/store/store_unit";

export default {
  props: {
    value: {
      type: Number
    }
  },
  created() {
    listStore_unit({}).then(res => {
      this.storeUnitList = res.rows;
      this.storeUnitList.forEach(port => {
        if (port.id === this.value) {
          this.selectedStoreUnitId = port.name;
        }
      })
    })
  },
  data() {
    return {
      selectedStoreUnitId: '',
      storeUnitList: [],
    }
  },
  methods: {
    getstoreUnitList(query) {
      listStore_unit(query).then(res => {
        this.storeUnitList = res.rows;
      })
    },
    onSelectChange(data) {
      this.selectedStoreUnitId = data;
      var storeUnitInfo = {};
      this.storeUnitList.forEach(storeUnit => {
        if (this.selectedStoreUnitId === storeUnit.name) {
          storeUnitInfo = storeUnit;
        }
      })
      console.log(storeUnitInfo)
      this.$emit('change', storeUnitInfo)
      this.$emit('input',storeUnitInfo.id)
    },
    dataFilter(val) {
      this.selectedStoreUnitId = val;
      this.getstoreUnitList({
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
  <el-select v-model="selectedStoreUnitId" placeholder="请选择仓库" @change="onSelectChange" clearable filterable
             :filter-method="dataFilter" @clear="clear">
    <el-option v-for="storeUnit in storeUnitList" :key="storeUnit.id" :label="storeUnit.name" :value="storeUnit.name"/>
  </el-select>
</template>

<style scoped lang="scss">

</style>
