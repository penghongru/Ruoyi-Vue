<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="集装箱编号" prop="packageNum">
        <el-input
          v-model="queryParams.packageNum"
          placeholder="请输入集装箱编号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="父箱id" prop="parentPackageId">
        <el-input
          v-model="queryParams.parentPackageId"
          placeholder="请输入父箱id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="商船公司id" prop="companyId">
        <el-input
          v-model="queryParams.companyId"
          placeholder="请输入商船公司id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="商船id" prop="shipId">
        <el-input
          v-model="queryParams.shipId"
          placeholder="请输入商船id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="商品id" prop="productId">
        <el-input
          v-model="queryParams.productId"
          placeholder="请输入商品id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="商品数量" prop="productCount">
        <el-input
          v-model="queryParams.productCount"
          placeholder="请输入商品数量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="天气" prop="weather">
        <el-input
          v-model="queryParams.weather"
          placeholder="请输入天气"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="装箱日期" prop="packageDate">
        <el-date-picker clearable
          v-model="queryParams.packageDate"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择装箱日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="装箱点类型" prop="packagePlaceType">
        <el-select v-model="queryParams.packagePlaceType" placeholder="请选择装箱点类型" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_transport_panel_destination_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="装箱港口" prop="packagePortId">
        <el-input
          v-model="queryParams.packagePortId"
          placeholder="请输入装箱港口"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="装箱仓库" prop="packageStorageId">
        <el-input
          v-model="queryParams.packageStorageId"
          placeholder="请输入装箱仓库"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="装箱地点" prop="packagePlace">
        <el-input
          v-model="queryParams.packagePlace"
          placeholder="请输入装箱地点"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="商船预定id" prop="shipOrderId">
        <el-input
          v-model="queryParams.shipOrderId"
          placeholder="请输入商船预定id"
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
      <el-form-item label="集装箱状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择集装箱状态" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_package_status"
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
          v-hasPermi="['transport:ship_package:add']"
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
          v-hasPermi="['transport:ship_package:edit']"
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
          v-hasPermi="['transport:ship_package:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['transport:ship_package:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="ship_packageList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="主键id" align="center" prop="id" />
      <el-table-column label="集装箱编号" align="center" prop="packageNum" />
      <el-table-column label="父箱id" align="center" prop="parentPackageId" />
      <el-table-column label="商船公司id" align="center" prop="companyId" />
      <el-table-column label="商船id" align="center" prop="shipId" />
      <el-table-column label="商品id" align="center" prop="productId" />
      <el-table-column label="商品数量" align="center" prop="productCount" />
      <el-table-column label="天气" align="center" prop="weather" />
      <el-table-column label="装箱日期" align="center" prop="packageDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.packageDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="装箱点类型" align="center" prop="packagePlaceType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_transport_panel_destination_type" :value="scope.row.packagePlaceType"/>
        </template>
      </el-table-column>
      <el-table-column label="装箱港口" align="center" prop="packagePortId" />
      <el-table-column label="装箱仓库" align="center" prop="packageStorageId" />
      <el-table-column label="装箱地点" align="center" prop="packagePlace" />
      <el-table-column label="商船预定id" align="center" prop="shipOrderId" />
      <el-table-column label="车队id" align="center" prop="fleetId" />
      <el-table-column label="集装箱状态" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_package_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['transport:ship_package:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['transport:ship_package:remove']"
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

    <!-- 添加或修改集装箱对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="集装箱编号" prop="packageNum">
          <el-input v-model="form.packageNum" placeholder="请输入集装箱编号" />
        </el-form-item>
        <el-form-item label="父箱id" prop="parentPackageId">
          <el-input v-model="form.parentPackageId" placeholder="请输入父箱id" />
        </el-form-item>
        <el-form-item label="商船公司id" prop="companyId">
          <el-input v-model="form.companyId" placeholder="请输入商船公司id" />
        </el-form-item>
        <el-form-item label="商船id" prop="shipId">
          <el-input v-model="form.shipId" placeholder="请输入商船id" />
        </el-form-item>
        <el-form-item label="商品id" prop="productId">
          <el-input v-model="form.productId" placeholder="请输入商品id" />
        </el-form-item>
        <el-form-item label="商品数量" prop="productCount">
          <el-input v-model="form.productCount" placeholder="请输入商品数量" />
        </el-form-item>
        <el-form-item label="天气" prop="weather">
          <el-input v-model="form.weather" placeholder="请输入天气" />
        </el-form-item>
        <el-form-item label="装箱日期" prop="packageDate">
          <el-date-picker clearable
            v-model="form.packageDate"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择装箱日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="装箱点类型" prop="packagePlaceType">
          <el-select v-model="form.packagePlaceType" placeholder="请选择装箱点类型">
            <el-option
              v-for="dict in dict.type.jiayuhua_transport_panel_destination_type"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="装箱港口" prop="packagePortId">
          <el-input v-model="form.packagePortId" placeholder="请输入装箱港口" />
        </el-form-item>
        <el-form-item label="装箱仓库" prop="packageStorageId">
          <el-input v-model="form.packageStorageId" placeholder="请输入装箱仓库" />
        </el-form-item>
        <el-form-item label="装箱地点" prop="packagePlace">
          <el-input v-model="form.packagePlace" placeholder="请输入装箱地点" />
        </el-form-item>
        <el-form-item label="商船预定id" prop="shipOrderId">
          <el-input v-model="form.shipOrderId" placeholder="请输入商船预定id" />
        </el-form-item>
        <el-form-item label="车队id" prop="fleetId">
          <el-input v-model="form.fleetId" placeholder="请输入车队id" />
        </el-form-item>
        <el-form-item label="集装箱状态" prop="status">
          <el-select v-model="form.status" placeholder="请选择集装箱状态">
            <el-option
              v-for="dict in dict.type.jiayuhua_package_status"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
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
import { listShip_package, getShip_package, delShip_package, addShip_package, updateShip_package } from "@/api/transport/ship_package";

export default {
  name: "Ship_package",
  dicts: ['jiayuhua_package_status', 'jiayuhua_transport_panel_destination_type'],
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
      // 集装箱表格数据
      ship_packageList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        packageNum: null,
        parentPackageId: null,
        companyId: null,
        shipId: null,
        productId: null,
        productCount: null,
        weather: null,
        packageDate: null,
        packagePlaceType: null,
        packagePortId: null,
        packageStorageId: null,
        packagePlace: null,
        shipOrderId: null,
        fleetId: null,
        status: null,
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
    /** 查询集装箱列表 */
    getList() {
      this.loading = true;
      listShip_package(this.queryParams).then(response => {
        this.ship_packageList = response.rows;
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
        packageNum: null,
        parentPackageId: null,
        companyId: null,
        shipId: null,
        productId: null,
        productCount: null,
        weather: null,
        packageDate: null,
        packagePlaceType: null,
        packagePortId: null,
        packageStorageId: null,
        packagePlace: null,
        shipOrderId: null,
        fleetId: null,
        status: null,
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
      this.title = "添加集装箱";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getShip_package(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改集装箱";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateShip_package(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addShip_package(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除集装箱编号为"' + ids + '"的数据项？').then(function() {
        return delShip_package(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('transport/ship_package/export', {
        ...this.queryParams
      }, `ship_package_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
