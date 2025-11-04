<template>
  <div class="app-container">
    <el-form class="search-box" :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <!-- <el-form-item label="记录编号" prop="code">
        <el-input
          v-model="queryParams.code"
          placeholder="请输入记录编号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item> -->
      <!--                  <el-form-item label="客户编号" prop="customerId">-->
      <!--                    <el-input-->
      <!--                        v-model="queryParams.customerId"-->
      <!--                        placeholder="请输入客户编号"-->
      <!--                        clearable-->
      <!--                        @keyup.enter.native="handleQuery"-->
      <!--                    />-->
      <!--                  </el-form-item>-->
      <!--                  <el-form-item label="客户名称" prop="customerName">-->
      <!--                    <el-input-->
      <!--                        v-model="queryParams.customerName"-->
      <!--                        placeholder="请输入客户名称"-->
      <!--                        clearable-->
      <!--                        @keyup.enter.native="handleQuery"-->
      <!--                    />-->
      <!--                  </el-form-item>-->
      <!--                  <el-form-item label="代理商编号" prop="agentId">-->
      <!--                    <el-input-->
      <!--                        v-model="queryParams.agentId"-->
      <!--                        placeholder="请输入代理商编号"-->
      <!--                        clearable-->
      <!--                        @keyup.enter.native="handleQuery"-->
      <!--                    />-->
      <!--                  </el-form-item>-->
      <!--                  <el-form-item label="代理商名称" prop="agentName">-->
      <!--                    <el-input-->
      <!--                        v-model="queryParams.agentName"-->
      <!--                        placeholder="请输入代理商名称"-->
      <!--                        clearable-->
      <!--                        @keyup.enter.native="handleQuery"-->
      <!--                    />-->
      <!--                  </el-form-item>-->
      <el-form-item label="电耗" prop="value">
        <el-input
          v-model="queryParams.value"
          placeholder="请输入电耗"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="记录时间">
        <el-date-picker
          v-model="dateRangeRecordDay"
          style="width: 360px"
          value-format="yyyy-MM-dd HH:mm:ss"
          type="datetimerange"
          range-separator="-"
          start-placeholder="开始时间"
          end-placeholder="结束时间"
        ></el-date-picker>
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
          v-hasPermi="['basic:electricity_cost:add']"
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
          v-hasPermi="['basic:electricity_cost:edit']"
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
          v-hasPermi="['basic:electricity_cost:remove']"
        >删除
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          :disabled="multiple"
          @click="handleExport"
          v-hasPermi="['basic:electricity_cost:export']"
        >导出
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="info"
          plain
          icon="el-icon-setting"
          size="mini"
          @click="handleApprovalConfig"
          v-hasPermi="['basic:module_approval_config:list']"
        >审批配置
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="electricity_costList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="编号" align="center" prop="id" width="120" />
      <!-- <el-table-column label="记录编号" align="center" prop="code"/> -->
      <!--              <el-table-column label="客户编号" align="center" prop="customerId" />-->
      <!--              <el-table-column label="客户名称" align="center" prop="customerName" />-->
      <!--              <el-table-column label="代理商编号" align="center" prop="agentId" />-->
      <!--              <el-table-column label="代理商名称" align="center" prop="agentName" />-->
      <el-table-column label="电耗" align="center" prop="value"/>
      <el-table-column label="记录时间" align="center" prop="recordDay" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.recordDay, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="审批状态" align="center" prop="approvalStatus" width="100">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.approvalStatus === 'pending'" type="warning">待审批</el-tag>
          <el-tag v-else-if="scope.row.approvalStatus === 'processing'" type="primary">审批中</el-tag>
          <el-tag v-else-if="scope.row.approvalStatus === 'approved'" type="success">已通过</el-tag>
          <el-tag v-else-if="scope.row.approvalStatus === 'rejected'" type="danger">已拒绝</el-tag>
          <el-tag v-else type="info">未知</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="做单人" align="center" prop="createBy" width="120" />
      <el-table-column label="操作" align="center" width="230" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['basic:electricity_cost:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['basic:electricity_cost:remove']"
          >删除
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-row :gutter="20" v-if="multipleSelect">
      <el-col :span="1.5" :offset="22" style="margin-top: 20px">
        <el-button type="primary" @click="onMultipleSelectSure">确定</el-button>
      </el-col>
    </el-row>

    <!-- 审批配置对话框 -->
    <module-approval-config
      :visible.sync="configVisible"
      @success="handleConfigSuccess"
    />

    <pagination
      v-if="!multipleSelect"
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改电耗对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="620px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="120px" class="m-t-lg p-r-lg">
        <el-row :gutter="20">
<!--          <el-col :span="6">-->
<!--            <el-form-item label="记录编号" prop="code">-->
<!--              <el-input v-model="form.code" placeholder="请输入记录编号"/>-->
<!--            </el-form-item>-->
<!--          </el-col>-->
<!--          <el-col :span="6">-->
<!--            <el-form-item label="客户编号" prop="customerId">-->
<!--              <el-input v-model="form.customerId" placeholder="请输入客户编号"/>-->
<!--            </el-form-item>-->
<!--          </el-col>-->
<!--          <el-col :span="6">-->
<!--            <el-form-item label="客户名称" prop="customerName">-->
<!--              <el-input v-model="form.customerName" placeholder="请输入客户名称"/>-->
<!--            </el-form-item>-->
<!--          </el-col>-->
<!--          <el-col :span="6">-->
<!--            <el-form-item label="代理商编号" prop="agentId">-->
<!--              <el-input v-model="form.agentId" placeholder="请输入代理商编号"/>-->
<!--            </el-form-item>-->
<!--          </el-col>-->
<!--          <el-col :span="6">-->
<!--            <el-form-item label="代理商名称" prop="agentName">-->
<!--              <el-input v-model="form.agentName" placeholder="请输入代理商名称"/>-->
<!--            </el-form-item>-->
<!--          </el-col>-->
          <el-col :span="24">
            <el-form-item label="电耗" prop="value">
              <el-input v-model="form.value" placeholder="请输入电耗"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="记录时间" prop="recordDay">
              <el-date-picker clearable
                              v-model="form.recordDay"
                              type="datetime"
                              value-format="yyyy-MM-dd HH:mm:ss"
                              placeholder="请选择记录时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <!-- <el-col :span="6">
            <el-form-item label="删除标志" prop="delFlag">
              <el-input v-model="form.delFlag" placeholder="请输入删除标志"/>
            </el-form-item>
          </el-col> -->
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
  addElectricity_cost,
  delElectricity_cost,
  getElectricity_cost,
  listElectricity_cost,
  updateElectricity_cost
} from "@/api/basic/electricity_cost";
import ModuleApprovalConfig from '@/components/ModuleApprovalConfig';

