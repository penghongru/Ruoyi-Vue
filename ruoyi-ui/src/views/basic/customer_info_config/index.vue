<template>
  <div class="app-container">
<!--    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">-->
<!--      <el-form-item label="配置编号" prop="code">-->
<!--        <el-input-->
<!--          v-model="queryParams.code"-->
<!--          placeholder="请输入配置编号"-->
<!--          clearable-->
<!--          @keyup.enter.native="handleQuery"-->
<!--        />-->
<!--      </el-form-item>-->
<!--      &lt;!&ndash;                  <el-form-item label="客户编号" prop="customerId">&ndash;&gt;-->
<!--      &lt;!&ndash;                    <el-input&ndash;&gt;-->
<!--      &lt;!&ndash;                        v-model="queryParams.customerId"&ndash;&gt;-->
<!--      &lt;!&ndash;                        placeholder="请输入客户编号"&ndash;&gt;-->
<!--      &lt;!&ndash;                        clearable&ndash;&gt;-->
<!--      &lt;!&ndash;                        @keyup.enter.native="handleQuery"&ndash;&gt;-->
<!--      &lt;!&ndash;                    />&ndash;&gt;-->
<!--      &lt;!&ndash;                  </el-form-item>&ndash;&gt;-->
<!--      &lt;!&ndash;                  <el-form-item label="客户名称" prop="customerName">&ndash;&gt;-->
<!--      &lt;!&ndash;                    <el-input&ndash;&gt;-->
<!--      &lt;!&ndash;                        v-model="queryParams.customerName"&ndash;&gt;-->
<!--      &lt;!&ndash;                        placeholder="请输入客户名称"&ndash;&gt;-->
<!--      &lt;!&ndash;                        clearable&ndash;&gt;-->
<!--      &lt;!&ndash;                        @keyup.enter.native="handleQuery"&ndash;&gt;-->
<!--      &lt;!&ndash;                    />&ndash;&gt;-->
<!--      &lt;!&ndash;                  </el-form-item>&ndash;&gt;-->
<!--      &lt;!&ndash;                  <el-form-item label="代理商编号" prop="agentId">&ndash;&gt;-->
<!--      &lt;!&ndash;                    <el-input&ndash;&gt;-->
<!--      &lt;!&ndash;                        v-model="queryParams.agentId"&ndash;&gt;-->
<!--      &lt;!&ndash;                        placeholder="请输入代理商编号"&ndash;&gt;-->
<!--      &lt;!&ndash;                        clearable&ndash;&gt;-->
<!--      &lt;!&ndash;                        @keyup.enter.native="handleQuery"&ndash;&gt;-->
<!--      &lt;!&ndash;                    />&ndash;&gt;-->
<!--      &lt;!&ndash;                  </el-form-item>&ndash;&gt;-->
<!--      &lt;!&ndash;                  <el-form-item label="代理商名称" prop="agentName">&ndash;&gt;-->
<!--      &lt;!&ndash;                    <el-input&ndash;&gt;-->
<!--      &lt;!&ndash;                        v-model="queryParams.agentName"&ndash;&gt;-->
<!--      &lt;!&ndash;                        placeholder="请输入代理商名称"&ndash;&gt;-->
<!--      &lt;!&ndash;                        clearable&ndash;&gt;-->
<!--      &lt;!&ndash;                        @keyup.enter.native="handleQuery"&ndash;&gt;-->
<!--      &lt;!&ndash;                    />&ndash;&gt;-->
<!--      &lt;!&ndash;                  </el-form-item>&ndash;&gt;-->
<!--      <el-form-item label="系统名称" prop="systemName">-->
<!--        <el-input-->
<!--          v-model="queryParams.systemName"-->
<!--          placeholder="请输入系统名称"-->
<!--          clearable-->
<!--          @keyup.enter.native="handleQuery"-->
<!--        />-->
<!--      </el-form-item>-->
<!--      <el-form-item label="能耗标准" prop="energyUseStand">-->
<!--        <el-input-->
<!--          v-model="queryParams.energyUseStand"-->
<!--          placeholder="请输入能耗标准"-->
<!--          clearable-->
<!--          @keyup.enter.native="handleQuery"-->
<!--        />-->
<!--      </el-form-item>-->
<!--      <el-form-item label="材料成本标准" prop="metrialCostStand">-->
<!--        <el-input-->
<!--          v-model="queryParams.metrialCostStand"-->
<!--          placeholder="请输入材料成本标准"-->
<!--          clearable-->
<!--          @keyup.enter.native="handleQuery"-->
<!--        />-->
<!--      </el-form-item>-->
<!--      <el-form-item>-->
<!--        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>-->
<!--        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>-->
<!--      </el-form-item>-->
<!--    </el-form>-->

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-edit"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['basic:customer_info_config:add']"
        >配置
        </el-button>
      </el-col>
