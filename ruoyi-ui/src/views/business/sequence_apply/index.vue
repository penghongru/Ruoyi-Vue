<template>
  <div class="app-container">
    <el-form class="search-box" v-show="showSearch" ref="queryForm" :inline="true" :model="queryParams" label-width="68px" size="small">
      <!-- <el-form-item label="申请单号" prop="code">
        <el-input
          v-model="queryParams.code"
          clearable
          placeholder="请输入申请单号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item> -->
      <!-- <el-form-item label="客户编号" prop="customerId">
        <el-input
          v-model="queryParams.customerId"
          clearable
          placeholder="请输入客户编号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item> -->
      <el-form-item label="客户名称" prop="customerName">
        <el-input
          v-model="queryParams.customerName"
          clearable
          placeholder="请输入客户名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <!-- <el-form-item label="设备编号" prop="deviceId">
        <el-input
          v-model="queryParams.deviceId"
          clearable
          placeholder="请输入设备编号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="设备名称" prop="deviceName">
        <el-input
          v-model="queryParams.deviceName"
          clearable
          placeholder="请输入设备名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item> -->
      <el-form-item label="识别号" prop="identifyCode">
        <el-input
          v-model="queryParams.identifyCode"
          clearable
          placeholder="请输入识别号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" clearable placeholder="请选择状态">
          <el-option
            v-for="dict in dict.type.beta_sequence_apply_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <!-- <el-form-item label="序列号" prop="sequenceCode">
        <el-input
          v-model="queryParams.sequenceCode"
          clearable
          placeholder="请输入序列号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="回复时间">
        <el-date-picker
          v-model="dateRangeReplyDate"
          end-placeholder="结束日期"
          range-separator="-"
          start-placeholder="开始日期"
          style="width: 240px"
          type="daterange"
          value-format="yyyy-MM-dd"
        ></el-date-picker>
      </el-form-item> -->
      <el-form-item>
        <el-button icon="el-icon-search" size="mini" type="primary" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:sequence_apply:add']"
          icon="el-icon-plus"
          plain
          size="mini"
          type="primary"
          @click="handleAdd"
        >申请序列号
        </el-button>
      </el-col>
      <!-- <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:sequence_apply:edit']"
          :disabled="single"
          icon="el-icon-edit"
          plain
          size="mini"
          type="success"
          @click="handleUpdate"
        >修改
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:sequence_apply:remove']"
          :disabled="multiple"
          icon="el-icon-delete"
          plain
          size="mini"
          type="danger"
          @click="handleDelete"
        >删除
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:sequence_apply:export']"
          icon="el-icon-download"
          plain
          size="mini"
          type="warning"
          :disabled="multiple"
          @click="handleExport"
        >导出
        </el-button>
      </el-col> -->
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="sequence_applyList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column align="center" type="selection" width="55"/>
      <!-- <el-table-column align="center" label="编号" prop="id"/> -->
      <el-table-column align="center" label="申请单号" prop="code"/>
      <!-- <el-table-column align="center" label="客户编号" prop="customerId"/> -->
      <el-table-column align="center" label="客户名称" prop="customerName"/>
      <!-- <el-table-column align="center" label="设备编号" prop="deviceId"/> -->
      <el-table-column align="center" label="设备名称" prop="deviceName"/>
      <el-table-column align="center" label="识别号" prop="identifyCode"/>
      <el-table-column align="center" label="序列号" prop="sequenceCode"/>
      <el-table-column align="center" label="状态" prop="status">
        <template slot-scope="scope">
          <div v-if="scope.row.status === '0'">
            待回复
          </div>
          <div v-else>
            已通过
          </div>
        </template>
      </el-table-column>
      <el-table-column align="center" label="回复时间" prop="replyDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.replyDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" class-name="small-padding fixed-width" label="操作" width="120" fixed="right">
        <template slot-scope="scope">
          <div v-if="scope.row.status === '0'">
            <el-button
              v-hasPermi="['business:sequence_apply:reply']"
              size="mini"
              type="text"
              @click="handleUpdate(scope.row)"
            >回复
            </el-button>
            <el-button
              v-hasPermi="['business:sequence_apply:remove']"
              size="mini"
              type="text"
              @click="handleDelete(scope.row)"
            >删除
            </el-button>
          </div>
          <div v-else>

          </div>
        </template>
      </el-table-column>
    </el-table>

    <el-row v-if="multipleSelect" :gutter="20">
      <el-col :offset="22" :span="1.5" style="margin-top: 20px">
        <el-button type="primary" @click="onMultipleSelectSure">确定</el-button>
      </el-col>
    </el-row>

    <pagination
      v-if="!multipleSelect"
      v-show="total>0"
      :limit.sync="queryParams.pageSize"
      :page.sync="queryParams.pageNum"
      :total="total"
      @pagination="getList"
    />

    <!-- 添加或修改序列号申请对话框 -->
    <el-dialog :title="title" :visible.sync="open" append-to-body width="760px">
      <el-form ref="form" :model="form" :rules="rules" label-width="100px" class="m-t">
        <el-card shadow="never">
          <div slot="header" class="clearfix">
            <span>基本信息</span>
          </div>
          <!-- <el-row :gutter="20">
            <el-col :span="24">
              <el-form-item label="申请单号" prop="code">
                <el-input v-model="form.code" placeholder="请输入申请单号"/>
              </el-form-item>
            </el-col>
          </el-row> -->
          <!-- 管理员才显示代理商和客户选择框 -->
          <el-row :gutter="20" v-if="isAdmin">
            <el-col :span="24">
              <el-form-item label="代理商" prop="agentId">
                <ChoiceAgent v-model="form.agentId" :obj="form" obj-key="agentName" placeholder="请选择代理商" :disabled="form.id !== null" />
              </el-form-item>
            </el-col>
            <el-col :span="24">
              <el-form-item label="客户编号" prop="customerId">
                <ChoiceCustomer v-model="form.customerId" :obj="form" placeholder="请输入客户编号" :disabled="form.id !== null" />
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="24">
              <el-form-item label="设备编号" prop="deviceId">
                <ChoiceDevice v-model="form.deviceId" :obj="form" placeholder="请输入设备编号" :disabled="form.id !== null" />
              </el-form-item>
            </el-col>
            <el-col :span="24">
              <el-form-item label="识别号" prop="identifyCode">
                <el-input v-model="form.identifyCode" placeholder="请输入识别号" :disabled="form.id !== null" />
              </el-form-item>
            </el-col>
            <!-- <el-col :span="24">
              <el-form-item label="序列号" prop="sequenceCode">
                <el-input v-model="form.sequenceCode" placeholder="请输入序列号"/>
              </el-form-item>
            </el-col>
            <el-col :span="24">
              <el-form-item label="状态" prop="status">
                <el-select v-model="form.status" placeholder="请选择状态">
                  <el-option
                    v-for="dict in dict.type.beta_sequence_apply_status"
                    :key="dict.value"
                    :label="dict.label"
                    :value="dict.value"
                  ></el-option>
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="24">
              <el-form-item label="回复时间" prop="replyDate">
                <el-date-picker v-model="form.replyDate"
                                clearable
                                placeholder="请选择回复时间"
                                type="date"
                                value-format="yyyy-MM-dd">
                </el-date-picker>
              </el-form-item>
            </el-col> -->
            <!-- <el-col :span="24">
              <el-form-item label="删除标志" prop="delFlag">
                <el-input v-model="form.delFlag" placeholder="请输入删除标志"/>
              </el-form-item>
            </el-col> -->
          </el-row>
        </el-card>
        <el-card shadow="never" class="m-t" v-if="form.id !== null">
          <div slot="header" class="clearfix">
            <span>序列号</span>
          </div>
          <el-row :gutter="20">
            <el-col :span="24">
              <el-form-item label="序列号" prop="sequenceCode">
                <el-input v-model="form.sequenceCode" placeholder="请输入序列号"/>
              </el-form-item>
            </el-col>
          </el-row>
        </el-card>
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
  addSequence_apply,
  delSequence_apply,
  getSequence_apply,
  listSequence_apply,
  updateSequence_apply
} from "@/api/business/sequence_apply";
import { ChoiceCustomer } from "@/components/CustomerManage";
import { ChoiceDevice } from "@/components/DeviceManage";
import { ChoiceAgent } from "@/components/AgentManage";


