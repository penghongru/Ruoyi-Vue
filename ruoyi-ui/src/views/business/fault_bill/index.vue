<template>
  <div class="app-container">
    <el-form class="search-box" v-show="showSearch" ref="queryForm" :inline="true" :model="queryParams" label-width="68px" size="small">
      <el-form-item label="维修单号" prop="fixCode">
        <el-input
          v-model="queryParams.fixCode"
          clearable
          placeholder="请输入维修单号"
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
      </el-form-item>
      <el-form-item label="故障状态" prop="status">
        <el-select v-model="queryParams.status" clearable placeholder="请选择故障状态">
          <el-option
            v-for="dict in dict.type.beta_fault_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button icon="el-icon-search" size="mini" type="primary" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <!-- <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:fault_bill:add']"
          icon="el-icon-plus"
          plain
          size="mini"
          type="primary"
          @click="handleAdd"
        >新增
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:fault_bill:edit']"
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
          v-hasPermi="['business:fault_bill:remove']"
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
          v-hasPermi="['business:fault_bill:export']"
          icon="el-icon-download"
          plain
          size="mini"
          type="warning"
          :disabled="multiple"
          @click="handleExport"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row> -->

    <el-table v-loading="loading" :data="fault_billList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column align="center" type="selection" width="55"/>
      <el-table-column align="center" label="序号" type="index" width="60">
        <template slot-scope="scope">
          <span>{{ (queryParams.pageNum - 1) * queryParams.pageSize + scope.$index + 1 }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="设备编号" prop="deviceCode" width="120" show-overflow-tooltip/>
      <el-table-column align="center" label="设备名称" prop="deviceName" min-width="120" show-overflow-tooltip/>
      <el-table-column align="center" label="代理商" prop="agentName" min-width="120" show-overflow-tooltip/>
      <el-table-column align="center" label="客户" prop="customerName" min-width="120" show-overflow-tooltip/>
      <el-table-column align="center" label="项目名称" prop="projectName" min-width="150" show-overflow-tooltip/>
      <el-table-column align="center" label="故障描述" prop="description" min-width="200" show-overflow-tooltip/>
      <el-table-column align="center" label="故障类型" prop="type" width="120">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.type === '机械故障'" type="danger" size="small">{{ scope.row.type }}</el-tag>
          <el-tag v-else-if="scope.row.type === '电气故障'" type="warning" size="small">{{ scope.row.type }}</el-tag>
          <el-tag v-else-if="scope.row.type === '温度异常'" type="danger" size="small">{{ scope.row.type }}</el-tag>
          <el-tag v-else-if="scope.row.type === '压力异常'" type="warning" size="small">{{ scope.row.type }}</el-tag>
          <el-tag v-else type="info" size="small">{{ scope.row.type || '-' }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column align="center" label="开始时间" prop="startTime" width="160">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.startTime, '{y}-{m}-{d} {h}:{i}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="结束时间" prop="endTime" width="160">
        <template slot-scope="scope">
          <span>{{ scope.row.endTime ? parseTime(scope.row.endTime, '{y}-{m}-{d} {h}:{i}') : '-' }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="故障时长(h)" prop="duration" width="110">
        <template slot-scope="scope">
          <span v-if="scope.row.duration">{{ (scope.row.duration / 3600).toFixed(2) }}</span>
          <span v-else>-</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="处理状态" prop="status" width="100">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.status === '进行中'" type="warning" size="small">进行中</el-tag>
          <el-tag v-else-if="scope.row.status === '已解决'" type="success" size="small">已解决</el-tag>
          <el-tag v-else-if="scope.row.status === '待处理'" type="info" size="small">待处理</el-tag>
          <el-tag v-else type="info" size="small">{{ scope.row.status || '-' }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column align="center" class-name="small-padding fixed-width" label="操作">
        <template slot-scope="scope">
          <div v-if="scope.row.status === '进行中'">
            <el-button
              v-hasPermi="['business:fault_bill:cancel']"
              icon="el-icon-delete"
              size="mini"
              type="text"
              @click="handleCancel(scope.row)"
            >取消
            </el-button>
            <el-button
              v-hasPermi="['business:fault_bill:repair']"
              icon="el-icon-edit"
              size="mini"
              type="text"
              @click="handleRepair(scope.row)"
            >报修
            </el-button>
          </div>
          <!-- <el-button
            v-hasPermi="['business:fault_bill:edit']"
            icon="el-icon-edit"
            size="mini"
            type="text"
            @click="handleUpdate(scope.row)"
          >修改
          </el-button>
          <el-button
            v-hasPermi="['business:fault_bill:remove']"
            icon="el-icon-delete"
            size="mini"
            type="text"
            @click="handleDelete(scope.row)"
          >删除
          </el-button> -->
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

    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="140px">

        <el-card shadow="never">
          <div slot="header" class="clearfix">
            <span>故障信息</span>
          </div>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="故障类型" prop="type">
                <el-select v-model="form.type" clearable placeholder="请选择故障类型">
                  <el-option
                    v-for="dict in dict.type.fault_type"
                    :key="dict.value"
                    :label="dict.label"
                    :value="dict.value"
                  />
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="24">
              <el-form-item label="故障描述" prop="description">
                <el-input v-model="form.description" placeholder="请输入内容" type="textarea"/>
              </el-form-item>
            </el-col>
            <el-col :span="24">
              <el-form-item label="故障图片" prop="faultImg">
                <image-upload v-model="form.faultImg"/>
              </el-form-item>
            </el-col>
          </el-row>
        </el-card>

        <el-card shadow="never" class="m-t">
          <div slot="header" class="clearfix">
            <span>维修信息</span>
          </div>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="维修单号" prop="fixCode">
                <el-input v-model="form.fixCode" placeholder="自动生成" :disabled="true"  />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="维修类型" prop="fixType">
                <el-radio-group v-model="form.fixType">
                  <el-radio
                    v-for="dict in dict.type.beta_fix_type"
                    :key="dict.value"
                    :label="dict.value"
                  >{{ dict.label }}
                  </el-radio>
                </el-radio-group>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="设备" prop="deviceId">
                <ChoiceDevice v-model="form.deviceId" placeholder="请输入设备编号" :disabled="true"  />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="项目名称" prop="projectName">
                <el-input v-model="form.projectName" placeholder="请输入项目名称" :disabled="true" />
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="代理商" prop="agentId">
                <ChoiceAgent v-model="form.agentId" placeholder="请输入代理商编号" :disabled="true" />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="客户" prop="customerId">
                <ChoiceCustomer v-model="form.customerId" placeholder="请输入客户编号" :disabled="true" />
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

    <!-- 添加或修改故障管理对话框 -->
    <!-- <el-dialog :title="title" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="140px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="设备" prop="deviceId">
              <ChoiceDevice v-model="form.deviceId" placeholder="请输入设备编号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设备名称" prop="deviceName">
              <el-input v-model="form.deviceName" placeholder="请输入设备名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="代理商" prop="agentId">
              <ChoiceAgent v-model="form.agentId" placeholder="请输入代理商编号"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="代理商名称" prop="agentName">
              <el-input v-model="form.agentName" placeholder="请输入代理商名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="客户" prop="customerId">
              <ChoiceCustomer v-model="form.customerId" placeholder="请输入客户编号"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="客户名称" prop="customerName">
              <el-input v-model="form.customerName" placeholder="请输入客户名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="项目编号" prop="projectId">
              <el-input v-model="form.projectId" placeholder="请输入项目编号"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="项目名称" prop="projectName">
              <el-input v-model="form.projectName" placeholder="请输入项目名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="故障描述" prop="description">
              <el-input v-model="form.description" placeholder="请输入内容" type="textarea"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="故障状态" prop="status">
              <el-select v-model="form.status" placeholder="请选择故障状态">
                <el-option
                  v-for="dict in dict.type.beta_fault_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="故障开始时间" prop="startTime">
              <el-date-picker v-model="form.startTime"
                              clearable
                              placeholder="请选择故障开始时间"
                              type="date"
                              value-format="yyyy-MM-dd">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="故障结束时间" prop="endTime">
              <el-date-picker v-model="form.endTime"
                              clearable
                              placeholder="请选择故障结束时间"
                              type="date"
                              value-format="yyyy-MM-dd">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="故障持续时间" prop="duration">
              <el-input v-model="form.duration" placeholder="请输入故障持续时间"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="故障图片" prop="faultImg">
              <image-upload v-model="form.faultImg"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="维修单编号" prop="fixId">
              <el-input v-model="form.fixId" placeholder="请输入维修单编号"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="维修单号" prop="fixCode">
              <el-input v-model="form.fixCode" placeholder="请输入维修单号"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="维修类型" prop="fixType">
              <el-radio-group v-model="form.fixType">
                <el-radio
                  v-for="dict in dict.type.beta_fix_type"
                  :key="dict.value"
                  :label="dict.value"
                >{{ dict.label }}
                </el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="删除标志" prop="delFlag">
              <el-input v-model="form.delFlag" placeholder="请输入删除标志"/>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog> -->
  </div>
</template>

<script>
import { addFault_bill, delFault_bill, getFault_bill, listFault_bill, updateFault_bill, createRepairBillFromFault } from "@/api/business/fault_bill";
import { ChoiceDevice } from "@/components/DeviceManage";
import { ChoiceAgent } from "@/components/AgentManage";
import { ChoiceCustomer } from "@/components/CustomerManage";

export default {
  name: "Fault_bill",
  components: {
    ChoiceDevice,
    ChoiceAgent,
    ChoiceCustomer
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
  dicts: ['beta_fix_type', 'fault_type', 'beta_fault_status'],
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
      // 故障管理表格数据
      fault_billList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 删除标志时间范围
      dateRangeStartTime: [],
      // 删除标志时间范围
      dateRangeEndTime: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        deviceId: null,
        deviceName: null,
        agentId: null,
        agentName: null,
        customerId: null,
        customerName: null,
        projectId: null,
        projectName: null,
        description: null,
        status: null,
        startTime: null,
        endTime: null,
        duration: null,
        type: null,
        faultImg: null,
        fixId: null,
        fixCode: null,
        fixType: null,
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
    /** 查询故障管理列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.dateRangeStartTime && '' != this.dateRangeStartTime) {
        this.queryParams.params["beginStartTime"] = this.dateRangeStartTime[0];
        this.queryParams.params["endStartTime"] = this.dateRangeStartTime[1];
      }
      if (null != this.dateRangeEndTime && '' != this.dateRangeEndTime) {
        this.queryParams.params["beginEndTime"] = this.dateRangeEndTime[0];
        this.queryParams.params["endEndTime"] = this.dateRangeEndTime[1];
      }
      listFault_bill(this.queryParams).then(response => {
        this.fault_billList = response.rows;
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
        deviceId: null,
        deviceName: null,
        agentId: null,
        agentName: null,
        customerId: null,
        customerName: null,
        projectId: null,
        projectName: null,
        description: null,
        status: null,
        startTime: null,
        endTime: null,
        duration: null,
        type: null,
        faultImg: null,
        fixId: null,
        fixCode: null,
        fixType: null,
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
      this.dateRangeStartTime = [];
      this.dateRangeEndTime = [];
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
      this.title = "添加故障管理";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getFault_bill(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改故障管理";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            // this.form.repairStatus = '待维修'
            createRepairBillFromFault(this.form.id).then(response => {
              this.$modal.msgSuccess("报修成功");
              this.open = false;
              this.getList();
            });
          } else {
            addFault_bill(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    handleRepair (row) {
      this.reset();
      const id = row.id || this.ids
      getFault_bill(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "维修管理";
      });
    },
    handleCancel (row) {
      this.$modal.confirm('是否确认取消故障？').then(function () {
        return updateFault_bill({ id: row.id, status: '已结束' });
      }).then(() => {
        this.$modal.msgSuccess("取消成功");
        this.getList();
      }).catch(() => {
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除故障管理编号为"' + ids + '"的数据项？').then(function () {
        return delFault_bill(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/fault_bill/export', {
        ...this.queryParams
      }, `fault_bill_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
