<script>
import {addCompany, updateCompany} from "@/api/basic/company";

export default {
  props: {
    companyInfo: {
      type: Object
    },
  },
  data() {
    return {
      form: this.companyInfo,
      // 表单校验
      rules: {},
    }
  },
  created() {
  },
  methods: {
    /** 提交按钮 */
    submitForm: function () {
      this.$refs["form"].validate(valid => {
        if (valid) {
          console.log('imgList', this.form.imgUrlList);
          console.log('fileList', this.form.fileUrlList);
          if(this.form.imgUrlList !== undefined &&this.form.imgUrlList !== null && this.form.imgUrlList !== '') {
            let imgUrlList = this.form.imgUrlList.split(',')
            if (imgUrlList === null) {
              imgUrlList = [];
            }
            this.form.imgList = [];
            imgUrlList.forEach(imgUrl => {
              let uploadFileName = imgUrl.replace(/(.*\/)*([^.]+).*/ig, "$2");
              let imgType = imgUrl.replace(/.+\./, "");
              let split = uploadFileName.split('_');
              let imgName = split.slice(0, split.length - 1).join('_')
              console.log('imageName', imgName)
              console.log('imgType', imgType)
              this.form.imgList.push({
                name: imgName,
                type: imgType,
                url: imgUrl
              })
            })
          }
          if(this.form.fileUrlList !== undefined && this.form.fileUrlList !== null && this.form.fileUrlList !== '') {
            let fileUrlList = this.form.fileUrlList.split(',');
            if (fileUrlList === null) {
              fileUrlList = [];
            }
            this.form.fileList = [];
            fileUrlList.forEach(fileUrl => {
              let uploadFileName = fileUrl.replace(/(.*\/)*([^.]+).*/ig, "$2");
              let fileType = fileUrl.replace(/.+\./, "");
              let split = uploadFileName.split('_');
              let fileName = split.slice(0, split.length - 1).join('_')
              this.form.fileList.push({
                name: fileName,
                type: fileType,
                url: fileUrl
              })
            })
          }
          if (this.form.id != null) {
            updateCompany(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.$emit('response', response)
            });
          } else {
            addCompany(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.$emit('response', response)
            });
          }
        }
      });
    },
    // 取消按钮
    cancel() {
      this.reset();
      this.$emit('cancel')
    },
    // 表单重置
    reset() {
      this.form = {
        id: null,
        name: null,
        taxId: null,
        creditId: null,
        registerAddress: null,
        registerCapital: null,
        collectionName: null,
        collectionAccount: null,
        bankName: null,
        businessContract: null,
        businessPrincipal: null,
        statementContract: null,
        statementTel: null,
        email: null,
        fax: null,
        invoiceName: null,
        invoiceTaxId: null,
        invoiceAddress: null,
        invoiceTel: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      };
      this.resetForm("form");
    },
  }
}
</script>
<template>
  <div style="width: 100%;height: 100%;">
    <el-form ref="form" :model="form" :rules="rules" label-width="100px">
      <el-divider>公司信息</el-divider>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="名称" prop="name">
            <el-input v-model="form.name" placeholder="请输入名称"/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="税号" prop="taxId">
            <el-input v-model="form.taxId" placeholder="请输入税号"/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="信用代码" prop="creditId">
            <el-input v-model="form.creditId" placeholder="请输入信用代码"/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="注册资金" prop="registerCapital">
            <el-input v-model="form.registerCapital" placeholder="请输入注册资金"/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="24">
          <el-form-item label="注册地址" prop="registerAddress">
            <el-input v-model="form.registerAddress" type="textarea" placeholder="请输入内容"/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="收款人" prop="collectionName">
            <el-input v-model="form.collectionName" placeholder="请输入收款人"/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="收款账户" prop="collectionAccount">
            <el-input v-model="form.collectionAccount" placeholder="请输入收款账户"/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="开户行名称" prop="bankName">
            <el-input v-model="form.bankName" placeholder="请输入开户行名称"/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="邮箱" prop="email">
            <el-input v-model="form.email" placeholder="请输入邮箱"/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="业务联系人" prop="businessContract">
            <el-input v-model="form.businessContract" placeholder="请输入业务联系人"/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="业务联系电话" prop="businessPrincipal">
            <el-input v-model="form.businessContractTel" placeholder="请输入业务联系电话"/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="业务负责人" prop="businessContract">
            <el-input v-model="form.businessPrincipal" placeholder="请输入业务负责人"/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="业务负责电话" prop="businessPrincipal">
            <el-input v-model="form.businessPrincipalTel" placeholder="请输入业务负责电话"/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="对账联系人" prop="statementContract">
            <el-input v-model="form.statementContract" placeholder="请输入对账联系人"/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="对账联系电话" prop="statementTel">
            <el-input v-model="form.statementTel" placeholder="请输入对账联系电话"/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="传真" prop="fax">
            <el-input v-model="form.fax" placeholder="请输入传真"/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="开票名称" prop="invoiceName">
            <el-input v-model="form.invoiceName" placeholder="请输入开票名称"/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="开票税号" prop="invoiceTaxId">
            <el-input v-model="form.invoiceTaxId" placeholder="请输入开票税号"/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="开票电话" prop="invoiceTel">
            <el-input v-model="form.invoiceTel" placeholder="请输入开票电话"/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="24">
          <el-form-item label="开票地址" prop="invoiceAddress">
            <el-input v-model="form.invoiceAddress" type="textarea" placeholder="请输入内容"/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-divider>图片附件</el-divider>
      <el-row :gutter="20" style="margin-top: 10px">
        <el-col :span="24">
          <image-upload v-model="form.imgUrlList"/>
        </el-col>
      </el-row>
      <el-divider>文件附件</el-divider>
      <el-row :gutter="20" style="margin-top: 10px">
        <el-col :span="24">
          <file-upload v-model="form.fileUrlList"/>
        </el-col>
      </el-row>
    </el-form>
    <div style="display: flex;justify-content: center">
      <el-button type="primary" @click="submitForm">确 定</el-button>
      <el-button @click="cancel">取 消</el-button>
    </div>
  </div>
</template>

<style scoped lang="scss">

</style>

