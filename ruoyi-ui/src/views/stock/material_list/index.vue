<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="材料编号" prop="code">
        <el-input
            v-model="queryParams.code"
            placeholder="请输入材料编号"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="材料名称" prop="productName">
        <el-input
            v-model="queryParams.productName"
            placeholder="请输入材料名称"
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
            v-hasPermi="['stock:material_list:add']"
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
            v-hasPermi="['stock:material_list:edit']"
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
            v-hasPermi="['stock:material_list:remove']"
        >删除
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="material_listList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="材料编号" align="center" prop="code"/>
      <el-table-column label="材料名称" align="center" prop="productName"/>
      <el-table-column label="长度" align="center" prop="length"/>
      <el-table-column label="规格" align="center">
        <el-table-column label="宽度" align="center" prop="width"/>
        <el-table-column label="高度" align="center" prop="height"/>
      </el-table-column>
      <el-table-column label="展开面" align="center">
        <el-table-column label="正" align="center" prop="expandSurfaceFront"/>
        <el-table-column label="反" align="center" prop="expandSurfaceReverse"/>
      </el-table-column>
      <el-table-column label="厚度" align="center" prop="thickness"/>
      <el-table-column label="重量" align="center" prop="weight"/>
      <el-table-column label="喷涂面" align="center" prop="spraySurface"/>
      <el-table-column label="材料数量" align="center" prop="quantity"/>
      <el-table-column label="合计" align="center" prop="summary"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['stock:material_list:edit']"
          >修改
          </el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['stock:material_list:remove']"
          >删除
          </el-button>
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

    <!-- 添加或修改材料清单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="材料名称" prop="productName">
              <el-input v-model="form.productName" placeholder="请输入材料名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="长度(mm)" prop="length">
              <el-input v-model="form.length" placeholder="请输入长度" @change="calculateSummary"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="宽度(mm)" prop="width">
              <el-input v-model="form.width" placeholder="请输入宽度"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="高度(mm)" prop="height">
              <el-input v-model="form.height" placeholder="请输入高度"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="展开正面" prop="expandSurfaceFront">
              <el-input v-model="form.expandSurfaceFront" placeholder="请输入展开正面"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="展开反面" prop="expandSurfaceReverse">
              <el-input v-model="form.expandSurfaceReverse" placeholder="请输入展开反面"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="厚度" prop="thickness">
              <el-input v-model="form.thickness" placeholder="请输入厚度"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="重量" prop="weight">
              <el-input v-model="form.weight" placeholder="请输入重量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="喷涂面" prop="spraySurface">
              <el-input v-model="form.spraySurface" placeholder="请输入喷涂面"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="材料数量" prop="quantity">
              <el-input v-model="form.quantity" placeholder="请输入材料数量" @change="calculateSummary"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="合计" prop="summary">
              <el-input v-model="form.summary" placeholder="自动计算" disabled/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注说明">
              <editor v-model="form.remark" :min-height="192"/>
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
  addMaterial_list,
  delMaterial_list,
  getMaterial_list,
  listMaterial_list,
  updateMaterial_list
} from "@/api/stock/material_list";

export default {
  name: "Material_list",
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
      // 材料清单表格数据
      material_listList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 扩展元数据时间范围
      dateRangeCreateTime: [],
      // 扩展元数据时间范围
      dateRangeUpdateTime: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        code: null,
        productName: null,
        length: null,
        width: null,
        height: null,
        expandSurfaceFront: null,
        expandSurfaceReverse: null,
        thickness: null,
        weight: null,
        spraySurface: null,
        quantity: null,
        summary: null,
        status: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        delFlag: [
          {required: true, message: "删除标记不能为空", trigger: "blur"}
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询材料清单列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.dateRangeCreateTime && '' != this.dateRangeCreateTime) {
        this.queryParams.params["beginCreateTime"] = this.dateRangeCreateTime[0];
        this.queryParams.params["endCreateTime"] = this.dateRangeCreateTime[1];
      }
      if (null != this.dateRangeUpdateTime && '' != this.dateRangeUpdateTime) {
        this.queryParams.params["beginUpdateTime"] = this.dateRangeUpdateTime[0];
        this.queryParams.params["endUpdateTime"] = this.dateRangeUpdateTime[1];
      }
      listMaterial_list(this.queryParams).then(response => {
        this.material_listList = response.rows;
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
        productName: null,
        length: null,
        width: null,
        height: null,
        expandSurfaceFront: null,
        expandSurfaceReverse: null,
        thickness: null,
        weight: null,
        spraySurface: null,
        quantity: null,
        summary: null,
        status: null,
        remark: null,
        metadata: null,
        tenantId: null,
        version: null,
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
      this.dateRangeCreateTime = [];
      this.dateRangeUpdateTime = [];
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
      this.title = "添加材料清单";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getMaterial_list(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改材料清单";
      });
    },
    /** 计算合计值 */
    calculateSummary() {
      if (this.form.length && this.form.quantity) {
        // 转换为数字并计算
        const length = parseFloat(this.form.length) || 0;
        const quantity = parseFloat(this.form.quantity) || 0;
        this.form.summary = ((length * quantity) / 1000).toFixed(2);
      } else {
        this.form.summary = null;
      }
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateMaterial_list(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addMaterial_list(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除材料清单编号为"' + ids + '"的数据项？').then(function () {
        return delMaterial_list(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('stock/material_list/export', {
        ...this.queryParams
      }, `material_list_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
