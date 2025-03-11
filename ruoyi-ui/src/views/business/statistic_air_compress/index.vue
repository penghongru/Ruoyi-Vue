<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="统计日期">
                    <el-date-picker
                        v-model="dateRangeStatisticDate"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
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
                  <el-form-item label="PDP露点峰值" prop="pdpMax">
                    <el-input
                        v-model="queryParams.pdpMax"
                        placeholder="请输入PDP露点峰值"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="PDP露点低值" prop="pdpMin">
                    <el-input
                        v-model="queryParams.pdpMin"
                        placeholder="请输入PDP露点低值"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="PDP露点平均值" prop="pdpAvg">
                    <el-input
                        v-model="queryParams.pdpAvg"
                        placeholder="请输入PDP露点平均值"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="流量峰值" prop="flowMax">
                    <el-input
                        v-model="queryParams.flowMax"
                        placeholder="请输入流量峰值"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="最小流量低值" prop="flowMin">
                    <el-input
                        v-model="queryParams.flowMin"
                        placeholder="请输入最小流量低值"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="流量平均值" prop="flowAvg">
                    <el-input
                        v-model="queryParams.flowAvg"
                        placeholder="请输入流量平均值"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="流量总量" prop="flowTotal">
                    <el-input
                        v-model="queryParams.flowTotal"
                        placeholder="请输入流量总量"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="用电量峰值" prop="powerMax">
                    <el-input
                        v-model="queryParams.powerMax"
                        placeholder="请输入用电量峰值"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="用电量低值" prop="powerMin">
                    <el-input
                        v-model="queryParams.powerMin"
                        placeholder="请输入用电量低值"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="用电量平均值" prop="powerAvg">
                    <el-input
                        v-model="queryParams.powerAvg"
                        placeholder="请输入用电量平均值"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="用电总量" prop="powerTotal">
                    <el-input
                        v-model="queryParams.powerTotal"
                        placeholder="请输入用电总量"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="进气温度峰值" prop="inAirTempMax">
                    <el-input
                        v-model="queryParams.inAirTempMax"
                        placeholder="请输入进气温度峰值"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="进气温度低值" prop="inAirTempMin">
                    <el-input
                        v-model="queryParams.inAirTempMin"
                        placeholder="请输入进气温度低值"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="进气温度平均值" prop="inAirTempAvg">
                    <el-input
                        v-model="queryParams.inAirTempAvg"
                        placeholder="请输入进气温度平均值"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="工作压力" prop="workPressure">
                    <el-input
                        v-model="queryParams.workPressure"
                        placeholder="请输入工作压力"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="工作压力峰值" prop="workPressureMax">
                    <el-input
                        v-model="queryParams.workPressureMax"
                        placeholder="请输入工作压力峰值"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="工作压力低值" prop="workPressureMin">
                    <el-input
                        v-model="queryParams.workPressureMin"
                        placeholder="请输入工作压力低值"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="工作压力平均值" prop="workPressureAvg">
                    <el-input
                        v-model="queryParams.workPressureAvg"
                        placeholder="请输入工作压力平均值"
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
            v-hasPermi="['business:statistic_air_compress:add']"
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
            v-hasPermi="['business:statistic_air_compress:edit']"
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
            v-hasPermi="['business:statistic_air_compress:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['business:statistic_air_compress:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="statistic_air_compressList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="统计日期" align="center" prop="statisticDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.statisticDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="代理商编号" align="center" prop="agentId" />
              <el-table-column label="代理商名称" align="center" prop="agentName" />
              <el-table-column label="客户编号" align="center" prop="customerId" />
              <el-table-column label="客户名称" align="center" prop="customerName" />
              <el-table-column label="设备编号" align="center" prop="deviceId" />
              <el-table-column label="设备名称" align="center" prop="deviceName" />
              <el-table-column label="PDP露点峰值" align="center" prop="pdpMax" />
              <el-table-column label="PDP露点低值" align="center" prop="pdpMin" />
              <el-table-column label="PDP露点平均值" align="center" prop="pdpAvg" />
              <el-table-column label="流量峰值" align="center" prop="flowMax" />
              <el-table-column label="最小流量低值" align="center" prop="flowMin" />
              <el-table-column label="流量平均值" align="center" prop="flowAvg" />
              <el-table-column label="流量总量" align="center" prop="flowTotal" />
              <el-table-column label="用电量峰值" align="center" prop="powerMax" />
              <el-table-column label="用电量低值" align="center" prop="powerMin" />
              <el-table-column label="用电量平均值" align="center" prop="powerAvg" />
              <el-table-column label="用电总量" align="center" prop="powerTotal" />
              <el-table-column label="进气温度峰值" align="center" prop="inAirTempMax" />
              <el-table-column label="进气温度低值" align="center" prop="inAirTempMin" />
              <el-table-column label="进气温度平均值" align="center" prop="inAirTempAvg" />
              <el-table-column label="工作压力" align="center" prop="workPressure" />
              <el-table-column label="工作压力峰值" align="center" prop="workPressureMax" />
              <el-table-column label="工作压力低值" align="center" prop="workPressureMin" />
              <el-table-column label="工作压力平均值" align="center" prop="workPressureAvg" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['business:statistic_air_compress:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['business:statistic_air_compress:remove']"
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

    <!-- 添加或修改压缩空气能耗及质量统计报表对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="统计日期" prop="statisticDate">
                              <el-date-picker clearable
                                              v-model="form.statisticDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择统计日期">
                              </el-date-picker>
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
                            <el-form-item label="PDP露点峰值" prop="pdpMax">
                              <el-input v-model="form.pdpMax" placeholder="请输入PDP露点峰值" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="PDP露点低值" prop="pdpMin">
                              <el-input v-model="form.pdpMin" placeholder="请输入PDP露点低值" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="PDP露点平均值" prop="pdpAvg">
                              <el-input v-model="form.pdpAvg" placeholder="请输入PDP露点平均值" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="流量峰值" prop="flowMax">
                              <el-input v-model="form.flowMax" placeholder="请输入流量峰值" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="最小流量低值" prop="flowMin">
                              <el-input v-model="form.flowMin" placeholder="请输入最小流量低值" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="流量平均值" prop="flowAvg">
                              <el-input v-model="form.flowAvg" placeholder="请输入流量平均值" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="流量总量" prop="flowTotal">
                              <el-input v-model="form.flowTotal" placeholder="请输入流量总量" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="用电量峰值" prop="powerMax">
                              <el-input v-model="form.powerMax" placeholder="请输入用电量峰值" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="用电量低值" prop="powerMin">
                              <el-input v-model="form.powerMin" placeholder="请输入用电量低值" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="用电量平均值" prop="powerAvg">
                              <el-input v-model="form.powerAvg" placeholder="请输入用电量平均值" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="用电总量" prop="powerTotal">
                              <el-input v-model="form.powerTotal" placeholder="请输入用电总量" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="进气温度峰值" prop="inAirTempMax">
                              <el-input v-model="form.inAirTempMax" placeholder="请输入进气温度峰值" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="进气温度低值" prop="inAirTempMin">
                              <el-input v-model="form.inAirTempMin" placeholder="请输入进气温度低值" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="进气温度平均值" prop="inAirTempAvg">
                              <el-input v-model="form.inAirTempAvg" placeholder="请输入进气温度平均值" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="工作压力" prop="workPressure">
                              <el-input v-model="form.workPressure" placeholder="请输入工作压力" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="工作压力峰值" prop="workPressureMax">
                              <el-input v-model="form.workPressureMax" placeholder="请输入工作压力峰值" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="工作压力低值" prop="workPressureMin">
                              <el-input v-model="form.workPressureMin" placeholder="请输入工作压力低值" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="工作压力平均值" prop="workPressureAvg">
                              <el-input v-model="form.workPressureAvg" placeholder="请输入工作压力平均值" />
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
  import { listStatistic_air_compress, getStatistic_air_compress, delStatistic_air_compress, addStatistic_air_compress, updateStatistic_air_compress } from "@/api/business/statistic_air_compress";

  export default {
    name: "Statistic_air_compress",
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
        // 压缩空气能耗及质量统计报表表格数据
        statistic_air_compressList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 删除标志时间范围
        dateRangeStatisticDate: [],
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        statisticDate: null,
                        agentId: null,
                        agentName: null,
                        customerId: null,
                        customerName: null,
                        deviceId: null,
                        deviceName: null,
                        pdpMax: null,
                        pdpMin: null,
                        pdpAvg: null,
                        flowMax: null,
                        flowMin: null,
                        flowAvg: null,
                        flowTotal: null,
                        powerMax: null,
                        powerMin: null,
                        powerAvg: null,
                        powerTotal: null,
                        inAirTempMax: null,
                        inAirTempMin: null,
                        inAirTempAvg: null,
                        workPressure: null,
                        workPressureMax: null,
                        workPressureMin: null,
                        workPressureAvg: null,
        },
        // 表单参数
        form: {},
        // 表单校验
        rules: {
                        statisticDate: [
                    { required: true, message: "统计日期不能为空", trigger: "blur" }
                  ],
                        agentId: [
                    { required: true, message: "代理商编号不能为空", trigger: "blur" }
                  ],
                        agentName: [
                    { required: true, message: "代理商名称不能为空", trigger: "blur" }
                  ],
                        customerId: [
                    { required: true, message: "客户编号不能为空", trigger: "blur" }
                  ],
                        customerName: [
                    { required: true, message: "客户名称不能为空", trigger: "blur" }
                  ],
                        deviceId: [
                    { required: true, message: "设备编号不能为空", trigger: "blur" }
                  ],
                        deviceName: [
                    { required: true, message: "设备名称不能为空", trigger: "blur" }
                  ],
                        pdpMax: [
                    { required: true, message: "PDP露点峰值不能为空", trigger: "blur" }
                  ],
                        pdpMin: [
                    { required: true, message: "PDP露点低值不能为空", trigger: "blur" }
                  ],
                        pdpAvg: [
                    { required: true, message: "PDP露点平均值不能为空", trigger: "blur" }
                  ],
                        flowMax: [
                    { required: true, message: "流量峰值不能为空", trigger: "blur" }
                  ],
                        flowMin: [
                    { required: true, message: "最小流量低值不能为空", trigger: "blur" }
                  ],
                        flowAvg: [
                    { required: true, message: "流量平均值不能为空", trigger: "blur" }
                  ],
                        flowTotal: [
                    { required: true, message: "流量总量不能为空", trigger: "blur" }
                  ],
                        powerMax: [
                    { required: true, message: "用电量峰值不能为空", trigger: "blur" }
                  ],
                        powerMin: [
                    { required: true, message: "用电量低值不能为空", trigger: "blur" }
                  ],
                        powerAvg: [
                    { required: true, message: "用电量平均值不能为空", trigger: "blur" }
                  ],
                        powerTotal: [
                    { required: true, message: "用电总量不能为空", trigger: "blur" }
                  ],
                        inAirTempMax: [
                    { required: true, message: "进气温度峰值不能为空", trigger: "blur" }
                  ],
                        inAirTempMin: [
                    { required: true, message: "进气温度低值不能为空", trigger: "blur" }
                  ],
                        inAirTempAvg: [
                    { required: true, message: "进气温度平均值不能为空", trigger: "blur" }
                  ],
                        workPressure: [
                    { required: true, message: "工作压力不能为空", trigger: "blur" }
                  ],
                        workPressureMax: [
                    { required: true, message: "工作压力峰值不能为空", trigger: "blur" }
                  ],
                        workPressureMin: [
                    { required: true, message: "工作压力低值不能为空", trigger: "blur" }
                  ],
                        workPressureAvg: [
                    { required: true, message: "工作压力平均值不能为空", trigger: "blur" }
                  ],
        }
      };
    },
    created() {
      this.getList();
    },
    methods: {
      /** 查询压缩空气能耗及质量统计报表列表 */
      getList() {
        this.loading = true;
        this.queryParams.params = {};
        if (null != this.dateRangeStatisticDate && '' != this.dateRangeStatisticDate) {
          this.queryParams.params["beginStatisticDate"] = this.dateRangeStatisticDate[0];
          this.queryParams.params["endStatisticDate"] = this.dateRangeStatisticDate[1];
        }
        listStatistic_air_compress(this.queryParams).then(response => {
          this.statistic_air_compressList = response.rows;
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
                        statisticDate: null,
                        agentId: null,
                        agentName: null,
                        customerId: null,
                        customerName: null,
                        deviceId: null,
                        deviceName: null,
                        pdpMax: null,
                        pdpMin: null,
                        pdpAvg: null,
                        flowMax: null,
                        flowMin: null,
                        flowAvg: null,
                        flowTotal: null,
                        powerMax: null,
                        powerMin: null,
                        powerAvg: null,
                        powerTotal: null,
                        inAirTempMax: null,
                        inAirTempMin: null,
                        inAirTempAvg: null,
                        workPressure: null,
                        workPressureMax: null,
                        workPressureMin: null,
                        workPressureAvg: null,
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
        this.dateRangeStatisticDate = [];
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
        this.title = "添加压缩空气能耗及质量统计报表";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getStatistic_air_compress(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改压缩空气能耗及质量统计报表";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              updateStatistic_air_compress(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addStatistic_air_compress(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除压缩空气能耗及质量统计报表编号为"' + ids + '"的数据项？').then(function() {
          return delStatistic_air_compress(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('business/statistic_air_compress/export', {
      ...this.queryParams
    }, `statistic_air_compress_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
