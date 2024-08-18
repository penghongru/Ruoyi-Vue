<template>
  <div>
    <el-button style="margin-left: 5px;" @click="onEditClick">编辑</el-button>
    <el-dialog title="字典编辑" :visible.sync="dialog.open" width="80vw" append-to-body>
      <dict-data ref="dictData" :dialog="true"/>
    </el-dialog>
  </div>
</template>
<script>


import DictData from "@/views/system/dict/data.vue";

export default {
  components: {DictData},
  props: {
    dictId: {
      type: Number,
      default: -1,
    }
  },
  data() {
    return {
      dialog: {
        open: false,
      },
    }
  },
  methods: {
    onEditClick() {
      if (this.dictId === -1) {
        return;
      }
      this.dialog.open = true;
      let that = this;
      console.log(that.dictId);
      this.$nextTick(() => {
        that.$refs.dictData.refresh(this.dictId)
      })
    },
  }
}
</script>


<style scoped lang="scss">

</style>
