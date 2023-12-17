<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="供应商" prop="supplierId" v-if="!dialog">
        <supplier-select v-model="queryParams.supplierId"/>
      </el-form-item>
      <el-form-item label="负责人" prop="belong">
        <user-select v-model="queryParams.principal"/>
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_customer_visit_status"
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
          v-hasPermi="['purchase:supplier_visit_record:add']"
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
          v-hasPermi="['purchase:supplier_visit_record:edit']"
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
          v-hasPermi="['purchase:supplier_visit_record:remove']"
        >删除
        </el-button>
      </el-col>
      <el-col :span="1.5" v-if="false">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['purchase:supplier_visit_record:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="supplier_visit_recordList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="供应商" align="center" prop="supplierInfo.name">
        <template slot-scope="scope">
          <div style="color: #4AB7BD;cursor: pointer" @click="displayInfo(scope.row)">{{ scope.row.supplierInfo.name }}
          </div>
        </template>
      </el-table-column>
      <el-table-column label="拜访内容" align="center" prop="content">
        <template slot-scope="scope">
          <div v-html="scope.row.content"/>
        </template>
      </el-table-column>
      <el-table-column label="状态" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_customer_visit_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="负责人" align="center" prop="principalInfo.userName"/>
      <el-table-column label="拜访时间时间" align="center" prop="visitExpiry" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.visitExpiry, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" fixed="right">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['purchase:supplier_visit_record:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['purchase:supplier_visit_record:remove']"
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

    <!-- 添加或修改供应商拜访记录对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="60vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="120px">
        <el-divider>供应商拜访记录信息</el-divider>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="供应商" prop="supplierId">
              <supplier-select v-model="form.supplierId" :disable="dialog || editStatus.disable"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="负责人" prop="invoiceTaxId">
              <user-select v-model="form.principal" :disable="editStatus.disable"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="状态" prop="status">
              <el-select v-model="form.status" placeholder="请选择状态" :disabled="editStatus.disable">
                <el-option
                  v-for="dict in dict.type.jiayuhua_customer_visit_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="拜访时间时间" prop="visitExpiry">
              <el-date-picker clearable :disabled="editStatus.disable"
                              v-model="form.visitExpiry"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择拜访时间时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="拜访内容">
              <editor v-model="form.content" :min-height="192" :read-only="editStatus.disable"/>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div v-if="!editStatus.disable" slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

  </div>
</template>

<script>
import {
  listSupplier_visit_record,
  getSupplier_visit_record,
  delSupplier_visit_record,
  addSupplier_visit_record,
  updateSupplier_visit_record
} from "@/api/purchase/supplier_visit_record";
import {listPort, getPort, delPort, addPort, updatePort} from "@/api/basic/port";
import UserSelect from "@/components/SysUser/UserSelect.vue";
import SupplierSelect from "@/components/supplier/SupplierSelect.vue";

export default {
  components: {SupplierSelect, UserSelect},
  dicts: ['jiayuhua_customer_visit_status'],
  props: {
    value: {
      type: Number
    },
    dialog: {
      type: Boolean,
      default: false,
    }
  },
  data() {
    return {
      editStatus: {
        disable: false,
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
      // 供应商拜访记录表格数据
      supplier_visit_recordList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 拜访时间时间时间范围
      daterangeVisitExpiry: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        supplierId: this.value,
        content: null,
        status: null,
        principal: null,
        visitExpiry: null,
      },
      // 表单参数
      form: {
        supplierId: this.value
      },
      // 表单校验
      rules: {
        supplierId: [
          {required: true, message: "供应商id不能为空", trigger: "blur"}
        ],
        principal: [
          {required: true, message: "我司负责人id不能为空", trigger: "blur"}
        ],
        visitExpiry: [
          {required: true, message: "拜访时间时间不能为空", trigger: "blur"}
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询供应商拜访记录列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.daterangeVisitExpiry && '' != this.daterangeVisitExpiry) {
        this.queryParams.params["beginVisitExpiry"] = this.daterangeVisitExpiry[0];
        this.queryParams.params["endVisitExpiry"] = this.daterangeVisitExpiry[1];
      }
      listSupplier_visit_record(this.queryParams).then(response => {
        this.supplier_visit_recordList = response.rows;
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
        supplierId: this.value,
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
      console.log(this.queryParams)
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.daterangeVisitExpiry = [];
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
      this.editStatus.disable = false;
      this.open = true;
      this.title = "添加供应商拜访记录";
    },
    displayInfo(row) {
      this.reset();
      const id = row.id || this.ids
      getSupplier_visit_record(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.form.supplierId = this.dialog ? this.value : null;
        this.editStatus.disable = true;
        this.title = "供应商拜访记录信息";
      });
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getSupplier_visit_record(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.editStatus.disable = false;
        this.title = "修改供应商拜访记录";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.form.supplierId = this.value;
          if (this.form.id != null) {
            updateSupplier_visit_record(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addSupplier_visit_record(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除供应商拜访记录编号为"' + ids + '"的数据项？').then(function () {
        return delSupplier_visit_record(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('purchase/supplier_visit_record/export', {
        ...this.queryParams
      }, `supplier_visit_record_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
