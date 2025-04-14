<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="故障单编号" prop="faultBillId">
                    <el-input
                        v-model="queryParams.faultBillId"
                        placeholder="请输入故障单编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="故障单号" prop="faultBillCode">
                    <el-input
                        v-model="queryParams.faultBillCode"
                        placeholder="请输入故障单号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="维修单号" prop="code">
                    <el-input
                        v-model="queryParams.code"
                        placeholder="请输入维修单号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="维修单类型" prop="billType">
                    <el-select v-model="queryParams.billType" placeholder="请选择维修单类型" clearable>
                      <el-option
                          v-for="dict in dict.type.beta_repaire_bill_type"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                      />
                    </el-select>
                  </el-form-item>
                  <el-form-item label="维修类型" prop="repairType">
                    <el-select v-model="queryParams.repairType" placeholder="请选择维修类型" clearable>
                      <el-option
                          v-for="dict in dict.type.beta_repaire_type"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                      />
                    </el-select>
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
                  <el-form-item label="客户联系人电话" prop="customerContractPhone">
                    <el-input
                        v-model="queryParams.customerContractPhone"
                        placeholder="请输入客户联系人电话"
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
                  <el-form-item label="派工审核状态" prop="dispatchApprovalStatus">
                    <el-select v-model="queryParams.dispatchApprovalStatus" placeholder="请选择派工审核状态" clearable>
                      <el-option
                          v-for="dict in dict.type.beta_repaire_dispatch_approval_status"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                      />
                    </el-select>
                  </el-form-item>
                  <el-form-item label="配件审核状态" prop="partApprovalStatus">
                    <el-select v-model="queryParams.partApprovalStatus" placeholder="请选择配件审核状态" clearable>
                      <el-option
                          v-for="dict in dict.type.beta_repaire_part_request_approval_status"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                      />
                    </el-select>
                  </el-form-item>
                  <el-form-item label="维修状态" prop="repairStatus">
                    <el-select v-model="queryParams.repairStatus" placeholder="请选择维修状态" clearable>
                      <el-option
                          v-for="dict in dict.type.beta_repaire_status"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                      />
                    </el-select>
                  </el-form-item>
                  <el-form-item label="维修金额" prop="repairAmount">
                    <el-input
                        v-model="queryParams.repairAmount"
                        placeholder="请输入维修金额"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="维修工程师编号" prop="repairEngineerId">
                    <el-input
                        v-model="queryParams.repairEngineerId"
                        placeholder="请输入维修工程师编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="维修工程师名称" prop="repairEngineerName">
                    <el-input
                        v-model="queryParams.repairEngineerName"
                        placeholder="请输入维修工程师名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="维修工程师联系方式" prop="repairEngineerContract">
                    <el-input
                        v-model="queryParams.repairEngineerContract"
                        placeholder="请输入维修工程师联系方式"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="是否保质期内" prop="isShelfLife">
                    <el-select v-model="queryParams.isShelfLife" placeholder="请选择是否保质期内" clearable>
                      <el-option
                          v-for="dict in dict.type.sys_int_yes_no"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                      />
                    </el-select>
                  </el-form-item>
                  <el-form-item label="是否收费" prop="isCharge">
                    <el-select v-model="queryParams.isCharge" placeholder="请选择是否收费" clearable>
                      <el-option
                          v-for="dict in dict.type.sys_int_yes_no"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                      />
                    </el-select>
                  </el-form-item>
                  <el-form-item label="是否延期付款" prop="isPostponePayment">
                    <el-select v-model="queryParams.isPostponePayment" placeholder="请选择是否延期付款" clearable>
                      <el-option
                          v-for="dict in dict.type.sys_int_yes_no"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                      />
                    </el-select>
                  </el-form-item>
                  <el-form-item label="故障类型" prop="faultType">
                    <el-input
                        v-model="queryParams.faultType"
                        placeholder="请输入故障类型"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="解决方案" prop="solveMethod">
                    <el-input
                        v-model="queryParams.solveMethod"
                        placeholder="请输入解决方案"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="报修时间">
                    <el-date-picker
                        v-model="dateRangeReportTime"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="维修时间">
                    <el-date-picker
                        v-model="dateRangeRepairTime"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="要求到达时间">
                    <el-date-picker
                        v-model="dateRangeRequireArriveTime"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="派工时间">
                    <el-date-picker
                        v-model="dateRangeDispatchTime"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="接单时间">
                    <el-date-picker
                        v-model="dateRangeReceiveTime"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="完成时间">
                    <el-date-picker
                        v-model="dateRangeFinishTime"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="验收时间">
                    <el-date-picker
                        v-model="dateRangeCheckTime"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="验收评分" prop="checkRate">
                    <el-input
                        v-model="queryParams.checkRate"
                        placeholder="请输入验收评分"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="付款信息" prop="paymentLog">
                    <el-input
                        v-model="queryParams.paymentLog"
                        placeholder="请输入付款信息"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="操作日志" prop="operationLog">
                    <el-input
                        v-model="queryParams.operationLog"
                        placeholder="请输入操作日志"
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
            v-hasPermi="['after:repaire_bill:add']"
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
            v-hasPermi="['after:repaire_bill:edit']"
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
            v-hasPermi="['after:repaire_bill:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['after:repaire_bill:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="repaire_billList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="故障单编号" align="center" prop="faultBillId" />
              <el-table-column label="故障单号" align="center" prop="faultBillCode" />
              <el-table-column label="维修单号" align="center" prop="code" />
              <el-table-column label="维修单类型" align="center" prop="billType">
                <template slot-scope="scope">
                      <dict-tag :options="dict.type.beta_repaire_bill_type" :value="scope.row.billType"/>
                </template>
              </el-table-column>
              <el-table-column label="维修类型" align="center" prop="repairType">
                <template slot-scope="scope">
                      <dict-tag :options="dict.type.beta_repaire_type" :value="scope.row.repairType"/>
                </template>
              </el-table-column>
              <el-table-column label="设备编号" align="center" prop="deviceId" />
              <el-table-column label="设备名称" align="center" prop="deviceName" />
              <el-table-column label="代理商编号" align="center" prop="agentId" />
              <el-table-column label="代理商名称" align="center" prop="agentName" />
              <el-table-column label="客户编号" align="center" prop="customerId" />
              <el-table-column label="客户名称" align="center" prop="customerName" />
              <el-table-column label="客户联系人" align="center" prop="customerContract" />
              <el-table-column label="客户联系人电话" align="center" prop="customerContractPhone" />
              <el-table-column label="项目编号" align="center" prop="projectId" />
              <el-table-column label="项目名称" align="center" prop="projectName" />
              <el-table-column label="派工审核状态" align="center" prop="dispatchApprovalStatus">
                <template slot-scope="scope">
                      <dict-tag :options="dict.type.beta_repaire_dispatch_approval_status" :value="scope.row.dispatchApprovalStatus"/>
                </template>
              </el-table-column>
              <el-table-column label="配件审核状态" align="center" prop="partApprovalStatus">
                <template slot-scope="scope">
                      <dict-tag :options="dict.type.beta_repaire_part_request_approval_status" :value="scope.row.partApprovalStatus"/>
                </template>
              </el-table-column>
              <el-table-column label="维修状态" align="center" prop="repairStatus">
                <template slot-scope="scope">
                      <dict-tag :options="dict.type.beta_repaire_status" :value="scope.row.repairStatus"/>
                </template>
              </el-table-column>
              <el-table-column label="维修金额" align="center" prop="repairAmount" />
              <el-table-column label="维修工程师编号" align="center" prop="repairEngineerId" />
              <el-table-column label="维修工程师名称" align="center" prop="repairEngineerName" />
              <el-table-column label="维修工程师联系方式" align="center" prop="repairEngineerContract" />
              <el-table-column label="是否保质期内" align="center" prop="isShelfLife">
                <template slot-scope="scope">
                      <dict-tag :options="dict.type.sys_int_yes_no" :value="scope.row.isShelfLife"/>
                </template>
              </el-table-column>
              <el-table-column label="是否收费" align="center" prop="isCharge">
                <template slot-scope="scope">
                      <dict-tag :options="dict.type.sys_int_yes_no" :value="scope.row.isCharge"/>
                </template>
              </el-table-column>
              <el-table-column label="是否延期付款" align="center" prop="isPostponePayment">
                <template slot-scope="scope">
                      <dict-tag :options="dict.type.sys_int_yes_no" :value="scope.row.isPostponePayment"/>
                </template>
              </el-table-column>
              <el-table-column label="故障类型" align="center" prop="faultType" />
              <el-table-column label="故障描述" align="center" prop="faultDescription" />
              <el-table-column label="故障图片" align="center" prop="faultImg" width="100">
                <template slot-scope="scope">
                  <image-preview :src="scope.row.faultImg" :width="50" :height="50"/>
                </template>
              </el-table-column>
              <el-table-column label="解决方案" align="center" prop="solveMethod" />
              <el-table-column label="解决图片" align="center" prop="solveImg" width="100">
                <template slot-scope="scope">
                  <image-preview :src="scope.row.solveImg" :width="50" :height="50"/>
                </template>
              </el-table-column>
              <el-table-column label="报修时间" align="center" prop="reportTime" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.reportTime, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="维修时间" align="center" prop="repairTime" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.repairTime, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="要求到达时间" align="center" prop="requireArriveTime" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.requireArriveTime, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="派工时间" align="center" prop="dispatchTime" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.dispatchTime, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="接单时间" align="center" prop="receiveTime" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.receiveTime, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="完成时间" align="center" prop="finishTime" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.finishTime, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="验收时间" align="center" prop="checkTime" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.checkTime, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="验收评分" align="center" prop="checkRate" />
              <el-table-column label="验收描述" align="center" prop="checkDescription" />
              <el-table-column label="验收书" align="center" prop="checkImg" width="100">
                <template slot-scope="scope">
                  <image-preview :src="scope.row.checkImg" :width="50" :height="50"/>
                </template>
              </el-table-column>
              <el-table-column label="验收签名" align="center" prop="checkSignImg" width="100">
                <template slot-scope="scope">
                  <image-preview :src="scope.row.checkSignImg" :width="50" :height="50"/>
                </template>
              </el-table-column>
              <el-table-column label="付款信息" align="center" prop="paymentLog" />
              <el-table-column label="操作日志" align="center" prop="operationLog" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['after:repaire_bill:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['after:repaire_bill:remove']"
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

    <!-- 添加或修改维修单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="故障单编号" prop="faultBillId">
                              <el-input v-model="form.faultBillId" placeholder="请输入故障单编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="故障单号" prop="faultBillCode">
                              <el-input v-model="form.faultBillCode" placeholder="请输入故障单号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="维修单号" prop="code">
                              <el-input v-model="form.code" placeholder="请输入维修单号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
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
                          <el-col :span="6">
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
                          <el-col :span="6">
                            <el-form-item label="设备编号" prop="deviceId">
                              <el-input v-model="form.deviceId" placeholder="请输入设备编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="设备名称" prop="deviceName">
                              <el-input v-model="form.deviceName" placeholder="请输入设备名称" />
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
                            <el-form-item label="客户联系人" prop="customerContract">
                              <el-input v-model="form.customerContract" placeholder="请输入客户联系人" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="客户联系人电话" prop="customerContractPhone">
                              <el-input v-model="form.customerContractPhone" placeholder="请输入客户联系人电话" />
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
                          <el-col :span="6">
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
                          <el-col :span="6">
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
                          <el-col :span="6">
                            <el-form-item label="维修金额" prop="repairAmount">
                              <el-input v-model="form.repairAmount" placeholder="请输入维修金额" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="维修工程师编号" prop="repairEngineerId">
                              <el-input v-model="form.repairEngineerId" placeholder="请输入维修工程师编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="维修工程师名称" prop="repairEngineerName">
                              <el-input v-model="form.repairEngineerName" placeholder="请输入维修工程师名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="维修工程师联系方式" prop="repairEngineerContract">
                              <el-input v-model="form.repairEngineerContract" placeholder="请输入维修工程师联系方式" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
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
                          <el-col :span="6">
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
                          <el-col :span="6">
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
                          <el-col :span="6">
                            <el-form-item label="故障类型" prop="faultType">
                              <el-input v-model="form.faultType" placeholder="请输入故障类型" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="故障描述" prop="faultDescription">
                              <el-input v-model="form.faultDescription" type="textarea" placeholder="请输入内容" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="故障图片" prop="faultImg">
                              <image-upload v-model="form.faultImg"/>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="解决方案" prop="solveMethod">
                              <el-input v-model="form.solveMethod" placeholder="请输入解决方案" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="解决图片" prop="solveImg">
                              <image-upload v-model="form.solveImg"/>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="报修时间" prop="reportTime">
                              <el-date-picker clearable
                                              v-model="form.reportTime"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择报修时间">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="维修时间" prop="repairTime">
                              <el-date-picker clearable
                                              v-model="form.repairTime"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择维修时间">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="要求到达时间" prop="requireArriveTime">
                              <el-date-picker clearable
                                              v-model="form.requireArriveTime"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择要求到达时间">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="派工时间" prop="dispatchTime">
                              <el-date-picker clearable
                                              v-model="form.dispatchTime"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择派工时间">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="接单时间" prop="receiveTime">
                              <el-date-picker clearable
                                              v-model="form.receiveTime"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择接单时间">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="完成时间" prop="finishTime">
                              <el-date-picker clearable
                                              v-model="form.finishTime"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择完成时间">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="验收时间" prop="checkTime">
                              <el-date-picker clearable
                                              v-model="form.checkTime"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择验收时间">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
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
                          <el-col :span="6">
                            <el-form-item label="付款信息" prop="paymentLog">
                              <el-input v-model="form.paymentLog" placeholder="请输入付款信息" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="操作日志" prop="operationLog">
                              <el-input v-model="form.operationLog" placeholder="请输入操作日志" />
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
  import { listRepaire_bill, getRepaire_bill, delRepaire_bill, addRepaire_bill, updateRepaire_bill } from "@/api/after/repaire_bill";

  export default {
    name: "Repaire_bill",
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
        dicts: ['sys_int_yes_no', 'beta_repaire_bill_type', 'beta_repaire_part_request_approval_status', 'beta_repaire_dispatch_approval_status', 'beta_repaire_status', 'beta_repaire_type'],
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
        // 操作日志时间范围
        dateRangeReportTime: [],
        // 操作日志时间范围
        dateRangeRepairTime: [],
        // 操作日志时间范围
        dateRangeRequireArriveTime: [],
        // 操作日志时间范围
        dateRangeDispatchTime: [],
        // 操作日志时间范围
        dateRangeReceiveTime: [],
        // 操作日志时间范围
        dateRangeFinishTime: [],
        // 操作日志时间范围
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
        // 表单参数
        form: {},
        // 表单校验
        rules: {
        }
      };
    },
    created() {
      this.getList();
    },
    methods: {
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
        this.resetForm("form");
      },
      /** 搜索按钮操作 */
      handleQuery() {
        this.queryParams.pageNum = 1;
        this.getList();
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
      /** 新增按钮操作 */
      handleAdd() {
        this.reset();
        this.open = true;
        this.title = "添加维修单";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getRepaire_bill(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改维修单";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              updateRepaire_bill(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addRepaire_bill(this.form).then(response => {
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
