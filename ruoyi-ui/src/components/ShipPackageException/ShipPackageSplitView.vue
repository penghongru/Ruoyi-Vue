<script>
import {getShip_package, updateShip_package, addShip_package} from "@/api/transport/ship_package"
import StoreUnitSelect from "@/components/StoreUnit/StoreUnitSelect.vue";
import PortSelect from "@/components/port/PortSelect.vue";
import ProductSelect from "@/components/Product/ProductSelect.vue";
import ShipOrderSelect from "@/components/ShipOrder/ShipOrderSelect.vue";
import FleetSelect from "@/components/Fleet/FleetSelect.vue";
import ShipPackageTableSelect from "@/components/ShipPackage/ShipPackageTableSelect.vue";
import {pack} from "core-js/internals/ieee754";
import {addPackage, getPackage, updatePackage} from "@/api/transport/package";

export default {
  components: {ShipPackageTableSelect, FleetSelect, ShipOrderSelect, ProductSelect, PortSelect, StoreUnitSelect},
  dicts: ['jiayuhua_package_status', 'jiayuhua_transport_panel_destination_type'],
  props: {
    value: {
      type: Number
    }
  },
  data() {
    return {
      childCreateDialog: {
        open: false,
        packageNum: '',
        productCount: 0,
        status: '',

      },
      packageInfo: {
        destroyUnit: 0,
      },
      childPackageList: [],
      ids: [],
    }
  },
  created() {
    this.getPackageInfo()
  },
  methods: {
    pack,
    getPackageInfo() {
      getPackage(this.value).then(res => {
        this.packageInfo = res.data;
        this.packageInfo.destroyUnit = 0;
      })
    },
    handleShowAddPackage() {
      this.childCreateDialog.packageNum = '';
      this.childCreateDialog.productCount = 0;
      this.childCreateDialog.status = '';
      this.childCreateDialog.open = true;
    },
    handleDeletePackage() {
      let childPackageListBak = [];
      this.childPackageList.forEach(child => {
        if (this.ids.indexOf(child.id) === -1) {
          childPackageListBak.push(child)
        } else {
          this.packageInfo.productCount = Number(this.packageInfo.productCount) + Number(child.productCount)
        }
      })
      this.childPackageList = childPackageListBak;
    },
    handlePackageSelectionChange(selection) {
      this.ids = selection.map(item => item.id);
    },
    handleCreateChildPackage() {
      let childPackage = Object.assign({}, this.packageInfo)
      childPackage.id = Math.random().toString().slice(-9);
      childPackage.num = this.childCreateDialog.num;
      childPackage.productCount = this.childCreateDialog.productCount;
      childPackage.status = this.childCreateDialog.status;
      childPackage.parentPackageId = this.packageInfo.id;
      childPackage.startPortChargeFee = null;
      childPackage.startPortBillFee = null;
      childPackage.startPortOrderFee = null;
      childPackage.startPortInvoiceFee = null;
      childPackage.startPortPoundFee = null;
      childPackage.startPortDelayFee = null;
      childPackage.startPortWashFee = null;
      childPackage.startPortFixFee = null;
      childPackage.startPortExtFee = null;
      childPackage.targetPortId = null;
      childPackage.targetPortChargeFee = null;
      childPackage.targetPortBillFee = null;
      childPackage.targetPortOrderFee = null;
      childPackage.targetPortInvoiceFee = null;
      childPackage.targetPortPoundFee = null;
      childPackage.targetPortDelayFee = null;
      childPackage.targetPortWashFee = null;
      childPackage.targetPortFixFee = null;
      childPackage.targetPortReturnFee = null;
      childPackage.targetPortThcFee = null;
      childPackage.targetPortInfoFee = null;
      childPackage.targetPortExtFee = null;
      this.childPackageList.push(childPackage)
      this.packageInfo.productCount = Number(this.packageInfo.productCount) - childPackage.productCount;
      this.childCreateDialog.open = false;
    },
    saveCreateAction() {
      this.packageInfo.productCount = this.packageInfo.productCount - this.packageInfo.destroyUnit;
      updatePackage(this.packageInfo).then(res => {
        this.childPackageList.forEach(child => {
          child.id = null;
          addPackage(child).then(res => {
            this.$modal.msgSuccess("拆箱成功");
          })
        })
      })
      this.$emit("childCreateResponse");
    },
  }

}

</script>

