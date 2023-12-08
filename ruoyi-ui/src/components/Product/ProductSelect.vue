<script>
import {listProduct} from "@/api/basic/product"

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
  created() {
    listProduct({}).then(res => {
      this.productList = res.rows;
      this.productList.forEach(port => {
        if (port.id === this.value) {
          this.selectedproductId = port.name;
        }
      })
    })
  },
  data() {
    return {
      selectedproductId: '',
      queryParams: {
        belong: '',
      },
      productList: [],
    }
  },
  methods: {
    getProductList(query) {
      listProduct(query).then(res => {
        this.productList = res.rows;
      })
    },
    onSelectChange(data) {
      this.selectedproductId = data;
      var productInfo = {};
      this.productList.forEach(port => {
        if (this.selectedproductId === port.name) {
          productInfo = port;
        }
      })
      console.log(productInfo)
      this.$emit('change', productInfo)
      this.$emit('input',productInfo.id)
    },
    dataFilter(val) {
      this.selectedproductId = val;
      this.getProductList({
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
  <el-select v-model="selectedproductId" placeholder="请选择商品" @change="onSelectChange" clearable filterable :disabled="disable"
             :filter-method="dataFilter" @clear="clear">
    <el-option v-for="product in productList" :key="product.id" :label="product.name" :value="product.name"/>
  </el-select>
</template>

<style scoped lang="scss">

</style>
