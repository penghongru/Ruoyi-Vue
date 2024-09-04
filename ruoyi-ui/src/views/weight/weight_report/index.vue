<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="产生时间" prop="generateDate">
                    <el-date-picker clearable
                                    v-model="queryParams.generateDate"
                                    type="date"
                                    value-format="yyyy-MM-dd"
                                    placeholder="请选择产生时间">
                    </el-date-picker>
                  </el-form-item>
                  <el-form-item label="贮存点id" prop="storehouseId">
                    <el-input
                        v-model="queryParams.storehouseId"
                        placeholder="请输入贮存点id"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="贮存的名称" prop="storehouseName">
                    <el-input
                        v-model="queryParams.storehouseName"
                        placeholder="请输入贮存的名称"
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
            v-hasPermi="['weight:weight_report:add']"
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
            v-hasPermi="['weight:weight_report:edit']"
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
            v-hasPermi="['weight:weight_report:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['weight:weight_report:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="weight_reportList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="产生时间" align="center" prop="generateDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.generateDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="备注" align="center" prop="remark" />
              <el-table-column label="贮存点id" align="center" prop="storehouseId" />
              <el-table-column label="贮存的名称" align="center" prop="storehouseName" />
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
              v-hasPermi="['weight:weight_report:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['weight:weight_report:remove']"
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

    <!-- 添加或修改称重上报对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="产生时间" prop="generateDate">
                              <el-date-picker clearable
                                              v-model="form.generateDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择产生时间">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="备注" prop="remark">
                              <el-input v-model="form.remark" type="textarea" placeholder="请输入内容" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="贮存点id" prop="storehouseId">
                              <el-input v-model="form.storehouseId" placeholder="请输入贮存点id" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="贮存的名称" prop="storehouseName">
                              <el-input v-model="form.storehouseName" placeholder="请输入贮存的名称" />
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
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
  import { listWeight_report, getWeight_report, delWeight_report, addWeight_report, updateWeight_report } from "@/api/weight/weight_report";

  export default {
    name: "Weight_report",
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
        // 称重上报表格数据
        weight_reportList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        generateDate: null,
                        storehouseId: null,
                        storehouseName: null,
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
                        storehouseId: [
                    { required: true, message: "贮存点id不能为空", trigger: "blur" }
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
      /** 查询称重上报列表 */
      getList() {
        this.loading = true;
        listWeight_report(this.queryParams).then(response => {
          this.weight_reportList = response.rows;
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
                        generateDate: null,
                        remark: null,
                        storehouseId: null,
                        storehouseName: null,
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
        this.title = "添加称重上报";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getWeight_report(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改称重上报";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              updateWeight_report(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addWeight_report(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除称重上报编号为"' + ids + '"的数据项？').then(function() {
          return delWeight_report(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('weight/weight_report/export', {
      ...this.queryParams
    }, `weight_report_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
