<template>
  <el-dialog title="选择产品" :visible.sync="dialog.open" width="80vw" append-to-body>
    <product ref="product" :multiple-select="true" @onMultipleSelect="onSelectResponse"/>
  </el-dialog>
</template>

<script>

import Product from "@/views/doc/product/index.vue";

export default {
  components: {Product},
  data() {
    return {
      dialog: {
        open: false,
      },
      callback: null,
    }
  },
  methods: {
    startMultipleSelect(callback, storeId) {
      this.callback = callback;
      this.dialog.open = true;
      let that = this;
      this.$nextTick(() => {
        that.$refs.product.refresh(storeId);
      })
    },
    onSelectResponse(data) {
      this.callback(data);
      this.dialog.open = false;
    }
  },
}
</script>
<style scoped lang="scss">

</style>
