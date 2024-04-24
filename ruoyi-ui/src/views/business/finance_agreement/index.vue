<template>
  <div class="app-container">
    <el-form v-show="showSearch" ref="queryForm" :inline="true" :model="queryParams" label-width="85px" size="small"
             v-if="QueryButtonStatus==='1'">
      <el-form-item label="协议号" prop="agreementNo">
        <el-input
          v-model="queryParams.agreementNo"
          clearable
          placeholder="请输入协议号"
          readonly
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="融资公司id" prop="companyId" v-show="false">
        <el-input
          v-model="queryParams.companyId"
          placeholder="请选择融资公司"
          readonly
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>

      <el-form-item label="融资公司" prop="companyName">
        <div @click="selectCompanyClick('1')">
          <el-input
            v-model="queryParams.companyName"
            placeholder="请选择融资公司"
            readonly
            @keyup.enter.native="handleQuery"
          />
        </div>
      </el-form-item>
      <el-form-item label="协议开始时间" v-show="false">
        <el-date-picker
          v-model="daterangeAgreementStartDate"
          end-placeholder="结束日期"
          range-separator="-"
          start-placeholder="开始日期"
          style="width: 240px"
          type="daterange"
          value-format="yyyy-MM-dd"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="协议结束时间" v-show="false">
        <el-date-picker
          v-model="daterangeAgreementEndDate"
          end-placeholder="结束日期"
          range-separator="-"
          start-placeholder="开始日期"
          style="width: 240px"
          type="daterange"
          value-format="yyyy-MM-dd"
        ></el-date-picker>
      </el-form-item>
      <el-form-item>
        <el-button icon="el-icon-search" size="mini" type="primary" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8" v-if="ModifyButtonStatus==='1'">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:finance_agreement:add']"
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
          v-hasPermi="['business:finance_agreement:edit']"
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
          v-hasPermi="['business:finance_agreement:remove']"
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
          v-hasPermi="['business:finance_agreement:export']"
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

    <el-row :gutter="10" class="mb8" v-if="AddButtonStatus ==='1'">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:finance_agreement:add']"
          icon="el-icon-plus"
          plain
          size="mini"
          type="primary"
          @click="handleSelectAdd"
        >选择
        </el-button>
      </el-col>

      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:finance_agreement:remove']"
          :disabled="multiple"
          icon="el-icon-delete"
          plain
          size="mini"
          type="danger"
          @click="handleRemove"
        >移除
        </el-button>
      </el-col>

    </el-row>

    <el-table ref="multipleTable" v-loading="loading" :data="finance_agreementList"
              @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column align="center" type="selection" width="55"/>
      <el-table-column align="center" label="融资协议号" prop="agreementNo"/>
      <el-table-column align="center" label="融资公司名称" prop="companyName"/>
      <el-table-column align="center" label="协议开始时间" prop="agreementStartDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.agreementStartDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="协议结束时间" prop="agreementEndDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.agreementEndDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" class-name="small-padding fixed-width" label="操作"
                       v-if="ControlsButtonStatus==='1'">
        <template v-slot="scope">
          <el-button
            v-hasPermi="['business:finance_agreement:edit']"
            icon="el-icon-edit"
            size="mini"
            type="text"
            @click="handleUpdate(scope.row)"
          >修改
          </el-button>
          <el-button
            v-hasPermi="['business:finance_agreement:remove']"
            icon="el-icon-delete"
            size="mini"
            type="text"
            @click="handleDelete(scope.row)"
          >删除
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total>0"
      :limit.sync="queryParams.pageSize"
      :page.sync="queryParams.pageNum"
      :total="total"
      @pagination="getList"
    />

    <!-- 添加或修改融资协议对话框 -->
    <el-dialog :title="title" :visible.sync="open" append-to-body width="80vw">
      <el-form ref="form" :model="form" :rules="rules" label-width="120px">

        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="融资协议号" prop="agreementNo">
              <el-input v-model="form.agreementNo" placeholder="请输入融资协议号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="融资公司" prop="companyName">
              <div @click="selectCompanyClick('0')">
                <el-input v-model="form.companyName" placeholder="请选择融资公司" readonly/>
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="协议开始时间" prop="agreementStartDate">
              <el-date-picker v-model="form.agreementStartDate"
                              clearable
                              placeholder="请选择协议开始时间"
                              type="date"
                              value-format="yyyy-MM-dd">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="协议结束时间" prop="agreementEndDate">
              <el-date-picker v-model="form.agreementEndDate"
                              clearable
                              placeholder="请选择协议结束时间"
                              type="date"
                              value-format="yyyy-MM-dd">
              </el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>


        <el-tabs>
          <el-tab-pane label="费用信息">
            <fee-edit ref="feeEdit" :fee-template="feeTemplate"/>
          </el-tab-pane>

        </el-tabs>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <el-dialog :visible.sync="dialog.selectCompany" append-to-body title="选择融资公司" width="80vw">
      <company :single-select="true" :type="'1'" @onSingleSelect="onCompanySelect"/>
    </el-dialog>

    <el-dialog title="选择融资协议" :visible.sync="dialog.selectFinanceAgreement" width="80vw" append-to-body>
      <Finance_agreement ref="FinanceAgreementRef"
                         @listFinanceAgreement="SelectFinanceAgreementIds"></Finance_agreement>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitSelectForm">提交</el-button>
        <el-button @click="cancelSelect">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  addFinance_agreement,
  delFinance_agreement,
  getFinance_agreement, getFinanceAgreementFeeTemplate,
  listFinance_agreement,
  updateFinance_agreement
} from "@/api/business/finance_agreement";
import Company from "@/components/Company/index.vue";
import FeeEdit from "@/components/FeeEdit/index.vue";
import CalculateExpense from "@/components/CalculateExpense/index.vue";


