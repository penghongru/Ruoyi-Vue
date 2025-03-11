<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="硬件编号" prop="code">
                    <el-input
                        v-model="queryParams.code"
                        placeholder="请输入硬件编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="硬件名称" prop="name">
                    <el-input
                        v-model="queryParams.name"
                        placeholder="请输入硬件名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="产品编号" prop="productId">
                    <el-input
                        v-model="queryParams.productId"
                        placeholder="请输入产品编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="产品名称" prop="productName">
                    <el-input
                        v-model="queryParams.productName"
                        placeholder="请输入产品名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="厂商编号" prop="factoryId">
                    <el-input
                        v-model="queryParams.factoryId"
                        placeholder="请输入厂商编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="厂商名称" prop="factoryName">
                    <el-input
                        v-model="queryParams.factoryName"
                        placeholder="请输入厂商名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="硬件描述" prop="description">
                    <el-input
                        v-model="queryParams.description"
                        placeholder="请输入硬件描述"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="读取命令" prop="readCommand">
                    <el-input
                        v-model="queryParams.readCommand"
                        placeholder="请输入读取命令"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="校验方式" prop="checkMethod">
                    <el-input
                        v-model="queryParams.checkMethod"
                        placeholder="请输入校验方式"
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
            v-hasPermi="['business:hardware:add']"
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
            v-hasPermi="['business:hardware:edit']"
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
            v-hasPermi="['business:hardware:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['business:hardware:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="hardwareList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="硬件编号" align="center" prop="code" />
              <el-table-column label="硬件名称" align="center" prop="name" />
              <el-table-column label="产品编号" align="center" prop="productId" />
              <el-table-column label="产品名称" align="center" prop="productName" />
              <el-table-column label="厂商编号" align="center" prop="factoryId" />
              <el-table-column label="厂商名称" align="center" prop="factoryName" />
              <el-table-column label="硬件描述" align="center" prop="description" />
              <el-table-column label="硬件图片" align="center" prop="hardwareImg" width="100">
                <template slot-scope="scope">
                  <image-preview :src="scope.row.hardwareImg" :width="50" :height="50"/>
                </template>
              </el-table-column>
              <el-table-column label="在线图片" align="center" prop="onlineImg" width="100">
                <template slot-scope="scope">
                  <image-preview :src="scope.row.onlineImg" :width="50" :height="50"/>
                </template>
              </el-table-column>
              <el-table-column label="离线图片" align="center" prop="offlineImg" width="100">
                <template slot-scope="scope">
                  <image-preview :src="scope.row.offlineImg" :width="50" :height="50"/>
                </template>
              </el-table-column>
              <el-table-column label="报警图片" align="center" prop="alarmImg" width="100">
                <template slot-scope="scope">
                  <image-preview :src="scope.row.alarmImg" :width="50" :height="50"/>
                </template>
              </el-table-column>
              <el-table-column label="运行图片" align="center" prop="runningImg" width="100">
                <template slot-scope="scope">
                  <image-preview :src="scope.row.runningImg" :width="50" :height="50"/>
                </template>
              </el-table-column>
              <el-table-column label="读取命令" align="center" prop="readCommand" />
              <el-table-column label="校验方式" align="center" prop="checkMethod" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['business:hardware:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['business:hardware:remove']"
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

    <!-- 添加或修改硬件管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="硬件编号" prop="code">
                              <el-input v-model="form.code" placeholder="请输入硬件编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="硬件名称" prop="name">
                              <el-input v-model="form.name" placeholder="请输入硬件名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="产品编号" prop="productId">
                              <el-input v-model="form.productId" placeholder="请输入产品编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="产品名称" prop="productName">
                              <el-input v-model="form.productName" placeholder="请输入产品名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="厂商编号" prop="factoryId">
                              <el-input v-model="form.factoryId" placeholder="请输入厂商编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="厂商名称" prop="factoryName">
                              <el-input v-model="form.factoryName" placeholder="请输入厂商名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="硬件描述" prop="description">
                              <el-input v-model="form.description" placeholder="请输入硬件描述" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="硬件图片" prop="hardwareImg">
                              <image-upload v-model="form.hardwareImg"/>
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="在线图片" prop="onlineImg">
                              <image-upload v-model="form.onlineImg"/>
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="离线图片" prop="offlineImg">
                              <image-upload v-model="form.offlineImg"/>
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="报警图片" prop="alarmImg">
                              <image-upload v-model="form.alarmImg"/>
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="运行图片" prop="runningImg">
                              <image-upload v-model="form.runningImg"/>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="读取命令" prop="readCommand">
                              <el-input v-model="form.readCommand" placeholder="请输入读取命令" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="校验方式" prop="checkMethod">
                              <el-input v-model="form.checkMethod" placeholder="请输入校验方式" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="删除标志" prop="delFlag">
                              <el-input v-model="form.delFlag" placeholder="请输入删除标志" />
                            </el-form-item>
                          </el-col>
        </el-row>
            <el-divider content-position="center">硬件属性信息</el-divider>
            <el-row :gutter="10" class="mb8">
              <el-col :span="1.5">
                <el-button type="primary" icon="el-icon-plus" size="mini" @click="handleAddBsHardwareProperty">添加</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" icon="el-icon-delete" size="mini" @click="handleDeleteBsHardwareProperty">删除</el-button>
              </el-col>
            </el-row>
            <el-table :data="bsHardwarePropertyList" :row-class-name="rowBsHardwarePropertyIndex" @selection-change="handleBsHardwarePropertySelectionChange" ref="bsHardwareProperty">
              <el-table-column type="selection" width="50" align="center" />
              <el-table-column label="序号" align="center" prop="index" width="50"/>
                      <el-table-column label="属性编号" prop="code" width="150">
                        <template slot-scope="scope">
                          <el-input v-model="scope.row.code" placeholder="请输入属性编号" />
                        </template>
                      </el-table-column>
                      <el-table-column label="属性名称" prop="name" width="150">
                        <template slot-scope="scope">
                          <el-input v-model="scope.row.name" placeholder="请输入属性名称" />
                        </template>
                      </el-table-column>
                      <el-table-column label="属性单位" prop="unit" width="150">
                        <template slot-scope="scope">
                          <el-input v-model="scope.row.unit" placeholder="请输入属性单位" />
                        </template>
                      </el-table-column>
                      <el-table-column label="指令序号" prop="instructNum" width="150">
                        <template slot-scope="scope">
                          <el-input v-model="scope.row.instructNum" placeholder="请输入指令序号" />
                        </template>
                      </el-table-column>
                      <el-table-column label="读取位置" prop="readLocation" width="150">
                        <template slot-scope="scope">
                          <el-input v-model="scope.row.readLocation" placeholder="请输入读取位置" />
                        </template>
                      </el-table-column>
                      <el-table-column label="读取长度" prop="readLength" width="150">
                        <template slot-scope="scope">
                          <el-input v-model="scope.row.readLength" placeholder="请输入读取长度" />
                        </template>
                      </el-table-column>
                      <el-table-column label="是否小端" prop="isLittleEnd" width="150">
                        <template slot-scope="scope">
                          <el-input v-model="scope.row.isLittleEnd" placeholder="请输入是否小端" />
                        </template>
                      </el-table-column>
                      <el-table-column label="数据类型" prop="type" width="150">
                        <template slot-scope="scope">
                          <el-select v-model="scope.row.type" placeholder="请选择数据类型">
                            <el-option
                                v-for="dict in dict.type.beta_hardware_data_type"
                                :key="dict.value"
                                :label="dict.label"
                                :value="dict.value"
                            ></el-option>
                          </el-select>
                        </template>
                      </el-table-column>
                      <el-table-column label="数据序号" prop="serialNumber" width="150">
                        <template slot-scope="scope">
                          <el-input v-model="scope.row.serialNumber" placeholder="请输入数据序号" />
                        </template>
                      </el-table-column>
            </el-table>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
  import { listHardware, getHardware, delHardware, addHardware, updateHardware } from "@/api/business/hardware";

  export default {
    name: "Hardware",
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
        dicts: ['beta_hardware_data_type'],
    data() {
      return {
        selection: [],
        // 遮罩层
        loading: true,
        // 选中数组
        ids: [],
        // 子表选中数据
        checkedBsHardwareProperty: [],
        // 非单个禁用
        single: true,
        // 非多个禁用
        multiple: true,
        // 显示搜索条件
        showSearch: true,
        // 总条数
        total: 0,
        // 硬件管理表格数据
        hardwareList: [],
        // 硬件属性表格数据
        bsHardwarePropertyList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        code: null,
                        name: null,
                        productId: null,
                        productName: null,
                        factoryId: null,
                        factoryName: null,
                        description: null,
                        hardwareImg: null,
                        onlineImg: null,
                        offlineImg: null,
                        alarmImg: null,
                        runningImg: null,
                        readCommand: null,
                        checkMethod: null,
        },
        // 表单参数
        form: {},
        // 表单校验
        rules: {
                        code: [
                    { required: true, message: "硬件编号不能为空", trigger: "blur" }
                  ],
                        name: [
                    { required: true, message: "硬件名称不能为空", trigger: "blur" }
                  ],
                        productId: [
                    { required: true, message: "产品编号不能为空", trigger: "blur" }
                  ],
                        productName: [
                    { required: true, message: "产品名称不能为空", trigger: "blur" }
                  ],
                        factoryId: [
                    { required: true, message: "厂商编号不能为空", trigger: "blur" }
                  ],
                        factoryName: [
                    { required: true, message: "厂商名称不能为空", trigger: "blur" }
                  ],
                        description: [
                    { required: true, message: "硬件描述不能为空", trigger: "blur" }
                  ],
                        hardwareImg: [
                    { required: true, message: "硬件图片不能为空", trigger: "blur" }
                  ],
                        onlineImg: [
                    { required: true, message: "在线图片不能为空", trigger: "blur" }
                  ],
                        offlineImg: [
                    { required: true, message: "离线图片不能为空", trigger: "blur" }
                  ],
                        alarmImg: [
                    { required: true, message: "报警图片不能为空", trigger: "blur" }
                  ],
                        runningImg: [
                    { required: true, message: "运行图片不能为空", trigger: "blur" }
                  ],
                        readCommand: [
                    { required: true, message: "读取命令不能为空", trigger: "blur" }
                  ],
                        checkMethod: [
                    { required: true, message: "校验方式不能为空", trigger: "blur" }
                  ],
        }
      };
    },
    created() {
      this.getList();
    },
    methods: {
      /** 查询硬件管理列表 */
      getList() {
        this.loading = true;
        listHardware(this.queryParams).then(response => {
          this.hardwareList = response.rows;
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
                        name: null,
                        productId: null,
                        productName: null,
                        factoryId: null,
                        factoryName: null,
                        description: null,
                        hardwareImg: null,
                        onlineImg: null,
                        offlineImg: null,
                        alarmImg: null,
                        runningImg: null,
                        readCommand: null,
                        checkMethod: null,
                        delFlag: null,
                        createBy: null,
                        createTime: null,
                        updateBy: null,
                        updateTime: null
        };
            this.bsHardwarePropertyList = [];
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
        this.title = "添加硬件管理";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getHardware(id).then(response => {
          this.form = response.data;
          this.bsHardwarePropertyList = response.data.bsHardwarePropertyList;
          this.open = true;
          this.title = "修改硬件管理";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            this.form.bsHardwarePropertyList = this.bsHardwarePropertyList;
            if (this.form.id != null) {
              updateHardware(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addHardware(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除硬件管理编号为"' + ids + '"的数据项？').then(function() {
          return delHardware(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 硬件属性序号 */
  rowBsHardwarePropertyIndex({ row, rowIndex }) {
    row.index = rowIndex + 1;
  },
  /** 硬件属性添加按钮操作 */
  handleAddBsHardwareProperty() {
    let obj = {};
    obj.code = "";
    obj.name = "";
    obj.unit = "";
    obj.instructNum = "";
    obj.readLocation = "";
    obj.readLength = "";
    obj.expandFactor = "";
    obj.isLittleEnd = "";
    obj.type = "";
    obj.serialNumber = "";
    this.bsHardwarePropertyList.push(obj);
  },
  /** 硬件属性删除按钮操作 */
  handleDeleteBsHardwareProperty() {
    if (this.checkedBsHardwareProperty.length == 0) {
      this.$modal.msgError("请先选择要删除的硬件属性数据");
    } else {
      const bsHardwarePropertyList = this.bsHardwarePropertyList;
      const checkedBsHardwareProperty = this.checkedBsHardwareProperty;
      this.bsHardwarePropertyList = bsHardwarePropertyList.filter(function(item) {
        return checkedBsHardwareProperty.indexOf(item.index) == -1
      });
    }
  },
  /** 复选框选中数据 */
  handleBsHardwarePropertySelectionChange(selection) {
    this.checkedBsHardwareProperty = selection.map(item => item.index)
  },
  /** 导出按钮操作 */
  handleExport() {
    this.download('business/hardware/export', {
      ...this.queryParams
    }, `hardware_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
