<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="100px">
      <el-form-item label="公司名称" prop="unitName">
        <el-input
            v-model="queryParams.unitName"
            placeholder="请输入公司名称"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="起始港口" prop="startPortName">
        <el-input
            v-model="queryParams.startPortName"
            placeholder="请输入起始港口"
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
      <el-form-item label="联系人" prop="contactPerson">
        <el-input
            v-model="queryParams.contactPerson"
            placeholder="请输入联系人"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="联电话" prop="contactNumber">
        <el-input
            v-model="queryParams.contactNumber"
            placeholder="请输入联电话"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="开票信息" prop="billingInformation">
        <el-input
            v-model="queryParams.billingInformation"
            placeholder="请输入开票信息"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="责任人" prop="responsibleName">
        <el-input
            v-model="queryParams.responsibleName"
            placeholder="请输入责任人"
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
      <el-form-item label="收件邮箱" prop="receivingEmail">
        <el-input
            v-model="queryParams.receivingEmail"
            placeholder="请输入收件邮箱"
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
            v-hasPermi="['basic:shipping_company:add']"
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
            v-hasPermi="['basic:shipping_company:edit']"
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
            v-hasPermi="['basic:shipping_company:remove']"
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
            v-hasPermi="['basic:shipping_company:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="shipping_companyList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="公司名称" align="center" prop="unitName" />
      <el-table-column label="起始港口" align="center" prop="startPortName" />
      <el-table-column label="注册地址" align="center" prop="registeredAddress" />
      <el-table-column label="注册资金" align="center" prop="registeredCapital" />
      <el-table-column label="收款人" align="center" prop="payeeName" />
      <el-table-column label="收款账号" align="center" prop="paymentAccount" />
      <el-table-column label="开户行" align="center" prop="bankName" />
      <el-table-column label="联系人" align="center" prop="contactPerson" />
      <el-table-column label="联电话" align="center" prop="contactNumber" />
      <el-table-column label="开票信息" align="center" prop="billingInformation" />
      <el-table-column label="责任人" align="center" prop="responsibleName" />
      <el-table-column label="对账联系人" align="center" prop="reconciliationContact" />
      <el-table-column label="对账联系电话" align="center" prop="reconciliationContactNumber" />
      <el-table-column label="收件邮箱" align="center" prop="receivingEmail" />
      <el-table-column label="附件1" align="center" prop="appendix1">
        <template v-slot="scope">
          <div style="color: lightskyblue" @click="downloadFix(scope.row.appendix1)">
            {{scope.row.appendix1 ? scope.row.appendix1.match(/[^/_]{1,}_/g)[0].replace('_','') : ''}}
          </div>
        </template>
      </el-table-column>
      <el-table-column label="附件2" align="center" prop="appendix2">
        <template v-slot="scope">
          <div style="color: lightskyblue" @click="downloadFix(scope.row.appendix2)">
            {{scope.row.appendix2 ? scope.row.appendix2.match(/[^/_]{1,}_/g)[0].replace('_','') : ''}}
          </div>
        </template>
      </el-table-column>
      <el-table-column label="附件3" align="center" prop="appendix3">
        <template v-slot="scope">
          <div style="color: lightskyblue" @click="downloadFix(scope.row.appendix3)">
            {{scope.row.appendix3 ? scope.row.appendix3.match(/[^/_]{1,}_/g)[0].replace('_','') : ''}}
          </div>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['basic:shipping_company:edit']"
          >修改
          </el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['basic:shipping_company:remove']"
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

    <!-- 添加或修改船务公司对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="800px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="公司名称" prop="unitName">
          <el-input v-model="form.unitName" placeholder="请输入公司名称"/>
        </el-form-item>
        <el-form-item label="起始港口" prop="startPortName">
          <template>
            <section class="p-10">
              <el-select v-model="form.startPortName" placeholder="请选择起始港口" filterable
                         :filter-method="portDataFilter">
                <el-option v-for="item in startPortList" :key="item.id" :label="item.portName" :value="item.portName"/>
              </el-select>
            </section>
          </template>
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
        <el-form-item label="联系人" prop="contactPerson">
          <el-input v-model="form.contactPerson" placeholder="请输入联系人"/>
        </el-form-item>
        <el-form-item label="联电话" prop="contactNumber">
          <el-input v-model="form.contactNumber" placeholder="请输入联电话"/>
        </el-form-item>
        <el-form-item label="开票信息" prop="billingInformation">
          <el-input v-model="form.billingInformation" placeholder="请输入开票信息"/>
        </el-form-item>
        <el-form-item label="责任人" prop="responsibleName">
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
        <el-form-item label="收件邮箱" prop="receivingEmail">
          <el-input v-model="form.receivingEmail" placeholder="请输入收件邮箱"/>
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
  listShipping_company,
  getShipping_company,
  delShipping_company,
  addShipping_company,
  updateShipping_company
} from "@/api/basic/shipping_company";
import {searchUserByName} from "@/api/system/user";
import {listPort} from "@/api/basic/port";

