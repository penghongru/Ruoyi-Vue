<template>
  <div class="app-container">

    <el-form ref="form" :model="form" label-width="160px">
      <el-row :gutter="20">
        <el-col :span="24">
          <el-form-item label="AppId" prop="appId">
            <el-input v-model="form.appId"  placeholder="请输入appId"/>
          </el-form-item>
        </el-col>
        <el-col :span="24">
          <el-form-item label="AppSecret" prop="appSecret">
            <el-input v-model="form.appSecret"  placeholder="请输入appSecret"/>
          </el-form-item>
        </el-col>
        <el-col :span="24">
          <el-form-item label="MchId" prop="mchId">
            <el-input v-model="form.mchId"  placeholder="请输入mchId"/>
          </el-form-item>
        </el-col>
        <el-col :span="24">
          <el-form-item label="微信支付安全密钥" prop="wxPayKey">
            <el-input v-model="form.wxPayKey"  placeholder="请输入wxPayKey"/>
          </el-form-item>
        </el-col>
        <el-col :span="24">
          <el-form-item label="微信支付通知URL" prop="wxPayNotifyUrl">
            <el-input v-model="form.wxPayNotifyUrl"  placeholder="请输入wxPayNotifyUrl"/>
          </el-form-item>
        </el-col>
        <el-col :span="24">
          <el-form-item label="钻石兑票" prop="diamondProp">
            <el-input v-model="form.diamondProp"  placeholder="请输入钻石兑换投票比例"/>
          </el-form-item>
        </el-col>
        <el-col :span="24">
          <el-form-item label="警报值" prop="notify">
            <el-input v-model="form.notify"  placeholder="请输入警报值,选手在一分钟内投票数超过时,系统自动对选手禁止投票"/>
          </el-form-item>
        </el-col>
      </el-row>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button type="primary" @click="submitForm">确 定</el-button>
    </div>
  </div>
</template>
<script>
import {getConfig, refreshCache, updateConfig} from "@/api/system/config";

export default {
  data() {
    return {
      // 表单参数
      form: {},
      data: {},
    }
  },
  created() {
    this.getPublicSettle();
  },
  methods: {
    getPublicSettle() {
      getConfig('102').then(res => {
        console.log(res);
        this.data = res.data;
        this.form = JSON.parse(res.data.configValue);
      })
    },
    submitForm() {
      this.data.configValue = JSON.stringify(this.form)
      updateConfig(this.data).then(res => {
        refreshCache().then(res => {

        })
      })
    }
  }
}
</script>


<style scoped lang="scss">

</style>
