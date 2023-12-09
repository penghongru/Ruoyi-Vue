<script>
import {listStorage_detail} from "@/api/store/storage_detail";


export default {
  props: {
    value: {
      type: Number
    },
    storeStorageId: {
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
      this.listStorageProduct(this.storeStorageId,res => {
        this.dataList = res;
        this.dataList.forEach(data => {
          if (data.id === this.value) {
            this.selectDataLabel = data.name;
          }
        })
      })
    }
  },
  created() {
    this.listStorageProduct(this.storeStorageId, res => {
      this.dataList = res
      this.dataList.forEach(data => {
        if (data.id === this.value) {
          this.selectDataLabel = data.name;
        }
      })
    });
  },
  data() {
    return {
      selectDataLabel: '',
      dataList: [],
    }
  },
  methods: {
    listStorageProduct(storageId,callback) {
      listStorage_detail({
        storeStorageId:storageId
      }).then(res => {
        let productList = [];
        res.rows.forEach(detail => {
          productList.push(detail.productInfo)
        })
        callback(productList);
      })
    },
    getDataList(query) {
      this.listStorageProduct(this.storeStorageId, res => {
        this.dataList = res;
      });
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
  <el-select v-model="selectDataLabel" placeholder="请选择商品" @change="onSelectChange" clearable :disabled="disable"
             :filter-method="dataFilter" @clear="clear">
    <el-option v-for="data in dataList" :key="data.id" :label="data.name" :value="data.name"/>
  </el-select>
</template>

<style scoped lang="scss">

</style>
