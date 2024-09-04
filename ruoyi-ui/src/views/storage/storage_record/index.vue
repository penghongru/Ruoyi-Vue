<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="打印状态" prop="printFlag">
                    <el-input
                        v-model="queryParams.printFlag"
                        placeholder="请输入打印状态"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="转移状态" prop="transferFlag">
                    <el-input
                        v-model="queryParams.transferFlag"
                        placeholder="请输入转移状态"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="批次号" prop="batchNo">
                    <el-input
                        v-model="queryParams.batchNo"
                        placeholder="请输入批次号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="入库时间" prop="storageDate">
                    <el-date-picker clearable
                                    v-model="queryParams.storageDate"
                                    type="date"
                                    value-format="yyyy-MM-dd"
                                    placeholder="请选择入库时间">
                    </el-date-picker>
                  </el-form-item>
                  <el-form-item label="添加时间" prop="addDate">
                    <el-date-picker clearable
                                    v-model="queryParams.addDate"
                                    type="date"
                                    value-format="yyyy-MM-dd"
                                    placeholder="请选择添加时间">
                    </el-date-picker>
                  </el-form-item>
                  <el-form-item label="产生源点id" prop="generateSourceId">
                    <el-input
                        v-model="queryParams.generateSourceId"
                        placeholder="请输入产生源点id"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="产生源点名称" prop="generateSourceName">
                    <el-input
                        v-model="queryParams.generateSourceName"
                        placeholder="请输入产生源点名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="编号" prop="wasteId">
                    <el-input
                        v-model="queryParams.wasteId"
                        placeholder="请输入编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="名称" prop="wasteName">
                    <el-input
                        v-model="queryParams.wasteName"
                        placeholder="请输入名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="危废代码" prop="serialNo">
                    <el-input
                        v-model="queryParams.serialNo"
                        placeholder="请输入危废代码"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="危废形态" prop="hazardousForm">
                    <el-input
                        v-model="queryParams.hazardousForm"
                        placeholder="请输入危废形态"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="主要成分" prop="mainIngredients">
                    <el-input
                        v-model="queryParams.mainIngredients"
                        placeholder="请输入主要成分"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="注意事项" prop="precautions">
                    <el-input
                        v-model="queryParams.precautions"
                        placeholder="请输入注意事项"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="单位" prop="unit">
                    <el-input
                        v-model="queryParams.unit"
                        placeholder="请输入单位"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="容器材质" prop="containerMaterial">
                    <el-input
                        v-model="queryParams.containerMaterial"
                        placeholder="请输入容器材质"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="容器容量" prop="containerCapacity">
                    <el-input
                        v-model="queryParams.containerCapacity"
                        placeholder="请输入容器容量"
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
            v-hasPermi="['storage:storage_record:add']"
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
            v-hasPermi="['storage:storage_record:edit']"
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
            v-hasPermi="['storage:storage_record:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['storage:storage_record:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="storage_recordList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="数字识别码" align="center" prop="identifyCode" />
              <el-table-column label="入库记录类型" align="center" prop="type" />
              <el-table-column label="打印状态" align="center" prop="printFlag" />
              <el-table-column label="转移状态" align="center" prop="transferFlag" />
              <el-table-column label="批次号" align="center" prop="batchNo" />
              <el-table-column label="入库时间" align="center" prop="storageDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.storageDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="添加时间" align="center" prop="addDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.addDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="产生源点id" align="center" prop="generateSourceId" />
              <el-table-column label="产生源点名称" align="center" prop="generateSourceName" />
              <el-table-column label="编号" align="center" prop="wasteId" />
              <el-table-column label="名称" align="center" prop="wasteName" />
              <el-table-column label="危废代码" align="center" prop="serialNo" />
              <el-table-column label="危害成分" align="center" prop="hazardousIngredients" />
              <el-table-column label="危废形态" align="center" prop="hazardousForm" />
              <el-table-column label="主要成分" align="center" prop="mainIngredients" />
              <el-table-column label="注意事项" align="center" prop="precautions" />
              <el-table-column label="危险特性" align="center" prop="hazardousIdentity" />
              <el-table-column label="单位" align="center" prop="unit" />
              <el-table-column label="容器类型" align="center" prop="containerType" />
              <el-table-column label="容器材质" align="center" prop="containerMaterial" />
              <el-table-column label="容器容量" align="center" prop="containerCapacity" />
              <el-table-column label="数量" align="center" prop="count" />
              <el-table-column label="拓展信息" align="center" prop="extra" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['storage:storage_record:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['storage:storage_record:remove']"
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

    <!-- 添加或修改入库记录对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="24">
                            <el-form-item label="数字识别码" prop="identifyCode">
                              <el-input v-model="form.identifyCode" type="textarea" placeholder="请输入内容" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="打印状态" prop="printFlag">
                              <el-input v-model="form.printFlag" placeholder="请输入打印状态" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="转移状态" prop="transferFlag">
                              <el-input v-model="form.transferFlag" placeholder="请输入转移状态" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="批次号" prop="batchNo">
                              <el-input v-model="form.batchNo" placeholder="请输入批次号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="入库时间" prop="storageDate">
                              <el-date-picker clearable
                                              v-model="form.storageDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择入库时间">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="添加时间" prop="addDate">
                              <el-date-picker clearable
                                              v-model="form.addDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择添加时间">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="产生源点id" prop="generateSourceId">
                              <el-input v-model="form.generateSourceId" placeholder="请输入产生源点id" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="产生源点名称" prop="generateSourceName">
                              <el-input v-model="form.generateSourceName" placeholder="请输入产生源点名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="编号" prop="wasteId">
                              <el-input v-model="form.wasteId" placeholder="请输入编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="名称" prop="wasteName">
                              <el-input v-model="form.wasteName" placeholder="请输入名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="危废代码" prop="serialNo">
                              <el-input v-model="form.serialNo" placeholder="请输入危废代码" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="危害成分" prop="hazardousIngredients">
                              <el-input v-model="form.hazardousIngredients" type="textarea" placeholder="请输入内容" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="危废形态" prop="hazardousForm">
                              <el-input v-model="form.hazardousForm" placeholder="请输入危废形态" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="主要成分" prop="mainIngredients">
                              <el-input v-model="form.mainIngredients" placeholder="请输入主要成分" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="注意事项" prop="precautions">
                              <el-input v-model="form.precautions" placeholder="请输入注意事项" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="危险特性" prop="hazardousIdentity">
                              <el-input v-model="form.hazardousIdentity" type="textarea" placeholder="请输入内容" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="单位" prop="unit">
                              <el-input v-model="form.unit" placeholder="请输入单位" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="容器材质" prop="containerMaterial">
                              <el-input v-model="form.containerMaterial" placeholder="请输入容器材质" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="容器容量" prop="containerCapacity">
                              <el-input v-model="form.containerCapacity" placeholder="请输入容器容量" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="拓展信息" prop="extra">
                              <el-input v-model="form.extra" type="textarea" placeholder="请输入内容" />
                            </el-form-item>
                          </el-col>
        </el-row>
            <el-divider content-position="center">转移记录信息</el-divider>
            <el-row :gutter="10" class="mb8">
              <el-col :span="1.5">
                <el-button type="primary" icon="el-icon-plus" size="mini" @click="handleAddHwTransferRecord">添加</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" icon="el-icon-delete" size="mini" @click="handleDeleteHwTransferRecord">删除</el-button>
              </el-col>
            </el-row>
            <el-table :data="hwTransferRecordList" :row-class-name="rowHwTransferRecordIndex" @selection-change="handleHwTransferRecordSelectionChange" ref="hwTransferRecord">
              <el-table-column type="selection" width="50" align="center" />
              <el-table-column label="序号" align="center" prop="index" width="50"/>
                      <el-table-column label="操作人" prop="actionBy" width="150">
                        <template slot-scope="scope">
                          <el-input v-model="scope.row.actionBy" placeholder="请输入操作人" />
                        </template>
                      </el-table-column>
                      <el-table-column label="操作时间" prop="actionTime" width="240">
                        <template slot-scope="scope">
                          <el-date-picker clearable v-model="scope.row.actionTime" type="date" value-format="yyyy-MM-dd" placeholder="请选择操作时间" />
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
  import { listStorage_record, getStorage_record, delStorage_record, addStorage_record, updateStorage_record } from "@/api/storage/storage_record";

  export default {
    name: "Storage_record",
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
        // 子表选中数据
        checkedHwTransferRecord: [],
        // 非单个禁用
        single: true,
        // 非多个禁用
        multiple: true,
        // 显示搜索条件
        showSearch: true,
        // 总条数
        total: 0,
        // 入库记录表格数据
        storage_recordList: [],
        // 转移记录表格数据
        hwTransferRecordList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        identifyCode: null,
                        type: null,
                        printFlag: null,
                        transferFlag: null,
                        batchNo: null,
                        storageDate: null,
                        addDate: null,
                        generateSourceId: null,
                        generateSourceName: null,
                        wasteId: null,
                        wasteName: null,
                        serialNo: null,
                        hazardousIngredients: null,
                        hazardousForm: null,
                        mainIngredients: null,
                        precautions: null,
                        hazardousIdentity: null,
                        unit: null,
                        containerType: null,
                        containerMaterial: null,
                        containerCapacity: null,
                        count: null,
                        extra: null,
        },
        // 表单参数
        form: {},
        // 表单校验
        rules: {
                        identifyCode: [
                    { required: true, message: "数字识别码不能为空", trigger: "blur" }
                  ],
                        generateSourceId: [
                    { required: true, message: "产生源点id不能为空", trigger: "blur" }
                  ],
                        wasteId: [
                    { required: true, message: "编号不能为空", trigger: "blur" }
                  ],
        }
      };
    },
    created() {
      this.getList();
    },
    methods: {
      /** 查询入库记录列表 */
      getList() {
        this.loading = true;
        listStorage_record(this.queryParams).then(response => {
          this.storage_recordList = response.rows;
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
                        identifyCode: null,
                        type: null,
                        printFlag: null,
                        transferFlag: null,
                        batchNo: null,
                        storageDate: null,
                        addDate: null,
                        generateSourceId: null,
                        generateSourceName: null,
                        wasteId: null,
                        wasteName: null,
                        serialNo: null,
                        hazardousIngredients: null,
                        hazardousForm: null,
                        mainIngredients: null,
                        precautions: null,
                        hazardousIdentity: null,
                        unit: null,
                        containerType: null,
                        containerMaterial: null,
                        containerCapacity: null,
                        count: null,
                        extra: null,
                        createBy: null,
                        createTime: null,
                        updateBy: null,
                        updateTime: null
        };
            this.hwTransferRecordList = [];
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
        this.title = "添加入库记录";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getStorage_record(id).then(response => {
          this.form = response.data;
          this.hwTransferRecordList = response.data.hwTransferRecordList;
          this.open = true;
          this.title = "修改入库记录";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            this.form.hwTransferRecordList = this.hwTransferRecordList;
            if (this.form.id != null) {
              updateStorage_record(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addStorage_record(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除入库记录编号为"' + ids + '"的数据项？').then(function() {
          return delStorage_record(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 转移记录序号 */
  rowHwTransferRecordIndex({ row, rowIndex }) {
    row.index = rowIndex + 1;
  },
  /** 转移记录添加按钮操作 */
  handleAddHwTransferRecord() {
    let obj = {};
    obj.actionBy = "";
    obj.actionTime = "";
    obj.extra = "";
    this.hwTransferRecordList.push(obj);
  },
  /** 转移记录删除按钮操作 */
  handleDeleteHwTransferRecord() {
    if (this.checkedHwTransferRecord.length == 0) {
      this.$modal.msgError("请先选择要删除的转移记录数据");
    } else {
      const hwTransferRecordList = this.hwTransferRecordList;
      const checkedHwTransferRecord = this.checkedHwTransferRecord;
      this.hwTransferRecordList = hwTransferRecordList.filter(function(item) {
        return checkedHwTransferRecord.indexOf(item.index) == -1
      });
    }
  },
  /** 复选框选中数据 */
  handleHwTransferRecordSelectionChange(selection) {
    this.checkedHwTransferRecord = selection.map(item => item.index)
  },
  /** 导出按钮操作 */
  handleExport() {
    this.download('storage/storage_record/export', {
      ...this.queryParams
    }, `storage_record_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
