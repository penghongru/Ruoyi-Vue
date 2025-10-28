<template>
  <div class="app-container tenant-approval-container">
    <!-- 页面头部 -->
    <div class="page-header">
      <div class="header-content">
        <div class="header-left">
          <i class="el-icon-setting header-icon"></i>
          <div class="header-text">
            <h2 class="page-title">租户审批配置管理</h2>
            <p class="page-description">配置和管理租户专用的审批流程模板</p>
          </div>
        </div>
        <div class="header-right">
          <el-button
            type="primary"
            icon="el-icon-plus"
            size="medium"
            @click="handleAdd"
            v-hasPermi="['basic:tenant_approval:add']"
            class="add-btn"
          >
            新建审批配置
          </el-button>
        </div>
      </div>
    </div>

    <!-- 搜索区域 -->
    <el-card class="search-card" shadow="never" v-show="showSearch">
      <el-form ref="queryForm" :model="queryParams" :inline="true" label-width="80px" size="small">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="审批编号">
              <el-input
                v-model="queryParams.code"
                placeholder="请输入审批编号"
                clearable
                prefix-icon="el-icon-document"
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="审批名称">
              <el-input
                v-model="queryParams.name"
                placeholder="请输入审批名称"
                clearable
                prefix-icon="el-icon-edit-outline"
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="创建时间">
              <el-date-picker
                v-model="dateRange"
                type="daterange"
                range-separator="至"
                start-placeholder="开始日期"
                end-placeholder="结束日期"
                value-format="yyyy-MM-dd"
                size="small"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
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
              v-hasPermi="['basic:tenant_approval:edit']"
              :disabled="single"
              icon="el-icon-edit"
              size="small"
              type="primary"
              @click="handleUpdate"
            >
              修改
            </el-button>
            <el-button
              v-hasPermi="['basic:tenant_approval:remove']"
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
              <el-dropdown-item command="enable" :disabled="multiple">
                <i class="el-icon-check"></i> 批量启用
              </el-dropdown-item>
              <el-dropdown-item command="disable" :disabled="multiple">
                <i class="el-icon-close"></i> 批量禁用
              </el-dropdown-item>
              <el-dropdown-item command="export">
                <i class="el-icon-download"></i> 导出数据
              </el-dropdown-item>
              <el-dropdown-item command="jsonExport" :disabled="multiple">
                <i class="el-icon-download"></i> JSON导出
              </el-dropdown-item>
              <el-dropdown-item command="jsonImport">
                <i class="el-icon-upload2"></i> JSON导入
              </el-dropdown-item>
            </el-dropdown-menu>
          </el-dropdown>

          <el-button
            type="info"
            plain
            icon="el-icon-setting"
            size="small"
            @click="handleApprovalConfig"
            style="margin-left: 12px"
          >
            审批配置
          </el-button>
        </div>

        <div class="toolbar-right">
          <el-tooltip content="刷新" placement="top">
            <el-button icon="el-icon-refresh" size="small" circle @click="getList"></el-button>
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
          <el-tooltip content="列设置" placement="top">
            <el-button icon="el-icon-setting" size="small" circle @click="handleColumnSetting"></el-button>
          </el-tooltip>
        </div>
      </div>
    </el-card>

    <!-- 数据表格 -->
    <el-card class="table-card" shadow="never">
      <div class="table-header">
        <div class="table-title">
          <span>租户审批配置列表</span>
          <el-tag size="small" type="info" style="margin-left: 8px">
            共 {{ total }} 条
          </el-tag>
        </div>
        <div class="table-actions">
          <el-button-group size="small">
            <el-button
              :type="viewMode === 'table' ? 'primary' : ''"
              icon="el-icon-menu"
              @click="viewMode = 'table'"
            >
              表格视图
            </el-button>
            <el-button
              :type="viewMode === 'card' ? 'primary' : ''"
              icon="el-icon-s-grid"
              @click="viewMode = 'card'"
            >
              卡片视图
            </el-button>
          </el-button-group>
        </div>
      </div>

      <!-- 表格视图 -->
      <el-table
        v-if="viewMode === 'table'"
        v-loading="loading"
        :data="tenantApprovalList"
        @selection-change="handleSelectionChange"
        @row-click="onRowClick"
        class="tenant-approval-table"
        stripe
        :header-cell-style="{ background: '#f8f9fa', color: '#606266' }"
      >
        <el-table-column type="selection" width="50" align="center"/>

        <el-table-column label="审批编号" prop="code" width="140" show-overflow-tooltip v-if="columnVisible.code">
          <template slot-scope="scope">
            <div class="code-cell">
              <el-tag size="small" type="primary">{{ scope.row.code }}</el-tag>
            </div>
          </template>
        </el-table-column>

        <el-table-column label="审批名称" prop="name" min-width="300" show-overflow-tooltip v-if="columnVisible.name">
          <template slot-scope="scope">
            <div class="name-cell">
              <i class="el-icon-document-checked name-icon"></i>
              <span class="name-text">{{ scope.row.name }}</span>
            </div>
          </template>
        </el-table-column>

        <el-table-column label="审批步骤" width="120" align="center" v-if="columnVisible.stepCount">
          <template slot-scope="scope">
            <el-tag size="small" type="success">
              {{ scope.row.stepCount || 0 }} 步
            </el-tag>
          </template>
        </el-table-column>

        <el-table-column label="状态" width="100" align="center" v-if="columnVisible.status">
          <template slot-scope="scope">
            <el-switch
              v-model="scope.row.status"
              active-value="1"
              inactive-value="0"
              active-color="#13ce66"
              inactive-color="#ff4949"
              @change="handleStatusChange(scope.row)"
            />
          </template>
        </el-table-column>

        <el-table-column label="创建时间" prop="createTime" width="160" align="center" v-if="columnVisible.createTime">
          <template slot-scope="scope">
            <div class="time-cell">
              <i class="el-icon-time time-icon"></i>
              <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d}') }}</span>
            </div>
          </template>
        </el-table-column>

        <el-table-column label="操作" width="200" align="center" fixed="right">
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

              <el-tooltip content="编辑" placement="top">
                <el-button
                  v-hasPermi="['basic:tenant_approval:edit']"
                  icon="el-icon-edit"
                  size="mini"
                  type="success"
                  circle
                  @click="handleUpdate(scope.row)"
                />
              </el-tooltip>

              <el-tooltip content="复制" placement="top">
                <el-button
                  icon="el-icon-document-copy"
                  size="mini"
                  type="warning"
                  circle
                  @click="handleCopy(scope.row)"
                />
              </el-tooltip>

              <el-tooltip content="删除" placement="top">
                <el-button
                  v-hasPermi="['basic:tenant_approval:remove']"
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

      <!-- 卡片视图 -->
      <div v-else-if="viewMode === 'card'" class="card-container" v-loading="loading">
        <div v-if="tenantApprovalList.length === 0" class="empty-container">
          <el-empty description="暂无数据">
            <el-button type="primary" @click="handleAdd">创建第一个审批配置</el-button>
          </el-empty>
        </div>
        <div v-else class="card-grid">
          <div
            v-for="item in tenantApprovalList"
            :key="item.id"
            class="approval-card"
            :class="{ 'card-selected': selection.some(s => s.id === item.id) }"
            @click="handleCardClick(item)"
          >
            <div class="card-header">
              <div class="card-title">
                <el-checkbox
                  :value="selection.some(s => s.id === item.id)"
                  @change="handleCardSelection(item, $event)"
                  @click.stop
                />
                <span class="title-text">{{ item.name }}</span>
                <el-tag size="mini" :type="item.status === '1' ? 'success' : 'danger'">
                  {{ item.status === '1' ? '启用' : '禁用' }}
                </el-tag>
              </div>
              <el-dropdown @command="handleCardAction($event, item)" trigger="click" @click.stop>
                <el-button icon="el-icon-more" size="mini" type="text" />
                <el-dropdown-menu slot="dropdown">
                  <el-dropdown-item command="edit" icon="el-icon-edit">编辑</el-dropdown-item>
                  <el-dropdown-item command="copy" icon="el-icon-document-copy">复制</el-dropdown-item>
                  <el-dropdown-item command="delete" icon="el-icon-delete">删除</el-dropdown-item>
                </el-dropdown-menu>
              </el-dropdown>
            </div>
            <div class="card-content">
              <div class="card-info">
                <div class="info-item">
                  <span class="info-label">编号:</span>
                  <span class="info-value">{{ item.code }}</span>
                </div>
                <div class="info-item">
                  <span class="info-label">步骤:</span>
                  <el-tag size="mini" type="success">{{ item.stepCount || 0 }} 步</el-tag>
                </div>
                <div class="info-item">
                  <span class="info-label">创建时间:</span>
                  <span class="info-value">{{ parseTime(item.createTime, '{y}-{m}-{d}') }}</span>
                </div>
              </div>
            </div>
            <div class="card-footer">
              <span class="create-time">{{ parseTime(item.createTime, '{y}-{m}-{d}') }}</span>
            </div>
          </div>
        </div>
      </div>

      <!-- 分页 -->
      <pagination
        v-show="total > 0"
        :total="total"
        :page.sync="queryParams.pageNum"
        :limit.sync="queryParams.pageSize"
        @pagination="getList"
      />
    </el-card>

    <!-- 添加或修改租户审批配置对话框 -->
    <el-dialog
      :title="title"
      :visible.sync="open"
      width="90vw"
      append-to-body
      class="approval-dialog"
      :close-on-click-modal="false"
    >
      <el-form ref="form" :model="form" :rules="rules" label-width="120px" class="approval-form">
        <!-- 基本信息 -->
        <el-card class="form-card" shadow="never">
          <div slot="header" class="card-header">
            <i class="el-icon-info section-icon"></i>
            <span>基本信息</span>
          </div>

          <el-row :gutter="24">
            <el-col :span="8">
              <el-form-item label="审批编号" prop="code">
                <el-input
                  v-model="form.code"
                  placeholder="系统自动生成"
                  disabled
                  prefix-icon="el-icon-document"
                />
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="审批名称" prop="name">
                <el-input
                  v-model="form.name"
                  placeholder="请输入审批名称"
                  prefix-icon="el-icon-edit-outline"
                />
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="状态">
                <el-radio-group v-model="form.status">
                  <el-radio label="1">启用</el-radio>
                  <el-radio label="0">禁用</el-radio>
                </el-radio-group>
              </el-form-item>
            </el-col>
          </el-row>



          <el-form-item label="备注">
            <el-input
              v-model="form.remark"
              type="textarea"
              placeholder="请输入备注信息"
              :rows="3"
            />
          </el-form-item>
        </el-card>

        <!-- 审批步骤配置 -->
        <el-card class="form-card step-card" shadow="never">
          <div slot="header" class="card-header">
            <i class="el-icon-s-operation section-icon"></i>
            <span>审批步骤配置</span>
            <div class="section-actions">
              <el-button
                icon="el-icon-plus"
                size="small"
                type="primary"
                @click="handleAddBsTenantApprovalStep"
                class="add-step-btn"
              >
                添加步骤
              </el-button>
              <el-button
                icon="el-icon-delete"
                size="small"
                type="danger"
                :disabled="bsTenantApprovalStepSelection.length === 0"
                @click="handleDeleteBsTenantApprovalStep"
              >
                删除选中
              </el-button>
            </div>
          </div>

          <div class="step-container">
            <div v-if="bsTenantApprovalStepList.length === 0" class="empty-steps">
              <el-empty description="暂无审批步骤">
                <el-button type="primary" @click="handleAddBsTenantApprovalStep">添加第一个步骤</el-button>
              </el-empty>
            </div>

            <draggable
              v-else
              v-model="bsTenantApprovalStepList"
              group="steps"
              @start="onDragStart"
              @end="onDragEnd"
              class="step-list"
              ghost-class="step-ghost"
              chosen-class="step-chosen"
              drag-class="step-drag"
            >
              <transition-group type="transition" name="step-transition">
                <div
                  v-for="(step, index) in bsTenantApprovalStepList"
                  :key="step.tempId || step.id || index"
                  class="step-item"
                  :class="{ 'step-selected': isStepSelected(step) }"
                >
                  <div class="step-header">
                    <div class="step-number">
                      <i class="el-icon-rank"></i>
                      <span>步骤 {{ index + 1 }}</span>
                    </div>
                    <div class="step-controls">
                      <el-checkbox
                        v-model="step.selected"
                        @change="handleStepSelection"
                      />
                      <el-button
                        icon="el-icon-rank"
                        size="mini"
                        type="text"
                        class="drag-handle"
                        title="拖拽排序"
                      />
                      <el-button
                        icon="el-icon-delete"
                        size="mini"
                        type="text"
                        @click="removeStep(index)"
                        style="color: #f56c6c"
                      />
                    </div>
                  </div>

                  <div class="step-content">
                    <el-row :gutter="16">
                      <el-col :span="8">
                        <el-form-item
                          :prop="`bsTenantApprovalStepList.${index}.name`"
                          :rules="stepRules.name"
                          label="步骤名称"
                          class="step-form-item"
                        >
                          <el-input
                            v-model="step.name"
                            placeholder="如：部门审批、财务审批"
                            prefix-icon="el-icon-edit"
                          />
                        </el-form-item>
                      </el-col>
                      <el-col :span="10">
                        <el-form-item
                          :prop="`bsTenantApprovalStepList.${index}.approvalPeopleId`"
                          :rules="stepRules.approvalPeopleId"
                          label="租户审批人员"
                          class="step-form-item"
                        >
                          <user-selector
                            v-model="step.approvalPeopleId"
                            :user-name="step.approvalPeopleName"
                            @user-change="handleUserChange(step, $event)"
                          />
                        </el-form-item>
                      </el-col>
                      <el-col :span="6">
                        <el-form-item
                          label="排序权重"
                          class="step-form-item"
                        >
                          <el-input-number
                            v-model="step.sortWeight"
                            :min="1"
                            :max="999"
                            size="small"
                            style="width: 100%"
                          />
                        </el-form-item>
                      </el-col>
                    </el-row>
                  </div>
                </div>
              </transition-group>
            </draggable>
          </div>
        </el-card>

        <!-- 模块关联配置 -->
        <el-card class="form-card module-card" shadow="never">
          <div slot="header" class="card-header">
            <i class="el-icon-connection section-icon"></i>
            <span>基础数据模块关联配置</span>
            <el-tooltip content="选择需要使用此审批配置的基础数据模块" placement="top">
              <i class="el-icon-question" style="margin-left: 8px; color: #909399; cursor: help;"></i>
            </el-tooltip>
          </div>

          <div class="module-container">
            <el-checkbox-group v-model="form.linkedModuleTypes">
              <el-row :gutter="16">
                <el-col :span="8" v-for="module in moduleOptions" :key="module.type">
                  <el-checkbox :label="module.type" class="module-checkbox">
                    <span class="module-name">{{ module.name }}</span>
                  </el-checkbox>
                </el-col>
              </el-row>
            </el-checkbox-group>
          </div>
        </el-card>
      </el-form>

      <!-- 对话框底部 -->
      <div slot="footer" class="dialog-footer">
        <el-button @click="cancel">取 消</el-button>
        <el-button type="primary" @click="submitForm" :loading="submitLoading">
          <i class="el-icon-check"></i>
          {{ form.id ? '更新配置' : '创建配置' }}
        </el-button>
      </div>
    </el-dialog>

    <!-- 预览对话框 -->
    <el-dialog
      title="租户审批配置预览"
      :visible.sync="previewVisible"
      width="60vw"
      append-to-body
      class="preview-dialog"
    >
      <div class="preview-content">
        <div class="preview-header">
          <h3>{{ previewData.name }}</h3>
          <el-tag type="primary">{{ previewData.code }}</el-tag>
        </div>

        <div class="preview-flow">
          <div class="flow-title">审批流程</div>
          <div class="flow-steps">
            <div
              v-for="(step, index) in previewData.steps"
              :key="index"
              class="flow-step"
            >
              <div class="step-circle">{{ index + 1 }}</div>
              <div class="step-info">
                <div class="step-name">{{ step.name }}</div>
                <div class="step-approver">{{ step.approvalPeopleName }}</div>
              </div>
              <div v-if="index < previewData.steps.length - 1" class="step-arrow">
                <i class="el-icon-right"></i>
              </div>
            </div>
          </div>
        </div>
      </div>
    </el-dialog>

    <!-- 列设置对话框 -->
    <el-dialog
      title="列设置"
      :visible.sync="columnSettingVisible"
      width="400px"
      append-to-body
    >
      <div class="column-setting">
        <div class="setting-item" v-for="(label, key) in columnLabels" :key="key">
          <el-checkbox v-model="columnVisible[key]">{{ label }}</el-checkbox>
        </div>
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button @click="columnSettingVisible = false">取 消</el-button>
        <el-button type="primary" @click="handleColumnSettingSave">确 定</el-button>
      </div>
    </el-dialog>

    <!-- JSON导入对话框 -->
    <json-import-dialog
      v-model="jsonImportVisible"
      @success="handleImportSuccess"
    />

    <!-- JSON导出对话框 -->
    <json-export-dialog
      v-model="jsonExportVisible"
      :selected-ids="ids"
      :selected-data="selection"
    />

    <!-- 审批配置对话框 -->
    <module-approval-config
      :visible.sync="configVisible"
      @success="handleConfigSuccess"
    />
  </div>
