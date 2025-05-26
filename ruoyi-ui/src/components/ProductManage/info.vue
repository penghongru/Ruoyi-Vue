<template>
  <span>
    <span v-if="productInfo.id" class="df-c f14">
      {{ productInfo.name }} / {{ productInfo.code }}
    </span>
    <span v-if="!productInfo.id">
      <i class="el-icon-loading"></i>
      <span>
       ...
     </span>
    </span>
  </span>
</template>

<script>
import { getProduct } from '@/api/business/product'

export default {
  name: 'ProductInfo',
  components: {
  },
  props: {
    productId: {
      type: Number,
      default: 0
    }
  },
  data () {
    return {
      productInfo: {}
    }
  },
  computed: {
  },
  watch: {
    'productId': function () {
      this.getProduct()
    }
  },
  methods: {
    getProduct () {
      console.log(this.productId)
      if (this.productId === null) {
        this.$set(this, 'productInfo', {
          id: -9,
          name: '未选择'
        })
      } else if (!window.productInfoList['product-' + this.productId]) {
        window.productInfoList['product-' + this.productId] = 'loading'
        getProduct(this.productId).then((response) => {
          console.log(response)
          if (response.code === 200) {
            window.productInfoList['product-' + this.productId] = response.data
          } else {
            window.productInfoList['product-' + this.productId] = {
              id: this.productId,
              name: '-'
            }
          }
          this.$set(this, 'productInfo', window.productInfoList['product-' + this.productId])
        })
      } else if (window.productInfoList['product-' + this.productId] === 'loading') {
        setTimeout(() => {
          this.getProduct()
        }, Math.random() * 1000)
      } else {
        this.$set(this, 'productInfo', window.productInfoList['product-' + this.productId])
      }
    }
  },
  mounted () {
    if (!window.productInfoList) {
      window.productInfoList = {}
    }
    window.productInfoList['product-0'] = {
      id: '0',
      name: '系统账号'
    }
    setTimeout(() => {
      this.getProduct()
    }, Math.random() * 1000)
  }
}
</script>
