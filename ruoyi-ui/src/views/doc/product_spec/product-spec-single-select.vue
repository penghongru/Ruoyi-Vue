<template>
  <el-dialog title="选择数据" :visible.sync="dialog.open" width="80vw" append-to-body>
    <product_spec :single-select="true" @onSingleSelect="onSelectResponse"/>
  </el-dialog>
</template>

<script>

import Product_spec from "@/views/doc/product_spec/index.vue";

export default {
  components: {Product_spec},
  data() {
    return {
      dialog: {
        open: false,
      },
      callback: null,
    }
  },
  methods: {
    startSelect(callback) {
      this.callback = callback;
      this.dialog.open = true;
    },
    onSelectResponse(row) {
      this.callback(row);
      this.dialog.open = false;
    }
  },
}
</script>
<style scoped lang="scss">

</style>
