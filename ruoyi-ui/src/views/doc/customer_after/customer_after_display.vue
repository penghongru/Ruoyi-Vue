<template>
  <el-dialog title="选择数据" :visible.sync="dialog.open" width="80vw" append-to-body>
    <customer_after :customer-id="customerId"/>
  </el-dialog>
</template>

<script>
import Product from "@/views/doc/product/index.vue";
import Customer_after from "@/views/doc/customer_after/index.vue";

export default {
  components: {Customer_after, Product},
  data() {
    return {
      customerId: null,
      dialog: {
        open: false,
      },
      callback: null,
    }
  },
  methods: {
    display(customerId) {
      this.customerId = customerId;
      this.dialog.open = true;
    }
  },
}
</script>
<style scoped lang="scss">

</style>
