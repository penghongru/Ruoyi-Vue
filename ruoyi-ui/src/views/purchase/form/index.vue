<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="100px">
      <el-form-item label="合同号" prop="contractNo">
        <el-input
            v-model="queryParams.contractNo"
            placeholder="请输入合同号"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="采购时间" prop="purchaseDate">
        <el-date-picker clearable
                        v-model="queryParams.purchaseDate"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择采购时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="供应商" prop="supplierName">
        <el-input
            v-model="queryParams.supplierName"
            placeholder="请输入供应商"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="供应商负责人" prop="supplierResponsibleName">
        <el-input
            v-model="queryParams.supplierResponsibleName"
            placeholder="请输入供应商负责人"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="融资方1" prop="financier1">
        <el-input
            v-model="queryParams.financier1"
            placeholder="请输入融资方1"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="融资协议1" prop="financierNo1">
        <el-input
            v-model="queryParams.financierNo1"
            placeholder="请输入融资协议1"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="融资方2" prop="financier2">
        <el-input
            v-model="queryParams.financier2"
            placeholder="请输入融资方2"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="融资协议2" prop="financierNo2">
        <el-input
            v-model="queryParams.financierNo2"
            placeholder="请输入融资协议2"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="成本" prop="cost">
        <el-input
            v-model="queryParams.cost"
            placeholder="请输入成本"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="类型" prop="type">
        <el-select v-model="queryParams.type" placeholder="请选择类型" clearable>
          <el-option
              v-for="dict in dict.type.jiayuhua_purchase_type"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
          />
        </el-select>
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
            v-hasPermi="['purchase:form:add']"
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
            v-hasPermi="['purchase:form:edit']"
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
            v-hasPermi="['purchase:form:remove']"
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
            v-hasPermi="['purchase:form:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="formList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="合同号" align="center" prop="contractNo"/>
      <el-table-column label="采购时间" align="center" prop="purchaseDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.purchaseDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="供应商" align="center" prop="supplierName"/>
      <el-table-column label="供应商负责人" align="center" prop="supplierResponsibleName"/>
      <el-table-column label="融资方1" align="center" prop="financier1"/>
      <el-table-column label="融资协议1" align="center" prop="financierNo1"/>
      <el-table-column label="融资方2" align="center" prop="financier2"/>
      <el-table-column label="融资协议2" align="center" prop="financierNo2"/>
      <el-table-column label="成本" align="center" prop="cost">
        <template slot-scope="scope">
          <div>{{calculatorPurchaseCost(scope.row)}}</div>
        </template>
      </el-table-column>
      <el-table-column label="类型" align="center" prop="type">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_purchase_type" :value="scope.row.type"/>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-time"
            @click="handleDetail(scope.row)"
          >详情
          </el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['purchase:form:edit']"
          >修改
          </el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['purchase:form:remove']"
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

    <!-- 添加或修改采购单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="800px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="合同号" prop="contractNo">
          <el-input v-model="form.contractNo" placeholder="请输入合同号"/>
        </el-form-item>
        <el-form-item label="采购时间" prop="purchaseDate">
          <el-date-picker clearable
                          v-model="form.purchaseDate"
                          type="date"
                          value-format="yyyy-MM-dd"
                          placeholder="请选择采购时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="供应商" prop="supplierName">
          <template>
            <section class="p-10">
              <el-select v-model="form.supplierName" placeholder="请选择供应商" filterable
                         :filter-method="supplierFilter" @change="onSupplierChange">
                <el-option v-for="item in supplierList" :key="item.id" :label="item.unitName" :value="item.id"/>
              </el-select>
            </section>
          </template>
        </el-form-item>
        <el-form-item label="供应商负责人" prop="supplierResponsibleName">
          <template>
            <section class="p-10">
              <el-select v-model="form.supplierResponsibleName" placeholder="请选择供应商负责人" filterable
                         :filter-method="userFilter" @change="onUserChange">
                <el-option v-for="item in userList" :key="item.userId" :label="item.nickName" :value="item.userId"/>
              </el-select>
            </section>
          </template>
        </el-form-item>
        <el-form-item label="融资协议1" prop="financierNo1">
          <template>
            <section class="p-10">
              <el-select v-model="form.financierNo1" placeholder="请选择融资协议1" filterable
                         :filter-method="financingFilter1" @change="onFinancing1Change">
                <el-option v-for="item in financingList1" :key="item.id" :label="item.fromNo"
                           :value="item.id">
                  <div>{{ item.fromNo }} - {{item.relatedFinanciersName}}</div>
                </el-option>
              </el-select>
            </section>
          </template>
        </el-form-item>
        <el-form-item label="融资方1" prop="financier1">
          <el-input v-model="form.financier1" placeholder="融资方1" :disabled="true"/>
        </el-form-item>
        <el-form-item label="融资协议2" prop="financierNo2">
          <template>
            <section class="p-10">
              <el-select v-model="form.financierNo2" placeholder="请选择融资协议2" filterable
                         :filter-method="financingFilter2" @change="onFinancing2Change">
                <el-option v-for="item in financingList2" :key="item.id" :label="item.fromNo"
                           :value="item.id">
                  <div>{{ item.fromNo }} - {{item.relatedFinanciersName}}</div>
                </el-option>
              </el-select>
            </section>
          </template>
        </el-form-item>
        <el-form-item label="融资方2" prop="financier2">
          <el-input v-model="form.financier2" placeholder="融资方2" :disabled="true"/>
        </el-form-item>
        <el-form-item label="类型" prop="type">
          <el-select v-model="form.type" placeholder="请选择类型">
            <el-option
                v-for="dict in dict.type.jiayuhua_purchase_type"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
            ></el-option>
          </el-select>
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
import {listForm, getForm, delForm, addForm, updateForm} from "@/api/purchase/form";
import {listSupplier} from "@/api/relation/supplier";
import {listPurchase_financing_agreement} from "@/api/purchase/purchase_financing_agreement";
import {searchUserByName} from "@/api/system/user";
import {calculatorPurchaseCost} from "@/utils/calculatorUtil";

