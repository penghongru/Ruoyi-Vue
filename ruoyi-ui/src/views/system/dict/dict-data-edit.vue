<template>
  <el-dialog title="字典编辑" :visible.sync="dialog.open" width="80vw" append-to-body>
    <dict-data ref="dictData" :dialog="true" :dict-id="dictId"/>
  </el-dialog>
</template>
<script>


import User from "@/views/system/user/index.vue";
import DictData from "@/views/system/dict/data.vue";

export default {
  components: {DictData, User},
  data() {
    return {
      dialog: {
        open: false,
      },
      dictId: null,
    }
  },
  methods: {
    open(dictId) {
      this.$refs.dictData.refresh(dictId)
      this.dictId = dictId;
      this.dialog.open = true;
    },
    close() {
      this.dictId = null;
      this.dialog.close = true;
    }
  }
}
</script>


<style scoped lang="scss">

</style>
