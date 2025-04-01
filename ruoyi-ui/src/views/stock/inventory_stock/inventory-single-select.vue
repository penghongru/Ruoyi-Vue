<template>
  <el-dialog title="选择数据" :visible.sync="dialog.open" width="80vw" append-to-body>
    <inventory_stock :single-select="true" @onSingleSelect="onSelectResponse"/>
  </el-dialog>
</template>

<script>
import Inventory_stock from "@/views/stock/inventory_stock/index.vue";

export default {
  components: {Inventory_stock},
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
