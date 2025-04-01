<template>
  <el-dialog title="选择数据" :visible.sync="dialog.open" width="80vw" append-to-body>
    <material_list :single-select="true" @onSingleSelect="onSelectResponse"/>
  </el-dialog>
</template>

<script>
import Material_list from "@/views/stock/material_list/index.vue";

export default {
  components: {Material_list},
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
      console.log(row);
      this.callback(row);
      this.dialog.open = false;
    }
  },
}
</script>
<style scoped lang="scss">

</style>
