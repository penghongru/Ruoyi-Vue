<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="名称" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="请输入名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="税号" prop="taxId">
        <el-input
          v-model="queryParams.taxId"
          placeholder="请输入税号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="信用代码" prop="creditId">
        <el-input
          v-model="queryParams.creditId"
          placeholder="请输入信用代码"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="注册地址" prop="registerAddress">
        <el-input
          v-model="queryParams.registerAddress"
          placeholder="请输入注册地址"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="注册资金" prop="registerCapital">
        <el-input
          v-model="queryParams.registerCapital"
          placeholder="请输入注册资金"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="收款人" prop="collectionName">
        <el-input
          v-model="queryParams.collectionName"
          placeholder="请输入收款人"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="收款账户" prop="collectionAccount">
        <el-input
          v-model="queryParams.collectionAccount"
          placeholder="请输入收款账户"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="开户行名称" prop="bankName">
        <el-input
          v-model="queryParams.bankName"
          placeholder="请输入开户行名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="我司负责人id" prop="principal">
        <el-input
          v-model="queryParams.principal"
          placeholder="请输入我司负责人id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="业务联系人" prop="businessContract">
        <el-input
          v-model="queryParams.businessContract"
          placeholder="请输入业务联系人"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="业务联系电话" prop="businessContractTel">
        <el-input
          v-model="queryParams.businessContractTel"
          placeholder="请输入业务联系电话"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="业务负责人" prop="businessPrincipal">
        <el-input
          v-model="queryParams.businessPrincipal"
          placeholder="请输入业务负责人"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="业务负责电话" prop="businessPrincipalTel">
        <el-input
          v-model="queryParams.businessPrincipalTel"
          placeholder="请输入业务负责电话"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="对账联系人" prop="statementContract">
        <el-input
          v-model="queryParams.statementContract"
          placeholder="请输入对账联系人"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="对账联系电话" prop="statementTel">
        <el-input
          v-model="queryParams.statementTel"
          placeholder="请输入对账联系电话"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="邮箱" prop="email">
        <el-input
          v-model="queryParams.email"
          placeholder="请输入邮箱"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="传真" prop="fax">
        <el-input
          v-model="queryParams.fax"
          placeholder="请输入传真"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="开票名称" prop="invoiceName">
        <el-input
          v-model="queryParams.invoiceName"
          placeholder="请输入开票名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="开票税号" prop="invoiceTaxId">
        <el-input
          v-model="queryParams.invoiceTaxId"
          placeholder="请输入开票税号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="开票地址" prop="invoiceAddress">
        <el-input
          v-model="queryParams.invoiceAddress"
          placeholder="请输入开票地址"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="开票电话" prop="invoiceTel">
        <el-input
          v-model="queryParams.invoiceTel"
          placeholder="请输入开票电话"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="账期" prop="accountPeriod">
        <el-input
          v-model="queryParams.accountPeriod"
          placeholder="请输入账期"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="收货地址" prop="shipAddress">
        <el-input
          v-model="queryParams.shipAddress"
          placeholder="请输入收货地址"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="送货片区港口id" prop="shipPortId">
        <el-input
          v-model="queryParams.shipPortId"
          placeholder="请输入送货片区港口id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="授信额度" prop="creditLine">
        <el-input
          v-model="queryParams.creditLine"
          placeholder="请输入授信额度"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="执照到期时间">
        <el-date-picker
          v-model="daterangeLicenseExpiry"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="委托到期时间">
        <el-date-picker
          v-model="daterangeEntrustExpiry"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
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
          v-hasPermi="['sell:customer:add']"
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
          v-hasPermi="['sell:customer:edit']"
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
          v-hasPermi="['sell:customer:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['sell:customer:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="customerList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="主键id" align="center" prop="id" />
      <el-table-column label="名称" align="center" prop="name" />
      <el-table-column label="税号" align="center" prop="taxId" />
      <el-table-column label="信用代码" align="center" prop="creditId" />
      <el-table-column label="注册地址" align="center" prop="registerAddress" />
      <el-table-column label="注册资金" align="center" prop="registerCapital" />
      <el-table-column label="收款人" align="center" prop="collectionName" />
      <el-table-column label="收款账户" align="center" prop="collectionAccount" />
      <el-table-column label="开户行名称" align="center" prop="bankName" />
      <el-table-column label="我司负责人id" align="center" prop="principal" />
      <el-table-column label="业务联系人" align="center" prop="businessContract" />
      <el-table-column label="业务联系电话" align="center" prop="businessContractTel" />
      <el-table-column label="业务负责人" align="center" prop="businessPrincipal" />
      <el-table-column label="业务负责电话" align="center" prop="businessPrincipalTel" />
      <el-table-column label="对账联系人" align="center" prop="statementContract" />
      <el-table-column label="对账联系电话" align="center" prop="statementTel" />
      <el-table-column label="邮箱" align="center" prop="email" />
      <el-table-column label="传真" align="center" prop="fax" />
      <el-table-column label="开票名称" align="center" prop="invoiceName" />
      <el-table-column label="开票税号" align="center" prop="invoiceTaxId" />
      <el-table-column label="开票地址" align="center" prop="invoiceAddress" />
      <el-table-column label="开票电话" align="center" prop="invoiceTel" />
      <el-table-column label="账期" align="center" prop="accountPeriod" />
      <el-table-column label="收货地址" align="center" prop="shipAddress" />
      <el-table-column label="送货片区港口id" align="center" prop="shipPortId" />
      <el-table-column label="授信额度" align="center" prop="creditLine" />
      <el-table-column label="执照到期时间" align="center" prop="licenseExpiry" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.licenseExpiry, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="委托到期时间" align="center" prop="entrustExpiry" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.entrustExpiry, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['sell:customer:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['sell:customer:remove']"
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

    <!-- 添加或修改销售客户对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入名称" />
        </el-form-item>
        <el-form-item label="税号" prop="taxId">
          <el-input v-model="form.taxId" placeholder="请输入税号" />
        </el-form-item>
        <el-form-item label="信用代码" prop="creditId">
          <el-input v-model="form.creditId" placeholder="请输入信用代码" />
        </el-form-item>
        <el-form-item label="注册地址" prop="registerAddress">
          <el-input v-model="form.registerAddress" placeholder="请输入注册地址" />
        </el-form-item>
        <el-form-item label="注册资金" prop="registerCapital">
          <el-input v-model="form.registerCapital" placeholder="请输入注册资金" />
        </el-form-item>
        <el-form-item label="收款人" prop="collectionName">
          <el-input v-model="form.collectionName" placeholder="请输入收款人" />
        </el-form-item>
        <el-form-item label="收款账户" prop="collectionAccount">
          <el-input v-model="form.collectionAccount" placeholder="请输入收款账户" />
        </el-form-item>
        <el-form-item label="开户行名称" prop="bankName">
          <el-input v-model="form.bankName" placeholder="请输入开户行名称" />
        </el-form-item>
        <el-form-item label="我司负责人id" prop="principal">
          <el-input v-model="form.principal" placeholder="请输入我司负责人id" />
        </el-form-item>
        <el-form-item label="业务联系人" prop="businessContract">
          <el-input v-model="form.businessContract" placeholder="请输入业务联系人" />
        </el-form-item>
        <el-form-item label="业务联系电话" prop="businessContractTel">
          <el-input v-model="form.businessContractTel" placeholder="请输入业务联系电话" />
        </el-form-item>
        <el-form-item label="业务负责人" prop="businessPrincipal">
          <el-input v-model="form.businessPrincipal" placeholder="请输入业务负责人" />
        </el-form-item>
        <el-form-item label="业务负责电话" prop="businessPrincipalTel">
          <el-input v-model="form.businessPrincipalTel" placeholder="请输入业务负责电话" />
        </el-form-item>
        <el-form-item label="对账联系人" prop="statementContract">
          <el-input v-model="form.statementContract" placeholder="请输入对账联系人" />
        </el-form-item>
        <el-form-item label="对账联系电话" prop="statementTel">
          <el-input v-model="form.statementTel" placeholder="请输入对账联系电话" />
        </el-form-item>
        <el-form-item label="邮箱" prop="email">
          <el-input v-model="form.email" placeholder="请输入邮箱" />
        </el-form-item>
        <el-form-item label="传真" prop="fax">
          <el-input v-model="form.fax" placeholder="请输入传真" />
        </el-form-item>
        <el-form-item label="开票名称" prop="invoiceName">
          <el-input v-model="form.invoiceName" placeholder="请输入开票名称" />
        </el-form-item>
        <el-form-item label="开票税号" prop="invoiceTaxId">
          <el-input v-model="form.invoiceTaxId" placeholder="请输入开票税号" />
        </el-form-item>
        <el-form-item label="开票地址" prop="invoiceAddress">
          <el-input v-model="form.invoiceAddress" placeholder="请输入开票地址" />
        </el-form-item>
        <el-form-item label="开票电话" prop="invoiceTel">
          <el-input v-model="form.invoiceTel" placeholder="请输入开票电话" />
        </el-form-item>
        <el-form-item label="账期" prop="accountPeriod">
          <el-input v-model="form.accountPeriod" placeholder="请输入账期" />
        </el-form-item>
        <el-form-item label="收货地址" prop="shipAddress">
          <el-input v-model="form.shipAddress" placeholder="请输入收货地址" />
        </el-form-item>
        <el-form-item label="送货片区港口id" prop="shipPortId">
          <el-input v-model="form.shipPortId" placeholder="请输入送货片区港口id" />
        </el-form-item>
        <el-form-item label="授信额度" prop="creditLine">
          <el-input v-model="form.creditLine" placeholder="请输入授信额度" />
        </el-form-item>
        <el-form-item label="执照到期时间" prop="licenseExpiry">
          <el-date-picker clearable
                          v-model="form.licenseExpiry"
                          type="date"
                          value-format="yyyy-MM-dd"
                          placeholder="请选择执照到期时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="委托到期时间" prop="entrustExpiry">
          <el-date-picker clearable
                          v-model="form.entrustExpiry"
                          type="date"
                          value-format="yyyy-MM-dd"
                          placeholder="请选择委托到期时间">
          </el-date-picker>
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
import { listCustomer, getCustomer, delCustomer, addCustomer, updateCustomer } from "@/api/sell/customer";

export default {
  name: "Customer",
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
      // 销售客户表格数据
      customerList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 委托到期时间时间范围
      daterangeLicenseExpiry: [],
      // 委托到期时间时间范围
      daterangeEntrustExpiry: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        name: null,
        taxId: null,
        creditId: null,
        registerAddress: null,
        registerCapital: null,
        collectionName: null,
        collectionAccount: null,
        bankName: null,
        principal: null,
        businessContract: null,
        businessContractTel: null,
        businessPrincipal: null,
        businessPrincipalTel: null,
        statementContract: null,
        statementTel: null,
        email: null,
        fax: null,
        invoiceName: null,
        invoiceTaxId: null,
        invoiceAddress: null,
        invoiceTel: null,
        accountPeriod: null,
        shipAddress: null,
        shipPortId: null,
        creditLine: null,
        licenseExpiry: null,
        entrustExpiry: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        principal: [
          { required: true, message: "我司负责人id不能为空", trigger: "blur" }
        ],
        shipPortId: [
          { required: true, message: "送货片区港口id不能为空", trigger: "blur" }
        ],
        creditLine: [
          { required: true, message: "授信额度不能为空", trigger: "blur" }
        ],
        licenseExpiry: [
          { required: true, message: "执照到期时间不能为空", trigger: "blur" }
        ],
        entrustExpiry: [
          { required: true, message: "委托到期时间不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询销售客户列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.daterangeLicenseExpiry && '' != this.daterangeLicenseExpiry) {
        this.queryParams.params["beginLicenseExpiry"] = this.daterangeLicenseExpiry[0];
        this.queryParams.params["endLicenseExpiry"] = this.daterangeLicenseExpiry[1];
      }
      if (null != this.daterangeEntrustExpiry && '' != this.daterangeEntrustExpiry) {
        this.queryParams.params["beginEntrustExpiry"] = this.daterangeEntrustExpiry[0];
        this.queryParams.params["endEntrustExpiry"] = this.daterangeEntrustExpiry[1];
      }
      listCustomer(this.queryParams).then(response => {
        this.customerList = response.rows;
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
        name: null,
        taxId: null,
        creditId: null,
        registerAddress: null,
        registerCapital: null,
        collectionName: null,
        collectionAccount: null,
        bankName: null,
        principal: null,
        businessContract: null,
        businessContractTel: null,
        businessPrincipal: null,
        businessPrincipalTel: null,
        statementContract: null,
        statementTel: null,
        email: null,
        fax: null,
        invoiceName: null,
        invoiceTaxId: null,
        invoiceAddress: null,
        invoiceTel: null,
        accountPeriod: null,
        shipAddress: null,
        shipPortId: null,
        creditLine: null,
        licenseExpiry: null,
        entrustExpiry: null,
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
      this.daterangeLicenseExpiry = [];
      this.daterangeEntrustExpiry = [];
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
      this.title = "添加销售客户";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getCustomer(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改销售客户";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateCustomer(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addCustomer(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除销售客户编号为"' + ids + '"的数据项？').then(function () {
        return delCustomer(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('sell/customer/export', {
        ...this.queryParams
      }, `customer_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
