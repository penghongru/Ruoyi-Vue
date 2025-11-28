<template>
  <div class="app-container">
    <el-form class="search-box" :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="故障单编号" prop="faultBillId">
        <el-input
            v-model="queryParams.faultBillId"
            placeholder="请输入故障单编号"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <!-- <el-form-item label="故障单号" prop="faultBillCode">
        <el-input
            v-model="queryParams.faultBillCode"
            placeholder="请输入故障单号"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="维修单编号" prop="repairBillId">
        <el-input
            v-model="queryParams.repairBillId"
            placeholder="请输入维修单编号"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="维修单号" prop="repairBillCode">
        <el-input
            v-model="queryParams.repairBillCode"
            placeholder="请输入维修单号"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="项目编号" prop="projectId">
        <el-input
            v-model="queryParams.projectId"
            placeholder="请输入项目编号"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="项目名称" prop="projectName">
        <el-input
            v-model="queryParams.projectName"
            placeholder="请输入项目名称"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="设备编号" prop="deviceId">
        <el-input
            v-model="queryParams.deviceId"
            placeholder="请输入设备编号"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="设备名称" prop="deviceName">
        <el-input
            v-model="queryParams.deviceName"
            placeholder="请输入设备名称"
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
      </el-form-item>
      <el-form-item label="客户编号" prop="customerId">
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
      <el-form-item label="客户联系人" prop="customerContract">
        <el-input
            v-model="queryParams.customerContract"
            placeholder="请输入客户联系人"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="客户联系电话" prop="customerPhone">
        <el-input
            v-model="queryParams.customerPhone"
            placeholder="请输入客户联系电话"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item> -->
      <el-form-item label="报修时间">
        <el-date-picker
            v-model="dateRangeRepairDate"
            style="width: 240px"
            value-format="yyyy-MM-dd"
            type="daterange"
            range-separator="-"
            start-placeholder="开始日期"
            end-placeholder="结束日期"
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
            v-hasPermi="['after:maintenance_consume:add']"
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
            v-hasPermi="['after:maintenance_consume:edit']"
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
            v-hasPermi="['after:maintenance_consume:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            :disabled="multiple"
            @click="handleExport"
            v-hasPermi="['after:maintenance_consume:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="maintenance_consumeList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="序号" align="center" type="index" width="60">
        <template slot-scope="scope">
          <span>{{ (queryParams.pageNum - 1) * queryParams.pageSize + scope.$index + 1 }}</span>
        </template>
      </el-table-column>
      <el-table-column label="维修单号" align="center" prop="repairBillCode" min-width="120" show-overflow-tooltip />
      <el-table-column label="设备编号" align="center" prop="deviceCode" min-width="120" show-overflow-tooltip />
      <el-table-column label="设备名称" align="center" prop="deviceName" min-width="120" show-overflow-tooltip />
      <el-table-column label="代理商" align="center" prop="agentName" min-width="120" show-overflow-tooltip />
      <el-table-column label="报修日期" align="center" prop="repairDate" width="120">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.repairDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="更换数量" align="center" prop="totalPartNum" width="100">
        <template slot-scope="scope">
          <span>{{ calculateTotalPartNum(scope.row.partList) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="更换金额" align="center" prop="totalPartAmount" width="120">
        <template slot-scope="scope">
          <span>{{ calculateTotalPartAmount(scope.row.partList) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['after:maintenance_consume:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['after:maintenance_consume:remove']"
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

    <!-- 添加或修改维保耗材对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px" class="p-r">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="故障单" prop="faultBillId">
              <ChoiceFaultBill
                v-model="form.faultBillId"
                :obj="form"
                code-key="faultBillCode"
                placeholder="请选择故障单"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="故障单号" prop="faultBillCode">
              <el-input v-model="form.faultBillCode" placeholder="故障单号" :disabled="true" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="维修单" prop="repairBillId">
              <ChoiceRepairBill
                v-model="form.repairBillId"
                :obj="form"
                code-key="repairBillCode"
                placeholder="请选择维修单"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="维修单号" prop="repairBillCode">
              <el-input v-model="form.repairBillCode" placeholder="维修单号" :disabled="true" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="项目编号" prop="projectId">
              <el-input v-model="form.projectId" placeholder="请输入项目编号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="项目名称" prop="projectName">
              <el-input v-model="form.projectName" placeholder="请输入项目名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设备" prop="deviceId">
              <ChoiceDevice
                v-model="form.deviceId"
                :obj="form"
                name-key="deviceName"
                placeholder="请选择设备"
                @change="handleDeviceChange"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设备名称" prop="deviceName">
              <el-input v-model="form.deviceName" placeholder="设备名称" :disabled="true" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="代理商编号" prop="agentId">
              <el-input v-model="form.agentId" placeholder="请输入代理商编号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="代理商名称" prop="agentName">
              <el-input v-model="form.agentName" placeholder="请输入代理商名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="客户编号" prop="customerId">
              <el-input v-model="form.customerId" placeholder="请输入客户编号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="客户名称" prop="customerName">
              <el-input v-model="form.customerName" placeholder="请输入客户名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="客户联系人" prop="customerContract">
              <el-input v-model="form.customerContract" placeholder="请输入客户联系人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="客户联系电话" prop="customerPhone">
              <el-input v-model="form.customerPhone" placeholder="请输入客户联系电话" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="报修时间" prop="repairDate">
              <el-date-picker clearable
                              v-model="form.repairDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择报修时间">
              </el-date-picker>
            </el-form-item>
          </el-col>

          <!-- 配件明细 -->
          <el-col :span="24">
            <el-form-item label="配件明细">
              <div style="margin-bottom: 10px;">
                <el-button
                  type="primary"
                  size="small"
                  icon="el-icon-plus"
                  @click="handleSelectPart"
                  :disabled="!form.deviceId">
                  选择配件
                </el-button>
                <span v-if="!form.deviceId" style="margin-left: 10px; color: #F56C6C; font-size: 12px;">
                  ⚠️ 请先选择设备后再选择配件
                </span>
              </div>

              <el-table :data="form.partList" border style="margin-top: 10px;" max-height="400">
                <el-table-column label="配件编号" prop="partCode" width="130" />
                <el-table-column label="配件名称" prop="partName" min-width="150" show-overflow-tooltip />
                <el-table-column label="单价(元)" prop="unitPrice" width="160" align="center">
                  <template slot-scope="scope">
                    <el-input-number
                      v-model="scope.row.unitPrice"
                      :precision="2"
                      :min="0"
                      :max="999999"
                      size="small"
                      controls-position="right"
                      @change="calculatePartTotal(scope.row)"
                      style="width: 150px;"
                    />
                  </template>
                </el-table-column>
                <el-table-column label="数量" prop="partNum" width="140" align="center">
                  <template slot-scope="scope">
                    <el-input-number
                      v-model="scope.row.partNum"
                      :min="1"
                      :max="9999"
                      size="small"
                      controls-position="right"
                      @change="calculatePartTotal(scope.row)"
                      style="width: 130px;"
                    />
                  </template>
                </el-table-column>
                <el-table-column label="总价(元)" prop="totalPrice" width="120">
                  <template slot-scope="scope">
                    <span style="color: #E6A23C; font-weight: bold;">{{ scope.row.totalPrice || 0 }}</span>
                  </template>
                </el-table-column>
                <el-table-column label="备注" prop="remark" min-width="150">
                  <template slot-scope="scope">
                    <el-input v-model="scope.row.remark" size="small" placeholder="备注信息" />
                  </template>
                </el-table-column>
                <el-table-column label="操作" width="80" align="center" fixed="right">
                  <template slot-scope="scope">
                    <el-button
                      type="text"
                      size="small"
                      icon="el-icon-delete"
                      style="color: #F56C6C;"
                      @click="handleDeletePart(scope.$index)">
                      删除
                    </el-button>
                  </template>
                </el-table-column>
              </el-table>

              <div v-if="form.partList && form.partList.length > 0" style="margin-top: 10px; padding: 10px; background: #F5F7FA; border-radius: 4px;">
                <el-row>
                  <el-col :span="8">
                    <span style="color: #606266;">配件种类: <strong>{{ form.partList.length }}</strong> 种</span>
                  </el-col>
                  <el-col :span="8">
                    <span style="color: #606266;">配件总数量: <strong style="color: #409EFF;">{{ getTotalPartNum() }}</strong></span>
                  </el-col>
                  <el-col :span="8">
                    <span style="color: #606266;">配件总金额: <strong style="color: #E6A23C;">¥{{ getTotalPartAmount() }}</strong></span>
                  </el-col>
                </el-row>
              </div>

              <el-empty v-else description="暂无配件明细，请点击上方按钮选择配件" :image-size="80"></el-empty>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 选择配件对话框 -->
    <el-dialog title="选择产品配件" :visible.sync="partSelectOpen" width="650px" append-to-body>
      <div style="margin-bottom: 15px; padding: 10px; background: #E6F7FF; border-left: 4px solid #1890FF;">
        <i class="el-icon-info" style="color: #1890FF;"></i>
        <span style="margin-left: 5px; color: #606266;">
          从当前设备关联的产品配件中选择，可多选
        </span>
      </div>

      <!-- 配件列表表格 -->
      <el-table
        v-if="!partsLoading && availablePartList.length > 0"
        :data="availablePartList"
        @selection-change="handlePartSelectionChange"
        border
        max-height="450"
      >
        <el-table-column type="selection" width="50" align="center" />
        <el-table-column label="配件编号" prop="code" width="120" />
        <el-table-column label="配件名称" prop="name" min-width="150" show-overflow-tooltip />
        <el-table-column label="参考单价" prop="price" width="120" align="right">
          <template slot-scope="scope">
            <span style="color: #E6A23C;">¥{{ scope.row.price || 0 }}</span>
          </template>
        </el-table-column>
      </el-table>

      <!-- 加载状态 -->
      <div v-if="partsLoading" style="text-align: center; padding: 50px 0;">
        <i class="el-icon-loading" style="font-size: 32px; color: #409EFF;"></i>
        <p style="margin-top: 10px; color: #909399;">正在加载配件列表...</p>
      </div>

      <!-- 无数据提示 -->
      <el-empty
        v-if="!partsLoading && availablePartList.length === 0"
        description="该设备关联的产品暂无配件信息"
        :image-size="100"
      >
        <template slot="description">
          <p style="color: #909399; margin-bottom: 10px;">该设备关联的产品暂无配件信息</p>
          <p style="color: #C0C4CC; font-size: 12px;">
            <i class="el-icon-warning"></i> 请先在产品管理中为该产品添加配件信息
          </p>
        </template>
      </el-empty>

      <div slot="footer" class="dialog-footer">
        <el-button @click="partSelectOpen = false">取 消</el-button>
        <el-button type="primary" @click="confirmSelectPart" :disabled="selectedParts.length === 0">
          确定选择 ({{ selectedParts.length }})
        </el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
  import { listMaintenance_consume, getMaintenance_consume, delMaintenance_consume, addMaintenance_consume, updateMaintenance_consume, getAvailablePartsByDeviceId } from "@/api/after/maintenance_consume";
  import { ChoiceDevice } from "@/components/DeviceManage";
  import { ChoiceFaultBill } from "@/components/FaultBillManage";
  import { ChoiceRepairBill } from "@/components/RepairBillManage";

  export default {
    name: "Maintenance_consume",
    components: {
      ChoiceDevice,
      ChoiceFaultBill,
      ChoiceRepairBill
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
        // 维保耗材表格数据
        maintenance_consumeList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 配件金额时间范围
        dateRangeRepairDate: [],
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
          faultBillId: null,
          faultBillCode: null,
          repairBillId: null,
          repairBillCode: null,
          projectId: null,
          projectName: null,
          deviceId: null,
          deviceName: null,
          agentId: null,
          agentName: null,
          customerId: null,
          customerName: null,
          customerContract: null,
          customerPhone: null,
          repairDate: null,
        },
        // 表单参数
        form: {},
        // 表单校验
        rules: {},
        // 配件选择相关
        partSelectOpen: false,    // 选择配件对话框
        availablePartList: [],    // 可选配件列表
        selectedParts: [],        // 已选择的配件
        partsLoading: false,      // 配件加载状态
      };
    },
    created() {
      this.getList();
    },
    methods: {
      /** 计算配件总数量 */
      calculateTotalPartNum(partList) {
        if (!partList || partList.length === 0) {
          return 0;
        }
        return partList.reduce((sum, part) => sum + (part.partNum || 0), 0);
      },
      /** 计算配件总金额 */
      calculateTotalPartAmount(partList) {
        if (!partList || partList.length === 0) {
          return '0.00';
        }
        const total = partList.reduce((sum, part) => sum + (parseFloat(part.totalPrice) || 0), 0);
        return total.toFixed(2);
      },
      /** 查询维保耗材列表 */
      getList() {
        this.loading = true;
        this.queryParams.params = {};
        if (null != this.dateRangeRepairDate && '' != this.dateRangeRepairDate) {
          this.queryParams.params["beginRepairDate"] = this.dateRangeRepairDate[0];
          this.queryParams.params["endRepairDate"] = this.dateRangeRepairDate[1];
        }
        listMaintenance_consume(this.queryParams).then(response => {
          this.maintenance_consumeList = response.rows;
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
          faultBillId: null,
          faultBillCode: null,
          repairBillId: null,
          repairBillCode: null,
          projectId: null,
          projectName: null,
          deviceId: null,
          deviceName: null,
          agentId: null,
          agentName: null,
          customerId: null,
          customerName: null,
          customerContract: null,
          customerPhone: null,
          repairDate: null,
          partList: [],  // 配件明细列表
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
        this.dateRangeRepairDate = [];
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
        this.title = "添加维保耗材";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getMaintenance_consume(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改维保耗材";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              updateMaintenance_consume(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addMaintenance_consume(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除维保耗材编号为"' + ids + '"的数据项？').then(function() {
          return delMaintenance_consume(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
      /** 导出按钮操作 */
      handleExport() {
        this.download('after/maintenance_consume/export', {
          ...this.queryParams
        }, `maintenance_consume_${new Date().getTime()}.xlsx`)
      },

      // ==================== 设备相关方法 ====================

      /** 设备变更事件 */
      handleDeviceChange() {
        // 设备变更时清空配件明细
        if (this.form.partList && this.form.partList.length > 0) {
          this.$modal.confirm('更换设备将清空已选择的配件明细，是否继续？').then(() => {
            this.form.partList = [];
          }).catch(() => {
            // 取消操作，不清空
          });
        }
      },

      // ==================== 配件明细相关方法 ====================

      /** 计算配件总金额（用于列表显示） */
      calculateTotalAmount(partList) {
        if (!partList || partList.length === 0) {
          return '0.00';
        }
        const total = partList.reduce((sum, part) => {
          return sum + (parseFloat(part.totalPrice) || 0);
        }, 0);
        return total.toFixed(2);
      },

      /** 打开选择配件对话框 */
      handleSelectPart() {
        if (!this.form.deviceId) {
          this.$modal.msgWarning('请先选择设备');
          return;
        }

        // 获取可选配件列表
        this.partsLoading = true;
        getAvailablePartsByDeviceId(this.form.deviceId).then(response => {
          this.availablePartList = response.data || [];
          this.partSelectOpen = true;
          this.partsLoading = false;
        }).catch(() => {
          this.partsLoading = false;
          this.$modal.msgError('获取配件列表失败');
        });
      },

      /** 配件选择变化 */
      handlePartSelectionChange(selection) {
        this.selectedParts = selection;
      },

      /** 确认选择配件 */
      confirmSelectPart() {
        if (this.selectedParts.length === 0) {
          this.$modal.msgWarning('请至少选择一个配件');
          return;
        }

        // 初始化 partList
        if (!this.form.partList) {
          this.form.partList = [];
        }

        let addedCount = 0;
        let duplicateCount = 0;

        // 将选中的配件添加到配件明细列表
        this.selectedParts.forEach(part => {
          // 检查是否已存在（根据配件编号判断）
          const exists = this.form.partList.some(p => p.partCode === part.code);
          if (!exists) {
            this.form.partList.push({
              partCode: part.code,
              partName: part.name,
              partNum: 1,
              unitPrice: parseFloat(part.price) || 0,
              totalPrice: (parseFloat(part.price) || 0).toFixed(2),
              remark: ''
            });
            addedCount++;
          } else {
            duplicateCount++;
          }
        });

        // 提示信息
        if (addedCount > 0) {
          this.$modal.msgSuccess(`成功添加 ${addedCount} 个配件${duplicateCount > 0 ? `，${duplicateCount} 个配件已存在` : ''}`);
        } else {
          this.$modal.msgWarning('所选配件已全部存在');
        }

        this.partSelectOpen = false;
        this.selectedParts = [];
      },

      /** 计算单个配件总价 */
      calculatePartTotal(row) {
        const unitPrice = parseFloat(row.unitPrice) || 0;
        const partNum = parseInt(row.partNum) || 0;
        row.totalPrice = (unitPrice * partNum).toFixed(2);
      },

      /** 删除配件 */
      handleDeletePart(index) {
        this.$modal.confirm('确定删除该配件吗？').then(() => {
          this.form.partList.splice(index, 1);
          this.$modal.msgSuccess('删除成功');
        }).catch(() => {});
      },

      /** 获取配件总数量 */
      getTotalPartNum() {
        if (!this.form.partList || this.form.partList.length === 0) {
          return 0;
        }
        return this.form.partList.reduce((sum, part) => {
          return sum + (parseInt(part.partNum) || 0);
        }, 0);
      },

      /** 获取配件总金额 */
      getTotalPartAmount() {
        if (!this.form.partList || this.form.partList.length === 0) {
          return '0.00';
        }
        const total = this.form.partList.reduce((sum, part) => {
          return sum + (parseFloat(part.totalPrice) || 0);
        }, 0);
        return total.toFixed(2);
      }
    }
  };
</script>
