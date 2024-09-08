<template>
  <el-dialog title="选择数据" :visible.sync="dialog.open" width="80vw" append-to-body>
    <customer_follow :customer-id="customerId"/>
  </el-dialog>
</template>

<script>
import Customer_follow from "@/views/doc/customer_follow/index.vue";

export default {
  components: {Customer_follow},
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
