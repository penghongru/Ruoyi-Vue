<template>
  <div class="container">
    <el-row :gutter="20">
      <el-col :span="8" :offset="8" style="height: 5vh">
      </el-col>
      <el-col :span="8" :offset="8" style="height: 3vh">
        <div style="font-weight: bold;font-size: 42px">配置收款码图片</div>
      </el-col>
      <el-col :span="8" :offset="8" style="height: 7vh">
      </el-col>
      <el-col :span="8" :offset="8">
        <image-upload v-model="receiveConfig.configValue" :limit="1" :show-file-list="false"/>
      </el-col>
      <el-col :span="8" :offset="8" style="margin-top: 20px">
        <el-button type="primary" @click="updateReceiveCodeImgUrl">更新收款码</el-button>
      </el-col>
    </el-row>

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
