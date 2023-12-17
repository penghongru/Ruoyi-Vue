<script>
import {getShip_package,updateShip_package,addShip_package} from "@/api/transport/ship_package"
import StoreUnitSelect from "@/components/StoreUnit/StoreUnitSelect.vue";
import PortSelect from "@/components/port/PortSelect.vue";
import ProductSelect from "@/components/Product/ProductSelect.vue";
import ShipOrderSelect from "@/components/ShipOrder/ShipOrderSelect.vue";
import FleetSelect from "@/components/Fleet/FleetSelect.vue";
import ShipPackageTableSelect from "@/components/ShipPackage/ShipPackageTableSelect.vue";
import {pack} from "core-js/internals/ieee754";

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
      getShip_package(this.value).then(res => {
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
      let childPackage = Object.assign({},this.packageInfo)
      childPackage.id = Math.random().toString().slice(-9);
      childPackage.packageNum = this.childCreateDialog.packageNum;
      childPackage.productCount = this.childCreateDialog.productCount;
      childPackage.status = this.childCreateDialog.status;
      childPackage.parentPackageId = this.packageInfo.id;
      this.childPackageList.push(childPackage)
      this.packageInfo.productCount = Number(this.packageInfo.productCount) - childPackage.productCount;
      this.childCreateDialog.open = false;
    },
    saveCreateAction() {
      this.packageInfo.productCount = this.packageInfo.productCount - this.packageInfo.destroyUnit;
      updateShip_package(this.packageInfo).then(res => {
        this.childPackageList.forEach(child => {
          child.id = null;
          addShip_package(child).then(res => {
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
            <el-input-number  v-model="packageInfo.destroyUnit" :max="Number(packageInfo.productCount)"/>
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
      <el-table-column label="编号" align="center" prop="packageNum"/>
      <el-table-column label="商品" align="center" prop="productInfo.name"/>
      <el-table-column label="商品数量" align="center" prop="productCount"/>
      <el-table-column label="天气" align="center" prop="weather"/>
      <el-table-column label="启运港" align="center" prop="shipOrderInfo.startPortInfo.name"/>
      <el-table-column label="目的港" align="center" prop="shipOrderInfo.targetPortInfo.name"/>
      <el-table-column label="装箱日期" align="center" prop="packageDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.packageDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="装箱地点" align="center" prop="packagePortId">
        <template slot-scope="scope">
          <div v-if="scope.row.packagePlaceType === '港口'">
            {{ scope.row.packagePortInfo.name }}
          </div>
          <div v-if="scope.row.packagePlaceType === '仓库'">
            {{ scope.row.packageStoreUnitInfo.name }}
          </div>
        </template>
      </el-table-column>
      <el-table-column label="商船航次" align="center" prop="shipOrderInfo.shipNum"/>
      <el-table-column label="车队" align="center" prop="fleetInfo.name"/>
      <el-table-column label="集装箱状态" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_package_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" fixed="right">
        <template slot-scope="scope">
          <el-row :gutter="20">
            <el-col :span="12">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-document"
                @click="handleShipPackageInspection(scope.row)"
                v-hasPermi="['store:storage:edit']"
              >质检
              </el-button>
            </el-col>
            <el-col :span="12">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-s-order"
                @click="handleShipPackageException(scope.row)"
                v-hasPermi="['store:storage:edit']"
              >异常
              </el-button>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-document"
                @click="handleShipPackageUnload(scope.row)"
                v-hasPermi="['store:storage:edit']"
              >卸船
              </el-button>
            </el-col>
          </el-row>
        </template>
      </el-table-column>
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
              <el-input v-model="childCreateDialog.packageNum" placeholder="请输入子箱编号"/>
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
              <el-input-number v-model="childCreateDialog.productCount" :max="Number(packageInfo.productCount) - Number(packageInfo.destroyUnit)" :min="0"/>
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
