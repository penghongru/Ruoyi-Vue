<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="100px">
      <el-form-item label="采购单" prop="purchaseOrderId">
        <purchase-order-select v-model="queryParams.purchaseOrderId"/>
      </el-form-item>
      <el-form-item label="起点仓库" prop="outsetId">
        <store-unit-select v-model="queryParams.outsetId"/>
      </el-form-item>
      <el-form-item label="目的地类型" prop="destinationType">
        <el-select v-model="queryParams.destinationType" placeholder="请选择目的地类型" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_transport_panel_destination_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item v-if="queryParams.destinationType === '仓库'" label="目的地" prop="destinationId">
        <store-unit-select v-model="queryParams.destinationId"/>
      </el-form-item>
      <el-form-item v-if="queryParams.destinationType === '码头'" label="目的地" prop="destinationId">
        <port-select v-model="queryParams.destinationId"/>
      </el-form-item>
      <el-form-item label="商品" prop="productId">
        <product-select v-model="queryParams.productId"/>
      </el-form-item>
      <el-form-item label="运输状态" prop="transportStatus">
        <el-select v-model="queryParams.transportStatus" placeholder="请选择运输状态" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_transport_panel_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="当前归属" prop="belong">
        <el-select v-model="queryParams.belong" placeholder="请选择当前归属" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_belong"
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
          v-hasPermi="['transport:panel:add']"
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
          v-hasPermi="['transport:panel:edit']"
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
          v-hasPermi="['transport:panel:remove']"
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
          v-hasPermi="['transport:panel:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="panelList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="采购单" align="center" prop="purchaseOrderInfo.orderNum">
        <template slot-scope="scope">
          <div style="color: #4AB7BD;cursor: pointer" @click="displayInfo(scope.row)">{{
              scope.row.purchaseOrderInfo.orderNum
            }}
          </div>
        </template>
      </el-table-column>
      <el-table-column label="起点仓库" align="center" prop="outsetStoreUnitInfo.name"/>
      <el-table-column label="目的地类型" align="center" prop="destinationType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_transport_panel_destination_type" :value="scope.row.destinationType"/>
        </template>
      </el-table-column>
      <el-table-column label="目的地" align="center" prop="destinationId">
        <template v-slot="scope">
          {{ scope.row.destinationType === '仓库' ? scope.row.destinationStoreUnitInfo.name : scope.row.destinationPortInfo.name }}
        </template>
      </el-table-column>
      <el-table-column label="商品" align="center" prop="productInfo.name"/>
      <el-table-column label="商品数量" align="center" prop="productCount"/>
      <el-table-column label="运输状态" align="center" prop="transportStatus">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_transport_panel_status" :value="scope.row.transportStatus"/>
        </template>
      </el-table-column>
      <el-table-column label="当前归属" align="center" prop="belong">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_belong" :value="scope.row.belong"/>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-row :gutter="20">
            <el-col :span="12">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-document"
                @click="handleShipOrder(scope.row)"
                v-hasPermi="['store:storage:edit']"
              >商船预定
              </el-button>
            </el-col>
            <el-col :span="12" >
              <el-button
                size="mini"
                type="text"
                icon="el-icon-s-order"
                @click="handlePortPound(scope.row)"
                v-hasPermi="['store:storage:edit']"
              >港口过磅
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

    <!-- 添加或修改运输面板对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="40vw" append-to-body>
      <el-divider>面板信息</el-divider>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="采购单" prop="purchaseOrderId">
              <purchase-order-select v-model="form.purchaseOrderId" :disable="editStatus.disable"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="起点仓库" prop="outsetId">
              <store-unit-select v-model="form.outsetId" :disable="editStatus.disable"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="目的地类型" prop="destinationType">
              <el-select v-model="form.destinationType" placeholder="请选择目的地类型" :disabled="editStatus.disable">
                <el-option
                  v-for="dict in dict.type.jiayuhua_transport_panel_destination_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col v-if="form.destinationType === '仓库'" :span="12">
            <el-form-item label="目的地" prop="destinationId">
              <store-unit-select v-model="form.destinationId" :disable="editStatus.disable"/>
            </el-form-item>
          </el-col>
          <el-col v-if="form.destinationType === '码头'" :span="12">
            <el-form-item label="目的地" prop="destinationId">
              <port-select v-model="form.destinationId" :disable="editStatus.disable"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="商品" prop="productId">
              <product-select v-model="form.productId" :disable="editStatus.disable"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="商品数量" prop="productCount">
              <el-input v-model="form.productCount" placeholder="请输入商品数量" type="number"
                        :readonly="editStatus.disable"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="运输状态" prop="transportStatus">
              <el-select v-model="form.transportStatus" placeholder="请选择运输状态" :disabled="editStatus.disable">
                <el-option
                  v-for="dict in dict.type.jiayuhua_transport_panel_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="当前归属" prop="belong">
              <el-select v-model="form.belong" placeholder="请选择当前归属" :disabled="editStatus.disable">
                <el-option
                  v-for="dict in dict.type.jiayuhua_belong"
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
              <editor  v-model="form.remark" placeholder="请输入备注" :readonly="editStatus.disable" type=""/>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div v-if="!editStatus.disable" slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>


    <!-- 商船预定对话框 -->
    <el-dialog :title="shipOrder.title" :visible.sync="shipOrder.open" width="70vw" append-to-body>
      <div style="width: 100%;height: 100%">
        <ship-order-table v-model="shipOrder.transportPanelId" :dialog="true"/>
      </div>
    </el-dialog>
    <!-- 港磅对话框 -->
    <el-dialog :title="portPound.title" :visible.sync="portPound.open" width="70vw" append-to-body>
      <div style="width: 100%;height: 100%">
        <ship-order-table v-model="portPound.transportPanelId" :dialog="true"/>
      </div>
    </el-dialog>

  </div>
