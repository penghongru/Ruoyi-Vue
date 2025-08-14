<template>
  <div class="app-container">
    <el-form class="search-box" :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="审批配置编号" prop="approvalId">
        <el-input
            v-model="queryParams.approvalId"
            placeholder="请输入审批配置编号"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="审批配置名称" prop="approvalName">
        <el-input
            v-model="queryParams.approvalName"
            placeholder="请输入审批配置名称"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="审核单编号" prop="code">
        <el-input
            v-model="queryParams.code"
            placeholder="请输入审核单编号"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="审批状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择审批状态" clearable>
          <el-option
              v-for="dict in dict.type.beta_approval_status"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <!-- <el-form-item label="申请人编号" prop="applierId">
        <el-input
            v-model="queryParams.applierId"
            placeholder="请输入申请人编号"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="申请人名称" prop="applierName">
        <el-input
            v-model="queryParams.applierName"
            placeholder="请输入申请人名称"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item> -->
      <el-form-item label="申请时间">
        <el-date-picker
            v-model="dateRangeApplyTime"
            style="width: 240px"
            value-format="yyyy-MM-dd"
            type="daterange"
            range-separator="-"
            start-placeholder="开始日期"
            end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <!-- <el-form-item label="当前审批流程编号" prop="currentProcessId">
        <el-input
            v-model="queryParams.currentProcessId"
            placeholder="请输入当前审批流程编号"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="当前审批流程名称" prop="currentProcessName">
        <el-input
            v-model="queryParams.currentProcessName"
            placeholder="请输入当前审批流程名称"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item> -->
      <!-- <el-form-item label="当前审批人员编号" prop="currentApprovalPeopleId">
        <el-input
            v-model="queryParams.currentApprovalPeopleId"
            placeholder="请输入当前审批人员编号"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="当前审批人员名称" prop="currentApprovalPeopleName">
        <el-input
            v-model="queryParams.currentApprovalPeopleName"
            placeholder="请输入当前审批人员名称"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="待审批人数" prop="preApprovalCount">
        <el-input
            v-model="queryParams.preApprovalCount"
            placeholder="请输入待审批人数"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item> -->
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
            v-hasPermi="['business:approval_order:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="success"
            plain
            icon="el-icon-edit"
            size="mini"
            :disabled="single || !canEditSelected()"
            @click="handleUpdate"
            v-hasPermi="['business:approval_order:edit']"
            :title="getEditSelectedTooltip()"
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
            v-hasPermi="['business:approval_order:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['business:approval_order:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="approval_orderList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="编号" align="center" prop="id" />
      <el-table-column label="审批配置名称" align="center" prop="approvalName" />
      <el-table-column label="审核单编号" align="center" prop="code" />
      <el-table-column label="审批内容" align="center" prop="content" />
      <el-table-column label="审批状态" align="center" prop="status" width="120">
        <template slot-scope="scope">
          <el-tag
            :type="getStatusType(scope.row.status)"
            size="small"
          >
            {{ scope.row.status }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="当前审批人" align="center" prop="currentApprovalPeopleName" width="120">
        <template slot-scope="scope">
          <span v-if="scope.row.status === '审批中'">{{ scope.row.currentApprovalPeopleName }}</span>
          <span v-else style="color: #999;">-</span>
        </template>
      </el-table-column>
      <el-table-column label="申请人名称" align="center" prop="applierName" />
      <el-table-column label="申请时间" align="center" prop="applyTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.applyTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <!-- <el-table-column label="当前审批流程名称" align="center" prop="currentProcessName" />
      <el-table-column label="当前审批人员名称" align="center" prop="currentApprovalPeopleName" />
      <el-table-column label="待审批人数" align="center" prop="preApprovalCount" /> -->
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="200">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-view"
              @click="handleDetail(scope.row)"
          >详情</el-button>

          <el-button
              v-if="scope.row.status === '审批中' && scope.row.currentApprovalPeopleId == currentUserId"
              size="mini"
              type="text"
              icon="el-icon-check"
              style="color: #67C23A"
              @click="handleApprove(scope.row)"
          >通过</el-button>

          <el-button
              v-if="scope.row.status === '审批中' && scope.row.currentApprovalPeopleId == currentUserId"
              size="mini"
              type="text"
              icon="el-icon-close"
              style="color: #F56C6C"
              @click="handleReject(scope.row)"
          >驳回</el-button>

          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['business:approval_order:edit']"
              :disabled="!canEdit(scope.row)"
              :title="getEditTooltip(scope.row)"
          >修改</el-button>

          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['business:approval_order:remove']"
          >删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-row :gutter="20" v-if="multipleSelect">
      <el-col :span="1.5" :offset="22" style="margin-top: 20px">
        <el-button type="primary" @click="onMultipleSelectSure">确定</el-button>
      </el-col>
    </el-row>

    <pagination
        v-if="!multipleSelect"
        v-show="total>0"
        :total="total"
        :page.sync="queryParams.pageNum"
        :limit.sync="queryParams.pageSize"
        @pagination="getList"
    />

    <!-- 添加或修改审批单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="90vw" top="5vh" append-to-body class="approval-order-dialog">
      <el-form ref="form" :model="form" :rules="rules" label-width="140px" class="approval-order-form">
        <!-- 基本信息 -->
        <el-card shadow="never" class="form-section">
          <div slot="header" class="section-header">
            <i class="el-icon-info section-icon"></i>
            <span>基本信息</span>
          </div>
          <el-row :gutter="24">
            <el-col :span="12">
              <el-form-item label="审批配置" prop="approvalId">
                <approval-config-selector
                  v-model="form.approvalId"
                  @config-change="handleConfigChange"
                  :disabled="form.id != null"
                />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="审批单编号" prop="code">
                <el-input
                  v-model="form.code"
                  placeholder="系统自动生成"
                  :disabled="true"
                  style="background-color: #f5f7fa;"
                >
                  <template slot="prepend">
                    <i class="el-icon-lock"></i>
                  </template>
                </el-input>
              </el-form-item>
            </el-col>
          </el-row>
        </el-card>
        <!-- 申请信息 -->
        <el-card shadow="never" class="form-section">
          <div slot="header" class="section-header">
            <i class="el-icon-user section-icon"></i>
            <span>申请信息</span>
          </div>
          <el-row :gutter="24">
            <el-col :span="8">
              <el-form-item label="申请人" prop="applierName">
                <el-input
                  v-model="form.applierName"
                  placeholder="系统自动填入"
                  :disabled="true"
                  style="background-color: #f5f7fa;"
                >
                  <template slot="prepend">
                    <i class="el-icon-user"></i>
                  </template>
                </el-input>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="申请时间" prop="applyTime">
                <el-input
                  v-model="form.applyTime"
                  placeholder="系统自动填入"
                  :disabled="true"
                  style="background-color: #f5f7fa;"
                >
                  <template slot="prepend">
                    <i class="el-icon-time"></i>
                  </template>
                </el-input>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="审批状态" prop="status">
                <el-input
                  v-model="form.status"
                  placeholder="系统自动设置"
                  :disabled="true"
                  style="background-color: #f5f7fa;"
                >
                  <template slot="prepend">
                    <i class="el-icon-s-check"></i>
                  </template>
                </el-input>
              </el-form-item>
            </el-col>
          </el-row>
        </el-card>

        <!-- 审批内容 -->
        <el-card shadow="never" class="form-section">
          <div slot="header" class="section-header">
            <i class="el-icon-document section-icon"></i>
            <span>审批内容</span>
          </div>
          <el-row :gutter="24">
            <el-col :span="24">
              <el-form-item label="审批内容" prop="content">
                <el-input
                  v-model="form.content"
                  type="textarea"
                  :rows="4"
                  placeholder="请输入审批内容，详细描述需要审批的事项"
                  maxlength="500"
                  show-word-limit
                />
              </el-form-item>
            </el-col>
          </el-row>
        </el-card>
        <!-- 当前审批信息 -->
        <el-card shadow="never" class="form-section" v-if="form.id || selectedApprovalSteps.length > 0">
          <div slot="header" class="section-header">
            <i class="el-icon-s-operation section-icon"></i>
            <span>当前审批信息</span>
          </div>
          <el-row :gutter="24">
            <el-col :span="8">
              <el-form-item label="当前审批步骤" prop="currentProcessName">
                <el-input
                  v-model="form.currentProcessName"
                  placeholder="系统自动设置"
                  :disabled="true"
                  style="background-color: #f5f7fa;"
                >
                  <template slot="prepend">
                    <i class="el-icon-s-operation"></i>
                  </template>
                </el-input>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="当前审批人" prop="currentApprovalPeopleName">
                <el-input
                  v-model="form.currentApprovalPeopleName"
                  placeholder="系统自动设置"
                  :disabled="true"
                  style="background-color: #f5f7fa;"
                >
                  <template slot="prepend">
                    <i class="el-icon-user"></i>
                  </template>
                </el-input>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="待审批步骤数" prop="preApprovalCount">
                <el-input
                  v-model="form.preApprovalCount"
                  placeholder="系统自动计算"
                  :disabled="true"
                  style="background-color: #f5f7fa;"
                >
                  <template slot="prepend">
                    <i class="el-icon-s-data"></i>
                  </template>
                </el-input>
              </el-form-item>
            </el-col>
          </el-row>
        </el-card>
        <!-- 审批步骤 -->
        <el-card shadow="never" class="form-section" v-if="selectedApprovalSteps.length > 0">
          <div slot="header" class="section-header">
            <i class="el-icon-s-operation section-icon"></i>
            <span>审批步骤</span>
            <div class="section-tip">
              <el-tag size="small" type="info">审批步骤由所选审批配置自动生成，不可编辑</el-tag>
            </div>
          </div>

          <div class="approval-steps">
            <div
              v-for="(step, index) in selectedApprovalSteps"
              :key="step.id || index"
              class="step-item"
              :class="getFormStepClass(step, index)"
            >
              <div class="step-header">
                <div class="step-number">
                  <span class="step-index" :class="getFormStepIndexClass(step, index)">{{ index + 1 }}</span>
                  <span class="step-name">{{ step.name }}</span>
                </div>
                <div class="step-status">
                  <el-tag
                    :type="getFormStepTagType(step, index)"
                    size="small"
                  >
                    {{ getFormStepStatusText(step, index) }}
                  </el-tag>
                </div>
              </div>

              <div class="step-content">
                <div class="step-info">
                  <div class="info-item">
                    <span class="label">审批人员：</span>
                    <span class="value">{{ step.approvalPeopleName }}</span>
                  </div>
                  <div class="info-item" v-if="step.amount">
                    <span class="label">审批金额：</span>
                    <span class="value">{{ step.amount }}元</span>
                  </div>
                  <div class="info-item">
                    <span class="label">排序权重：</span>
                    <span class="value">{{ step.sortWeight }}</span>
                  </div>
                </div>
              </div>

              <div v-if="index < selectedApprovalSteps.length - 1" class="step-arrow">
                <i class="el-icon-arrow-down"></i>
              </div>
            </div>
          </div>

          <el-empty v-if="selectedApprovalSteps.length === 0" description="请先选择审批配置">
            <el-button type="primary" @click="$refs.form.$refs.approvalId.focus()">
              选择审批配置
            </el-button>
          </el-empty>
        </el-card>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button
          type="primary"
          @click="submitForm"
          :disabled="form.id && !canEdit(form)"
          :title="form.id && !canEdit(form) ? getEditTooltip(form) : ''"
        >
          {{ form.id ? '确认修改' : '确认新增' }}
        </el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 详情对话框 -->
    <el-dialog
      title="审批单详情"
      :visible.sync="detailVisible"
      width="80vw"
      append-to-body
      class="detail-dialog"
    >
      <div class="detail-content" v-if="detailData.id">
        <!-- 基本信息 -->
        <el-card shadow="never" class="detail-card">
          <div slot="header" class="card-header">
            <span>基本信息</span>
          </div>
          <el-row :gutter="20">
            <el-col :span="8">
              <div class="info-item">
                <label>审批单编号：</label>
                <span>{{ detailData.code }}</span>
              </div>
            </el-col>
            <el-col :span="8">
              <div class="info-item">
                <label>审批配置：</label>
                <span>{{ detailData.approvalName }}</span>
              </div>
            </el-col>
            <el-col :span="8">
              <div class="info-item">
                <label>申请人：</label>
                <span>{{ detailData.applierName }}</span>
              </div>
            </el-col>
            <el-col :span="8">
              <div class="info-item">
                <label>申请时间：</label>
                <span>{{ parseTime(detailData.applyTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
              </div>
            </el-col>
            <el-col :span="8">
              <div class="info-item">
                <label>当前审批人：</label>
                <span>{{ detailData.currentApprovalPeopleName || '-' }}</span>
              </div>
            </el-col>
            <el-col :span="8">
              <div class="info-item">
                <label>审批状态：</label>
                <el-tag :type="getStatusType(detailData.status)">
                  {{ detailData.status }}
                </el-tag>
              </div>
            </el-col>
          </el-row>

          <el-divider></el-divider>

          <div class="info-item">
            <label>审批内容：</label>
            <div class="content-text">{{ detailData.content }}</div>
          </div>

          <div v-if="detailData.data" class="info-item">
            <label>审批数据：</label>
            <div class="content-text">{{ detailData.data }}</div>
          </div>
        </el-card>

        <!-- 审批步骤状态 -->
        <el-card shadow="never" class="detail-card" v-if="detailData.bsApprovalOrderProcessList && detailData.bsApprovalOrderProcessList.length > 0">
          <div slot="header" class="card-header">
            <span>审批步骤</span>
          </div>

          <div class="approval-timeline">
            <div
              v-for="(process, index) in detailData.bsApprovalOrderProcessList"
              :key="process.id || index"
              class="timeline-item"
              :class="getProcessStatusClass(process, index)"
            >
              <div class="timeline-dot">
                <i :class="getProcessIcon(process)"></i>
              </div>

              <div class="timeline-content">
                <div class="timeline-header">
                  <div class="step-info">
                    <span class="step-name">{{ process.name }}</span>
                    <el-tag
                      :type="getProcessTagType(process)"
                      size="small"
                      class="step-status"
                    >
                      {{ getProcessStatusText(process) }}
                    </el-tag>
                  </div>
                  <div class="step-time" v-if="process.approvalDate">
                    {{ parseTime(process.approvalDate, '{y}-{m}-{d} {h}:{i}:{s}') }}
                  </div>
                </div>

                <div class="timeline-body">
                  <div class="approver-info">
                    <i class="el-icon-user"></i>
                    <span>审批人：{{ process.approvalPeopleName }}</span>
                  </div>
                  <div v-if="process.amount" class="amount-info">
                    <i class="el-icon-money"></i>
                    <span>审批金额：{{ process.amount }}元</span>
                  </div>
                  <div v-if="process.remark" class="remark-info">
                    <i class="el-icon-chat-line-square"></i>
                    <span>审批意见：{{ process.remark }}</span>
                  </div>
                </div>
              </div>

              <div v-if="index < detailData.bsApprovalOrderProcessList.length - 1" class="timeline-line"></div>
            </div>
          </div>
        </el-card>
      </div>
    </el-dialog>
  </div>
</template>

<script>
  import { listApproval_order, getApproval_order, delApproval_order, addApproval_order, updateApproval_order, approveOrder, rejectOrder } from "@/api/business/approval_order";
  import { getApproval } from "@/api/business/approval";
  import ApprovalConfigSelector from './components/ApprovalConfigSelector.vue';
  import { mapGetters } from 'vuex';

  export default {
    name: "Approval_order",
    components: {
      ApprovalConfigSelector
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
    dicts: ['beta_approval_status'],
    computed: {
      ...mapGetters(['userId', 'name'])
    },
    data() {
      return {
        selection: [],
        // 当前用户ID
        currentUserId: this.$store.state.user.id,
        // 遮罩层
        loading: true,
        // 选中数组
        ids: [],
        // 子表选中数据
        checkedBsApprovalOrderProcess: [],
        // 非单个禁用
        single: true,
        // 非多个禁用
        multiple: true,
        // 显示搜索条件
        showSearch: true,
        // 总条数
        total: 0,
        // 审批单表格数据
        approval_orderList: [],
        // 审批单流程表格数据
        bsApprovalOrderProcessList: [],
        // 选中的审批配置步骤
        selectedApprovalSteps: [],
        // 详情对话框
        detailVisible: false,
        detailData: {},
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 更新时间时间范围
        dateRangeApplyTime: [],
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        approvalId: null,
                        approvalName: null,
                        code: null,
                        status: null,
                        applierId: null,
                        applierName: null,
                        applyTime: null,
                        currentProcessId: null,
                        currentProcessName: null,
                        currentApprovalPeopleId: null,
                        currentApprovalPeopleName: null,
                        preApprovalCount: null,
        },
        // 表单参数
        form: {},
        // 表单校验
        rules: {
          approvalId: [
            { required: true, message: "请选择审批配置", trigger: "change" }
          ],
          content: [
            { required: true, message: "审批内容不能为空", trigger: "blur" }
          ]
        }
      };
    },
    created() {
      this.getList();
    },
    methods: {
      /** 查询审批单列表 */
      getList() {
        this.loading = true;
        this.queryParams.params = {};
        if (null != this.dateRangeApplyTime && '' != this.dateRangeApplyTime) {
          this.queryParams.params["beginApplyTime"] = this.dateRangeApplyTime[0];
          this.queryParams.params["endApplyTime"] = this.dateRangeApplyTime[1];
        }
        listApproval_order(this.queryParams).then(response => {
          this.approval_orderList = response.rows;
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
          approvalId: null,
          approvalName: null,
          code: null, // 系统自动生成
          content: null,
          data: null,
          status: "审批中", // 默认状态
          applierId: null, // 系统自动填入
          applierName: null, // 系统自动填入
          applyTime: null, // 系统自动填入
          currentProcessId: null, // 系统自动设置
          currentProcessName: null, // 系统自动设置
          currentApprovalPeopleId: null, // 系统自动设置
          currentApprovalPeopleName: null, // 系统自动设置
          preApprovalCount: null, // 系统自动计算
          delFlag: "0",
          createBy: null,
          createTime: null,
          updateBy: null,
          updateTime: null
        };
        this.bsApprovalOrderProcessList = [];
        this.selectedApprovalSteps = [];
        this.resetForm("form");
      },
      /** 搜索按钮操作 */
      handleQuery() {
        this.queryParams.pageNum = 1;
        this.getList();
      },
      /** 重置按钮操作 */
      resetQuery() {
        this.dateRangeApplyTime = [];
        this.resetForm("queryForm");
        this.handleQuery();
      },
      // 多选框选中数据
      handleSelectionChange(selection) {
        this.selection = selection;
        this.ids = selection.map(item => item.id)
        this.single = selection.length!==1
        this.multiple = !selection.length
      },
      onRowClick(row){
        if (!this.singleSelect) {
          return;
        }
        this.$emit('onSingleSelect',row)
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
        this.title = "添加审批单";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        // 如果传入了row参数，检查该行的编辑权限
        if (row && !this.canEdit(row)) {
          this.$modal.msgError(this.getEditTooltip(row));
          return;
        }

        // 如果没有传入row参数，检查选中行的权限
        if (!row && !this.canEditSelected()) {
          this.$modal.msgError(this.getEditSelectedTooltip());
          return;
        }

        this.reset();
        const id = row ? row.id : this.ids[0];

        getApproval_order(id).then(response => {
          const data = response.data;

          // 再次检查权限（基于最新数据）
          if (!this.canEdit(data)) {
            this.$modal.msgError("您没有权限编辑此审批单，只有当前审批人才能编辑");
            return;
          }

          this.form = data;
          this.bsApprovalOrderProcessList = data.bsApprovalOrderProcessList || [];

          // 如果有审批配置ID，加载对应的审批步骤
          if (data.approvalId) {
            // 先加载审批配置的步骤
            this.handleConfigChange({
              configId: data.approvalId,
              config: { id: data.approvalId, name: data.approvalName }
            });
          } else {
            // 如果没有审批配置，清空步骤
            this.selectedApprovalSteps = [];
          }

          this.open = true;
          this.title = "修改审批单";
        }).catch(error => {
          console.error('获取审批单详情失败:', error);
          this.$modal.msgError("获取审批单详情失败");
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            // 如果是修改操作，需要验证权限
            if (this.form.id != null) {
              // 检查是否有编辑权限
              if (!this.canEdit(this.form)) {
                this.$modal.msgError("您没有权限编辑此审批单，只有当前审批人才能编辑");
                return;
              }
            }

            this.form.bsApprovalOrderProcessList = this.bsApprovalOrderProcessList;
            if (this.form.id != null) {
              updateApproval_order(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              }).catch(error => {
                console.error('修改失败:', error);
                this.$modal.msgError("修改失败，请检查您的权限");
              });
            } else {
              addApproval_order(this.form).then(response => {
                this.$modal.msgSuccess("新增成功");
                this.open = false;
                this.getList();
              }).catch(error => {
                console.error('新增失败:', error);
                this.$modal.msgError("新增失败");
              });
            }
          }
        });
      },
      /** 删除按钮操作 */
      handleDelete(row) {
        const ids = row.id || this.ids;
        this.$modal.confirm('是否确认删除审批单编号为"' + ids + '"的数据项？').then(function() {
          return delApproval_order(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 审批单流程序号 */
  rowBsApprovalOrderProcessIndex({ row, rowIndex }) {
    row.index = rowIndex + 1;
  },
  /** 审批单流程添加按钮操作 */
  handleAddBsApprovalOrderProcess() {
    let obj = {};
    obj.stepId = "";
    obj.name = "";
    obj.amount = "";
    obj.approvalPeopleId = "";
    obj.approvalPeopleName = "";
    obj.status = "";
    obj.approvalDate = "";
    this.bsApprovalOrderProcessList.push(obj);
  },
  /** 审批单流程删除按钮操作 */
  handleDeleteBsApprovalOrderProcess() {
    if (this.checkedBsApprovalOrderProcess.length == 0) {
      this.$modal.msgError("请先选择要删除的审批单流程数据");
    } else {
      const bsApprovalOrderProcessList = this.bsApprovalOrderProcessList;
      const checkedBsApprovalOrderProcess = this.checkedBsApprovalOrderProcess;
      this.bsApprovalOrderProcessList = bsApprovalOrderProcessList.filter(function(item) {
        return checkedBsApprovalOrderProcess.indexOf(item.index) == -1
      });
    }
  },
  /** 复选框选中数据 */
  handleBsApprovalOrderProcessSelectionChange(selection) {
    this.checkedBsApprovalOrderProcess = selection.map(item => item.index)
  },
  /** 导出按钮操作 */
  handleExport() {
    this.download('business/approval_order/export', {
      ...this.queryParams
    }, `approval_order_${new Date().getTime()}.xlsx`)
  },

  /** 处理审批配置变更 */
  async handleConfigChange(configData) {
    if (!configData.configId) {
      this.selectedApprovalSteps = [];
      this.form.approvalName = null;
      return;
    }

    try {
      // 获取审批配置的详细信息，包括步骤
      const response = await getApproval(configData.configId);
      const approvalConfig = response.data;

      // 更新表单数据
      this.form.approvalName = approvalConfig.name;

      // 设置审批步骤
      this.selectedApprovalSteps = approvalConfig.bsApprovalStepList || [];

      // 如果是新增，设置当前审批信息
      if (!this.form.id && this.selectedApprovalSteps.length > 0) {
        const firstStep = this.selectedApprovalSteps[0];
        this.form.currentProcessId = firstStep.id;
        this.form.currentProcessName = firstStep.name;
        this.form.currentApprovalPeopleId = firstStep.approvalPeopleId;
        this.form.currentApprovalPeopleName = firstStep.approvalPeopleName;
        this.form.preApprovalCount = this.selectedApprovalSteps.length;
      }

    } catch (error) {
      console.error('获取审批配置详情失败:', error);
      this.$message.error('获取审批配置详情失败');
      this.selectedApprovalSteps = [];
    }
  },

  /** 获取状态类型 */
  getStatusType(status) {
    const statusMap = {
      '审批中': 'warning',
      '已通过': 'success',
      '已拒绝': 'danger',
      '草稿': 'info'
    }
    return statusMap[status] || 'info'
  },

  /** 检查是否可以编辑审批单 */
  canEdit(row) {
    // 只有当前审批人可以编辑
    // 并且审批状态必须是"审批中"
    if (row.status !== '审批中') {
      return false;
    }

    // 检查当前用户是否是当前审批人
    const currentUserId = this.userId || this.currentUserId;
    return row.currentApprovalPeopleId &&
           (row.currentApprovalPeopleId == currentUserId ||
            row.currentApprovalPeopleId === currentUserId);
  },

  /** 获取编辑按钮的提示信息 */
  getEditTooltip(row) {
    if (row.status !== '审批中') {
      return `审批状态为"${row.status}"，无法编辑`;
    }

    const currentUserId = this.userId || this.currentUserId;
    if (!row.currentApprovalPeopleId) {
      return '当前审批人未设置，无法编辑';
    }

    if (row.currentApprovalPeopleId != currentUserId &&
        row.currentApprovalPeopleId !== currentUserId) {
      return `只有当前审批人"${row.currentApprovalPeopleName}"可以编辑`;
    }

    return '编辑审批单';
  },

  /** 检查选中的审批单是否可以编辑 */
  canEditSelected() {
    if (this.ids.length !== 1) {
      return false;
    }

    const selectedRow = this.approval_orderList.find(item => item.id === this.ids[0]);
    return selectedRow ? this.canEdit(selectedRow) : false;
  },

  /** 获取选中编辑按钮的提示信息 */
  getEditSelectedTooltip() {
    if (this.ids.length === 0) {
      return '请选择要编辑的审批单';
    }

    if (this.ids.length > 1) {
      return '只能选择一个审批单进行编辑';
    }

    const selectedRow = this.approval_orderList.find(item => item.id === this.ids[0]);
    return selectedRow ? this.getEditTooltip(selectedRow) : '请选择有效的审批单';
  },

  /** 获取审批步骤状态类名 */
  getProcessStatusClass(process, index) {
    const status = this.getProcessStatus(process, index);
    return {
      'timeline-completed': status === 'completed',
      'timeline-current': status === 'current',
      'timeline-pending': status === 'pending',
      'timeline-rejected': status === 'rejected'
    };
  },

  /** 获取审批步骤图标 */
  getProcessIcon(process) {
    const status = process.status;
    if (status === '已通过') {
      return 'el-icon-check';
    } else if (status === '已拒绝') {
      return 'el-icon-close';
    } else if (status === '审批中') {
      return 'el-icon-time';
    } else {
      return 'el-icon-minus';
    }
  },

  /** 获取审批步骤标签类型 */
  getProcessTagType(process) {
    const status = process.status;
    if (status === '已通过') {
      return 'success';
    } else if (status === '已拒绝') {
      return 'danger';
    } else if (status === '审批中') {
      return 'warning';
    } else {
      return 'info';
    }
  },

  /** 获取审批步骤状态文本 */
  getProcessStatusText(process) {
    return process.status || '待审批';
  },

  /** 获取审批步骤状态 */
  getProcessStatus(process, index) {
    const status = process.status;
    if (status === '已通过') {
      return 'completed';
    } else if (status === '已拒绝') {
      return 'rejected';
    } else if (status === '审批中') {
      return 'current';
    } else {
      return 'pending';
    }
  },

  /** 获取表单中审批步骤的状态 */
  getFormStepStatus(step, index) {
    if (!this.form.id) {
      // 新增时，第一个步骤为当前步骤
      return index === 0 ? 'current' : 'pending';
    }

    // 编辑时，根据审批流程数据判断状态
    const processData = this.bsApprovalOrderProcessList.find(p => p.stepId === step.id);
    if (processData) {
      if (processData.status === '已通过') {
        return 'completed';
      } else if (processData.status === '已拒绝') {
        return 'rejected';
      } else if (processData.status === '审批中') {
        return 'current';
      }
    }

    // 根据当前审批流程ID判断
    if (this.form.currentProcessId && step.id === this.form.currentProcessId) {
      return 'current';
    }

    // 根据排序权重判断是否已完成
    const currentStep = this.selectedApprovalSteps.find(s => s.id === this.form.currentProcessId);
    if (currentStep && step.sortWeight < currentStep.sortWeight) {
      return 'completed';
    }

    return 'pending';
  },

  /** 获取表单步骤的CSS类 */
  getFormStepClass(step, index) {
    const status = this.getFormStepStatus(step, index);
    return {
      'current-step': status === 'current',
      'completed-step': status === 'completed',
      'rejected-step': status === 'rejected',
      'pending-step': status === 'pending'
    };
  },

  /** 获取表单步骤序号的CSS类 */
  getFormStepIndexClass(step, index) {
    const status = this.getFormStepStatus(step, index);
    return {
      'index-current': status === 'current',
      'index-completed': status === 'completed',
      'index-rejected': status === 'rejected',
      'index-pending': status === 'pending'
    };
  },

  /** 获取表单步骤标签类型 */
  getFormStepTagType(step, index) {
    const status = this.getFormStepStatus(step, index);
    switch (status) {
      case 'completed': return 'success';
      case 'current': return 'warning';
      case 'rejected': return 'danger';
      default: return 'info';
    }
  },

  /** 获取表单步骤状态文本 */
  getFormStepStatusText(step, index) {
    const status = this.getFormStepStatus(step, index);
    switch (status) {
      case 'completed': return '已完成';
      case 'current': return '进行中';
      case 'rejected': return '已拒绝';
      default: return '待审批';
    }
  },

  /** 查看详情 */
  handleDetail(row) {
    // 获取详情数据并在对话框中显示
    getApproval_order(row.id).then(response => {
      this.detailData = response.data;
      this.detailVisible = true;
    }).catch(error => {
      console.error('获取审批单详情失败:', error);
      this.$modal.msgError('获取审批单详情失败');
    });
  },

  /** 审批通过 */
  async handleApprove(row) {
    try {
      await this.$modal.confirm(`确定要通过审批单"${row.code}"吗？`)
      await approveOrder(row.id)
      this.$modal.msgSuccess('审批通过成功')
      this.getList()
    } catch (error) {
      if (error !== 'cancel') {
        console.error('审批通过失败:', error)
        this.$modal.msgError(error.message || '审批通过失败')
      }
    }
  },

  /** 审批驳回 */
  async handleReject(row) {
    try {
      await this.$modal.confirm(`确定要驳回审批单"${row.code}"吗？`)
      await rejectOrder(row.id)
      this.$modal.msgSuccess('审批驳回成功')
      this.getList()
    } catch (error) {
      if (error !== 'cancel') {
        console.error('审批驳回失败:', error)
        this.$modal.msgError(error.message || '审批驳回失败')
      }
    }
  }
  }
  };
</script>

<style scoped>
/* 审批单表单样式 */
.approval-order-dialog .el-dialog__header {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  border-radius: 12px 12px 0 0;
  padding: 20px 24px;
}

.approval-order-dialog .el-dialog__title {
  color: white;
  font-weight: 600;
}

.approval-order-dialog .el-dialog__headerbtn .el-dialog__close {
  color: white;
}

.approval-order-form {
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
  justify-content: space-between;
  font-size: 16px;
  font-weight: 600;
  color: #303133;
}

.section-icon {
  margin-right: 8px;
  color: #409eff;
}

.section-tip {
  font-size: 12px;
  font-weight: normal;
}

/* 审批步骤样式 */
.approval-steps {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.step-item {
  background: #fafbfc;
  border: 2px solid #ebeef5;
  border-radius: 12px;
  padding: 20px;
  position: relative;
  transition: all 0.3s ease;
}

.step-item.current-step {
  border-color: #409eff;
  background: #ecf5ff;
}

.step-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
}

.step-number {
  display: flex;
  align-items: center;
  gap: 12px;
}

.step-index {
  width: 32px;
  height: 32px;
  border-radius: 50%;
  background: #409eff;
  color: white;
  display: flex;
  align-items: center;
  justify-content: center;
  font-weight: 600;
  font-size: 14px;
}

.step-name {
  font-size: 16px;
  font-weight: 600;
  color: #303133;
}

.step-content {
  margin-left: 44px;
}

.step-info {
  display: flex;
  flex-wrap: wrap;
  gap: 16px;
}

.info-item {
  display: flex;
  align-items: center;
  font-size: 14px;
}

.info-item .label {
  color: #909399;
  margin-right: 4px;
}

.info-item .value {
  color: #303133;
  font-weight: 500;
}

.step-arrow {
  display: flex;
  justify-content: center;
  margin: 8px 0;
  color: #c0c4cc;
  font-size: 18px;
}

/* 当前步骤特殊样式 */
.current-step .step-index {
  background: #67c23a;
  animation: pulse 2s infinite;
}

@keyframes pulse {
  0% {
    box-shadow: 0 0 0 0 rgba(103, 194, 58, 0.7);
  }
  70% {
    box-shadow: 0 0 0 10px rgba(103, 194, 58, 0);
  }
  100% {
    box-shadow: 0 0 0 0 rgba(103, 194, 58, 0);
  }
}

/* 详情对话框样式 */
.detail-dialog .el-dialog__header {
  background: linear-gradient(135deg, #409eff 0%, #36cfc9 100%);
  color: white;
  border-radius: 12px 12px 0 0;
  padding: 20px 24px;
}

.detail-dialog .el-dialog__title {
  color: white;
  font-weight: 600;
}

.detail-dialog .el-dialog__headerbtn .el-dialog__close {
  color: white;
}

.detail-content {
  padding: 20px;
}

.detail-card {
  margin-bottom: 20px;
}

.card-header {
  font-weight: 500;
  font-size: 16px;
}

.info-item {
  margin-bottom: 16px;
}

.info-item label {
  font-weight: 500;
  color: #606266;
  margin-right: 8px;
}

.content-text {
  margin-top: 8px;
  padding: 12px;
  background: #f5f7fa;
  border-radius: 4px;
  line-height: 1.6;
  white-space: pre-wrap;
}

/* 权限控制样式 */
.el-button:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

.el-button[disabled]:hover {
  background-color: #f5f7fa;
  border-color: #e4e7ed;
  color: #c0c4cc;
}

/* 权限提示 */
.permission-tip {
  color: #f56c6c;
  font-size: 12px;
  margin-top: 4px;
}

/* 审批时间线样式 */
.approval-timeline {
  padding: 20px 0;
}

.timeline-item {
  position: relative;
  padding-left: 40px;
  padding-bottom: 30px;
}

.timeline-item:last-child {
  padding-bottom: 0;
}

.timeline-dot {
  position: absolute;
  left: 0;
  top: 0;
  width: 24px;
  height: 24px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 12px;
  color: white;
  background: #c0c4cc;
  border: 2px solid #e4e7ed;
}

.timeline-completed .timeline-dot {
  background: #67c23a;
  border-color: #67c23a;
}

.timeline-current .timeline-dot {
  background: #e6a23c;
  border-color: #e6a23c;
  animation: pulse 2s infinite;
}

.timeline-rejected .timeline-dot {
  background: #f56c6c;
  border-color: #f56c6c;
}

.timeline-pending .timeline-dot {
  background: #909399;
  border-color: #909399;
}

.timeline-line {
  position: absolute;
  left: 11px;
  top: 24px;
  bottom: -6px;
  width: 2px;
  background: #e4e7ed;
}

.timeline-completed .timeline-line {
  background: #67c23a;
}

.timeline-content {
  margin-left: 16px;
}

.timeline-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 8px;
}

.step-info {
  display: flex;
  align-items: center;
  gap: 12px;
}

.step-name {
  font-weight: 600;
  font-size: 16px;
  color: #303133;
}

.step-status {
  margin-left: 8px;
}

.step-time {
  font-size: 14px;
  color: #909399;
}

.timeline-body {
  display: flex;
  flex-direction: column;
  gap: 8px;
  font-size: 14px;
  color: #606266;
}

.approver-info,
.amount-info,
.remark-info {
  display: flex;
  align-items: center;
  gap: 8px;
}

.approver-info i,
.amount-info i,
.remark-info i {
  color: #909399;
}

/* 表单中步骤状态样式 */
.completed-step {
  border-color: #67c23a !important;
  background: #f0f9ff !important;
}

.completed-step .step-index {
  background: #67c23a !important;
}

.rejected-step {
  border-color: #f56c6c !important;
  background: #fef0f0 !important;
}

.rejected-step .step-index {
  background: #f56c6c !important;
}

.pending-step {
  border-color: #e4e7ed !important;
  background: #f5f7fa !important;
}

.pending-step .step-index {
  background: #909399 !important;
}

/* 步骤序号样式 */
.index-completed {
  background: #67c23a !important;
}

.index-current {
  background: #67c23a !important;
  animation: pulse 2s infinite;
}

.index-rejected {
  background: #f56c6c !important;
}

.index-pending {
  background: #909399 !important;
}
</style>
