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
          <el-form-item label="微信支付安全密钥" prop="apiV3Key">
            <el-input v-model="form.apiV3Key"  placeholder="请输入微信支付安全密钥"/>
          </el-form-item>
        </el-col>
        <el-col :span="24">
          <el-form-item label="商户证书序列号" prop="merchantSerialNumber">
            <el-input v-model="form.merchantSerialNumber"  placeholder="请输入商户证书序列号"/>
          </el-form-item>
        </el-col>
        <el-col :span="24">
          <el-form-item label="微信支付通知URL" prop="wxPayNotifyUrl">
            <el-input v-model="form.wxPayNotifyUrl"  placeholder="请输入微信支付通知URL"/>
          </el-form-item>
        </el-col>
        <el-col :span="24">
          <el-form-item label="退款通知URL" prop="v3BackNotifyUrl">
            <el-input v-model="form.v3BackNotifyUrl"  placeholder="请输入退款通知URL"/>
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
        <el-col :span="24">
          <el-form-item label="客服微信二维码" prop="notify">
            <image-upload
              :limit="1"
              v-model="form.serviceCode"/>
          </el-form-item>
        </el-col>
        <el-col :span="24">
          <el-form-item label="最大支付金额" prop="notify">
            <el-input v-model="form.maxPay"  placeholder="请输入最大支付金额"/>
          </el-form-item>
        </el-col>
        <el-col :span="24">
          <el-form-item label="人民币兑换钻石" prop="notify">
            <el-input v-model="form.RMB2Diamond"  placeholder="请输入人民币兑换钻石"/>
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
          this.$modal.msgSuccess("保存成功")
        })
      })
    }
  }
}
</script>


<style scoped lang="scss">

</style>
