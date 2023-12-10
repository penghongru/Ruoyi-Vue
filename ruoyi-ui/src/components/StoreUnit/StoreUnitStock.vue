<script>
import {getStore_unit_stock} from "@/api/store/store_unit"

export default {
  props: {
    value: {
      type: Number
    }
  },
  watch: {
    value(data) {
    }
  },
  created() {
    this.getStockStorage();
  },
  data() {
    return {
      // 遮罩层
      loading: false,
      stockList: [],
    }
  },
  methods: {
    getStockStorage() {
      getStore_unit_stock(this.value).then(res => {
        console.log(res)
        this.stockList = res.data;
      })
    },

  }
}
</script>

<template>
  <div style="width: 100%;height: 100%">
    <el-table v-loading="loading" :data="stockList">
      <el-table-column label="商品" align="center" prop="name"/>
      <el-table-column label="单位" align="center" prop="unit"/>
      <el-table-column label="数量" align="center" prop="count"/>
    </el-table>
  </div>
</template>

<style scoped lang="scss">

</style>
