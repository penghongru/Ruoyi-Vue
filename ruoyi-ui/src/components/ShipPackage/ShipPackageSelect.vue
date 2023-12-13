<script>
import {listShip_package} from "@/api/transport/ship_package";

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
      listShip_package({}).then(res => {
        this.dataList = res.rows;
        this.dataList.forEach(data => {
          if (data.id === this.value) {
            this.selectDataLabel = data.packageNum;
          }
        })
      })
    }
  },
  created() {
    listShip_package({}).then(res => {
      this.dataList = res.rows;
      this.dataList.forEach(data => {
        if (data.id === this.value) {
          this.selectDataLabel = data.packageNum;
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
      listShip_package(query).then(res => {
        this.dataList = res.rows;
      })
    },
    onSelectChange(data) {
      this.selectDataLabel = data;
      var selectData = {};
      this.dataList.forEach(data => {
        if (this.selectDataLabel === data.packageNum) {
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
  <el-select v-model="selectDataLabel" placeholder="请选择集装箱" @change="onSelectChange" clearable filterable :disabled="disable"
             :filter-method="dataFilter" @clear="clear">
    <el-option v-for="data in dataList" :key="data.id" :label="data.packageNum" :value="data.packageNum"/>
  </el-select>
</template>

<style scoped lang="scss">

</style>
