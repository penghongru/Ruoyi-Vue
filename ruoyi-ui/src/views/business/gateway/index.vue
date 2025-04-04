<template>
  <div class="app-container">
    <el-form class="search-box" v-show="showSearch" ref="queryForm" :inline="true" :model="queryParams" label-width="68px" size="small">
      <el-form-item label="网关编号" prop="code">
        <el-input
          v-model="queryParams.code"
          clearable
          placeholder="请输入网关编号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="网关名称" prop="name">
        <el-input
          v-model="queryParams.name"
          clearable
          placeholder="请输入网关名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <!-- <el-form-item label="客户编号" prop="customerId">
        <el-input
          v-model="queryParams.customerId"
          clearable
          placeholder="请输入客户编号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="客户名称" prop="customerName">
        <el-input
          v-model="queryParams.customerName"
          clearable
          placeholder="请输入客户名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="代理商编号" prop="agentId">
        <el-input
          v-model="queryParams.agentId"
          clearable
          placeholder="请输入代理商编号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="代理商名称" prop="agentName">
        <el-input
          v-model="queryParams.agentName"
          clearable
          placeholder="请输入代理商名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="项目编号" prop="projectId">
        <el-input
          v-model="queryParams.projectId"
          clearable
          placeholder="请输入项目编号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="项目名称" prop="projectName">
        <el-input
          v-model="queryParams.projectName"
          clearable
          placeholder="请输入项目名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="是否测试" prop="isTest">
        <el-input
          v-model="queryParams.isTest"
          clearable
          placeholder="请输入是否测试"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="读取间隔(s)" prop="readInterval">
        <el-input
          v-model="queryParams.readInterval"
          clearable
          placeholder="请输入读取间隔(s)"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="网关描述" prop="description">
        <el-input
          v-model="queryParams.description"
          clearable
          placeholder="请输入网关描述"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="省市区" prop="areaData">
        <el-input
          v-model="queryParams.areaData"
          clearable
          placeholder="请输入省市区"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="坐标" prop="coordinate">
        <el-input
          v-model="queryParams.coordinate"
          clearable
          placeholder="请输入坐标"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="街道" prop="street">
        <el-input
          v-model="queryParams.street"
          clearable
          placeholder="请输入街道"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="社区" prop="community">
        <el-input
          v-model="queryParams.community"
          clearable
          placeholder="请输入社区"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="小区" prop="endCommunity">
        <el-input
          v-model="queryParams.endCommunity"
          clearable
          placeholder="请输入小区"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="详细地址" prop="detailAddress">
        <el-input
          v-model="queryParams.detailAddress"
          clearable
          placeholder="请输入详细地址"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="CCID" prop="ccid">
        <el-input
          v-model="queryParams.ccid"
          clearable
          placeholder="请输入CCID"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="信号强度" prop="signStrength">
        <el-input
          v-model="queryParams.signStrength"
          clearable
          placeholder="请输入信号强度"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="物联网卡号" prop="cardNumber">
        <el-input
          v-model="queryParams.cardNumber"
          clearable
          placeholder="请输入物联网卡号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="物联网卡套餐" prop="combo">
        <el-input
          v-model="queryParams.combo"
          clearable
          placeholder="请输入物联网卡套餐"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="已用流量" prop="usedTraffic">
        <el-input
          v-model="queryParams.usedTraffic"
          clearable
          placeholder="请输入已用流量"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="物联网卡开卡时间">
        <el-date-picker
          v-model="dateRangeCardOpenDate"
          end-placeholder="结束日期"
          range-separator="-"
          start-placeholder="开始日期"
          style="width: 240px"
          type="daterange"
          value-format="yyyy-MM-dd"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="物联网卡到期时间">
        <el-date-picker
          v-model="dateRangeCardExpireDate"
          end-placeholder="结束日期"
          range-separator="-"
          start-placeholder="开始日期"
          style="width: 240px"
          type="daterange"
          value-format="yyyy-MM-dd"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="物联网卡状态" prop="cardStatus">
        <el-input
          v-model="queryParams.cardStatus"
          clearable
          placeholder="请输入物联网卡状态"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item> -->
      <el-form-item>
        <el-button icon="el-icon-search" size="mini" type="primary" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:gateway:add']"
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
          v-hasPermi="['business:gateway:edit']"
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
          v-hasPermi="['business:gateway:remove']"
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
          v-hasPermi="['business:gateway:export']"
          icon="el-icon-download"
          plain
          size="mini"
          type="warning"
          @click="handleExport"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="gatewayList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column align="center" type="selection" width="55" />
      <el-table-column align="center" label="编号" prop="id" width="70" />
      <el-table-column align="center" label="网关编号" prop="code"/>
      <el-table-column align="center" label="网关名称" prop="name"/>
      <!-- <el-table-column align="center" label="客户编号" prop="customerId"/>
      <el-table-column align="center" label="客户名称" prop="customerName"/>
      <el-table-column align="center" label="代理商编号" prop="agentId"/>
      <el-table-column align="center" label="代理商名称" prop="agentName"/>
      <el-table-column align="center" label="项目编号" prop="projectId"/>
      <el-table-column align="center" label="项目名称" prop="projectName"/>
      <el-table-column align="center" label="是否测试" prop="isTest"/>
      <el-table-column align="center" label="读取间隔(s)" prop="readInterval"/>
      <el-table-column align="center" label="网关描述" prop="description"/>
      <el-table-column align="center" label="网关图片" prop="gatewayImg" width="100">
        <template slot-scope="scope">
          <image-preview :height="50" :src="scope.row.gatewayImg" :width="50"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="省市区" prop="areaData"/>
      <el-table-column align="center" label="坐标" prop="coordinate"/>
      <el-table-column align="center" label="街道" prop="street"/>
      <el-table-column align="center" label="社区" prop="community"/>
      <el-table-column align="center" label="小区" prop="endCommunity"/>
      <el-table-column align="center" label="详细地址" prop="detailAddress"/>
      <el-table-column align="center" label="CCID" prop="ccid"/>
      <el-table-column align="center" label="网关状态" prop="gatewayStatus"/> -->
      <el-table-column align="center" label="信号强度" prop="signStrength"/>
      <el-table-column align="center" label="物联网卡号" prop="cardNumber"/>
      <!-- <el-table-column align="center" label="物联网卡套餐" prop="combo"/>
      <el-table-column align="center" label="已用流量" prop="usedTraffic"/> -->
      <el-table-column align="center" label="物联网卡开卡时间" prop="cardOpenDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.cardOpenDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="物联网卡到期时间" prop="cardExpireDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.cardExpireDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <!-- <el-table-column align="center" label="物联网卡状态" prop="cardStatus"/> -->
      <el-table-column align="center" class-name="small-padding fixed-width" label="操作" width="95">
        <template slot-scope="scope">
          <div>
            <el-button
              v-hasPermi="['business:gateway:edit']"
              icon="el-icon-edit"
              size="mini"
              type="text"
              @click="handleUpdate(scope.row)"
            >修改网关
            </el-button>
          </div>
          <div>
            <el-button
              v-hasPermi="['business:gateway:remove']"
              icon="el-icon-delete"
              size="mini"
              type="text"
              @click="handleDelete(scope.row)"
            >删除网关
            </el-button>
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
                  <el-input v-model="form.customerId" placeholder="请输入客户编号"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="代理商" prop="agentId">
                  <el-input v-model="form.agentId" placeholder="请输入代理商编号"/>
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
            <el-divider content-position="center">地址信息</el-divider>
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="省市区" prop="areaData">
                  <el-input v-model="form.areaData" placeholder="请输入省市区"/>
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
            <el-divider content-position="center">网关设备信息</el-divider>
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
              <el-table-column label="子网关编号" prop="subnetCoed" width="150">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.subnetCoed" placeholder="请输入子网关编号"/>
                </template>
              </el-table-column>
              <el-table-column label="设备编号" prop="code" width="150">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.code" placeholder="请输入设备编号"/>
                </template>
              </el-table-column>
              <el-table-column label="设备名称" prop="name" width="150">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.name" placeholder="请输入设备名称"/>
                </template>
              </el-table-column>
              <el-table-column label="硬件编号" prop="hardwareId" width="260">
                <template slot-scope="scope">
                  <ChoiceHardware v-model="scope.row.hardwareId"/>
                </template>
              </el-table-column>
              <!-- <el-table-column label="硬件名称" prop="hardwareName" width="150">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.hardwareName" placeholder="请输入硬件名称"/>
                </template>
              </el-table-column> -->
              <el-table-column label="型号编号" prop="modelId" width="150">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.modelId" placeholder="请输入型号编号"/>
                </template>
              </el-table-column>
              <el-table-column label="型号名称" prop="modelName" width="150">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.modelName" placeholder="请输入型号名称"/>
                </template>
              </el-table-column>
              <el-table-column label="485编号" prop="cmdCode" width="150">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.cmdCode" placeholder="请输入485编号"/>
                </template>
              </el-table-column>
              <el-table-column label="是否测试" prop="isTest" width="150">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.isTest" placeholder="请输入是否测试"/>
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
          </el-tab-pane>
        </el-tabs>

      </el-form>
      <div class="dialog-footer m-t p-r">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel" class="m-r">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {addGateway, delGateway, getGateway, listGateway, updateGateway} from "@/api/business/gateway";
