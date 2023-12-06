<script>
import ScrollPane from "@/layout/components/TagsView/ScrollPane.vue";

export default {
  components: {ScrollPane},
  props: {
    companyInfo: {
      type: Object
    },
  },
  data() {
    return {
      basic: process.env.VUE_APP_BASE_API,
      form: this.companyInfo,
    }
  },
  created() {
    console.log('companyInfo',this.form)
  },
  methods: {
    downloadFile(row){
      this.$download.resource(row.url);
    }
  }
}

</script>

<template>
  <div style="width: 100%;height: 100%">
    <el-form ref="form" :model="form" label-width="100px">
      <el-divider />
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="名称" prop="name">
            <el-input v-model="form.name" readonly />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="税号" prop="taxId">
            <el-input v-model="form.taxId" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="信用代码" prop="creditId">
            <el-input v-model="form.creditId" readonly/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="注册资金" prop="registerCapital">
            <el-input v-model="form.registerCapital" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="24">
          <el-form-item label="注册地址" prop="registerAddress">
            <el-input v-model="form.registerAddress" type="textarea" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="收款人" prop="collectionName">
            <el-input v-model="form.collectionName" readonly/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="收款账户" prop="collectionAccount">
            <el-input v-model="form.collectionAccount" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="开户行名称" prop="bankName">
            <el-input v-model="form.bankName" readonly/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="邮箱" prop="email">
            <el-input v-model="form.email" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="业务联系人" prop="businessContract">
            <el-input v-model="form.businessContract" readonly/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="业务联系电话" prop="businessPrincipal">
            <el-input v-model="form.businessContractTel" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="业务负责人" prop="businessContract">
            <el-input v-model="form.businessPrincipal" readonly/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="业务负责电话" prop="businessPrincipal">
            <el-input v-model="form.businessPrincipalTel" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="对账联系人" prop="statementContract">
            <el-input v-model="form.statementContract" readonly/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="对账联系电话" prop="statementTel">
            <el-input v-model="form.statementTel" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="传真" prop="fax">
            <el-input v-model="form.fax" readonly/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="开票名称" prop="invoiceName">
            <el-input v-model="form.invoiceName" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="开票税号" prop="invoiceTaxId">
            <el-input v-model="form.invoiceTaxId" readonly/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="开票电话" prop="invoiceTel">
            <el-input v-model="form.invoiceTel" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="24">
          <el-form-item label="开票地址" prop="invoiceAddress">
            <el-input v-model="form.invoiceAddress" type="textarea" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-divider />
      <el-row :gutter="20">
        <el-col :span="8">
          <div style="font-weight: bold;font-size: 16px;color: rgb(105,100,100);">图片附件:多图点击打开左右切换展示</div>
        </el-col>
        <el-col :span="16">
          <div style="font-weight: bold;font-size: 16px;color: rgb(105,100,100);">文件附件:</div>
        </el-col>
      </el-row>
      <el-row :gutter="20" style="margin-top: 10px">
        <el-col :span="8">
          <image-preview :src="form.imgUrlList" style="width: 10vw;height: 10vw"/>
        </el-col>
        <el-col :span="16">
          <el-table :data="form.fileList">
            <el-table-column label="文件名称" align="center" prop="name" >
              <template slot-scope="scope">
                <div style="color: #4AB7BD;cursor: pointer" @click="downloadFile(scope.row)">{{scope.row.name}}</div>
              </template>
            </el-table-column>
            <el-table-column label="类型" align="center" prop="type" />
            <el-table-column label="创建者" align="center" prop="createBy" />
            <el-table-column label="创建时间" align="center" prop="createTime" width="180">
              <template slot-scope="scope">
                <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d}') }}</span>
              </template>
            </el-table-column>
            <el-table-column label="更新者" align="center" prop="updateBy" />
            <el-table-column label="更新时间" align="center" prop="updateTime" width="180">
              <template slot-scope="scope">
                <span>{{ parseTime(scope.row.updateTime, '{y}-{m}-{d}') }}</span>
              </template>
            </el-table-column>
          </el-table>
        </el-col>
      </el-row>
    </el-form>

  </div>
</template>

<style scoped lang="scss">

</style>
