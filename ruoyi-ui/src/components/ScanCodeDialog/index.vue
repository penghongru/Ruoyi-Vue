<template>
  <el-dialog title="条形码录入" :visible.sync="scanProductDialog.open" width="40vw" append-to-body>
    <el-input type="textarea" v-model="scanProductDialog.code"
              :autosize="{ minRows: 2, maxRows: 40}"
              placeholder="将光标选中此处后开始条码录入"/>
    <div slot="footer" class="dialog-footer">
      <el-button type="primary" @click="analysisScanCode">确 定</el-button>
      <el-button @click="onScanCodeCancel">取 消</el-button>
    </div>
  </el-dialog>
</template>
<script>
import {listProduct} from "@/api/doc/product";

export default {
  name: "ScanCodeDialog",
  data() {
    return {
      scanProductDialog: {
        code: '',
        open: false,
      },
      originDataList: [],
    }
  },
  methods: {
    analysisScanCode() {
      let codeList = this.scanProductDialog.code.split('\n');
      let map = new Map();
      codeList.forEach((item) => {
        map.set(item, (map.get(item) || 0) + 1);
      })
      for (let [key, value] of map.entries()) {
        if (key === null || key.trim() === '') {
          continue;
        }
        listProduct({
          jan: key
        }).then(res => {
          let product = res.rows[0];
          if (product !== null && product !== undefined) {
            product.count = value;
            product.preOutCount = value;
            product.productId = product.id;
            product.id = null;
            let exist = false;
            for (let item of this.originDataList) {
              if (item.jan === product.jan) {
                item.count += product.count;
                item.preOutCount += product.preOutCount;
                exist = true;
              }
            }
            if (!exist) {
              this.originDataList.push(product);
            }
          }
        })
      }
      this.scanProductDialog.open = false;
    },
    startScanProduct(originDataList) {
      this.scanProductDialog.code = '';
      this.originDataList = originDataList;
      this.scanProductDialog.open = true;
    },
    onScanCodeCancel() {
      this.scanProductDialog.open = false;
    },
  }
}
</script>

<style scoped lang="scss">

</style>
