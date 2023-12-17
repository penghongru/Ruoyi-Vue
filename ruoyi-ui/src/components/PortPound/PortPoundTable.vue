<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="运输面板" prop="transportPanelId" v-if="!dialog">
        <transport-panel-select v-model="queryParams.transportPanelId"/>
      </el-form-item>
      <el-form-item label="港磅编号" prop="poundNum">
        <el-input
          v-model="queryParams.poundNum"
          placeholder="请输入港磅编号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="负责人" prop="principal">
        <user-select v-model="queryParams.principal"/>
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
          v-hasPermi="['transport:port_pound:add']"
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
          v-hasPermi="['transport:port_pound:edit']"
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
          v-hasPermi="['transport:port_pound:remove']"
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
          v-hasPermi="['transport:port_pound:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="port_poundList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="运输面板" align="center" prop="transportPanelId" />
      <el-table-column label="港磅编号" align="center" prop="poundNum" />
      <el-table-column label="称重日期" align="center" prop="poundDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.poundDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="重量" align="center" prop="weight"/>
      <el-table-column label="集装箱" align="center" prop="weight">
        <template slot-scope="scope">
          <el-button type="primary">{{ scope.row.shipPackageList === undefined ? 0 : scope.row.shipPackageList.length }}</el-button>
        </template>
      </el-table-column>
      <el-table-column label="负责人" align="center" prop="principalInfo.userName"/>
      <el-table-column label="备注" align="center" prop="remark"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" fixed="right">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['transport:port_pound:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['transport:port_pound:remove']"
          >删除
          </el-button>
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

    <!-- 添加或修改港口过磅对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="70vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="运输面板" prop="transportPanelId">
              <transport-panel-select v-model="form.transportPanelId" :disable="dialog"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="港磅编号" prop="poundNum">
              <el-input v-model="form.poundNum" placeholder="请输入港磅编号"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="称重日期" prop="poundDate">
              <el-date-picker clearable
                              v-model="form.poundDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择称重日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="重量" prop="weight">
              <el-input v-model="form.weight" placeholder="请输入重量"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="负责人" prop="principal">
              <user-select v-model="form.principal"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-divider>关联集装箱</el-divider>
        <el-row :gutter="20">
          <el-col :span="1.5">
            <el-button type="primary" @click="handleShowAddPackage">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" @click="handleDeletePackage">删除</el-button>
          </el-col>
        </el-row>
        <el-table :data="form.shipPackageList" style="margin-top: 10px"  @selection-change="handlePackageSelectionChange">
          <el-table-column type="selection" width="55" align="center"/>
          <el-table-column label="编号" align="center" prop="packageNum"/>
          <el-table-column label="商品" align="center" prop="productInfo.name"/>
          <el-table-column label="商品数量" align="center" prop="productCount"/>
          <el-table-column label="天气" align="center" prop="weather"/>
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
          <el-table-column label="装箱区域" align="center" prop="packagePlace"/>
          <el-table-column label="商船航次" align="center" prop="shipOrderInfo.shipNum"/>
          <el-table-column label="车队" align="center" prop="fleetInfo.name"/>
          <el-table-column label="集装箱状态" align="center" prop="status">
            <template slot-scope="scope">
              <dict-tag :options="dict.type.jiayuhua_package_status" :value="scope.row.status"/>
            </template>
          </el-table-column>
        </el-table>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <el-dialog title="添加集装箱" :visible.sync="dialogOpen.addShipPackage" width="60vw" append-to-body>
      <el-row :gutter="20">
        <el-col :span="24">
          <ship-package-table-select ref="shipPackageTableSelect" :package-list="dialogData.packageList"/>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="1.5" :offset="22">
          <el-button type="info" @click="handleAddPackage">添加</el-button>
        </el-col>
      </el-row>
    </el-dialog>
  </div>
</template>

<script>
import {
  listPort_pound,
  getPort_pound,
  delPort_pound,
  addPort_pound,
  updatePort_pound
} from "@/api/transport/port_pound";
import {getShip_package} from "@/api/transport/ship_package";
import PurchaseOrderCost from "@/components/PurchaseOrder/PurchaseOrderCost.vue";
import PurchaseOrderSelect from "@/components/PurchaseOrder/PurchaseOrderSelect.vue";
import UserSelect from "@/components/SysUser/UserSelect.vue";
import ShipPackageSelect from "@/components/ShipPackage/ShipPackageSelect.vue";
import TransportPanelSelect from "@/components/TransportPanel/TransportPanelSelect.vue";
import ShipPackageTableSelect from "@/components/ShipPackage/ShipPackageTableSelect.vue";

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
    ShipPackageTableSelect,
    TransportPanelSelect, ShipPackageSelect, UserSelect, PurchaseOrderSelect, PurchaseOrderCost},
  dicts: ['jiayuhua_package_status', 'jiayuhua_transport_panel_destination_type'],
  data() {
    return {
      dialogOpen: {
        addShipPackage: false,
      },
      dialogData: {
        addPackageId: null,
        packageList: [],
        ids: [],
        // 非单个禁用
        single: true,
        // 非多个禁用
        multiple: true,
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
      // 港口过磅表格数据
      port_poundList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        transportPanelId: this.value,
        poundNum: null,
        poundDate: null,
        weight: null,
        principal: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        transportPanelId: [
          {required: true, message: "运输面板不能为空", trigger: "blur"}
        ],
        principal: [
          { required: true, message: "负责人不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询港口过磅列表 */
    getList() {
      this.loading = true;
      listPort_pound(this.queryParams).then(response => {
        this.port_poundList = response.rows;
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
        transportPanelId: this.value,
        shipPackageList: [],
        poundNum: null,
        poundDate: null,
        weight: null,
        principal: null,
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
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    handlePackageSelectionChange(selection) {
      this.dialogData.ids = selection.map(item => item.id)
      this.dialogData.single = selection.length !== 1
      this.dialogData.multiple = !selection.length
    },
    handleDeletePackage() {
      const ids = this.dialogData.ids;
      let shipPackageList = [];
      this.form.shipPackageList.forEach(shipPackage => {
        ids.indexOf(shipPackage.id) === -1 && shipPackageList.push(shipPackage)
      })
      this.form.shipPackageList = shipPackageList;
    },
    handleShowAddPackage() {
      this.dialogOpen.addShipPackage = true;
    },
    handleAddPackage() {
      console.log('receive',this.dialogData.packageList)
      let currentPackageIdList = [];
      this.form.shipPackageList.forEach(info => {
        currentPackageIdList.push(info.id);
      })
      this.dialogData.packageList.forEach(packageInfo => {
        currentPackageIdList.indexOf(packageInfo.id) === -1 && this.form.shipPackageList.push(packageInfo);
      })
      this.dialogData.packageList = [];
      this.$refs.shipPackageTableSelect.$refs.dataTable.clearSelection();
      this.dialogOpen.addShipPackage = false;
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加港口过磅";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getPort_pound(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改港口过磅";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updatePort_pound(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addPort_pound(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除港口过磅编号为"' + ids + '"的数据项？').then(function() {
        return delPort_pound(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('transport/port_pound/export', {
        ...this.queryParams
      }, `port_pound_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