import { ChoiceDevice } from "@/components/DeviceManage";
import { ChoiceHardware } from "@/components/HardwareManage";

export default {
  name: "Gateway",
  components: {
    ChoiceDevice,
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
      selection: [],
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 子表选中数据
      checkedBsGatewayDevice: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 网关管理表格数据
      gatewayList: [],
      // 网关设备表格数据
      deviceList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 更新时间时间范围
      dateRangeCardOpenDate: [],
      // 更新时间时间范围
      dateRangeCardExpireDate: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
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
    /** 查询网关管理列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.dateRangeCardOpenDate && '' != this.dateRangeCardOpenDate) {
        this.queryParams.params["beginCardOpenDate"] = this.dateRangeCardOpenDate[0];
        this.queryParams.params["endCardOpenDate"] = this.dateRangeCardOpenDate[1];
      }
      if (null != this.dateRangeCardExpireDate && '' != this.dateRangeCardExpireDate) {
        this.queryParams.params["beginCardExpireDate"] = this.dateRangeCardExpireDate[0];
        this.queryParams.params["endCardExpireDate"] = this.dateRangeCardExpireDate[1];
      }
      listGateway(this.queryParams).then(response => {
        this.gatewayList = response.rows;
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
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.dateRangeCardOpenDate = [];
      this.dateRangeCardExpireDate = [];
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
      this.title = "添加网关管理";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getGateway(id).then(response => {
        this.form = response.data;
        this.deviceList = response.data.deviceList;
        this.open = true;
        this.title = "修改网关管理";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.form.deviceList = this.deviceList;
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
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除网关管理编号为"' + ids + '"的数据项？').then(function () {
        return delGateway(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 网关设备序号 */
    rowBsGatewayDeviceIndex({row, rowIndex}) {
      row.index = rowIndex + 1;
    },
    /** 网关设备添加按钮操作 */
    handleAddBsGatewayDevice() {
      let obj = {};
      obj.subnetCoed = "";
      obj.code = "";
      obj.name = "";
      obj.hardwareId = "";
      obj.hardwareName = "";
      obj.modelId = "";
      obj.modelName = "";
      obj.cmdCode = "";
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
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/gateway/export', {
        ...this.queryParams
      }, `gateway_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
