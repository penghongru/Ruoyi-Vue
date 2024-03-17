<template>
  <div class="app-container">
    <el-form v-show="showSearch" ref="queryForm" :inline="true" :model="queryParams" label-width="68px" size="small">
<!--      <el-form-item label="仓库公司id" prop="companyId">-->


<!--        <el-input-->
<!--          v-model="queryParams.companyId"-->
<!--          clearable-->
<!--          placeholder="请输入仓库公司id"-->
<!--          @keyup.enter.native="handleQuery"-->
<!--        />-->
<!--      </el-form-item>-->

      <el-form-item label="仓库名称" prop="companyName">
        <div @click="selectUserClick('1')">
          <el-input
            v-model="queryParams.companyName"
            placeholder="请输入仓库名称"
            clearable
            readonly
            @keyup.enter.native="handleQuery"
          />
        </div>
<!--        <el-input-->
<!--          v-model="queryParams.companyName"-->
<!--          clearable-->
<!--          placeholder="请输入仓库名称"-->
<!--          @keyup.enter.native="handleQuery"-->
<!--        />-->
      </el-form-item>
      <el-form-item label="协议类型: 0-租赁;1-周转" prop="agreementType">
        <el-select v-model="queryParams.agreementType" clearable placeholder="请选择协议类型: 0-租赁;1-周转">
          <el-option
            v-for="dict in dict.type.jiayuhua_storage_agreement_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="租金" prop="rentFee">
        <el-input
          v-model="queryParams.rentFee"
          clearable
          placeholder="请输入租金"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="协议开始时间">
        <el-date-picker
          v-model="daterangeAgreementStartDate"
          end-placeholder="结束日期"
          range-separator="-"
          start-placeholder="开始日期"
          style="width: 240px"
          type="daterange"
          value-format="yyyy-MM-dd"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="协议结束时间">
        <el-date-picker
          v-model="daterangeAgreementEndDate"
          end-placeholder="结束日期"
          range-separator="-"
          start-placeholder="开始日期"
          style="width: 240px"
          type="daterange"
          value-format="yyyy-MM-dd"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="免费周转天数" prop="freeDays">
        <el-input
          v-model="queryParams.freeDays"
          clearable
          placeholder="请输入免费周转天数"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="超期收费类型: 0-固定收费;1-阶梯收费" prop="overFeeType">
        <el-select v-model="queryParams.overFeeType" clearable placeholder="请选择超期收费类型: 0-固定收费;1-阶梯收费">
          <el-option
            v-for="dict in dict.type.jiayuhua_product_action_fee_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="超期收费规则" prop="overFeeUnit">
        <el-input
          v-model="queryParams.overFeeUnit"
          clearable
          placeholder="请输入超期收费规则"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="装箱收费类型: 0-按箱收费;1-按吨收费" prop="packageFeeType">
        <el-select v-model="queryParams.packageFeeType" clearable
                   placeholder="请选择装箱收费类型: 0-按箱收费;1-按吨收费">
          <el-option
            v-for="dict in dict.type.jiayuhua_product_action_fee_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="装箱收费单位费用" prop="packageFeeUnit">
        <el-input
          v-model="queryParams.packageFeeUnit"
          clearable
          placeholder="请输入装箱收费单位费用"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="库磅收费类型: 0-按箱收费;1-按吨收费" prop="poundFeeType">
        <el-select v-model="queryParams.poundFeeType" clearable placeholder="请选择库磅收费类型: 0-按箱收费;1-按吨收费">
          <el-option
            v-for="dict in dict.type.jiayuhua_product_action_fee_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="库磅收费单位费用" prop="poundFeeUnit">
        <el-input
          v-model="queryParams.poundFeeUnit"
          clearable
          placeholder="请输入库磅收费单位费用"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="过筛收费类型: 0-按箱收费;1-按吨收费" prop="filterFeeType">
        <el-select v-model="queryParams.filterFeeType" clearable
                   placeholder="请选择过筛收费类型: 0-按箱收费;1-按吨收费">
          <el-option
            v-for="dict in dict.type.jiayuhua_product_action_fee_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="过筛收费单位费用" prop="filterFeeUnit">
        <el-input
          v-model="queryParams.filterFeeUnit"
          clearable
          placeholder="请输入过筛收费单位费用"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="包到港: 0-否;1-是" prop="coverToPort">
        <el-select v-model="queryParams.coverToPort" clearable placeholder="请选择包到港: 0-否;1-是">
          <el-option
            v-for="dict in dict.type.sys_yes_no"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button icon="el-icon-search" size="mini" type="primary" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8" v-if="!singleSelect">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:storage_agreement:add']"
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
          v-hasPermi="['business:storage_agreement:edit']"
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
          v-hasPermi="['business:storage_agreement:remove']"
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
          v-hasPermi="['business:storage_agreement:export']"
          icon="el-icon-download"
          plain
          size="mini"
          type="warning"
          @click="handleExport"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="storage_agreementList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column align="center" type="selection" width="55"/>
      <el-table-column align="center" label="协议ID" prop="storageAgreementId"/>
      <el-table-column align="center" label="仓库公司id" prop="companyId"/>
      <el-table-column align="center" label="仓库名称" prop="companyName"/>
      <el-table-column align="center" label="协议类型: 0-租赁;1-周转" prop="agreementType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_storage_agreement_type" :value="scope.row.agreementType"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="租金" prop="rentFee"/>
      <el-table-column align="center" label="协议开始时间" prop="agreementStartDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.agreementStartDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="协议结束时间" prop="agreementEndDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.agreementEndDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="免费周转天数" prop="freeDays"/>
      <el-table-column align="center" label="超期收费类型: 0-固定收费;1-阶梯收费" prop="overFeeType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_product_action_fee_type" :value="scope.row.overFeeType"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="超期收费规则" prop="overFeeUnit"/>
      <el-table-column align="center" label="装箱收费类型: 0-按箱收费;1-按吨收费" prop="packageFeeType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_product_action_fee_type" :value="scope.row.packageFeeType"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="装箱收费单位费用" prop="packageFeeUnit"/>
      <el-table-column align="center" label="库磅收费类型: 0-按箱收费;1-按吨收费" prop="poundFeeType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_product_action_fee_type" :value="scope.row.poundFeeType"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="库磅收费单位费用" prop="poundFeeUnit"/>
      <el-table-column align="center" label="过筛收费类型: 0-按箱收费;1-按吨收费" prop="filterFeeType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_product_action_fee_type" :value="scope.row.filterFeeType"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="过筛收费单位费用" prop="filterFeeUnit"/>
      <el-table-column align="center" label="包到港: 0-否;1-是" prop="coverToPort">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_yes_no" :value="scope.row.coverToPort"/>
        </template>
      </el-table-column>
      <el-table-column align="center" class-name="small-padding fixed-width" label="操作" v-if="!singleSelect">
        <template slot-scope="scope">
          <el-button
            v-hasPermi="['business:storage_agreement:edit']"
            icon="el-icon-edit"
            size="mini"
            type="text"
            @click="handleUpdate(scope.row)"
          >修改
          </el-button>
          <el-button
            v-hasPermi="['business:storage_agreement:remove']"
            icon="el-icon-delete"
            size="mini"
            type="text"
            @click="handleDelete(scope.row)"
          >删除
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total>0"
      :limit.sync="queryParams.pageSize"
      :page.sync="queryParams.pageNum"
      :total="total"
      @pagination="getList"
    />

    <!-- 添加或修改仓储协议对话框 -->
    <el-dialog :title="title" :visible.sync="open" append-to-body width="60%">
      <el-form ref="form" :model="form" :rules="rules" label-width="80px" label-position="top">

        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="仓库名称" prop="companyName">
              <div style="width: 220px"  @click="selectUserClick('0')" >
                <el-input
                  v-model="form.companyName"
                  placeholder="请输入仓库名称"
                  clearable
                  readonly
                  @keyup.enter.native="handleQuery"
                />
              </div>

            </el-form-item>
          </el-col>
          <el-col :span="6" >
            <el-form-item label="协议类型" prop="agreementType"  >
                <el-select v-model="form.agreementType" placeholder="请选择协议类型" >
                  <el-option
                    v-for="dict in dict.type.jiayuhua_storage_agreement_type"
                    :key="dict.value"
                    :label="dict.label"
                    :value="dict.value"
                  ></el-option>
                </el-select>

            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="租金" prop="rentFee">
                <el-input-number v-model="form.rentFee" :precision="2" :min="0"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="免费周转天数" prop="freeDays" >
                <el-input-number v-model="form.freeDays"  :min="0" :precision="0" placeholder="请输入免费周转天数"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="协议开始时间" prop="agreementStartDate" >

                <el-date-picker v-model="form.agreementStartDate"
                                clearable
                                placeholder="请选择协议开始时间"
                                type="date"
                                value-format="yyyy-MM-dd">
                </el-date-picker>

            </el-form-item>
          </el-col>
          <el-col :span="6">

            <el-form-item label="协议结束时间" prop="agreementEndDate" >

                <el-date-picker v-model="form.agreementEndDate"
                                clearable
                                placeholder="请选择协议结束时间"
                                type="date"
                                value-format="yyyy-MM-dd">
                </el-date-picker>

            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="超期收费类型" prop="overFeeType">

                <el-select v-model="form.overFeeType" placeholder="请选择超期收费类型">
                  <el-option
                    v-for="dict in dict.type.jiayuhua_product_action_fee_type"
                    :key="dict.value"
                    :label="dict.label"
                    :value="dict.value"
                  ></el-option>
                </el-select>



            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="超期收费规则" prop="overFeeUnit" >
              <div style="width: 220px">
                <el-input v-model="form.overFeeUnit" placeholder="请输入超期收费规则"/>
              </div>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="装箱收费类型" prop="packageFeeType">
              <el-select v-model="form.packageFeeType" placeholder="请选择装箱收费类型: 0-按箱收费;1-按吨收费">
                <el-option
                  v-for="dict in dict.type.jiayuhua_product_action_fee_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="装箱收费单位费用" prop="packageFeeUnit">
                <el-input-number v-model="form.packageFeeUnit" :precision="2" :min="0"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="库磅收费类型" prop="poundFeeType">
              <el-select v-model="form.poundFeeType" placeholder="请选择库磅收费类型: 0-按箱收费;1-按吨收费">
                <el-option
                  v-for="dict in dict.type.jiayuhua_product_action_fee_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="库磅收费单位费用" prop="poundFeeUnit">

              <el-input-number v-model="form.poundFeeUnit" :precision="2" :min="0"/>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="过筛收费类型" prop="filterFeeType">
              <el-select v-model="form.filterFeeType" placeholder="请选择过筛收费类型: 0-按箱收费;1-按吨收费">
                <el-option
                  v-for="dict in dict.type.jiayuhua_product_action_fee_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="过筛收费单位费用" prop="filterFeeUnit">

              <el-input-number v-model="form.filterFeeUnit" :precision="2" :min="0"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="包到港" prop="coverToPort">
              <el-select v-model="form.coverToPort" placeholder="请选择包到港: 0-否;1-是">
                <el-option
                  v-for="dict in dict.type.sys_yes_no"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6"><div class="grid-content ep-bg-purple" /></el-col>
        </el-row>








        <el-form-item label="备注">
          <editor v-model="form.remark" :min-height="192"/>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <el-dialog title="选择仓储" :visible.sync="dialog.selectStorage" width="60vw" append-to-body>
      <storageCompany :single-select="true" :operatingState="true" v-on:StorageCompany = 'showStorageCompany'  />
    </el-dialog>
  </div>
