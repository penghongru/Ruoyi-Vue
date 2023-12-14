<script>
import {listShip_package} from "@/api/transport/ship_package";
import TransportPanelSelect from "@/components/TransportPanel/TransportPanelSelect.vue";
import UserSelect from "@/components/SysUser/UserSelect.vue";
import ProductSelect from "@/components/Product/ProductSelect.vue";
import ShipOrderSelect from "@/components/ShipOrder/ShipOrderSelect.vue";
import FleetSelect from "@/components/Fleet/FleetSelect.vue";
import PortSelect from "@/components/port/PortSelect.vue";
import StoreUnitSelect from "@/components/StoreUnit/StoreUnitSelect.vue";
export default {
  dicts: ['jiayuhua_package_status', 'jiayuhua_transport_panel_destination_type'],
  components: {
    StoreUnitSelect,
    PortSelect,
    FleetSelect,
    ShipOrderSelect,
    ProductSelect,
    UserSelect, TransportPanelSelect},
  props: {
    value: {
      type: Number
    },
    disable: {
      type: Boolean,
      default: false,
    },
    packageList: {
      type: Array,
    }
  },
  watch:{
    value(data) {
      if (data === null) {
        this.selectDataLabel = null;
        return;
      }
      listShip_package({}).then(res => {
        this.dataList = res.rows;
        this.dataList.forEach(data => {
          if (data.id === this.value) {
            this.selectDataLabel = data.packageNum;
          }
        })
      })
    }
  },
  created() {
    listShip_package({}).then(res => {
      this.dataList = res.rows;
      this.dataList.forEach(data => {
        if (data.id === this.value) {
          this.selectDataLabel = data.packageNum;
        }
      })
    })
  },
  data() {
    return {
      selectDataLabel: '',
      dataList: [],
      // 总条数
      total: 0,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        packageNum: null,
        parentPackageId: null,
        productId: null,
        productCount: null,
        weather: null,
        packageDate: null,
        packagePlaceType: null,
        packagePortId: null,
        packageStorageId: null,
        packagePlace: null,
        shipOrderId: null,
        fleetId: null,
        status: null,
      },
    }
  },
  methods: {
    /** 查询集装箱列表 */
    getList() {
      this.loading = true;
      listShip_package(this.queryParams).then(response => {
        this.ship_packageList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        id: null,
        packageNum: null,
        parentPackageId: null,
        productId: null,
        productCount: null,
        weather: null,
        packageDate: null,
        packagePlaceType: null,
        packagePortId: null,
        packageStorageId: null,
        packagePlace: null,
        shipOrderId: null,
        fleetId: null,
        status: null,
        remark: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      };
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    getDataList(query) {
      listShip_package(query).then(res => {
        this.dataList = res.rows;
      })
    },
    handleSelectionChange(selection){
      this.packageList.slice(0,this.packageList.length)
      selection.forEach(packageInfo => {
        this.packageList.push(packageInfo)
      })
    },
    onSelectChange(data) {
      this.selectDataLabel = data;
      var selectData = {};
      this.dataList.forEach(data => {
        if (this.selectDataLabel === data.packageNum) {
          selectData = data;
        }
      })
      this.$emit('change', selectData)
      this.$emit('input',selectData.id)
    },
    clear(){
      this.dataFilter('')
    }
  }
}
</script>

<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" label-width="100px">
      <el-form-item label="编号" prop="packageNum">
        <el-input
          v-model="queryParams.packageNum"
          placeholder="请输入集装箱编号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="商品" prop="productId">
        <product-select v-model="queryParams.productId"/>
      </el-form-item>
      <el-form-item label="装箱点类型" prop="packagePlaceType">
        <el-select v-model="queryParams.packagePlaceType" placeholder="请选择装箱点类型" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_transport_panel_destination_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item v-if="queryParams.packagePlaceType === '港口'" label="装箱港口" prop="packagePortId">
        <port-select v-model="queryParams.packagePortId"/>
      </el-form-item>
      <el-form-item v-if="queryParams.packagePlaceType === '仓库'" label="装箱仓库" prop="packageStorageId">
        <store-unit-select v-model="queryParams.packageStorageId"/>
      </el-form-item>
      <el-form-item label="商船预定" prop="shipOrderId">
        <ship-order-select v-model="queryParams.shipOrderId"/>
      </el-form-item>
      <el-form-item label="车队" prop="fleetId">
        <fleet-select v-model="queryParams.fleetId"/>
      </el-form-item>
      <el-form-item label="集装箱状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择集装箱状态" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_package_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-table ref="dataTable" :data="dataList"  @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="编号" align="center" prop="packageNum" />
      <el-table-column label="商品" align="center" prop="productInfo.name" />
      <el-table-column label="商品数量" align="center" prop="productCount" />
      <el-table-column label="天气" align="center" prop="weather" />
      <el-table-column label="启运港" align="center" prop="shipOrderInfo.startPortInfo.name" />
      <el-table-column label="目的港" align="center" prop="shipOrderInfo.targetPortInfo.name" />
      <el-table-column label="装箱日期" align="center" prop="packageDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.packageDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="装箱地点" align="center" prop="packagePortId" >
        <template slot-scope="scope">
          <div v-if="scope.row.packagePlaceType === '港口'">
            {{scope.row.packagePortInfo.name}}
          </div>
          <div  v-if="scope.row.packagePlaceType === '仓库'">
            {{scope.row.packageStoreUnitInfo.name}}
          </div>
        </template>
      </el-table-column>
      <el-table-column label="商船航次" align="center" prop="shipOrderInfo.shipNum" />
      <el-table-column label="车队" align="center" prop="fleetInfo.name" />
      <el-table-column label="集装箱状态" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_package_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark" />
    </el-table>
  </div>
</template>

<style scoped lang="scss">

</style>
