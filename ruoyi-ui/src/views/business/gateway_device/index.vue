<template>
  <div class="app-container">
    <el-form v-show="showSearch" ref="queryForm" :inline="true" :model="queryParams" label-width="68px" size="small">
      <el-form-item label="网关编号" prop="gatewayId">
        <el-input
          v-model="queryParams.gatewayId"
          clearable
          placeholder="请输入网关编号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="子网关编号" prop="subnetCoed">
        <el-input
          v-model="queryParams.subnetCoed"
          clearable
          placeholder="请输入子网关编号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="设备编号" prop="code">
        <el-input
          v-model="queryParams.code"
          clearable
          placeholder="请输入设备编号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="设备名称" prop="name">
        <el-input
          v-model="queryParams.name"
          clearable
          placeholder="请输入设备名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="硬件编号" prop="hardwareId">
        <el-input
          v-model="queryParams.hardwareId"
          clearable
          placeholder="请输入硬件编号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="硬件名称" prop="hardwareName">
        <el-input
          v-model="queryParams.hardwareName"
          clearable
          placeholder="请输入硬件名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="型号编号" prop="modelId">
        <el-input
          v-model="queryParams.model"
          clearable
          placeholder="请输入型号编号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="型号名称" prop="modelName">
        <el-input
          v-model="queryParams.modelName"
          clearable
          placeholder="请输入型号名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="是否测试" prop="isTest">
        <el-input
          v-model="queryParams.isTest"
          clearable
          placeholder="请输入是否测试"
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
          v-hasPermi="['business:gateway_device:add']"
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
          v-hasPermi="['business:gateway_device:edit']"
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
          v-hasPermi="['business:gateway_device:remove']"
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
          v-hasPermi="['business:gateway_device:export']"
          icon="el-icon-download"
          plain
          size="mini"
          type="warning"
          :disabled="multiple"
          @click="handleExport"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="gateway_deviceList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column align="center" type="selection" width="55"/>
      <el-table-column align="center" label="序号" type="index" width="55"/>
      <el-table-column align="center" label="设备编号" prop="code" min-width="120"/>
      <el-table-column align="center" label="子网关编码" prop="subnetCoed" min-width="120"/>
      <el-table-column align="center" label="设备名称" prop="name" min-width="150"/>
      <el-table-column align="center" label="485编号" prop="cmdCode" min-width="100"/>
      <el-table-column align="center" label="设备硬件" prop="hardwareName" min-width="120"/>
      <el-table-column align="center" label="设备型号" prop="modelName" min-width="120"/>
      <el-table-column align="center" label="测试" width="80">
        <template slot-scope="scope">
          <el-switch
            v-model="scope.row.isTest"
            active-value="1"
            inactive-value="0"
            @change="handleTestChange(scope.row)"
          />
        </template>
      </el-table-column>
      <el-table-column align="center" class-name="small-padding fixed-width" label="操作" width="150">
        <template slot-scope="scope">
          <el-button
            v-hasPermi="['business:gateway_device:edit']"
            icon="el-icon-edit"
            size="mini"
            type="text"
            @click="handleUpdate(scope.row)"
          >修改
          </el-button>
          <el-button
            v-hasPermi="['business:gateway_device:remove']"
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

    <!-- 添加或修改网关设备对话框 -->
    <el-dialog :title="title" :visible.sync="open" append-to-body width="80vw">
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="网关编号" prop="gatewayId">
              <el-input v-model="form.gatewayId" placeholder="请输入网关编号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="子网关编号" prop="subnetCoed">
              <el-input v-model="form.subnetCoed" placeholder="请输入子网关编号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="设备编号" prop="code">
              <el-input v-model="form.code" placeholder="请输入设备编号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="设备名称" prop="name">
              <el-input v-model="form.name" placeholder="请输入设备名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="硬件编号" prop="hardwareId">
              <el-input v-model="form.hardwareId" placeholder="请输入硬件编号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="硬件名称" prop="hardwareName">
              <el-input v-model="form.hardwareName" placeholder="请输入硬件名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="型号编号" prop="modelId">
              <el-input v-model="form.modelId" placeholder="请输入型号编号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="型号名称" prop="modelName">
              <el-input v-model="form.modelName" placeholder="请输入型号名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="是否测试" prop="isTest">
              <el-input v-model="form.isTest" placeholder="请输入是否测试"/>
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
  addGateway_device,
  delGateway_device,
  getGateway_device,
  listGateway_device,
  updateGateway_device
} from "@/api/business/gateway_device";

export default {
  name: "Gateway_device",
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
      // 网关设备表格数据
      gateway_deviceList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        gatewayId: null,
        subnetCoed: null,
        code: null,
        name: null,
        hardwareId: null,
        hardwareName: null,
        model: null,
        modelName: null,
        isTest: null,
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
    /** 查询网关设备列表 */
    getList() {
      this.loading = true;
      listGateway_device(this.queryParams).then(response => {
        this.gateway_deviceList = response.rows;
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
        gatewayId: null,
        subnetCoed: null,
        code: null,
        name: null,
        hardwareId: null,
        hardwareName: null,
        modelId: null,
        modelName: null,
        isTest: null,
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
      this.title = "添加网关设备";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getGateway_device(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改网关设备";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateGateway_device(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addGateway_device(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除网关设备编号为"' + ids + '"的数据项？').then(function () {
        return delGateway_device(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 测试开关变更 */
    handleTestChange(row) {
      const text = row.isTest === "1" ? "启用" : "停用";
      this.$modal.confirm('确认要"' + text + '"测试模式吗？').then(() => {
        return updateGateway_device(row);
      }).then(() => {
        this.$modal.msgSuccess(text + "成功");
        this.getList();
      }).catch(() => {
        row.isTest = row.isTest === "0" ? "1" : "0";
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/gateway_device/export', {
        ...this.queryParams
      }, `gateway_device_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