</template>

<script>
import {
  addStorage_agreement,
  delStorage_agreement,
  getStorage_agreement,
  listStorage_agreement,
  updateStorage_agreement
} from "@/api/business/storage_agreement";

import storageCompany from "@/views/business/storage_company/index.vue";

export default {
  name: "Storage_agreement",
  components: {storageCompany},
  props: {
    singleSelect: {
      type: Boolean,
      default: false,
    },
  },
  dicts: ['jiayuhua_storage_agreement_type', 'jiayuhua_product_action_fee_type', 'sys_yes_no'],
  data() {
    return {
      dialog: {
        selectStorage: false,
      },

      select: {
        input: false,
        query: false,
      },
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
      // 仓储协议表格数据
      storage_agreementList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 备注时间范围
      daterangeAgreementStartDate: [],
      // 备注时间范围
      daterangeAgreementEndDate: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        companyId: null,
        companyName: null,
        agreementType: null,
        rentFee: null,
        agreementStartDate: null,
        agreementEndDate: null,
        freeDays: null,
        overFeeType: null,
        overFeeUnit: null,
        packageFeeType: null,
        packageFeeUnit: null,
        poundFeeType: null,
        poundFeeUnit: null,
        filterFeeType: null,
        filterFeeUnit: null,
        coverToPort: null,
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
    /** 查询仓储协议列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.daterangeAgreementStartDate && '' != this.daterangeAgreementStartDate) {
        this.queryParams.params["beginAgreementStartDate"] = this.daterangeAgreementStartDate[0];
        this.queryParams.params["endAgreementStartDate"] = this.daterangeAgreementStartDate[1];
      }
      if (null != this.daterangeAgreementEndDate && '' != this.daterangeAgreementEndDate) {
        this.queryParams.params["beginAgreementEndDate"] = this.daterangeAgreementEndDate[0];
        this.queryParams.params["endAgreementEndDate"] = this.daterangeAgreementEndDate[1];
      }
      listStorage_agreement(this.queryParams).then(response => {
        this.storage_agreementList = response.rows;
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
        storageAgreementId: null,
        companyId: null,
        companyName: null,
        agreementType: null,
        rentFee: null,
        agreementStartDate: null,
        agreementEndDate: null,
        freeDays: null,
        overFeeType: null,
        overFeeUnit: null,
        packageFeeType: null,
        packageFeeUnit: null,
        poundFeeType: null,
        poundFeeUnit: null,
        filterFeeType: null,
        filterFeeUnit: null,
        coverToPort: null,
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
      this.daterangeAgreementStartDate = [];
      this.daterangeAgreementEndDate = [];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.storageAgreementId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加仓储协议";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const storageAgreementId = row.storageAgreementId || this.ids
      getStorage_agreement(storageAgreementId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改仓储协议";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.storageAgreementId != null) {
            updateStorage_agreement(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addStorage_agreement(this.form).then(response => {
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
      const storageAgreementIds = row.storageAgreementId || this.ids;
      this.$modal.confirm('是否确认删除仓储协议编号为"' + storageAgreementIds + '"的数据项？').then(function () {
        return delStorage_agreement(storageAgreementIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/storage_agreement/export', {
        ...this.queryParams
      }, `storage_agreement_${new Date().getTime()}.xlsx`)
    },
    selectUserClick(type) {
      if (type === '0') {
        this.select.input = true;
      } else if (type === '1') {
        this.select.query = true;
      }
      this.dialog.selectStorage = true;
    },
    showStorageCompany(row){
      if (this.select.input) {
        this.form.companyId = row.companyId;
        this.form.companyName = row.companyName;
      }
      if (this.select.query) {
        this.queryParams.companyId = row.companyId;
        this.queryParams.companyName = row.companyName;
      }
      this.dialog.selectStorage = false;
      this.select.input = false;
      this.select.query = false;
    },
    onRowClick(row){

      if (!this.singleSelect) {
        return;
      }
      this.$emit('storageAgreementSelect',row)
    },
  }
};
</script>
<style scoped>

</style>
