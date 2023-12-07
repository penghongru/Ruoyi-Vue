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
          v-hasPermi="['transport:port_related_unit:add']"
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
          v-hasPermi="['transport:port_related_unit:edit']"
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
          v-hasPermi="['transport:port_related_unit:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['transport:port_related_unit:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="port_related_unitList" @selection-change="handleSelectionChange">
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
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['transport:port_related_unit:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['transport:port_related_unit:remove']"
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

    <!-- 添加或修改港口相关单位对话框 -->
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
        <el-divider content-position="center">港口相关单位费用信息</el-divider>
        <el-row :gutter="10" class="mb8">
          <el-col :span="1.5">
            <el-button type="primary" icon="el-icon-plus" size="mini" @click="handleAddPortRelatedUnitFee">添加</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" icon="el-icon-delete" size="mini" @click="handleDeletePortRelatedUnitFee">删除</el-button>
          </el-col>
        </el-row>
        <el-table :data="portRelatedUnitFeeList" :row-class-name="rowPortRelatedUnitFeeIndex" @selection-change="handlePortRelatedUnitFeeSelectionChange" ref="portRelatedUnitFee">
          <el-table-column type="selection" width="50" align="center" />
          <el-table-column label="序号" align="center" prop="index" width="50"/>
          <el-table-column label="名称" prop="name" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.name" placeholder="请输入名称" />
            </template>
          </el-table-column>
          <el-table-column label="费用类型" prop="type" width="150">
            <template slot-scope="scope">
              <el-select v-model="scope.row.type" placeholder="请选择费用类型">
                <el-option
                  v-for="dict in dict.type.jiayuhua_port_related_unit_fee"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </template>
          </el-table-column>
          <el-table-column label="费用" prop="fee" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.fee" placeholder="请输入费用" />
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
import { listPort_related_unit, getPort_related_unit, delPort_related_unit, addPort_related_unit, updatePort_related_unit } from "@/api/transport/port_related_unit";

export default {
  name: "Port_related_unit",
  dicts: ['jiayuhua_port_related_unit_fee'],
  data() {
    return {
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 子表选中数据
      checkedPortRelatedUnitFee: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 港口相关单位表格数据
      port_related_unitList: [],
      // 港口相关单位费用表格数据
      portRelatedUnitFeeList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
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
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        principal: [
          { required: true, message: "我司负责人id不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询港口相关单位列表 */
    getList() {
      this.loading = true;
      listPort_related_unit(this.queryParams).then(response => {
        this.port_related_unitList = response.rows;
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
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      };
      this.portRelatedUnitFeeList = [];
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
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加港口相关单位";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getPort_related_unit(id).then(response => {
        this.form = response.data;
        this.portRelatedUnitFeeList = response.data.portRelatedUnitFeeList;
        this.open = true;
        this.title = "修改港口相关单位";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.form.portRelatedUnitFeeList = this.portRelatedUnitFeeList;
          if (this.form.id != null) {
            updatePort_related_unit(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addPort_related_unit(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除港口相关单位编号为"' + ids + '"的数据项？').then(function() {
        return delPort_related_unit(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
	/** 港口相关单位费用序号 */
    rowPortRelatedUnitFeeIndex({ row, rowIndex }) {
      row.index = rowIndex + 1;
    },
    /** 港口相关单位费用添加按钮操作 */
    handleAddPortRelatedUnitFee() {
      let obj = {};
      obj.name = "";
      obj.type = "";
      obj.fee = "";
      this.portRelatedUnitFeeList.push(obj);
    },
    /** 港口相关单位费用删除按钮操作 */
    handleDeletePortRelatedUnitFee() {
      if (this.checkedPortRelatedUnitFee.length == 0) {
        this.$modal.msgError("请先选择要删除的港口相关单位费用数据");
      } else {
        const portRelatedUnitFeeList = this.portRelatedUnitFeeList;
        const checkedPortRelatedUnitFee = this.checkedPortRelatedUnitFee;
        this.portRelatedUnitFeeList = portRelatedUnitFeeList.filter(function(item) {
          return checkedPortRelatedUnitFee.indexOf(item.index) == -1
        });
      }
    },
    /** 复选框选中数据 */
    handlePortRelatedUnitFeeSelectionChange(selection) {
      this.checkedPortRelatedUnitFee = selection.map(item => item.index)
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('transport/port_related_unit/export', {
        ...this.queryParams
      }, `port_related_unit_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
