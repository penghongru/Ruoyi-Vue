<template>
  <div>
    <el-dialog title="条形码录入" :visible.sync="scanProductDialog.open" width="50vw" append-to-body>
      <el-input type="textarea" v-model="scanProductDialog.code"
                :autosize="{ minRows: 2, maxRows: 40}"
                placeholder="将光标选中此处后开始条码录入"/>
      <el-row :gutter="20" v-if="outStoreJan.length > 0" style="margin-top: 20px">
        <el-col :span="24" style="color: orangered">以下JAN不在选中店铺中,其余JAN已导入,请确认后点击条形码录入弹窗右上角X手动关闭</el-col>
        <template v-for="(item,index) in outStoreJan">
          <el-col :span="6" style="margin-top: 10px;color: indianred">{{ item }}</el-col>
        </template>
      </el-row>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="analysisScanCode">确 定</el-button>
        <el-button @click="onScanCodeCancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>
<script>
import {listProduct} from "@/api/doc/product";
import {getStore} from "@/api/doc/store";

export default {
  name: "ScanCodeDialog",
  props: {
    storeId: {
      type: Number,
      default: null,
    },
  },
  data() {
    return {
      scanProductDialog: {
        code: '',
        open: false,
      },
      originDataList: [],
      outStoreJan: [],
      mergeCallback: null, // 合并回调函数
    }
  },
  methods: {
    async analysisScanCode() {
      let codeList = this.scanProductDialog.code.split('\n');
      let map = new Map();
      codeList.forEach((item) => {
        map.set(item, (map.get(item) || 0) + 1);
      })
      let storeProductIds = [];
      if (this.storeId !== null && this.storeId !== undefined) {
        let storehouseRes = await getStore(this.storeId)
        storeProductIds = storehouseRes.data.storeProductList.map(item => item.productId);
      }
      console.log('storeProductIds', storeProductIds)

      const scannedProducts = []; // 收集扫描到的产品

      for (let [key, value] of map.entries()) {
        if (key === null || key.trim() === '') {
          continue;
        }
        let productList = await listProduct({jan: key});
        let product = productList.rows[0];
        if (product !== null && product !== undefined) {
          console.log(product.id)
          if (storeProductIds.length > 0 && storeProductIds.indexOf(product.id) < 0) {
            this.outStoreJan.push(key);
            continue;
          }
          product.count = value;
          product.preOutCount = value;
          product.productId = product.id;
          product.id = null;

          // 如果有合并回调函数，收集产品而不是直接添加到originDataList
          if (this.mergeCallback) {
            scannedProducts.push(product);
          } else {
            // 原有逻辑：直接合并到originDataList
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
        }
      }

      // 如果有合并回调函数，调用它处理扫描到的产品
      if (this.mergeCallback && scannedProducts.length > 0) {
        this.mergeCallback(scannedProducts);
      }

      if (this.outStoreJan.length > 0) {
        this.$modal.msgWarning('当前输入的JAN中存在不属于指定店铺的商品, 请确认后点击条形码录入弹窗右上角X手动关闭');
      } else {
        this.scanProductDialog.open = false;
      }
    },
    startScanProduct(originDataList, mergeCallback = null) {
      this.scanProductDialog.code = '';
      this.originDataList = originDataList;
      this.mergeCallback = mergeCallback;
      this.outStoreJan = []; // 重置错误JAN列表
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
