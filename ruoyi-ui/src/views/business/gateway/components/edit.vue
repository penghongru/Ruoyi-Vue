<template>
  <div>
    <!-- 添加或修改网关管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" append-to-body width="90%">
      <el-form ref="form" :model="form" :rules="rules" label-width="130px">
        <el-tabs>
          <el-tab-pane label="网关信息">
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="网关编号" prop="code">
                  <el-input v-model="form.code" placeholder="请输入网关编号"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="网关名称" prop="name">
                  <el-input v-model="form.name" placeholder="请输入网关名称"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="客户" prop="customerId">
                  <ChoiceCustomer v-model="form.customerId" placeholder="请输入客户编号"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="代理商" prop="agentId">
                  <ChoiceAgent v-model="form.agentId" :obj="form" obj-key="agentName" placeholder="请选择代理商"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="所属项目" prop="projectId">
                  <el-input v-model="form.projectId" placeholder="请输入项目编号"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="是否测试" prop="isTest">
                  <el-switch v-model="form.isTest" active-value="1" inactive-value="0">
                  </el-switch>
                </el-form-item>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="读取间隔(s)" prop="readInterval">
                  <el-input v-model="form.readInterval" placeholder="请输入读取间隔(s)"/>
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="网关描述" prop="description">
                  <el-input v-model="form.description" type="textarea" placeholder="请输入网关描述"/>
                </el-form-item>
              </el-col>
            </el-row>
          </el-tab-pane>
          <el-tab-pane label="网关设置">
            <el-row :gutter="20">
              <el-col :span="24">
                <el-form-item label="网关图片" prop="gatewayImg">
                  <image-upload v-model="form.gatewayImg"/>
                </el-form-item>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <el-form-item label="Android背景图" prop="backgroundImg">
                  <image-upload v-model="form.backgroundImg"/>
                </el-form-item>
              </el-col>
            </el-row>
            <el-divider content-position="center">地址信息</el-divider>
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="省市区" prop="areaData">
                  <!-- <el-input v-model="form.areaData" placeholder="请输入省市区"/> -->
                  <!-- {{ areaModel }} -->
                  <el-cascader
                    v-model="areaModel"
                    :options="areaOptions"
                    placeholder="请选择省市区"
                    filterable
                    class="w100"></el-cascader>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="坐标" prop="coordinate">
                  <el-input v-model="form.coordinate" placeholder="请输入坐标"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="街道" prop="street">
                  <el-input v-model="form.street" placeholder="请输入街道"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="社区" prop="community">
                  <el-input v-model="form.community" placeholder="请输入社区"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="小区" prop="endCommunity">
                  <el-input v-model="form.endCommunity" placeholder="请输入小区"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="详细地址" prop="detailAddress">
                  <el-input v-model="form.detailAddress" placeholder="请输入详细地址"/>
                </el-form-item>
              </el-col>
            </el-row>
          </el-tab-pane>
          <el-tab-pane label="网关设备">
            <!-- <el-divider content-position="center">网关设备信息</el-divider> -->
            <el-row :gutter="10" class="mb8">
              <el-col :span="1.5">
                <el-button icon="el-icon-plus" size="mini" type="primary" @click="handleAddBsGatewayDevice">添加</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button icon="el-icon-delete" size="mini" type="danger" @click="handleDeleteBsGatewayDevice">删除
                </el-button>
              </el-col>
            </el-row>
            <el-table ref="bsGatewayDevice" :data="deviceList"
                      :row-class-name="rowBsGatewayDeviceIndex" @selection-change="handleBsGatewayDeviceSelectionChange">
              <el-table-column align="center" type="selection" width="50"/>
              <el-table-column align="center" label="序号" prop="index" width="50"/>
              <el-table-column label="设备编号" prop="code" width="150">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.code" placeholder="请输入设备编号"/>
                </template>
              </el-table-column>
              <el-table-column label="子网关编码" prop="subGatewayCode" width="150">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.subGatewayCode" placeholder="请输入子网关编码"/>
                </template>
              </el-table-column>
              <el-table-column label="设备名称" prop="name" min-width="150">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.name" placeholder="请输入设备名称"/>
                </template>
              </el-table-column>
              <el-table-column label="485编号" prop="cmdCode" width="150">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.cmdCode" placeholder="请输入485编号"/>
                </template>
              </el-table-column>
              <el-table-column label="设备硬件" prop="hardwareId" width="260">
                <template slot-scope="scope">
                  <ChoiceHardware v-model="scope.row.hardwareId"/>
                </template>
              </el-table-column>
              <el-table-column label="设备型号" prop="model" width="150">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.model" placeholder="请输入设备型号"/>
                </template>
              </el-table-column>
              <el-table-column label="测试" prop="isTest" width="80" align="center">
                <template slot-scope="scope">
                  <el-switch
                    v-model="scope.row.isTest"
                    active-value="1"
                    inactive-value="0"
                  />
                </template>
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane label="物联卡套餐">
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="CCID" prop="ccid">
                  <el-input v-model="form.ccid" placeholder="请输入CCID"/>
                </el-form-item>
              </el-col>
              <!-- <el-col :span="12">
                <el-form-item label="信号强度" prop="signStrength">
                  <el-input v-model="form.signStrength" placeholder="请输入信号强度"/>
                </el-form-item>
              </el-col> -->
              <el-col :span="12">
                <el-form-item label="物联网卡号" prop="cardNumber">
                  <el-input v-model="form.cardNumber" placeholder="请输入物联网卡号"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="物联网卡套餐" prop="combo">
                  <el-input v-model="form.combo" placeholder="请输入物联网卡套餐"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="已用流量" prop="usedTraffic">
                  <el-input v-model="form.usedTraffic" placeholder="请输入已用流量" :disabled="true" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="物联网卡开卡时间" prop="cardOpenDate">
                  <el-date-picker v-model="form.cardOpenDate"
                                  clearable
                                  placeholder="请选择物联网卡开卡时间"
                                  type="date"
                                  :disabled="true"
                                  value-format="yyyy-MM-dd">
                  </el-date-picker>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="物联网卡到期时间" prop="cardExpireDate">
                  <el-date-picker v-model="form.cardExpireDate"
                                  clearable
                                  placeholder="请选择物联网卡到期时间"
                                  type="date"
                                  :disabled="true"
                                  value-format="yyyy-MM-dd">
                  </el-date-picker>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="物联网卡状态" prop="cardStatus">
                  <el-input v-model="form.cardStatus" placeholder="请输入物联网卡状态"/>
                </el-form-item>
              </el-col>
            </el-row>
          </el-tab-pane>
          <el-tab-pane label="指令测试">
            <!-- BT网关提示信息 -->
            <el-alert
              v-if="isBtGateway"
              title="大网关指令测试说明"
              type="info"
              description="大网关(BT开头)需要选择子网关编码后才能发送指令, 系统会自动组合为: {子网关编码}|{指令}"
              :closable="false"
              show-icon
              class="m-b">
            </el-alert>

            <!-- 子网关编码选择器(仅BT网关显示) -->
            <el-form-item v-if="isBtGateway" label="子网关编码" prop="selectedSubGatewayCode">
              <el-select
                v-model="selectedSubGatewayCode"
                placeholder="请选择子网关编码"
                filterable
                clearable>
                <el-option
                  v-for="code in subGatewayCodesFromDevices"
                  :key="code"
                  :label="code"
                  :value="code">
                </el-option>
              </el-select>
              <span v-if="subGatewayCodesFromDevices.length === 0" style="color: #909399; font-size: 12px; margin-left: 10px;">
                该网关下暂无设备配置子网关编码
              </span>
            </el-form-item>

            <el-form-item label="发送内容" prop="testCommand">
              <el-input v-model="testCommand" placeholder="请输入指令内容"/>
            </el-form-item>
            <el-form-item label="">
              <el-button type="primary" @click="sendCommand">发送指令</el-button>
            </el-form-item>
            <el-form-item label="回复内容" prop="test">
              <el-input v-model="returnCommand" type="textarea" readonly />
            </el-form-item>
          </el-tab-pane>
        </el-tabs>

      </el-form>
      <div class="dialog-footer m-t p-r" v-if="isEdit">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel" class="m-r">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {addGateway, delGateway, getGateway, listGateway, updateGateway} from "@/api/business/gateway";
