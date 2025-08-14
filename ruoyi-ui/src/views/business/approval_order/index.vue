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
            :disabled="single"
            @click="handleUpdate"
            v-hasPermi="['business:approval_order:edit']"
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
      <el-table-column label="审批数据" align="center" prop="data" />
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
            <el-col :span="24">
              <el-form-item label="审批数据" prop="data">
                <el-input
                  v-model="form.data"
                  type="textarea"
                  :rows="3"
                  placeholder="请输入相关数据（可选），如金额、数量等"
                  maxlength="200"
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
              :class="{ 'current-step': index === 0 && !form.id }"
            >
              <div class="step-header">
                <div class="step-number">
                  <span class="step-index">{{ index + 1 }}</span>
                  <span class="step-name">{{ step.name }}</span>
                </div>
                <div class="step-status">
                  <el-tag
                    v-if="index === 0 && !form.id"
                    type="warning"
                    size="small"
                  >
                    当前步骤
                  </el-tag>
                  <el-tag
                    v-else
                    type="info"
                    size="small"
                  >
                    待审批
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
        <el-button type="primary" @click="submitForm">确 定</el-button>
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
      </div>
    </el-dialog>
  </div>
</template>

<script>
  import { listApproval_order, getApproval_order, delApproval_order, addApproval_order, updateApproval_order, approveOrder, rejectOrder } from "@/api/business/approval_order";
  import { getApproval } from "@/api/business/approval";
  import ApprovalConfigSelector from './components/ApprovalConfigSelector.vue';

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
        this.reset();
        const id = row.id || this.ids
        getApproval_order(id).then(response => {
          this.form = response.data;
          this.bsApprovalOrderProcessList = response.data.bsApprovalOrderProcessList;
          this.open = true;
          this.title = "修改审批单";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            this.form.bsApprovalOrderProcessList = this.bsApprovalOrderProcessList;
            if (this.form.id != null) {
              updateApproval_order(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addApproval_order(this.form).then(response => {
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
</style>