export default {
  name: "Electricity_cost",
  components: {
    ModuleApprovalConfig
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
      // 电耗表格数据
      electricity_costList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 审批配置弹窗显示状态
      configVisible: false,
      // 删除标志时间范围
      dateRangeRecordDay: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        code: null,
        customerId: null,
        customerName: null,
        agentId: null,
        agentName: null,
        value: null,
        recordDay: null,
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
    /** 查询电耗列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.dateRangeRecordDay && '' != this.dateRangeRecordDay) {
        this.queryParams.params["beginRecordDay"] = this.dateRangeRecordDay[0];
        this.queryParams.params["endRecordDay"] = this.dateRangeRecordDay[1];
      }
      listElectricity_cost(this.queryParams).then(response => {
        this.electricity_costList = response.rows;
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
        value: null,
        recordDay: null,
        delFlag: null,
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
      this.dateRangeRecordDay = [];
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
      this.title = "添加电耗";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getElectricity_cost(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改电耗";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateElectricity_cost(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addElectricity_cost(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除电耗编号为"' + ids + '"的数据项？').then(function () {
        return delElectricity_cost(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('basic/electricity_cost/export', {
        ...this.queryParams
      }, `electricity_cost_${new Date().getTime()}.xlsx`)
    },
    /** 审批配置按钮操作 */
    handleApprovalConfig() {
      this.configVisible = true;
    },
    /** 审批配置成功回调 */
    handleConfigSuccess() {
      this.$modal.msgSuccess('审批配置保存成功');
    }
  }
};
</script>
