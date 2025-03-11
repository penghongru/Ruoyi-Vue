<template>
  <div class="app-container">
    <el-form v-show="showSearch" ref="queryForm" :inline="true" :model="queryParams" label-width="68px" size="small">
      <el-form-item label="用户编号" prop="userId">
        <el-input
          v-model="queryParams.userId"
          clearable
          placeholder="请输入用户编号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="客户编码" prop="code">
        <el-input
          v-model="queryParams.code"
          clearable
          placeholder="请输入客户编码"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="联系地址" prop="address">
        <el-input
          v-model="queryParams.address"
          clearable
          placeholder="请输入联系地址"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="描述" prop="description">
        <el-input
          v-model="queryParams.description"
          clearable
          placeholder="请输入描述"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="销售人员编号" prop="salesId">
        <el-input
          v-model="queryParams.salesId"
          clearable
          placeholder="请输入销售人员编号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="销售人员名称" prop="salesName">
        <el-input
          v-model="queryParams.salesName"
          clearable
          placeholder="请输入销售人员名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="代理商编号" prop="agentId">
        <el-input
          v-model="queryParams.agentId"
          clearable
          placeholder="请输入代理商编号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="代理商名称" prop="agentName">
        <el-input
          v-model="queryParams.agentName"
          clearable
          placeholder="请输入代理商名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="客户级别" prop="level">
        <el-input
          v-model="queryParams.level"
          clearable
          placeholder="请输入客户级别"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="客户标识" prop="flag">
        <el-input
          v-model="queryParams.flag"
          clearable
          placeholder="请输入客户标识"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="坐标" prop="coordinate">
        <el-input
          v-model="queryParams.coordinate"
          clearable
          placeholder="请输入坐标"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button icon="el-icon-search" size="mini" type="primary" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:end_customer:add']"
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
          v-hasPermi="['business:end_customer:edit']"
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
          v-hasPermi="['business:end_customer:remove']"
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
          v-hasPermi="['business:end_customer:export']"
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

    <el-table v-loading="loading" :data="end_customerList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column align="center" type="selection" width="55"/>
      <el-table-column align="center" label="编号" prop="id"/>
      <el-table-column align="center" label="用户编号" prop="userId"/>
      <el-table-column align="center" label="客户编码" prop="code"/>
      <el-table-column align="center" label="联系地址" prop="address"/>
      <el-table-column align="center" label="描述" prop="description"/>
      <el-table-column align="center" label="销售人员编号" prop="salesId"/>
      <el-table-column align="center" label="销售人员名称" prop="salesName"/>
      <el-table-column align="center" label="代理商编号" prop="agentId"/>
      <el-table-column align="center" label="代理商名称" prop="agentName"/>
      <el-table-column align="center" label="客户级别" prop="level"/>
      <el-table-column align="center" label="客户标识" prop="flag"/>
      <el-table-column align="center" label="组态图片" prop="configImg"/>
      <el-table-column align="center" label="组态链接" prop="configLink"/>
      <el-table-column align="center" label="行业类型" prop="industryType"/>
      <el-table-column align="center" label="坐标" prop="coordinate"/>
      <el-table-column align="center" class-name="small-padding fixed-width" label="操作">
        <template slot-scope="scope">
          <el-button
            v-hasPermi="['business:end_customer:edit']"
            icon="el-icon-edit"
            size="mini"
            type="text"
            @click="handleUpdate(scope.row)"
          >修改
          </el-button>
          <el-button
            v-hasPermi="['business:end_customer:remove']"
            icon="el-icon-delete"
            size="mini"
            type="text"
            @click="handleDelete(scope.row)"
          >删除
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-row v-if="multipleSelect" :gutter="20">
      <el-col :offset="22" :span="1.5" style="margin-top: 20px">
        <el-button type="primary" @click="onMultipleSelectSure">确定</el-button>
      </el-col>
    </el-row>

    <pagination
      v-if="!multipleSelect"
      v-show="total>0"
      :limit.sync="queryParams.pageSize"
      :page.sync="queryParams.pageNum"
      :total="total"
      @pagination="getList"
    />

    <!-- 添加或修改终端客户对话框 -->
    <el-dialog :title="title" :visible.sync="open" append-to-body width="80vw">
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="用户编号" prop="userId">
              <el-input v-model="form.userId" placeholder="请输入用户编号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="客户编码" prop="code">
              <el-input v-model="form.code" placeholder="请输入客户编码"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="联系地址" prop="address">
              <el-input v-model="form.address" placeholder="请输入联系地址"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="描述" prop="description">
              <el-input v-model="form.description" placeholder="请输入描述"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="销售人员编号" prop="salesId">
              <el-input v-model="form.salesId" placeholder="请输入销售人员编号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="销售人员名称" prop="salesName">
              <el-input v-model="form.salesName" placeholder="请输入销售人员名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="代理商编号" prop="agentId">
              <el-input v-model="form.agentId" placeholder="请输入代理商编号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="代理商名称" prop="agentName">
              <el-input v-model="form.agentName" placeholder="请输入代理商名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="客户级别" prop="level">
              <el-input v-model="form.level" placeholder="请输入客户级别"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="客户标识" prop="flag">
              <el-input v-model="form.flag" placeholder="请输入客户标识"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="组态图片" prop="configImg">
              <el-input v-model="form.configImg" placeholder="请输入内容" type="textarea"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="组态链接" prop="configLink">
              <el-input v-model="form.configLink" placeholder="请输入内容" type="textarea"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="坐标" prop="coordinate">
              <el-input v-model="form.coordinate" placeholder="请输入坐标"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="删除标志" prop="delFlag">
              <el-input v-model="form.delFlag" placeholder="请输入删除标志"/>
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
  addEnd_customer,
  delEnd_customer,
  getEnd_customer,
  listEnd_customer,
  updateEnd_customer
} from "@/api/business/end_customer";

export default {
  name: "End_customer",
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
      // 终端客户表格数据
      end_customerList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        userId: null,
        code: null,
        address: null,
        description: null,
        salesId: null,
        salesName: null,
        agentId: null,
        agentName: null,
        level: null,
        flag: null,
        configImg: null,
        configLink: null,
        industryType: null,
        coordinate: null,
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
    /** 查询终端客户列表 */
    getList() {
      this.loading = true;
      listEnd_customer(this.queryParams).then(response => {
        this.end_customerList = response.rows;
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
        userId: null,
        code: null,
        address: null,
        description: null,
        salesId: null,
        salesName: null,
        agentId: null,
        agentName: null,
        level: null,
        flag: null,
        configImg: null,
        configLink: null,
        industryType: null,
        coordinate: null,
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
      this.title = "添加终端客户";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getEnd_customer(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改终端客户";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateEnd_customer(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addEnd_customer(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除终端客户编号为"' + ids + '"的数据项？').then(function () {
        return delEnd_customer(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/end_customer/export', {
        ...this.queryParams
      }, `end_customer_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
