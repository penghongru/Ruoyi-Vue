<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item v-if="!dialog" label="采购单" prop="orderId">
        <purchase-order-select v-model="queryParams.orderId"/>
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
      <el-form-item label="评价人" prop="evaluateUserId">
        <user-select v-model="queryParams.evaluateUserId"/>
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
          v-hasPermi="['purchase:rate:edit']"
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
          v-hasPermi="['purchase:rate:remove']"
        >删除
        </el-button>
      </el-col>
      <el-col :span="1.5" v-if="false">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['purchase:rate:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="rateList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="采购单" align="center" prop="purchaseOrderInfo.orderNum"/>
      <el-table-column label="供应商" align="center" prop="purchaseOrderInfo.supplierInfo.name"/>
      <el-table-column label="货物质量评分" align="center" prop="productQualityRate">
        <template v-slot="scope">
          <el-rate
            style="margin-top: 10px"
            disabled
            v-model="scope.row.productQualityRate"
            :colors="['#99A9BF', '#F7BA2A', '#FF9900']">
          </el-rate>
        </template>
      </el-table-column>
      <el-table-column label="装箱设备评分" align="center" prop="packageDeviceRate">
        <template v-slot="scope">
          <el-rate
            style="margin-top: 10px"
            disabled
            v-model="scope.row.packageDeviceRate"
            :colors="['#99A9BF', '#F7BA2A', '#FF9900']">
          </el-rate>
        </template>
      </el-table-column>
      <el-table-column label="装箱速度评分" align="center" prop="packageSpeedRate">
        <template v-slot="scope">
          <el-rate
            style="margin-top: 10px"
            disabled
            v-model="scope.row.packageSpeedRate"
            :colors="['#99A9BF', '#F7BA2A', '#FF9900']">
          </el-rate>
        </template>
      </el-table-column>
      <el-table-column label="装货人员配合程度评分" align="center" prop="loaderCoordinateRate">
        <template v-slot="scope">
          <el-rate
            style="margin-top: 10px"
            disabled
            v-model="scope.row.loaderCoordinateRate"
            :colors="['#99A9BF', '#F7BA2A', '#FF9900']">
          </el-rate>
        </template>
      </el-table-column>
      <el-table-column label="装货诚信度评分" align="center" prop="loadCreditRate">
        <template v-slot="scope">
          <el-rate
            style="margin-top: 10px"
            disabled
            v-model="scope.row.loadCreditRate"
            :colors="['#99A9BF', '#F7BA2A', '#FF9900']">
          </el-rate>
        </template>
      </el-table-column>
      <el-table-column label="监装业务人员食宿" align="center" prop="monitorRemunerationRate">
        <template v-slot="scope">
          <el-rate
            style="margin-top: 10px"
            disabled
            v-model="scope.row.monitorRemunerationRate"
            :colors="['#99A9BF', '#F7BA2A', '#FF9900']">
          </el-rate>
        </template>
      </el-table-column>
      <el-table-column label="综合" align="center" prop="overallRate">
        <template v-slot="scope">
          <el-rate
            style="margin-top: 10px"
            disabled
            v-model="scope.row.overallRate"
            :colors="['#99A9BF', '#F7BA2A', '#FF9900']">
          </el-rate>
        </template>
      </el-table-column>
      <el-table-column label="评价" align="center" prop="evaluate"/>
      <el-table-column label="评价人" align="center" prop="evaluateInfo.userName"/>
      <el-table-column label="评分日期" align="center" prop="rateDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.rateDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" fixed="right">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['purchase:rate:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['purchase:rate:remove']"
          >删除
          </el-button>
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
    <el-dialog :title="title" :visible.sync="open" width="60vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="140px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="采购单" prop="orderId">
              <purchase-order-select v-model="form.orderId" :disable="dialog"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="评分日期" prop="rateDate">
              <el-date-picker clearable
                              v-model="form.rateDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择评分日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="评价" prop="evaluate">
              <el-input v-model="form.evaluate" placeholder="请输入评价"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="评价人" prop="evaluateUserId">
              <user-select v-model="form.evaluateUserId"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="货物质量" prop="productQualityRate">
              <el-rate
                style="margin-top: 10px"
                v-model="form.productQualityRate"
                :colors="['#99A9BF', '#F7BA2A', '#FF9900']">
              </el-rate>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="装箱设备" prop="packageDeviceRate">
              <el-rate
                style="margin-top: 10px"
                v-model="form.packageDeviceRate"
                :colors="['#99A9BF', '#F7BA2A', '#FF9900']">
              </el-rate>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="装箱速度" prop="packageSpeedRate">
              <el-rate
                style="margin-top: 10px"
                v-model="form.packageSpeedRate"
                :colors="['#99A9BF', '#F7BA2A', '#FF9900']">
              </el-rate>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="装货人员配合程度" prop="loaderCoordinateRate">
              <el-rate
                style="margin-top: 10px"
                v-model="form.loaderCoordinateRate"
                :colors="['#99A9BF', '#F7BA2A', '#FF9900']">
              </el-rate>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="装货诚信度" prop="loadCreditRate">
              <el-rate
                style="margin-top: 10px"
                v-model="form.loadCreditRate"
                :colors="['#99A9BF', '#F7BA2A', '#FF9900']">
              </el-rate>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="监装业务人员食宿" prop="monitorRemunerationRate">
              <el-rate
                style="margin-top: 10px"
                v-model="form.monitorRemunerationRate"
                :colors="['#99A9BF', '#F7BA2A', '#FF9900']">
              </el-rate>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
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
import {listRate, getRate, delRate, addRate, updateRate} from "@/api/purchase/rate";
import PurchaseOrderSelect from "@/components/PurchaseOrder/PurchaseOrderSelect.vue";
import UserSelect from "@/components/SysUser/UserSelect.vue";

export default {
  props: {
    value: {
      type: Number
    },
    dialog: {
      type: Boolean,
      default: false,
    }
  },
  watch: {
    value: {
      handler(newValue) {
        this.queryParams.orderId = newValue;
        this.getList();
      }
    },
  },
  components: {UserSelect, PurchaseOrderSelect},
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
        orderId: this.dialog ? this.value : null,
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
          {required: true, message: "采购单id不能为空", trigger: "blur"}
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
        orderId: this.dialog ? this.value : null,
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
      this.single = selection.length !== 1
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
      this.$modal.confirm('是否确认删除采购评分编号为"' + ids + '"的数据项？').then(function () {
        return delRate(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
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
