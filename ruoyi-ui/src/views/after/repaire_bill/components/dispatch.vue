<template>
  <div>
    <!-- 添加或修改维修单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="140px">

        <el-tabs>
          <el-tab-pane label="工单信息">
            <el-card shadow="never">
              <div slot="header" class="clearfix">
                <span>基本信息</span>
              </div>
              <div class="m-t p-r-lg">
                <el-row :gutter="20">
                  <el-col :span="12">
                    <el-form-item label="维修单号" prop="code">
                      <el-input v-model="form.code" placeholder="自动生成" :disabled="true" />
                    </el-form-item>
                  </el-col>
                  <el-col :span="12">
                    <el-form-item label="代理商" prop="agentId">
                      <ChoiceAgent v-model="form.agentId" placeholder="请输入代理商编号" :disabled="true" />
                    </el-form-item>
                  </el-col>
                </el-row>
                <el-row :gutter="20">
                  <el-col :span="12">
                    <el-form-item label="设备编号" prop="deviceId">
                      <el-input v-model="form.deviceId" placeholder="请输入设备编号" :disabled="true" />
                    </el-form-item>
                  </el-col>
                  <el-col :span="12">
                    <el-form-item label="设备名称" prop="deviceName">
                      <el-input v-model="form.deviceName" placeholder="请输入设备名称" :disabled="true" />
                    </el-form-item>
                  </el-col>
                </el-row>
                <el-row :gutter="20">
                  <el-col :span="12">
                    <el-form-item label="客户名称" prop="customerName">
                      <el-input v-model="form.customerName" placeholder="请输入客户名称" :disabled="true" />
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
                    <el-form-item label="维修费用" prop="repairCost">
                      <el-input v-model="form.repairCost" placeholder="请输入维修费用" :disabled="true" />
                    </el-form-item>
                  </el-col>
                  <el-col :span="12">
                    <el-form-item label="报修时间" prop="repairTime">
                      <el-input v-model="form.repairTime" placeholder="请输入报修时间" :disabled="true" />
                    </el-form-item>
                  </el-col>
                </el-row>
                <el-row :gutter="20">
                  <el-col :span="12">
                    <el-form-item label="故障类型" prop="type">
                      <el-select v-model="form.type" clearable placeholder="请选择故障类型" :disabled="true">
                        <el-option
                          v-for="dict in dict.type.fault_type"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                        />
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="12">
                    <el-form-item label="故障描述" prop="faultDescription">
                      <el-input v-model="form.faultDescription" type="textarea" placeholder="请输入内容" :disabled="true" />
                    </el-form-item>
                  </el-col>
                  <!-- <el-col :span="12">
                    <el-form-item label="故障图片" prop="faultImg">
                      <image-upload v-model="form.faultImg"/>
                    </el-form-item>
                  </el-col> -->
                </el-row>
              </div>
            </el-card>
            <el-card shadow="never" class="m-t">
              <div slot="header" class="clearfix">
                <span>派工信息</span>
              </div>
              <div class="p-r-lg">
                <el-row :gutter="20">
                  <el-col :span="12">
                    <el-form-item label="维修方式" prop="dispatchType">
                      <el-radio-group v-model="query.dispatchType">
                        <el-radio label="customer">自行维修</el-radio>
                        <el-radio label="beiteng">贝腾维修</el-radio>
                      </el-radio-group>
                    </el-form-item>
                  </el-col>
                  <el-col :span="12">
                    <el-form-item label="维修人员" prop="targetUserId" v-if="query.dispatchType === 'customer'">
                      <el-select v-model="query.targetUserId" placeholder="请选择维修人员" @change="handleTargetUserIdChange">
                        <el-option
                          v-for="item in employeeList"
                          :key="item.userId"
                          :label="item.userName"
                          :value="item.userId"
                        />
                      </el-select>
                    </el-form-item>
                  </el-col>
                </el-row>
                <!-- <el-row :gutter="20">
                  <el-col :span="12">
                    <el-form-item label="是否更换配件" prop="isChangePart">
                      <el-radio-group v-model="form.isChangePart">
                        <el-radio
                          v-for="dict in dict.type.sys_int_yes_no"
                          :key="dict.value"
                          :label="dict.value"
                        >{{dict.label}}</el-radio>
                      </el-radio-group>
                    </el-form-item>
                  </el-col>
                  <el-col :span="12">
                    <el-form-item label="是否收费" prop="isCharge">
                      <el-radio-group v-model="form.isCharge">
                        <el-radio
                          v-for="dict in dict.type.sys_int_yes_no"
                          :key="dict.value"
                          :label="dict.value"
                        >{{dict.label}}</el-radio>
                      </el-radio-group>
                    </el-form-item>
                  </el-col>
                  <el-col :span="12">
                    <el-form-item label="是否保质期内" prop="isShelfLife">
                      <el-radio-group v-model="form.isShelfLife">
                        <el-radio
                          v-for="dict in dict.type.sys_int_yes_no"
                          :key="dict.value"
                          :label="dict.value"
                        >{{dict.label}}</el-radio>
                      </el-radio-group>
                    </el-form-item>
                  </el-col>
                  <el-col :span="12">
                    <el-form-item label="是否延期付款" prop="isPostponePayment">
                      <el-radio-group v-model="form.isPostponePayment">
                        <el-radio
                          v-for="dict in dict.type.sys_int_yes_no"
                          :key="dict.value"
                          :label="dict.value"
                        >{{dict.label}}</el-radio>
                      </el-radio-group>
                    </el-form-item>
                  </el-col>
                </el-row> -->
              </div>
            </el-card>
          </el-tab-pane>
          <!-- <el-tab-pane label="配件信息">
            <div class="m-t p-r-lg">
              <el-table :data="[]">
                <el-table-column align="center" label="#" prop="id" width="65"/>
                <el-table-column align="center" label="配件编号" prop="partCode"/>
                <el-table-column align="center" label="配件名称" prop="partName"/>
                <el-table-column align="center" label="配件单位" prop="num"/>
                <el-table-column align="center" label="配件规格" prop="price"/>
                <el-table-column align="center" label="配件数量" prop="price"/>
                <el-table-column align="center" label="操作" prop="totalPrice"/>
              </el-table>
            </div>
          </el-tab-pane> -->
        </el-tabs>

        <el-row :gutter="20" v-if="false">
          <el-col :span="12">
            <el-form-item label="故障单编号" prop="faultBillId">
              <el-input v-model="form.faultBillId" placeholder="请输入故障单编号" />
            </el-form-item>
          </el-col>
          <!-- <el-col :span="12">
            <el-form-item label="故障单号" prop="faultBillCode">
              <el-input v-model="form.faultBillCode" placeholder="请输入故障单号" />
            </el-form-item>
          </el-col> -->
          <el-col :span="12">
            <el-form-item label="维修单号" prop="code">
              <el-input v-model="form.code" placeholder="请输入维修单号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="维修单类型" prop="billType">
              <el-select v-model="form.billType" placeholder="请选择维修单类型">
                <el-option
                  v-for="dict in dict.type.beta_repaire_bill_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设备" prop="deviceId">
              <ChoiceDevice v-model="form.deviceId" placeholder="请输入设备编号" />
              <!-- <el-input v-model="form.deviceId" placeholder="请输入设备编号"/> -->
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20" v-if="false">
          <!-- <el-col :span="12">
            <el-form-item label="设备名称" prop="deviceName">
              <el-input v-model="form.deviceName" placeholder="请输入设备名称" />
            </el-form-item>
          </el-col> -->
          <!-- <el-col :span="12">
            <el-form-item label="代理商名称" prop="agentName">
              <el-input v-model="form.agentName" placeholder="请输入代理商名称" />
            </el-form-item>
          </el-col> -->
          <el-col :span="12">
            <el-form-item label="客户" prop="customerId">
              <ChoiceCustomer v-model="form.customerId" placeholder="请输入客户编号"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="项目编号" prop="projectId">
              <el-input v-model="form.projectId" placeholder="请输入项目编号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="维修类型" prop="repairType">
              <el-radio-group v-model="form.repairType">
                <el-radio
                  v-for="dict in dict.type.beta_repaire_type"
                  :key="dict.value"
                  :label="dict.value"
                >{{dict.label}}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="派工审核状态" prop="dispatchApprovalStatus">
              <el-radio-group v-model="form.dispatchApprovalStatus">
                <el-radio
                  v-for="dict in dict.type.beta_repaire_dispatch_approval_status"
                  :key="dict.value"
                  :label="dict.value"
                >{{dict.label}}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="配件审核状态" prop="partApprovalStatus">
              <el-radio-group v-model="form.partApprovalStatus">
                <el-radio
                  v-for="dict in dict.type.beta_repaire_part_request_approval_status"
                  :key="dict.value"
                  :label="dict.value"
                >{{dict.label}}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="维修状态" prop="repairStatus">
              <el-radio-group v-model="form.repairStatus">
                <el-radio
                  v-for="dict in dict.type.beta_repaire_status"
                  :key="dict.value"
                  :label="dict.value"
                >{{dict.label}}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="维修金额" prop="repairAmount">
              <el-input v-model="form.repairAmount" placeholder="请输入维修金额" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="维修工程师编号" prop="repairEngineerId">
              <el-input v-model="form.repairEngineerId" placeholder="请输入维修工程师编号" />
            </el-form-item>
          </el-col>
          <!-- <el-col :span="12">
            <el-form-item label="维修工程师名称" prop="repairEngineerName">
              <el-input v-model="form.repairEngineerName" placeholder="请输入维修工程师名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="维修工程师联系方式" prop="repairEngineerContract">
              <el-input v-model="form.repairEngineerContract" placeholder="请输入维修工程师联系方式" />
            </el-form-item>
          </el-col> -->
          <el-col :span="12">
            <el-form-item label="解决方案" prop="solveMethod">
              <el-input v-model="form.solveMethod" placeholder="请输入解决方案" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="解决图片" prop="solveImg">
              <image-upload v-model="form.solveImg"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="报修时间" prop="reportTime">
              <el-date-picker clearable
                              v-model="form.reportTime"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择报修时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="维修时间" prop="repairTime">
              <el-date-picker clearable
                              v-model="form.repairTime"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择维修时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="派工时间" prop="dispatchTime">
              <el-date-picker clearable
                              v-model="form.dispatchTime"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择派工时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="接单时间" prop="receiveTime">
              <el-date-picker clearable
                              v-model="form.receiveTime"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择接单时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="完成时间" prop="finishTime">
              <el-date-picker clearable
                              v-model="form.finishTime"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择完成时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="验收时间" prop="checkTime">
              <el-date-picker clearable
                              v-model="form.checkTime"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择验收时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="验收评分" prop="checkRate">
              <el-input v-model="form.checkRate" placeholder="请输入验收评分" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="验收描述" prop="checkDescription">
              <el-input v-model="form.checkDescription" type="textarea" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="验收书" prop="checkImg">
              <image-upload v-model="form.checkImg"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="验收签名" prop="checkSignImg">
              <image-upload v-model="form.checkSignImg"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="付款信息" prop="paymentLog">
              <el-input v-model="form.paymentLog" placeholder="请输入付款信息" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="操作日志" prop="operationLog">
              <el-input v-model="form.operationLog" placeholder="请输入操作日志" />
            </el-form-item>
          </el-col>
          <!-- <el-col :span="12">
            <el-form-item label="删除标志" prop="delFlag">
              <el-input v-model="form.delFlag" placeholder="请输入删除标志" />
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
import { listRepaire_bill, getRepaire_bill, delRepaire_bill, dispatchRepaire_bill } from "@/api/after/repaire_bill";
import { getDevice, getEmployeeList } from "@/api/business/device";
import { ChoiceDevice } from "@/components/DeviceManage";
import { ChoiceAgent } from "@/components/AgentManage";
import { ChoiceCustomer } from "@/components/CustomerManage";

