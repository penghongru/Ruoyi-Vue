<template>
  <div class="app-container">
    <el-form class="search-box" v-show="showSearch" ref="queryForm" :inline="true" :model="queryParams" label-width="68px" size="small">
      <el-form-item label="设备编号" prop="code">
        <el-input
          v-model="queryParams.code"
          clearable
          placeholder="请输入设备编号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="设备名称" prop="name">
        <el-input
          v-model="queryParams.name"
          clearable
          placeholder="请输入设备名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <!-- <el-form-item label="显示名称" prop="displayName">
        <el-input
          v-model="queryParams.displayName"
          clearable
          placeholder="请输入显示名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="铭牌型号" prop="nameplate">
        <el-input
          v-model="queryParams.nameplate"
          clearable
          placeholder="请输入铭牌型号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="总公司名称" prop="rootCompanyName">
        <el-input
          v-model="queryParams.rootCompanyName"
          clearable
          placeholder="请输入总公司名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="设备型号" prop="model">
        <el-input
          v-model="queryParams.model"
          clearable
          placeholder="请输入设备型号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="硬件编号" prop="hardwareId">
        <el-input
          v-model="queryParams.hardwareId"
          clearable
          placeholder="请输入硬件编号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="硬件名称" prop="hardwareName">
        <el-input
          v-model="queryParams.hardwareName"
          clearable
          placeholder="请输入硬件名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="网关编号" prop="gatewayId">
        <el-input
          v-model="queryParams.gatewayId"
          clearable
          placeholder="请输入网关编号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="网关名称" prop="gatewayName">
        <el-input
          v-model="queryParams.gatewayName"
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
      <el-form-item label="客户名称" prop="customerName">
        <el-input
          v-model="queryParams.customerName"
          clearable
          placeholder="请输入客户名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="行业" prop="industry">
        <el-select v-model="queryParams.industry" clearable placeholder="请选择行业">
          <el-option
            v-for="dict in dict.type.beta_custoemr_industry"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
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
      <el-form-item label="负责人名称" prop="chargerName">
        <el-input
          v-model="queryParams.chargerName"
          clearable
          placeholder="请输入负责人名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="负责人电话" prop="chargerPhone">
        <el-input
          v-model="queryParams.chargerPhone"
          clearable
          placeholder="请输入负责人电话"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="设备描述" prop="description">
        <el-input
          v-model="queryParams.description"
          clearable
          placeholder="请输入设备描述"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="485编号" prop="cmdCode">
        <el-input
          v-model="queryParams.cmdCode"
          clearable
          placeholder="请输入485编号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="更换日期">
        <el-date-picker
          v-model="dateRangeReplaceDate"
          end-placeholder="结束日期"
          range-separator="-"
          start-placeholder="开始日期"
          style="width: 240px"
          type="daterange"
          value-format="yyyy-MM-dd"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="更换单位" prop="replaceCompany">
        <el-input
          v-model="queryParams.replaceCompany"
          clearable
          placeholder="请输入更换单位"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="更换人" prop="replacerName">
        <el-input
          v-model="queryParams.replacerName"
          clearable
          placeholder="请输入更换人"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="更换人电话" prop="replacerPhone">
        <el-input
          v-model="queryParams.replacerPhone"
          clearable
          placeholder="请输入更换人电话"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="额定流量" prop="rateFlow">
        <el-input
          v-model="queryParams.rateFlow"
          clearable
          placeholder="请输入额定流量"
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
      <el-form-item label="详细地址" prop="detailAddress">
        <el-input
          v-model="queryParams.detailAddress"
          clearable
          placeholder="请输入详细地址"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="销售员编号" prop="salesId">
        <el-input
          v-model="queryParams.salesId"
          clearable
          placeholder="请输入销售员编号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="销售员名称" prop="salesName">
        <el-input
          v-model="queryParams.salesName"
          clearable
          placeholder="请输入销售员名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="销售员电话" prop="salesPhone">
        <el-input
          v-model="queryParams.salesPhone"
          clearable
          placeholder="请输入销售员电话"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="销售订单编号" prop="salesOrderCode">
        <el-input
          v-model="queryParams.salesOrderCode"
          clearable
          placeholder="请输入销售订单编号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="销售类型" prop="salesType">
        <el-select v-model="queryParams.salesType" clearable placeholder="请选择销售类型">
          <el-option
            v-for="dict in dict.type.beta_device_sales_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="读取日期">
        <el-date-picker
          v-model="dateRangeReadDate"
          end-placeholder="结束日期"
          range-separator="-"
          start-placeholder="开始日期"
          style="width: 240px"
          type="daterange"
          value-format="yyyy-MM-dd"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="激活日期">
        <el-date-picker
          v-model="dateRangeActiveDate"
          end-placeholder="结束日期"
          range-separator="-"
          start-placeholder="开始日期"
          style="width: 240px"
          type="daterange"
          value-format="yyyy-MM-dd"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="销售日期">
        <el-date-picker
          v-model="dateRangeSalesDate"
          end-placeholder="结束日期"
          range-separator="-"
          start-placeholder="开始日期"
          style="width: 240px"
          type="daterange"
          value-format="yyyy-MM-dd"
        ></el-date-picker>
      </el-form-item> -->
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" clearable placeholder="请选择状态">
          <el-option
            v-for="dict in dict.type.beta_device_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <!-- <el-form-item label="是否测试" prop="isTest">
        <el-select v-model="queryParams.isTest" clearable placeholder="请选择是否测试">
          <el-option
            v-for="dict in dict.type.sys_int_yes_no"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="是否报警" prop="isAlarm">
        <el-select v-model="queryParams.isAlarm" clearable placeholder="请选择是否报警">
          <el-option
            v-for="dict in dict.type.sys_int_yes_no"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="是否保养中" prop="isMaintain">
        <el-select v-model="queryParams.isMaintain" clearable placeholder="请选择是否保养中">
          <el-option
            v-for="dict in dict.type.sys_int_yes_no"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="是否维修中" prop="isFix">
        <el-select v-model="queryParams.isFix" clearable placeholder="请选择是否维修中">
          <el-option
            v-for="dict in dict.type.sys_int_yes_no"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="是否显示压力露点" prop="isPressurePoint">
        <el-select v-model="queryParams.isPressurePoint" clearable placeholder="请选择是否显示压力露点">
          <el-option
            v-for="dict in dict.type.sys_int_yes_no"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="是否显示压差" prop="isPressureDiff">
        <el-select v-model="queryParams.isPressureDiff" clearable placeholder="请选择是否显示压差">
          <el-option
            v-for="dict in dict.type.sys_int_yes_no"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="是否显示再生气耗" prop="isGasRegenerate">
        <el-select v-model="queryParams.isGasRegenerate" clearable placeholder="请选择是否显示再生气耗">
          <el-option
            v-for="dict in dict.type.sys_int_yes_no"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="是否总电耗统计" prop="isTotalPowerCost">
        <el-select v-model="queryParams.isTotalPowerCost" clearable placeholder="请选择是否总电耗统计">
          <el-option
            v-for="dict in dict.type.sys_int_yes_no"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="是否总流量统计" prop="isTotalFlow">
        <el-select v-model="queryParams.isTotalFlow" clearable placeholder="请选择是否总流量统计">
          <el-option
            v-for="dict in dict.type.sys_int_yes_no"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="是否空压机电耗统计" prop="isAirPowerCost">
        <el-select v-model="queryParams.isAirPowerCost" clearable placeholder="请选择是否空压机电耗统计">
          <el-option
            v-for="dict in dict.type.sys_int_yes_no"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="是否干燥机电耗统计" prop="isDryerFlow">
        <el-select v-model="queryParams.isDryerFlow" clearable placeholder="请选择是否干燥机电耗统计">
          <el-option
            v-for="dict in dict.type.sys_int_yes_no"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item> -->
      <el-form-item>
        <el-button icon="el-icon-search" size="mini" type="primary" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8" v-if="false">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:device:add']"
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
          v-hasPermi="['business:device:edit']"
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
          v-hasPermi="['business:device:remove']"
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
          v-hasPermi="['business:device:export']"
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

    <el-table v-loading="loading" :data="deviceList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column align="center" type="selection" width="55"/>
      <el-table-column align="center" label="编号" prop="id" width="70"/>
      <el-table-column align="center" label="设备编号" prop="code"/>
      <el-table-column align="center" label="设备名称" prop="name"/>
      <el-table-column align="center" label="显示名称" prop="displayName"/>
      <el-table-column align="center" label="铭牌型号" prop="nameplate"/>
      <el-table-column align="center" label="设备型号" prop="model"/>
      <el-table-column align="center" label="用电类型" prop="electricityType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.device_electricity_type" :value="scope.row.electricityType"/>
        </template>
      </el-table-column>
      <!-- <el-table-column align="center" label="总公司名称" prop="rootCompanyName"/>
      <el-table-column align="center" label="硬件编号" prop="hardwareId"/>
      <el-table-column align="center" label="硬件名称" prop="hardwareName"/>
      <el-table-column align="center" label="网关编号" prop="gatewayId"/>
      <el-table-column align="center" label="网关名称" prop="gatewayName"/>
      <el-table-column align="center" label="客户编号" prop="customerId"/>
      <el-table-column align="center" label="客户名称" prop="customerName"/>
      <el-table-column align="center" label="行业" prop="industry">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.beta_custoemr_industry" :value="scope.row.industry"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="代理商编号" prop="agentId"/>
      <el-table-column align="center" label="代理商名称" prop="agentName"/>
      <el-table-column align="center" label="项目编号" prop="projectId"/>
      <el-table-column align="center" label="项目名称" prop="projectName"/>
      <el-table-column align="center" label="负责人名称" prop="chargerName"/>
      <el-table-column align="center" label="负责人电话" prop="chargerPhone"/>
      <el-table-column align="center" label="设备描述" prop="description"/>
      <el-table-column align="center" label="485编号" prop="cmdCode"/>
      <el-table-column align="center" label="更换日期" prop="replaceDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.replaceDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="更换单位" prop="replaceCompany"/>
      <el-table-column align="center" label="更换人" prop="replacerName"/>
      <el-table-column align="center" label="更换人电话" prop="replacerPhone"/>
      <el-table-column align="center" label="设备图片" prop="deviceImg" width="100">
        <template slot-scope="scope">
          <image-preview :height="50" :src="scope.row.deviceImg" :width="50"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="额定流量" prop="rateFlow"/>
      <el-table-column align="center" label="省市区" prop="areaData"/>
      <el-table-column align="center" label="坐标" prop="coordinate"/>
      <el-table-column align="center" label="详细地址" prop="detailAddress"/>
      <el-table-column align="center" label="销售员编号" prop="salesId"/>
      <el-table-column align="center" label="销售员名称" prop="salesName"/>
      <el-table-column align="center" label="销售员电话" prop="salesPhone"/>
      <el-table-column align="center" label="销售订单编号" prop="salesOrderCode"/>
      <el-table-column align="center" label="销售类型" prop="salesType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.beta_device_sales_type" :value="scope.row.salesType"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="读取日期" prop="readDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.readDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="激活日期" prop="activeDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.activeDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="销售日期" prop="salesDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.salesDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column> -->
      <el-table-column align="center" label="状态" prop="status" width="110">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.beta_device_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="是否测试" prop="isTest" width="110">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_int_yes_no" :value="scope.row.isTest"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="是否报警" prop="isAlarm" width="110">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_int_yes_no" :value="scope.row.isAlarm"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="是否保养中" prop="isMaintain" width="110">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_int_yes_no" :value="scope.row.isMaintain"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="是否维修中" prop="isFix" width="110">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_int_yes_no" :value="scope.row.isFix"/>
        </template>
      </el-table-column>
      <!-- <el-table-column align="center" label="是否显示压力露点" prop="isPressurePoint">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_int_yes_no" :value="scope.row.isPressurePoint"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="是否显示压差" prop="isPressureDiff">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_int_yes_no" :value="scope.row.isPressureDiff"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="是否显示再生气耗" prop="isGasRegenerate">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_int_yes_no" :value="scope.row.isGasRegenerate"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="是否总电耗统计" prop="isTotalPowerCost">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_int_yes_no" :value="scope.row.isTotalPowerCost"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="是否总流量统计" prop="isTotalFlow">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_int_yes_no" :value="scope.row.isTotalFlow"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="是否空压机电耗统计" prop="isAirPowerCost">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_int_yes_no" :value="scope.row.isAirPowerCost"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="是否干燥机电耗统计" prop="isDryerFlow">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_int_yes_no" :value="scope.row.isDryerFlow"/>
        </template>
      </el-table-column> -->
      <el-table-column align="center" class-name="small-padding fixed-width" label="操作" width="150">
        <template slot-scope="scope">
          <div>
            <el-button
              v-hasPermi="['business:device:edit']"
              icon="el-icon-edit"
              size="mini"
              type="text"
              @click="handleUpdate(scope.row)"
            >修改设备
            </el-button>
          </div>
          <div>
            <el-button
              v-hasPermi="['business:device:remove']"
              icon="el-icon-delete"
              size="mini"
              type="text"
              @click="handleDelete(scope.row)"
            >删除设备
            </el-button>
          </div>
          <div>
            <el-button
              v-hasPermi="['business:device:auth']"
              icon="el-icon-setting"
              size="mini"
              type="text"
              @click="handleEmployeeAuth(scope.row)"
            >员工授权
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

    <!-- 添加或修改设备管理对话框 -->
    <Edit ref="edit" @getList="getList" />

    <!-- 设备授权弹窗 -->
    <device-auth-dialog ref="deviceAuthDialog"/>
  </div>
