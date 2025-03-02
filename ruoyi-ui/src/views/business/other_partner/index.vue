<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="其他合作商编码" prop="code">
                    <el-input
                        v-model="queryParams.code"
                        placeholder="请输入其他合作商编码"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="其他合作商名称" prop="name">
                    <el-input
                        v-model="queryParams.name"
                        placeholder="请输入其他合作商名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="业务联系人" prop="businessCharger">
                    <el-input
                        v-model="queryParams.businessCharger"
                        placeholder="请输入业务联系人"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="业务联系电话" prop="businessPhone">
                    <el-input
                        v-model="queryParams.businessPhone"
                        placeholder="请输入业务联系电话"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="委托到期时间">
                    <el-date-picker
                        v-model="dateRangeEntrustExpireTime"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="单位负责人编号" prop="unitChargerId">
                    <el-input
                        v-model="queryParams.unitChargerId"
                        placeholder="请输入单位负责人编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="单位负责人姓名" prop="unitChargerName">
                    <el-input
                        v-model="queryParams.unitChargerName"
                        placeholder="请输入单位负责人姓名"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="收款账户名称" prop="receiveName">
                    <el-input
                        v-model="queryParams.receiveName"
                        placeholder="请输入收款账户名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="收款账户" prop="receiveAccount">
                    <el-input
                        v-model="queryParams.receiveAccount"
                        placeholder="请输入收款账户"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="开户银行" prop="openBank">
                    <el-input
                        v-model="queryParams.openBank"
                        placeholder="请输入开户银行"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="法人" prop="ledgePerson">
                    <el-input
                        v-model="queryParams.ledgePerson"
                        placeholder="请输入法人"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="税号,统一社会信用代码" prop="taxId">
                    <el-input
                        v-model="queryParams.taxId"
                        placeholder="请输入税号,统一社会信用代码"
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
                  <el-form-item label="实缴资金" prop="paidRegisterCapital">
                    <el-input
                        v-model="queryParams.paidRegisterCapital"
                        placeholder="请输入实缴资金"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="营业执照过期时间">
                    <el-date-picker
                        v-model="dateRangeLicenseExpireTime"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="对账联系人" prop="reconcileConnect">
                    <el-input
                        v-model="queryParams.reconcileConnect"
                        placeholder="请输入对账联系人"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="对账联系电话" prop="reconcilePhone">
                    <el-input
                        v-model="queryParams.reconcilePhone"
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
            v-hasPermi="['business:other_partner:add']"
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
            v-hasPermi="['business:other_partner:edit']"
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
            v-hasPermi="['business:other_partner:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['business:other_partner:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="other_partnerList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="其他合作商编号" align="center" prop="id" />
              <el-table-column label="其他合作商编码" align="center" prop="code" />
              <el-table-column label="其他合作商名称" align="center" prop="name" />
              <el-table-column label="业务联系人" align="center" prop="businessCharger" />
              <el-table-column label="业务联系电话" align="center" prop="businessPhone" />
              <el-table-column label="委托到期时间" align="center" prop="entrustExpireTime" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.entrustExpireTime, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="单位负责人编号" align="center" prop="unitChargerId" />
              <el-table-column label="单位负责人姓名" align="center" prop="unitChargerName" />
              <el-table-column label="附件" align="center" prop="appendix" />
              <el-table-column label="收款账户名称" align="center" prop="receiveName" />
              <el-table-column label="收款账户" align="center" prop="receiveAccount" />
              <el-table-column label="开户银行" align="center" prop="openBank" />
              <el-table-column label="法人" align="center" prop="ledgePerson" />
              <el-table-column label="税号,统一社会信用代码" align="center" prop="taxId" />
              <el-table-column label="注册地址" align="center" prop="registerAddress" />
              <el-table-column label="注册资金" align="center" prop="registerCapital" />
              <el-table-column label="实缴资金" align="center" prop="paidRegisterCapital" />
              <el-table-column label="营业执照过期时间" align="center" prop="licenseExpireTime" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.licenseExpireTime, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="对账联系人" align="center" prop="reconcileConnect" />
              <el-table-column label="对账联系电话" align="center" prop="reconcilePhone" />
              <el-table-column label="邮箱" align="center" prop="email" />
              <el-table-column label="传真" align="center" prop="fax" />
              <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['business:other_partner:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['business:other_partner:remove']"
          >删除</el-button>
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

    <!-- 添加或修改其他合作商对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="其他合作商编码" prop="code">
                              <el-input v-model="form.code" placeholder="请输入其他合作商编码" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="其他合作商名称" prop="name">
                              <el-input v-model="form.name" placeholder="请输入其他合作商名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="业务联系人" prop="businessCharger">
                              <el-input v-model="form.businessCharger" placeholder="请输入业务联系人" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="业务联系电话" prop="businessPhone">
                              <el-input v-model="form.businessPhone" placeholder="请输入业务联系电话" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="委托到期时间" prop="entrustExpireTime">
                              <el-date-picker clearable
                                              v-model="form.entrustExpireTime"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择委托到期时间">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="单位负责人编号" prop="unitChargerId">
                              <el-input v-model="form.unitChargerId" placeholder="请输入单位负责人编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="单位负责人姓名" prop="unitChargerName">
                              <el-input v-model="form.unitChargerName" placeholder="请输入单位负责人姓名" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="附件" prop="appendix">
                              <file-upload v-model="form.appendix"/>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="收款账户名称" prop="receiveName">
                              <el-input v-model="form.receiveName" placeholder="请输入收款账户名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="收款账户" prop="receiveAccount">
                              <el-input v-model="form.receiveAccount" placeholder="请输入收款账户" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="开户银行" prop="openBank">
                              <el-input v-model="form.openBank" placeholder="请输入开户银行" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="法人" prop="ledgePerson">
                              <el-input v-model="form.ledgePerson" placeholder="请输入法人" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="税号,统一社会信用代码" prop="taxId">
                              <el-input v-model="form.taxId" placeholder="请输入税号,统一社会信用代码" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="注册地址" prop="registerAddress">
                              <el-input v-model="form.registerAddress" placeholder="请输入注册地址" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="注册资金" prop="registerCapital">
                              <el-input v-model="form.registerCapital" placeholder="请输入注册资金" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="实缴资金" prop="paidRegisterCapital">
                              <el-input v-model="form.paidRegisterCapital" placeholder="请输入实缴资金" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="营业执照过期时间" prop="licenseExpireTime">
                              <el-date-picker clearable
                                              v-model="form.licenseExpireTime"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择营业执照过期时间">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="对账联系人" prop="reconcileConnect">
                              <el-input v-model="form.reconcileConnect" placeholder="请输入对账联系人" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="对账联系电话" prop="reconcilePhone">
                              <el-input v-model="form.reconcilePhone" placeholder="请输入对账联系电话" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="邮箱" prop="email">
                              <el-input v-model="form.email" placeholder="请输入邮箱" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="传真" prop="fax">
                              <el-input v-model="form.fax" placeholder="请输入传真" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="备注" prop="remark">
                              <el-input v-model="form.remark" placeholder="请输入备注" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="删除标志" prop="delFlag">
                              <el-input v-model="form.delFlag" placeholder="请输入删除标志" />
                            </el-form-item>
                          </el-col>
        </el-row>
            <el-divider content-position="center">其他合作商协议信息</el-divider>
            <el-row :gutter="10" class="mb8">
              <el-col :span="1.5">
                <el-button type="primary" icon="el-icon-plus" size="mini" @click="handleAddCommonPartnerContract">添加</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" icon="el-icon-delete" size="mini" @click="handleDeleteCommonPartnerContract">删除</el-button>
              </el-col>
            </el-row>
            <el-table :data="commonPartnerContractList" :row-class-name="rowCommonPartnerContractIndex" @selection-change="handleCommonPartnerContractSelectionChange" ref="commonPartnerContract">
              <el-table-column type="selection" width="50" align="center" />
              <el-table-column label="序号" align="center" prop="index" width="50"/>
                      <el-table-column label="合作商名称" prop="partnerName" width="150">
                        <template slot-scope="scope">
                          <el-input v-model="scope.row.partnerName" placeholder="请输入合作商名称" />
                        </template>
                      </el-table-column>
                      <el-table-column label="协议编码" prop="code" width="150">
                        <template slot-scope="scope">
                          <el-input v-model="scope.row.code" placeholder="请输入协议编码" />
                        </template>
                      </el-table-column>
                      <el-table-column label="协议有效期" prop="availableTime" width="240">
                        <template slot-scope="scope">
                          <el-date-picker clearable v-model="scope.row.availableTime" type="date" value-format="yyyy-MM-dd" placeholder="请选择协议有效期" />
                        </template>
                      </el-table-column>
                      <el-table-column label="业务项目" prop="businessType" width="150">
                        <template slot-scope="scope">
                          <el-select v-model="scope.row.businessType" placeholder="请选择业务项目">
                            <el-option label="请选择字典生成" value="" />
                          </el-select>
                        </template>
                      </el-table-column>
                      <el-table-column label="港口编号" prop="portId" width="150">
                        <template slot-scope="scope">
                          <el-input v-model="scope.row.portId" placeholder="请输入港口编号" />
                        </template>
                      </el-table-column>
                      <el-table-column label="港口名称" prop="portName" width="150">
                        <template slot-scope="scope">
                          <el-input v-model="scope.row.portName" placeholder="请输入港口名称" />
                        </template>
                      </el-table-column>
                      <el-table-column label="备注" prop="remark" width="150">
                        <template slot-scope="scope">
                          <el-input v-model="scope.row.remark" placeholder="请输入备注" />
                        </template>
                      </el-table-column>
            </el-table>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
  import { listOther_partner, getOther_partner, delOther_partner, addOther_partner, updateOther_partner } from "@/api/business/other_partner";

  export default {
    name: "Other_partner",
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
        // 子表选中数据
        checkedCommonPartnerContract: [],
        // 非单个禁用
        single: true,
        // 非多个禁用
        multiple: true,
        // 显示搜索条件
        showSearch: true,
        // 总条数
        total: 0,
        // 其他合作商表格数据
        other_partnerList: [],
        // 其他合作商协议表格数据
        commonPartnerContractList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 更新时间时间范围
        dateRangeEntrustExpireTime: [],
        // 更新时间时间范围
        dateRangeLicenseExpireTime: [],
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        code: null,
                        name: null,
                        businessCharger: null,
                        businessPhone: null,
                        entrustExpireTime: null,
                        unitChargerId: null,
                        unitChargerName: null,
                        appendix: null,
                        receiveName: null,
                        receiveAccount: null,
                        openBank: null,
                        ledgePerson: null,
                        taxId: null,
                        registerAddress: null,
                        registerCapital: null,
                        paidRegisterCapital: null,
                        licenseExpireTime: null,
                        reconcileConnect: null,
                        reconcilePhone: null,
                        email: null,
                        fax: null,
        },
        // 表单参数
        form: {},
        // 表单校验
        rules: {
                        code: [
                    { required: true, message: "其他合作商编码不能为空", trigger: "blur" }
                  ],
                        name: [
                    { required: true, message: "其他合作商名称不能为空", trigger: "blur" }
                  ],
        }
      };
    },
    created() {
      this.getList();
    },
    methods: {
      /** 查询其他合作商列表 */
      getList() {
        this.loading = true;
        this.queryParams.params = {};
        if (null != this.dateRangeEntrustExpireTime && '' != this.dateRangeEntrustExpireTime) {
          this.queryParams.params["beginEntrustExpireTime"] = this.dateRangeEntrustExpireTime[0];
          this.queryParams.params["endEntrustExpireTime"] = this.dateRangeEntrustExpireTime[1];
        }
        if (null != this.dateRangeLicenseExpireTime && '' != this.dateRangeLicenseExpireTime) {
          this.queryParams.params["beginLicenseExpireTime"] = this.dateRangeLicenseExpireTime[0];
          this.queryParams.params["endLicenseExpireTime"] = this.dateRangeLicenseExpireTime[1];
        }
        listOther_partner(this.queryParams).then(response => {
          this.other_partnerList = response.rows;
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
                        name: null,
                        businessCharger: null,
                        businessPhone: null,
                        entrustExpireTime: null,
                        unitChargerId: null,
                        unitChargerName: null,
                        appendix: null,
                        receiveName: null,
                        receiveAccount: null,
                        openBank: null,
                        ledgePerson: null,
                        taxId: null,
                        registerAddress: null,
                        registerCapital: null,
                        paidRegisterCapital: null,
                        licenseExpireTime: null,
                        reconcileConnect: null,
                        reconcilePhone: null,
                        email: null,
                        fax: null,
                        remark: null,
                        delFlag: null,
                        createBy: null,
                        createTime: null,
                        updateBy: null,
                        updateTime: null
        };
            this.commonPartnerContractList = [];
        this.resetForm("form");
      },
      /** 搜索按钮操作 */
      handleQuery() {
        this.queryParams.pageNum = 1;
        this.getList();
      },
      /** 重置按钮操作 */
      resetQuery() {
        this.dateRangeEntrustExpireTime = [];
        this.dateRangeLicenseExpireTime = [];
        this.resetForm("queryForm");
        this.handleQuery();
      },
      // 多选框选中数据
      handleSelectionChange(selection) {
        this.selection = selection;
        this.ids = selection.map(item => item.id)
        this.single = selection.length!==1
        this.multiple = !selection.length
      },
      onRowClick(row){
        if (!this.singleSelect) {
          return;
        }
        this.$emit('onSingleSelect',row)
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
        this.title = "添加其他合作商";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getOther_partner(id).then(response => {
          this.form = response.data;
          this.commonPartnerContractList = response.data.commonPartnerContractList;
          this.open = true;
          this.title = "修改其他合作商";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            this.form.commonPartnerContractList = this.commonPartnerContractList;
            if (this.form.id != null) {
              updateOther_partner(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addOther_partner(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除其他合作商编号为"' + ids + '"的数据项？').then(function() {
          return delOther_partner(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 其他合作商协议序号 */
  rowCommonPartnerContractIndex({ row, rowIndex }) {
    row.index = rowIndex + 1;
  },
  /** 其他合作商协议添加按钮操作 */
  handleAddCommonPartnerContract() {
    let obj = {};
    obj.partnerName = "";
    obj.code = "";
    obj.availableTime = "";
    obj.businessType = "";
    obj.feeInfo = "";
    obj.portId = "";
    obj.portName = "";
    obj.remark = "";
    this.commonPartnerContractList.push(obj);
  },
  /** 其他合作商协议删除按钮操作 */
  handleDeleteCommonPartnerContract() {
    if (this.checkedCommonPartnerContract.length == 0) {
      this.$modal.msgError("请先选择要删除的其他合作商协议数据");
    } else {
      const commonPartnerContractList = this.commonPartnerContractList;
      const checkedCommonPartnerContract = this.checkedCommonPartnerContract;
      this.commonPartnerContractList = commonPartnerContractList.filter(function(item) {
        return checkedCommonPartnerContract.indexOf(item.index) == -1
      });
    }
  },
  /** 复选框选中数据 */
  handleCommonPartnerContractSelectionChange(selection) {
    this.checkedCommonPartnerContract = selection.map(item => item.index)
  },
  /** 导出按钮操作 */
  handleExport() {
    this.download('business/other_partner/export', {
      ...this.queryParams
    }, `other_partner_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
