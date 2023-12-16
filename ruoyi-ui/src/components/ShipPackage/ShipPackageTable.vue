<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="100px">
      <el-form-item label="编号" prop="packageNum">
        <el-input
          v-model="queryParams.packageNum"
          placeholder="请输入集装箱编号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="父箱" prop="parentPackageId">
        <ship-package-select v-model="queryParams.parentPackageId"/>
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
      <el-form-item label="商船预定" prop="shipOrderId" v-if="!dialog">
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

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['transport:ship_package:add']"
        >新增
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['transport:ship_package:edit']"
        >修改
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['transport:ship_package:remove']"
        >删除
        </el-button>
      </el-col>
      <el-col :span="1.5" v-if="false">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['transport:ship_package:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="ship_packageList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="编号" align="center" prop="packageNum"/>
      <el-table-column label="父箱" align="center" prop="parentPackageInfo.packageNum">

        <template slot-scope="scope">
          {{ scope.row.parentPackageInfo !== null ? scope.row.parentPackageInfo.packageNum : '无' }}
        </template>
      </el-table-column>
      <el-table-column label="子箱" align="center" prop="packageNum">
        <template slot-scope="scope">
          <el-button type="primary">
            {{ scope.row.childPackageList !== null && scope.row.childPackageList.length > 0 ? scope.row.childPackageList.length : 0 }}
          </el-button>
        </template>
      </el-table-column>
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
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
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
            <el-col :span="12">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-document"
                @click="handleShipPackageFee(scope.row)"
                v-hasPermi="['store:storage:edit']"
              >费用
              </el-button>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="handleUpdate(scope.row)"
                v-hasPermi="['store:storage:edit']"
              >修改
              </el-button>
            </el-col>
            <el-col :span="12">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-delete"
                @click="handleDelete(scope.row)"
                v-hasPermi="['store:storage:remove']"
              >删除
              </el-button>
            </el-col>
          </el-row>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改集装箱对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="40vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="120px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="集装箱编号" prop="packageNum">
              <el-input v-model="form.packageNum" placeholder="请输入集装箱编号"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="天气" prop="weather">
              <el-input v-model="form.weather" placeholder="请输入天气"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="商品" prop="productId">
              <product-select v-model="form.productId"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="商品数量" prop="productCount">
              <el-input v-model="form.productCount" placeholder="请输入商品数量" type="number"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="装箱点类型" prop="packagePlaceType">
              <el-select v-model="form.packagePlaceType" placeholder="请选择装箱点类型">
                <el-option
                  v-for="dict in dict.type.jiayuhua_transport_panel_destination_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col v-if="form.packagePlaceType === '港口'" :span="12">
            <el-form-item label="装箱港口" prop="packagePortId">
              <port-select v-model="form.packagePortId"/>
            </el-form-item>
          </el-col>
          <el-col v-if="form.packagePlaceType === '仓库'" :span="12">
            <el-form-item label="装箱仓库" prop="packageStorageId">
              <store-unit-select v-model="form.packageStorageId"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="装箱日期" prop="packageDate">
              <el-date-picker clearable
                              v-model="form.packageDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择装箱日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="装箱地点" prop="packagePlace">
              <el-input v-model="form.packagePlace" placeholder="请输入装箱地点"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="商船预定" prop="shipOrderId">
              <ship-order-select v-model="form.shipOrderId" :disable="dialog"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="车队" prop="fleetId">
              <fleet-select v-model="form.fleetId"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="港磅编号" prop="portPoundNum">
              <el-input v-model="form.portPoundNum" placeholder="请输入港磅编号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="港磅称重日期" prop="portPoundDate">
              <el-date-picker clearable
                              v-model="form.portPoundDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择港磅称重日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="港磅重量" prop="portPoundWeight">
              <el-input v-model="form.portPoundWeight" placeholder="请输入港磅重量" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="港磅负责人" prop="portPoundPrincipal">
              <user-select v-model="form.portPoundPrincipal"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="库磅编号" prop="storePoundNum">
              <el-input v-model="form.storePoundNum" placeholder="请输入库磅编号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="库磅称重日期" prop="storePoundDate">
              <el-date-picker clearable
                              v-model="form.storePoundDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择库磅称重日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="库磅重量" prop="storePoundWeight">
              <el-input v-model="form.storePoundWeight" placeholder="请输入库磅重量" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="库磅负责人" prop="storePoundPrincipal">
              <user-select v-model="form.storePoundPrincipal"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="集装箱状态" prop="status">
              <el-select v-model="form.status" placeholder="请选择集装箱状态">
                <el-option
                  v-for="dict in dict.type.jiayuhua_package_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" placeholder="请输入备注" type="textarea"/>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <!-- 集装箱质检对话框 -->
    <el-dialog :title="shipPackageInspection.title" :visible.sync="shipPackageInspection.open" width="70vw"
               append-to-body>
      <div style="width: 100%;height: 100%">
        <ship-package-inspection-table v-model="shipPackageInspection.shipPackageId" :dialog="true"/>
      </div>
    </el-dialog>
    <!-- 集装箱异常对话框 -->
    <el-dialog :title="shipPackageException.title" :visible.sync="shipPackageException.open" width="60vw"
               append-to-body>
      <div style="width: 100%;height: 100%">
        <ship-package-exception-table v-model="shipPackageException.shipPackageId" :dialog="true"/>
      </div>
    </el-dialog>
    <!-- 集装箱卸船对话框 -->
    <el-dialog :title="shipPackageUnload.title" :visible.sync="shipPackageUnload.open" width="60vw"
               append-to-body>
      <div style="width: 100%;height: 100%">
        <ship-unload-table v-model="shipPackageUnload.shipPackageId" :dialog="true"/>
      </div>
    </el-dialog>
    <!-- 集装箱费用对话框 -->
    <el-dialog :title="shipPackageFee.title" :visible.sync="shipPackageFee.open" width="60vw"
               append-to-body>
      <div style="width: 100%;height: 100%">
        <ship-package-fee-table v-model="shipPackageFee.shipPackageId" :dialog="true"/>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  listShip_package,
  getShip_package,
  delShip_package,
  addShip_package,
  updateShip_package
} from "@/api/transport/ship_package";
import ProductSelect from "@/components/Product/ProductSelect.vue";
import PortSelect from "@/components/port/PortSelect.vue";
import StoreUnitSelect from "@/components/StoreUnit/StoreUnitSelect.vue";
import ShipOrderSelect from "@/components/ShipOrder/ShipOrderSelect.vue";
import FleetSelect from "@/components/Fleet/FleetSelect.vue";
import ShipPackageInspectionTable from "@/components/ShipPackageInspection/ShipPackageInspectionTable.vue";
import ShipPackageExceptionTable from "@/components/ShipPackageException/ShipPackageExceptionTable.vue";
import ShipUnloadTable from "@/components/ShipUnload/ShipUnloadTable.vue";
import ShipPackageSelect from "@/components/ShipPackage/ShipPackageSelect.vue";
import ShipPackageFeeTable from "@/components/ShipPackageFee/ShipPackageFeeTable.vue";
import UserSelect from "@/components/SysUser/UserSelect.vue";

