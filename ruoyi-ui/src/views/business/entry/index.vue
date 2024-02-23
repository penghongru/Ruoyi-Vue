<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="客户名称" prop="customerName">
        <el-input
          v-model="queryParams.customerName"
          placeholder="请输入客户名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="手机号码" prop="customerPhone">
        <el-input
          v-model="queryParams.customerPhone"
          placeholder="请输入手机号码"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="车牌号" prop="numberPlate">
        <el-input
          v-model="queryParams.numberPlate"
          placeholder="请输入车牌号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="验车状态" prop="checkStatus">
        <el-select v-model="queryParams.checkStatus" placeholder="请选择验车状态" clearable>
          <el-option
            v-for="dict in dict.type.hki_car_check_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="保险状态" prop="policyStatus">
        <el-select v-model="queryParams.policyStatus" placeholder="请选择保险状态" clearable>
          <el-option
            v-for="dict in dict.type.hki_policy_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="保单号" prop="policyNumber">
        <el-input
          v-model="queryParams.policyNumber"
          placeholder="请输入保单号"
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
          v-hasPermi="['business:entry:add']"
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
          v-hasPermi="['business:entry:edit']"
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
          v-hasPermi="['business:entry:remove']"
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
          v-hasPermi="['business:entry:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="entryList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="客户名称" align="center" prop="customerName"/>
      <el-table-column label="手机号码" align="center" prop="customerPhone" />
      <el-table-column label="车牌号" align="center" prop="numberPlate"/>
      <el-table-column label="入境日期" align="center" prop="entryDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.entryDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="离境日期" align="center" prop="leaveDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.leaveDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="验车状态" align="center" prop="checkStatus">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.hki_car_check_status" :value="scope.row.checkStatus"/>
        </template>
      </el-table-column>
      <el-table-column label="保险状态" align="center" prop="policyStatus">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.hki_policy_status" :value="scope.row.policyStatus"/>
        </template>
      </el-table-column>
      <el-table-column label="保单号" align="center" prop="policyNumber"/>
      <el-table-column label="保险截止日期" align="center" prop="policyEndDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.policyEndDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="下次验单日期" align="center" prop="nextCheckDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.nextCheckDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['business:entry:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['business:entry:remove']"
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

    <!-- 添加或修改入境信息对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="客户" prop="customerId">
          <div @click="selectCustomer">
            <el-input v-model="form.customerName" placeholder="请选择客户" readonly/>
          </div>
        </el-form-item>
        <el-form-item label="手机号码" prop="customerPhone">
          <el-input v-model="form.customerPhone" placeholder="请输入手机号码" disabled />
        </el-form-item>
        <el-form-item label="车牌号" prop="numberPlate">
          <el-input v-model="form.numberPlate" placeholder="请输入车牌号"/>
        </el-form-item>
        <el-form-item label="入境日期" prop="entryDate">
          <el-date-picker clearable
                          v-model="form.entryDate"
                          type="date"
                          value-format="yyyy-MM-dd"
                          placeholder="请选择入境日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="离境日期" prop="leaveDate">
          <el-date-picker clearable
                          v-model="form.leaveDate"
                          type="date"
                          value-format="yyyy-MM-dd"
                          placeholder="请选择离境日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="验车状态" prop="checkStatus">
          <el-select v-model="form.checkStatus" placeholder="请选择验车状态">
            <el-option
              v-for="dict in dict.type.hki_car_check_status"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="保险状态" prop="policyStatus">
          <el-select v-model="form.policyStatus" placeholder="请选择保险状态">
            <el-option
              v-for="dict in dict.type.hki_policy_status"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="保单号" prop="policyNumber">
          <el-input v-model="form.policyNumber" placeholder="请输入保单号"/>
        </el-form-item>
        <el-form-item label="保险截止日期" prop="policyEndDate">
          <el-date-picker clearable
                          v-model="form.policyEndDate"
                          type="date"
                          value-format="yyyy-MM-dd"
                          placeholder="请选择保险截止日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="下次验单日期" prop="nextCheckDate">
          <el-date-picker clearable
                          v-model="form.nextCheckDate"
                          type="date"
                          value-format="yyyy-MM-dd"
                          placeholder="请选择下次验单日期">
          </el-date-picker>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <el-dialog title="选择客户" :visible.sync="customerSelect.open" width="60vw" append-to-body>
      <customer :single-select="true" @onSingleSelect="customerSelected"/>
    </el-dialog>
  </div>
</template>

<script>
import {addEntry, delEntry, getEntry, listEntry, updateEntry} from "@/api/business/entry";
import Customer from "@/views/business/customer/index.vue";

export default {
  name: "Entry",
  components: {Customer},
  dicts: ['hki_policy_status', 'hki_car_check_status'],
  data() {
    return {
      customerSelect: {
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
      // 入境信息表格数据
      entryList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        customerId: null,
        customerPhone: null,
        numberPlate: null,
        entryDate: null,
        leaveDate: null,
        checkStatus: null,
        policyStatus: null,
        policyNumber: null,
        policyEndDate: null,
        nextCheckDate: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        customerId: [
          {required: true, message: "客户不能为空", trigger: "blur"}
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询入境信息列表 */
    getList() {
      this.loading = true;
      listEntry(this.queryParams).then(response => {
        this.entryList = response.rows;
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
        entryId: null,
        customerId: null,
        numberPlate: null,
        entryDate: null,
        leaveDate: null,
        checkStatus: null,
        policyStatus: null,
        policyNumber: null,
        policyEndDate: null,
        nextCheckDate: null,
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
    selectCustomer() {
      this.customerSelect.open = true;
    },
    customerSelected(row) {
      this.form.customerId = row.customerId;
      this.form.customerName = row.customerName;
      this.form.customerPhone = row.phone;
      this.customerSelect.open = false;
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.entryId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加入境信息";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const entryId = row.entryId || this.ids
      getEntry(entryId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改入境信息";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.entryId != null) {
            updateEntry(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addEntry(this.form).then(response => {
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
      const entryIds = row.entryId || this.ids;
      this.$modal.confirm('是否确认删除入境信息编号为"' + entryIds + '"的数据项？').then(function () {
        return delEntry(entryIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/entry/export', {
        ...this.queryParams
      }, `entry_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
