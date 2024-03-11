<template>
  <div class="app-container">
    <el-form v-show="showSearch" ref="queryForm" :inline="true" :model="queryParams" label-width="68px" size="small">
      <el-form-item label="客户id" prop="companyId">
        <el-input
          v-model="queryParams.companyId"
          clearable
          placeholder="请输入客户id"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="客户名称" prop="companyName">
        <el-input
          v-model="queryParams.companyName"
          clearable
          placeholder="请输入客户名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="拜访状态: 0-未拜访;1-已拜访" prop="visitStatus">
        <el-select v-model="queryParams.visitStatus" clearable placeholder="请选择拜访状态: 0-未拜访;1-已拜访">
          <el-option
            v-for="dict in dict.type.jiayuhua_company_visit_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="我司负责人id" prop="responsePersonId">
        <el-input
          v-model="queryParams.responsePersonId"
          clearable
          placeholder="请输入我司负责人id"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="我司负责人名称" prop="responsePersonName">
        <el-input
          v-model="queryParams.responsePersonName"
          clearable
          placeholder="请输入我司负责人名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="拜访时间">
        <el-date-picker
          v-model="daterangeVisitDate"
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

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:visit_record:add']"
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
          v-hasPermi="['business:visit_record:edit']"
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
          v-hasPermi="['business:visit_record:remove']"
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
          v-hasPermi="['business:visit_record:export']"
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

    <el-table v-loading="loading" :data="visit_recordList" @selection-change="handleSelectionChange">
      <el-table-column align="center" type="selection" width="55"/>
      <el-table-column align="center" label="拜访记录ID" prop="storageAgreementId"/>
      <el-table-column align="center" label="客户id" prop="companyId"/>
      <el-table-column align="center" label="客户名称" prop="companyName"/>
      <el-table-column align="center" label="拜访状态: 0-未拜访;1-已拜访" prop="visitStatus">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_company_visit_status" :value="scope.row.visitStatus"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="我司负责人id" prop="responsePersonId"/>
      <el-table-column align="center" label="我司负责人名称" prop="responsePersonName"/>
      <el-table-column align="center" label="拜访时间" prop="visitDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.visitDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" class-name="small-padding fixed-width" label="操作">
        <template slot-scope="scope">
          <el-button
            v-hasPermi="['business:visit_record:edit']"
            icon="el-icon-edit"
            size="mini"
            type="text"
            @click="handleUpdate(scope.row)"
          >修改
          </el-button>
          <el-button
            v-hasPermi="['business:visit_record:remove']"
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

    <!-- 添加或修改拜访记录对话框 -->
    <el-dialog :title="title" :visible.sync="open" append-to-body width="500px">
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="客户id" prop="companyId">
          <el-input v-model="form.companyId" placeholder="请输入客户id"/>
        </el-form-item>
        <el-form-item label="客户名称" prop="companyName">
          <el-input v-model="form.companyName" placeholder="请输入客户名称"/>
        </el-form-item>
        <el-form-item label="拜访状态: 0-未拜访;1-已拜访" prop="visitStatus">
          <el-select v-model="form.visitStatus" placeholder="请选择拜访状态: 0-未拜访;1-已拜访">
            <el-option
              v-for="dict in dict.type.jiayuhua_company_visit_status"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="我司负责人id" prop="responsePersonId">
          <el-input v-model="form.responsePersonId" placeholder="请输入我司负责人id"/>
        </el-form-item>
        <el-form-item label="我司负责人名称" prop="responsePersonName">
          <el-input v-model="form.responsePersonName" placeholder="请输入我司负责人名称"/>
        </el-form-item>
        <el-form-item label="拜访时间" prop="visitDate">
          <el-date-picker v-model="form.visitDate"
                          clearable
                          placeholder="请选择拜访时间"
                          type="date"
                          value-format="yyyy-MM-dd">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="备注">
          <editor v-model="form.remark" :min-height="192"/>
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
  addVisit_record,
  delVisit_record,
  getVisit_record,
  listVisit_record,
  updateVisit_record
} from "@/api/business/visit_record";

export default {
  name: "Visit_record",
  dicts: ['jiayuhua_company_visit_status'],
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
      // 拜访记录表格数据
      visit_recordList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 备注时间范围
      daterangeVisitDate: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        companyId: null,
        companyName: null,
        visitStatus: null,
        responsePersonId: null,
        responsePersonName: null,
        visitDate: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {}
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询拜访记录列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.daterangeVisitDate && '' != this.daterangeVisitDate) {
        this.queryParams.params["beginVisitDate"] = this.daterangeVisitDate[0];
        this.queryParams.params["endVisitDate"] = this.daterangeVisitDate[1];
      }
      listVisit_record(this.queryParams).then(response => {
        this.visit_recordList = response.rows;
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
        storageAgreementId: null,
        companyId: null,
        companyName: null,
        visitStatus: null,
        responsePersonId: null,
        responsePersonName: null,
        visitDate: null,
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
      this.daterangeVisitDate = [];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.storageAgreementId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加拜访记录";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const storageAgreementId = row.storageAgreementId || this.ids
      getVisit_record(storageAgreementId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改拜访记录";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.storageAgreementId != null) {
            updateVisit_record(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addVisit_record(this.form).then(response => {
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
      const storageAgreementIds = row.storageAgreementId || this.ids;
      this.$modal.confirm('是否确认删除拜访记录编号为"' + storageAgreementIds + '"的数据项？').then(function () {
        return delVisit_record(storageAgreementIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/visit_record/export', {
        ...this.queryParams
      }, `visit_record_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
