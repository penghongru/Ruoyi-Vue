<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="仓库公司id" prop="companyId" v-show="false">
        <el-input
          v-model="queryParams.companyId"
          placeholder="请输入仓库公司id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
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

      </el-form-item>
      <el-form-item label="开始时间">
        <el-date-picker
          v-model="dateRangeAgreementStartDate"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="dateRange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="结束时间">
        <el-date-picker
          v-model="dateRangeAgreementEndDate"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="dateRange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="包到港" prop="coverToPort">
        <el-select v-model="queryParams.coverToPort" placeholder="请选择包到港" clearable>
          <el-option
            v-for="dict in dict.type.sys_yes_no"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="协议类型" prop="agreementType">
        <el-select v-model="queryParams.agreementType" placeholder="请选择协议类型" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_storage_agreement_type"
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
          v-hasPermi="['business:storage_agreement:add']"
        >新增
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['business:storage_agreement:edit']"
        >修改
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['business:storage_agreement:remove']"
        >删除
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['business:storage_agreement:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="storage_agreementList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <!--      <el-table-column label="协议ID" align="center" prop="storageAgreementId"/>-->
      <!--      <el-table-column label="仓库公司id" align="center" prop="companyId"/>-->
      <el-table-column label="仓库名称" align="center" prop="companyName"/>
      <el-table-column label="协议开始时间" align="center" prop="agreementStartDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.agreementStartDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="协议结束时间" align="center" prop="agreementEndDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.agreementEndDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="是否包到港" align="center" prop="coverToPort">
        <template v-slot="scope">
          <dict-tag :options="dict.type.sys_yes_no" :value="scope.row.coverToPort"/>
        </template>
      </el-table-column>
      <el-table-column label="协议类型" align="center" prop="agreementType">
        <template v-slot="scope">
          <dict-tag :options="dict.type.jiayuhua_storage_agreement_type" :value="scope.row.agreementType"/>
        </template>
      </el-table-column>
      <!--      <el-table-column label="仓储协议费用信息" align="center" prop="feeDetail"/>-->
      <el-table-column label="备注" align="center" prop="remark">
        <template v-slot="scope">
          <span v-html="scope.row.remark"></span>
        </template>

      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template v-slot="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['business:storage_agreement:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['business:storage_agreement:remove']"
          >删除
          </el-button>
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

    <!-- 添加或修改仓储协议对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="仓库名称" prop="companyName">
              <div style="width: 220px" @click="selectUserClick('0')">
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
          <el-col :span="6">
            <el-form-item label="协议开始时间" prop="agreementStartDate">
              <el-date-picker clearable
                              v-model="form.agreementStartDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择协议开始时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="协议结束时间" prop="agreementEndDate">
              <el-date-picker clearable
                              v-model="form.agreementEndDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择协议结束时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="是否包到港" prop="coverToPort">
              <el-select v-model="form.coverToPort" placeholder="请选择是否包到港">
                <el-option
                  v-for="dict in dict.type.sys_yes_no"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="协议类型" prop="agreementType">
              <el-select v-model="form.agreementType" placeholder="请选择协议类型">
                <el-option
                  v-for="dict in dict.type.jiayuhua_storage_agreement_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <!--          <el-col :span="24">-->
          <!--            <el-form-item label="仓储协议费用信息" prop="feeDetail">-->
          <!--              <el-input v-model="form.feeDetail" type="textarea" placeholder="请输入内容"/>-->
          <!--            </el-form-item>-->
          <!--          </el-col>-->
          <el-col :span="24">
            <el-form-item label="备注">
              <editor v-model="form.remark" :min-height="192"/>
            </el-form-item>
          </el-col>
        </el-row>
        <template>
          <el-tabs v-model="activeName" class="demo-tabs">
            <el-tab-pane label="费用信息" name="sumFeeInfos">
              <fee-edit ref="feeInfo" :fee-template="feeTemplate"/>
            </el-tab-pane>
          </el-tabs>
        </template>

      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <el-dialog title="选择仓储" :visible.sync="dialog.selectStorage" width="60vw" append-to-body>
      <storageCompany :single-select="true" :operatingState="true" v-on:StorageCompany='showStorageCompany'/>
    </el-dialog>
  </div>
</template>

<script>
import {
  addStorage_agreement,
  delStorage_agreement,
  getStorage_agreement,
  listStorage_agreement,
  updateStorage_agreement,
  getStorageAgreementTemplate
} from "@/api/business/storage_agreement";

import storageCompany from "@/views/business/storage_company/index.vue";
import FeeEdit from "@/components/FeeEdit/index.vue";

export default {
  name: "Storage_agreement",
  components: {FeeEdit, storageCompany},
  props: {
    // 数量限制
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

      activeName: 'sumFeeInfos',
      feeTemplate: null,
      defaultFeeInfoList: null,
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
      dateRangeAgreementStartDate: [],
      // 备注时间范围
      dateRangeAgreementEndDate: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        companyId: null,
        companyName: null,
        agreementStartDate: null,
        agreementEndDate: null,
        coverToPort: null,
        agreementType: null,
        feeDetail: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {}
    };
  },
  created() {
    this.getList();
    this.getTemplate()
  },
  methods: {
    /** 查询仓储协议列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.dateRangeAgreementStartDate && '' != this.dateRangeAgreementStartDate) {
        this.queryParams.params["beginAgreementStartDate"] = this.dateRangeAgreementStartDate[0];
        this.queryParams.params["endAgreementStartDate"] = this.dateRangeAgreementStartDate[1];
      }
      if (null != this.dateRangeAgreementEndDate && '' != this.dateRangeAgreementEndDate) {
        this.queryParams.params["beginAgreementEndDate"] = this.dateRangeAgreementEndDate[0];
        this.queryParams.params["endAgreementEndDate"] = this.dateRangeAgreementEndDate[1];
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
        agreementStartDate: null,
        agreementEndDate: null,
        coverToPort: null,
        agreementType: null,
        feeDetail: null,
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
      this.dateRangeAgreementStartDate = [];
      this.dateRangeAgreementEndDate = [];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.storageAgreementId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    onRowClick(row) {
      if (!this.singleSelect) {
        return;
      }
      this.$emit('onSingleSelect', row)
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加仓储协议";
      this.$nextTick(() => {
        this.$refs.feeInfo.setFeeInfoList(this.defaultFeeInfoList);
      })
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const storageAgreementId = row.storageAgreementId || this.ids
      getStorage_agreement(storageAgreementId).then(response => {
        this.form = response.data;
        
        if (JSON.parse(this.form.feeDetail) === null || JSON.parse(this.form.feeDetail).length === 0) {
          this.$nextTick(() => {
            this.$refs.feeInfo.setFeeInfoList(this.defaultFeeInfoList);
          })
        } else {
          this.$nextTick(() => {
            // console.log('JSON', JSON.parse(this.form.feeInfo))
            this.$refs.feeInfo.setFeeInfoList(JSON.parse(this.form.feeDetail));
          })
        }
        this.open = true;
        this.title = "修改仓储协议";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {

          let feeInfo = this.$refs.feeInfo.validationFeeInfoParameter()
          if (feeInfo.success) {
            this.form.feeDetail = JSON.stringify(this.$refs.feeInfo.getFeeInfo());

          } else {
            return this.$modal.alertError(feeInfo.msg)
          }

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
    showStorageCompany(row) {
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
    /** 获取费用模版 **/
    getTemplate() {
      getStorageAgreementTemplate().then(response => {
        this.feeTemplate = response.data

        this.defaultFeeInfoList = this.feeTemplate.feeInfoList;
      })
    },

  }
};
</script>