<!--      <el-col :span="1.5">-->
<!--        <el-button-->
<!--          type="success"-->
<!--          plain-->
<!--          icon="el-icon-edit"-->
<!--          size="mini"-->
<!--          :disabled="single"-->
<!--          @click="handleUpdate"-->
<!--          v-hasPermi="['basic:customer_info_config:edit']"-->
<!--        >修改-->
<!--        </el-button>-->
<!--      </el-col>-->
<!--      <el-col :span="1.5">-->
<!--        <el-button-->
<!--          type="danger"-->
<!--          plain-->
<!--          icon="el-icon-delete"-->
<!--          size="mini"-->
<!--          :disabled="multiple"-->
<!--          @click="handleDelete"-->
<!--          v-hasPermi="['basic:customer_info_config:remove']"-->
<!--        >删除-->
<!--        </el-button>-->
<!--      </el-col>-->
<!--      <el-col :span="1.5">-->
<!--        <el-button-->
<!--          type="warning"-->
<!--          plain-->
<!--          icon="el-icon-download"-->
<!--          size="mini"-->
<!--          @click="handleExport"-->
<!--          v-hasPermi="['basic:customer_info_config:export']"-->
<!--        >导出-->
<!--        </el-button>-->
<!--      </el-col>-->
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="customer_info_configList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
<!--      <el-table-column type="selection" width="55" align="center"/>-->
<!--      <el-table-column label="编号" align="center" prop="id" width="120" />-->
      <el-table-column label="配置编号" align="center" prop="code"/>
      <!--              <el-table-column label="客户编号" align="center" prop="customerId" />-->
      <!--              <el-table-column label="客户名称" align="center" prop="customerName" />-->
      <!--              <el-table-column label="代理商编号" align="center" prop="agentId" />-->
      <!--              <el-table-column label="代理商名称" align="center" prop="agentName" />-->
      <el-table-column label="系统名称" align="center" prop="systemName"/>
      <el-table-column label="logo" align="center" prop="logo" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.logo" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="能源利用率标准" align="center" prop="energyUseStand"/>
      <el-table-column label="材料损耗率标准" align="center" prop="metrialCostStand"/>
      <el-table-column label="设备利用率标准" align="center" prop="equipmentUtilizationStand"/>
    </el-table>

    <el-row :gutter="20" v-if="multipleSelect">
      <el-col :span="1.5" :offset="22" style="margin-top: 20px">
        <el-button type="primary" @click="onMultipleSelectSure">确定</el-button>
      </el-col>
    </el-row>
    <!-- 添加或修改客户信息配置对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="120px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="系统名称" prop="systemName">
              <el-input v-model="form.systemName" placeholder="请输入系统名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="logo" prop="logo">
              <image-upload v-model="form.logo"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="能源利用率标准" prop="energyUseStand">
              <el-input v-model="form.energyUseStand" placeholder="请输入能源利用率标准"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="材料损耗率标准" prop="metrialCostStand">
              <el-input v-model="form.metrialCostStand" placeholder="请输入材料损耗率标准"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="设备利用率标准" prop="equipmentUtilizationStand">
              <el-input v-model="form.equipmentUtilizationStand" placeholder="请输入设备利用率标准"/>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 看板数据缩放比例配置 -->
        <el-divider content-position="left">看板数据缩放比例配置</el-divider>
        <el-alert
          title="缩放公式说明：显示值 = 原始值 ÷ 缩放比例（产值特殊：显示值 = 原始值 ÷ 10000 ÷ 缩放比例）"
          type="info"
          :closable="false"
          style="margin-bottom: 20px">
        </el-alert>
        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="材料损耗率比例" prop="materialLossRateScale">
              <el-input-number v-model="form.materialLossRateScale" :min="0.0001" :precision="4" :step="1" placeholder="默认1"/>
              <div class="scale-tip">默认1，示例：比例=1时，1=1‰</div>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="不良率比例" prop="defectRateScale">
              <el-input-number v-model="form.defectRateScale" :min="0.0001" :precision="4" :step="1" placeholder="默认10"/>
              <div class="scale-tip">默认10，示例：比例=10时，1=10‰</div>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="单位能耗比例" prop="unitEnergyCostScale">
              <el-input-number v-model="form.unitEnergyCostScale" :min="0.0001" :precision="4" :step="1" placeholder="默认1"/>
              <div class="scale-tip">默认1，示例：比例=1时，1=1kW·h/万元</div>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="产值比例" prop="productionValueScale">
              <el-input-number v-model="form.productionValueScale" :min="0.0001" :precision="4" :step="1" placeholder="默认1"/>
              <div class="scale-tip">默认1，先÷10000再÷比例，比例=1时，1=1万元</div>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="总气量比例" prop="totalGasScale">
              <el-input-number v-model="form.totalGasScale" :min="0.0001" :precision="4" :step="1" placeholder="默认1"/>
              <div class="scale-tip">默认1，示例：比例=1时，1=1m³</div>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="停机时间比例" prop="deviceStopTimeScale">
              <el-input-number v-model="form.deviceStopTimeScale" :min="0.0001" :precision="4" :step="60" placeholder="默认60"/>
              <div class="scale-tip">默认60，示例：比例=60时，1=60min</div>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  addCustomer_info_config,
  delCustomer_info_config,
  getCustomer_info_config,
  listCustomer_info_config,
  updateCustomer_info_config
} from "@/api/basic/customer_info_config";

