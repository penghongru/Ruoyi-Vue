<template>
  <div class="app-container">
<!--    <el-form class="search-box" :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch"-->
<!--             label-width="68px">-->
<!--      <el-form-item label="碳排放配置编号" prop="code">-->
<!--        <el-input-->
<!--          v-model="queryParams.code"-->
<!--          placeholder="请输入碳排放配置编号"-->
<!--          clearable-->
<!--          @keyup.enter.native="handleQuery"-->
<!--        />-->
<!--      </el-form-item>-->
<!--      &lt;!&ndash; <el-form-item label="客户编号" prop="customerId">-->
<!--        <el-input-->
<!--            v-model="queryParams.customerId"-->
<!--            placeholder="请输入客户编号"-->
<!--            clearable-->
<!--            @keyup.enter.native="handleQuery"-->
<!--        />-->
<!--      </el-form-item>-->
<!--      <el-form-item label="客户名称" prop="customerName">-->
<!--        <el-input-->
<!--            v-model="queryParams.customerName"-->
<!--            placeholder="请输入客户名称"-->
<!--            clearable-->
<!--            @keyup.enter.native="handleQuery"-->
<!--        />-->
<!--      </el-form-item>-->
<!--      <el-form-item label="代理商编号" prop="agentId">-->
<!--        <el-input-->
<!--            v-model="queryParams.agentId"-->
<!--            placeholder="请输入代理商编号"-->
<!--            clearable-->
<!--            @keyup.enter.native="handleQuery"-->
<!--        />-->
<!--      </el-form-item>-->
<!--      <el-form-item label="代理商名称" prop="agentName">-->
<!--        <el-input-->
<!--            v-model="queryParams.agentName"-->
<!--            placeholder="请输入代理商名称"-->
<!--            clearable-->
<!--            @keyup.enter.native="handleQuery"-->
<!--        />-->
<!--      </el-form-item> &ndash;&gt;-->
<!--      <el-form-item label="碳排放计算比例" prop="calValue">-->
<!--        <el-input-->
<!--          v-model="queryParams.calValue"-->
<!--          placeholder="请输入碳排放计算比例"-->
<!--          clearable-->
<!--          @keyup.enter.native="handleQuery"-->
<!--        />-->
<!--      </el-form-item>-->
<!--      <el-form-item>-->
<!--        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>-->
<!--        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>-->
<!--      </el-form-item>-->
<!--    </el-form>-->

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-edit"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['basic:carbon_emission:add']"
        >配置
        </el-button>
      </el-col>
<!--      <el-col :span="1.5">-->
<!--        <el-button-->
<!--          type="success"-->
<!--          plain-->
<!--          icon="el-icon-edit"-->
<!--          size="mini"-->
<!--          :disabled="single"-->
<!--          @click="handleUpdate"-->
<!--          v-hasPermi="['basic:carbon_emission:edit']"-->
<!--        >修改-->
<!--        </el-button>-->
<!--      </el-col>-->
<!--      <el-col :span="1.5">-->
<!--        <el-button-->
<!--          type="danger"-->
<!--          plain-->
<!--          icon="el-icon-delete"-->
<!--          size="mini"-->
<!--          :disabled="multiple"-->
<!--          @click="handleDelete"-->
<!--          v-hasPermi="['basic:carbon_emission:remove']"-->
<!--        >删除-->
<!--        </el-button>-->
<!--      </el-col>-->
<!--      <el-col :span="1.5">-->
<!--        <el-button-->
<!--          type="warning"-->
<!--          plain-->
<!--          icon="el-icon-download"-->
<!--          size="mini"-->
<!--          @click="handleExport"-->
<!--          v-hasPermi="['basic:carbon_emission:export']"-->
<!--        >导出-->
<!--        </el-button>-->
<!--      </el-col>-->
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="carbon_emissionList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
<!--      <el-table-column type="selection" width="55" align="center"/>-->
<!--      <el-table-column label="编号" align="center" prop="id" width="120"/>-->
      <el-table-column label="碳排放配置编号" align="center" prop="code"/>
      <!--      <el-table-column label="客户编号" align="center" prop="customerId" />-->
      <!--      <el-table-column label="客户名称" align="center" prop="customerName" />-->
      <!--      <el-table-column label="代理商编号" align="center" prop="agentId" />-->
      <!--      <el-table-column label="代理商名称" align="center" prop="agentName" />-->
      <el-table-column label="碳排放计算比例" align="center" prop="calValue"/>
      <el-table-column label="用水系数" align="center" prop="waterCoefficient"/>
      <el-table-column label="用电系数" align="center" prop="electricityCoefficient"/>
