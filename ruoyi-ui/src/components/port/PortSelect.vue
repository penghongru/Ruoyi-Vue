<script>
import {listPort} from "@/api/basic/port";
import {listFinance_unit} from "@/api/purchase/finance_unit";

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
      listPort({}).then(res => {
        this.portList = res.rows;
        this.portList.forEach(port => {
          if (port.id === this.value) {
            this.selectedPortId = port.name;
          }
        })
      })
    }
  },
  created() {
    listPort({}).then(res => {
      this.portList = res.rows;
      this.portList.forEach(port => {
        if (port.id === this.value) {
          this.selectedPortId = port.name;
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
      portList: [],
    }
  },
  methods: {
    getPortList(query) {
      listPort(query).then(res => {
        this.portList = res.rows;
      })
    },
    onSelectChange(data) {
      this.selectedPortId = data;
      var portInfo = {};
      this.portList.forEach(port => {
        if (this.selectedPortId === port.name) {
          portInfo = port;
        }
      })
      console.log(portInfo)
      this.$emit('change', portInfo)
      this.$emit('input',portInfo.id)
    },
    dataFilter(val) {
      this.selectedPortId = val;
      this.getPortList({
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
  <el-select v-model="selectedPortId" placeholder="请选择港口" @change="onSelectChange" clearable filterable :disabled="disable"
             :filter-method="dataFilter" @clear="clear">
    <el-option v-for="port in portList" :key="port.id" :label="port.name" :value="port.name"/>
  </el-select>
</template>

<style scoped lang="scss">

</style>