export default {
  name: "Customer_info_config",
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
    multipleSelect: {
      type: Boolean,
      default: false,
    },
  },
  data() {
    return {
      selection: [],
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
      // 客户信息配置表格数据
      customer_info_configList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 1,
        code: null,
        customerId: null,
        customerName: null,
        agentId: null,
        agentName: null,
        systemName: null,
        logo: null,
        energyUseStand: null,
        metrialCostStand: null,
        equipmentUtilizationStand: null,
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
    /** 查询客户信息配置列表 */
    getList() {
      this.loading = true;
      listCustomer_info_config(this.queryParams).then(response => {
        this.customer_info_configList = response.rows;
        this.form = response.rows[0]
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
        code: null,
        customerId: null,
        customerName: null,
        agentId: null,
        agentName: null,
        systemName: null,
        logo: null,
        energyUseStand: null,
        metrialCostStand: null,
        equipmentUtilizationStand: null,
        delFlag: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
        // 缩放比例配置默认值
        materialLossRateScale: 1,
        defectRateScale: 10,
        unitEnergyCostScale: 1,
        productionValueScale: 1,
        totalGasScale: 1,
        deviceStopTimeScale: 60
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
      this.selection = selection;
      this.ids = selection.map(item => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    onRowClick(row) {
      if (!this.singleSelect) {
        return;
      }
      this.$emit('onSingleSelect', row)
    },
    onMultipleSelectSure() {
      if (!this.multipleSelect) {
        return;
      }
      this.$emit('onMultipleSelect', this.selection)
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.form = this.customer_info_configList[0]
      this.open = true;
      this.title = "添加客户信息配置";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getCustomer_info_config(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改客户信息配置";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateCustomer_info_config(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addCustomer_info_config(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除客户信息配置编号为"' + ids + '"的数据项？').then(function () {
        return delCustomer_info_config(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('basic/customer_info_config/export', {
        ...this.queryParams
      }, `customer_info_config_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>

<style scoped>
.scale-tip {
  font-size: 12px;
  color: #909399;
  line-height: 1.5;
  margin-top: 4px;
}
</style>
