<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="客户" prop="companyId" v-if="!dialog">
        <template v-if="type === '供应商'">
          <supplier-select v-model="queryParams.companyId"/>
        </template>
        <template v-if="type === '销售客户'">
          <supplier-select v-model="queryParams.companyId"/>
        </template>
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_visit_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="负责人" prop="principal">
        <user-select v-model="queryParams.principal"/>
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
          v-hasPermi="['basic:visit_record:add']"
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
          v-hasPermi="['basic:visit_record:edit']"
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
          v-hasPermi="['basic:visit_record:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5" v-if="false">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['basic:visit_record:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="visit_recordList" @row-click="handleInfoDisplay" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="客户" align="center" prop="companyInfo.name" />
      <el-table-column label="状态" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_visit_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="我司负责人" align="center" prop="principalInfo.userName" />
      <el-table-column label="拜访时间" align="center" prop="visitExpiry" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.visitExpiry, '{y}-{m}-{d}') }}</span>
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


    <!-- 拜访记录信息对话框 -->
    <el-dialog :visible.sync="infoDisplay.open" width="60vw"
               append-to-body>
      <el-descriptions style="margin-top: 20px" title="拜访记录信息" :column="4"  border>
        <template slot="extra">
          <el-button type="primary" size="small" @click="handleUpdate(form)">修改</el-button>
          <el-button type="primary" size="small" @click="handleDelete(form)">删除</el-button>
        </template>
        <el-descriptions-item label="客户">
          {{checkParam(form.companyInfo,) ? '' : form.companyInfo.name}}
        </el-descriptions-item>
        <el-descriptions-item label="状态">
          {{form.status}}
        </el-descriptions-item>
        <el-descriptions-item label="我司负责人">
          {{checkParam(form.principalInfo) ? '': form.principalInfo.userName}}
        </el-descriptions-item>
        <el-descriptions-item label="拜访时间">
          {{parseTime(form.visitExpiry, '{y}-{m}-{d}')}}
        </el-descriptions-item>
        <el-descriptions-item label="拜访内容">
          <div v-html="form.content"/>
        </el-descriptions-item>
      </el-descriptions>
    </el-dialog>

    <!-- 添加或修改拜访记录对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="60vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="客户" prop="companyId">
              <template v-if="type === '销售客户'">
                <customer-select v-model="form.companyId" :disable="dialog"/>
              </template>
              <template v-if="type === '供应商'">
                <supplier-select v-model="form.companyId" :disable="dialog"/>
              </template>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="状态" prop="status">
              <el-select v-model="form.status" placeholder="请选择状态">
                <el-option
                  v-for="dict in dict.type.jiayuhua_visit_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="我司负责人" prop="principal">
              <user-select v-model="form.principal"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="拜访时间" prop="visitExpiry">
              <el-date-picker clearable
                              v-model="form.visitExpiry"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择拜访时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="拜访内容">
              <editor v-model="form.content" :min-height="192"/>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listVisit_record, getVisit_record, delVisit_record, addVisit_record, updateVisit_record } from "@/api/basic/visit_record";
import UserSelect from "@/components/SysUser/UserSelect.vue";
import CustomerSelect from "@/components/Customer/CustomerSelect.vue";
import SupplierSelect from "@/components/supplier/SupplierSelect.vue";
import {checkParam} from "../../utils/ruoyi";

export default {
  components: {SupplierSelect, CustomerSelect, UserSelect},
  props: {
    value: {
      type: Number
    },
    dialog: {
      type: Boolean,
      default: false,
    },
    type: {
      type: String,
      default: null,
    }
  },
  watch: {
    value: {
      handler(newValue) {
        this.queryParams.companyId = newValue;
        this.getList();
      }
    },
  },
  dicts: ['jiayuhua_visit_status'],
  data() {
    return {
      // 信息弹窗
      infoDisplay: {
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
      // 拜访记录表格数据
      visit_recordList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        type: this.type,
        companyId: this.value,
        content: null,
        status: null,
        principal: null,
        visitExpiry: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        visitExpiry: [
          { required: true, message: "拜访时间不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    checkParam,
    /** 查询拜访记录列表 */
    getList() {
      this.loading = true;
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
        id: null,
        type: this.type,
        companyId: this.value,
        content: null,
        status: null,
        principal: null,
        visitExpiry: null,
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
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 行点击按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加拜访记录";
    },
    /** 修改按钮操作 */
    handleInfoDisplay(row) {
      this.reset();
      const id = row.id || this.ids
      getVisit_record(id).then(response => {
        this.form = response.data;
        this.infoDisplay.open = true;
      });
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.open = true;
      this.title = "修改拜访记录";
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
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
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除拜访记录编号为"' + ids + '"的数据项？').then(function() {
        return delVisit_record(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
        this.infoDisplay.open = false;
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('basic/visit_record/export', {
        ...this.queryParams
      }, `visit_record_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