</template>

<script>
import {addDevice, delDevice, listDevice, updateDevice} from "@/api/business/device";
import Edit from "./components/edit";
import DeviceAuthDialog from "@/components/DeviceAuthDialog/index.vue";

export default {
  name: "Device",
  components: {
    Edit,
    DeviceAuthDialog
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
  dicts: ['beta_custoemr_industry', 'sys_int_yes_no', 'beta_device_sales_type', 'beta_device_status', 'device_electricity_type'],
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
      // 设备管理表格数据
      deviceList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 删除标志时间范围
      dateRangeReplaceDate: [],
      // 删除标志时间范围
      dateRangeReadDate: [],
      // 删除标志时间范围
      dateRangeActiveDate: [],
      // 删除标志时间范围
      dateRangeSalesDate: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        code: null,
        name: null,
        displayName: null,
        nameplate: null,
        rootCompanyName: null,
        model: null,
        hardwareId: null,
        hardwareName: null,
        gatewayId: null,
        gatewayName: null,
        customerId: null,
        customerName: null,
        industry: null,
        agentId: null,
        agentName: null,
        projectId: null,
        projectName: null,
        chargerName: null,
        chargerPhone: null,
        description: null,
        cmdCode: null,
        replaceDate: null,
        replaceCompany: null,
        replacerName: null,
        replacerPhone: null,
        deviceImg: null,
        rateFlow: null,
        areaData: null,
        coordinate: null,
        detailAddress: null,
        salesId: null,
        salesName: null,
        salesPhone: null,
        salesOrderCode: null,
        salesType: null,
        readDate: null,
        activeDate: null,
        salesDate: null,
        status: null,
        isTest: null,
        isAlarm: null,
        isMaintain: null,
        isFix: null,
        isPressurePoint: null,
        isPressureDiff: null,
        isGasRegenerate: null,
        isTotalPowerCost: null,
        isTotalFlow: null,
        isAirPowerCost: null,
        isDryerFlow: null,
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
    /** 查询设备管理列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.dateRangeReplaceDate && '' != this.dateRangeReplaceDate) {
        this.queryParams.params["beginReplaceDate"] = this.dateRangeReplaceDate[0];
        this.queryParams.params["endReplaceDate"] = this.dateRangeReplaceDate[1];
      }
      if (null != this.dateRangeReadDate && '' != this.dateRangeReadDate) {
        this.queryParams.params["beginReadDate"] = this.dateRangeReadDate[0];
        this.queryParams.params["endReadDate"] = this.dateRangeReadDate[1];
      }
      if (null != this.dateRangeActiveDate && '' != this.dateRangeActiveDate) {
        this.queryParams.params["beginActiveDate"] = this.dateRangeActiveDate[0];
        this.queryParams.params["endActiveDate"] = this.dateRangeActiveDate[1];
      }
      if (null != this.dateRangeSalesDate && '' != this.dateRangeSalesDate) {
        this.queryParams.params["beginSalesDate"] = this.dateRangeSalesDate[0];
        this.queryParams.params["endSalesDate"] = this.dateRangeSalesDate[1];
      }
      listDevice(this.queryParams).then(response => {
        this.deviceList = response.rows;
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
        displayName: null,
        nameplate: null,
        rootCompanyName: null,
        model: null,
        hardwareId: null,
        hardwareName: null,
        gatewayId: null,
        gatewayName: null,
        customerId: null,
        customerName: null,
        industry: null,
        agentId: null,
        agentName: null,
        projectId: null,
        projectName: null,
        chargerName: null,
        chargerPhone: null,
        description: null,
        cmdCode: null,
        replaceDate: null,
        replaceCompany: null,
        replacerName: null,
        replacerPhone: null,
        deviceImg: null,
        rateFlow: null,
        areaData: null,
        coordinate: null,
        detailAddress: null,
        salesId: null,
        salesName: null,
        salesPhone: null,
        salesOrderCode: null,
        salesType: null,
        readDate: null,
        activeDate: null,
        salesDate: null,
        status: null,
        isTest: null,
        isAlarm: null,
        isMaintain: null,
        isFix: null,
        isPressurePoint: null,
        isPressureDiff: null,
        isGasRegenerate: null,
        isTotalPowerCost: null,
        isTotalFlow: null,
        isAirPowerCost: null,
        isDryerFlow: null,
        isExhaustPressure: null,
        isTerminalPressure: null,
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
      this.dateRangeReplaceDate = [];
      this.dateRangeReadDate = [];
      this.dateRangeActiveDate = [];
      this.dateRangeSalesDate = [];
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
          if (this.form.id != null) {
            updateDevice(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addDevice(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除设备管理编号为"' + ids + '"的数据项？').then(function () {
        return delDevice(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 员工授权按钮操作 */
    handleEmployeeAuth(row) {
      // 打开员工授权弹窗，设备授权模式
      this.$refs.deviceAuthDialog.open('device', row.id, {
        name: row.name,
        displayName: row.displayName,
        code: row.code,
        customerId: row.customerId,
        customerName: row.customerName
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/device/export', {
        ...this.queryParams
      }, `device_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
