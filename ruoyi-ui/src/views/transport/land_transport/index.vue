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
      <el-form-item label="订车日期" prop="orderDate">
        <el-date-picker clearable
          v-model="queryParams.orderDate"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择订车日期">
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
      <el-form-item label="车队id" prop="fleetId">
        <el-input
          v-model="queryParams.fleetId"
          placeholder="请输入车队id"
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
            v-for="dict in dict.type.jiayuhua_land_transport_status"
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
      <el-form-item label="目的地类型" prop="startType">
        <el-select v-model="queryParams.startType" placeholder="请选择目的地类型" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_transport_panel_destination_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="启运仓库id" prop="startStorageId">
        <el-input
          v-model="queryParams.startStorageId"
          placeholder="请输入启运仓库id"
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
      <el-form-item label="目的地类型" prop="targetType">
        <el-select v-model="queryParams.targetType" placeholder="请选择目的地类型" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_transport_panel_destination_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="目的港口id" prop="targetPortId">
        <el-input
          v-model="queryParams.targetPortId"
          placeholder="请输入目的港口id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="目的仓库id" prop="targetStorageId">
        <el-input
          v-model="queryParams.targetStorageId"
          placeholder="请输入目的仓库id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="拖车费用" prop="trailerFee">
        <el-input
          v-model="queryParams.trailerFee"
          placeholder="请输入拖车费用"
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
          v-hasPermi="['transport:land_transport:add']"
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
          v-hasPermi="['transport:land_transport:edit']"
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
          v-hasPermi="['transport:land_transport:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['transport:land_transport:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="land_transportList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="主键id" align="center" prop="id" />
      <el-table-column label="集装箱id" align="center" prop="packageId" />
      <el-table-column label="订车日期" align="center" prop="orderDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.orderDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="所在区域" align="center" prop="localArea" />
      <el-table-column label="车队id" align="center" prop="fleetId" />
      <el-table-column label="我司负责人id" align="center" prop="principal" />
      <el-table-column label="状态" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_land_transport_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="商船预定单id" align="center" prop="shipOrderId" />
      <el-table-column label="目的地类型" align="center" prop="startType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_transport_panel_destination_type" :value="scope.row.startType"/>
        </template>
      </el-table-column>
      <el-table-column label="启运仓库id" align="center" prop="startStorageId" />
      <el-table-column label="启运港口id" align="center" prop="startPortId" />
      <el-table-column label="目的地类型" align="center" prop="targetType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_transport_panel_destination_type" :value="scope.row.targetType"/>
        </template>
      </el-table-column>
      <el-table-column label="目的港口id" align="center" prop="targetPortId" />
      <el-table-column label="目的仓库id" align="center" prop="targetStorageId" />
      <el-table-column label="拖车费用" align="center" prop="trailerFee" />
      <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['transport:land_transport:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['transport:land_transport:remove']"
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

    <!-- 添加或修改陆路运输对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="集装箱id" prop="packageId">
          <el-input v-model="form.packageId" placeholder="请输入集装箱id" />
        </el-form-item>
        <el-form-item label="订车日期" prop="orderDate">
          <el-date-picker clearable
            v-model="form.orderDate"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择订车日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="所在区域" prop="localArea">
          <el-input v-model="form.localArea" placeholder="请输入所在区域" />
        </el-form-item>
        <el-form-item label="车队id" prop="fleetId">
          <el-input v-model="form.fleetId" placeholder="请输入车队id" />
        </el-form-item>
        <el-form-item label="我司负责人id" prop="principal">
          <el-input v-model="form.principal" placeholder="请输入我司负责人id" />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-select v-model="form.status" placeholder="请选择状态">
            <el-option
              v-for="dict in dict.type.jiayuhua_land_transport_status"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="商船预定单id" prop="shipOrderId">
          <el-input v-model="form.shipOrderId" placeholder="请输入商船预定单id" />
        </el-form-item>
        <el-form-item label="目的地类型" prop="startType">
          <el-select v-model="form.startType" placeholder="请选择目的地类型">
            <el-option
              v-for="dict in dict.type.jiayuhua_transport_panel_destination_type"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="启运仓库id" prop="startStorageId">
          <el-input v-model="form.startStorageId" placeholder="请输入启运仓库id" />
        </el-form-item>
        <el-form-item label="启运港口id" prop="startPortId">
          <el-input v-model="form.startPortId" placeholder="请输入启运港口id" />
        </el-form-item>
        <el-form-item label="目的地类型" prop="targetType">
          <el-select v-model="form.targetType" placeholder="请选择目的地类型">
            <el-option
              v-for="dict in dict.type.jiayuhua_transport_panel_destination_type"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="目的港口id" prop="targetPortId">
          <el-input v-model="form.targetPortId" placeholder="请输入目的港口id" />
        </el-form-item>
        <el-form-item label="目的仓库id" prop="targetStorageId">
          <el-input v-model="form.targetStorageId" placeholder="请输入目的仓库id" />
        </el-form-item>
        <el-form-item label="拖车费用" prop="trailerFee">
          <el-input v-model="form.trailerFee" placeholder="请输入拖车费用" />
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
import { listLand_transport, getLand_transport, delLand_transport, addLand_transport, updateLand_transport } from "@/api/transport/land_transport";

export default {
  name: "Land_transport",
  dicts: ['jiayuhua_transport_panel_destination_type', 'jiayuhua_land_transport_status'],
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
      // 陆路运输表格数据
      land_transportList: [],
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
        fleetId: null,
        principal: null,
        status: null,
        shipOrderId: null,
        startType: null,
        startStorageId: null,
        startPortId: null,
        targetType: null,
        targetPortId: null,
        targetStorageId: null,
        trailerFee: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        packageId: [
          { required: true, message: "集装箱id不能为空", trigger: "blur" }
        ],
        principal: [
          { required: true, message: "我司负责人id不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询陆路运输列表 */
    getList() {
      this.loading = true;
      listLand_transport(this.queryParams).then(response => {
        this.land_transportList = response.rows;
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
        fleetId: null,
        principal: null,
        status: null,
        shipOrderId: null,
        startType: null,
        startStorageId: null,
        startPortId: null,
        targetType: null,
        targetPortId: null,
        targetStorageId: null,
        trailerFee: null,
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
      this.title = "添加陆路运输";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getLand_transport(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改陆路运输";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateLand_transport(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addLand_transport(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除陆路运输编号为"' + ids + '"的数据项？').then(function() {
        return delLand_transport(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('transport/land_transport/export', {
        ...this.queryParams
      }, `land_transport_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
