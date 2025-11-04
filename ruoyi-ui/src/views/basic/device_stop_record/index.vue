<template>
  <div class="app-container">
    <el-form class="search-box" :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch"
             label-width="68px">
      <el-form-item label="设备停机记录编号" prop="code">
        <el-input
          v-model="queryParams.code"
          placeholder="请输入设备停机记录编号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <!-- <el-form-item label="客户编号" prop="customerId">
        <el-input
            v-model="queryParams.customerId"
            placeholder="请输入客户编号"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="客户名称" prop="customerName">
        <el-input
            v-model="queryParams.customerName"
            placeholder="请输入客户名称"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="代理商编号" prop="agentId">
        <el-input
            v-model="queryParams.agentId"
            placeholder="请输入代理商编号"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="代理商名称" prop="agentName">
        <el-input
            v-model="queryParams.agentName"
            placeholder="请输入代理商名称"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item> -->
      <el-form-item label="设备编号" prop="deviceId">
        <el-input
          v-model="queryParams.deviceId"
          placeholder="请输入设备编号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <!-- <el-form-item label="关联影响设备数" prop="linkCount">
        <el-input
            v-model="queryParams.linkCount"
            placeholder="请输入关联影响设备数"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="停机开始时间" prop="startTime">
        <el-date-picker clearable
                        v-model="queryParams.startTime"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择停机开始时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="停机结束时间" prop="endTime">
        <el-date-picker clearable
                        v-model="queryParams.endTime"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择停机结束时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="记录时间" prop="recordTime">
        <el-date-picker clearable
                        v-model="queryParams.recordTime"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择记录时间">
        </el-date-picker>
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
          v-hasPermi="['basic:device_stop_record:add']"
        >新增
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-s-order"
          size="mini"
          @click="handleBatchAdd"
          v-hasPermi="['basic:device_stop_record:add']"
        >批量新增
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
          v-hasPermi="['basic:device_stop_record:edit']"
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
          v-hasPermi="['basic:device_stop_record:remove']"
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
          v-hasPermi="['basic:device_stop_record:export']"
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

    <el-table v-loading="loading" :data="device_stop_recordList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="编号" align="center" prop="id" width="120"/>
      <el-table-column label="设备停机记录编号" align="center" prop="code" width="200"/>
      <!-- <el-table-column label="客户编号" align="center" prop="customerId" /> -->
      <!--      <el-table-column label="客户名称" align="center" prop="customerName" />-->
      <!-- <el-table-column label="代理商编号" align="center" prop="agentId" /> -->
      <!--      <el-table-column label="代理商名称" align="center" prop="agentName" />-->
      <el-table-column label="设备编号" align="center" prop="deviceId"/>
      <el-table-column label="设备名称" align="center" prop="deviceName" show-overflow-tooltip/>
      <el-table-column label="关联影响设备数" align="center" prop="linkCount"/>
      <el-table-column label="记录时间" align="center" prop="recordTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.recordTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="停机开始时间" align="center" prop="startTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.startTime, '{h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="停机结束时间" align="center" prop="endTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.endTime, '{h}:{i}:{s}') }}</span>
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
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="120">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['basic:device_stop_record:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['basic:device_stop_record:remove']"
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

    <!-- 添加或修改设备停机记录对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="140px">
        <el-row :gutter="20">
          <!--          <el-col :span="12">-->
          <!--            <el-form-item label="设备停机记录编号" prop="code">-->
          <!--              <el-input v-model="form.code" placeholder="请输入设备停机记录编号" />-->
          <!--            </el-form-item>-->
          <!--          </el-col>-->
          <!--          <el-col :span="12">-->
          <!--            <el-form-item label="客户编号" prop="customerId">-->
          <!--              <el-input v-model="form.customerId" placeholder="请输入客户编号" />-->
          <!--            </el-form-item>-->
          <!--          </el-col>-->
          <!--          <el-col :span="12">-->
          <!--            <el-form-item label="客户名称" prop="customerName">-->
          <!--              <el-input v-model="form.customerName" placeholder="请输入客户名称" />-->
          <!--            </el-form-item>-->
          <!--          </el-col>-->
          <!--          <el-col :span="12">-->
          <!--            <el-form-item label="代理商编号" prop="agentId">-->
          <!--              <el-input v-model="form.agentId" placeholder="请输入代理商编号" />-->
          <!--            </el-form-item>-->
          <!--          </el-col>-->
          <!--          <el-col :span="12">-->
          <!--            <el-form-item label="代理商名称" prop="agentName">-->
          <!--              <el-input v-model="form.agentName" placeholder="请输入代理商名称" />-->
          <!--            </el-form-item>-->
          <!--          </el-col>-->
          <el-col :span="12">
            <el-form-item label="设备编号" prop="deviceId">
              <ChoiceProductionDevice v-model="form.deviceId" placeholder="请输入设备编号" @device-selected="handleDeviceSelected"/>
            </el-form-item>
            <!-- 隐藏的设备名称字段 -->
            <el-form-item style="display: none;">
              <el-input v-model="form.deviceName" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="关联影响设备数" prop="linkCount">
              <el-input v-model="form.linkCount" placeholder="关联影响设备数" :disabled="true" style="background-color: #f5f7fa;">
                <template slot="append">
                  <span style="color: #909399;">自动获取</span>
                </template>
              </el-input>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="记录时间" prop="recordTime">
              <el-date-picker clearable
                              v-model="form.recordTime"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择记录时间"
                              @change="handleFormRecordTimeChange">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="停机开始时间" prop="startTime">
              <el-time-picker
                v-model="form.startTimeOnly"
                :key="'start-time-' + (form.id || 'new')"
                placeholder="请选择停机开始时间"
                value-format="HH:mm:ss"
                format="HH:mm:ss"
                style="width: 100%;"
                @change="handleFormStartTimeOnlyChange"
                :disabled="!form.recordTime"
                clearable>
              </el-time-picker>
              <div v-if="!form.recordTime" style="color: #909399; font-size: 12px; margin-top: 4px;">
                请先选择记录时间
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="停机结束时间" prop="endTime">
              <el-time-picker
                v-model="form.endTimeOnly"
                :key="'end-time-' + (form.id || 'new')"
                placeholder="请选择停机结束时间"
                value-format="HH:mm:ss"
                format="HH:mm:ss"
                style="width: 100%;"
                @change="handleFormEndTimeOnlyChange"
                :disabled="!form.recordTime"
                clearable>
              </el-time-picker>
              <div v-if="!form.recordTime" style="color: #909399; font-size: 12px; margin-top: 4px;">
                请先选择记录时间
              </div>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 批量新增弹窗 -->
    <BatchAddDeviceStopRecord
      :visible.sync="batchAddVisible"
      @success="handleBatchAddSuccess"
    />
  </div>
</template>

<script>
import {
  addDevice_stop_record,
  delDevice_stop_record,
  getDevice_stop_record,
  listDevice_stop_record,
  updateDevice_stop_record
} from "@/api/basic/device_stop_record";
import {ChoiceProductionDevice} from "@/components/ProductionDeviceManage";
import BatchAddDeviceStopRecord from './batchAdd.vue';
import ModuleApprovalConfig from '@/components/ModuleApprovalConfig';

export default {
  name: "Device_stop_record",
  components: {
    ChoiceProductionDevice,
    BatchAddDeviceStopRecord,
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
      // 设备停机记录表格数据
      device_stop_recordList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 批量新增弹窗显示状态
      batchAddVisible: false,
      // 审批配置弹窗显示状态
      configVisible: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        code: null,
        customerId: null,
        customerName: null,
        agentId: null,
        agentName: null,
        deviceId: null,
        linkCount: null,
        startTime: null,
        endTime: null,
        recordTime: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        startTime: [
          {validator: this.validateStartTime, trigger: 'blur'}
        ],
        endTime: [
          {validator: this.validateEndTime, trigger: 'blur'}
        ]
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询设备停机记录列表 */
    getList() {
      this.loading = true;
      listDevice_stop_record(this.queryParams).then(response => {
        this.device_stop_recordList = response.rows;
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
        deviceId: null,
        deviceName: null, // 设备名称
        linkCount: null,
        startTime: null,
        endTime: null,
        startTimeOnly: null, // 仅时分秒
        endTimeOnly: null,   // 仅时分秒
        recordTime: null,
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
      this.title = "添加设备停机记录";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getDevice_stop_record(id).then(response => {
        this.form = response.data;

        // 使用 $nextTick 确保数据正确设置
        this.$nextTick(() => {
          // 解析时间，分离日期和时分秒
          if (this.form.startTime) {
            const startDateTime = new Date(this.form.startTime);
            this.$set(this.form, 'startTimeOnly', this.parseTime(startDateTime, '{h}:{i}:{s}'));
          }
          if (this.form.endTime) {
            const endDateTime = new Date(this.form.endTime);
            this.$set(this.form, 'endTimeOnly', this.parseTime(endDateTime, '{h}:{i}:{s}'));
          }

          // 强制更新视图
          this.$forceUpdate();
        });

        this.open = true;
        this.title = "修改设备停机记录";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateDevice_stop_record(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addDevice_stop_record(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除设备停机记录编号为"' + ids + '"的数据项？').then(function () {
        return delDevice_stop_record(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('basic/device_stop_record/export', {
        ...this.queryParams
      }, `device_stop_record_${new Date().getTime()}.xlsx`)
    },
    /** 批量新增按钮操作 */
    handleBatchAdd() {
      this.batchAddVisible = true;
    },
    /** 批量新增成功回调 */
    handleBatchAddSuccess() {
      this.getList();
    },

    /** 设备选择回调 */
    handleDeviceSelected(device) {
      if (device) {
        // 设置关联影响设备数
        this.form.linkCount = device.affectDeviceCount || 0;
        // 设置设备名称
        this.form.deviceName = device.name || '';
      } else {
        this.form.linkCount = 0;
        this.form.deviceName = '';
      }
    },

    /** 表单记录时间变更处理 */
    handleFormRecordTimeChange() {
      if (this.form.recordTime) {
        // 当记录时间变更时，设置默认的时分秒
        this.form.startTimeOnly = '08:00:00';
        this.form.endTimeOnly = '18:00:00';
        // 组合完整的日期时间
        this.updateFormDateTime();
      } else {
        // 清空时间选择
        this.form.startTimeOnly = '';
        this.form.endTimeOnly = '';
        this.form.startTime = '';
        this.form.endTime = '';
      }
    },

    /** 停机开始时间（仅时分秒）变更处理 */
    handleFormStartTimeOnlyChange(value) {
      // 使用 $nextTick 确保数据更新完成
      this.$nextTick(() => {
        this.updateFormDateTime();

        // 如果结束时间早于或等于开始时间，自动调整结束时间
        if (this.form.startTimeOnly && this.form.endTimeOnly && this.form.startTimeOnly >= this.form.endTimeOnly) {
          const [hours, minutes, seconds] = this.form.startTimeOnly.split(':').map(Number);
          const newHours = hours + 1 > 23 ? 23 : hours + 1;
          const newEndTime = `${String(newHours).padStart(2, '0')}:${String(minutes).padStart(2, '0')}:${String(seconds).padStart(2, '0')}`;
          this.$set(this.form, 'endTimeOnly', newEndTime);
          this.updateFormDateTime();
        }
      });
    },

    /** 停机结束时间（仅时分秒）变更处理 */
    handleFormEndTimeOnlyChange(value) {
      // 使用 $nextTick 确保数据更新完成
      this.$nextTick(() => {
        this.updateFormDateTime();

        // 如果结束时间早于或等于开始时间，自动调整开始时间
        if (this.form.startTimeOnly && this.form.endTimeOnly && this.form.startTimeOnly >= this.form.endTimeOnly) {
          const [hours, minutes, seconds] = this.form.endTimeOnly.split(':').map(Number);
          const newHours = hours - 1 < 0 ? 0 : hours - 1;
          const newStartTime = `${String(newHours).padStart(2, '0')}:${String(minutes).padStart(2, '0')}:${String(seconds).padStart(2, '0')}`;
          this.$set(this.form, 'startTimeOnly', newStartTime);
          this.updateFormDateTime();
        }
      });
    },

    /** 更新表单的完整日期时间 */
    updateFormDateTime() {
      if (this.form.recordTime && this.form.startTimeOnly) {
        this.$set(this.form, 'startTime', `${this.form.recordTime} ${this.form.startTimeOnly}`);
      }
      if (this.form.recordTime && this.form.endTimeOnly) {
        this.$set(this.form, 'endTime', `${this.form.recordTime} ${this.form.endTimeOnly}`);
      }
    },



    /** 验证停机开始时间 */
    validateStartTime(rule, value, callback) {
      if (!value) {
        callback();
        return;
      }

      // 验证开始时间必须早于结束时间
      if (this.form.endTime) {
        const startTime = new Date(value);
        const endTime = new Date(this.form.endTime);

        if (startTime >= endTime) {
          callback(new Error('停机开始时间必须早于结束时间'));
          return;
        }
      }

      callback();
    },

    /** 验证停机结束时间 */
    validateEndTime(rule, value, callback) {
      if (!value) {
        callback();
        return;
      }

      // 验证结束时间必须晚于开始时间
      if (this.form.startTime) {
        const startTime = new Date(this.form.startTime);
        const endTime = new Date(value);

        if (endTime <= startTime) {
          callback(new Error('停机结束时间必须晚于开始时间'));
          return;
        }
      }

      callback();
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
