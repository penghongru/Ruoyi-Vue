<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="物料名称" prop="productName">
        <el-input
          v-model="queryParams.productName"
          placeholder="请输入物料名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="日期">
        <el-date-picker
          v-model="dateRangeIoDate"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="所属店" prop="belong">
        <el-input
          v-model="queryParams.belong"
          placeholder="请输入所属店"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="审核状态" prop="audit">
        <el-select v-model="queryParams.audit" placeholder="请选择审核状态" clearable>
          <el-option
            v-for="dict in dict.type.gw_simple_audit_status"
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

    <template>
      <div>
        <el-row :gutter="20">
          <el-col :span="4">
            <el-card>
              <el-statistic
                group-separator=","
                :precision="2"
                :value="attrs.income"
                title="提货统计"
              ></el-statistic>
            </el-card>
          </el-col>
          <el-col :span="4">
            <el-card>
              <el-statistic
                group-separator=","
                :precision="2"
                :value="attrs.outgo"
                title="回桶统计"
              ></el-statistic>
            </el-card>
          </el-col>
          <el-col :span="4">
            <el-card>
              <el-statistic
                group-separator=","
                :precision="2"
                :value="attrs.returned"
                title="退桶统计"
              ></el-statistic>
            </el-card>
          </el-col>
          <el-col :span="4">
            <el-card>
              <el-statistic
                group-separator=","
                :precision="2"
                :value="attrs.stock"
                title="线上销售统计"
              ></el-statistic>
            </el-card>
          </el-col>
          <el-col :span="4">
            <el-card>
              <el-statistic
                group-separator=","
                :precision="2"
                :value="attrs.value"
                title="线下销售统计"
              ></el-statistic>
            </el-card>
          </el-col>
        </el-row>
      </div>
    </template>
    <el-row :gutter="10" class="mb8" style="margin-top: 10px">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['business:factory_mater_io_record:add']"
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
          v-hasPermi="['business:factory_mater_io_record:edit']"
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
          v-hasPermi="['business:factory_mater_io_record:remove']"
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
          v-hasPermi="['business:factory_mater_io_record:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="factory_mater_io_recordList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="编号" align="center" prop="id"/>
      <el-table-column label="物料名称" align="center" prop="productName">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.gw_factory_sales_product" :value="scope.row.productName"/>
        </template>
      </el-table-column>
      <el-table-column label="出入库日期" align="center" prop="ioDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.ioDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="所属店" align="center" prop="belong"/>
      <el-table-column label="单位" align="center" prop="unit">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.gw_factory_sales_unit" :value="scope.row.unit"/>
        </template>
      </el-table-column>
      <el-table-column label="提货" align="center" prop="income"/>
      <el-table-column label="回桶" align="center" prop="outgo"/>
      <el-table-column label="退桶" align="center" prop="returned"/>
      <el-table-column label="线上销售" align="center" prop="stock"/>
      <el-table-column label="线下销售" align="center" prop="value"/>
      <el-table-column label="图片" align="center" prop="img" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.img" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="审核状态" align="center" prop="audit">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.gw_simple_audit_status" :value="scope.row.audit"/>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark"/>
      <el-table-column label="审核" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            :disabled="scope.row.audit === '2' || scope.row.audit === '3'"
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="auditAction(scope.row,'2')"
            v-hasPermi="['business:factory_mater_io_record:audit']"
          >驳回
          </el-button>
          <el-button
            :disabled="scope.row.audit === '2' || scope.row.audit === '3'"
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="auditAction(scope.row,'1')"
            v-hasPermi="['business:factory_mater_io_record:audit']"
          >通过
          </el-button>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['business:factory_mater_io_record:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['business:factory_mater_io_record:remove']"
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

    <!-- 添加或修改前置仓销售记录对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="物料名称" prop="productName">
              <el-select v-model="form.productName" placeholder="请选择物料名称">
                <el-option
                  v-for="dict in dict.type.gw_factory_sales_product"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="出入库日期" prop="ioDate">
              <el-date-picker clearable
                              v-model="form.ioDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择出入库日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="所属店" prop="belong">
              <el-input v-model="form.belong" placeholder="请输入所属店"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="单位" prop="unit">
              <el-select v-model="form.unit" placeholder="请选择单位">
                <el-option
                  v-for="dict in dict.type.gw_factory_sales_unit"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="提货" prop="income">
              <el-input v-model="form.income" placeholder="请输入提货"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="回桶" prop="outgo">
              <el-input v-model="form.outgo" placeholder="请输入回桶"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="退桶" prop="returned">
              <el-input v-model="form.returned" placeholder="请输入退桶"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="线上销售" prop="stock">
              <el-input v-model="form.stock" placeholder="请输入线上销售"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="线下销售" prop="value">
              <el-input v-model="form.value" placeholder="请输入线下销售"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="图片" prop="img">
              <image-upload v-model="form.img"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="审核状态" prop="audit">
              <el-select v-model="form.audit" placeholder="请选择审核状态">
                <el-option
                  v-for="dict in dict.type.gw_simple_audit_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入内容"/>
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
import {
  listFactory_mater_io_record,
  getFactory_mater_io_record,
  delFactory_mater_io_record,
  addFactory_mater_io_record,
  updateFactory_mater_io_record
} from "@/api/business/factory_mater_io_record";
import {getCompany_detail, updateCompany_detail} from "@/api/business/company_detail";
import {getUserProfile} from "@/api/system/user";

export default {
  name: "Factory_mater_io_record",
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
  },
  dicts: ['gw_factory_sales_product', 'gw_factory_sales_unit', 'gw_simple_audit_status'],
  data() {
    return {
      attrs: {
        receive: 0,
        pay: 0,
      },
      userInfo: {
        nickName: '',
        roles: [],
        dept: {},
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
      // 前置仓销售记录表格数据
      factory_mater_io_recordList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 备注时间范围
      dateRangeIoDate: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        productName: null,
        ioDate: null,
        belong: null,
        unit: null,
        income: null,
        outgo: null,
        stock: null,
        value: null,
        audit: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        productName: [
          {required: true, message: "物料名称不能为空", trigger: "blur"}
        ],
        ioDate: [
          {required: true, message: "出入库日期不能为空", trigger: "blur"}
        ],
        belong: [
          {required: true, message: "所属权不能为空", trigger: "blur"}
        ],
        unit: [
          {required: true, message: "单位不能为空", trigger: "blur"}
        ],
      }
    };
  },
  created() {
    this.initLimit();
    this.getList();
  },
  methods: {
    initLimit() {
      getUserProfile().then(response => {
        this.userInfo.nickName = response.data.nickName;
        this.userInfo.roles = response.data.roles.map(role => role.roleName);
        this.userInfo.dept = response.data.dept;
      })
    },
    auditAction(row, status) {
      this.reset();
      getFactory_mater_io_record(row.id).then(response => {
        this.form = response.data;
        if (this.userInfo.roles.indexOf('admin')) {
          this.form.audit = status === '1' ? '2' : '3';
        }
        updateFactory_mater_io_record(this.form).then(response => {
          this.$modal.msgSuccess("修改成功");
          this.open = false;
          this.getList();
        });
      });
    },
    /** 查询前置仓销售记录列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.dateRangeIoDate && '' != this.dateRangeIoDate) {
        this.queryParams.params["beginIoDate"] = this.dateRangeIoDate[0];
        this.queryParams.params["endIoDate"] = this.dateRangeIoDate[1];
      }
      listFactory_mater_io_record(this.queryParams).then(response => {
        this.factory_mater_io_recordList = response.rows;
        this.attrs = response.attrs;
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
        productName: null,
        ioDate: null,
        belong: null,
        unit: null,
        income: null,
        outgo: null,
        stock: null,
        value: null,
        img: null,
        audit: null,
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
      this.dateRangeIoDate = [];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    onRowClick(row) {
      if (!this.singleSelect) {
        return;
      }
      this.$emit('onSingleSelect', row)
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加前置仓销售记录";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getFactory_mater_io_record(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改前置仓销售记录";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateFactory_mater_io_record(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addFactory_mater_io_record(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除前置仓销售记录编号为"' + ids + '"的数据项？').then(function () {
        return delFactory_mater_io_record(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/factory_mater_io_record/export', {
        ...this.queryParams
      }, `factory_mater_io_record_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
