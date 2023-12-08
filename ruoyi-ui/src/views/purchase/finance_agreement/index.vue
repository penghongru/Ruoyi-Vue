<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="合同号" prop="agreementNum">
        <el-input
          v-model="queryParams.agreementNum"
          placeholder="请输入合同号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="融资公司" prop="financeCompanyId">
        <finance-unit-select v-model="queryParams.financeCompanyId"/>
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
          v-hasPermi="['purchase:finance_agreement:add']"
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
          v-hasPermi="['purchase:finance_agreement:edit']"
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
          v-hasPermi="['purchase:finance_agreement:remove']"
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
          v-hasPermi="['purchase:finance_agreement:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="finance_agreementList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="协议号" align="center" prop="protocolNum" />
      <el-table-column label="合同号" align="center" prop="agreementNum">
        <template slot-scope="scope">
          <div style="color: #4AB7BD;cursor: pointer" @click="displayFinanceAgreementInfo(scope.row)">
            {{ scope.row.agreementNum }}
          </div>
        </template>
      </el-table-column>
      <el-table-column label="融资公司" align="center" prop="financeUnitInfo.name"/>
      <el-table-column label="付款委托到期时间" align="center" prop="paymentOrderExpires" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.paymentOrderExpires, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="协议开始时间" align="center" prop="agreementStartDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.agreementStartDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="协议结束时间" align="center" prop="agreementEndDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.agreementEndDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="利息" align="center" prop="interest"/>
      <el-table-column label="利息类型" align="center" prop="interestType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_finance_fee_type" :value="scope.row.interestType"/>
        </template>
      </el-table-column>
      <el-table-column label="租金" align="center" prop="rent"/>
      <el-table-column label="租金类型" align="center" prop="rentType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_finance_fee_type" :value="scope.row.rentType"/>
        </template>
      </el-table-column>
      <el-table-column label="利润" align="center" prop="profit"/>
      <el-table-column label="利润类型" align="center" prop="profitType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_finance_fee_type" :value="scope.row.profitType"/>
        </template>
      </el-table-column>
      <el-table-column label="仓储费" align="center" prop="store"/>
      <el-table-column label="仓储费用" align="center" prop="storeType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_finance_fee_type" :value="scope.row.storeType"/>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['purchase:finance_agreement:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['purchase:finance_agreement:remove']"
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

    <!-- 添加或修改融资协议对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="60vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="140px">
        <el-divider>融资协议信息</el-divider>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="合同号" prop="agreementNum">
              <el-input v-model="form.agreementNum" placeholder="请输入合同号"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="协议号" prop="protocolNum">
              <el-input v-model="form.protocolNum" placeholder="请输入协议号" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="融资公司" prop="financeCompanyId">
              <finance-unit-select v-model="form.financeCompanyId"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="付款委托到期时间" prop="paymentOrderExpires">
              <el-date-picker clearable
                              v-model="form.paymentOrderExpires"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择付款委托到期时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="协议开始时间" prop="agreementStartDate">
              <el-date-picker clearable
                              v-model="form.agreementStartDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择协议开始时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="协议结束时间" prop="agreementEndDate">
              <el-date-picker clearable
                              v-model="form.agreementEndDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择协议结束时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="利息" prop="interest">
              <el-input v-model="form.interest" placeholder="请输入利息"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="利息类型" prop="interestType">
              <el-select v-model="form.interestType" placeholder="请选择利息类型">
                <el-option
                  v-for="dict in dict.type.jiayuhua_finance_fee_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="租金" prop="rent">
              <el-input v-model="form.rent" placeholder="请输入租金"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="租金类型" prop="rentType">
              <el-select v-model="form.rentType" placeholder="请选择租金类型">
                <el-option
                  v-for="dict in dict.type.jiayuhua_finance_fee_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="利润" prop="profit">
              <el-input v-model="form.profit" placeholder="请输入利润"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="利润类型" prop="profitType">
              <el-select v-model="form.profitType" placeholder="请选择利润类型">
                <el-option
                  v-for="dict in dict.type.jiayuhua_finance_fee_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="仓储费" prop="store">
              <el-input v-model="form.store" placeholder="请输入仓储费"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="仓储费用" prop="storeType">
              <el-select v-model="form.storeType" placeholder="请选择仓储费用">
                <el-option
                  v-for="dict in dict.type.jiayuhua_finance_fee_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-divider content-position="center">融资协议拓展费用信息</el-divider>
        <el-row :gutter="10" class="mb8">
          <el-col :span="1.5">
            <el-button type="primary" icon="el-icon-plus" size="mini" @click="handleAddFinanceAgreementExt">添加
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" icon="el-icon-delete" size="mini" @click="handleDeleteFinanceAgreementExt">删除
            </el-button>
          </el-col>
        </el-row>
        <el-table :data="financeAgreementExtList" :row-class-name="rowFinanceAgreementExtIndex"
                  @selection-change="handleFinanceAgreementExtSelectionChange" ref="financeAgreementExt">
          <el-table-column type="selection" width="50" align="center"/>
          <el-table-column label="名称" prop="name" min-width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.name" placeholder="请输入名称"/>
            </template>
          </el-table-column>
          <el-table-column label="类型" prop="type" min-width="150">
            <template slot-scope="scope">
              <el-select v-model="scope.row.type" placeholder="请选择类型">
                <el-option
                  v-for="dict in dict.type.jiayuhua_finance_fee_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </template>
          </el-table-column>
          <el-table-column label="费用" prop="value" min-width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.value" placeholder="请输入费用"/>
            </template>
          </el-table-column>
        </el-table>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <!-- 融资协议信息对话框 -->
    <el-dialog :title="display.title" :visible.sync="display.open" width="60vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="140px">
        <el-divider>融资协议信息</el-divider>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="合同号" prop="agreementNum">
              <el-input v-model="form.agreementNum" placeholder="请输入合同号" readonly/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="协议号" prop="protocolNum">
              <el-input v-model="form.protocolNum" placeholder="请输入协议号" readonly/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="融资公司" prop="financeCompanyId">
              <finance-unit-select v-model="form.financeCompanyId" :disable="true"/>
              <!--              <el-input v-model="form.financeUnitInfo.name === null ? '' :form.financeUnitInfo.name" readonly/>-->
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="付款委托到期时间" prop="paymentOrderExpires">
              <el-date-picker clearable :disabled="true"
                              v-model="form.paymentOrderExpires"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择付款委托到期时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="协议开始时间" prop="agreementStartDate">
              <el-date-picker clearable :disabled="true"
                              v-model="form.agreementStartDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择协议开始时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="协议结束时间" prop="agreementEndDate">
              <el-date-picker clearable :disabled="true"
                              v-model="form.agreementEndDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择协议结束时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="利息" prop="interest">
              <el-input v-model="form.interest" placeholder="请输入利息" readonly/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="利息类型" prop="interestType">
              <el-select v-model="form.interestType" placeholder="请选择利息类型" :disabled="true">
                <el-option
                  v-for="dict in dict.type.jiayuhua_finance_fee_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="租金" prop="rent">
              <el-input v-model="form.rent" placeholder="请输入租金" readonly/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="租金类型" prop="rentType">
              <el-select v-model="form.rentType" placeholder="请选择租金类型" :disabled="true">
                <el-option
                  v-for="dict in dict.type.jiayuhua_finance_fee_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="利润" prop="profit">
              <el-input v-model="form.profit" placeholder="请输入利润" readonly/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="利润类型" prop="profitType">
              <el-select v-model="form.profitType" placeholder="请选择利润类型" :disabled="true">
                <el-option
                  v-for="dict in dict.type.jiayuhua_finance_fee_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="仓储费" prop="store">
              <el-input v-model="form.store" placeholder="请输入仓储费" readonly/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="仓储费用" prop="storeType">
              <el-select v-model="form.storeType" placeholder="请选择仓储费用" :disabled="true">
                <el-option
                  v-for="dict in dict.type.jiayuhua_finance_fee_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-divider content-position="center">融资协议拓展费用信息</el-divider>
        <el-table :data="financeAgreementExtList" :row-class-name="rowFinanceAgreementExtIndex"
                  @selection-change="handleFinanceAgreementExtSelectionChange" ref="financeAgreementExt">
          <el-table-column type="selection" width="50" align="center"/>
          <el-table-column label="名称" prop="name" min-width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.name" placeholder="请输入名称" readonly/>
            </template>
          </el-table-column>
          <el-table-column label="类型" prop="type" min-width="150">
            <template slot-scope="scope">
              <el-select v-model="scope.row.type" placeholder="请选择类型" :disabled="true">
                <el-option
                  v-for="dict in dict.type.jiayuhua_finance_fee_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </template>
          </el-table-column>
          <el-table-column label="费用" prop="value" min-width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.value" placeholder="请输入费用" readonly/>
            </template>
          </el-table-column>
        </el-table>
      </el-form>
    </el-dialog>
  </div>
</template>

<script>
import {
  listFinance_agreement,
  getFinance_agreement,
  delFinance_agreement,
  addFinance_agreement,
  updateFinance_agreement
} from "@/api/purchase/finance_agreement";
import FinanceUnitSelect from "@/components/FinanceUnit/FinanceUnitSelect.vue";

export default {
  name: "Finance_agreement",
  components: {FinanceUnitSelect},
  dicts: ['jiayuhua_finance_fee_type'],
  data() {
    return {
      display: {
        open: false,
        title: '仓储单位信息',
      },
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 子表选中数据
      checkedFinanceAgreementExt: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 融资协议表格数据
      finance_agreementList: [],
      // 融资协议拓展费用表格数据
      financeAgreementExtList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        agreementNum: null,
        financeCompanyId: null,
        paymentOrderExpires: null,
        agreementStartDate: null,
        agreementEndDate: null,
        interest: null,
        interestType: null,
        rent: null,
        rentType: null,
        profit: null,
        profitType: null,
        store: null,
        storeType: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        financeCompanyId: [
          {required: true, message: "融资公司id不能为空", trigger: "blur"}
        ],
        paymentOrderExpires: [
          {required: true, message: "付款委托到期时间不能为空", trigger: "blur"}
        ],
        agreementStartDate: [
          {required: true, message: "协议开始时间不能为空", trigger: "blur"}
        ],
        agreementEndDate: [
          {required: true, message: "协议结束时间不能为空", trigger: "blur"}
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    displayFinanceAgreementInfo(row) {
      this.reset();
      const id = row.id || this.ids
      getFinance_agreement(id).then(response => {
        this.form = response.data;
        this.financeAgreementExtList = response.data.financeAgreementExtList;
        this.display.open = true;
        this.display.title = '融资协议信息';
      });
    },
    /** 查询融资协议列表 */
    getList() {
      this.loading = true;
      listFinance_agreement(this.queryParams).then(response => {
        this.finance_agreementList = response.rows;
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
        agreementNum: null,
        financeCompanyId: null,
        paymentOrderExpires: null,
        agreementStartDate: null,
        agreementEndDate: null,
        interest: null,
        interestType: null,
        rent: null,
        rentType: null,
        profit: null,
        profitType: null,
        store: null,
        storeType: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      };
      this.financeAgreementExtList = [];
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
      this.title = "添加融资协议";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getFinance_agreement(id).then(response => {
        this.form = response.data;
        this.financeAgreementExtList = response.data.financeAgreementExtList;
        this.open = true;
        this.title = "修改融资协议";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.form.financeAgreementExtList = this.financeAgreementExtList;
          if (this.form.id != null) {
            updateFinance_agreement(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addFinance_agreement(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除融资协议编号为"' + ids + '"的数据项？').then(function () {
        return delFinance_agreement(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 融资协议拓展费用序号 */
    rowFinanceAgreementExtIndex({row, rowIndex}) {
      row.index = rowIndex + 1;
    },
    /** 融资协议拓展费用添加按钮操作 */
    handleAddFinanceAgreementExt() {
      let obj = {};
      obj.name = "";
      obj.type = "";
      obj.value = "";
      this.financeAgreementExtList.push(obj);
    },
    /** 融资协议拓展费用删除按钮操作 */
    handleDeleteFinanceAgreementExt() {
      if (this.checkedFinanceAgreementExt.length == 0) {
        this.$modal.msgError("请先选择要删除的融资协议拓展费用数据");
      } else {
        const financeAgreementExtList = this.financeAgreementExtList;
        const checkedFinanceAgreementExt = this.checkedFinanceAgreementExt;
        this.financeAgreementExtList = financeAgreementExtList.filter(function (item) {
          return checkedFinanceAgreementExt.indexOf(item.index) == -1
        });
      }
    },
    /** 复选框选中数据 */
    handleFinanceAgreementExtSelectionChange(selection) {
      this.checkedFinanceAgreementExt = selection.map(item => item.index)
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('purchase/finance_agreement/export', {
        ...this.queryParams
      }, `finance_agreement_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
