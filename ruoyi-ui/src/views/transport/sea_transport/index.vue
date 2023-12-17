<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="集装箱id" prop="packageId">
        <el-input
          v-model="queryParams.packageId"
          placeholder="请输入集装箱id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="订船日期" prop="orderDate">
        <el-date-picker clearable
          v-model="queryParams.orderDate"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择订船日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="所在区域" prop="localArea">
        <el-input
          v-model="queryParams.localArea"
          placeholder="请输入所在区域"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="船务公司id" prop="companyId">
        <el-input
          v-model="queryParams.companyId"
          placeholder="请输入船务公司id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="我司负责人id" prop="principal">
        <el-input
          v-model="queryParams.principal"
          placeholder="请输入我司负责人id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_sea_tranport_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="商船预定单id" prop="shipOrderId">
        <el-input
          v-model="queryParams.shipOrderId"
          placeholder="请输入商船预定单id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="启运港口id" prop="startPortId">
        <el-input
          v-model="queryParams.startPortId"
          placeholder="请输入启运港口id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="目的港口id" prop="targetPortId">
        <el-input
          v-model="queryParams.targetPortId"
          placeholder="请输入目的港口id"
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
          v-hasPermi="['transport:sea_transport:add']"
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
          v-hasPermi="['transport:sea_transport:edit']"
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
          v-hasPermi="['transport:sea_transport:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5" v-if="false">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['transport:sea_transport:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="sea_transportList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="主键id" align="center" prop="id" />
      <el-table-column label="集装箱id" align="center" prop="packageId" />
      <el-table-column label="订船日期" align="center" prop="orderDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.orderDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="所在区域" align="center" prop="localArea" />
      <el-table-column label="船务公司id" align="center" prop="companyId" />
      <el-table-column label="我司负责人id" align="center" prop="principal" />
      <el-table-column label="状态" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_sea_tranport_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="商船预定单id" align="center" prop="shipOrderId" />
      <el-table-column label="启运港口id" align="center" prop="startPortId" />
      <el-table-column label="目的港口id" align="center" prop="targetPortId" />
      <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" fixed="right">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['transport:sea_transport:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['transport:sea_transport:remove']"
          >删除</el-button>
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

    <!-- 添加或修改海运对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="集装箱id" prop="packageId">
          <el-input v-model="form.packageId" placeholder="请输入集装箱id" />
        </el-form-item>
        <el-form-item label="订船日期" prop="orderDate">
          <el-date-picker clearable
            v-model="form.orderDate"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择订船日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="所在区域" prop="localArea">
          <el-input v-model="form.localArea" placeholder="请输入所在区域" />
        </el-form-item>
        <el-form-item label="船务公司id" prop="companyId">
          <el-input v-model="form.companyId" placeholder="请输入船务公司id" />
        </el-form-item>
        <el-form-item label="我司负责人id" prop="principal">
          <el-input v-model="form.principal" placeholder="请输入我司负责人id" />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-select v-model="form.status" placeholder="请选择状态">
            <el-option
              v-for="dict in dict.type.jiayuhua_sea_tranport_status"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="商船预定单id" prop="shipOrderId">
          <el-input v-model="form.shipOrderId" placeholder="请输入商船预定单id" />
        </el-form-item>
        <el-form-item label="启运港口id" prop="startPortId">
          <el-input v-model="form.startPortId" placeholder="请输入启运港口id" />
        </el-form-item>
        <el-form-item label="目的港口id" prop="targetPortId">
          <el-input v-model="form.targetPortId" placeholder="请输入目的港口id" />
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" type="textarea" placeholder="请输入内容" />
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
import { listSea_transport, getSea_transport, delSea_transport, addSea_transport, updateSea_transport } from "@/api/transport/sea_transport";

export default {
  name: "Sea_transport",
  dicts: ['jiayuhua_sea_tranport_status'],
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
      // 海运表格数据
      sea_transportList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        packageId: null,
        orderDate: null,
        localArea: null,
        companyId: null,
        principal: null,
        status: null,
        shipOrderId: null,
        startPortId: null,
        targetPortId: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        packageId: [
          { required: true, message: "集装箱不能为空", trigger: "blur" }
        ],
        principal: [
          { required: true, message: "负责人不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询海运列表 */
    getList() {
      this.loading = true;
      listSea_transport(this.queryParams).then(response => {
        this.sea_transportList = response.rows;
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
        packageId: null,
        orderDate: null,
        localArea: null,
        companyId: null,
        principal: null,
        status: null,
        shipOrderId: null,
        startPortId: null,
        targetPortId: null,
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
      this.ids = selection.map(item => item.id)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加海运";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getSea_transport(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改海运";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateSea_transport(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addSea_transport(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除海运编号为"' + ids + '"的数据项？').then(function() {
        return delSea_transport(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('transport/sea_transport/export', {
        ...this.queryParams
      }, `sea_transport_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