export default {
  props: {
    value: {
      type: Number
    },
    dialog: {
      type: Boolean,
      default: false,
    }
  },
  components: {
    UserSelect,
    ShipPackageFeeTable,
    ShipPackageSelect,
    ShipUnloadTable,
    ShipPackageExceptionTable,
    ShipPackageInspectionTable,
    FleetSelect, ShipOrderSelect, StoreUnitSelect, PortSelect, ProductSelect
  },
  dicts: ['jiayuhua_package_status', 'jiayuhua_transport_panel_destination_type'],
  data() {
    return {
      shipPackageFee : {
        open: false,
        shipPackageId: '',
        title: '',
      },
      shipPackageInspection: {
        open: false,
        shipPackageId: '',
        title: '',
      },
      shipPackageException: {
        open: false,
        shipPackageId: '',
        title: '',
      },
      shipPackageUnload: {
        open: false,
        shipPackageId: '',
        title: '',
      },
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 集装箱表格数据
      ship_packageList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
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
        shipOrderId: this.value,
        fleetId: null,
        status: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {}
    };
  },
  created() {
    this.getList();
  },
  methods: {
    handleShipPackageFee(row) {
      this.shipPackageFee.open = true;
      this.shipPackageFee.shipPackageId = row.id;
      this.shipPackageFee.title = "集装箱费用信息"
    },
    handleShipPackageInspection(row) {
      this.shipPackageInspection.open = true;
      this.shipPackageInspection.shipPackageId = row.id;
      this.shipPackageInspection.title = "集装箱质检信息"
    },
    handleShipPackageException(row) {
      this.shipPackageException.open = true;
      this.shipPackageException.shipPackageId = row.id;
      this.shipPackageException.title = "集装箱异常信息"
    },
    handleShipPackageUnload(row) {
      this.shipPackageUnload.open = true;
      this.shipPackageUnload.shipPackageId = row.id;
      this.shipPackageUnload.title = "卸船信息"
    },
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
        shipOrderId: this.value,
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
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加集装箱";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getShip_package(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改集装箱";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateShip_package(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addShip_package(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除集装箱编号为"' + ids + '"的数据项？').then(function () {
        return delShip_package(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('transport/ship_package/export', {
        ...this.queryParams
      }, `ship_package_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