import { ChoiceDevice } from "@/components/DeviceManage";
import { ChoiceCustomer } from "@/components/CustomerManage";
import { ChoiceAgent } from "@/components/AgentManage";
import { ChoiceHardware } from "@/components/HardwareManage";
import { pcaTextArr } from "element-china-area-data";
import { sendCommand } from '@/api/device/alert'

export default {
  name: "Gateway",
  components: {
    ChoiceDevice,
    ChoiceCustomer,
    ChoiceAgent,
    ChoiceHardware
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
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      isEdit: true,

      testCommand: '',
      returnCommand: '',
      selectedSubGatewayCode: '', // 选中的子网关编码

      areaModel: [],
      areaOptions: pcaTextArr,

      // 表单参数
      form: {},
      deviceList: [],
      // 表单校验
      rules: {}
    };
  },
  computed: {
    // 判断是否为BT网关
    isBtGateway() {
      return this.form.code && this.form.code.startsWith('BT');
    },
    // 从设备列表中提取子网关编码(去重,去空)
    subGatewayCodesFromDevices() {
      if (!this.deviceList || this.deviceList.length === 0) {
        return [];
      }
      // 提取子网关编码,过滤空值,去重,排序
      const codes = this.deviceList
        .map(device => device.subGatewayCode)
        .filter(code => code && code.trim() !== '')
        .filter((code, index, self) => self.indexOf(code) === index) // 去重
        .sort();
      return codes;
    }
  },
  created() {
    this.getList();
  },
  methods: {
    sendCommand () {
      // 校验指令内容
      if (!this.testCommand) {
        this.$modal.msgWarning("请输入指令内容");
        return;
      }

      // 如果是BT网关,校验子网关编码
      if (this.isBtGateway && !this.selectedSubGatewayCode) {
        this.$modal.msgWarning("请选择子网关编码");
        return;
      }

      // 组合指令: BT网关需要添加子网关编码前缀
      let finalCommand = this.testCommand;
      if (this.isBtGateway && this.selectedSubGatewayCode) {
        finalCommand = `${this.selectedSubGatewayCode}|${this.testCommand}`;
      }

      // 发送指令
      sendCommand(this.form.code, finalCommand).then(response => {
        this.$modal.msgSuccess("发送成功");
        this.returnCommand = response.msg;
      })
    },
    /** 查询网关管理列表 */
    getList() {
      this.$emit("getList");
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
        projectId: null,
        projectName: null,
        isTest: null,
        readInterval: null,
        description: null,
        gatewayImg: null,
        backgroundImg: null,
        areaData: null,
        coordinate: null,
        street: null,
        community: null,
        endCommunity: null,
        detailAddress: null,
        ccid: null,
        gatewayStatus: null,
        signStrength: null,
        cardNumber: null,
        combo: null,
        usedTraffic: null,
        cardOpenDate: null,
        cardExpireDate: null,
        cardStatus: null,
        delFlag: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      };
      this.deviceList = [];
      this.areaModel = [];
      // 重置指令测试相关数据
      this.testCommand = '';
      this.returnCommand = '';
      this.selectedSubGatewayCode = '';
      this.resetForm("form");
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加网关管理";
    },
    /** 修改按钮操作 */
    handleUpdate(id) {
      this.reset();
      getGateway(id).then(response => {
        this.form = response.data;
        this.deviceList = response.data.deviceList;
        if (this.form.areaData) {
          this.areaModel = this.form.areaData.split('/');
        }
        // console.log(this.areaModel);
        this.open = true;
        this.title = "修改网关管理";
      });
    },
    handleShow(id) {
      this.isEdit = false
      this.reset();
      getGateway(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "设备管理信息";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.form.deviceList = this.deviceList;
          this.form.areaData = this.areaModel.join('/');
          if (this.form.id != null) {
            updateGateway(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addGateway(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    /** 网关设备序号 */
    rowBsGatewayDeviceIndex({row, rowIndex}) {
      row.index = rowIndex + 1;
    },
    /** 网关设备添加按钮操作 */
    handleAddBsGatewayDevice() {
      let obj = {};
      obj.cmdCode = "";
      obj.code = "";
      obj.name = "";
      obj.hardwareId = "";
      obj.hardwareName = "";
      obj.model = "";
      obj.modelName = "";
      obj.subnetCoed = "";
      obj.isTest = "";
      this.deviceList.push(obj);
    },
    /** 网关设备删除按钮操作 */
    handleDeleteBsGatewayDevice() {
      if (this.checkedBsGatewayDevice.length == 0) {
        this.$modal.msgError("请先选择要删除的网关设备数据");
      } else {
        const deviceList = this.deviceList;
        const checkedBsGatewayDevice = this.checkedBsGatewayDevice;
        this.deviceList = deviceList.filter(function (item) {
          return checkedBsGatewayDevice.indexOf(item.index) == -1
        });
      }
    },
    /** 复选框选中数据 */
    handleBsGatewayDeviceSelectionChange(selection) {
      this.checkedBsGatewayDevice = selection.map(item => item.index)
    }
  }
};
</script>
