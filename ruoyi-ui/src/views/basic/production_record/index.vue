<template>
  <div class="app-container">
    <el-form class="search-box" :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="产值记录编号" prop="code">
        <el-input
          v-model="queryParams.code"
          placeholder="请输入产值记录编号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <!-- <el-form-item label="客户编号" prop="customerId">
        <el-input
          v-model="queryParams.customerId"
          placeholder="请输入客户编号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="客户名称" prop="customerName">
        <el-input
          v-model="queryParams.customerName"
          placeholder="请输入客户名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="代理商编号" prop="agentId">
        <el-input
          v-model="queryParams.agentId"
          placeholder="请输入代理商编号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="代理商名称" prop="agentName">
        <el-input
          v-model="queryParams.agentName"
          placeholder="请输入代理商名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item> -->
      <el-form-item label="产值" prop="productionValue">
        <el-input
          v-model="queryParams.productionValue"
          placeholder="请输入产值"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <!-- <el-form-item label="日期" prop="recordDay">
        <el-input
          v-model="queryParams.recordDay"
          placeholder="请输入日期"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="审批状态" prop="approvalStatus">
        <el-select v-model="queryParams.approvalStatus" placeholder="请选择审批状态" clearable>
          <el-option
            v-for="dict in dict.type.beta_common_approval_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item> -->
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
          v-hasPermi="['basic:production_record:add']"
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
          v-hasPermi="['basic:production_record:edit']"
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
          v-hasPermi="['basic:production_record:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['basic:production_record:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="production_recordList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="编号" align="center" prop="id" width="120" />
      <el-table-column label="产值记录编号" align="center" prop="code" />
<!--      <el-table-column label="客户编号" align="center" prop="customerId" />-->
<!--      <el-table-column label="客户名称" align="center" prop="customerName" />-->
<!--      <el-table-column label="代理商编号" align="center" prop="agentId" />-->
<!--      <el-table-column label="代理商名称" align="center" prop="agentName" />-->
      <el-table-column label="产值" align="center" prop="productionValue" />
      <el-table-column label="日期" align="center" prop="recordDay" />
      <el-table-column label="审批状态" align="center" prop="approvalStatus">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.beta_common_approval_status" :value="scope.row.approvalStatus"/>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" width="180" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            v-if="scope.row.approvalStatus !== '审批通过'"
            size="mini"
            type="text"
            icon="el-icon-s-check"
            @click="handleExamine(scope.row)"
            v-hasPermi="['basic:production_record:edit']"
          >审批</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['basic:production_record:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['basic:production_record:remove']"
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

    <el-dialog :title="title" :visible.sync="examineOpen" width="620px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px" class="m-t-lg p-r-lg">
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="审批状态" prop="approvalStatus">
              <el-radio-group v-model="form.approvalStatus">
                <el-radio
                  v-for="dict in dict.type.beta_common_approval_status"
                  :key="dict.value"
                  :label="dict.value"
                >{{dict.label}}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>



    <!-- 添加或修改产值记录对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="620px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px" class="m-t-lg p-r-lg">
        <el-row :gutter="20">
          <!-- <el-col :span="12">
            <el-form-item label="产值记录编号" prop="code">
              <el-input v-model="form.code" placeholder="请输入产值记录编号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="客户编号" prop="customerId">
              <el-input v-model="form.customerId" placeholder="请输入客户编号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="客户名称" prop="customerName">
              <el-input v-model="form.customerName" placeholder="请输入客户名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="代理商编号" prop="agentId">
              <el-input v-model="form.agentId" placeholder="请输入代理商编号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="代理商名称" prop="agentName">
              <el-input v-model="form.agentName" placeholder="请输入代理商名称" />
            </el-form-item>
          </el-col> -->
          <el-col :span="24">
            <el-form-item label="产成品选择" prop="itemList">
              <finished-product-selector v-model="form.itemList" @change="handleProductChange" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="产值" prop="productionValue">
              <el-input v-model="form.productionValue" placeholder="系统自动计算" readonly />
              <div class="el-form-item__help">产值将根据选择的产成品自动计算</div>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="日期" prop="recordDay">
              <el-date-picker
                v-model="form.recordDay"
                type="date"
                value-format="yyyy-MM-dd"
                placeholder="选择日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <!-- <el-col :span="12">
            <el-form-item label="审批状态" prop="approvalStatus">
              <el-radio-group v-model="form.approvalStatus">
                <el-radio
                  v-for="dict in dict.type.beta_common_approval_status"
                  :key="dict.value"
                  :label="dict.value"
                >{{dict.label}}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col> -->
          <!-- <el-col :span="12">
            <el-form-item label="删除标志" prop="delFlag">
              <el-input v-model="form.delFlag" placeholder="请输入删除标志" />
            </el-form-item>
          </el-col> -->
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
import { listProduction_record, getProduction_record, delProduction_record, addProduction_record, updateProduction_record } from "@/api/basic/production_record";
import FinishedProductSelector from "@/components/FinishedProductSelector";

export default {
  name: "Production_record",
  components: {
    FinishedProductSelector
  },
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
  dicts: ['beta_common_approval_status'],
  data() {
    return {
      selection: [],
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
      // 产值记录表格数据
      production_recordList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      examineOpen: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        code: null,
        customerId: null,
        customerName: null,
        agentId: null,
        agentName: null,
        productionValue: null,
        recordDay: null,
        approvalStatus: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询产值记录列表 */
    getList() {
      this.loading = true;
      listProduction_record(this.queryParams).then(response => {
        this.production_recordList = response.rows;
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
        customerId: null,
        customerName: null,
        agentId: null,
        agentName: null,
        productionValue: null,
        itemList: [],
        recordDay: null,
        approvalStatus: '审批中',
        delFlag: null,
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
      this.title = "添加产值记录";
    },
    handleExamine(row) {
      this.reset();
      const id = row.id || this.ids
      getProduction_record(id).then(response => {
        this.form = response.data;
        this.examineOpen = true;
        this.title = "审批产值记录";
      });
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getProduction_record(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改产值记录";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateProduction_record(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.examineOpen = false;
              this.getList();
            });
          } else {
            addProduction_record(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.examineOpen = false;
              this.getList();
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除产值记录编号为"' + ids + '"的数据项？').then(function() {
        return delProduction_record(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('basic/production_record/export', {
        ...this.queryParams
      }, `production_record_${new Date().getTime()}.xlsx`)
    },

    /** 产成品选择变化处理 */
    handleProductChange(itemList) {
      // 计算总产值
      const totalValue = itemList.reduce((sum, item) => {
        return sum + (parseFloat(item.totalValue) || 0);
      }, 0);
      this.form.productionValue = totalValue.toFixed(2);
    }
  }
};
</script>

<style scoped>
.el-form-item__help {
  font-size: 12px;
  color: #909399;
  margin-top: 4px;
}
</style>