export default {
  name: "Form",
  dicts: ['jiayuhua_purchase_type'],
  data() {
    return {
      supplierList: [],
      userList: [],
      financingList1: [],
      financingList2: [],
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
      // 采购单表格数据
      formList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        contractNo: null,
        purchaseDate: null,
        supplierName: null,
        supplierResponsibleName: null,
        financier1: null,
        financierNo1: null,
        financier2: null,
        financierNo2: null,
        cost: null,
        type: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        contractNo: [
          {required: true, message: "合同号不能为空", trigger: "blur"}
        ],
      }
    };
  },
  created() {
    this.getList();
    this.getSupplierList('');
    this.getUserList('');
    this.getFinancingList1('');
    this.getFinancingList2('');
  },
  methods: {
    calculatorPurchaseCost,

    /** 跳转采购单详情 **/
    handleDetail(row) {
      this.$tab.openPage('采购单详情', '/buy/form_detail', {contractNo: row.contractNo,})
    },
    onSupplierChange(data) {
      this.supplierList.forEach(supplier => {
        if (supplier.id === data) {
          this.form.supplier = supplier.id;
          this.form.supplierName = supplier.unitName;
        }
      })
    },
    onUserChange(data) {
      this.userList.forEach(user => {
        if (user.userId === data) {
          this.form.supplierResponsible = user.userId;
          this.form.supplierResponsibleName = user.nickName;
        }
      })
    },
    onFinancing1Change(data) {
      this.financingList1.forEach(financing => {
        if (financing.id === data) {
          this.form.financier1 = financing.relatedFinanciersName;
          this.form.financierNo1 = financing.fromNo;
        }
      })
    },
    onFinancing2Change(data) {
      this.financingList2.forEach(financing => {
        if (financing.id === data) {
          this.form.financier2 = financing.relatedFinanciersName;
          this.form.financierNo2 = financing.fromNo;
        }
      })
    },
    supplierFilter(val) {
      this.form.supplierName = val;
      this.getSupplierList(val);
    },
    userFilter(val) {
      this.form.supplierResponsibleName = val;
      this.getUserList(val)
    },
    financingFilter1(val) {
      this.form.financierNo1 = val;
      this.getFinancingList1(val)
    },
    financingFilter2(val) {
      this.form.financierNo2 = val;
      this.getFinancingList2(val)
    },
    getSupplierList(keyword) {
      listSupplier({
        unitName: keyword
      }).then(res => {
        this.supplierList = res.rows;
      })
    },
    getUserList(keyword) {
      searchUserByName(keyword).then(res => {
        this.userList = res.data;
      })
    },
    getFinancingList1(keyword) {
      listPurchase_financing_agreement({
        fromNo: keyword
      }).then(res => {
        this.financingList1 = res.rows;
      })
    },
    getFinancingList2(keyword) {
      listPurchase_financing_agreement({
        fromNo: keyword
      }).then(res => {
        this.financingList2 = res.rows;
      })
    },
    /** 查询采购单列表 */
    getList() {
      this.loading = true;
      listForm(this.queryParams).then(response => {
        this.formList = response.rows;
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
        contractNo: null,
        purchaseDate: null,
        supplier: null,
        supplierName: null,
        supplierResponsible: null,
        supplierResponsibleName: null,
        financier1: null,
        financierNo1: null,
        financier2: null,
        financierNo2: null,
        cost: null,
        type: null,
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
      this.title = "添加采购单";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getForm(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改采购单";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateForm(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addForm(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除采购单编号为"' + ids + '"的数据项？').then(function () {
        return delForm(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('purchase/form/export', {
        ...this.queryParams
      }, `form_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
