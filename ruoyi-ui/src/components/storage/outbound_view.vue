<template>

  <!-- 添加或修改出库对话框 -->
  <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
    <el-form ref="form" :model="form" :rules="rules" label-width="100px">
      <el-row :gutter="20">
        <el-col :span="6">
          <el-form-item label="出库单号" prop="outboundNo">
            <el-input v-model="form.outboundNo" placeholder="为空时自动生成" readonly/>
          </el-form-item>
        </el-col>
        <el-col :span="6">
          <el-form-item label="箱号" prop="packageNo">
            <el-input v-model="form.packageNo" placeholder="请输入箱号" readonly/>
          </el-form-item>
        </el-col>
        <el-col :span="6">
          <el-form-item label="重量" prop="weight">
            <el-input v-model="form.weight" placeholder="请输入重量" readonly/>
          </el-form-item>
        </el-col>
        <el-col :span="6">
          <el-form-item label="发货方式" prop="deliveryType">
            <el-select v-model="form.deliveryType" placeholder="请选择发货方式" disabled>
              <el-option
                v-for="dict in dict.type.ym_out_delivery_method"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              ></el-option>
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="6">
          <el-form-item label="仓库" prop="storehouseName">
            <div>
              <el-input v-model="form.storehouseName" placeholder="请选择仓库" readonly/>
            </div>
          </el-form-item>
        </el-col>
        <el-col :span="6">
          <el-form-item label="负责人" prop="responseName">
            <div>
              <el-input v-model="form.responseName" placeholder="请选择负责人" readonly/>
            </div>
          </el-form-item>
        </el-col>
        <el-col :span="6">
          <el-form-item label="店铺" prop="storeName">
            <div @click="onStoreSelectClick(form)">
              <el-input v-model="form.storeName" placeholder="请选择店铺" readonly/>
            </div>
          </el-form-item>
        </el-col>
        <el-col :span="6">
          <el-form-item label="出库日期" prop="outboundDate">
            <el-date-picker clearable
                            v-model="form.outboundDate"
                            type="date"
                            disabled
                            value-format="yyyy-MM-dd"
                            placeholder="请选择出库日期">
            </el-date-picker>
          </el-form-item>
        </el-col>
        <el-col :span="24">
          <el-form-item label="备注" prop="remark">
            <el-input v-model="form.remark" type="textarea" placeholder="请输入内容" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-divider content-position="center">出库详情信息</el-divider>
      <el-table :data="outboundDetailList" :row-class-name="rowOutboundDetailIndex" ref="outboundDetail">
        <el-table-column type="selection" width="50" align="center"/>
        <el-table-column label="序号" align="center" prop="index" width="50"/>
        <el-table-column label="店铺SKU" prop="storeSku" width="150">
          <template slot-scope="scope">
            <el-input v-model="scope.row.storeSku" placeholder="请输入店铺SKU" readonly/>
          </template>
        </el-table-column>
        <el-table-column label="sku" prop="sku" width="150">
          <template slot-scope="scope">
            <el-input v-model="scope.row.sku" placeholder="请输入sku" readonly/>
          </template>
        </el-table-column>
        <el-table-column label="商品编号" prop="productNo" width="150">
          <template slot-scope="scope">
            <el-input v-model="scope.row.productNo" placeholder="请输入商品编号" readonly/>
          </template>
        </el-table-column>
        <el-table-column label="单价" prop="unitPrice" width="250">
          <template slot-scope="scope">
            <el-input-number v-model="scope.row.unitPrice" placeholder="请输入单价" disabled/>
          </template>
        </el-table-column>
        <el-table-column label="数量" prop="count" width="250">
          <template slot-scope="scope">
            <el-input-number v-model="scope.row.count" placeholder="请输入数量" disabled/>
          </template>
        </el-table-column>
      </el-table>
    </el-form>
  </el-dialog>
</template>
<script>
export default {
  props: {},
  dicts: ['ym_out_delivery_method'],
  data() {
    return {
      // 弹出层标题
      title: "",
      open: false,
      form: {},
      outboundDetailList: []
    }
  },
  methods: {
    viewOpen() {
      this.open = true;
    },
    viewClose() {
      this.open = false;
    },
    setForm(data) {
      this.form = data;
    },
    setList(list) {
      this.outboundDetailList = list;
    },
    rowOutboundDetailIndex({row, rowIndex}) {
      row.index = rowIndex + 1;
    },
  }
}

</script>

<style scoped lang="scss">

</style>