<!--      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">-->
<!--        <template slot-scope="scope">-->
<!--          <el-button-->
<!--            size="mini"-->
<!--            type="text"-->
<!--            icon="el-icon-edit"-->
<!--            @click="handleUpdate(scope.row)"-->
<!--            v-hasPermi="['basic:carbon_emission:edit']"-->
<!--          >修改-->
<!--          </el-button>-->
<!--          <el-button-->
<!--            size="mini"-->
<!--            type="text"-->
<!--            icon="el-icon-delete"-->
<!--            @click="handleDelete(scope.row)"-->
<!--            v-hasPermi="['basic:carbon_emission:remove']"-->
<!--          >删除-->
<!--          </el-button>-->
<!--        </template>-->
<!--      </el-table-column>-->
    </el-table>

    <el-row :gutter="20" v-if="multipleSelect">
      <el-col :span="1.5" :offset="22" style="margin-top: 20px">
        <el-button type="primary" @click="onMultipleSelectSure">确定</el-button>
      </el-col>
    </el-row>

<!--    <pagination-->
<!--      v-if="!multipleSelect"-->
<!--      v-show="total>0"-->
<!--      :total="total"-->
<!--      :page.sync="queryParams.pageNum"-->
<!--      :limit.sync="queryParams.pageSize"-->
<!--      @pagination="getList"-->
<!--    />-->

    <!-- 添加或修改碳排放配置对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="620px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="120px" class="m-t-lg p-r-lg">
        <el-row :gutter="20">
          <!-- <el-col :span="12">
            <el-form-item label="碳排放配置编号" prop="code">
              <el-input v-model="form.code" placeholder="请输入碳排放配置编号" />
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
            <el-form-item label="碳排放计算比例" prop="calValue">
              <el-input v-model="form.calValue" placeholder="请输入碳排放计算比例"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="用水系数" prop="waterCoefficient">
              <el-input v-model="form.waterCoefficient" placeholder="请输入用水系数"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="用电系数" prop="electricityCoefficient">
              <el-input v-model="form.electricityCoefficient" placeholder="请输入用电系数"/>
            </el-form-item>
          </el-col>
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
import {
  addCarbon_emission,
  delCarbon_emission,
  getCarbon_emission,
  listCarbon_emission,
  updateCarbon_emission
} from "@/api/basic/carbon_emission";

export default {
  name: "Carbon_emission",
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
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 碳排放配置表格数据
      carbon_emissionList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 1,
        code: null,
        customerId: null,
        customerName: null,
        agentId: null,
        agentName: null,
        calValue: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        waterCoefficient: [
          { required: true, message: "用水系数不能为空", trigger: "blur" },
          { pattern: /^[0-9]+(\.[0-9]{1,4})?$/, message: "请输入有效的数字，最多4位小数", trigger: "blur" }
        ],
        electricityCoefficient: [
          { required: true, message: "用电系数不能为空", trigger: "blur" },
          { pattern: /^[0-9]+(\.[0-9]{1,4})?$/, message: "请输入有效的数字，最多4位小数", trigger: "blur" }
        ]
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询碳排放配置列表 */
    getList() {
      this.loading = true;
      listCarbon_emission(this.queryParams).then(response => {
        this.carbon_emissionList = response.rows;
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
        calValue: null,
        waterCoefficient: 0,
        electricityCoefficient: 0,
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
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    onRowClick(row) {
      if (!this.singleSelect) {
        return;
      }
      this.$emit('onSingleSelect', row)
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
      this.title = "添加碳排放配置";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getCarbon_emission(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改碳排放配置";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateCarbon_emission(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addCarbon_emission(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除碳排放配置编号为"' + ids + '"的数据项？').then(function () {
        return delCarbon_emission(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('basic/carbon_emission/export', {
        ...this.queryParams
      }, `carbon_emission_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
