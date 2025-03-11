<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="网关编号" prop="code">
                    <el-input
                        v-model="queryParams.code"
                        placeholder="请输入网关编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="网关名称" prop="name">
                    <el-input
                        v-model="queryParams.name"
                        placeholder="请输入网关名称"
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
                  <el-form-item label="是否测试" prop="isTest">
                    <el-input
                        v-model="queryParams.isTest"
                        placeholder="请输入是否测试"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="读取间隔(s)" prop="readInterval">
                    <el-input
                        v-model="queryParams.readInterval"
                        placeholder="请输入读取间隔(s)"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="网关描述" prop="description">
                    <el-input
                        v-model="queryParams.description"
                        placeholder="请输入网关描述"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="省市区" prop="areaData">
                    <el-input
                        v-model="queryParams.areaData"
                        placeholder="请输入省市区"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="坐标" prop="coordinate">
                    <el-input
                        v-model="queryParams.coordinate"
                        placeholder="请输入坐标"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="街道" prop="street">
                    <el-input
                        v-model="queryParams.street"
                        placeholder="请输入街道"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="社区" prop="community">
                    <el-input
                        v-model="queryParams.community"
                        placeholder="请输入社区"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="小区" prop="endCommunity">
                    <el-input
                        v-model="queryParams.endCommunity"
                        placeholder="请输入小区"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="详细地址" prop="detailAddress">
                    <el-input
                        v-model="queryParams.detailAddress"
                        placeholder="请输入详细地址"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="CCID" prop="ccid">
                    <el-input
                        v-model="queryParams.ccid"
                        placeholder="请输入CCID"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="信号强度" prop="signStrength">
                    <el-input
                        v-model="queryParams.signStrength"
                        placeholder="请输入信号强度"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="物联网卡号" prop="cardNumber">
                    <el-input
                        v-model="queryParams.cardNumber"
                        placeholder="请输入物联网卡号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="物联网卡套餐" prop="combo">
                    <el-input
                        v-model="queryParams.combo"
                        placeholder="请输入物联网卡套餐"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="已用流量" prop="usedTraffic">
                    <el-input
                        v-model="queryParams.usedTraffic"
                        placeholder="请输入已用流量"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="物联网卡开卡时间">
                    <el-date-picker
                        v-model="dateRangeCardOpenDate"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="物联网卡到期时间">
                    <el-date-picker
                        v-model="dateRangeCardExpireDate"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="物联网卡状态" prop="cardStatus">
                    <el-input
                        v-model="queryParams.cardStatus"
                        placeholder="请输入物联网卡状态"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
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
            v-hasPermi="['business:gateway:add']"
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
            v-hasPermi="['business:gateway:edit']"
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
            v-hasPermi="['business:gateway:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['business:gateway:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="gatewayList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="网关编号" align="center" prop="code" />
              <el-table-column label="网关名称" align="center" prop="name" />
              <el-table-column label="客户编号" align="center" prop="customerId" />
              <el-table-column label="客户名称" align="center" prop="customerName" />
              <el-table-column label="代理商编号" align="center" prop="agentId" />
              <el-table-column label="代理商名称" align="center" prop="agentName" />
              <el-table-column label="项目编号" align="center" prop="projectId" />
              <el-table-column label="项目名称" align="center" prop="projectName" />
              <el-table-column label="是否测试" align="center" prop="isTest" />
              <el-table-column label="读取间隔(s)" align="center" prop="readInterval" />
              <el-table-column label="网关描述" align="center" prop="description" />
              <el-table-column label="网关图片" align="center" prop="gatewayImg" width="100">
                <template slot-scope="scope">
                  <image-preview :src="scope.row.gatewayImg" :width="50" :height="50"/>
                </template>
              </el-table-column>
              <el-table-column label="省市区" align="center" prop="areaData" />
              <el-table-column label="坐标" align="center" prop="coordinate" />
              <el-table-column label="街道" align="center" prop="street" />
              <el-table-column label="社区" align="center" prop="community" />
              <el-table-column label="小区" align="center" prop="endCommunity" />
              <el-table-column label="详细地址" align="center" prop="detailAddress" />
              <el-table-column label="CCID" align="center" prop="ccid" />
              <el-table-column label="信号强度" align="center" prop="signStrength" />
              <el-table-column label="物联网卡号" align="center" prop="cardNumber" />
              <el-table-column label="物联网卡套餐" align="center" prop="combo" />
              <el-table-column label="已用流量" align="center" prop="usedTraffic" />
              <el-table-column label="物联网卡开卡时间" align="center" prop="cardOpenDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.cardOpenDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="物联网卡到期时间" align="center" prop="cardExpireDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.cardExpireDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="物联网卡状态" align="center" prop="cardStatus" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['business:gateway:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['business:gateway:remove']"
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

    <!-- 添加或修改网关管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="网关编号" prop="code">
                              <el-input v-model="form.code" placeholder="请输入网关编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="网关名称" prop="name">
                              <el-input v-model="form.name" placeholder="请输入网关名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="客户编号" prop="customerId">
                              <el-input v-model="form.customerId" placeholder="请输入客户编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="客户名称" prop="customerName">
                              <el-input v-model="form.customerName" placeholder="请输入客户名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="代理商编号" prop="agentId">
                              <el-input v-model="form.agentId" placeholder="请输入代理商编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="代理商名称" prop="agentName">
                              <el-input v-model="form.agentName" placeholder="请输入代理商名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="项目编号" prop="projectId">
                              <el-input v-model="form.projectId" placeholder="请输入项目编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="项目名称" prop="projectName">
                              <el-input v-model="form.projectName" placeholder="请输入项目名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="是否测试" prop="isTest">
                              <el-input v-model="form.isTest" placeholder="请输入是否测试" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="读取间隔(s)" prop="readInterval">
                              <el-input v-model="form.readInterval" placeholder="请输入读取间隔(s)" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="网关描述" prop="description">
                              <el-input v-model="form.description" placeholder="请输入网关描述" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="网关图片" prop="gatewayImg">
                              <image-upload v-model="form.gatewayImg"/>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="省市区" prop="areaData">
                              <el-input v-model="form.areaData" placeholder="请输入省市区" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="坐标" prop="coordinate">
                              <el-input v-model="form.coordinate" placeholder="请输入坐标" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="街道" prop="street">
                              <el-input v-model="form.street" placeholder="请输入街道" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="社区" prop="community">
                              <el-input v-model="form.community" placeholder="请输入社区" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="小区" prop="endCommunity">
                              <el-input v-model="form.endCommunity" placeholder="请输入小区" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="详细地址" prop="detailAddress">
                              <el-input v-model="form.detailAddress" placeholder="请输入详细地址" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="CCID" prop="ccid">
                              <el-input v-model="form.ccid" placeholder="请输入CCID" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="信号强度" prop="signStrength">
                              <el-input v-model="form.signStrength" placeholder="请输入信号强度" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="物联网卡号" prop="cardNumber">
                              <el-input v-model="form.cardNumber" placeholder="请输入物联网卡号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="物联网卡套餐" prop="combo">
                              <el-input v-model="form.combo" placeholder="请输入物联网卡套餐" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="已用流量" prop="usedTraffic">
                              <el-input v-model="form.usedTraffic" placeholder="请输入已用流量" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="物联网卡开卡时间" prop="cardOpenDate">
                              <el-date-picker clearable
                                              v-model="form.cardOpenDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择物联网卡开卡时间">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="物联网卡到期时间" prop="cardExpireDate">
                              <el-date-picker clearable
                                              v-model="form.cardExpireDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择物联网卡到期时间">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="物联网卡状态" prop="cardStatus">
                              <el-input v-model="form.cardStatus" placeholder="请输入物联网卡状态" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="删除标志" prop="delFlag">
                              <el-input v-model="form.delFlag" placeholder="请输入删除标志" />
                            </el-form-item>
                          </el-col>
        </el-row>
            <el-divider content-position="center">网关设备信息</el-divider>
            <el-row :gutter="10" class="mb8">
              <el-col :span="1.5">
                <el-button type="primary" icon="el-icon-plus" size="mini" @click="handleAddBsGatewayDevice">添加</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" icon="el-icon-delete" size="mini" @click="handleDeleteBsGatewayDevice">删除</el-button>
              </el-col>
            </el-row>
            <el-table :data="bsGatewayDeviceList" :row-class-name="rowBsGatewayDeviceIndex" @selection-change="handleBsGatewayDeviceSelectionChange" ref="bsGatewayDevice">
              <el-table-column type="selection" width="50" align="center" />
              <el-table-column label="序号" align="center" prop="index" width="50"/>
                      <el-table-column label="子网关编号" prop="subnetCoed" width="150">
                        <template slot-scope="scope">
                          <el-input v-model="scope.row.subnetCoed" placeholder="请输入子网关编号" />
                        </template>
                      </el-table-column>
                      <el-table-column label="设备编号" prop="code" width="150">
                        <template slot-scope="scope">
                          <el-input v-model="scope.row.code" placeholder="请输入设备编号" />
                        </template>
                      </el-table-column>
                      <el-table-column label="设备名称" prop="name" width="150">
                        <template slot-scope="scope">
                          <el-input v-model="scope.row.name" placeholder="请输入设备名称" />
                        </template>
                      </el-table-column>
                      <el-table-column label="硬件编号" prop="hardwareId" width="150">
                        <template slot-scope="scope">
                          <el-input v-model="scope.row.hardwareId" placeholder="请输入硬件编号" />
                        </template>
                      </el-table-column>
                      <el-table-column label="硬件名称" prop="hardwareName" width="150">
                        <template slot-scope="scope">
                          <el-input v-model="scope.row.hardwareName" placeholder="请输入硬件名称" />
                        </template>
                      </el-table-column>
                      <el-table-column label="型号编号" prop="modelId" width="150">
                        <template slot-scope="scope">
                          <el-input v-model="scope.row.modelId" placeholder="请输入型号编号" />
                        </template>
                      </el-table-column>
                      <el-table-column label="型号名称" prop="modelName" width="150">
                        <template slot-scope="scope">
                          <el-input v-model="scope.row.modelName" placeholder="请输入型号名称" />
                        </template>
                      </el-table-column>
                      <el-table-column label="是否测试" prop="isTest" width="150">
                        <template slot-scope="scope">
                          <el-input v-model="scope.row.isTest" placeholder="请输入是否测试" />
                        </template>
                      </el-table-column>
            </el-table>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
  import { listGateway, getGateway, delGateway, addGateway, updateGateway } from "@/api/business/gateway";

  export default {
    name: "Gateway",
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
        bsGatewayDeviceList: [],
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
        rules: {
                        code: [
                    { required: true, message: "网关编号不能为空", trigger: "blur" }
                  ],
                        name: [
                    { required: true, message: "网关名称不能为空", trigger: "blur" }
                  ],
                        customerId: [
                    { required: true, message: "客户编号不能为空", trigger: "blur" }
                  ],
                        customerName: [
                    { required: true, message: "客户名称不能为空", trigger: "blur" }
                  ],
                        agentId: [
                    { required: true, message: "代理商编号不能为空", trigger: "blur" }
                  ],
                        agentName: [
                    { required: true, message: "代理商名称不能为空", trigger: "blur" }
                  ],
                        projectId: [
                    { required: true, message: "项目编号不能为空", trigger: "blur" }
                  ],
                        projectName: [
                    { required: true, message: "项目名称不能为空", trigger: "blur" }
                  ],
                        readInterval: [
                    { required: true, message: "读取间隔(s)不能为空", trigger: "blur" }
                  ],
                        description: [
                    { required: true, message: "网关描述不能为空", trigger: "blur" }
                  ],
                        gatewayImg: [
                    { required: true, message: "网关图片不能为空", trigger: "blur" }
                  ],
                        areaData: [
                    { required: true, message: "省市区不能为空", trigger: "blur" }
                  ],
                        coordinate: [
                    { required: true, message: "坐标不能为空", trigger: "blur" }
                  ],
                        street: [
                    { required: true, message: "街道不能为空", trigger: "blur" }
                  ],
                        community: [
                    { required: true, message: "社区不能为空", trigger: "blur" }
                  ],
                        endCommunity: [
                    { required: true, message: "小区不能为空", trigger: "blur" }
                  ],
                        detailAddress: [
                    { required: true, message: "详细地址不能为空", trigger: "blur" }
                  ],
                        ccid: [
                    { required: true, message: "CCID不能为空", trigger: "blur" }
                  ],
                        cardNumber: [
                    { required: true, message: "物联网卡号不能为空", trigger: "blur" }
                  ],
                        combo: [
                    { required: true, message: "物联网卡套餐不能为空", trigger: "blur" }
                  ],
                        usedTraffic: [
                    { required: true, message: "已用流量不能为空", trigger: "blur" }
                  ],
                        cardOpenDate: [
                    { required: true, message: "物联网卡开卡时间不能为空", trigger: "blur" }
                  ],
                        cardExpireDate: [
                    { required: true, message: "物联网卡到期时间不能为空", trigger: "blur" }
                  ],
                        cardStatus: [
                    { required: true, message: "物联网卡状态不能为空", trigger: "blur" }
                  ],
        }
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
            this.bsGatewayDeviceList = [];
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
        this.title = "添加网关管理";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getGateway(id).then(response => {
          this.form = response.data;
          this.bsGatewayDeviceList = response.data.bsGatewayDeviceList;
          this.open = true;
          this.title = "修改网关管理";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            this.form.bsGatewayDeviceList = this.bsGatewayDeviceList;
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
        this.$modal.confirm('是否确认删除网关管理编号为"' + ids + '"的数据项？').then(function() {
          return delGateway(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 网关设备序号 */
  rowBsGatewayDeviceIndex({ row, rowIndex }) {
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
    obj.isTest = "";
    this.bsGatewayDeviceList.push(obj);
  },
  /** 网关设备删除按钮操作 */
  handleDeleteBsGatewayDevice() {
    if (this.checkedBsGatewayDevice.length == 0) {
      this.$modal.msgError("请先选择要删除的网关设备数据");
    } else {
      const bsGatewayDeviceList = this.bsGatewayDeviceList;
      const checkedBsGatewayDevice = this.checkedBsGatewayDevice;
      this.bsGatewayDeviceList = bsGatewayDeviceList.filter(function(item) {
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
