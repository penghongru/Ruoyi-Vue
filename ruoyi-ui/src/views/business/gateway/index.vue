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
      <el-form-item label="客户编号" prop="customerId">
        <el-input
          v-model="queryParams.customerId"
          clearable
          placeholder="请输入客户编号"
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
      <el-form-item label="网关状态" prop="gatewayStatus">
        <el-select
          v-model="queryParams.gatewayStatus"
          clearable
          placeholder="请选择网关状态"
          style="width: 100%"
        >
          <el-option label="运行" value="运行" />
          <el-option label="离线" value="离线" />
          <el-option label="空闲" value="空闲" />
          <el-option label="故障" value="故障" />
        </el-select>
      </el-form-item>
      <!-- <el-form-item label="客户名称" prop="customerName">
        <el-input
          v-model="queryParams.customerName"
          clearable
          placeholder="请输入客户名称"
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
          :disabled="multiple"
          @click="handleExport"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="gatewayList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column align="center" type="selection" width="55" />
      <el-table-column align="center" label="编号" prop="id" width="260" />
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
      <el-table-column align="center" label="CCID" prop="ccid"/>-->
 <el-table-column align="center" label="网关状态" prop="gatewayStatus">
        <template slot-scope="scope">
          <el-tag :type="getStatusType(scope.row.gatewayStatus)" size="small">
            {{ scope.row.gatewayStatus }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column align="center" label="信号强度" prop="signStrength"/>
<!--      <el-table-column align="center" label="物联网卡号" prop="cardNumber"/>-->
<!--      <el-table-column align="center" label="物联网卡套餐" prop="combo"/>-->
<!--      <el-table-column align="center" label="已用流量" prop="usedTraffic"/> -->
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
      <el-table-column align="center" label="签到时间" prop="signDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.signDate, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="心跳时间" prop="heartbeatDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.heartbeatDate, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="读取时间" prop="readDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.readDate, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="添加时间" prop="createTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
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

    <Edit ref="edit" @getList="getList" />
  </div>
</template>

<script>
import {addGateway, delGateway, getGateway, listGateway, updateGateway} from "@/api/business/gateway";
import Edit from "./components/edit";

export default {
  name: "Gateway",
  components: {
    Edit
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
      this.$refs.edit.handleAdd()
      // this.reset();
      // this.open = true;
      // this.title = "添加设备管理";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      // this.reset();
      const id = row.id || this.ids
      this.$refs.edit.handleUpdate(id)
      // getDevice(id).then(response => {
      //   this.form = response.data;
      //   this.open = true;
      //   this.title = "修改设备管理";
      // });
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
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/gateway/export', {
        ...this.queryParams
      }, `gateway_${new Date().getTime()}.xlsx`)
    },
    /** 获取网关状态对应的标签类型 */
    getStatusType(status) {
      const statusMap = {
        '运行': 'success',
        '离线': 'info',
        '空闲': 'warning',
        '故障': 'danger'
      };
      return statusMap[status] || '';
    }
  }
};
</script>
