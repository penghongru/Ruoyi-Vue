<script>
import {listProduct} from "@/api/basic/product"
import {listPort} from "@/api/basic/port";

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
        this.selectedProductId = null;
        return;
      }
      listProduct({}).then(res => {
        this.productList = res.rows;
        console.log('value',this.value);
        console.log('list',this.productList)
        this.productList.forEach(product => {
          if (product.id === this.value) {
            this.selectedProductId = product.name;
          }
        })
      })
    }
  },
  created() {
    listProduct({}).then(res => {
      this.productList = res.rows;
      console.log('value',this.value);
      console.log('list',this.productList)
      this.productList.forEach(product => {
        if (product.id === this.value) {
          this.selectedProductId = product.name;
        }
      })
    })
  },
  data() {
    return {
      selectedProductId: '',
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
      this.selectedProductId = data;
      var productInfo = {};
      this.productList.forEach(port => {
        if (this.selectedProductId === port.name) {
          productInfo = port;
        }
      })
      console.log(productInfo)
      this.$emit('change', productInfo)
      this.$emit('input',productInfo.id)
    },
    dataFilter(val) {
      this.selectedProductId = val;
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
  <el-select v-model="selectedProductId" placeholder="请选择商品" @change="onSelectChange" clearable filterable :disabled="disable"
             :filter-method="dataFilter" @clear="clear">
    <el-option v-for="product in productList" :key="product.id" :label="product.name" :value="product.name"/>
  </el-select>
</template>

<style scoped lang="scss">

</style>
