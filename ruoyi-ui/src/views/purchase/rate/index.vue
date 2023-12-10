<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="采购单id" prop="orderId">
        <el-input
          v-model="queryParams.orderId"
          placeholder="请输入采购单id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="评分日期">
        <el-date-picker
          v-model="daterangeRateDate"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="评价" prop="evaluate">
        <el-input
          v-model="queryParams.evaluate"
          placeholder="请输入评价"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="评价人id" prop="evaluateUserId">
        <el-input
          v-model="queryParams.evaluateUserId"
          placeholder="请输入评价人id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="货物质量评分" prop="productQualityRate">
        <el-input
          v-model="queryParams.productQualityRate"
          placeholder="请输入货物质量评分"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="装箱设备评分" prop="packageDeviceRate">
        <el-input
          v-model="queryParams.packageDeviceRate"
          placeholder="请输入装箱设备评分"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="装箱速度评分" prop="packageSpeedRate">
        <el-input
          v-model="queryParams.packageSpeedRate"
          placeholder="请输入装箱速度评分"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="装货人员配合程度评分" prop="loaderCoordinateRate">
        <el-input
          v-model="queryParams.loaderCoordinateRate"
          placeholder="请输入装货人员配合程度评分"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="装货诚信度评分" prop="loadCreditRate">
        <el-input
          v-model="queryParams.loadCreditRate"
          placeholder="请输入装货诚信度评分"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="监装业务人员食宿" prop="monitorRemunerationRate">
        <el-input
          v-model="queryParams.monitorRemunerationRate"
          placeholder="请输入监装业务人员食宿"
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
          v-hasPermi="['purchase:rate:add']"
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
          v-hasPermi="['purchase:rate:edit']"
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
          v-hasPermi="['purchase:rate:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['purchase:rate:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="rateList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="主键id" align="center" prop="id" />
      <el-table-column label="采购单id" align="center" prop="orderId" />
      <el-table-column label="评分日期" align="center" prop="rateDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.rateDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="评价" align="center" prop="evaluate" />
      <el-table-column label="评价人id" align="center" prop="evaluateUserId" />
      <el-table-column label="货物质量评分" align="center" prop="productQualityRate" />
      <el-table-column label="装箱设备评分" align="center" prop="packageDeviceRate" />
      <el-table-column label="装箱速度评分" align="center" prop="packageSpeedRate" />
      <el-table-column label="装货人员配合程度评分" align="center" prop="loaderCoordinateRate" />
      <el-table-column label="装货诚信度评分" align="center" prop="loadCreditRate" />
      <el-table-column label="监装业务人员食宿" align="center" prop="monitorRemunerationRate" />
      <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['purchase:rate:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['purchase:rate:remove']"
          >删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改采购评分对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="采购单id" prop="orderId">
          <el-input v-model="form.orderId" placeholder="请输入采购单id" />
        </el-form-item>
        <el-form-item label="评分日期" prop="rateDate">
          <el-date-picker clearable
            v-model="form.rateDate"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择评分日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="评价" prop="evaluate">
          <el-input v-model="form.evaluate" placeholder="请输入评价" />
        </el-form-item>
        <el-form-item label="评价人id" prop="evaluateUserId">
          <el-input v-model="form.evaluateUserId" placeholder="请输入评价人id" />
        </el-form-item>
        <el-form-item label="货物质量评分" prop="productQualityRate">
          <el-input v-model="form.productQualityRate" placeholder="请输入货物质量评分" />
        </el-form-item>
        <el-form-item label="装箱设备评分" prop="packageDeviceRate">
          <el-input v-model="form.packageDeviceRate" placeholder="请输入装箱设备评分" />
        </el-form-item>
        <el-form-item label="装箱速度评分" prop="packageSpeedRate">
          <el-input v-model="form.packageSpeedRate" placeholder="请输入装箱速度评分" />
        </el-form-item>
        <el-form-item label="装货人员配合程度评分" prop="loaderCoordinateRate">
          <el-input v-model="form.loaderCoordinateRate" placeholder="请输入装货人员配合程度评分" />
        </el-form-item>
        <el-form-item label="装货诚信度评分" prop="loadCreditRate">
          <el-input v-model="form.loadCreditRate" placeholder="请输入装货诚信度评分" />
        </el-form-item>
        <el-form-item label="监装业务人员食宿" prop="monitorRemunerationRate">
          <el-input v-model="form.monitorRemunerationRate" placeholder="请输入监装业务人员食宿" />
        </el-form-item>
        <el-form-item label="备注">
          <editor v-model="form.remark" :min-height="192"/>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listRate, getRate, delRate, addRate, updateRate } from "@/api/purchase/rate";

export default {
  name: "Rate",
  data() {
    return {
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
      // 采购评分表格数据
      rateList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 备注时间范围
      daterangeRateDate: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        orderId: null,
        rateDate: null,
        evaluate: null,
        evaluateUserId: null,
        productQualityRate: null,
        packageDeviceRate: null,
        packageSpeedRate: null,
        loaderCoordinateRate: null,
        loadCreditRate: null,
        monitorRemunerationRate: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        orderId: [
          { required: true, message: "采购单id不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询采购评分列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.daterangeRateDate && '' != this.daterangeRateDate) {
        this.queryParams.params["beginRateDate"] = this.daterangeRateDate[0];
        this.queryParams.params["endRateDate"] = this.daterangeRateDate[1];
      }
      listRate(this.queryParams).then(response => {
        this.rateList = response.rows;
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
        orderId: null,
        rateDate: null,
        evaluate: null,
        evaluateUserId: null,
        productQualityRate: null,
        packageDeviceRate: null,
        packageSpeedRate: null,
        loaderCoordinateRate: null,
        loadCreditRate: null,
        monitorRemunerationRate: null,
        remark: null,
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
      this.daterangeRateDate = [];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加采购评分";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getRate(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改采购评分";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateRate(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addRate(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除采购评分编号为"' + ids + '"的数据项？').then(function() {
        return delRate(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('purchase/rate/export', {
        ...this.queryParams
      }, `rate_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
