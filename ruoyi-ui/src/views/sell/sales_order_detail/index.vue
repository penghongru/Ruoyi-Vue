<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="销售订单" prop="salesOrderId">
        <sale-order-select v-model="queryParams.salesOrderId"/>
      </el-form-item>
      <el-form-item label="集装箱" prop="shipPackageId">
        <container-select v-model="queryParams.shipPackageId"/>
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
          v-hasPermi="['sell:sales_order_detail:add']"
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
          v-hasPermi="['sell:sales_order_detail:edit']"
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
          v-hasPermi="['sell:sales_order_detail:remove']"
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
          v-hasPermi="['sell:sales_order_detail:export']"
        >导出
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleImport"
          v-hasPermi="['store:storage:add']"
        >导入
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="sales_order_detailList" @row-click="handleInfoDisplay"
              @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="销售订单" align="center" prop="salesOrderInfo.orderNum"/>
      <el-table-column label="集装箱" align="center" prop="shipPackageInfo.num"/>
      <el-table-column label="提货日期" align="center" prop="pickDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.pickDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="销售数量" align="center" prop="salesCount"/>
      <el-table-column label="销售单价" align="center" prop="salesUnitPrice"/>
      <el-table-column label="备注" align="center" prop="remark"/>
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />


    <!-- 销售订单详情信息对话框 -->
    <el-dialog :visible.sync="infoDisplay.open" width="60vw"
               append-to-body>
      <el-descriptions style="margin-top: 20px" title="销售订单详情信息" :column="4" border>
        <template slot="extra">
          <el-button type="primary" size="small" @click="handleContainerInfo(form)">集装箱</el-button>
          <el-button type="primary" size="small" @click="handleUpdate(form)">修改</el-button>
          <el-button type="primary" size="small" @click="handleDelete(form)">删除</el-button>
        </template>
        <el-descriptions-item label="销售订单">
          {{ checkParam(form.salesOrderInfo) ? '' : form.salesOrderInfo.orderNum }}
        </el-descriptions-item>
        <el-descriptions-item label="集装箱">
          {{ checkParam(form.shipPackageInfo) ? '' : form.shipPackageInfo.num }}
        </el-descriptions-item>
        <el-descriptions-item label="提货日期">
          {{ parseTime(form.pickDate, '{y}-{m}-{d}') }}
        </el-descriptions-item>
        <el-descriptions-item label="销售数量">
          {{ form.salesCount }}
        </el-descriptions-item>
        <el-descriptions-item label="销售单价">
          {{ form.salesUnitPrice }}
        </el-descriptions-item>
        <el-descriptions-item label="备注">
          {{ form.remark }}
        </el-descriptions-item>
      </el-descriptions>
      <el-descriptions style="margin-top: 20px" title="详情账本" :column="4" border>
        <el-descriptions-item label="采购成本">
          {{ parseNum(ledger.purchaseCost) }}
        </el-descriptions-item>
        <el-descriptions-item label="出库成本">
          {{ parseNum(ledger.outboundCost) }}
        </el-descriptions-item>
        <el-descriptions-item label="入库成本">
          {{ parseNum(ledger.storageCost) }}
        </el-descriptions-item>
        <el-descriptions-item label="运输成本(海运/陆运)">
          {{ parseNum(ledger.transportCost) }}
        </el-descriptions-item>
        <el-descriptions-item label="销售成本">
          {{ parseNum(ledger.salesCost) }}
        </el-descriptions-item>
        <el-descriptions-item label="销售货款">
          {{ parseNum(ledger.sales) }}
        </el-descriptions-item>
        <el-descriptions-item label="利润">
          {{ parseNum(ledger.profit) }}
        </el-descriptions-item>
      </el-descriptions>
    </el-dialog>

    <!-- 添加或修改销售订单详情对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="60vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="销售订单" prop="salesOrderId">
              <sale-order-select v-model="form.salesOrderId"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="集装箱" prop="shipPackageId">
              <container-select v-model="form.shipPackageId"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="提货日期" prop="pickDate">
              <el-date-picker clearable
                              v-model="form.pickDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择提货日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="销售数量" prop="salesCount">
              <el-input v-model="form.salesCount" placeholder="请输入销售数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="销售单价" prop="salesUnitPrice">
              <el-input v-model="form.salesUnitPrice" placeholder="请输入销售单价"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <el-dialog title="集装箱信息" :visible.sync="containerInfoDisplay.open" width="70vw" append-to-body>
      <container-info :data="containerInfoDisplay.data"/>
    </el-dialog>
    <!-- 导入对话框 -->
    <el-dialog title="入库单批量导入" :visible.sync="importDisplay.open" width="80vw" append-to-body>
      <div class="app-container">
        <el-row :gutter="20">
          <el-col :span="1.5">
            <el-button type="primary" plain @click="downloadTemplate">模版下载</el-button>
          </el-col>
          <el-col :span="6" :offset="0.5">
            <file-upload
              :is-import="true"
              @importFileAdd="analysisImport"
              v-model="importDisplay.importFile"
              :limit="1"
              :file-type="['xlsx']"
            />
          </el-col>
          <el-col :span="2" :offset="14">
            <el-button @click="handleImportToService">导入</el-button>
          </el-col>
          <el-col :span="24">
            <el-table :data="importDisplay.importStorageList">
              <el-table-column label="销售订单" align="center" prop="salesOrderId"/>
              <el-table-column label="集装箱" align="center" prop="shipPackageId"/>
              <el-table-column label="提货日期" align="center" prop="pickDate"/>
              <el-table-column label="销售数量" align="center" prop="salesCount"/>
              <el-table-column label="销售单价" align="center" prop="salesUnitPrice"/>
            </el-table>
          </el-col>
        </el-row>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  addSales_order_detail,
  delSales_order_detail,
  getSales_order_detail,
  getSales_order_detail_ledger,
  importInfo,
  listSales_order_detail,
  updateSales_order_detail
} from "@/api/sell/sales_order_detail";
import SaleOrderSelect from "@/components/SaleOrder/SaleOrderSelect.vue";
import ContainerSelect from "@/components/Container/ContainerSelect.vue";
import {checkParam, parseNum} from "../../../utils/ruoyi";
import ContainerInfo from "@/components/Container/ContainerInfo.vue";
import ContainerTable from "@/components/Container/ContainerTable.vue";
import {getPackage} from "@/api/transport/package";
import * as XLSX from "xlsx";

