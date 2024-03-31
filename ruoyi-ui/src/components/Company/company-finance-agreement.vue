<template>
  <div class="app-container">

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:finance_agreement:add']"
          icon="el-icon-plus"
          plain
          size="mini"
          type="primary"
          @click="handleAdd"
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

      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="finance_agreementList" @selection-change="handleSelectionChange"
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
            @click="handleRemove(scope.row)"
          >移除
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
    <el-dialog title="选择融资协议" :visible.sync="open" append-to-body width="70vw">
      <Finance_agreement
        ref="FinanceAgreementRef"
        @listFinanceAgreement="SelectFinanceAgreementIds"
      ></Finance_agreement>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">提交</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <el-dialog :visible.sync="dialog.selectCompany" append-to-body title="选择融资公司" width="60vw">
      <company :single-select="true" :type="'1'" @onSingleSelect="onCompanySelect"/>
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
import Finance_agreement from "@/views/business/finance_agreement/index.vue";


export default {
  //融资协议包装组件
  name: "companyFinanceAgreement",
  components: {Company, Finance_agreement},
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

    FinanceAgreementData: Array,
  },
  data() {
    return {
      feeTemplate: null,
      defaultFeeInfoList: null,
      dialog: {
        selectCompany: false,
      },
      select: {
        input: false,
        query: false,
      },

      SelectFinanceAgreementList: [],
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
      rules: {}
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
      this.finance_agreementList = this.FinanceAgreementData
      this.loading = false;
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
      // this.$nextTick(() => {
      //   this.$refs.feeEdit.setFeeInfoList(this.defaultFeeInfoList);
      // })
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const financeAgreementId = row.financeAgreementId || this.ids
      getFinance_agreement(financeAgreementId).then(response => {
        this.form = response.data;
        if (this.form.feeDetail === null) {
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
      let map = new Map()
      let result = this.finance_agreementList.concat(this.SelectFinanceAgreementList).filter(item => !map.has(item.financeAgreementId) && map.set(item.financeAgreementId, 1))
      this.finance_agreementList = result
      this.$emit('selectFinanceAgreementData', this.finance_agreementList)
      this.$refs['FinanceAgreementRef'].clearCheck()

      this.open = false;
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
    SelectFinanceAgreementIds(data) {

      this.SelectFinanceAgreementList = data
    },

    //移除协议
    handleRemove(row) {
      let _that = this
      const financeAgreementIds = row.financeAgreementId || this.ids;
      console.log('financeAgreementIds', financeAgreementIds)
      _that.$modal.confirm('是否确认移除集装箱编号为"' + financeAgreementIds + '"的数据项？').then(function () {
        _that.finance_agreementList = _that.finance_agreementList.filter(item => {
          return !financeAgreementIds.includes(item.financeAgreementId)
        })
        _that.$emit('selectFinanceAgreementData', _that.finance_agreementList)
      }).then(() => {
        this.$modal.msgSuccess("移除成功");
      }).catch(() => {
      });
    },

  }
};
</script>

