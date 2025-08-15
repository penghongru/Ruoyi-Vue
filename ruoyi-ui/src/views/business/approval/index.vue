<template>
  <div class="app-container approval-container">
    <!-- 页面头部 -->
    <div class="page-header">
      <div class="header-content">
        <div class="header-left">
          <i class="el-icon-setting header-icon"></i>
          <div class="header-text">
            <h2 class="page-title">审批配置管理</h2>
            <p class="page-description">配置和管理审批流程模板</p>
          </div>
        </div>
        <div class="header-right">
          <el-button
            type="primary"
            icon="el-icon-plus"
            size="medium"
            @click="handleAdd"
            v-hasPermi="['business:approval:add']"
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
              v-hasPermi="['business:approval:edit']"
              :disabled="single"
              icon="el-icon-edit"
              size="small"
              type="primary"
              @click="handleUpdate"
            >
              修改
            </el-button>
            <el-button
              v-hasPermi="['business:approval:remove']"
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
            </el-dropdown-menu>
          </el-dropdown>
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
          <span>审批配置列表</span>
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
        :data="approvalList"
        @selection-change="handleSelectionChange"
        @row-click="onRowClick"
        class="approval-table"
        stripe
        :header-cell-style="{ background: '#f8f9fa', color: '#606266' }"
      >
        <el-table-column type="selection" width="50" align="center"/>

        <el-table-column label="审批编号" prop="code" width="140" show-overflow-tooltip>
          <template slot-scope="scope">
            <div class="code-cell">
              <el-tag size="small" type="primary">{{ scope.row.code }}</el-tag>
            </div>
          </template>
        </el-table-column>

        <el-table-column label="审批名称" prop="name" min-width="200" show-overflow-tooltip>
          <template slot-scope="scope">
            <div class="name-cell">
              <i class="el-icon-document-checked name-icon"></i>
              <span class="name-text">{{ scope.row.name }}</span>
            </div>
          </template>
        </el-table-column>

        <el-table-column label="审批步骤" width="120" align="center">
          <template slot-scope="scope">
            <el-tag size="small" type="success">
              {{ getStepCount(scope.row.id) }} 步
            </el-tag>
          </template>
        </el-table-column>

        <el-table-column label="状态" width="100" align="center">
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

        <el-table-column label="创建时间" prop="createTime" width="160" align="center">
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
                  v-hasPermi="['business:approval:edit']"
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
                  v-hasPermi="['business:approval:remove']"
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
      <div v-if="viewMode === 'card'" class="card-view">
        <el-row :gutter="20">
          <el-col :span="8" v-for="item in approvalList" :key="item.id">
            <div class="approval-card" @click="handleCardClick(item)">
              <div class="card-header">
                <div class="card-title">
                  <i class="el-icon-document-checked"></i>
                  <span>{{ item.name }}</span>
                </div>
                <div class="card-actions">
                  <el-dropdown @command="(command) => handleCardAction(command, item)">
                    <el-button type="text" icon="el-icon-more"></el-button>
                    <el-dropdown-menu slot="dropdown">
                      <el-dropdown-item command="edit">编辑</el-dropdown-item>
                      <el-dropdown-item command="copy">复制</el-dropdown-item>
                      <el-dropdown-item command="delete" divided>删除</el-dropdown-item>
                    </el-dropdown-menu>
                  </el-dropdown>
                </div>
              </div>
              <div class="card-content">
                <div class="card-info">
                  <div class="info-item">
                    <span class="label">编号：</span>
                    <el-tag size="mini" type="primary">{{ item.code }}</el-tag>
                  </div>
                  <div class="info-item">
                    <span class="label">步骤：</span>
                    <el-tag size="mini" type="success">{{ getStepCount(item.id) }} 步</el-tag>
                  </div>
                  <div class="info-item">
                    <span class="label">状态：</span>
                    <el-tag size="mini" :type="item.status === '1' ? 'success' : 'danger'">
                      {{ item.status === '1' ? '启用' : '禁用' }}
                    </el-tag>
                  </div>
                </div>
                <div class="card-time">
                  <i class="el-icon-time"></i>
                  <span>{{ parseTime(item.createTime, '{y}-{m}-{d}') }}</span>
                </div>
              </div>
            </div>
          </el-col>
        </el-row>
      </div>

      <!-- 分页 -->
      <div class="pagination-container">
        <el-pagination
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
          :current-page="queryParams.pageNum"
          :page-sizes="[10, 20, 30, 50]"
          :page-size="queryParams.pageSize"
          layout="total, sizes, prev, pager, next, jumper"
          :total="total"
          background
        />
      </div>
    </el-card>



    <!-- 添加或修改审批配置对话框 -->
    <!-- 表单对话框 -->
    <el-dialog
      :title="title"
      :visible.sync="open"
      width="90vw"
      top="5vh"
      append-to-body
      :close-on-click-modal="false"
      class="approval-dialog"
    >
      <el-form ref="form" :model="form" :rules="rules" label-width="120px" class="approval-form">
        <!-- 基本信息 -->
        <el-card shadow="never" class="form-section">
          <div slot="header" class="section-header">
            <i class="el-icon-info section-icon"></i>
            <span>基本信息</span>
          </div>
          <el-row :gutter="24">
            <el-col :span="8">
              <el-form-item label="审批编号">
                <el-input
                  v-model="form.code"
                  :placeholder="form.id ? '系统生成的编号' : '系统自动生成'"
                  :disabled="true"
                  prefix-icon="el-icon-document"
                >
                  <template slot="prepend">
                    <i class="el-icon-lock"></i>
                  </template>
                </el-input>
              </el-form-item>
            </el-col>
            <el-col :span="16">
              <el-form-item label="审批名称" prop="name">
                <el-input
                  v-model="form.name"
                  placeholder="请输入审批名称，如：采购申请审批、报销审批等"
                  prefix-icon="el-icon-edit-outline"
                  maxlength="50"
                  show-word-limit
                />
              </el-form-item>
            </el-col>
          </el-row>
        </el-card>

        <!-- 审批步骤配置 -->
        <el-card shadow="never" class="form-section step-section">
          <div slot="header" class="section-header">
            <i class="el-icon-s-operation section-icon"></i>
            <span>审批步骤配置</span>
            <div class="section-actions">
              <el-button
                icon="el-icon-plus"
                size="small"
                type="primary"
                @click="handleAddBsApprovalStep"
                class="add-step-btn"
              >
                添加步骤
              </el-button>
              <el-button
                icon="el-icon-delete"
                size="small"
                type="danger"
                :disabled="bsApprovalStepSelection.length === 0"
                @click="handleDeleteBsApprovalStep"
              >
                删除选中
              </el-button>
            </div>
          </div>

          <div class="step-container">
            <div v-if="bsApprovalStepList.length === 0" class="empty-steps">
              <el-empty description="暂无审批步骤">
                <el-button type="primary" @click="handleAddBsApprovalStep">添加第一个步骤</el-button>
              </el-empty>
            </div>

            <draggable
              v-else
              v-model="bsApprovalStepList"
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
                  v-for="(step, index) in bsApprovalStepList"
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
                      <el-col :span="6">
                        <el-form-item
                          :prop="`bsApprovalStepList.${index}.name`"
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
                      <el-col :span="6">
                        <el-form-item
                          label="审批金额"
                          class="step-form-item"
                        >
                          <el-input
                            v-model="step.amount"
                            placeholder="审批金额上限"
                            prefix-icon="el-icon-money"
                          >
                            <template slot="append">元</template>
                          </el-input>
                        </el-form-item>
                      </el-col>
                      <el-col :span="8">
                        <el-form-item
                          :prop="`bsApprovalStepList.${index}.approvalPeopleId`"
                          :rules="stepRules.approvalPeopleId"
                          label="审批人员"
                          class="step-form-item"
                        >
                          <user-selector
                            v-model="step.approvalPeopleId"
                            :user-name="step.approvalPeopleName"
                            @user-change="handleUserChange(step, $event)"
                          />
                        </el-form-item>
                      </el-col>
                      <el-col :span="4">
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
      </el-form>

      <!-- 对话框底部 -->
      <div slot="footer" class="dialog-footer">
        <div class="footer-left">
          <el-button @click="handlePreviewForm" icon="el-icon-view">预览配置</el-button>
        </div>
        <div class="footer-right">
          <el-button @click="cancel">取 消</el-button>
          <el-button type="primary" @click="submitForm" :loading="submitLoading">
            <i class="el-icon-check"></i>
            {{ form.id ? '更新配置' : '创建配置' }}
          </el-button>
        </div>
      </div>
    </el-dialog>
    <!-- 预览对话框 -->
    <el-dialog
      title="审批配置预览"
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
                <div class="step-amount" v-if="step.amount">
                  金额上限：{{ step.amount }}元
                </div>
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
        <el-checkbox-group v-model="visibleColumns">
          <div v-for="column in allColumns" :key="column.key" class="column-item">
            <el-checkbox :label="column.key">{{ column.label }}</el-checkbox>
          </div>
        </el-checkbox-group>
      </div>
      <div slot="footer">
        <el-button @click="columnSettingVisible = false">取消</el-button>
        <el-button type="primary" @click="handleColumnConfirm">确定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {addApproval, delApproval, getApproval, listApproval, updateApproval, updateApprovalStatus} from "@/api/business/approval";
