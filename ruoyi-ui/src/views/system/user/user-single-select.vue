<template>

  <el-dialog title="选择数据" :visible.sync="dialog.open" width="80vw" append-to-body>
    <user :single-select="true" @onSingleSelect="onSelectResponse"/>
  </el-dialog>
</template>
<script>

import User from "@/views/system/user/index.vue";

export default {
  components: {User},
  data() {
    return {
      dialog: {
        open: false,
      },
      callback:null,
    }
  },
  methods: {
    startSelectUser(callback) {
      this.callback = callback;
      this.open = true;
    },
    onSelectResponse(row) {
      this.callback(row);
      this.open = false;
    }
  }

}
</script>
<style scoped lang="scss">

</style>
