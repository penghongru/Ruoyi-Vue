<template>
  <div class="app-container tenant-approval-order-container">
    <!-- 页面头部 -->
    <div class="page-header">
      <div class="header-content">
        <div class="header-left">
          <i class="el-icon-document header-icon"></i>
          <div class="header-text">
            <h2 class="page-title">租户审批单管理</h2>
            <p class="page-description">管理租户的审批单据和审批流程</p>
          </div>
        </div>
        <div class="header-right">
          <el-button
            type="primary"
            icon="el-icon-plus"
            size="medium"
            @click="handleAdd"
            v-hasPermi="['basic:tenant_approval_order:add']"
            class="add-btn"
          >
            新建审批单
          </el-button>
        </div>
      </div>
    </div>

    <!-- 搜索区域 -->
    <el-card class="search-card" shadow="never" v-show="showSearch">
      <el-form ref="queryForm" :model="queryParams" :inline="true" label-width="100px" size="small">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="编号">
              <el-input
                v-model="queryParams.code"
                placeholder="请输入审批单编号"
                clearable
                prefix-icon="el-icon-document"
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="审批类型">
              <el-select v-model="queryParams.approvalType" placeholder="请选择审批类型" clearable style="width: 100%">
                <el-option
                  v-for="dict in dict.type.tenant_approval_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="审批状态">
              <el-select v-model="queryParams.status" placeholder="请选择审批状态" clearable style="width: 100%">
                <el-option
                  v-for="dict in dict.type.tenant_approval_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="申请人">
              <el-input
                v-model="queryParams.applierName"
                placeholder="请输入申请人"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="当前审批人">
              <el-input
                v-model="queryParams.currentApprovalPeopleName"
                placeholder="请输入当前审批人"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item>
              <el-button type="primary" icon="el-icon-search" size="small" @click="handleQuery">
                搜索
              </el-button>
              <el-button icon="el-icon-refresh" size="small" @click="resetQuery">
                重置
              </el-button>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>

    <!-- 工具栏 -->
    <el-card class="toolbar-card" shadow="never">
      <div class="toolbar-content">
        <div class="toolbar-left">
          <el-button-group>
            <el-button
              v-hasPermi="['basic:tenant_approval_order:edit']"
              :disabled="single"
              icon="el-icon-edit"
              size="small"
              type="primary"
              @click="handleUpdate"
            >
              修改
            </el-button>
            <el-button
              v-hasPermi="['basic:tenant_approval_order:remove']"
              :disabled="multiple"
              icon="el-icon-delete"
              size="small"
              type="danger"
              @click="handleDelete"
            >
              删除
            </el-button>
          </el-button-group>

          <el-dropdown @command="handleBatchAction" style="margin-left: 12px">
            <el-button size="small" type="info" plain>
              批量操作<i class="el-icon-arrow-down el-icon--right"></i>
            </el-button>
            <el-dropdown-menu slot="dropdown">
              <el-dropdown-item command="export">
                <i class="el-icon-download"></i> 导出数据
              </el-dropdown-item>
              <el-dropdown-item command="pending">
                <i class="el-icon-time"></i> 我的待审批
              </el-dropdown-item>
            </el-dropdown-menu>
          </el-dropdown>
        </div>

        <div class="toolbar-right">
          <el-tooltip content="刷新" placement="top">
            <el-button icon="el-icon-refresh" size="small" circle @click="handleRefresh"></el-button>
          </el-tooltip>
          <el-tooltip content="显示/隐藏搜索" placement="top">
            <el-button
              icon="el-icon-search"
              size="small"
              circle
              @click="showSearch = !showSearch"
              :type="showSearch ? 'primary' : ''"
            ></el-button>
          </el-tooltip>
        </div>
      </div>
    </el-card>

    <!-- 数据表格 -->
    <el-card class="table-card" shadow="never">
      <div class="table-header">
        <div class="table-title">
          <span>租户审批单列表</span>
          <el-tag size="small" type="info" style="margin-left: 8px">
            共 {{ total }} 条
          </el-tag>
        </div>
      </div>

      <el-table
        v-loading="loading"
        :data="tenantApprovalOrderList"
        @selection-change="handleSelectionChange"
        @row-click="onRowClick"
        class="tenant-approval-order-table"
        stripe
        :header-cell-style="{ background: '#f8f9fa', color: '#606266' }"
      >
        <el-table-column type="selection" width="50" align="center"/>

        <el-table-column label="审批单编号" prop="code" width="140" show-overflow-tooltip>
          <template slot-scope="scope">
            <div class="code-cell">
              <el-tag size="small" type="primary">{{ scope.row.code }}</el-tag>
            </div>
          </template>
        </el-table-column>

        <el-table-column label="审批配置" prop="approvalName" width="180" show-overflow-tooltip />

        <el-table-column label="审批内容" min-width="250" show-overflow-tooltip>
          <template slot-scope="scope">
            {{ filterContentPrice(scope.row.content, scope.row.approvalType) }}
          </template>
        </el-table-column>

        <el-table-column label="审批类型" prop="approvalType" width="120" align="center">
          <template slot-scope="scope">
            <dict-tag :options="dict.type.tenant_approval_type" :value="scope.row.approvalType"/>
          </template>
        </el-table-column>

        <el-table-column label="申请人" prop="applierName" width="100" align="center" />

        <el-table-column label="当前审批人" prop="currentApprovalPeopleName" width="120" align="center" />

        <el-table-column label="审批状态" prop="status" width="100" align="center">
          <template slot-scope="scope">
            <dict-tag :options="dict.type.tenant_approval_status" :value="scope.row.status"/>
          </template>
        </el-table-column>

        <el-table-column label="申请时间" prop="applyTime" width="160" align="center">
          <template slot-scope="scope">
            <div class="time-cell">
              <i class="el-icon-time time-icon"></i>
              <span>{{ parseTime(scope.row.applyTime, '{y}-{m}-{d} {h}:{i}') }}</span>
            </div>
          </template>
        </el-table-column>

        <el-table-column label="操作" width="220" align="center" fixed="right">
          <template slot-scope="scope">
            <div class="action-buttons">
              <el-tooltip content="预览" placement="top">
                <el-button
                  icon="el-icon-view"
                  size="mini"
                  type="primary"
                  circle
                  @click="handlePreview(scope.row)"
                />
              </el-tooltip>

              <el-tooltip content="通过" placement="top" v-if="canApprove(scope.row)">
                <el-button
                  icon="el-icon-check"
                  size="mini"
                  type="success"
                  circle
                  @click="handleApprove(scope.row)"
                />
              </el-tooltip>

              <el-tooltip content="驳回" placement="top" v-if="canApprove(scope.row)">
                <el-button
                  icon="el-icon-close"
                  size="mini"
                  type="danger"
                  circle
                  @click="handleReject(scope.row)"
                />
              </el-tooltip>

              <el-tooltip content="编辑" placement="top" v-if="canEdit(scope.row)">
                <el-button
                  v-hasPermi="['basic:tenant_approval_order:edit']"
                  icon="el-icon-edit"
                  size="mini"
                  type="warning"
                  circle
                  @click="handleUpdate(scope.row)"
                />
              </el-tooltip>

              <el-tooltip content="删除" placement="top">
                <el-button
                  v-hasPermi="['basic:tenant_approval_order:remove']"
                  icon="el-icon-delete"
                  size="mini"
                  type="danger"
                  circle
                  @click="handleDelete(scope.row)"
                />
              </el-tooltip>
            </div>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <pagination
        v-show="total > 0"
        :total="total"
        :page.sync="queryParams.pageNum"
        :limit.sync="queryParams.pageSize"
        @pagination="getList"
      />
    </el-card>

    <!-- 添加或修改租户审批单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="800px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="120px">
        <el-row>
          <el-col :span="12">
            <el-form-item label="审批单编号" prop="code">
              <el-input v-model="form.code" placeholder="系统自动生成" disabled />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="审批配置" prop="approvalId">
              <el-select v-model="form.approvalId" placeholder="请选择审批配置" style="width: 100%">
                <el-option
                  v-for="item in approvalConfigList"
                  :key="item.id"
                  :label="item.name"
                  :value="item.id"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="审批类型" prop="approvalType">
              <el-select
                v-model="form.approvalType"
                placeholder="请选择审批类型"
                style="width: 100%"
                @change="handleApprovalTypeChange"
              >
                <el-option
                  v-for="dict in dict.type.tenant_approval_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="待审批数据" prop="beApprovalId">
              <el-input
                v-model="selectedDataDisplay"
                placeholder="请选择待审批数据"
                readonly
                @click="handleSelectData"
                :disabled="!form.approvalType"
              >
                <el-button
                  slot="append"
                  icon="el-icon-search"
                  @click="handleSelectData"
                  :disabled="!form.approvalType"
                  title="选择数据"
                >
                </el-button>
              </el-input>
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="审批内容" prop="content">
          <el-input v-model="form.content" type="textarea" placeholder="请输入审批内容" />
        </el-form-item>
        <el-form-item label="审批数据" prop="data">
          <el-input
            v-model="form.data"
            type="textarea"
            placeholder="审批数据将自动填充"
            readonly
            :rows="6"
            resize="none"
          />
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="form.remark" type="textarea" placeholder="请输入内容" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 数据选择器 -->
    <data-selector
      v-model="dataSelectorVisible"
      :approval-type="form.approvalType"
      :multiple="false"
      @confirm="handleDataSelected"
    />

    <!-- 预览弹窗 -->
    <order-preview
      v-model="previewVisible"
      :order-data="previewData"
      :process-list="previewProcessList"
    />

    <!-- 审批对话框 -->
    <el-dialog
      :title="approvalTitle"
      :visible.sync="approvalVisible"
      width="500px"
      append-to-body
    >
      <el-form ref="approvalForm" :model="approvalForm" label-width="80px">
        <el-form-item label="审批意见" prop="opinion">
          <el-input
            v-model="approvalForm.opinion"
            type="textarea"
            :rows="4"
            placeholder="请输入审批意见"
          />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="approvalVisible = false">取 消</el-button>
        <el-button type="primary" @click="submitApproval">确 定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  listTenantApprovalOrder,
  getTenantApprovalOrder,
  delTenantApprovalOrder,
  addTenantApprovalOrder,
  updateTenantApprovalOrder,
  listPendingTenantApprovalOrder,
  agreeTenantApprovalOrder,
  rejectTenantApprovalOrder,
  agreeTenantApprovalOrderWithOpinion,
  rejectTenantApprovalOrderWithOpinion
} from "@/api/basic/tenantApprovalOrder";
import { listTenantApproval } from "@/api/basic/tenantApproval";
import DataSelector from './components/DataSelector.vue';
import OrderPreview from './components/OrderPreview.vue';
import { parseTime } from '@/utils/ruoyi';
import { mapGetters } from 'vuex';

