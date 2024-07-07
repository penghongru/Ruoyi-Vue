<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="省id" prop="provinceId">
        <el-input
          v-model="queryParams.provinceId"
          placeholder="请输入省id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="省名" prop="provinceName">
        <el-input
          v-model="queryParams.provinceName"
          placeholder="请输入省名"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="区域id" prop="areaId">
        <el-input
          v-model="queryParams.areaId"
          placeholder="请输入区域id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="区域名称" prop="areaName">
        <el-input
          v-model="queryParams.areaName"
          placeholder="请输入区域名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="门店id" prop="storeId">
        <el-input
          v-model="queryParams.storeId"
          placeholder="请输入门店id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="门店名称" prop="storeName">
        <el-input
          v-model="queryParams.storeName"
          placeholder="请输入门店名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="汇总日期" prop="recordDate">
        <el-date-picker clearable
                        v-model="queryParams.recordDate"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择汇总日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="增长数量" prop="increaseCount">
        <el-input
          v-model="queryParams.increaseCount"
          placeholder="请输入增长数量"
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
          v-hasPermi="['business:increase:add']"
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
          v-hasPermi="['business:increase:edit']"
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
          v-hasPermi="['business:increase:remove']"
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
          v-hasPermi="['business:increase:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="increaseList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="会员增长id" align="center" prop="customerIncreaseId"/>
      <el-table-column label="省id" align="center" prop="provinceId"/>
      <el-table-column label="省名" align="center" prop="provinceName"/>
      <el-table-column label="区域id" align="center" prop="areaId"/>
      <el-table-column label="区域名称" align="center" prop="areaName"/>
      <el-table-column label="门店id" align="center" prop="storeId"/>
      <el-table-column label="门店名称" align="center" prop="storeName"/>
      <el-table-column label="汇总日期" align="center" prop="recordDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.recordDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="增长数量" align="center" prop="increaseCount"/>
      <el-table-column label="备注" align="center" prop="remark"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['business:increase:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['business:increase:remove']"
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

    <!-- 添加或修改会员增长对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="省id" prop="provinceId">
              <el-input v-model="form.provinceId" placeholder="请输入省id"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="省名" prop="provinceName">
              <el-input v-model="form.provinceName" placeholder="请输入省名"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="区域id" prop="areaId">
              <el-input v-model="form.areaId" placeholder="请输入区域id"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="区域名称" prop="areaName">
              <el-input v-model="form.areaName" placeholder="请输入区域名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="门店id" prop="storeId">
              <el-input v-model="form.storeId" placeholder="请输入门店id"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="门店名称" prop="storeName">
              <el-input v-model="form.storeName" placeholder="请输入门店名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="汇总日期" prop="recordDate">
              <el-date-picker clearable
                              v-model="form.recordDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择汇总日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="增长数量" prop="increaseCount">
              <el-input v-model="form.increaseCount" placeholder="请输入增长数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" placeholder="请输入备注"/>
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
import {listIncrease, getIncrease, delIncrease, addIncrease, updateIncrease} from "@/api/business/increase";

export default {
  name: "Increase",
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
  },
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
      // 会员增长表格数据
      increaseList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        provinceId: null,
        provinceName: null,
        areaId: null,
        areaName: null,
        storeId: null,
        storeName: null,
        recordDate: null,
        increaseCount: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        provinceId: [
          {required: true, message: "省id不能为空", trigger: "blur"}
        ],
        provinceName: [
          {required: true, message: "省名不能为空", trigger: "blur"}
        ],
        areaId: [
          {required: true, message: "区域id不能为空", trigger: "blur"}
        ],
        areaName: [
          {required: true, message: "区域名称不能为空", trigger: "blur"}
        ],
        storeId: [
          {required: true, message: "门店id不能为空", trigger: "blur"}
        ],
        storeName: [
          {required: true, message: "门店名称不能为空", trigger: "blur"}
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询会员增长列表 */
    getList() {
      this.loading = true;
      listIncrease(this.queryParams).then(response => {
        this.increaseList = response.rows;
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
        customerIncreaseId: null,
        provinceId: null,
        provinceName: null,
        areaId: null,
        areaName: null,
        storeId: null,
        storeName: null,
        recordDate: null,
        increaseCount: null,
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
      this.ids = selection.map(item => item.customerIncreaseId)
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
      this.title = "添加会员增长";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const customerIncreaseId = row.customerIncreaseId || this.ids
      getIncrease(customerIncreaseId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改会员增长";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.customerIncreaseId != null) {
            updateIncrease(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addIncrease(this.form).then(response => {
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
      const customerIncreaseIds = row.customerIncreaseId || this.ids;
      this.$modal.confirm('是否确认删除会员增长编号为"' + customerIncreaseIds + '"的数据项？').then(function () {
        return delIncrease(customerIncreaseIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/increase/export', {
        ...this.queryParams
      }, `increase_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