import UserSelector from './components/UserSelector.vue'
import draggable from 'vuedraggable'

export default {
  name: "Approval",
  components: {
    UserSelector,
    draggable
  },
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
      // 提交加载状态
      submitLoading: false,
      // 选中数组
      ids: [],
      // 子表选中数据
      checkedBsApprovalStep: [],
      // 步骤选中数据
      bsApprovalStepSelection: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 审批配置表格数据
      approvalList: [],
      // 审批配置步骤表格数据
      bsApprovalStepList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 日期范围
      dateRange: [],
      // 视图模式
      viewMode: 'table',
      // 预览对话框
      previewVisible: false,
      previewData: {
        name: '',
        code: '',
        steps: []
      },
      // 列设置
      columnSettingVisible: false,
      visibleColumns: ['code', 'name', 'steps', 'status', 'createTime'],
      allColumns: [
        { key: 'code', label: '审批编号' },
        { key: 'name', label: '审批名称' },
        { key: 'steps', label: '审批步骤' },
        { key: 'status', label: '状态' },
        { key: 'createTime', label: '创建时间' }
      ],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        code: null,
        name: null,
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
          { required: true, message: "请选择审批人员", trigger: "change" }
        ]
      },
      // 临时ID计数器
      tempIdCounter: 1
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询审批配置列表 */
    getList() {
      this.loading = true;
      const params = { ...this.queryParams }

      // 处理日期范围
      if (this.dateRange && this.dateRange.length === 2) {
        params.beginTime = this.dateRange[0]
        params.endTime = this.dateRange[1]
      }

      listApproval(params).then(response => {
        this.approvalList = response.rows;
        this.total = response.total;
        this.loading = false;

        // 临时调试：打印第一条数据看看结构
        if (response.rows && response.rows.length > 0) {
          console.log('第一条审批配置数据:', response.rows[0]);
        }
      });
    },

    /** 获取步骤数量 */
    getStepCount(approvalId) {
      // 从审批配置数据中查找对应的步骤数量
      const approval = this.approvalList.find(item => item.id === approvalId);
      if (approval && approval.stepCount !== undefined) {
        return approval.stepCount;
      }
      return 0;
    },

    /** 处理状态变更 */
    handleStatusChange(row) {
      const text = row.status === '1' ? '启用' : '禁用';
      this.$modal.confirm(`确认要${text}"${row.name}"吗？`).then(() => {
        updateApprovalStatus(row.id, row.status).then(() => {
          this.$modal.msgSuccess(`${text}成功`);
        }).catch(() => {
          // 如果更新失败，恢复原状态
          row.status = row.status === '1' ? '0' : '1';
        });
      }).catch(() => {
        // 如果取消操作，恢复原状态
        row.status = row.status === '1' ? '0' : '1';
      });
    },

    /** 处理批量操作 */
    handleBatchAction(command) {
      if (command === 'export') {
        this.handleExport();
        return;
      }

      if (this.multiple) {
        this.$modal.msgError('请选择要操作的数据');
        return;
      }

      const text = command === 'enable' ? '启用' : '禁用';
      this.$modal.confirm(`确认要批量${text}选中的审批配置吗？`).then(() => {
        // 这里调用批量操作接口
        this.$modal.msgSuccess(`批量${text}成功`);
        this.getList();
      });
    },

    /** 列设置 */
    handleColumnSetting() {
      this.columnSettingVisible = true;
    },

    /** 确认列设置 */
    handleColumnConfirm() {
      this.columnSettingVisible = false;
      this.$message.success('列设置已保存');
    },

    /** 预览配置 */
    handlePreview(row) {
      // 获取该审批配置的详细信息，包括步骤数据
      getApproval(row.id).then(response => {
        this.previewData = {
          name: response.data.name,
          code: response.data.code,
          steps: response.data.bsApprovalStepList || []
        };
        this.previewVisible = true;
      }).catch(error => {
        console.error('获取审批配置详情失败:', error);
        this.$modal.msgError('获取审批配置详情失败');
      });
    },

    /** 复制配置 */
    handleCopy(row) {
      this.$modal.confirm(`确认要复制审批配置"${row.name}"吗？`).then(() => {
        // 获取完整的审批配置数据，包括步骤信息
        getApproval(row.id).then(response => {
          const originalData = response.data;

          // 复制基本信息
          this.form = {
            id: null,
            code: null, // 编号由系统自动生成
            name: `${originalData.name}_副本`,
            status: originalData.status || "1",
            delFlag: "0",
            createBy: null,
            createTime: null,
            updateBy: null,
            updateTime: null,
            bsApprovalStepList: [] // 初始化步骤列表
          };

          // 复制审批步骤，清除ID和关联ID
          this.bsApprovalStepList = (originalData.bsApprovalStepList || []).map((step, index) => ({
            id: null, // 清除原ID
            tempId: `temp_${this.tempIdCounter++}`, // 添加临时ID
            approvalId: null, // 清除关联ID
            name: step.name,
            amount: step.amount,
            approvalPeopleId: step.approvalPeopleId,
            approvalPeopleName: step.approvalPeopleName,
            sortWeight: index + 1, // 重新设置排序权重
            selected: false,
            delFlag: "0",
            createBy: null,
            createTime: null,
            updateBy: null,
            updateTime: null
          }));

          // 同步更新表单数据中的步骤列表
          this.form.bsApprovalStepList = [...this.bsApprovalStepList];

          this.title = "复制审批配置";
          this.open = true;
        }).catch(error => {
          console.error('获取审批配置详情失败:', error);
          this.$modal.msgError('获取审批配置详情失败，无法复制');
        });
      });
    },

    /** 卡片点击 */
    handleCardClick(item) {
      this.handleUpdate(item);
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

    /** 分页大小变更 */
    handleSizeChange(val) {
      this.queryParams.pageSize = val;
      this.getList();
    },

    /** 当前页变更 */
    handleCurrentChange(val) {
      this.queryParams.pageNum = val;
      this.getList();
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
        code: null, // 编号由后端自动生成
        name: null,
        status: "1", // 默认启用状态
        delFlag: "0", // 默认为正常状态
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
        bsApprovalStepList: [] // 初始化步骤列表
      };
      this.bsApprovalStepList = [];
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
      this.reset();
      this.open = true;
      this.title = "添加审批配置";
      // 新增时编号为空，由后端自动生成
      this.form.code = null;
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getApproval(id).then(response => {
        this.form = response.data;
        this.bsApprovalStepList = response.data.bsApprovalStepList || [];
        // 同步设置表单数据中的步骤列表
        this.form.bsApprovalStepList = [...this.bsApprovalStepList];
        this.open = true;
        this.title = "修改审批配置";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          // 验证步骤
          if (this.bsApprovalStepList.length === 0) {
            this.$modal.msgError("请至少添加一个审批步骤");
            return;
          }

          // 更新步骤排序权重
          this.bsApprovalStepList.forEach((step, index) => {
            step.sortWeight = index + 1;
          });

          this.submitLoading = true;
          this.form.bsApprovalStepList = this.bsApprovalStepList;

          if (this.form.id != null) {
            updateApproval(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            }).finally(() => {
              this.submitLoading = false;
            });
          } else {
            addApproval(this.form).then(response => {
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

    /** 拖拽开始 */
    onDragStart() {
      // 拖拽开始时的处理
    },

    /** 拖拽结束 */
    onDragEnd() {
      // 更新排序权重
      this.bsApprovalStepList.forEach((step, index) => {
        step.sortWeight = index + 1;
      });
    },

    /** 步骤选择变更 */
    handleStepSelection() {
      this.bsApprovalStepSelection = this.bsApprovalStepList.filter(step => step.selected);
    },

    /** 判断步骤是否选中 */
    isStepSelected(step) {
      return step.selected;
    },

    /** 移除步骤 */
    removeStep(index) {
      this.$modal.confirm('确认要删除这个审批步骤吗？').then(() => {
        this.bsApprovalStepList.splice(index, 1);
        // 同步更新表单数据
        this.form.bsApprovalStepList = [...this.bsApprovalStepList];
        this.$modal.msgSuccess('删除成功');
      });
    },

    /** 预览表单配置 */
    handlePreviewForm() {
      if (!this.form.name) {
        this.$modal.msgError('请先填写审批名称');
        return;
      }

      this.previewData = {
        name: this.form.name,
        code: this.form.code || '系统自动生成',
        steps: this.bsApprovalStepList
      };
      this.previewVisible = true;
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除审批配置编号为"' + ids + '"的数据项？').then(function () {
        return delApproval(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 审批配置步骤序号 */
    rowBsApprovalStepIndex({row, rowIndex}) {
      row.index = rowIndex + 1;
    },
    /** 审批配置步骤添加按钮操作 */
    handleAddBsApprovalStep() {
      let obj = {
        tempId: `temp_${this.tempIdCounter++}`, // 临时ID用于拖拽
        name: "",
        amount: "",
        approvalPeopleId: "",
        approvalPeopleName: "",
        selected: false,
        sortWeight: this.bsApprovalStepList.length + 1
      };
      this.bsApprovalStepList.push(obj);
      // 同步更新表单数据
      this.form.bsApprovalStepList = [...this.bsApprovalStepList];

      // 滚动到新添加的步骤
      this.$nextTick(() => {
        const stepItems = document.querySelectorAll('.step-item');
        if (stepItems.length > 0) {
          stepItems[stepItems.length - 1].scrollIntoView({ behavior: 'smooth' });
        }
      });
    },

    /** 审批配置步骤删除按钮操作 */
    handleDeleteBsApprovalStep() {
      const selectedSteps = this.bsApprovalStepList.filter(step => step.selected);
      if (selectedSteps.length === 0) {
        this.$modal.msgError("请先选择要删除的审批步骤");
        return;
      }

      this.$modal.confirm(`确认要删除选中的 ${selectedSteps.length} 个审批步骤吗？`).then(() => {
        this.bsApprovalStepList = this.bsApprovalStepList.filter(step => !step.selected);
        // 重新设置排序权重
        this.bsApprovalStepList.forEach((step, index) => {
          step.sortWeight = index + 1;
        });
        // 同步更新表单数据
        this.form.bsApprovalStepList = [...this.bsApprovalStepList];
        this.$modal.msgSuccess("删除成功");
      });
    },

    /** 复选框选中数据 */
    handleBsApprovalStepSelectionChange(selection) {
      this.checkedBsApprovalStep = selection.map(item => item.index);
      this.bsApprovalStepSelection = selection;
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/approval/export', {
        ...this.queryParams
      }, `approval_${new Date().getTime()}.xlsx`)
    },
    /** 处理用户选择 */
    handleUserChange(row, userInfo) {
      row.approvalPeopleId = userInfo.userId
      row.approvalPeopleName = userInfo.userName
    }
  }
};
</script>

<style scoped>
/* 页面容器 */
.approval-container {
  background: #f5f7fa;
  min-height: 100vh;
  padding: 20px;
}

/* 页面头部 */
.page-header {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border-radius: 12px;
  padding: 24px;
  margin-bottom: 20px;
  color: white;
  box-shadow: 0 4px 20px rgba(102, 126, 234, 0.3);
}

.header-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.header-left {
  display: flex;
  align-items: center;
}

.header-icon {
  font-size: 32px;
  margin-right: 16px;
  opacity: 0.9;
}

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

.add-btn {
  background: rgba(255, 255, 255, 0.2);
  border: 1px solid rgba(255, 255, 255, 0.3);
  color: white;
  backdrop-filter: blur(10px);
}

.add-btn:hover {
  background: rgba(255, 255, 255, 0.3);
  border-color: rgba(255, 255, 255, 0.5);
}

/* 搜索卡片 */
.search-card {
  margin-bottom: 20px;
  border-radius: 8px;
  border: none;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

/* 工具栏卡片 */
.toolbar-card {
  margin-bottom: 20px;
  border-radius: 8px;
  border: none;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.toolbar-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.toolbar-left {
  display: flex;
  align-items: center;
}

.toolbar-right {
  display: flex;
  gap: 8px;
}

/* 表格卡片 */
.table-card {
  border-radius: 8px;
  border: none;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.table-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
  padding-bottom: 16px;
  border-bottom: 1px solid #ebeef5;
}

.table-title {
  display: flex;
  align-items: center;
  font-size: 16px;
  font-weight: 500;
  color: #303133;
}

.table-actions {
  display: flex;
  gap: 12px;
}

/* 表格样式 */
.approval-table {
  border-radius: 8px;
  overflow: hidden;
}

.code-cell {
  display: flex;
  align-items: center;
}

.name-cell {
  display: flex;
  align-items: center;
}

.name-icon {
  margin-right: 8px;
  color: #409eff;
}

.name-text {
  font-weight: 500;
}

.time-cell {
  display: flex;
  align-items: center;
  font-size: 13px;
  color: #909399;
}

.time-icon {
  margin-right: 4px;
}

.action-buttons {
  display: flex;
  gap: 8px;
  justify-content: center;
}

/* 卡片视图 */
.card-view {
  margin-top: 16px;
}

.approval-card {
  background: white;
  border-radius: 12px;
  padding: 20px;
  margin-bottom: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
  cursor: pointer;
  transition: all 0.3s ease;
  border: 2px solid transparent;
}

.approval-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 8px 25px rgba(0, 0, 0, 0.15);
  border-color: #409eff;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
}

.card-title {
  display: flex;
  align-items: center;
  font-size: 16px;
  font-weight: 600;
  color: #303133;
}

.card-title i {
  margin-right: 8px;
  color: #409eff;
}

.card-content {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.card-info {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.info-item {
  display: flex;
  align-items: center;
  font-size: 14px;
}

.info-item .label {
  color: #909399;
  margin-right: 8px;
  min-width: 50px;
}

.card-time {
  display: flex;
  align-items: center;
  font-size: 13px;
  color: #c0c4cc;
  margin-top: 8px;
  padding-top: 8px;
  border-top: 1px solid #f0f0f0;
}

.card-time i {
  margin-right: 4px;
}

/* 分页容器 */
.pagination-container {
  display: flex;
  justify-content: center;
  margin-top: 20px;
  padding-top: 20px;
  border-top: 1px solid #ebeef5;
}

/* 表单对话框 */
.approval-dialog {
  border-radius: 12px;
}

.approval-dialog .el-dialog__header {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  border-radius: 12px 12px 0 0;
  padding: 20px 24px;
}

.approval-dialog .el-dialog__title {
  color: white;
  font-weight: 600;
}

.approval-dialog .el-dialog__headerbtn .el-dialog__close {
  color: white;
}

.approval-form {
  padding: 24px;
}

.form-section {
  margin-bottom: 24px;
  border-radius: 8px;
  border: 1px solid #ebeef5;
}

.section-header {
  display: flex;
  align-items: center;
  font-size: 16px;
  font-weight: 600;
  color: #303133;
}

.section-icon {
  margin-right: 8px;
  color: #409eff;
}

.step-section .section-header {
  justify-content: space-between;
}

.section-actions {
  display: flex;
  gap: 12px;
}

.add-step-btn {
  background: linear-gradient(135deg, #67c23a 0%, #85ce61 100%);
  border: none;
}

/* 步骤容器 */
.step-container {
  margin-top: 16px;
}

.empty-steps {
  text-align: center;
  padding: 40px;
  color: #909399;
}

.step-list {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.step-item {
  background: #fafbfc;
  border: 2px solid #ebeef5;
  border-radius: 12px;
  padding: 20px;
  transition: all 0.3s ease;
  position: relative;
}

.step-item:hover {
  border-color: #c6e2ff;
  background: #ecf5ff;
}

.step-selected {
  border-color: #409eff !important;
  background: #ecf5ff !important;
}

.step-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
}

.step-number {
  display: flex;
  align-items: center;
  font-size: 16px;
  font-weight: 600;
  color: #409eff;
}

.step-number i {
  margin-right: 8px;
}

.step-controls {
  display: flex;
  align-items: center;
  gap: 8px;
}

.drag-handle {
  cursor: move;
  color: #c0c4cc;
}

.drag-handle:hover {
  color: #409eff;
}

.step-content {
  margin-top: 16px;
}

.step-form-item {
  margin-bottom: 16px;
}

/* 拖拽样式 */
.step-ghost {
  opacity: 0.5;
  background: #c6e2ff;
  border: 2px dashed #409eff;
}

.step-chosen {
  transform: rotate(5deg);
}

.step-drag {
  transform: rotate(5deg);
  box-shadow: 0 8px 25px rgba(0, 0, 0, 0.15);
}

/* 步骤过渡动画 */
.step-transition-move,
.step-transition-enter-active,
.step-transition-leave-active {
  transition: all 0.3s ease;
}

.step-transition-enter-from,
.step-transition-leave-to {
  opacity: 0;
  transform: translateX(30px);
}

.step-transition-leave-active {
  position: absolute;
  right: 0;
  left: 0;
}

/* 对话框底部 */
.dialog-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 20px 24px;
  background: #fafbfc;
  border-top: 1px solid #ebeef5;
  border-radius: 0 0 12px 12px;
}

.footer-left {
  display: flex;
  gap: 12px;
}

.footer-right {
  display: flex;
  gap: 12px;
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

.step-amount {
  color: #909399;
  font-size: 12px;
}

.step-arrow {
  margin: 0 8px;
  color: #c0c4cc;
  font-size: 18px;
}

/* 列设置 */
.column-setting {
  max-height: 300px;
  overflow-y: auto;
}

.column-item {
  padding: 8px 0;
  border-bottom: 1px solid #f0f0f0;
}

.column-item:last-child {
  border-bottom: none;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .approval-container {
    padding: 12px;
  }

  .page-header {
    padding: 16px;
  }

  .header-content {
    flex-direction: column;
    gap: 16px;
  }

  .table-header {
    flex-direction: column;
    gap: 12px;
  }

  .toolbar-content {
    flex-direction: column;
    gap: 12px;
  }

  .flow-steps {
    flex-direction: column;
  }

  .step-arrow {
    transform: rotate(90deg);
  }
}
</style>