export default {
  name: "Shipping_company",
  data() {
    return {
      startPortList: [],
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
      // 船务公司表格数据
      shipping_companyList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        unitName: null,
        startPortName: null,
        registeredAddress: null,
        registeredCapital: null,
        payeeName: null,
        paymentAccount: null,
        bankName: null,
        contactPerson: null,
        contactNumber: null,
        billingInformation: null,
        responsibleName: null,
        reconciliationContact: null,
        reconciliationContactNumber: null,
        receivingEmail: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        unitName: [
          {required: true, message: "公司名称不能为空", trigger: "blur"}
        ],
        startPort: [
          {required: true, message: "起始港口id不能为空", trigger: "blur"}
        ],
        startPortName: [
          {required: true, message: "起始港口不能为空", trigger: "blur"}
        ],
        responsible: [
          {required: true, message: "责任人ID不能为空", trigger: "blur"}
        ],
        responsibleName: [
          {required: true, message: "责任人不能为空", trigger: "blur"}
        ],
      }
    };
  },
  created() {
    this.getList();
    this.getUserList('');
    this.getStartPortList('');
  },
  methods: {
    downloadFix(url) {
      this.$download.resource(url);
    },
    dataFilter(val) {
      this.form.responsibleName = val;
      this.getUserList(val)
    },
    portDataFilter(val) {
      this.form.startPortName = val;
      this.getStartPortList(val)
    },
    // 获取用户列表
    getUserList(name) {
      searchUserByName(name).then(res => {
        this.userList = res.data;
      })
    },
    getStartPortList(name) {
      listPort({
        portName: name,
        portType: '启运港'
      }).then(res => {
        this.startPortList = res.rows;
      })
    },
    /** 查询船务公司列表 */
    getList() {
      this.loading = true;
      listShipping_company(this.queryParams).then(response => {
        this.shipping_companyList = response.rows;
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
        startPort: null,
        startPortName: null,
        registeredAddress: null,
        registeredCapital: null,
        payeeName: null,
        paymentAccount: null,
        bankName: null,
        contactPerson: null,
        contactNumber: null,
        billingInformation: null,
        responsible: null,
        responsibleName: null,
        reconciliationContact: null,
        reconciliationContactNumber: null,
        receivingEmail: null,
        appendix1: null,
        appendix2: null,
        appendix3: null,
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
      this.title = "添加船务公司";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getShipping_company(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改船务公司";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        this.userList.forEach(user => {
          if (user.nickName === this.form.principalName) {
            this.form.responsible = user.userId;
          }
        })
        this.startPortList.forEach(port => {
          if (port.portName === this.form.startPortName) {
            this.form.startPort = port.id;
          }
        })
        if (valid) {
          if (this.form.id != null) {
            updateShipping_company(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addShipping_company(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除船务公司编号为"' + ids + '"的数据项？').then(function() {
        return delShipping_company(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('basic/shipping_company/export', {
        ...this.queryParams
      }, `shipping_company_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