<template>
  <div class="app-container">
    <el-form ref="form" :model="packageInfo" label-width="120px">
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="集装箱编号" prop="packageNum">
            <el-input v-model="packageInfo.packageNum" placeholder="请输入集装箱编号" :disabled="true"/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="天气" prop="weather">
            <el-input v-model="packageInfo.weather" placeholder="请输入天气" :disabled="true"/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="商品" prop="productId">
            <product-select v-model="packageInfo.productId" :disable="true"/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="商品数量" prop="productCount">
            <el-input v-model="packageInfo.productCount" placeholder="请输入商品数量" type="number" :disabled="true"/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="装箱点类型" prop="packagePlaceType">
            <el-select v-model="packageInfo.packagePlaceType" placeholder="请选择装箱点类型" :disabled="true">
              <el-option
                v-for="dict in dict.type.jiayuhua_transport_panel_destination_type"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              ></el-option>
            </el-select>
          </el-form-item>
        </el-col>
        <el-col v-if="packageInfo.packagePlaceType === '港口'" :span="12">
          <el-form-item label="装箱港口" prop="packagePortId">
            <port-select v-model="packageInfo.packagePortId" :disable="true"/>
          </el-form-item>
        </el-col>
        <el-col v-if="packageInfo.packagePlaceType === '仓库'" :span="12">
          <el-form-item label="装箱仓库" prop="packageStorageId">
            <store-unit-select v-model="packageInfo.packageStorageId" :disable="true"/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="装箱日期" prop="packageDate">
            <el-date-picker clearable :disabled="true"
                            v-model="packageInfo.packageDate"
                            type="date"
                            value-format="yyyy-MM-dd"
                            placeholder="请选择装箱日期">
            </el-date-picker>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="装箱地点" prop="packagePlace">
            <el-input v-model="packageInfo.packagePlace" placeholder="请输入装箱地点" :disabled="true"/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="商船预定" prop="shipOrderId">
            <ship-order-select v-model="packageInfo.shipOrderId" :disable="true"/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="车队" prop="fleetId">
            <fleet-select v-model="packageInfo.fleetId" :disable="true"/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="集装箱状态" prop="status">
            <el-select v-model="packageInfo.status" placeholder="请选择集装箱状态">
              <el-option
                v-for="dict in dict.type.jiayuhua_package_status"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              ></el-option>
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="损失商品数量" prop="destroyUnit">
            <el-input-number v-model="packageInfo.destroyUnit" :max="Number(packageInfo.productCount)"/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="24">
          <el-form-item label="备注" prop="remark">
            <el-input v-model="packageInfo.remark" placeholder="请输入备注" type="textarea"/>
          </el-form-item>
        </el-col>
      </el-row>
    </el-form>
    <el-divider>拆出子箱</el-divider>
    <el-row :gutter="20" style="margin-bottom: 10px">
      <el-col :span="1.5">
        <el-button type="primary" @click="handleShowAddPackage">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" @click="handleDeletePackage">删除</el-button>
      </el-col>
    </el-row>
    <el-table :data="childPackageList" @selection-change="handlePackageSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="集装箱编号" align="center" prop="num"/>
      <el-table-column label="天气" align="center" prop="weather"/>
      <el-table-column label="集装箱状态" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_package_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="商品" align="center" prop="productInfo.name"/>
      <el-table-column label="商品数量" align="center" prop="productCount"/>
      <el-table-column label="商品开票价" align="center" prop="productInvoicePrice"/>
      <el-table-column label="出库单" align="center" prop="outboundInfo.num"/>
      <el-table-column label="质检封号" align="center" prop="inspectSealNum.voyage"/>
      <el-table-column label="启运仓库" align="center" prop="startStoreInfo.name"/>
      <el-table-column label="船名航次" align="center" prop="seaTransportInfo.name"/>
      <el-table-column label="启运仓陆运" align="center" prop="startLandTransportInfo.num"/>
      <el-table-column label="目的港口" align="center" prop="targetPortInfo.name"/>
      <el-table-column label="目的仓库" align="center" prop="targetStoreInfo.name"/>
      <el-table-column label="目的仓陆运" align="center" prop="targetLandTransportInfo.num"/>
      <el-table-column label="入库单" align="center" prop="storageInfo.num"/>
    </el-table>
    <el-row :gutter="20">
      <el-col :span="1.5" :offset="22" style="margin-top: 10px">
        <el-button type="primary" @click="saveCreateAction">确定</el-button>
      </el-col>
    </el-row>

    <el-dialog title="创建子箱" :visible.sync="childCreateDialog.open" width="40vw" append-to-body>
      <el-form ref="form" :model="childCreateDialog" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="子箱编号">
              <el-input v-model="childCreateDialog.num" placeholder="请输入子箱编号"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="集装箱状态" prop="status">
              <el-select v-model="childCreateDialog.status" placeholder="请选择集装箱状态" clearable>
                <el-option
                  v-for="dict in dict.type.jiayuhua_package_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="商品" prop="productId">
              <product-select v-model="packageInfo.productId" :disable="true"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="商品数量" prop="productCount">
              <el-input-number v-model="childCreateDialog.productCount"
                               :max="Number(packageInfo.productCount) - Number(packageInfo.destroyUnit)" :min="0"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="1.5" :offset="22">
            <el-button type="info" @click="handleCreateChildPackage">创建</el-button>
          </el-col>
        </el-row>
      </el-form>
    </el-dialog>

  </div>

</template>

<style scoped lang="scss">

</style>
