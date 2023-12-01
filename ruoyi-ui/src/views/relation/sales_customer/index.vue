<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="130px">
      <el-form-item label="单位名称" prop="unitName">
        <el-input
            v-model="queryParams.unitName"
            placeholder="请输入单位名称"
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
      <el-form-item label="统一社会信用代码" prop="unifiedSocialCreditCode">
        <el-input
            v-model="queryParams.unifiedSocialCreditCode"
            placeholder="请输入统一社会信用代码"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="注册地址" prop="registeredAddress">
        <el-input
            v-model="queryParams.registeredAddress"
            placeholder="请输入注册地址"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="注册资金" prop="registeredCapital">
        <el-input
            v-model="queryParams.registeredCapital"
            placeholder="请输入注册资金"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="收款人" prop="payeeName">
        <el-input
            v-model="queryParams.payeeName"
            placeholder="请输入收款人"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="收款账号" prop="paymentAccount">
        <el-input
            v-model="queryParams.paymentAccount"
            placeholder="请输入收款账号"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="开户行" prop="bankName">
        <el-input
            v-model="queryParams.bankName"
            placeholder="请输入开户行"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="业务联系人" prop="contactPerson">
        <el-input
            v-model="queryParams.contactPerson"
            placeholder="请输入业务联系人"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="业务联电话" prop="contactNumber">
        <el-input
            v-model="queryParams.contactNumber"
            placeholder="请输入业务联电话"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="客户收货地址" prop="shippingAddress">
        <el-input
            v-model="queryParams.shippingAddress"
            placeholder="请输入客户收货地址"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="我司责任人" prop="responsibleName">
        <el-input
            v-model="queryParams.responsibleName"
            placeholder="请输入我司责任人"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="对账联系人" prop="reconciliationContact">
        <el-input
            v-model="queryParams.reconciliationContact"
            placeholder="请输入对账联系人"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="对账联系电话" prop="reconciliationContactNumber">
        <el-input
            v-model="queryParams.reconciliationContactNumber"
            placeholder="请输入对账联系电话"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="电子邮箱" prop="receivingEmail">
        <el-input
            v-model="queryParams.receivingEmail"
            placeholder="请输入电子邮箱"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="开票信息" prop="billingInfo">
        <el-input
            v-model="queryParams.billingInfo"
            placeholder="请输入开票信息"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="传真电话" prop="fax">
        <el-input
            v-model="queryParams.fax"
            placeholder="请输入传真电话"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="销售区域" prop="salesAreaName">
        <el-input
            v-model="queryParams.salesAreaName"
            placeholder="请输入销售区域"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="送货区域" prop="deliveryAreaName">
        <el-input
            v-model="queryParams.deliveryAreaName"
            placeholder="请输入送货区域"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="港口到门运价" prop="portToDoorFreightRate">
        <el-input
            v-model="queryParams.portToDoorFreightRate"
            placeholder="请输入港口到门运价"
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
      <el-form-item label="营业执照到期时间">
        <el-date-picker
            v-model="daterangeBusinessLicenseExpirationDate"
            style="width: 240px"
            value-format="yyyy-MM-dd"
            type="daterange"
            range-separator="-"
            start-placeholder="开始日期"
            end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="委托书到期时间">
        <el-date-picker
            v-model="daterangePowerOfAttorneyExpires"
            style="width: 240px"
            value-format="yyyy-MM-dd"
            type="daterange"
            range-separator="-"
            start-placeholder="开始日期"
            end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="授信额度" prop="lineOfCredit">
        <el-input
            v-model="queryParams.lineOfCredit"
            placeholder="请输入授信额度"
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
            v-hasPermi="['relation:sales_customer:add']"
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
            v-hasPermi="['relation:sales_customer:edit']"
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
            v-hasPermi="['relation:sales_customer:remove']"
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
            v-hasPermi="['relation:sales_customer:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="sales_customerList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="单位名称" align="center" prop="unitName"/>
      <el-table-column label="税号" align="center" prop="taxId"/>
      <el-table-column label="统一社会信用代码" align="center" prop="unifiedSocialCreditCode"/>
      <el-table-column label="注册地址" align="center" prop="registeredAddress"/>
      <el-table-column label="注册资金" align="center" prop="registeredCapital"/>
      <el-table-column label="收款人" align="center" prop="payeeName"/>
      <el-table-column label="收款账号" align="center" prop="paymentAccount"/>
      <el-table-column label="开户行" align="center" prop="bankName"/>
      <el-table-column label="业务联系人" align="center" prop="contactPerson"/>
      <el-table-column label="业务联电话" align="center" prop="contactNumber"/>
      <el-table-column label="客户收货地址" align="center" prop="shippingAddress"/>
      <el-table-column label="我司责任人" align="center" prop="responsibleName"/>
      <el-table-column label="对账联系人" align="center" prop="reconciliationContact"/>
      <el-table-column label="对账联系电话" align="center" prop="reconciliationContactNumber"/>
      <el-table-column label="电子邮箱" align="center" prop="receivingEmail"/>
      <el-table-column label="开票信息" align="center" prop="billingInfo"/>
      <el-table-column label="传真电话" align="center" prop="fax"/>
      <el-table-column label="销售区域" align="center" prop="salesAreaName"/>
      <el-table-column label="送货区域" align="center" prop="deliveryAreaName"/>
      <el-table-column label="港口到门运价" align="center" prop="portToDoorFreightRate"/>
      <el-table-column label="账期" align="center" prop="accountPeriod"/>
      <el-table-column label="营业执照到期时间" align="center" prop="businessLicenseExpirationDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.businessLicenseExpirationDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="委托书到期时间" align="center" prop="powerOfAttorneyExpires" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.powerOfAttorneyExpires, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="授信额度" align="center" prop="lineOfCredit" />
      <el-table-column label="附件1" align="center" prop="appendix1">
        <template v-slot="scope">
          <div style="color: lightskyblue" @click="downloadFix(scope.row.appendix1)">
            {{scope.row.appendix1}}
          </div>
        </template>
      </el-table-column>
      <el-table-column label="附件2" align="center" prop="appendix2">
        <template v-slot="scope">
          <div style="color: lightskyblue" @click="downloadFix(scope.row.appendix2)">
            {{scope.row.appendix2}}
          </div>
        </template>
      </el-table-column>
      <el-table-column label="附件3" align="center" prop="appendix3">
        <template v-slot="scope">
          <div style="color: lightskyblue" @click="downloadFix(scope.row.appendix3)">
            {{scope.row.appendix3}}
          </div>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <image-preview :src="scope.row.appendix3" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" fixed="right">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-time"
              @click="handleVisit(scope.row)"
          >拜访
          </el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['relation:sales_customer:edit']"
          >修改
          </el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['relation:sales_customer:remove']"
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

    <!-- 添加或修改销售客户对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="800px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="130px">
        <el-form-item label="单位名称" prop="unitName">
          <el-input v-model="form.unitName" placeholder="请输入单位名称"/>
        </el-form-item>
        <el-form-item label="税号" prop="taxId">
          <el-input v-model="form.taxId" placeholder="请输入税号"/>
        </el-form-item>
        <el-form-item label="统一社会信用代码" prop="unifiedSocialCreditCode">
          <el-input v-model="form.unifiedSocialCreditCode" placeholder="请输入统一社会信用代码"/>
        </el-form-item>
        <el-form-item label="注册地址" prop="registeredAddress">
          <el-input v-model="form.registeredAddress" placeholder="请输入注册地址"/>
        </el-form-item>
        <el-form-item label="注册资金" prop="registeredCapital">
          <el-input v-model="form.registeredCapital" placeholder="请输入注册资金"/>
        </el-form-item>
        <el-form-item label="收款人" prop="payeeName">
          <el-input v-model="form.payeeName" placeholder="请输入收款人"/>
        </el-form-item>
        <el-form-item label="收款账号" prop="paymentAccount">
          <el-input v-model="form.paymentAccount" placeholder="请输入收款账号"/>
        </el-form-item>
        <el-form-item label="开户行" prop="bankName">
          <el-input v-model="form.bankName" placeholder="请输入开户行"/>
        </el-form-item>
        <el-form-item label="业务联系人" prop="contactPerson">
          <el-input v-model="form.contactPerson" placeholder="请输入业务联系人"/>
        </el-form-item>
        <el-form-item label="业务联电话" prop="contactNumber">
          <el-input v-model="form.contactNumber" placeholder="请输入业务联电话"/>
        </el-form-item>
        <el-form-item label="客户收货地址" prop="shippingAddress">
          <el-input v-model="form.shippingAddress" placeholder="请输入客户收货地址"/>
        </el-form-item>
        <el-form-item label="我司责任人" prop="responsibleName">
          <template>
            <section class="p-10">
              <el-select v-model="form.responsibleName" placeholder="请选择负责人" filterable
                         :filter-method="dataFilter">
                <el-option v-for="item in userList" :key="item.userId" :label="item.nickName" :value="item.nickName"/>
              </el-select>
            </section>
          </template>
        </el-form-item>
        <el-form-item label="对账联系人" prop="reconciliationContact">
          <el-input v-model="form.reconciliationContact" placeholder="请输入对账联系人"/>
        </el-form-item>
        <el-form-item label="对账联系电话" prop="reconciliationContactNumber">
          <el-input v-model="form.reconciliationContactNumber" placeholder="请输入对账联系电话"/>
        </el-form-item>
        <el-form-item label="电子邮箱" prop="receivingEmail">
          <el-input v-model="form.receivingEmail" placeholder="请输入电子邮箱"/>
        </el-form-item>
        <el-form-item label="开票信息" prop="billingInfo">
          <el-input v-model="form.billingInfo" placeholder="请输入开票信息"/>
        </el-form-item>
        <el-form-item label="传真电话" prop="fax">
          <el-input v-model="form.fax" placeholder="请输入传真电话"/>
        </el-form-item>
        <el-form-item label="销售区域" prop="salesAreaName">
          <template>
            <section class="p-10">
              <el-select v-model="form.salesAreaName" placeholder="请输入销售区域" filterable
                         :filter-method="salesFilter">
                <el-option v-for="item in salesAreaList" :key="item.id" :label="item.portName" :value="item.portName"/>
              </el-select>
            </section>
          </template>
        </el-form-item>
        <el-form-item label="送货区域" prop="deliveryAreaName">
          <template>
            <section class="p-10">
              <el-select v-model="form.deliveryAreaName" placeholder="请输入送货区域" filterable
                         :filter-method="deliveryFilter">
                <el-option v-for="item in deliveryAreaList" :key="item.id" :label="item.name" :value="item.name"/>
              </el-select>
            </section>
          </template>
        </el-form-item>
        <el-form-item label="港口到门运价" prop="portToDoorFreightRate">
          <el-input v-model="form.portToDoorFreightRate" placeholder="请输入港口到门运价"/>
        </el-form-item>
        <el-form-item label="账期" prop="accountPeriod">
          <el-input v-model="form.accountPeriod" placeholder="请输入账期"/>
        </el-form-item>
        <el-form-item label="营业执照到期时间" prop="businessLicenseExpirationDate">
          <el-date-picker clearable
                          v-model="form.businessLicenseExpirationDate"
                          type="date"
                          value-format="yyyy-MM-dd"
                          placeholder="请选择营业执照到期时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="委托书到期时间" prop="powerOfAttorneyExpires">
          <el-date-picker clearable
                          v-model="form.powerOfAttorneyExpires"
                          type="date"
                          value-format="yyyy-MM-dd"
                          placeholder="请选择委托书到期时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="授信额度" prop="lineOfCredit">
          <el-input v-model="form.lineOfCredit" placeholder="请输入授信额度"/>
        </el-form-item>
        <el-form-item label="附件1" prop="appendix1">
          <file-upload v-model="form.appendix1"/>
        </el-form-item>
        <el-form-item label="附件2" prop="appendix2">
          <file-upload v-model="form.appendix2"/>
        </el-form-item>
        <el-form-item label="附件3" prop="appendix3">
          <file-upload v-model="form.appendix3"/>
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" placeholder="请输入备注"/>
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
import {
  listSales_customer,
  getSales_customer,
  delSales_customer,
  addSales_customer,
  updateSales_customer
} from "@/api/relation/sales_customer";
import {searchUserByName} from "@/api/system/user";
import {listDelivery_area} from "@/api/basic/delivery_area";
import {listSales_area} from "@/api/basic/sales_area";