export default {
  name: "Finance_agreement",
  components: {FeeEdit, Company, CalculateExpense},
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
    // 操作按钮状态 0/隐藏, 1/显示
    ControlsButtonStatus: {
      type: String,
      default: '1',
    },
    //增加按钮状态 0/隐藏, 1/显示
    AddButtonStatus: {
      type: String,
      default: '0',
    },
    //修改按钮状态 0/隐藏, 1/显示
    ModifyButtonStatus: {
      type: String,
      default: '1',
    },
    //查询按钮状态 0/隐藏, 1/显示
    QueryButtonStatus: {
      type: String,
      default: '1',
    },
    //是否是原始页面数据 0/否, 1/是
    originalPage: {
      type: String,
      default: '1'
    },

    FinanceAgreementData: Array,

  },
  data() {
    return {
      feeTemplate: null,
      defaultFeeInfoList: null,
      dialog: {
        selectCompany: false,
        selectFinanceAgreement: false,
      },
      select: {
        input: false,
        query: false,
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
      // 融资协议表格数据
      finance_agreementList: [],
      SelectFinanceAgreementList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 备注时间范围
      daterangeAgreementStartDate: [],
      // 备注时间范围
      daterangeAgreementEndDate: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        agreementNo: null,
        companyId: null,
        companyName: null,
        agreementStartDate: null,
        agreementEndDate: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        // agreementNo: [{type: 'string', required: true, message: "协议编号必填", trigger: 'blur'}],
        // companyName: [{type: 'string', required: true, message: "名称必填", trigger: 'change'}],
        // agreementStartDate: [{required: true, message: "请选择协议开始日期", trigger: 'change'}],
        // agreementEndDate: [{required: true, message: "请选择协议结束日期", trigger: 'change'}],
      }
    };
  },
  created() {
    this.getList();
    this.getTemplate();
  },

  watch: {
    FinanceAgreementData(val) {
      // console.log('子组件监听父组件',val)
      this.finance_agreementList = val
    }

  },

  methods: {
    selectCompanyClick(type) {
      if (type === '0') {
        this.select.input = true;
      } else if (type === '1') {
        this.select.query = true;
      }
      this.dialog.selectCompany = true;
    },
    onCompanySelect(row) {
      if (this.select.input) {
        this.form.companyId = row.companyId;
        this.form.companyName = row.companyName;
      }
      if (this.select.query) {
        this.queryParams.companyId = row.companyId;
        this.queryParams.companyName = row.companyName;
      }
      this.dialog.selectCompany = false;
      this.select.input = false;
      this.select.query = false;
    },
    /** 查询融资协议列表 */
    getList() {
      if (this.originalPage === '1') {
        this.loading = true;
        this.queryParams.params = {};
        if (null != this.daterangeAgreementStartDate && '' != this.daterangeAgreementStartDate) {
          this.queryParams.params["beginAgreementStartDate"] = this.daterangeAgreementStartDate[0];
          this.queryParams.params["endAgreementStartDate"] = this.daterangeAgreementStartDate[1];
        }
        if (null != this.daterangeAgreementEndDate && '' != this.daterangeAgreementEndDate) {
          this.queryParams.params["beginAgreementEndDate"] = this.daterangeAgreementEndDate[0];
          this.queryParams.params["endAgreementEndDate"] = this.daterangeAgreementEndDate[1];
        }
        listFinance_agreement(this.queryParams).then(response => {
          this.finance_agreementList = response.rows;
          this.total = response.total;
          this.loading = false;
        });
      } else {
        this.finance_agreementList = this.FinanceAgreementData
        this.loading = false
      }

    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        financeAgreementId: null,
        companyId: null,
        companyName: null,
        agreementStartDate: null,
        agreementEndDate: null,
        feeDetail: null,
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
      this.daterangeAgreementStartDate = [];
      this.daterangeAgreementEndDate = [];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.financeAgreementId)
      this.single = selection.length !== 1
      this.multiple = !selection.length

      this.$emit('listFinanceAgreement', selection)
    },
    onRowClick(row) {
      if (!this.singleSelect) {
        return;
      }
      this.$emit('onSingleSelect', row)
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加融资协议";
      this.$nextTick(() => {
        this.$refs.feeEdit.setFeeInfoList(this.defaultFeeInfoList);
      })
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const financeAgreementId = row.financeAgreementId || this.ids
      getFinance_agreement(financeAgreementId).then(response => {
        this.form = response.data;
        if (JSON.parse(this.form.feeDetail) === null || JSON.parse(this.form.feeDetail).length === 0) {
          this.$nextTick(() => {
            this.$refs.feeEdit.setFeeInfoList(this.defaultFeeInfoList);
          })
        } else {
          this.$nextTick(() => {
            this.$refs.feeEdit.setFeeInfoList(JSON.parse(this.form.feeDetail));
          })
        }
        this.open = true;
        this.title = "修改融资协议";
      });
    },
    /** 获取费用模版 **/
    getTemplate() {
      getFinanceAgreementFeeTemplate().then(response => {
        this.feeTemplate = response.data
        this.defaultFeeInfoList = this.feeTemplate.feeInfoList;
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        let feeInfo = this.$refs.feeEdit.validationFeeInfoParameter()
        if (feeInfo.success) {
          this.form.feeDetail = JSON.stringify(this.$refs.feeEdit.getFeeInfo());

        } else {
          return this.$modal.alertError(feeInfo.msg)
        }
        if (valid) {
          if (this.form.financeAgreementId != null) {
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
      const financeAgreementIds = row.financeAgreementId || this.ids;
      this.$modal.confirm('是否确认删除融资协议编号为"' + financeAgreementIds + '"的数据项？').then(function () {
        return delFinance_agreement(financeAgreementIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/finance_agreement/export', {
        ...this.queryParams
      }, `finance_agreement_${new Date().getTime()}.xlsx`)
    },
    /**清除选中的数据**/
    clearCheck() {
      this.$refs.multipleTable.clearSelection();
    },
    handleSelectAdd() {
      this.dialog.selectFinanceAgreement = true
    },
    //移除选择的集装箱
    handleRemove(row) {
      let _that = this
      const financeAgreementIds = row.financeAgreementId || this.ids;
      //console.log('financeAgreementIds', financeAgreementIds)
      _that.$modal.confirm('是否确认移除协议？').then(function () {
        _that.finance_agreementList = _that.finance_agreementList.filter(item => {
          return !financeAgreementIds.includes(item.financeAgreementId)
        })
        _that.$emit('selectFinanceAgreementData', _that.finance_agreementList)
      }).then(() => {
        this.$modal.msgSuccess("移除成功");
      }).catch(() => {
      });
    },

    SelectFinanceAgreementIds(data) {
      this.SelectFinanceAgreementList = data
    },

    //提交选中的集装箱数据
    submitSelectForm() {
      let map = new Map()
      this.finance_agreementList = this.finance_agreementList.concat(this.SelectFinanceAgreementList).filter(item => !map.has(item.financeAgreementId) && map.set(item.financeAgreementId, 1))

      this.$emit('selectFinanceAgreementData', this.finance_agreementList)
      this.$refs['FinanceAgreementRef'].clearCheck()
      this.dialog.selectFinanceAgreement = false
    },
    cancelSelect() {
      this.$refs['FinanceAgreementRef'].clearCheck()
      this.dialog.selectFinanceAgreement = false
    },


  }
};
</script>
