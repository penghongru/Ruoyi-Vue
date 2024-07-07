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
      <el-form-item label="收支类型" prop="type">
        <el-select v-model="queryParams.type" placeholder="请选择收支类型" clearable>
          <el-option
            v-for="dict in dict.type.gw_io_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="明细" prop="content">
        <el-input
          v-model="queryParams.content"
          placeholder="请输入明细"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="收支日期" prop="recordDate">
        <el-date-picker clearable
                        v-model="queryParams.recordDate"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择收支日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="金额" prop="amount">
        <el-input
          v-model="queryParams.amount"
          placeholder="请输入金额"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="审核状态" prop="audit">
        <el-select v-model="queryParams.audit" placeholder="请选择审核状态" clearable>
          <el-option
            v-for="dict in dict.type.gw_audit_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="省总经理" prop="provinceManage">
        <el-input
          v-model="queryParams.provinceManage"
          placeholder="请输入省总经理"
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
          v-hasPermi="['business:io_detail:add']"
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
          v-hasPermi="['business:io_detail:edit']"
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
          v-hasPermi="['business:io_detail:remove']"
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
          v-hasPermi="['business:io_detail:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="io_detailList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="收支明细id" align="center" prop="ioDetailId"/>
      <el-table-column label="省id" align="center" prop="provinceId"/>
      <el-table-column label="省名" align="center" prop="provinceName"/>
      <el-table-column label="区域id" align="center" prop="areaId"/>
      <el-table-column label="区域名称" align="center" prop="areaName"/>
      <el-table-column label="门店id" align="center" prop="storeId"/>
      <el-table-column label="门店名称" align="center" prop="storeName"/>
      <el-table-column label="收支类型" align="center" prop="type">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.gw_io_type" :value="scope.row.type"/>
        </template>
      </el-table-column>
      <el-table-column label="明细" align="center" prop="content"/>
      <el-table-column label="收支日期" align="center" prop="recordDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.recordDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="金额" align="center" prop="amount"/>
      <el-table-column label="凭证/发票" align="center" prop="append" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.append" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="审核状态" align="center" prop="audit">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.gw_audit_status" :value="scope.row.audit"/>
        </template>
      </el-table-column>
      <el-table-column label="省总经理" align="center" prop="provinceManage"/>
      <el-table-column label="备注" align="center" prop="remark"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['business:io_detail:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['business:io_detail:remove']"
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

    <!-- 添加或修改收支明细对话框 -->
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
            <el-form-item label="收支类型" prop="type">
              <el-select v-model="form.type" placeholder="请选择收支类型">
                <el-option
                  v-for="dict in dict.type.gw_io_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="明细" prop="content">
              <el-input v-model="form.content" placeholder="请输入明细"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="收支日期" prop="recordDate">
              <el-date-picker clearable
                              v-model="form.recordDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择收支日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="金额" prop="amount">
              <el-input v-model="form.amount" placeholder="请输入金额"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="凭证/发票" prop="append">
              <image-upload v-model="form.append"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="审核状态" prop="audit">
              <el-select v-model="form.audit" placeholder="请选择审核状态">
                <el-option
                  v-for="dict in dict.type.gw_audit_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="省总经理" prop="provinceManage">
              <el-input v-model="form.provinceManage" placeholder="请输入省总经理"/>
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
import {listIo_detail, getIo_detail, delIo_detail, addIo_detail, updateIo_detail} from "@/api/business/io_detail";

export default {
  name: "Io_detail",
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
  },
  dicts: ['gw_io_type', 'gw_audit_status'],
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
      // 收支明细表格数据
      io_detailList: [],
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
        type: null,
        content: null,
        recordDate: null,
        amount: null,
        append: null,
        audit: null,
        provinceManage: null,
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
    /** 查询收支明细列表 */
    getList() {
      this.loading = true;
      listIo_detail(this.queryParams).then(response => {
        this.io_detailList = response.rows;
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
        ioDetailId: null,
        provinceId: null,
        provinceName: null,
        areaId: null,
        areaName: null,
        storeId: null,
        storeName: null,
        type: null,
        content: null,
        recordDate: null,
        amount: null,
        append: null,
        audit: null,
        provinceManage: null,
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
      this.ids = selection.map(item => item.ioDetailId)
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
      this.title = "添加收支明细";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const ioDetailId = row.ioDetailId || this.ids
      getIo_detail(ioDetailId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改收支明细";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.ioDetailId != null) {
            updateIo_detail(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addIo_detail(this.form).then(response => {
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
      const ioDetailIds = row.ioDetailId || this.ids;
      this.$modal.confirm('是否确认删除收支明细编号为"' + ioDetailIds + '"的数据项？').then(function () {
        return delIo_detail(ioDetailIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/io_detail/export', {
        ...this.queryParams
      }, `io_detail_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
