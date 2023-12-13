<script>
import {listShip_order} from "@/api/transport/ship_order";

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
      listShip_order({}).then(res => {
        this.dataList = res.rows;
        this.dataList.forEach(data => {
          if (data.id === this.value) {
            this.selectDataLabel = data.no;
          }
        })
      })
    }
  },
  created() {
    listShip_order({}).then(res => {
      this.dataList = res.rows;
      this.dataList.forEach(data => {
        if (data.id === this.value) {
          this.selectDataLabel = data.no;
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
      listShip_order(query).then(res => {
        this.dataList = res.rows;
      })
    },
    onSelectChange(data) {
      this.selectDataLabel = data;
      var selectData = {};
      this.dataList.forEach(data => {
        if (this.selectDataLabel === data.no) {
          selectData = data;
        }
      })
      this.$emit('change', selectData)
      this.$emit('input',selectData.id)
    },
    dataFilter(val) {
      this.selectDataLabel = val;
      this.getDataList({
        no: val
      });
    },
    clear(){
      this.dataFilter('')
    }
  }
}
</script>

<template>
  <el-select v-model="selectDataLabel" placeholder="请选择商船订单" @change="onSelectChange" clearable filterable :disabled="disable"
             :filter-method="dataFilter" @clear="clear">
    <el-option v-for="data in dataList" :key="data.id" :label="data.no" :value="data.no">
      {{data.name}} | {{data.no}} | {{data.shipNum}} | {{data.shipCompanyInfo.name}} | {{data.startPortInfo.name}} | {{data.targetPortInfo.name}}
    </el-option>
  </el-select>
</template>

<style scoped lang="scss">

</style>
