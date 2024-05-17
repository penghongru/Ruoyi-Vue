<template>
  <div>
    <el-form ref="form" :model="form" label-width="100px">
      <el-row :gutter="20">
        <el-col :span="6">
          <el-form-item label="付款账户" prop="paymentAccount">
            <el-input v-model="form.paymentAccount" placeholder="请输入付款账户"/>
          </el-form-item>
        </el-col>
        <el-col :span="6">
          <el-form-item label="付款账户名称" prop="paymentName">
            <el-input v-model="form.paymentName" placeholder="请输入付款账户名称"/>
          </el-form-item>
        </el-col>
        <el-col :span="6">
          <el-form-item label="收款账户" prop="receiveAccount">
            <el-input v-model="form.receiveAccount" placeholder="请输入收款账户"/>
          </el-form-item>
        </el-col>
        <el-col :span="6">
          <el-form-item label="收款账户名称" prop="receiveName">
            <el-input v-model="form.receiveName" placeholder="请输入收款账户名称"/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="6">
          <el-form-item label="金额" prop="amount">
            <el-input v-model="form.amount" placeholder="请输入金额"/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-form-item label="备注">
        <el-input
          v-model="form.remark"
          :rows="3"
          type="textarea"
          placeholder="请输入内容"
        ></el-input>
      </el-form-item>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button type="primary" @click="submitForm" style="margin-left: 88%;margin-top: 20px">确 定</el-button>
      <el-button @click="cancel">取 消</el-button>
    </div>
  </div>
</template>

<script>

import {addAccount_detail, updateAccount_detail} from "@/api/business/account_detail";

export default {
  name: "counterPayment",
  components: {},
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
    counterPaymentData: {
      type: Object,
      default() {
        return {}
      },
    },
  },

  data() {
    return {
      dialog: {
        selectPurchase: false,
        selectStorageOrder: false,
        selectOutboundOrder: false,

      },
      // 表单参数
      form: {},
    };
  },
  created() {
   
  },
  watch: {
    counterPaymentData: {
      handler(newV) {
        console.log('newV', newV)
        this.form = newV
      },
      deep: true,
      immediate: true,
    }
  },
  methods: {
// 表单重置
    reset() {
      this.form = {
        accountDetailId: null,
        paymentAccount: null,
        paymentName: null,
        receiveAccount: null,
        receiveName: null,
        amount: null,
        remark: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      };
      this.resetForm("form");
    },
    setFrom(row) {
      console.log('信息', row)
      //this.form = row

    },
    cancel() {
      this.$emit('close', false)
      this.reset();
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.accountDetailId != null) {
            updateAccount_detail(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.$emit('close', false)
              //this.getList();
            });
          } else {
            addAccount_detail(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.$emit('close', false)
              //this.getList();
            });
          }
        }
      });
    },


  },
}
</script>

<style scoped>

</style>
