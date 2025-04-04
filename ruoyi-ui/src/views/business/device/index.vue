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
      <el-form-item label="是否总耗统计" prop="isTotalPowerCost">
        <el-select v-model="queryParams.isTotalPowerCost" clearable placeholder="请选择是否总耗统计">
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

    <el-row :gutter="10" class="mb8">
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
      <!-- <el-table-column align="center" label="总公司名称" prop="rootCompanyName"/>
      <el-table-column align="center" label="设备型号" prop="model"/>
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
      <el-table-column align="center" label="是否总耗统计" prop="isTotalPowerCost">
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
      <el-table-column align="center" class-name="small-padding fixed-width" label="操作" width="110">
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
    <el-dialog :title="title" :visible.sync="open" append-to-body width="90%">
      <el-form ref="form" :model="form" :rules="rules" label-width="130px">
        <el-tabs>
          <el-tab-pane label="网关信息">
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="设备编号" prop="code">
                  <el-input v-model="form.code" placeholder="请输入设备编号"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="设备名称" prop="name">
                  <el-input v-model="form.name" placeholder="请输入设备名称"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="显示名称" prop="displayName">
                  <el-input v-model="form.displayName" placeholder="请输入显示名称"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="铭牌型号" prop="nameplate">
                  <el-input v-model="form.nameplate" placeholder="请输入铭牌型号"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="总公司名称" prop="rootCompanyName">
                  <el-input v-model="form.rootCompanyName" placeholder="请输入总公司名称"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="设备型号" prop="model">
                  <el-input v-model="form.model" placeholder="请输入设备型号"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="硬件编号" prop="hardwareId">
                  <ChoiceHardware v-model="form.hardwareId"/>
                </el-form-item>
              </el-col>
              <!-- <el-col :span="12">
                <el-form-item label="硬件名称" prop="hardwareName">
                  <el-input v-model="form.hardwareName" placeholder="请输入硬件名称"/>
                </el-form-item>
              </el-col> -->
              <el-col :span="12">
                <el-form-item label="网关编号" prop="gatewayId">
                  <ChoiceGateway v-model="form.gatewayId"/>
                </el-form-item>
              </el-col>
              <!-- <el-col :span="12">
                <el-form-item label="网关名称" prop="gatewayName">
                  <el-input v-model="form.gatewayName" placeholder="请输入网关名称"/>
                </el-form-item>
              </el-col> -->
              <el-col :span="12">
                <el-form-item label="客户编号" prop="customerId">
                  <el-input v-model="form.customerId" placeholder="请输入客户编号"/>
                </el-form-item>
              </el-col>
              <!-- <el-col :span="12">
                <el-form-item label="客户名称" prop="customerName">
                  <el-input v-model="form.customerName" placeholder="请输入客户名称"/>
                </el-form-item>
              </el-col> -->
              <el-col :span="12">
                <el-form-item label="行业" prop="industry">
                  <el-select v-model="form.industry" placeholder="请选择行业">
                    <el-option
                      v-for="dict in dict.type.beta_custoemr_industry"
                      :key="dict.value"
                      :label="dict.label"
                      :value="dict.value"
                    ></el-option>
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="代理商编号" prop="agentId">
                  <el-input v-model="form.agentId" placeholder="请输入代理商编号"/>
                </el-form-item>
              </el-col>
              <!-- <el-col :span="12">
                <el-form-item label="代理商名称" prop="agentName">
                  <el-input v-model="form.agentName" placeholder="请输入代理商名称"/>
                </el-form-item>
              </el-col> -->
              <el-col :span="12">
                <el-form-item label="项目编号" prop="projectId">
                  <el-input v-model="form.projectId" placeholder="请输入项目编号"/>
                </el-form-item>
              </el-col>
              <!-- <el-col :span="12">
                <el-form-item label="项目名称" prop="projectName">
                  <el-input v-model="form.projectName" placeholder="请输入项目名称"/>
                </el-form-item>
              </el-col> -->
              <el-col :span="12">
                <el-form-item label="负责人名称" prop="chargerName">
                  <el-input v-model="form.chargerName" placeholder="请输入负责人名称"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="负责人电话" prop="chargerPhone">
                  <el-input v-model="form.chargerPhone" placeholder="请输入负责人电话"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="设备描述" prop="description">
                  <el-input v-model="form.description" placeholder="请输入设备描述"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="485编号" prop="cmdCode">
                  <el-input-number v-model="form.cmdCode" placeholder="请输入485编号"/>
                </el-form-item>
              </el-col>
            </el-row>
          </el-tab-pane>
          <el-tab-pane label="更换信息">
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="更换日期" prop="replaceDate">
                  <el-date-picker v-model="form.replaceDate"
                                  clearable
                                  placeholder="请选择更换日期"
                                  type="date"
                                  value-format="yyyy-MM-dd">
                  </el-date-picker>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="更换单位" prop="replaceCompany">
                  <el-input v-model="form.replaceCompany" placeholder="请输入更换单位"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="更换人" prop="replacerName">
                  <el-input v-model="form.replacerName" placeholder="请输入更换人"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="更换人电话" prop="replacerPhone">
                  <el-input v-model="form.replacerPhone" placeholder="请输入更换人电话"/>
                </el-form-item>
              </el-col>
            </el-row>
          </el-tab-pane>
          <el-tab-pane label="设备设置">
            <el-row :gutter="20">
              <el-col :span="24">
                <el-form-item label="设备图片" prop="deviceImg">
                  <image-upload v-model="form.deviceImg"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="额定流量" prop="rateFlow">
                  <el-input v-model="form.rateFlow" placeholder="请输入额定流量"/>
                </el-form-item>
              </el-col>
            </el-row>

            <el-divider content-position="center">统计设置</el-divider>
            <el-row :gutter="20" class="group__prepend-box-160">
              <el-col :span="8">
                <div class="m-t el-input el-input-group el-input-group--prepend">
                  <div class="el-input-group__prepend">是否测试</div>
                  <div class="el-input__inner">
                    <el-radio-group v-model="form.isTest">
                      <el-radio
                        v-for="dict in dict.type.sys_int_yes_no"
                        :key="dict.value"
                        :label="dict.value"
                      >{{ dict.label }}
                      </el-radio>
                    </el-radio-group>
                  </div>
                </div>
              </el-col>
              <el-col :span="8">
                <div class="m-t el-input el-input-group el-input-group--prepend">
                  <div class="el-input-group__prepend">是否报警</div>
                  <div class="el-input__inner">
                    <el-radio-group v-model="form.isAlarm">
                      <el-radio
                        v-for="dict in dict.type.sys_int_yes_no"
                        :key="dict.value"
                        :label="dict.value"
                      >{{ dict.label }} </el-radio>
                    </el-radio-group>
                  </div>
                </div>
              </el-col>
              <el-col :span="8">
                <div class="m-t el-input el-input-group el-input-group--prepend">
                  <div class="el-input-group__prepend">是否保养中</div>
                  <div class="el-input__inner">
                    <el-radio-group v-model="form.isMaintain">
                      <el-radio
                        v-for="dict in dict.type.sys_int_yes_no"
                        :key="dict.value"
                        :label="dict.value"
                      >{{ dict.label }} </el-radio>
                    </el-radio-group>
                  </div>
                </div>
              </el-col>
              <el-col :span="8">
                <div class="m-t el-input el-input-group el-input-group--prepend">
                  <div class="el-input-group__prepend">是否维修中</div>
                  <div class="el-input__inner">
                    <el-radio-group v-model="form.isFix">
                      <el-radio
                        v-for="dict in dict.type.sys_int_yes_no"
                        :key="dict.value"
                        :label="dict.value"
                      >{{ dict.label }} </el-radio>
                    </el-radio-group>
                  </div>
                </div>
              </el-col>
              <el-col :span="8">
                <div class="m-t el-input el-input-group el-input-group--prepend">
                  <div class="el-input-group__prepend">是否显示压力露点</div>
                  <div class="el-input__inner">
                    <el-radio-group v-model="form.isPressurePoint">
                      <el-radio
                        v-for="dict in dict.type.sys_int_yes_no"
                        :key="dict.value"
                        :label="dict.value"
                      >{{ dict.label }} </el-radio>
                    </el-radio-group>
                  </div>
                </div>
              </el-col>
              <el-col :span="8">
                <div class="m-t el-input el-input-group el-input-group--prepend">
                  <div class="el-input-group__prepend">是否显示压差</div>
                  <div class="el-input__inner">
                    <el-radio-group v-model="form.isPressureDiff">
                      <el-radio
                        v-for="dict in dict.type.sys_int_yes_no"
                        :key="dict.value"
                        :label="dict.value"
                      >{{ dict.label }} </el-radio>
                    </el-radio-group>
                  </div>
                </div>
              </el-col>
              <el-col :span="8">
                <div class="m-t el-input el-input-group el-input-group--prepend">
                  <div class="el-input-group__prepend">是否显示再生气耗</div>
                  <div class="el-input__inner">
                    <el-radio-group v-model="form.isGasRegenerate"> 
                      <el-radio
                        v-for="dict in dict.type.sys_int_yes_no"
                        :key="dict.value"
                        :label="dict.value"
                      >{{ dict.label }} </el-radio>
                    </el-radio-group>
                  </div>
                </div>
              </el-col>
              <el-col :span="8">
                <div class="m-t el-input el-input-group el-input-group--prepend">
                  <div class="el-input-group__prepend">是否总耗统计</div>
                  <div class="el-input__inner">
                    <el-radio-group v-model="form.isTotalPowerCost">
                      <el-radio
                        v-for="dict in dict.type.sys_int_yes_no"
                        :key="dict.value"
                        :label="dict.value"
                      >{{ dict.label }} </el-radio>
                    </el-radio-group>
                  </div>
                </div>
              </el-col>
              <el-col :span="8">
                <div class="m-t el-input el-input-group el-input-group--prepend">
                  <div class="el-input-group__prepend">是否总流量统计</div>
                  <div class="el-input__inner"> 
                    <el-radio-group v-model="form.isTotalFlow">
                      <el-radio
                        v-for="dict in dict.type.sys_int_yes_no"
                        :key="dict.value"
                        :label="dict.value"
                      >{{ dict.label }} </el-radio>
                    </el-radio-group>
                  </div>
                </div>
              </el-col>
              <el-col :span="8">
                <div class="m-t el-input el-input-group el-input-group--prepend">
                  <div class="el-input-group__prepend">是否空压机电耗统计</div>
                  <div class="el-input__inner">
                    <el-radio-group v-model="form.isAirPowerCost">
                      <el-radio
                        v-for="dict in dict.type.sys_int_yes_no"
                        :key="dict.value"
                        :label="dict.value"
                      >{{ dict.label }} </el-radio>
                    </el-radio-group>
                  </div>
                </div>
              </el-col>
              <el-col :span="8">
                <div class="m-t el-input el-input-group el-input-group--prepend">
                  <div class="el-input-group__prepend">是否干燥机电耗统计</div>
                  <div class="el-input__inner">
                    <el-radio-group v-model="form.isDryerFlow">
                      <el-radio
                        v-for="dict in dict.type.sys_int_yes_no"
                        :key="dict.value"
                        :label="dict.value"
                      >{{ dict.label }} </el-radio>
                    </el-radio-group>
                  </div>
                </div>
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
              <el-col :span="24">
                <el-form-item label="详细地址" prop="detailAddress">
                  <el-input v-model="form.detailAddress" placeholder="请输入详细地址"/>
                </el-form-item>
              </el-col>
            </el-row>
          </el-tab-pane>
          <el-tab-pane label="销售信息">
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="销售员编号" prop="salesId">
                  <el-input v-model="form.salesId" placeholder="请输入销售员编号"/>
                </el-form-item>
              </el-col>
              <!-- <el-col :span="12">
                <el-form-item label="销售员名称" prop="salesName">
                  <el-input v-model="form.salesName" placeholder="请输入销售员名称"/>
                </el-form-item>
              </el-col> -->
              <el-col :span="12">
                <el-form-item label="销售员电话" prop="salesPhone">
                  <el-input v-model="form.salesPhone" placeholder="请输入销售员电话"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="销售订单编号" prop="salesOrderCode">
                  <el-input v-model="form.salesOrderCode" placeholder="请输入销售订单编号"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="销售类型" prop="salesType">
                  <el-radio-group v-model="form.salesType">
                    <el-radio
                      v-for="dict in dict.type.beta_device_sales_type"
                      :key="dict.value"
                      :label="dict.value"
                    >{{ dict.label }}
                    </el-radio>
                  </el-radio-group>
                </el-form-item>
              </el-col>
              <!-- <el-col :span="12">
                <el-form-item label="读取日期" prop="readDate">
                  <el-date-picker v-model="form.readDate"
                                  clearable
                                  placeholder="请选择读取日期"
                                  type="date"
                                  value-format="yyyy-MM-dd">
                  </el-date-picker>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="激活日期" prop="activeDate">
                  <el-date-picker v-model="form.activeDate"
                                  clearable
                                  placeholder="请选择激活日期"
                                  type="date"
                                  value-format="yyyy-MM-dd">
                  </el-date-picker>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="销售日期" prop="salesDate">
                  <el-date-picker v-model="form.salesDate"
                                  clearable
                                  placeholder="请选择销售日期"
                                  type="date"
                                  value-format="yyyy-MM-dd">
                  </el-date-picker>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="状态" prop="status">
                  <el-select v-model="form.status" placeholder="请选择状态">
                    <el-option
                      v-for="dict in dict.type.beta_device_status"
                      :key="dict.value"
                      :label="dict.label"
                      :value="dict.value"
                    ></el-option>
                  </el-select>
                </el-form-item>
              </el-col> -->
              <!-- <el-col :span="12">
                <el-form-item label="删除标志" prop="delFlag">
                  <el-input v-model="form.delFlag" placeholder="请输入删除标志"/>
                </el-form-item>
              </el-col> -->
            </el-row>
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
import {addDevice, delDevice, getDevice, listDevice, updateDevice} from "@/api/business/device";
import { ChoiceHardware } from "@/components/HardwareManage";
import { ChoiceGateway } from "@/components/GatewayManage";

export default {
  name: "Device",
  components: {
    ChoiceHardware,
    ChoiceGateway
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
  dicts: ['beta_custoemr_industry', 'sys_int_yes_no', 'beta_device_sales_type', 'beta_device_status'],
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
      this.reset();
      this.open = true;
      this.title = "添加设备管理";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getDevice(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改设备管理";
      });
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
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/device/export', {
        ...this.queryParams
      }, `device_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