export default {
  name: "TenantApprovalOrder",
  dicts: ['tenant_approval_type', 'tenant_approval_status'],
  components: {
    DataSelector,
    OrderPreview
  },
  computed: {
    ...mapGetters(['userId'])
  },
  data() {
    return {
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
      // 租户审批单表格数据
      tenantApprovalOrderList: [],
      // 审批配置列表
      approvalConfigList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        code: null,
        content: null,
        approvalType: null,
        status: null,
        applierName: null,
        currentApprovalPeopleName: null
      },
      // 表单参数
      form: {},
      // 数据选择器
      dataSelectorVisible: false,
      selectedDataDisplay: '',
      selectedDataInfo: null,
      // 预览弹窗
      previewVisible: false,
      previewData: {},
      previewProcessList: [],
      // 审批对话框
      approvalVisible: false,
      approvalTitle: '',
      approvalType: '', // 'approve' 或 'reject'
      currentApprovalRow: null,
      approvalForm: {
        opinion: ''
      },
      // 是否处于"我的待审批"模式
      isPendingMode: false,
      // 表单校验
      rules: {
        approvalId: [
          { required: true, message: "审批配置不能为空", trigger: "change" }
        ],
        content: [
          { required: true, message: "审批内容不能为空", trigger: "blur" }
        ],
        approvalType: [
          { required: true, message: "审批类型不能为空", trigger: "change" }
        ],
        beApprovalId: [
          { required: true, message: "待审批数据不能为空", trigger: "change" }
        ]
      },
      // 价格查看权限
      hasViewPricePermission: false
    };
  },
  created() {
    this.getList();
    this.getApprovalConfigList();
    this.checkViewPricePermission();
  },
  methods: {
    /** 查询租户审批单列表 */
    getList() {
      this.loading = true;
      listTenantApprovalOrder(this.queryParams).then(response => {
        this.tenantApprovalOrderList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    /** 查询审批配置列表 */
    getApprovalConfigList() {
      listTenantApproval({ status: '1' }).then(response => {
        this.approvalConfigList = response.rows;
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
        approvalId: null,
        approvalName: null,
        code: null,
        content: null,
        data: null,
        approvalType: null,
        beApprovalId: null,
        customerId: null,
        customerName: null,
        agentId: null,
        agentName: null,
        status: null,
        applierId: null,
        applierName: null,
        applyTime: null,
        currentProcessId: null,
        currentProcessName: null,
        currentApprovalPeopleId: null,
        currentApprovalPeopleName: null,
        preApprovalCount: null,
        delFlag: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
        remark: null,
        bsTenantApprovalOrderProcessList: []
      };
      this.selectedDataDisplay = '';
      this.selectedDataInfo = null;
      this.resetForm("form");
      // 确保审批数据字段也被清空
      this.form.data = '';
    },
    /** 刷新按钮操作 */
    handleRefresh() {
      // 根据当前模式刷新列表
      if (this.isPendingMode) {
        this.handlePendingList();
      } else {
        this.getList();
      }
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.isPendingMode = false; // 退出"我的待审批"模式
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.isPendingMode = false; // 退出"我的待审批"模式
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id);
      this.single = selection.length !== 1;
      this.multiple = !selection.length;
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加租户审批单";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids;
      getTenantApprovalOrder(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改租户审批单";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateTenantApprovalOrder(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addTenantApprovalOrder(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除租户审批单编号为"' + ids + '"的数据项？').then(function() {
        return delTenantApprovalOrder(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 批量操作 */
    handleBatchAction(command) {
      switch (command) {
        case 'export':
          this.handleExport();
          break;
        case 'pending':
          this.handlePendingList();
          break;
      }
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('basic/tenant_approval_order/export', {
        ...this.queryParams
      }, `tenant_approval_order_${new Date().getTime()}.xlsx`);
    },
    /** 我的待审批 */
    handlePendingList() {
      this.queryParams = {
        pageNum: 1,
        pageSize: 10
      };
      this.isPendingMode = true; // 进入"我的待审批"模式
      this.loading = true;
      listPendingTenantApprovalOrder().then(response => {
        this.tenantApprovalOrderList = response.rows;
        this.total = response.total;
        this.loading = false;
        this.$modal.msgSuccess("已切换到待审批列表");
      });
    },


    /** 判断是否可以审批 */
    canApprove(row) {
      // 只有审批中状态的单据才能审批
      if (row.status !== 'processing') {
        return false;
      }

      // 当前用户必须是当前审批人
      return row.currentApprovalPeopleId && row.currentApprovalPeopleId == this.userId;
    },
    /** 判断是否可以编辑 */
    canEdit(row) {
      return row.status === 'pending';
    },
    /** 行点击事件 */
    onRowClick(row) {
      // 可以添加行点击逻辑
    },

    parseTime,

    /** 审批类型变化 */
    handleApprovalTypeChange(value) {
      // 清空已选择的数据
      this.form.beApprovalId = null;
      this.selectedDataDisplay = '';
      this.selectedDataInfo = null;
      this.form.data = '';
      this.form.content = '';

      // 确保数据选择器弹窗关闭，避免显示错误的数据
      this.dataSelectorVisible = false;
    },

    /** 选择待审批数据 */
    handleSelectData() {
      if (!this.form.approvalType) {
        this.$message.warning('请先选择审批类型');
        return;
      }
      this.dataSelectorVisible = true;
    },

    /** 数据选择确认 */
    handleDataSelected(selectedData) {
      if (selectedData && selectedData.length > 0) {
        const data = selectedData[0];
        this.form.beApprovalId = data.id;
        this.selectedDataInfo = data;

        // 根据审批类型设置显示文本
        let displayText = '';
        switch (this.form.approvalType) {
          case 'production_record':
            displayText = `${data.code} - 产值${data.productionValue}元 (${this.parseTime(data.recordDay, '{y}-{m}-{d}')})`;
            break;
          case 'material_loss':
          case 'material_cost':
            displayText = `${data.code} - ${data.materialName} 损耗${data.lossQuantity}个 (${this.parseTime(data.recordDay, '{y}-{m}-{d}')})`;
            break;
          case 'device_downtime':
          case 'device_stop':
            displayText = `${data.code} - ${data.deviceName} 停机${data.downtimeHours}小时 (${this.parseTime(data.recordDay, '{y}-{m}-{d}')})`;
            break;
          case 'power_consumption':
          case 'electricity_cost':
            displayText = `${data.code} - 电耗${data.powerConsumption}kWh (${this.parseTime(data.recordDay, '{y}-{m}-{d}')})`;
            break;
          case 'dispatch_repair':
            displayText = `${data.code} - 派工至${data.repairEngineerName} (${this.parseTime(data.dispatchTime, '{y}-{m}-{d}')})`;
            break;
          case 'water_consumption':
          case 'water_cost':
            displayText = `${data.code} - 水耗${data.waterConsumption}m³ (${this.parseTime(data.recordDay, '{y}-{m}-{d}')})`;
            break;
          default:
            displayText = `${data.id} - ${data.name || '未知'}`;
        }

        this.selectedDataDisplay = displayText;

        // 自动填充审批内容
        let content = '';
        switch (this.form.approvalType) {
          case 'production_record':
            content = `申请审批产值记录：${data.code}，产值金额：${data.productionValue}元，记录日期：${this.parseTime(data.recordDay, '{y}-{m}-{d}')}`;
            break;
          case 'material_loss':
          case 'material_cost':
            content = `申请审批物料损耗：${data.code}，物料名称：${data.materialName}，损耗数量：${data.lossQuantity}个，损耗原因：${data.lossReason}`;
            break;
          case 'device_downtime':
          case 'device_stop':
            content = `申请审批设备停机记录：${data.code}，设备型号：${data.deviceName}，停机时长：${data.downtimeHours}小时`;
            break;
          case 'power_consumption':
          case 'electricity_cost':
            content = `申请审批电耗记录：${data.code}，电耗量：${data.powerConsumption}kWh，记录日期：${this.parseTime(data.recordDay, '{y}-{m}-{d}')}`;
            break;
          case 'water_consumption':
          case 'water_cost':
            content = `申请审批水耗记录：${data.code}，水耗量：${data.waterConsumption}m³，记录日期：${this.parseTime(data.recordDay, '{y}-{m}-{d}')}`;
            break;
        }

        if (content) {
          this.form.content = content;
        }

        // 审批数据字段显示详细的格式化内容，类似弹窗中的表格显示
        let detailedData = '';
        switch (this.form.approvalType) {
          case 'production_record':
            detailedData = `记录编号: ${data.code}\n客户名称: ${data.customerName}\n产值: ${data.productionValue}元\n记录日期: ${this.parseTime(data.recordDay, '{y}-{m}-{d}')}`;
            break;
          case 'material_loss':
          case 'material_cost':
            detailedData = `损耗编号: ${data.code}\n物料名称: ${data.materialName}\n损耗数量: ${data.lossQuantity}个\n单价: ${data.price}元\n损耗原因: ${data.lossReason}\n记录日期: ${this.parseTime(data.recordDay, '{y}-{m}-{d}')}`;
            break;
          case 'device_downtime':
          case 'device_stop':
            detailedData = `停机编号: ${data.code}\n设备型号: ${data.deviceName}\n停机时长: ${data.downtimeHours}小时\n开始时间: ${this.parseTime(data.startTime, '{y}-{m}-{d} {h}:{i}')}\n结束时间: ${this.parseTime(data.endTime, '{y}-{m}-{d} {h}:{i}')}`;
            break;
          case 'power_consumption':
          case 'electricity_cost':
            detailedData = `记录编号: ${data.code}\n客户名称: ${data.deviceName}\n电耗量: ${data.powerConsumption}kWh\n记录日期: ${this.parseTime(data.recordDay, '{y}-{m}-{d}')}`;
            break;
          case 'water_consumption':
          case 'water_cost':
            detailedData = `记录编号: ${data.code}\n客户名称: ${data.deviceName}\n水耗量: ${data.waterConsumption}m³\n记录日期: ${this.parseTime(data.recordDay, '{y}-{m}-{d}')}`;
            break;
          default:
            detailedData = displayText;
        }
        this.form.data = detailedData;
      }
    },

    /** 预览审批单 */
    handlePreview(row) {
      getTenantApprovalOrder(row.id).then(response => {
        this.previewData = response.data;
        this.previewProcessList = response.data.bsTenantApprovalOrderProcessList || [];
        this.previewVisible = true;
      }).catch(error => {
        console.error('获取审批单详情失败:', error);
        this.$modal.msgError('获取审批单详情失败');
      });
    },

    /** 审批通过 */
    handleApprove(row) {
      this.currentApprovalRow = row;
      this.approvalType = 'approve';
      this.approvalTitle = '审批通过';
      this.approvalForm.opinion = '';
      this.approvalVisible = true;
    },

    /** 审批驳回 */
    handleReject(row) {
      this.currentApprovalRow = row;
      this.approvalType = 'reject';
      this.approvalTitle = '审批驳回';
      this.approvalForm.opinion = '';
      this.approvalVisible = true;
    },

    /** 提交审批 */
    submitApproval() {
      if (this.approvalType === 'approve') {
        agreeTenantApprovalOrderWithOpinion(this.currentApprovalRow.id, this.approvalForm.opinion).then(() => {
          this.$modal.msgSuccess('审批通过成功');
          this.approvalVisible = false;
          // 根据当前模式刷新列表
          if (this.isPendingMode) {
            this.handlePendingList();
          } else {
            this.getList();
          }
          // 触发导航栏徽章更新事件
          this.$bus.$emit('updateTenantApprovalBadge');
        });
      } else if (this.approvalType === 'reject') {
        rejectTenantApprovalOrderWithOpinion(this.currentApprovalRow.id, this.approvalForm.opinion).then(() => {
          this.$modal.msgSuccess('审批驳回成功');
          this.approvalVisible = false;
          // 根据当前模式刷新列表
          if (this.isPendingMode) {
            this.handlePendingList();
          } else {
            this.getList();
          }
          // 触发导航栏徽章更新事件
          this.$bus.$emit('updateTenantApprovalBadge');
        });
      }
    },

    /** 检查价格查看权限 */
    checkViewPricePermission() {
      this.hasViewPricePermission = this.$auth.hasPermi('basic:tenant_approval_order:view_price')
    },

    /** 过滤审批内容中的价格信息 */
    filterContentPrice(content, approvalType) {
      if (!content) {
        return ''
      }

      // 如果有价格查看权限，直接返回原内容
      if (this.hasViewPricePermission) {
        return content
      }

      // 根据审批类型过滤价格信息
      let filteredContent = content

      if (approvalType === 'production_record') {
        // 产值记录：移除"产值：xxx"部分
        filteredContent = filteredContent.replace(/产值：[0-9.]+元?，?/g, '')
        filteredContent = filteredContent.replace(/产值金额：[0-9.]+元?，?/g, '')
      } else if (approvalType === 'material_cost') {
        // 物料损耗：移除价格相关信息
        filteredContent = filteredContent.replace(/单价：[0-9.]+，?/g, '')
        filteredContent = filteredContent.replace(/总金额：[0-9.]+，?/g, '')
        filteredContent = filteredContent.replace(/价格：[0-9.]+元?，?/g, '')
        filteredContent = filteredContent.replace(/金额：[0-9.]+元?，?/g, '')
      }

      return filteredContent
    }
  }
};
</script>

<style lang="scss" scoped>
.tenant-approval-order-container {
  .page-header {
    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    border-radius: 8px;
    padding: 24px;
    margin-bottom: 20px;
    color: white;

    .header-content {
      display: flex;
      justify-content: space-between;
      align-items: center;

      .header-left {
        display: flex;
        align-items: center;

        .header-icon {
          font-size: 32px;
          margin-right: 16px;
          opacity: 0.9;
        }

        .header-text {
          .page-title {
            margin: 0 0 4px 0;
            font-size: 24px;
            font-weight: 600;
          }

          .page-description {
            margin: 0;
            opacity: 0.8;
            font-size: 14px;
          }
        }
      }

      .add-btn {
        background: rgba(255, 255, 255, 0.2);
        border: 1px solid rgba(255, 255, 255, 0.3);
        color: white;

        &:hover {
          background: rgba(255, 255, 255, 0.3);
          border-color: rgba(255, 255, 255, 0.5);
        }
      }
    }
  }

  .search-card, .toolbar-card, .table-card {
    margin-bottom: 16px;
    border-radius: 8px;
    border: none;
    box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  }

  .toolbar-content {
    display: flex;
    justify-content: space-between;
    align-items: center;
  }

  .table-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 16px;

    .table-title {
      display: flex;
      align-items: center;
      font-size: 16px;
      font-weight: 600;
      color: #303133;
    }
  }

  .tenant-approval-order-table {
    .code-cell {
      display: flex;
      align-items: center;
    }

    .time-cell {
      display: flex;
      align-items: center;

      .time-icon {
        margin-right: 4px;
        color: #909399;
      }
    }

    .action-buttons {
      display: flex;
      gap: 4px;
      justify-content: center;
    }
  }

  // 待审批数据输入框样式
  .el-form-item {
    .el-input.is-disabled .el-input__inner {
      cursor: pointer;
      background-color: #f5f7fa;
    }

    .el-input-group__append .el-button {
      border-left: 0;
    }

    // 审批数据字段样式
    .el-textarea.is-disabled .el-textarea__inner {
      background-color: #f9f9f9;
      border-color: #e4e7ed;
      color: #606266;
      line-height: 1.6;
      font-family: 'Courier New', monospace;
      white-space: pre-line;
    }
  }
}

// 全局样式覆盖
::v-deep .el-card__body {
  padding: 20px;
}

::v-deep .el-table {
  .el-table__header-wrapper {
    .el-table__header {
      th {
        background-color: #f8f9fa !important;
        color: #606266;
        font-weight: 600;
      }
    }
  }
}

::v-deep .el-dialog {
  border-radius: 8px;

  .el-dialog__header {
    background-color: #f8f9fa;
    border-radius: 8px 8px 0 0;
    padding: 20px 24px;

    .el-dialog__title {
      font-size: 18px;
      font-weight: 600;
      color: #303133;
    }
  }

  .el-dialog__body {
    padding: 24px;
  }
}
</style>
