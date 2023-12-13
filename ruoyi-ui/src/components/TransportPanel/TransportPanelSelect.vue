<script>
import {listPanel} from "@/api/transport/panel";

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
      listPanel({}).then(res => {
        this.dataList = res.rows;
        this.dataList.forEach(data => {
          if (data.id === this.value) {
            this.selectDataLabel = data.id;
          }
        })
      })
    }
  },
  created() {
    listPanel({}).then(res => {
      this.dataList = res.rows;
      this.dataList.forEach(data => {
        if (data.id === this.value) {
          this.selectDataLabel = data.id;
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
      listPanel(query).then(res => {
        this.dataList = res.rows;
      })
    },
    onSelectChange(data) {
      this.selectDataLabel = data;
      var selectData = {};
      this.dataList.forEach(data => {
        if (this.selectDataLabel === data.id) {
          selectData = data;
        }
      })
      this.$emit('change', selectData)
      this.$emit('input',selectData.id)
    },
    dataFilter(val) {
      this.selectDataLabel = val;
      this.getDataList({
        id: val
      });
    },
    clear(){
      this.dataFilter('')
    }
  }
}
</script>

<template>
  <el-select v-model="selectDataLabel" placeholder="请选择运输面板" @change="onSelectChange" clearable filterable :disabled="disable"
             :filter-method="dataFilter" @clear="clear">
    <el-option v-for="data in dataList" :key="data.id" :label="data.id" :value="data.id"/>
  </el-select>
</template>

<style scoped lang="scss">

</style>