export default {
  name: "Repaire_bill",
  components: {
    ChoiceDevice,
    ChoiceAgent,
    ChoiceCustomer,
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
  dicts: ['fault_type', 'sys_int_yes_no', 'beta_repaire_bill_type', 'beta_repaire_part_request_approval_status', 'beta_repaire_dispatch_approval_status', 'beta_repaire_status', 'beta_repaire_type'],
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
      // 维修单表格数据
      repaire_billList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 删除标志时间范围
      dateRangeReportTime: [],
      // 删除标志时间范围
      dateRangeRepairTime: [],
      // 删除标志时间范围
      dateRangeRequireArriveTime: [],
      // 删除标志时间范围
      dateRangeDispatchTime: [],
      // 删除标志时间范围
      dateRangeReceiveTime: [],
      // 删除标志时间范围
      dateRangeFinishTime: [],
      // 删除标志时间范围
      dateRangeCheckTime: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        faultBillId: null,
        faultBillCode: null,
        code: null,
        billType: null,
        repairType: null,
        deviceId: null,
        deviceName: null,
        agentId: null,
        agentName: null,
        customerId: null,
        customerName: null,
        customerContract: null,
        customerContractPhone: null,
        projectId: null,
        projectName: null,
        dispatchApprovalStatus: null,
        partApprovalStatus: null,
        repairStatus: null,
        repairAmount: null,
        repairEngineerId: null,
        repairEngineerName: null,
        repairEngineerContract: null,
        isShelfLife: null,
        isCharge: null,
        isPostponePayment: null,
        isChangePart: null,
        faultType: null,
        faultDescription: null,
        faultImg: null,
        solveMethod: null,
        solveImg: null,
        reportTime: null,
        repairTime: null,
        requireArriveTime: null,
        dispatchTime: null,
        receiveTime: null,
        finishTime: null,
        checkTime: null,
        checkRate: null,
        checkDescription: null,
        checkImg: null,
        checkSignImg: null,
        paymentLog: null,
        operationLog: null,
      },
      query: {
        dispatchType: '',
        targetUserId: '',
        targetUserName: ''
      },
      employeeList: [],
      device: {},
      // 表单参数
      form: {},
      // 表单校验
      rules: {
      }
    };
  },
  methods: {
    getDevice() {
      if (this.form.deviceId) {
        getDevice(this.form.deviceId).then(response => {
          this.device = response.data;
          console.log(this.device)
        });
      }
    },
    getEmployeeList() {
      getEmployeeList().then(response => {
        this.employeeList = response.data;
      });
    },
    handleTargetUserIdChange () {
      if (this.query.targetUserId) {
        this.query.targetUserName = this.employeeList.find(item => item.userId === this.query.targetUserId)?.userName || ''
      }
    },
    /** 查询维修单列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.dateRangeReportTime && '' != this.dateRangeReportTime) {
        this.queryParams.params["beginReportTime"] = this.dateRangeReportTime[0];
        this.queryParams.params["endReportTime"] = this.dateRangeReportTime[1];
      }
      if (null != this.dateRangeRepairTime && '' != this.dateRangeRepairTime) {
        this.queryParams.params["beginRepairTime"] = this.dateRangeRepairTime[0];
        this.queryParams.params["endRepairTime"] = this.dateRangeRepairTime[1];
      }
      if (null != this.dateRangeRequireArriveTime && '' != this.dateRangeRequireArriveTime) {
        this.queryParams.params["beginRequireArriveTime"] = this.dateRangeRequireArriveTime[0];
        this.queryParams.params["endRequireArriveTime"] = this.dateRangeRequireArriveTime[1];
      }
      if (null != this.dateRangeDispatchTime && '' != this.dateRangeDispatchTime) {
        this.queryParams.params["beginDispatchTime"] = this.dateRangeDispatchTime[0];
        this.queryParams.params["endDispatchTime"] = this.dateRangeDispatchTime[1];
      }
      if (null != this.dateRangeReceiveTime && '' != this.dateRangeReceiveTime) {
        this.queryParams.params["beginReceiveTime"] = this.dateRangeReceiveTime[0];
        this.queryParams.params["endReceiveTime"] = this.dateRangeReceiveTime[1];
      }
      if (null != this.dateRangeFinishTime && '' != this.dateRangeFinishTime) {
        this.queryParams.params["beginFinishTime"] = this.dateRangeFinishTime[0];
        this.queryParams.params["endFinishTime"] = this.dateRangeFinishTime[1];
      }
      if (null != this.dateRangeCheckTime && '' != this.dateRangeCheckTime) {
        this.queryParams.params["beginCheckTime"] = this.dateRangeCheckTime[0];
        this.queryParams.params["endCheckTime"] = this.dateRangeCheckTime[1];
      }
      listRepaire_bill(this.queryParams).then(response => {
        this.repaire_billList = response.rows;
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
        code: null,
        billType: null,
        repairType: null,
        deviceId: null,
        deviceName: null,
        agentId: null,
        agentName: null,
        customerId: null,
        customerName: null,
        customerContract: null,
        customerContractPhone: null,
        projectId: null,
        projectName: null,
        dispatchApprovalStatus: null,
        partApprovalStatus: null,
        repairStatus: null,
        repairAmount: null,
        repairEngineerId: null,
        repairEngineerName: null,
        repairEngineerContract: null,
        isShelfLife: null,
        isCharge: null,
        isPostponePayment: null,
        isChangePart: null,
        faultType: null,
        faultDescription: null,
        faultImg: null,
        solveMethod: null,
        solveImg: null,
        reportTime: null,
        repairTime: null,
        requireArriveTime: null,
        dispatchTime: null,
        receiveTime: null,
        finishTime: null,
        checkTime: null,
        checkRate: null,
        checkDescription: null,
        checkImg: null,
        checkSignImg: null,
        paymentLog: null,
        operationLog: null,
        delFlag: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      };

      const path = this.$route.path;
      if (path === '/after_sale/repaire_bill') {
        this.form.billType = 'tenant'
      } else {
        this.form.billType = 'beiteng'
      }
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      // this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.dateRangeReportTime = [];
      this.dateRangeRepairTime = [];
      this.dateRangeRequireArriveTime = [];
      this.dateRangeDispatchTime = [];
      this.dateRangeReceiveTime = [];
      this.dateRangeFinishTime = [];
      this.dateRangeCheckTime = [];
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
    /** 修改按钮操作 */
    handleDispatch(row) {
      this.reset();
      const id = row.id || this.ids
      getRepaire_bill(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "处理工单";
        this.getDevice()
      });
      this.getEmployeeList()
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            if (this.query.dispatchType === 'beiteng') {
              this.query.targetUserId = this.device.salesId
              this.query.targetUserName = this.device.salesName
            }
            this.query.targetUserId = this.device.salesId
            this.query.targetUserName = this.device.salesName
            dispatchRepaire_bill(this.form.id, this.query).then(response => {
              this.$modal.msgSuccess("派工成功");
              this.open = false;
              this.$emit('getList');
            });
          } else {
            // addRepaire_bill(this.form).then(response => {
            //   this.$modal.msgSuccess("新增成功");
            //   this.open = false;
            //   this.$emit('getList');
            // });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除维修单编号为"' + ids + '"的数据项？').then(function() {
        return delRepaire_bill(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('after/repaire_bill/export', {
        ...this.queryParams
      }, `repaire_bill_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
