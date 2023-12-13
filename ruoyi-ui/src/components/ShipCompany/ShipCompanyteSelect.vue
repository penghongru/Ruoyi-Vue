<script>
import {listShip_company} from "@/api/transport/ship_company";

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
        this.selectDataLabel = null;
        return;
      }
      listShip_company({}).then(res => {
        this.dataList = res.rows;
        this.dataList.forEach(data => {
          if (data.id === this.value) {
            this.selectDataLabel = data.name;
          }
        })
      })
    }
  },
  created() {
    listShip_company({}).then(res => {
      this.dataList = res.rows;
      this.dataList.forEach(data => {
        if (data.id === this.value) {
          this.selectDataLabel = data.name;
        }
      })
    })
  },
  data() {
    return {
      selectDataLabel: '',
      dataList: [],
    }
  },
  methods: {
    getDataList(query) {
      listShip_company(query).then(res => {
        this.dataList = res.rows;
      })
    },
    onSelectChange(data) {
      this.selectDataLabel = data;
      var selectData = {};
      this.dataList.forEach(data => {
        if (this.selectDataLabel === data.name) {
          selectData = data;
        }
      })
      this.$emit('change', selectData)
      this.$emit('input',selectData.id)
    },
    dataFilter(val) {
      this.selectDataLabel = val;
      this.getDataList({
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
  <el-select v-model="selectDataLabel" placeholder="请选择船务公司" @change="onSelectChange" clearable filterable :disabled="disable"
             :filter-method="dataFilter" @clear="clear">
    <el-option v-for="data in dataList" :key="data.id" :label="data.name" :value="data.name"/>
  </el-select>
</template>

<style scoped lang="scss">

</style>