</template>

<script>
import {
  listTenantApproval,
  getTenantApproval,
  delTenantApproval,
  addTenantApproval,
  updateTenantApproval,
  updateTenantApprovalStatus,
  exportTenantApprovalJson,
  importTenantApprovalJson
} from "@/api/basic/tenantApproval";
import UserSelector from './components/UserSelector.vue';
import JsonImportDialog from './components/JsonImportDialog.vue';
import JsonExportDialog from './components/JsonExportDialog.vue';
import ModuleApprovalConfig from '@/components/ModuleApprovalConfig';
import draggable from 'vuedraggable';

export default {
  name: "TenantApproval",
  components: {
    UserSelector,
    JsonImportDialog,
    JsonExportDialog,
    ModuleApprovalConfig,
    draggable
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
      // 租户审批配置表格数据
      tenantApprovalList: [],
      // 选中的数据
      selection: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 提交加载状态
      submitLoading: false,
      // 预览对话框
      previewVisible: false,
      previewData: {
        name: '',
        code: '',
        steps: []
      },
      // 审批步骤列表
      bsTenantApprovalStepList: [],
      // 步骤选择
      bsTenantApprovalStepSelection: [],
      // 临时ID计数器
      tempIdCounter: 1,
      // 视图模式
      viewMode: 'table',
      // 日期范围
      dateRange: [],
      // 列显示控制
      columnVisible: {
        code: true,
        name: true,
        stepCount: true,
        status: true,
        createTime: true
      },
      // 列设置对话框
      columnSettingVisible: false,
      // JSON导入导出对话框
      jsonImportVisible: false,
      jsonExportVisible: false,
      // 审批配置对话框
      configVisible: false,
      // 列标签
      columnLabels: {
        code: '审批编号',
        name: '审批名称',
        stepCount: '审批步骤',
        status: '状态',
        createTime: '创建时间'
      },
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        code: null,
        name: null,
        status: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        name: [
          { required: true, message: "审批名称不能为空", trigger: "blur" }
        ]
      },
      // 步骤表单校验
      stepRules: {
        name: [
          { required: true, message: "步骤名称不能为空", trigger: "blur" }
        ],
        approvalPeopleId: [
          { required: true, message: "审批人员不能为空", trigger: "change" }
        ]
      },
      // 模块选项
      moduleOptions: [
        { type: 'material_cost', name: '物料损耗' },
        { type: 'device_stop', name: '设备停机记录' },
        { type: 'electricity_cost', name: '电耗' },
        { type: 'water_cost', name: '水耗' },
        { type: 'production_record', name: '产值记录' },
        { type: 'dispatch_repair', name: '派工审批' },
        { type: 'fqc_record', name: 'FQC不良' }
      ]
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询租户审批配置列表 */
    getList() {
      this.loading = true;
      listTenantApproval(this.queryParams).then(response => {
        this.tenantApprovalList = response.rows;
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
        name: null,
        customerId: null,
        customerName: null,
        agentId: null,
        agentName: null,
        status: "1",
        delFlag: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
        remark: null,
        bsTenantApprovalStepList: [],
        linkedModuleTypes: []
      };
      this.bsTenantApprovalStepList = [];
      this.bsTenantApprovalStepSelection = [];
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.queryParams.params = {};
      if (null != this.dateRange && '' != this.dateRange) {
        this.queryParams.params["beginTime"] = this.dateRange[0];
        this.queryParams.params["endTime"] = this.dateRange[1];
      }
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.dateRange = [];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.selection = selection;
      this.ids = selection.map(item => item.id);
      this.single = selection.length !== 1;
      this.multiple = !selection.length;
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加租户审批配置";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids;
      getTenantApproval(id).then(response => {
        this.form = response.data;
        this.bsTenantApprovalStepList = response.data.bsTenantApprovalStepList || [];
        // 为每个步骤添加临时ID和选择状态
        this.bsTenantApprovalStepList.forEach((step, index) => {
          if (!step.tempId) {
            step.tempId = `temp_${this.tempIdCounter++}`;
          }
          step.selected = false;
        });
        // 同步设置表单数据中的步骤列表
        this.form.bsTenantApprovalStepList = [...this.bsTenantApprovalStepList];
        // 设置关联的模块类型列表
        this.form.linkedModuleTypes = response.data.linkedModuleTypes || [];
        this.open = true;
        this.title = "修改租户审批配置";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          // 验证步骤
          if (this.bsTenantApprovalStepList.length === 0) {
            this.$modal.msgError("请至少添加一个审批步骤");
            return;
          }

          // 更新步骤排序权重
          this.bsTenantApprovalStepList.forEach((step, index) => {
            step.sortWeight = index + 1;
          });

          this.submitLoading = true;
          this.form.bsTenantApprovalStepList = this.bsTenantApprovalStepList;

          if (this.form.id != null) {
            updateTenantApproval(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            }).finally(() => {
              this.submitLoading = false;
            });
          } else {
            addTenantApproval(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            }).finally(() => {
              this.submitLoading = false;
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除租户审批配置编号为"' + ids + '"的数据项？').then(function() {
        return delTenantApproval(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 状态修改 */
    handleStatusChange(row) {
      let text = row.status === "1" ? "启用" : "停用";
      this.$modal.confirm('确认要"' + text + '""' + row.name + '"吗？').then(function() {
        return updateTenantApprovalStatus(row.id, row.status);
      }).then(() => {
        this.$modal.msgSuccess(text + "成功");
      }).catch(function() {
        row.status = row.status === "0" ? "1" : "0";
      });
    },
    /** 批量操作 */
    handleBatchAction(command) {
      switch (command) {
        case 'enable':
          this.handleBatchStatus('1');
          break;
        case 'disable':
          this.handleBatchStatus('0');
          break;
        case 'export':
          this.handleExport();
          break;
        case 'jsonExport':
          this.handleJsonExport();
          break;
        case 'jsonImport':
          this.handleJsonImport();
          break;
      }
    },
    /** 批量状态修改 */
    handleBatchStatus(status) {
      const text = status === "1" ? "启用" : "停用";
      this.$modal.confirm('确认要' + text + '选中的数据项吗？').then(() => {
        const promises = this.ids.map(id => updateTenantApprovalStatus(id, status));
        Promise.all(promises).then(() => {
          this.$modal.msgSuccess(text + "成功");
          this.getList();
        });
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('basic/tenant_approval/export', {
        ...this.queryParams
      }, `tenant_approval_${new Date().getTime()}.xlsx`);
    },
    /** JSON导出 */
    handleJsonExport() {
      if (this.ids.length === 0) {
        this.$modal.msgError("请选择要导出的数据");
        return;
      }
      this.jsonExportVisible = true;
    },
    /** JSON导入 */
    handleJsonImport() {
      this.jsonImportVisible = true;
    },
    /** 导入成功回调 */
    handleImportSuccess() {
      this.getList();
    },
    /** 审批配置按钮操作 */
    handleApprovalConfig() {
      this.configVisible = true;
    },
    /** 审批配置成功回调 */
    handleConfigSuccess() {
      this.$modal.msgSuccess('审批配置保存成功');
    },
    /** 预览配置 */
    handlePreview(row) {
      // 获取该审批配置的详细信息，包括步骤数据
      getTenantApproval(row.id).then(response => {
        this.previewData = {
          name: response.data.name,
          code: response.data.code,
          steps: response.data.bsTenantApprovalStepList || []
        };
        this.previewVisible = true;
      }).catch(error => {
        console.error('获取审批配置详情失败:', error);
        this.$modal.msgError('获取审批配置详情失败');
      });
    },
    /** 复制 */
    handleCopy(row) {
      this.reset();
      this.form = { ...row };
      this.form.id = null;
      this.form.code = null;
      this.form.name = row.name + "_副本";
      this.open = true;
      this.title = "复制租户审批配置";
    },
    /** 行点击事件 */
    onRowClick(row) {
      // 可以添加行点击逻辑
    },

    // ==================== 审批步骤管理 ====================
    /** 添加审批步骤 */
    handleAddBsTenantApprovalStep() {
      const newStep = {
        id: null,
        tempId: `temp_${this.tempIdCounter++}`,
        approvalId: null,
        name: '',
        approvalPeopleId: null,
        approvalPeopleName: '',
        sortWeight: this.bsTenantApprovalStepList.length + 1,
        selected: false,
        delFlag: "0",
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
        remark: null
      };
      this.bsTenantApprovalStepList.push(newStep);
      this.form.bsTenantApprovalStepList = [...this.bsTenantApprovalStepList];
    },

    /** 删除选中的审批步骤 */
    handleDeleteBsTenantApprovalStep() {
      const selectedSteps = this.bsTenantApprovalStepList.filter(step => step.selected);
      if (selectedSteps.length === 0) {
        this.$modal.msgWarning("请选择要删除的步骤");
        return;
      }

      this.$modal.confirm(`确认要删除选中的 ${selectedSteps.length} 个审批步骤吗？`).then(() => {
        this.bsTenantApprovalStepList = this.bsTenantApprovalStepList.filter(step => !step.selected);
        // 重新设置排序权重
        this.bsTenantApprovalStepList.forEach((step, index) => {
          step.sortWeight = index + 1;
        });
        this.form.bsTenantApprovalStepList = [...this.bsTenantApprovalStepList];
        this.bsTenantApprovalStepSelection = [];
        this.$modal.msgSuccess("删除成功");
      });
    },

    /** 删除单个步骤 */
    removeStep(index) {
      this.$modal.confirm('确认要删除这个审批步骤吗？').then(() => {
        this.bsTenantApprovalStepList.splice(index, 1);
        // 重新设置排序权重
        this.bsTenantApprovalStepList.forEach((step, idx) => {
          step.sortWeight = idx + 1;
        });
        this.form.bsTenantApprovalStepList = [...this.bsTenantApprovalStepList];
        this.$modal.msgSuccess("删除成功");
      });
    },

    /** 步骤选择变化 */
    handleStepSelection() {
      this.bsTenantApprovalStepSelection = this.bsTenantApprovalStepList.filter(step => step.selected);
    },

    /** 判断步骤是否被选中 */
    isStepSelected(step) {
      return step.selected;
    },

    /** 用户选择变化 */
    handleUserChange(step, userInfo) {
      step.approvalPeopleId = userInfo.userId;
      step.approvalPeopleName = userInfo.userName;
    },

    /** 拖拽开始 */
    onDragStart() {
      // 拖拽开始时的处理
    },

    /** 拖拽结束 */
    onDragEnd() {
      // 重新设置排序权重
      this.bsTenantApprovalStepList.forEach((step, index) => {
        step.sortWeight = index + 1;
      });
      this.form.bsTenantApprovalStepList = [...this.bsTenantApprovalStepList];
    },



    // ==================== 视图模式相关 ====================
    /** 卡片点击事件 */
    handleCardClick(item) {
      // 可以添加卡片点击逻辑，比如显示详情
    },

    /** 卡片选择 */
    handleCardSelection(item, checked) {
      if (checked) {
        if (!this.selection.some(s => s.id === item.id)) {
          this.selection.push(item);
        }
      } else {
        this.selection = this.selection.filter(s => s.id !== item.id);
      }
      this.ids = this.selection.map(item => item.id);
      this.single = this.selection.length !== 1;
      this.multiple = !this.selection.length;
    },

    /** 卡片操作 */
    handleCardAction(command, item) {
      switch (command) {
        case 'edit':
          this.handleUpdate(item);
          break;
        case 'copy':
          this.handleCopy(item);
          break;
        case 'delete':
          this.handleDelete(item);
          break;
      }
    },

    /** 列设置 */
    handleColumnSetting() {
      this.columnSettingVisible = true;
    },

    /** 列设置保存 */
    handleColumnSettingSave() {
      this.columnSettingVisible = false;
      this.$modal.msgSuccess("列设置已保存");
    }
  }
};
</script>

<style lang="scss" scoped>
.tenant-approval-container {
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

    .table-actions {
      display: flex;
      align-items: center;
    }
  }

  // 卡片视图样式
  .card-container {
    .empty-container {
      text-align: center;
      padding: 60px 0;
    }

    .card-grid {
      display: grid;
      grid-template-columns: repeat(auto-fill, minmax(320px, 1fr));
      gap: 20px;
      margin-top: 16px;

      .approval-card {
        background: white;
        border: 1px solid #e4e7ed;
        border-radius: 8px;
        padding: 20px;
        cursor: pointer;
        transition: all 0.3s ease;
        position: relative;

        &:hover {
          border-color: #409eff;
          box-shadow: 0 4px 12px rgba(64, 158, 255, 0.15);
          transform: translateY(-2px);
        }

        &.card-selected {
          border-color: #409eff;
          box-shadow: 0 0 0 2px rgba(64, 158, 255, 0.2);
        }

        .card-header {
          display: flex;
          justify-content: space-between;
          align-items: flex-start;
          margin-bottom: 16px;

          .card-title {
            display: flex;
            align-items: center;
            flex: 1;

            .title-text {
              font-size: 16px;
              font-weight: 600;
              color: #303133;
              margin: 0 12px;
              flex: 1;
            }
          }
        }

        .card-content {
          .card-info {
            .info-item {
              display: flex;
              justify-content: space-between;
              align-items: center;
              margin-bottom: 8px;

              .info-label {
                color: #909399;
                font-size: 14px;
              }

              .info-value {
                color: #606266;
                font-size: 14px;
                font-weight: 500;
              }
            }
          }
        }

        .card-footer {
          margin-top: 16px;
          padding-top: 16px;
          border-top: 1px solid #f0f0f0;
          display: flex;
          justify-content: space-between;
          align-items: center;

          .create-time {
            color: #909399;
            font-size: 12px;
          }
        }
      }
    }
  }

  .tenant-approval-table {
    .code-cell {
      display: flex;
      align-items: center;
    }

    .name-cell {
      display: flex;
      align-items: center;

      .name-icon {
        margin-right: 8px;
        color: #409eff;
      }

      .name-text {
        font-weight: 500;
      }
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

  // 审批配置对话框样式
  .approval-form {
    .form-card {
      margin-bottom: 20px;
      border: 1px solid #e4e7ed;

      .card-header {
        display: flex;
        justify-content: space-between;
        align-items: center;
        font-weight: 600;
        color: #303133;

        .section-icon {
          margin-right: 8px;
          color: #409eff;
        }

        .section-actions {
          display: flex;
          gap: 8px;

          .add-step-btn {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            border: none;
            color: white;
          }
        }
      }
    }

    .step-card {
      .step-container {
        .empty-steps {
          text-align: center;
          padding: 40px 0;
        }

        .step-list {
          .step-item {
            background: #f8f9fa;
            border: 1px solid #e9ecef;
            border-radius: 8px;
            margin-bottom: 16px;
            transition: all 0.3s ease;

            &.step-selected {
              border-color: #409eff;
              box-shadow: 0 0 0 2px rgba(64, 158, 255, 0.2);
            }

            .step-header {
              display: flex;
              justify-content: space-between;
              align-items: center;
              padding: 12px 16px;
              background: #ffffff;
              border-bottom: 1px solid #e9ecef;
              border-radius: 8px 8px 0 0;

              .step-number {
                display: flex;
                align-items: center;
                font-weight: 600;
                color: #409eff;

                i {
                  margin-right: 8px;
                }
              }

              .step-controls {
                display: flex;
                align-items: center;
                gap: 8px;

                .drag-handle {
                  cursor: move;
                  color: #909399;
                }
              }
            }

            .step-content {
              padding: 16px;

              .step-form-item {
                margin-bottom: 0;
              }
            }
          }

          .step-ghost {
            opacity: 0.5;
          }

          .step-chosen {
            transform: rotate(5deg);
          }

          .step-drag {
            transform: rotate(5deg);
          }
        }
      }
    }
  }



  // 列设置对话框样式
  .column-setting {
    .setting-item {
      margin-bottom: 12px;
      padding: 8px 0;
      border-bottom: 1px solid #f0f0f0;

      &:last-child {
        border-bottom: none;
      }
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

::v-deep .approval-dialog {
  .el-dialog {
    border-radius: 8px;

    .el-dialog__header {
      background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
      border-radius: 8px 8px 0 0;
      padding: 20px 24px;

      .el-dialog__title {
        font-size: 18px;
        font-weight: 600;
        color: white;
      }

      .el-dialog__headerbtn {
        .el-dialog__close {
          color: white;
          font-size: 18px;
        }
      }
    }

    .el-dialog__body {
      padding: 24px;
      max-height: 70vh;
      overflow-y: auto;
    }

    .dialog-footer {
      display: flex;
      justify-content: space-between;
      align-items: center;
      padding: 16px 24px;
      background: #f8f9fa;
      border-radius: 0 0 8px 8px;

      .footer-left {
        // 左侧按钮样式
      }

      .footer-right {
        display: flex;
        gap: 12px;
      }
    }
  }
}



::v-deep .preview-dialog {
  .el-dialog {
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
      padding: 0;
    }
  }

  /* 确保预览样式不被覆盖 */
  .preview-content {
    padding: 20px !important;
  }

  .flow-steps {
    display: flex !important;
    align-items: center !important;
    flex-wrap: wrap !important;
    gap: 16px !important;
  }

  .flow-step {
    display: flex !important;
    align-items: center !important;
    background: white !important;
    border: 2px solid #ebeef5 !important;
    border-radius: 12px !important;
    padding: 16px !important;
    min-width: 200px !important;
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

/* 预览对话框 */
.preview-dialog .preview-content {
  padding: 20px;
}

.preview-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
  padding-bottom: 16px;
  border-bottom: 2px solid #ebeef5;
}

.preview-header h3 {
  margin: 0;
  color: #303133;
  font-size: 20px;
}

.flow-title {
  font-size: 16px;
  font-weight: 600;
  color: #303133;
  margin-bottom: 16px;
}

.flow-steps {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
  gap: 16px;
}

.flow-step {
  display: flex;
  align-items: center;
  background: white;
  border: 2px solid #ebeef5;
  border-radius: 12px;
  padding: 16px;
  min-width: 200px;
}

.step-circle {
  width: 32px;
  height: 32px;
  border-radius: 50%;
  background: #409eff;
  color: white;
  display: flex;
  align-items: center;
  justify-content: center;
  font-weight: 600;
  margin-right: 12px;
  flex-shrink: 0;
}

.step-info {
  flex: 1;
}

.step-name {
  font-weight: 600;
  color: #303133;
  margin-bottom: 4px;
}

.step-approver {
  color: #606266;
  font-size: 14px;
  margin-bottom: 2px;
}

.step-arrow {
  margin: 0 8px;
  color: #c0c4cc;
  font-size: 18px;
}

/* 模块关联配置 */
.module-card {
  margin-top: 16px;
}

.module-container {
  padding: 16px;
}

.module-checkbox {
  width: 100%;
  margin-bottom: 12px;
  padding: 12px;
  border: 1px solid #ebeef5;
  border-radius: 4px;
  transition: all 0.3s;
}

.module-checkbox:hover {
  border-color: #409eff;
  background-color: #f5f7fa;
}

.module-checkbox.is-checked {
  border-color: #409eff;
  background-color: #ecf5ff;
}

.module-name {
  font-size: 14px;
  color: #606266;
  font-weight: 500;
}
</style>
