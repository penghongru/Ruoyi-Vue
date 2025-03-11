<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="设备编号" prop="code">
                    <el-input
                        v-model="queryParams.code"
                        placeholder="请输入设备编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="设备名称" prop="name">
                    <el-input
                        v-model="queryParams.name"
                        placeholder="请输入设备名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="显示名称" prop="displayName">
                    <el-input
                        v-model="queryParams.displayName"
                        placeholder="请输入显示名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="铭牌型号" prop="nameplate">
                    <el-input
                        v-model="queryParams.nameplate"
                        placeholder="请输入铭牌型号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="总公司名称" prop="rootCompanyName">
                    <el-input
                        v-model="queryParams.rootCompanyName"
                        placeholder="请输入总公司名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="设备型号" prop="model">
                    <el-input
                        v-model="queryParams.model"
                        placeholder="请输入设备型号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="硬件编号" prop="hardwareId">
                    <el-input
                        v-model="queryParams.hardwareId"
                        placeholder="请输入硬件编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="硬件名称" prop="hardwareName">
                    <el-input
                        v-model="queryParams.hardwareName"
                        placeholder="请输入硬件名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="网关编号" prop="gatewayId">
                    <el-input
                        v-model="queryParams.gatewayId"
                        placeholder="请输入网关编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="网关名称" prop="gatewayName">
                    <el-input
                        v-model="queryParams.gatewayName"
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
                  <el-form-item label="行业" prop="industry">
                    <el-select v-model="queryParams.industry" placeholder="请选择行业" clearable>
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
                  <el-form-item label="负责人名称" prop="chargerName">
                    <el-input
                        v-model="queryParams.chargerName"
                        placeholder="请输入负责人名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="负责人电话" prop="chargerPhone">
                    <el-input
                        v-model="queryParams.chargerPhone"
                        placeholder="请输入负责人电话"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="设备描述" prop="description">
                    <el-input
                        v-model="queryParams.description"
                        placeholder="请输入设备描述"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="485编号" prop="cmdCode">
                    <el-input
                        v-model="queryParams.cmdCode"
                        placeholder="请输入485编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="更换日期">
                    <el-date-picker
                        v-model="dateRangeReplaceDate"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="更换单位" prop="replaceCompany">
                    <el-input
                        v-model="queryParams.replaceCompany"
                        placeholder="请输入更换单位"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="更换人" prop="replacerName">
                    <el-input
                        v-model="queryParams.replacerName"
                        placeholder="请输入更换人"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="更换人电话" prop="replacerPhone">
                    <el-input
                        v-model="queryParams.replacerPhone"
                        placeholder="请输入更换人电话"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="额定流量" prop="rateFlow">
                    <el-input
                        v-model="queryParams.rateFlow"
                        placeholder="请输入额定流量"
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
                  <el-form-item label="详细地址" prop="detailAddress">
                    <el-input
                        v-model="queryParams.detailAddress"
                        placeholder="请输入详细地址"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="销售员编号" prop="salesId">
                    <el-input
                        v-model="queryParams.salesId"
                        placeholder="请输入销售员编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="销售员名称" prop="salesName">
                    <el-input
                        v-model="queryParams.salesName"
                        placeholder="请输入销售员名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="销售员电话" prop="salesPhone">
                    <el-input
                        v-model="queryParams.salesPhone"
                        placeholder="请输入销售员电话"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="销售订单编号" prop="salesOrderCode">
                    <el-input
                        v-model="queryParams.salesOrderCode"
                        placeholder="请输入销售订单编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="销售类型" prop="salesType">
                    <el-select v-model="queryParams.salesType" placeholder="请选择销售类型" clearable>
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
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="激活日期">
                    <el-date-picker
                        v-model="dateRangeActiveDate"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="销售日期">
                    <el-date-picker
                        v-model="dateRangeSalesDate"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="状态" prop="status">
                    <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
                      <el-option
                          v-for="dict in dict.type.beta_device_status"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                      />
                    </el-select>
                  </el-form-item>
                  <el-form-item label="是否测试" prop="isTest">
                    <el-select v-model="queryParams.isTest" placeholder="请选择是否测试" clearable>
                      <el-option
                          v-for="dict in dict.type.sys_int_yes_no"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                      />
                    </el-select>
                  </el-form-item>
                  <el-form-item label="是否报警" prop="isAlarm">
                    <el-select v-model="queryParams.isAlarm" placeholder="请选择是否报警" clearable>
                      <el-option
                          v-for="dict in dict.type.sys_int_yes_no"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                      />
                    </el-select>
                  </el-form-item>
                  <el-form-item label="是否保养中" prop="isMaintain">
                    <el-select v-model="queryParams.isMaintain" placeholder="请选择是否保养中" clearable>
                      <el-option
                          v-for="dict in dict.type.sys_int_yes_no"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                      />
                    </el-select>
                  </el-form-item>
                  <el-form-item label="是否维修中" prop="isFix">
                    <el-select v-model="queryParams.isFix" placeholder="请选择是否维修中" clearable>
                      <el-option
                          v-for="dict in dict.type.sys_int_yes_no"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                      />
                    </el-select>
                  </el-form-item>
                  <el-form-item label="是否显示压力露点" prop="isPressurePoint">
                    <el-select v-model="queryParams.isPressurePoint" placeholder="请选择是否显示压力露点" clearable>
                      <el-option
                          v-for="dict in dict.type.sys_int_yes_no"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                      />
                    </el-select>
                  </el-form-item>
                  <el-form-item label="是否显示压差" prop="isPressureDiff">
                    <el-select v-model="queryParams.isPressureDiff" placeholder="请选择是否显示压差" clearable>
                      <el-option
                          v-for="dict in dict.type.sys_int_yes_no"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                      />
                    </el-select>
                  </el-form-item>
                  <el-form-item label="是否显示再生气耗" prop="isGasRegenerate">
                    <el-select v-model="queryParams.isGasRegenerate" placeholder="请选择是否显示再生气耗" clearable>
                      <el-option
                          v-for="dict in dict.type.sys_int_yes_no"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                      />
                    </el-select>
                  </el-form-item>
                  <el-form-item label="是否总耗统计" prop="isTotalPowerCost">
                    <el-select v-model="queryParams.isTotalPowerCost" placeholder="请选择是否总耗统计" clearable>
                      <el-option
                          v-for="dict in dict.type.sys_int_yes_no"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                      />
                    </el-select>
                  </el-form-item>
                  <el-form-item label="是否总流量统计" prop="isTotalFlow">
                    <el-select v-model="queryParams.isTotalFlow" placeholder="请选择是否总流量统计" clearable>
                      <el-option
                          v-for="dict in dict.type.sys_int_yes_no"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                      />
                    </el-select>
                  </el-form-item>
                  <el-form-item label="是否空压机电耗统计" prop="isAirPowerCost">
                    <el-select v-model="queryParams.isAirPowerCost" placeholder="请选择是否空压机电耗统计" clearable>
                      <el-option
                          v-for="dict in dict.type.sys_int_yes_no"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                      />
                    </el-select>
                  </el-form-item>
                  <el-form-item label="是否干燥机电耗统计" prop="isDryerFlow">
                    <el-select v-model="queryParams.isDryerFlow" placeholder="请选择是否干燥机电耗统计" clearable>
                      <el-option
                          v-for="dict in dict.type.sys_int_yes_no"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                      />
                    </el-select>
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
            v-hasPermi="['business:device:add']"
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
            v-hasPermi="['business:device:edit']"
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
            v-hasPermi="['business:device:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['business:device:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="deviceList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="设备编号" align="center" prop="code" />
              <el-table-column label="设备名称" align="center" prop="name" />
              <el-table-column label="显示名称" align="center" prop="displayName" />
              <el-table-column label="铭牌型号" align="center" prop="nameplate" />
              <el-table-column label="总公司名称" align="center" prop="rootCompanyName" />
              <el-table-column label="设备型号" align="center" prop="model" />
              <el-table-column label="硬件编号" align="center" prop="hardwareId" />
              <el-table-column label="硬件名称" align="center" prop="hardwareName" />
              <el-table-column label="网关编号" align="center" prop="gatewayId" />
              <el-table-column label="网关名称" align="center" prop="gatewayName" />
              <el-table-column label="客户编号" align="center" prop="customerId" />
              <el-table-column label="客户名称" align="center" prop="customerName" />
              <el-table-column label="行业" align="center" prop="industry">
                <template slot-scope="scope">
                      <dict-tag :options="dict.type.beta_custoemr_industry" :value="scope.row.industry"/>
                </template>
              </el-table-column>
              <el-table-column label="代理商编号" align="center" prop="agentId" />
              <el-table-column label="代理商名称" align="center" prop="agentName" />
              <el-table-column label="项目编号" align="center" prop="projectId" />
              <el-table-column label="项目名称" align="center" prop="projectName" />
              <el-table-column label="负责人名称" align="center" prop="chargerName" />
              <el-table-column label="负责人电话" align="center" prop="chargerPhone" />
              <el-table-column label="设备描述" align="center" prop="description" />
              <el-table-column label="485编号" align="center" prop="cmdCode" />
              <el-table-column label="更换日期" align="center" prop="replaceDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.replaceDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="更换单位" align="center" prop="replaceCompany" />
              <el-table-column label="更换人" align="center" prop="replacerName" />
              <el-table-column label="更换人电话" align="center" prop="replacerPhone" />
              <el-table-column label="设备图片" align="center" prop="deviceImg" width="100">
                <template slot-scope="scope">
                  <image-preview :src="scope.row.deviceImg" :width="50" :height="50"/>
                </template>
              </el-table-column>
              <el-table-column label="额定流量" align="center" prop="rateFlow" />
              <el-table-column label="省市区" align="center" prop="areaData" />
              <el-table-column label="坐标" align="center" prop="coordinate" />
              <el-table-column label="详细地址" align="center" prop="detailAddress" />
              <el-table-column label="销售员编号" align="center" prop="salesId" />
              <el-table-column label="销售员名称" align="center" prop="salesName" />
              <el-table-column label="销售员电话" align="center" prop="salesPhone" />
              <el-table-column label="销售订单编号" align="center" prop="salesOrderCode" />
              <el-table-column label="销售类型" align="center" prop="salesType">
                <template slot-scope="scope">
                      <dict-tag :options="dict.type.beta_device_sales_type" :value="scope.row.salesType"/>
                </template>
              </el-table-column>
              <el-table-column label="读取日期" align="center" prop="readDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.readDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="激活日期" align="center" prop="activeDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.activeDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="销售日期" align="center" prop="salesDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.salesDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="状态" align="center" prop="status">
                <template slot-scope="scope">
                      <dict-tag :options="dict.type.beta_device_status" :value="scope.row.status"/>
                </template>
              </el-table-column>
              <el-table-column label="是否测试" align="center" prop="isTest">
                <template slot-scope="scope">
                      <dict-tag :options="dict.type.sys_int_yes_no" :value="scope.row.isTest"/>
                </template>
              </el-table-column>
              <el-table-column label="是否报警" align="center" prop="isAlarm">
                <template slot-scope="scope">
                      <dict-tag :options="dict.type.sys_int_yes_no" :value="scope.row.isAlarm"/>
                </template>
              </el-table-column>
              <el-table-column label="是否保养中" align="center" prop="isMaintain">
                <template slot-scope="scope">
                      <dict-tag :options="dict.type.sys_int_yes_no" :value="scope.row.isMaintain"/>
                </template>
              </el-table-column>
              <el-table-column label="是否维修中" align="center" prop="isFix">
                <template slot-scope="scope">
                      <dict-tag :options="dict.type.sys_int_yes_no" :value="scope.row.isFix"/>
                </template>
              </el-table-column>
              <el-table-column label="是否显示压力露点" align="center" prop="isPressurePoint">
                <template slot-scope="scope">
                      <dict-tag :options="dict.type.sys_int_yes_no" :value="scope.row.isPressurePoint"/>
                </template>
              </el-table-column>
              <el-table-column label="是否显示压差" align="center" prop="isPressureDiff">
                <template slot-scope="scope">
                      <dict-tag :options="dict.type.sys_int_yes_no" :value="scope.row.isPressureDiff"/>
                </template>
              </el-table-column>
              <el-table-column label="是否显示再生气耗" align="center" prop="isGasRegenerate">
                <template slot-scope="scope">
                      <dict-tag :options="dict.type.sys_int_yes_no" :value="scope.row.isGasRegenerate"/>
                </template>
              </el-table-column>
              <el-table-column label="是否总耗统计" align="center" prop="isTotalPowerCost">
                <template slot-scope="scope">
                      <dict-tag :options="dict.type.sys_int_yes_no" :value="scope.row.isTotalPowerCost"/>
                </template>
              </el-table-column>
              <el-table-column label="是否总流量统计" align="center" prop="isTotalFlow">
                <template slot-scope="scope">
                      <dict-tag :options="dict.type.sys_int_yes_no" :value="scope.row.isTotalFlow"/>
                </template>
              </el-table-column>
              <el-table-column label="是否空压机电耗统计" align="center" prop="isAirPowerCost">
                <template slot-scope="scope">
                      <dict-tag :options="dict.type.sys_int_yes_no" :value="scope.row.isAirPowerCost"/>
                </template>
              </el-table-column>
              <el-table-column label="是否干燥机电耗统计" align="center" prop="isDryerFlow">
                <template slot-scope="scope">
                      <dict-tag :options="dict.type.sys_int_yes_no" :value="scope.row.isDryerFlow"/>
                </template>
              </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['business:device:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['business:device:remove']"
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

    <!-- 添加或修改设备管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="设备编号" prop="code">
                              <el-input v-model="form.code" placeholder="请输入设备编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="设备名称" prop="name">
                              <el-input v-model="form.name" placeholder="请输入设备名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="显示名称" prop="displayName">
                              <el-input v-model="form.displayName" placeholder="请输入显示名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="铭牌型号" prop="nameplate">
                              <el-input v-model="form.nameplate" placeholder="请输入铭牌型号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="总公司名称" prop="rootCompanyName">
                              <el-input v-model="form.rootCompanyName" placeholder="请输入总公司名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="设备型号" prop="model">
                              <el-input v-model="form.model" placeholder="请输入设备型号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="硬件编号" prop="hardwareId">
                              <el-input v-model="form.hardwareId" placeholder="请输入硬件编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="硬件名称" prop="hardwareName">
                              <el-input v-model="form.hardwareName" placeholder="请输入硬件名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="网关编号" prop="gatewayId">
                              <el-input v-model="form.gatewayId" placeholder="请输入网关编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="网关名称" prop="gatewayName">
                              <el-input v-model="form.gatewayName" placeholder="请输入网关名称" />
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
                            <el-form-item label="负责人名称" prop="chargerName">
                              <el-input v-model="form.chargerName" placeholder="请输入负责人名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="负责人电话" prop="chargerPhone">
                              <el-input v-model="form.chargerPhone" placeholder="请输入负责人电话" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="设备描述" prop="description">
                              <el-input v-model="form.description" placeholder="请输入设备描述" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="485编号" prop="cmdCode">
                              <el-input v-model="form.cmdCode" placeholder="请输入485编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="更换日期" prop="replaceDate">
                              <el-date-picker clearable
                                              v-model="form.replaceDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择更换日期">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="更换单位" prop="replaceCompany">
                              <el-input v-model="form.replaceCompany" placeholder="请输入更换单位" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="更换人" prop="replacerName">
                              <el-input v-model="form.replacerName" placeholder="请输入更换人" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="更换人电话" prop="replacerPhone">
                              <el-input v-model="form.replacerPhone" placeholder="请输入更换人电话" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="设备图片" prop="deviceImg">
                              <image-upload v-model="form.deviceImg"/>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="额定流量" prop="rateFlow">
                              <el-input v-model="form.rateFlow" placeholder="请输入额定流量" />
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
                            <el-form-item label="详细地址" prop="detailAddress">
                              <el-input v-model="form.detailAddress" placeholder="请输入详细地址" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="销售员编号" prop="salesId">
                              <el-input v-model="form.salesId" placeholder="请输入销售员编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="销售员名称" prop="salesName">
                              <el-input v-model="form.salesName" placeholder="请输入销售员名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="销售员电话" prop="salesPhone">
                              <el-input v-model="form.salesPhone" placeholder="请输入销售员电话" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="销售订单编号" prop="salesOrderCode">
                              <el-input v-model="form.salesOrderCode" placeholder="请输入销售订单编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="销售类型" prop="salesType">
                              <el-radio-group v-model="form.salesType">
                                <el-radio
                                    v-for="dict in dict.type.beta_device_sales_type"
                                    :key="dict.value"
                                    :label="dict.value"
                                >{{dict.label}}</el-radio>
                              </el-radio-group>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="读取日期" prop="readDate">
                              <el-date-picker clearable
                                              v-model="form.readDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择读取日期">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="激活日期" prop="activeDate">
                              <el-date-picker clearable
                                              v-model="form.activeDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择激活日期">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="销售日期" prop="salesDate">
                              <el-date-picker clearable
                                              v-model="form.salesDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择销售日期">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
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
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="是否测试" prop="isTest">
                              <el-radio-group v-model="form.isTest">
                                <el-radio
                                    v-for="dict in dict.type.sys_int_yes_no"
                                    :key="dict.value"
                                    :label="dict.value"
                                >{{dict.label}}</el-radio>
                              </el-radio-group>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="是否报警" prop="isAlarm">
                              <el-radio-group v-model="form.isAlarm">
                                <el-radio
                                    v-for="dict in dict.type.sys_int_yes_no"
                                    :key="dict.value"
                                    :label="dict.value"
                                >{{dict.label}}</el-radio>
                              </el-radio-group>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="是否保养中" prop="isMaintain">
                              <el-radio-group v-model="form.isMaintain">
                                <el-radio
                                    v-for="dict in dict.type.sys_int_yes_no"
                                    :key="dict.value"
                                    :label="dict.value"
                                >{{dict.label}}</el-radio>
                              </el-radio-group>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="是否维修中" prop="isFix">
                              <el-radio-group v-model="form.isFix">
                                <el-radio
                                    v-for="dict in dict.type.sys_int_yes_no"
                                    :key="dict.value"
                                    :label="dict.value"
                                >{{dict.label}}</el-radio>
                              </el-radio-group>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="是否显示压力露点" prop="isPressurePoint">
                              <el-radio-group v-model="form.isPressurePoint">
                                <el-radio
                                    v-for="dict in dict.type.sys_int_yes_no"
                                    :key="dict.value"
                                    :label="dict.value"
                                >{{dict.label}}</el-radio>
                              </el-radio-group>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="是否显示压差" prop="isPressureDiff">
                              <el-radio-group v-model="form.isPressureDiff">
                                <el-radio
                                    v-for="dict in dict.type.sys_int_yes_no"
                                    :key="dict.value"
                                    :label="dict.value"
                                >{{dict.label}}</el-radio>
                              </el-radio-group>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="是否显示再生气耗" prop="isGasRegenerate">
                              <el-radio-group v-model="form.isGasRegenerate">
                                <el-radio
                                    v-for="dict in dict.type.sys_int_yes_no"
                                    :key="dict.value"
                                    :label="dict.value"
                                >{{dict.label}}</el-radio>
                              </el-radio-group>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="是否总耗统计" prop="isTotalPowerCost">
                              <el-radio-group v-model="form.isTotalPowerCost">
                                <el-radio
                                    v-for="dict in dict.type.sys_int_yes_no"
                                    :key="dict.value"
                                    :label="dict.value"
                                >{{dict.label}}</el-radio>
                              </el-radio-group>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="是否总流量统计" prop="isTotalFlow">
                              <el-radio-group v-model="form.isTotalFlow">
                                <el-radio
                                    v-for="dict in dict.type.sys_int_yes_no"
                                    :key="dict.value"
                                    :label="dict.value"
                                >{{dict.label}}</el-radio>
                              </el-radio-group>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="是否空压机电耗统计" prop="isAirPowerCost">
                              <el-radio-group v-model="form.isAirPowerCost">
                                <el-radio
                                    v-for="dict in dict.type.sys_int_yes_no"
                                    :key="dict.value"
                                    :label="dict.value"
                                >{{dict.label}}</el-radio>
                              </el-radio-group>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="是否干燥机电耗统计" prop="isDryerFlow">
                              <el-radio-group v-model="form.isDryerFlow">
                                <el-radio
                                    v-for="dict in dict.type.sys_int_yes_no"
                                    :key="dict.value"
                                    :label="dict.value"
                                >{{dict.label}}</el-radio>
                              </el-radio-group>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="删除标志" prop="delFlag">
                              <el-input v-model="form.delFlag" placeholder="请输入删除标志" />
                            </el-form-item>
                          </el-col>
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
  import { listDevice, getDevice, delDevice, addDevice, updateDevice } from "@/api/business/device";

  export default {
    name: "Device",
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
        rules: {
                        code: [
                    { required: true, message: "设备编号不能为空", trigger: "blur" }
                  ],
                        name: [
                    { required: true, message: "设备名称不能为空", trigger: "blur" }
                  ],
                        displayName: [
                    { required: true, message: "显示名称不能为空", trigger: "blur" }
                  ],
                        nameplate: [
                    { required: true, message: "铭牌型号不能为空", trigger: "blur" }
                  ],
                        rootCompanyName: [
                    { required: true, message: "总公司名称不能为空", trigger: "blur" }
                  ],
                        model: [
                    { required: true, message: "设备型号不能为空", trigger: "blur" }
                  ],
                        hardwareId: [
                    { required: true, message: "硬件编号不能为空", trigger: "blur" }
                  ],
                        hardwareName: [
                    { required: true, message: "硬件名称不能为空", trigger: "blur" }
                  ],
                        gatewayId: [
                    { required: true, message: "网关编号不能为空", trigger: "blur" }
                  ],
                        gatewayName: [
                    { required: true, message: "网关名称不能为空", trigger: "blur" }
                  ],
                        customerId: [
                    { required: true, message: "客户编号不能为空", trigger: "blur" }
                  ],
                        customerName: [
                    { required: true, message: "客户名称不能为空", trigger: "blur" }
                  ],
                        industry: [
                    { required: true, message: "行业不能为空", trigger: "change" }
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
                        chargerName: [
                    { required: true, message: "负责人名称不能为空", trigger: "blur" }
                  ],
                        chargerPhone: [
                    { required: true, message: "负责人电话不能为空", trigger: "blur" }
                  ],
                        description: [
                    { required: true, message: "设备描述不能为空", trigger: "blur" }
                  ],
                        cmdCode: [
                    { required: true, message: "485编号不能为空", trigger: "blur" }
                  ],
                        replaceDate: [
                    { required: true, message: "更换日期不能为空", trigger: "blur" }
                  ],
                        replaceCompany: [
                    { required: true, message: "更换单位不能为空", trigger: "blur" }
                  ],
                        replacerName: [
                    { required: true, message: "更换人不能为空", trigger: "blur" }
                  ],
                        replacerPhone: [
                    { required: true, message: "更换人电话不能为空", trigger: "blur" }
                  ],
                        deviceImg: [
                    { required: true, message: "设备图片不能为空", trigger: "blur" }
                  ],
                        rateFlow: [
                    { required: true, message: "额定流量不能为空", trigger: "blur" }
                  ],
                        areaData: [
                    { required: true, message: "省市区不能为空", trigger: "blur" }
                  ],
                        coordinate: [
                    { required: true, message: "坐标不能为空", trigger: "blur" }
                  ],
                        detailAddress: [
                    { required: true, message: "详细地址不能为空", trigger: "blur" }
                  ],
                        salesId: [
                    { required: true, message: "销售员编号不能为空", trigger: "blur" }
                  ],
                        salesName: [
                    { required: true, message: "销售员名称不能为空", trigger: "blur" }
                  ],
                        salesPhone: [
                    { required: true, message: "销售员电话不能为空", trigger: "blur" }
                  ],
                        salesOrderCode: [
                    { required: true, message: "销售订单编号不能为空", trigger: "blur" }
                  ],
                        salesType: [
                    { required: true, message: "销售类型不能为空", trigger: "change" }
                  ],
                        status: [
                    { required: true, message: "状态不能为空", trigger: "change" }
                  ],
        }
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
        this.$modal.confirm('是否确认删除设备管理编号为"' + ids + '"的数据项？').then(function() {
          return delDevice(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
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
