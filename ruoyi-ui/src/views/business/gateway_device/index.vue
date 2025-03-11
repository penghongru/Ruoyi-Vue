<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="网关编号" prop="gatewayId">
                    <el-input
                        v-model="queryParams.gatewayId"
                        placeholder="请输入网关编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="子网关编号" prop="subnetCoed">
                    <el-input
                        v-model="queryParams.subnetCoed"
                        placeholder="请输入子网关编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="设备编号" prop="code">
                    <el-input
                        v-model="queryParams.code"
                        placeholder="请输入设备编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="设备名称" prop="name">
                    <el-input
                        v-model="queryParams.name"
                        placeholder="请输入设备名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="硬件编号" prop="hardwareId">
                    <el-input
                        v-model="queryParams.hardwareId"
                        placeholder="请输入硬件编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="硬件名称" prop="hardwareName">
                    <el-input
                        v-model="queryParams.hardwareName"
                        placeholder="请输入硬件名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="型号编号" prop="modelId">
                    <el-input
                        v-model="queryParams.modelId"
                        placeholder="请输入型号编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="型号名称" prop="modelName">
                    <el-input
                        v-model="queryParams.modelName"
                        placeholder="请输入型号名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="是否测试" prop="isTest">
                    <el-input
                        v-model="queryParams.isTest"
                        placeholder="请输入是否测试"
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
            v-hasPermi="['business:gateway_device:add']"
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
            v-hasPermi="['business:gateway_device:edit']"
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
            v-hasPermi="['business:gateway_device:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['business:gateway_device:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="gateway_deviceList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="网关编号" align="center" prop="gatewayId" />
              <el-table-column label="子网关编号" align="center" prop="subnetCoed" />
              <el-table-column label="设备编号" align="center" prop="code" />
              <el-table-column label="设备名称" align="center" prop="name" />
              <el-table-column label="硬件编号" align="center" prop="hardwareId" />
              <el-table-column label="硬件名称" align="center" prop="hardwareName" />
              <el-table-column label="型号编号" align="center" prop="modelId" />
              <el-table-column label="型号名称" align="center" prop="modelName" />
              <el-table-column label="是否测试" align="center" prop="isTest" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['business:gateway_device:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['business:gateway_device:remove']"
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

    <!-- 添加或修改网关设备对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="网关编号" prop="gatewayId">
                              <el-input v-model="form.gatewayId" placeholder="请输入网关编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="子网关编号" prop="subnetCoed">
                              <el-input v-model="form.subnetCoed" placeholder="请输入子网关编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="设备编号" prop="code">
                              <el-input v-model="form.code" placeholder="请输入设备编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="设备名称" prop="name">
                              <el-input v-model="form.name" placeholder="请输入设备名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="硬件编号" prop="hardwareId">
                              <el-input v-model="form.hardwareId" placeholder="请输入硬件编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="硬件名称" prop="hardwareName">
                              <el-input v-model="form.hardwareName" placeholder="请输入硬件名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="型号编号" prop="modelId">
                              <el-input v-model="form.modelId" placeholder="请输入型号编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="型号名称" prop="modelName">
                              <el-input v-model="form.modelName" placeholder="请输入型号名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="是否测试" prop="isTest">
                              <el-input v-model="form.isTest" placeholder="请输入是否测试" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="删除标志" prop="delFlag">
                              <el-input v-model="form.delFlag" placeholder="请输入删除标志" />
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
  import { listGateway_device, getGateway_device, delGateway_device, addGateway_device, updateGateway_device } from "@/api/business/gateway_device";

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
                        modelId: null,
                        modelName: null,
                        isTest: null,
        },
        // 表单参数
        form: {},
        // 表单校验
        rules: {
                        gatewayId: [
                    { required: true, message: "网关编号不能为空", trigger: "blur" }
                  ],
                        subnetCoed: [
                    { required: true, message: "子网关编号不能为空", trigger: "blur" }
                  ],
                        code: [
                    { required: true, message: "设备编号不能为空", trigger: "blur" }
                  ],
                        name: [
                    { required: true, message: "设备名称不能为空", trigger: "blur" }
                  ],
                        hardwareId: [
                    { required: true, message: "硬件编号不能为空", trigger: "blur" }
                  ],
                        hardwareName: [
                    { required: true, message: "硬件名称不能为空", trigger: "blur" }
                  ],
                        modelId: [
                    { required: true, message: "型号编号不能为空", trigger: "blur" }
                  ],
                        modelName: [
                    { required: true, message: "型号名称不能为空", trigger: "blur" }
                  ],
        }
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
        this.$modal.confirm('是否确认删除网关设备编号为"' + ids + '"的数据项？').then(function() {
          return delGateway_device(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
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
