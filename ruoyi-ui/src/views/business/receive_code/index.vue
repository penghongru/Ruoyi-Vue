<template>
  <div>
    <image-preview :src="receiveConfig.configValue"/>
    <image-upload v-model="receiveConfig.configValue" :limit="1"/>
    <el-button @click="updateReceiveCodeImgUrl">更新收款码</el-button>
  </div>
</template>
<script>
import {getConfig, updateConfig} from "@/api/system/config";

export default {
  data() {
    return {
      receiveConfig: {},
    }
  },
  created() {
    this.getReceiveCodeImgUrl();
  },
  methods: {
    getReceiveCodeImgUrl() {
      getConfig('9').then(response => {
        this.receiveConfig = response.data;
        console.log(this.receiveConfig)
      });
    },
    updateReceiveCodeImgUrl() {
      updateConfig(this.receiveConfig).then(response => {
        this.$modal.msgSuccess("修改成功");
      });
    }
  }
}
</script>

<style scoped lang="scss">

</style>
