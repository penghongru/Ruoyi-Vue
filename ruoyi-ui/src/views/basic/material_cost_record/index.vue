<template>
  <div class="app-container">
    <el-form class="search-box" :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="增领材料编号" prop="code">
        <el-input
            v-model="queryParams.code"
            placeholder="请输入增领材料编号"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="物料名称" prop="name">
        <el-input
            v-model="queryParams.name"
            placeholder="请输入物料名称"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <!-- <el-form-item label="增领数量" prop="count">
        <el-input
            v-model="queryParams.count"
            placeholder="请输入增领数量"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item> -->
      <el-form-item label="增领原因" prop="reason">
        <el-select v-model="queryParams.reason" placeholder="请选择增领原因" clearable>
          <el-option
              v-for="dict in dict.type.beta_material_cost_reason"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="日期">
        <el-date-picker
          v-model="dateRangeDay"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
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
            v-hasPermi="['basic:material_cost_record:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="success"
            plain
            icon="el-icon-s-order"
            size="mini"
            @click="handleBatchAdd"
            v-hasPermi="['basic:material_cost_record:add']"
        >批量新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="success"
            plain
            icon="el-icon-edit"
            size="mini"
            :disabled="single"
            @click="handleUpdate"
            v-hasPermi="['basic:material_cost_record:edit']"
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
            v-hasPermi="['basic:material_cost_record:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            :disabled="multiple"
            @click="handleExport"
            v-hasPermi="['basic:material_cost_record:export']"
        >导出</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="info"
            plain
            icon="el-icon-setting"
            size="mini"
            @click="handleApprovalConfig"
            v-hasPermi="['basic:module_approval_config:list']"
        >审批配置</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="material_cost_recordList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="编号" align="center" prop="id" width="120" />
      <el-table-column label="增领材料编号" align="center" prop="code" />
      <el-table-column label="物料编码" align="center" prop="name" show-overflow-tooltip />
      <el-table-column label="物料名称" align="center">
        <template slot-scope="scope">
          <MaterialConfigInfo :material-code="scope.row.name" />
        </template>
      </el-table-column>
      <el-table-column label="增领数量" align="center" prop="count" />
      <el-table-column label="增领原因" align="center" prop="reason">
        <template slot-scope="scope">
              <dict-tag :options="dict.type.beta_material_cost_reason" :value="scope.row.reason"/>
        </template>
      </el-table-column>
      <el-table-column label="日期" align="center" prop="day" width="120">
        <template slot-scope="scope">
          {{ parseTime(scope.row.day, '{y}-{m}-{d}') }}
        </template>
      </el-table-column>
      <el-table-column label="审批状态" align="center" prop="approvalStatus" width="100">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.approvalStatus === 'pending'" type="warning">待审批</el-tag>
          <el-tag v-else-if="scope.row.approvalStatus === 'processing'" type="primary">审批中</el-tag>
          <el-tag v-else-if="scope.row.approvalStatus === 'approved'" type="success">已通过</el-tag>
          <el-tag v-else-if="scope.row.approvalStatus === 'rejected'" type="danger">已拒绝</el-tag>
          <el-tag v-else type="info">未知</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="做单人" align="center" prop="createBy" width="120" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['basic:material_cost_record:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['basic:material_cost_record:remove']"
          >删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-row :gutter="20" v-if="multipleSelect">
      <el-col :span="1.5" :offset="22" style="margin-top: 20px">
        <el-button type="primary" @click="onMultipleSelectSure">确定</el-button>
      </el-col>
    </el-row>

    <!-- 审批配置对话框 -->
    <module-approval-config
      :visible.sync="configVisible"
      @success="handleConfigSuccess"
    />

    <pagination
        v-if="!multipleSelect"
        v-show="total>0"
        :total="total"
        :page.sync="queryParams.pageNum"
        :limit.sync="queryParams.pageSize"
        @pagination="getList"
    />

    <!-- 添加或修改增领材料对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="物料编码" prop="name">
              <ChoiceMaterialConfig v-model="form.name" :obj="form" p-key="price" placeholder="请选择物料编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="增领数量" prop="count">
              <el-input v-model="form.count" placeholder="请输入增领数量" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="增领原因" prop="reason">
              <el-radio-group v-model="form.reason">
                <el-radio
                    v-for="dict in dict.type.beta_material_cost_reason"
                    :key="dict.value"
                    :label="dict.value"
                >{{dict.label}}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="日期" prop="day">
              <el-date-picker
                v-model="form.day"
                type="date"
                value-format="yyyy-MM-dd"
                placeholder="选择日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12" v-if="form.reason === '生成不良'">
            <el-form-item label="生产设备" prop="productionDeviceId">
              <ChoiceProductionDevice v-model="form.productionDeviceId" :obj="form" name-key="productionDeviceName" placeholder="请选择生产设备" />
            </el-form-item>
          </el-col>
          <el-col :span="12" v-if="form.reason === '其他'">
            <el-form-item label="损耗原因" prop="reasonRemark">
              <el-input v-model="form.reasonRemark" type="textarea" :autosize="{ minRows: 2, maxRows: 4}" placeholder="请输入损耗原因" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 批量新增弹窗 -->
    <BatchAddMaterialCostRecord
      :visible.sync="batchAddVisible"
      @success="handleBatchAddSuccess"
    />
  </div>
</template>

<script>
  import { listMaterial_cost_record, getMaterial_cost_record, delMaterial_cost_record, addMaterial_cost_record, updateMaterial_cost_record } from "@/api/basic/material_cost_record";
  import { ChoiceProductionDevice } from "@/components/ProductionDeviceManage";
  import { ChoiceMaterialConfig, MaterialConfigInfo } from '@/components/MaterialManage'
  import { parseTime } from "@/utils/ruoyi";
  import BatchAddMaterialCostRecord from './batchAdd.vue';
  import ModuleApprovalConfig from '@/components/ModuleApprovalConfig';

  export default {
    name: "Material_cost_record",
    components: {
      ChoiceProductionDevice,
      ChoiceMaterialConfig,
      MaterialConfigInfo,
      BatchAddMaterialCostRecord,
      ModuleApprovalConfig
    },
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
        dicts: ['beta_material_cost_reason'],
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
        // 增领材料表格数据
        material_cost_recordList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 批量新增弹窗显示状态
        batchAddVisible: false,
        // 审批配置弹窗显示状态
        configVisible: false,
        // 日期范围
        dateRangeDay: [],
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        code: null,
                        customerId: null,
                        customerName: null,
                        agentId: null,
                        agentName: null,
                        name: null,
                        price: null,
                        count: null,
                        reason: null,
                        day: null,
        },
        // 表单参数
        form: {},
        // 表单校验
        rules: {
          name: [
            { required: true, message: "物料名称不能为空", trigger: "change" }
          ],
          count: [
            { required: true, message: "增领数量不能为空", trigger: "blur" }
          ],
          reason: [
            { required: true, message: "增领原因不能为空", trigger: "change" }
          ],
          day: [
            { required: true, message: "日期不能为空", trigger: "change" }
          ]
        }
      };
    },
    created() {
      this.getList();
    },
    methods: {
      /** 查询增领材料列表 */
      getList() {
        this.loading = true;
        this.queryParams.params = {};
        if (null != this.dateRangeDay && '' != this.dateRangeDay) {
          this.queryParams.params["beginRecordDay"] = this.dateRangeDay[0];
          this.queryParams.params["endRecordDay"] = this.dateRangeDay[1];
        }
        listMaterial_cost_record(this.queryParams).then(response => {
          this.material_cost_recordList = response.rows;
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
                        customerId: null,
                        customerName: null,
                        agentId: null,
                        agentName: null,
                        name: null,
                        price: null,
                        count: null,
                        reason: null,
                        day: null,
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
        this.dateRangeDay = [];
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
        this.title = "添加增领材料";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getMaterial_cost_record(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改增领材料";
        });
      },
      /** 提交按钮 */
      submitForm() {
        if (this.form.reason === '其他') {
          if (!this.form.reasonRemark || this.form.reasonRemark === '') {
            this.$modal.msgError("请输入其他原因");
            return;
          }
        }
        this.$refs["form"].validate(valid => {
          if (valid) {

            if (this.form.id != null) {
              updateMaterial_cost_record(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addMaterial_cost_record(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除增领材料编号为"' + ids + '"的数据项？').then(function() {
          return delMaterial_cost_record(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('basic/material_cost_record/export', {
      ...this.queryParams
    }, `material_cost_record_${new Date().getTime()}.xlsx`)
  },
  /** 批量新增按钮操作 */
  handleBatchAdd() {
    this.batchAddVisible = true;
  },
  /** 批量新增成功回调 */
  handleBatchAddSuccess() {
    this.getList();
  },
  /** 审批配置按钮操作 */
  handleApprovalConfig() {
    this.configVisible = true;
  },
  /** 审批配置成功回调 */
  handleConfigSuccess() {
    this.$modal.msgSuccess('审批配置保存成功');
  }
  }
  };
</script>