export default {
  name: "Sequence_apply",
  components: {
    ChoiceCustomer,
    ChoiceDevice,
    ChoiceAgent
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
  dicts: ['beta_sequence_apply_status'],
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
      // 序列号申请表格数据
      sequence_applyList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 删除标志时间范围
      dateRangeReplyDate: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        code: null,
        customerId: null,
        customerName: null,
        deviceId: null,
        deviceName: null,
        identifyCode: null,
        sequenceCode: null,
        status: null,
        replyDate: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {}
    };
  },
  computed: {
    // 获取用户类型
    userType() {
      return this.$store.getters.userType || 'admin';
    },
    // 是否为admin用户
    isAdmin() {
      return this.userType === 'admin';
    }
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询序列号申请列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.dateRangeReplyDate && '' != this.dateRangeReplyDate) {
        this.queryParams.params["beginReplyDate"] = this.dateRangeReplyDate[0];
        this.queryParams.params["endReplyDate"] = this.dateRangeReplyDate[1];
      }
      listSequence_apply(this.queryParams).then(response => {
        this.sequence_applyList = response.rows;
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
        agentId: null,
        agentName: null,
        customerId: null,
        customerName: null,
        deviceId: null,
        deviceName: null,
        identifyCode: null,
        sequenceCode: null,
        status: 0,
        replyDate: null,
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
      this.dateRangeReplyDate = [];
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
      this.title = "申请序列号";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getSequence_apply(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "申请序列号";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            if (!this.form.sequenceCode) {
              this.$modal.msgError("请输入序列号");
              return;
            }
            this.form.status = 1;
            updateSequence_apply(this.form).then(response => {
              this.$modal.msgSuccess("回复成功");
              this.open = false;
              this.getList();
            });
          } else {
            addSequence_apply(this.form).then(response => {
              this.$modal.msgSuccess("申请成功");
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
      this.$modal.confirm('是否确认删除序列号申请编号为"' + ids + '"的数据项？').then(function () {
        return delSequence_apply(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/sequence_apply/export', {
        ...this.queryParams
      }, `sequence_apply_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