</template>

<script>
import {listPanel, getPanel, delPanel, addPanel, updatePanel} from "@/api/transport/panel";
import PurchaseOrderSelect from "@/components/PurchaseOrder/PurchaseOrderSelect.vue";
import StoreUnitSelect from "@/components/StoreUnit/StoreUnitSelect.vue";
import PortSelect from "@/components/port/PortSelect.vue";
import ProductSelect from "@/components/Product/ProductSelect.vue";
import LandTransportTable from "@/components/LandTransport/LandTransportTable.vue";
import ShipOrderTable from "@/components/ShipOrder/ShipOrderTable.vue";

export default {
  name: "Panel",
  components: {ShipOrderTable, LandTransportTable, ProductSelect, PortSelect, StoreUnitSelect, PurchaseOrderSelect},
  dicts: ['jiayuhua_belong', 'jiayuhua_transport_panel_status', 'jiayuhua_transport_panel_destination_type'],
  data() {
    return {
      shipOrder: {
        open: false,
        transportPanelId: '',
        title: '',
      },
      portPound: {
        open: false,
        transportPanelId: '',
        title: '',
      },
      editStatus: {
        disable: false,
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
      // 运输面板表格数据
      panelList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        purchaseOrderId: null,
        salesOrderId: null,
        outsetId: null,
        destinationType: null,
        destinationId: null,
        productId: null,
        productCount: null,
        transportStatus: null,
        belong: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        purchaseOrderId: [
          {required: true, message: "采购单不能为空", trigger: "blur"}
        ],
        outsetId: [
          {required: true, message: "起点仓库不能为空", trigger: "blur"}
        ],
        destinationType: [
          {required: true, message: "目的地类型不能为空", trigger: "change"}
        ],
        destinationId: [
          {required: true, message: "目的地不能为空", trigger: "blur"}
        ],
        productId: [
          {required: true, message: "商品不能为空", trigger: "blur"}
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询运输面板列表 */
    getList() {
      this.loading = true;
      listPanel(this.queryParams).then(response => {
        this.panelList = response.rows;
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
        purchaseOrderId: null,
        salesOrderId: null,
        outsetId: null,
        destinationType: null,
        destinationId: null,
        productId: null,
        productCount: null,
        transportStatus: null,
        belong: null,
        remark: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      };
      this.resetForm("form");
    },
    handleShipOrder(row) {
      this.shipOrder.open = true;
      this.shipOrder.transportPanelId = row.id;
      this.shipOrder.title = "商船预定信息"
    },
    handlePortPound(row) {
      this.portPound.open = true;
      this.portPound.transportPanelId = row.id;
      this.portPound.title = "商船预定信息"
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
      this.editStatus.disable = false;
      this.title = "添加运输面板";
    },
    displayInfo(row) {
      this.reset();
      const id = row.id || this.ids
      getPanel(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.editStatus.disable = true;
        this.title = "修改运输面板";
      });
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getPanel(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.editStatus.disable = false;
        this.title = "修改运输面板";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updatePanel(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addPanel(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除运输面板编号为"' + ids + '"的数据项？').then(function () {
        return delPanel(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('transport/panel/export', {
        ...this.queryParams
      }, `panel_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