export default {
  components: {ContainerTable, ContainerInfo, ContainerSelect, SaleOrderSelect},
  props: {
    salesOrderId: null,
    shipPackageId: null,
    pickDate: null,
    salesCount: null,
    salesUnitPrice: null,
  },
  watch: {
    salesOrderId: {
      handler(newValue) {
        this.queryParams.salesOrderId = newValue;
        this.getList();
      }
    },
    shipPackageId: {
      handler(newValue) {
        this.queryParams.shipPackageId = newValue;
        this.getList();
      }
    },
    pickDate: {
      handler(newValue) {
        this.queryParams.pickDate = newValue;
        this.getList();
      }
    },
    salesCount: {
      handler(newValue) {
        this.queryParams.salesCount = newValue;
        this.getList();
      }
    },
    salesUnitPrice: {
      handler(newValue) {
        this.queryParams.salesUnitPrice = newValue;
        this.getList();
      }
    },
  },
  name: "Sales_order_detail_table",
  data() {
    return {
      importDisplay: {
        open: false,
        importFile: "",
        importStorageList: [],
      },
      ledger: {},
      containerInfoDisplay: {
        open: false,
        data: null,
      },
      // 信息弹窗
      infoDisplay: {
        open: false,
      },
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
      // 销售订单详情表格数据
      sales_order_detailList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        salesOrderId: this.salesOrderId,
        shipPackageId: this.shipPackageId,
        pickDate: this.pickDate,
        salesCount: this.salesCount,
        salesUnitPrice: this.salesUnitPrice,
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
    parseNum,
    checkParam,
    /** 查询销售订单详情列表 */
    getList() {
      this.loading = true;
      listSales_order_detail(this.queryParams).then(response => {
        this.sales_order_detailList = response.rows;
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
        id: this.id,
        salesOrderId: this.salesOrderId,
        shipPackageId: this.shipPackageId,
        pickDate: this.pickDate,
        salesCount: this.salesCount,
        salesUnitPrice: this.salesUnitPrice,
        remark: this.remark,
        createBy: this.createBy,
        createTime: this.createTime,
        updateBy: this.updateBy,
        updateTime: this.updateTime,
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
      this.title = "添加销售订单详情";
    },
    /** 行点击按钮操作 */
    handleInfoDisplay(row) {
      this.reset();
      const id = row.id || this.ids
      getSales_order_detail(id).then(response => {
        this.form = response.data;
        this.infoDisplay.open = true;
      });
      getSales_order_detail_ledger(id).then(response => {
        this.ledger = response.data;
      })
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.open = true;
      this.title = "修改销售订单详情";
    },
    handleContainerInfo(row) {
      getPackage(row.shipPackageId).then(res => {
        this.containerInfoDisplay.data = res.data;
        this.containerInfoDisplay.open = true;
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateSales_order_detail(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
              getSales_order_detail(this.form.id).then(response => {
                this.form = response.data;
              });
            });
          } else {
            addSales_order_detail(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除销售订单详情编号为"' + ids + '"的数据项？').then(function () {
        return delSales_order_detail(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
        this.infoDisplay.open = false;
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('sell/sales_order_detail/export', {
        ...this.queryParams
      }, `sales_order_detail_${new Date().getTime()}.xlsx`)
    },
    handleImport() {
      this.importDisplay.open = true;
    },
    analysisImport(file) {
      console.log(file)
      let fileReader = new FileReader();
      fileReader.onload = ev => {
        let data = ev.target.result;
        let workbook = XLSX.read(data, {
          type: "binary"
        });
        let datas = XLSX.utils.sheet_to_json(workbook.Sheets[workbook.SheetNames[0]]);
        console.log(datas);
        while (this.importDisplay.importStorageList.length > 0) {
          this.importDisplay.importStorageList.shift();
        }
        datas.forEach(item => {
          this.importDisplay.importStorageList.push({
            salesOrderId: item["销售订单"],
            shipPackageId: item["集装箱"],
            pickDate: item["提货日期"],
            salesCount: item["销售数量"],
            salesUnitPrice: item["销售单价"],
          })
        })
      }
      fileReader.readAsBinaryString(file)
      this.importDisplay.importFile = file.name
    },
    handleImportToService(){
      importInfo(this.importDisplay.importStorageList).then(res => {
        this.$modal.msgSuccess("导入成功");
        this.importDisplay.open=false;
        this.getList();
      })
    },
    downloadTemplate() {
      this.download('basic/template/download/sales', {}, `销售详情导入模版.xlsx`)
    }
  }
};
</script>
