<template>

  <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
    <el-form ref="form" :model="form" label-width="100px">
      <el-row :gutter="20">
        <el-col :span="6">
          <el-form-item label="入库单号" prop="storageNo">
            <el-input v-model="form.storageNo" placeholder="为空时自动生成" readonly/>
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
          <el-form-item label="供应商" prop="supplierName">
            <div>
              <el-input v-model="form.supplierName" placeholder="请选择供应商" readonly/>
            </div>
          </el-form-item>
        </el-col>
        <el-col :span="6">
          <el-form-item label="入库日期" prop="storageDate">
            <el-date-picker clearable
                            v-model="form.storageDate"
                            type="date"
                            disabled
                            value-format="yyyy-MM-dd"
                            placeholder="请选择入库日期">
            </el-date-picker>
          </el-form-item>
        </el-col>
        <el-col :span="24">
          <el-form-item label="备注" prop="remark">
            <el-input v-model="form.remark" type="textarea" placeholder="请输入内容" readonly/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-divider content-position="center">入库详情信息</el-divider>
      <el-table :data="storageDetailList" :row-class-name="rowStorageDetailIndex" ref="storageDetail">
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
  data() {
    return {
      // 弹出层标题
      title: "",
      open: false,
      form: {},
      storageDetailList: []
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
      this.storageDetailList = list;
    },
    rowStorageDetailIndex({row, rowIndex}) {
      row.index = rowIndex + 1;
    },
  }
}
</script>

<style scoped lang="scss">

</style>
