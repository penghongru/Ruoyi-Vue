<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="工序单号" prop="code">
        <el-input
          v-model="queryParams.code"
          placeholder="请输入工序单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="生产单号" prop="productionOrderNo">
        <el-input
          v-model="queryParams.productionOrderNo"
          placeholder="请输入生产单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="生产工单工序编号" prop="processSerial">
        <el-input
          v-model="queryParams.processSerial"
          placeholder="请输入生产工单工序编号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="产品名称" prop="productName">
        <el-input
          v-model="queryParams.productName"
          placeholder="请输入产品名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="产品总量" prop="totalQuantity">
        <el-input
          v-model="queryParams.totalQuantity"
          placeholder="请输入产品总量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="生产中数量" prop="producingQuantity">
        <el-input
          v-model="queryParams.producingQuantity"
          placeholder="请输入生产中数量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="完成数量" prop="completedQuantity">
        <el-input
          v-model="queryParams.completedQuantity"
          placeholder="请输入完成数量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="开始日期" prop="startDate">
        <el-date-picker clearable
                        v-model="queryParams.startDate"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择开始日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="完成日期" prop="endDate">
        <el-date-picker clearable
                        v-model="queryParams.endDate"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择完成日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="接单人" prop="receiver">
        <el-input
          v-model="queryParams.receiver"
          placeholder="请输入接单人"
          clearable
          @keyup.enter.native="handleQuery"
        />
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
      <el-form-item label="暂停计时" prop="pauseTimer">
        <el-input
          v-model="queryParams.pauseTimer"
          placeholder="请输入暂停计时"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="是否完成确认" prop="isConfirmed">
        <el-input
          v-model="queryParams.isConfirmed"
          placeholder="请输入是否完成确认"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="面积" prop="area">
        <el-input
          v-model="queryParams.area"
          placeholder="请输入面积"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="单价" prop="unitPrice">
        <el-input
          v-model="queryParams.unitPrice"
          placeholder="请输入单价"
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
          v-hasPermi="['production:production_process:add']"
        >新增
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['production:production_process:edit']"
        >修改
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['production:production_process:remove']"
        >删除
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['production:production_process:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="production_processList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="编号" align="center" prop="id"/>
      <el-table-column label="工序单号" align="center" prop="code"/>
      <el-table-column label="状态" align="center" prop="status"/>
      <el-table-column label="工序类型" align="center" prop="processType"/>
      <el-table-column label="生产单号" align="center" prop="productionOrderNo"/>
      <el-table-column label="生产工单工序编号" align="center" prop="processSerial"/>
      <el-table-column label="产品名称" align="center" prop="productName"/>
      <el-table-column label="产品参数" align="center" prop="productParams"/>
      <el-table-column label="产品总量" align="center" prop="totalQuantity"/>
      <el-table-column label="生产中数量" align="center" prop="producingQuantity"/>
      <el-table-column label="完成数量" align="center" prop="completedQuantity"/>
      <el-table-column label="开始日期" align="center" prop="startDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.startDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="完成日期" align="center" prop="endDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.endDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="接单人" align="center" prop="receiver"/>
      <el-table-column label="接单时间" align="center" prop="receiveTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.receiveTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="转单信息" align="center" prop="transferInfo"/>
      <el-table-column label="暂停计时" align="center" prop="pauseTimer"/>
      <el-table-column label="是否完成确认" align="center" prop="isConfirmed"/>
      <el-table-column label="面积" align="center" prop="area"/>
      <el-table-column label="单价" align="center" prop="unitPrice"/>
      <el-table-column label="备注" align="center" prop="remark"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['production:production_process:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['production:production_process:remove']"
          >删除
          </el-button>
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

    <!-- 添加或修改生产工序对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="工序单号" prop="code">
              <el-input v-model="form.code" placeholder="请输入工序单号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="生产单号" prop="productionOrderNo">
              <el-input v-model="form.productionOrderNo" placeholder="请输入生产单号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="生产工单工序编号" prop="processSerial">
              <el-input v-model="form.processSerial" placeholder="请输入生产工单工序编号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="产品名称" prop="productName">
              <el-input v-model="form.productName" placeholder="请输入产品名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="产品参数" prop="productParams">
              <el-input v-model="form.productParams" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="产品总量" prop="totalQuantity">
              <el-input v-model="form.totalQuantity" placeholder="请输入产品总量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="生产中数量" prop="producingQuantity">
              <el-input v-model="form.producingQuantity" placeholder="请输入生产中数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="完成数量" prop="completedQuantity">
              <el-input v-model="form.completedQuantity" placeholder="请输入完成数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="开始日期" prop="startDate">
              <el-date-picker clearable
                              v-model="form.startDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择开始日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="完成日期" prop="endDate">
              <el-date-picker clearable
                              v-model="form.endDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择完成日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="接单人" prop="receiver">
              <el-input v-model="form.receiver" placeholder="请输入接单人"/>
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
          <el-col :span="24">
            <el-form-item label="转单信息" prop="transferInfo">
              <el-input v-model="form.transferInfo" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="暂停计时" prop="pauseTimer">
              <el-input v-model="form.pauseTimer" placeholder="请输入暂停计时"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="是否完成确认" prop="isConfirmed">
              <el-input v-model="form.isConfirmed" placeholder="请输入是否完成确认"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="面积" prop="area">
              <el-input v-model="form.area" placeholder="请输入面积"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="单价" prop="unitPrice">
              <el-input v-model="form.unitPrice" placeholder="请输入单价"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注">
              <editor v-model="form.remark" :min-height="192"/>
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
  listProduction_process,
  getProduction_process,
  delProduction_process,
  addProduction_process,
  updateProduction_process
} from "@/api/production/production_process";

export default {
  name: "Production_process",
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
      // 生产工序表格数据
      production_processList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 备注时间范围
      dateRangeReceiveTime: [],
      // 备注时间范围
      dateRangeCreateTime: [],
      // 备注时间范围
      dateRangeUpdateTime: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        code: null,
        status: null,
        processType: null,
        productionOrderNo: null,
        processSerial: null,
        productName: null,
        productParams: null,
        totalQuantity: null,
        producingQuantity: null,
        completedQuantity: null,
        startDate: null,
        endDate: null,
        receiver: null,
        receiveTime: null,
        transferInfo: null,
        pauseTimer: null,
        isConfirmed: null,
        area: null,
        unitPrice: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        delFlag: [
          {required: true, message: "删除标记不能为空", trigger: "blur"}
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询生产工序列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.dateRangeReceiveTime && '' != this.dateRangeReceiveTime) {
        this.queryParams.params["beginReceiveTime"] = this.dateRangeReceiveTime[0];
        this.queryParams.params["endReceiveTime"] = this.dateRangeReceiveTime[1];
      }
      if (null != this.dateRangeCreateTime && '' != this.dateRangeCreateTime) {
        this.queryParams.params["beginCreateTime"] = this.dateRangeCreateTime[0];
        this.queryParams.params["endCreateTime"] = this.dateRangeCreateTime[1];
      }
      if (null != this.dateRangeUpdateTime && '' != this.dateRangeUpdateTime) {
        this.queryParams.params["beginUpdateTime"] = this.dateRangeUpdateTime[0];
        this.queryParams.params["endUpdateTime"] = this.dateRangeUpdateTime[1];
      }
      listProduction_process(this.queryParams).then(response => {
        this.production_processList = response.rows;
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
        status: null,
        processType: null,
        productionOrderNo: null,
        processSerial: null,
        productName: null,
        productParams: null,
        totalQuantity: null,
        producingQuantity: null,
        completedQuantity: null,
        startDate: null,
        endDate: null,
        receiver: null,
        receiveTime: null,
        transferInfo: null,
        pauseTimer: null,
        isConfirmed: null,
        area: null,
        unitPrice: null,
        remark: null,
        metadata: null,
        tenantId: null,
        version: null,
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
      this.dateRangeReceiveTime = [];
      this.dateRangeCreateTime = [];
      this.dateRangeUpdateTime = [];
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
      this.title = "添加生产工序";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getProduction_process(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改生产工序";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateProduction_process(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addProduction_process(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除生产工序编号为"' + ids + '"的数据项？').then(function () {
        return delProduction_process(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('production/production_process/export', {
        ...this.queryParams
      }, `production_process_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
