<template>
  <div class="app-container">
    <el-form v-show="showSearch" ref="queryForm" :inline="true" :model="queryParams" label-width="68px" size="small">
      <el-form-item label="统计日期">
        <el-date-picker
          v-model="dateRangeStatisticDate"
          end-placeholder="结束日期"
          range-separator="-"
          start-placeholder="开始日期"
          style="width: 240px"
          type="daterange"
          value-format="yyyy-MM-dd"
        ></el-date-picker>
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
      <el-form-item label="设备编号" prop="deviceId">
        <el-input
          v-model="queryParams.deviceId"
          clearable
          placeholder="请输入设备编号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="设备名称" prop="deviceName">
        <el-input
          v-model="queryParams.deviceName"
          clearable
          placeholder="请输入设备名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="PDP露点峰值" prop="pdpMax">
        <el-input
          v-model="queryParams.pdpMax"
          clearable
          placeholder="请输入PDP露点峰值"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="PDP露点低值" prop="pdpMin">
        <el-input
          v-model="queryParams.pdpMin"
          clearable
          placeholder="请输入PDP露点低值"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="PDP露点平均值" prop="pdpAvg">
        <el-input
          v-model="queryParams.pdpAvg"
          clearable
          placeholder="请输入PDP露点平均值"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="流量峰值" prop="flowMax">
        <el-input
          v-model="queryParams.flowMax"
          clearable
          placeholder="请输入流量峰值"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="最小流量低值" prop="flowMin">
        <el-input
          v-model="queryParams.flowMin"
          clearable
          placeholder="请输入最小流量低值"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="流量平均值" prop="flowAvg">
        <el-input
          v-model="queryParams.flowAvg"
          clearable
          placeholder="请输入流量平均值"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="流量总量" prop="flowTotal">
        <el-input
          v-model="queryParams.flowTotal"
          clearable
          placeholder="请输入流量总量"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="用电量峰值" prop="powerMax">
        <el-input
          v-model="queryParams.powerMax"
          clearable
          placeholder="请输入用电量峰值"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="用电量低值" prop="powerMin">
        <el-input
          v-model="queryParams.powerMin"
          clearable
          placeholder="请输入用电量低值"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="用电量平均值" prop="powerAvg">
        <el-input
          v-model="queryParams.powerAvg"
          clearable
          placeholder="请输入用电量平均值"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="用电总量" prop="powerTotal">
        <el-input
          v-model="queryParams.powerTotal"
          clearable
          placeholder="请输入用电总量"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="进气温度峰值" prop="inAirTempMax">
        <el-input
          v-model="queryParams.inAirTempMax"
          clearable
          placeholder="请输入进气温度峰值"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="进气温度低值" prop="inAirTempMin">
        <el-input
          v-model="queryParams.inAirTempMin"
          clearable
          placeholder="请输入进气温度低值"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="进气温度平均值" prop="inAirTempAvg">
        <el-input
          v-model="queryParams.inAirTempAvg"
          clearable
          placeholder="请输入进气温度平均值"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="工作压力" prop="workPressure">
        <el-input
          v-model="queryParams.workPressure"
          clearable
          placeholder="请输入工作压力"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="工作压力峰值" prop="workPressureMax">
        <el-input
          v-model="queryParams.workPressureMax"
          clearable
          placeholder="请输入工作压力峰值"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="工作压力低值" prop="workPressureMin">
        <el-input
          v-model="queryParams.workPressureMin"
          clearable
          placeholder="请输入工作压力低值"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="工作压力平均值" prop="workPressureAvg">
        <el-input
          v-model="queryParams.workPressureAvg"
          clearable
          placeholder="请输入工作压力平均值"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button icon="el-icon-search" size="mini" type="primary" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:statistic_air_compress:add']"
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
          v-hasPermi="['business:statistic_air_compress:edit']"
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
          v-hasPermi="['business:statistic_air_compress:remove']"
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
          v-hasPermi="['business:statistic_air_compress:export']"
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

    <el-table v-loading="loading" :data="statistic_air_compressList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column align="center" type="selection" width="55"/>
      <el-table-column align="center" label="编号" prop="id"/>
      <el-table-column align="center" label="统计日期" prop="statisticDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.statisticDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="代理商编号" prop="agentId"/>
      <el-table-column align="center" label="代理商名称" prop="agentName"/>
      <el-table-column align="center" label="客户编号" prop="customerId"/>
      <el-table-column align="center" label="客户名称" prop="customerName"/>
      <el-table-column align="center" label="设备编号" prop="deviceId"/>
      <el-table-column align="center" label="设备名称" prop="deviceName"/>
      <el-table-column align="center" label="PDP露点峰值" prop="pdpMax"/>
      <el-table-column align="center" label="PDP露点低值" prop="pdpMin"/>
      <el-table-column align="center" label="PDP露点平均值" prop="pdpAvg"/>
      <el-table-column align="center" label="流量峰值" prop="flowMax"/>
      <el-table-column align="center" label="最小流量低值" prop="flowMin"/>
      <el-table-column align="center" label="流量平均值" prop="flowAvg"/>
      <el-table-column align="center" label="流量总量" prop="flowTotal"/>
      <el-table-column align="center" label="用电量峰值" prop="powerMax"/>
      <el-table-column align="center" label="用电量低值" prop="powerMin"/>
      <el-table-column align="center" label="用电量平均值" prop="powerAvg"/>
      <el-table-column align="center" label="用电总量" prop="powerTotal"/>
      <el-table-column align="center" label="进气温度峰值" prop="inAirTempMax"/>
      <el-table-column align="center" label="进气温度低值" prop="inAirTempMin"/>
      <el-table-column align="center" label="进气温度平均值" prop="inAirTempAvg"/>
      <el-table-column align="center" label="工作压力" prop="workPressure"/>
      <el-table-column align="center" label="工作压力峰值" prop="workPressureMax"/>
      <el-table-column align="center" label="工作压力低值" prop="workPressureMin"/>
      <el-table-column align="center" label="工作压力平均值" prop="workPressureAvg"/>
      <el-table-column align="center" class-name="small-padding fixed-width" label="操作">
        <template slot-scope="scope">
          <el-button
            v-hasPermi="['business:statistic_air_compress:edit']"
            icon="el-icon-edit"
            size="mini"
            type="text"
            @click="handleUpdate(scope.row)"
          >修改
          </el-button>
          <el-button
            v-hasPermi="['business:statistic_air_compress:remove']"
            icon="el-icon-delete"
            size="mini"
            type="text"
            @click="handleDelete(scope.row)"
          >删除
          </el-button>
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

    <!-- 添加或修改压缩空气能耗及质量统计报表对话框 -->
    <el-dialog :title="title" :visible.sync="open" append-to-body width="80vw">
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="统计日期" prop="statisticDate">
              <el-date-picker v-model="form.statisticDate"
                              clearable
                              placeholder="请选择统计日期"
                              type="date"
                              value-format="yyyy-MM-dd">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="代理商编号" prop="agentId">
              <el-input v-model="form.agentId" placeholder="请输入代理商编号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="代理商名称" prop="agentName">
              <el-input v-model="form.agentName" placeholder="请输入代理商名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="客户编号" prop="customerId">
              <el-input v-model="form.customerId" placeholder="请输入客户编号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="客户名称" prop="customerName">
              <el-input v-model="form.customerName" placeholder="请输入客户名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="设备编号" prop="deviceId">
              <el-input v-model="form.deviceId" placeholder="请输入设备编号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="设备名称" prop="deviceName">
              <el-input v-model="form.deviceName" placeholder="请输入设备名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="PDP露点峰值" prop="pdpMax">
              <el-input v-model="form.pdpMax" placeholder="请输入PDP露点峰值"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="PDP露点低值" prop="pdpMin">
              <el-input v-model="form.pdpMin" placeholder="请输入PDP露点低值"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="PDP露点平均值" prop="pdpAvg">
              <el-input v-model="form.pdpAvg" placeholder="请输入PDP露点平均值"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="流量峰值" prop="flowMax">
              <el-input v-model="form.flowMax" placeholder="请输入流量峰值"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="最小流量低值" prop="flowMin">
              <el-input v-model="form.flowMin" placeholder="请输入最小流量低值"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="流量平均值" prop="flowAvg">
              <el-input v-model="form.flowAvg" placeholder="请输入流量平均值"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="流量总量" prop="flowTotal">
              <el-input v-model="form.flowTotal" placeholder="请输入流量总量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="用电量峰值" prop="powerMax">
              <el-input v-model="form.powerMax" placeholder="请输入用电量峰值"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="用电量低值" prop="powerMin">
              <el-input v-model="form.powerMin" placeholder="请输入用电量低值"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="用电量平均值" prop="powerAvg">
              <el-input v-model="form.powerAvg" placeholder="请输入用电量平均值"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="用电总量" prop="powerTotal">
              <el-input v-model="form.powerTotal" placeholder="请输入用电总量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="进气温度峰值" prop="inAirTempMax">
              <el-input v-model="form.inAirTempMax" placeholder="请输入进气温度峰值"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="进气温度低值" prop="inAirTempMin">
              <el-input v-model="form.inAirTempMin" placeholder="请输入进气温度低值"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="进气温度平均值" prop="inAirTempAvg">
              <el-input v-model="form.inAirTempAvg" placeholder="请输入进气温度平均值"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="工作压力" prop="workPressure">
              <el-input v-model="form.workPressure" placeholder="请输入工作压力"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="工作压力峰值" prop="workPressureMax">
              <el-input v-model="form.workPressureMax" placeholder="请输入工作压力峰值"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="工作压力低值" prop="workPressureMin">
              <el-input v-model="form.workPressureMin" placeholder="请输入工作压力低值"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="工作压力平均值" prop="workPressureAvg">
              <el-input v-model="form.workPressureAvg" placeholder="请输入工作压力平均值"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="删除标志" prop="delFlag">
              <el-input v-model="form.delFlag" placeholder="请输入删除标志"/>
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
import {
  addStatistic_air_compress,
  delStatistic_air_compress,
  getStatistic_air_compress,
  listStatistic_air_compress,
  updateStatistic_air_compress
} from "@/api/business/statistic_air_compress";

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
      rules: {}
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
      this.$modal.confirm('是否确认删除压缩空气能耗及质量统计报表编号为"' + ids + '"的数据项？').then(function () {
        return delStatistic_air_compress(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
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
