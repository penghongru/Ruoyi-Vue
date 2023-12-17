<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="运输面板" prop="transportPanelId" v-if="!dialog">
        <transport-panel-select v-model="queryParams.transportPanelId"/>
      </el-form-item>
      <el-form-item label="商船公司" prop="companyId">
        <ship-companyte-select v-model="queryParams.companyId"/>
      </el-form-item>
      <el-form-item label="船名" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="请输入船名"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="商船编号" prop="no">
        <el-input
          v-model="queryParams.no"
          placeholder="请输入商船编号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="航次" prop="shipNum">
        <el-input
          v-model="queryParams.shipNum"
          placeholder="请输入航次"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="启运港" prop="startPortId">
        <port-select v-model="queryParams.startPortId"/>
      </el-form-item>
      <el-form-item label="目的港" prop="targetPortId">
        <port-select v-model="queryParams.targetPortId"/>
      </el-form-item>
      <el-form-item label="负责人" prop="principal">
        <user-select v-model="queryParams.principal"/>
      </el-form-item>
      <el-form-item label="是否代订" prop="isProxy">
        <el-select v-model="queryParams.isProxy" placeholder="请选择是否代订" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_yes_no"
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
          v-hasPermi="['transport:ship_order:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['transport:ship_order:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['transport:ship_order:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5" v-if="false">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['transport:ship_order:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="ship_orderList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="运输面板" align="center" prop="transportPanelId" />
      <el-table-column label="商船公司" align="center" prop="shipCompanyInfo.name" />
      <el-table-column label="船名" align="center" prop="name" />
      <el-table-column label="商船编号" align="center" prop="no" />
      <el-table-column label="航次" align="center" prop="shipNum" />
      <el-table-column label="启运港" align="center" prop="startPortInfo.name" />
      <el-table-column label="目的港" align="center" prop="targetPortInfo.name" />
      <el-table-column label="负责人" align="center" prop="principalInfo.userName" />
      <el-table-column label="是否代订" align="center" prop="isProxy">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_yes_no" :value="scope.row.isProxy"/>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" fixed="right">
        <template slot-scope="scope">
          <el-row :gutter="20">
            <el-col :span="12">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-document"
                @click="handleShipPackage(scope.row)"
                v-hasPermi="['store:storage:edit']"
              >集装箱
              </el-button>
            </el-col>
            <el-col :span="12" >
              <el-button
                size="mini"
                type="text"
                icon="el-icon-s-order"
                @click="handleLandTransport(scope.row)"
                v-hasPermi="['store:storage:edit']"
              >陆运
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

    <!-- 添加或修改商船预定对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="运输面板" prop="transportPanelId">
          <transport-panel-select v-model="form.transportPanelId" :disable="dialog"/>
        </el-form-item>
        <el-form-item label="商船公司" prop="companyId">
          <ship-companyte-select v-model="form.companyId"/>
        </el-form-item>
        <el-form-item label="船名" prop="name">
          <el-input v-model="form.name" placeholder="请输入船名" />
        </el-form-item>
        <el-form-item label="商船编号" prop="no">
          <el-input v-model="form.no" placeholder="请输入商船编号" />
        </el-form-item>
        <el-form-item label="航次" prop="shipNum">
          <el-input v-model="form.shipNum" placeholder="请输入航次" />
        </el-form-item>
        <el-form-item label="启运港" prop="startPortId">
          <port-select v-model="form.startPortId"/>
        </el-form-item>
        <el-form-item label="目的港" prop="targetPortId">
          <port-select v-model="form.targetPortId"/>
        </el-form-item>
        <el-form-item label="负责人" prop="principal">
          <user-select v-model="form.principal"/>
        </el-form-item>
        <el-form-item label="是否代订" prop="isProxy">
          <el-select v-model="form.isProxy" placeholder="请选择是否代订">
            <el-option
              v-for="dict in dict.type.jiayuhua_yes_no"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" placeholder="请输入备注" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <!-- 集装箱信息对话框 -->
    <el-dialog :title="shipPackage.title" :visible.sync="shipPackage.open" width="70vw" append-to-body>
      <div style="width: 100%;height: 100%">
        <ship-package-table v-model="shipPackage.shipOrderId" :dialog="true"/>
      </div>
    </el-dialog>
    <!-- 陆运对话框 -->
    <el-dialog :title="landTransport.title" :visible.sync="landTransport.open" width="70vw" append-to-body>
      <div style="width: 100%;height: 100%">
        <land-transport-table v-model="landTransport.shipOrderId" :dialog="true"/>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listShip_order, getShip_order, delShip_order, addShip_order, updateShip_order } from "@/api/transport/ship_order";
import ShipCompanyteSelect from "@/components/ShipCompany/ShipCompanyteSelect.vue";
import PortSelect from "@/components/port/PortSelect.vue";
import UserSelect from "@/components/SysUser/UserSelect.vue";
import TransportPanelSelect from "@/components/TransportPanel/TransportPanelSelect.vue";
import StoreStorageInspectionTable from "@/components/StoreStorageInspection/StoreStorageInspectionTable.vue";
import ShipPackageTable from "@/components/ShipPackage/ShipPackageTable.vue";
import LandTransportTable from "@/components/LandTransport/LandTransportTable.vue";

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
  dicts: ['jiayuhua_yes_no'],
  components: {
    LandTransportTable,
    ShipPackageTable,
    StoreStorageInspectionTable, TransportPanelSelect, UserSelect, PortSelect, ShipCompanyteSelect},
  data() {
    return {
      shipPackage: {
        open: false,
        shipOrderId: '',
        title: '',
      },
      landTransport: {
        open: false,
        shipOrderId: '',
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
      // 商船预定表格数据
      ship_orderList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        transportPanelId: this.value,
        companyId: null,
        name: null,
        no: null,
        shipNum: null,
        startPortId: null,
        targetPortId: null,
        principal: null,
        isProxy: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        transportPanelId: [
          { required: true, message: "运输面板不能为空", trigger: "blur" }
        ],
        companyId: [
          { required: true, message: "商船公司不能为空", trigger: "blur" }
        ],
        shipNum: [
          { required: true, message: "航次不能为空", trigger: "blur" }
        ],
        startPortId: [
          { required: true, message: "启运港不能为空", trigger: "blur" }
        ],
        targetPortId: [
          { required: true, message: "目的港不能为空", trigger: "blur" }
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
    handleShipPackage(row) {
      this.shipPackage.open = true;
      this.shipPackage.shipOrderId = row.id;
      this.shipPackage.title = "集装箱信息"
    },
    handleLandTransport(row) {
      this.landTransport.open = true;
      this.landTransport.shipOrderId = row.id;
      this.landTransport.title = "陆运信息"
    },
    /** 查询商船预定列表 */
    getList() {
      this.loading = true;
      listShip_order(this.queryParams).then(response => {
        this.ship_orderList = response.rows;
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
        companyId: null,
        name: null,
        no: null,
        shipNum: null,
        startPortId: null,
        targetPortId: null,
        principal: null,
        isProxy: null,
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
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加商船预定";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getShip_order(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改商船预定";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateShip_order(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addShip_order(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除商船预定编号为"' + ids + '"的数据项？').then(function() {
        return delShip_order(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('transport/ship_order/export', {
        ...this.queryParams
      }, `ship_order_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