export default {
  name: "Sales_customer",
  data() {
    return {
      deliveryAreaList: [],
      salesAreaList: [],
      userList: [],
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
      sales_customerList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 备注时间范围
      daterangeBusinessLicenseExpirationDate: [],
      // 备注时间范围
      daterangePowerOfAttorneyExpires: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        unitName: null,
        taxId: null,
        unifiedSocialCreditCode: null,
        registeredAddress: null,
        registeredCapital: null,
        payeeName: null,
        paymentAccount: null,
        bankName: null,
        contactPerson: null,
        contactNumber: null,
        shippingAddress: null,
        responsibleName: null,
        reconciliationContact: null,
        reconciliationContactNumber: null,
        receivingEmail: null,
        billingInfo: null,
        fax: null,
        salesAreaName: null,
        deliveryAreaName: null,
        portToDoorFreightRate: null,
        accountPeriod: null,
        businessLicenseExpirationDate: null,
        powerOfAttorneyExpires: null,
        lineOfCredit: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        unitName: [
          {required: true, message: "单位名称不能为空", trigger: "blur"}
        ],
        responsibleName: [
          {required: true, message: "我司责任人不能为空", trigger: "blur"}
        ],
        lineOfCredit: [
          {required: true, message: "授信额度不能为空", trigger: "blur"}
        ],
      }
    };
  },
  created() {
    this.getList();
    this.getUserList('');
    this.getDeliveryAreaList('');
    this.getSalesAreaList('');
  },
  methods: {
    downloadFix(url) {
      this.$download.resource(url);
    },
    deliveryFilter(val) {
      this.form.deliveryAreaName = val;
      this.getDeliveryAreaList(val)
    },
    salesFilter(val) {
      this.form.salesAreaName = val;
      this.getSalesAreaList(val);
    },
    dataFilter(val) {
      this.form.responsibleName = val;
      this.getUserList(val)
    },
    // 获取用户列表
    getUserList(name) {
      searchUserByName(name).then(res => {
        this.userList = res.data;
      })
    },
    getDeliveryAreaList(areaName) {
      listDelivery_area({
        name: areaName,
      }).then(res => {
        this.deliveryAreaList = res.rows;
      })
    },
    getSalesAreaList(name) {
      listSales_area({
        portName: name
      }).then(res => {
        this.salesAreaList = res.rows;
      })
    },
    /** 查询销售客户列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.daterangeBusinessLicenseExpirationDate && '' != this.daterangeBusinessLicenseExpirationDate) {
        this.queryParams.params["beginBusinessLicenseExpirationDate"] = this.daterangeBusinessLicenseExpirationDate[0];
        this.queryParams.params["endBusinessLicenseExpirationDate"] = this.daterangeBusinessLicenseExpirationDate[1];
      }
      if (null != this.daterangePowerOfAttorneyExpires && '' != this.daterangePowerOfAttorneyExpires) {
        this.queryParams.params["beginPowerOfAttorneyExpires"] = this.daterangePowerOfAttorneyExpires[0];
        this.queryParams.params["endPowerOfAttorneyExpires"] = this.daterangePowerOfAttorneyExpires[1];
      }
      listSales_customer(this.queryParams).then(response => {
        this.sales_customerList = response.rows;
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
        unitName: null,
        taxId: null,
        unifiedSocialCreditCode: null,
        registeredAddress: null,
        registeredCapital: null,
        payeeName: null,
        paymentAccount: null,
        bankName: null,
        contactPerson: null,
        contactNumber: null,
        shippingAddress: null,
        responsible: null,
        responsibleName: null,
        reconciliationContact: null,
        reconciliationContactNumber: null,
        receivingEmail: null,
        billingInfo: null,
        fax: null,
        salesArea: null,
        salesAreaName: null,
        deliveryArea: null,
        deliveryAreaName: null,
        portToDoorFreightRate: null,
        accountPeriod: null,
        businessLicenseExpirationDate: null,
        powerOfAttorneyExpires: null,
        lineOfCredit: null,
        appendix1: null,
        appendix2: null,
        appendix3: null,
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
      this.daterangeBusinessLicenseExpirationDate = [];
      this.daterangePowerOfAttorneyExpires = [];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 跳转拜访记录 **/
    handleVisit(row) {
      this.$tab.openPage('销售客户拜访记录', '/rel/sales_customer_record', {salesCustomerName: row.unitName,})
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
      getSales_customer(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改销售客户";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        this.userList.forEach(user => {
          if (user.nickName === this.form.responsibleName) {
            this.form.responsible = user.userId;
          }
        })
        this.deliveryAreaList.forEach(delivery => {
          if (delivery.name === this.form.deliveryAreaName) {
            this.form.deliveryArea = delivery.id;
          }
        })
        this.salesAreaList.forEach(sales => {
          if (sales.portName === this.form.salesAreaName) {
            this.form.salesArea = sales.id;
          }
        })
        if (valid) {
          if (this.form.id != null) {
            updateSales_customer(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addSales_customer(this.form).then(response => {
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
        return delSales_customer(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('relation/sales_customer/export', {
        ...this.queryParams
      }, `sales_customer_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
