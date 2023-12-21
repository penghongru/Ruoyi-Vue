<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px" v-if="!dialog">
      <el-form-item label="仓库" prop="storeId">
        <store-unit-select v-model="queryParams.storeId"/>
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
          v-hasPermi="['store:store_agreement:add']"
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
          v-hasPermi="['store:store_agreement:edit']"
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
          v-hasPermi="['store:store_agreement:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5" v-if="false">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['store:store_agreement:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="store_agreementList" @row-click="handleInfoDisplay" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="仓库" align="center" prop="storeUnitInfo.name" />
      <el-table-column label="协议开始时间" align="center" prop="agreementStartDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.agreementStartDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="协议结束时间" align="center" prop="agreementEndDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.agreementEndDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="租金" align="center" prop="rent" />
      <el-table-column label="免堆期(天)" align="center" prop="freeDay" />
      <el-table-column label="超期费" align="center" prop="overFee" />
      <el-table-column label="超期费用类型" align="center" prop="overFeeType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_over_fee_type" :value="scope.row.overFeeType"/>
        </template>
      </el-table-column>
      <el-table-column label="装箱费" align="center" prop="packageFee" />
      <el-table-column label="装箱费类型" align="center" prop="packageFeeType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_package_fee_type" :value="scope.row.packageFeeType"/>
        </template>
      </el-table-column>
      <el-table-column label="拖车费" align="center" prop="trailerFee" />
      <el-table-column label="过磅费" align="center" prop="weighingFee" />
      <el-table-column label="过磅费类型" align="center" prop="weighingFeeType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_weighing_fee_type" :value="scope.row.weighingFeeType"/>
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


    <!-- 仓储协议信息对话框 -->
    <el-dialog :visible.sync="infoDisplay.open" width="60vw"
               append-to-body>
      <el-descriptions style="margin-top: 20px" title="仓储协议信息" :column="4"  border>
        <template slot="extra">
          <el-button type="primary" size="small" @click="handleUpdate(form)">修改</el-button>
          <el-button type="primary" size="small" @click="handleDelete(form)">删除</el-button>
        </template>
        <el-descriptions-item label="仓库">
          {{checkParam(form.storeUnitInfo) ? '' : form.storeUnitInfo.name}}
        </el-descriptions-item>
        <el-descriptions-item label="协议开始时间">
          {{parseTime(form.agreementStartDate, '{y}-{m}-{d}')}}
        </el-descriptions-item>
        <el-descriptions-item label="协议结束时间">
          {{parseTime(form.agreementEndDate, '{y}-{m}-{d}')}}
        </el-descriptions-item>
        <el-descriptions-item label="租金">
          {{form.rent}}
        </el-descriptions-item>
        <el-descriptions-item label="免堆期(天)">
          {{form.freeDay}}
        </el-descriptions-item>
        <el-descriptions-item label="超期费">
          {{form.overFee}}
        </el-descriptions-item>
        <el-descriptions-item label="超期费用类型">
          {{form.overFeeType}}
        </el-descriptions-item>
        <el-descriptions-item label="装箱费">
          {{form.packageFee}}
        </el-descriptions-item>
        <el-descriptions-item label="装箱费类型">
          {{form.packageFeeType}}
        </el-descriptions-item>
        <el-descriptions-item label="拖车费">
          {{form.trailerFee}}
        </el-descriptions-item>
        <el-descriptions-item label="过磅费">
          {{form.weighingFee}}
        </el-descriptions-item>
        <el-descriptions-item label="过磅费类型">
          {{form.weighingFeeType}}
        </el-descriptions-item>
      </el-descriptions>
    </el-dialog>

    <!-- 添加或修改仓储协议对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="60vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="仓库" prop="storeId">
              <store-unit-select v-model="form.storeId" :disable="dialog"/>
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
            <el-form-item label="租金" prop="rent">
              <el-input v-model="form.rent" placeholder="请输入租金" />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="免堆期(天)" prop="freeDay">
              <el-input v-model="form.freeDay" placeholder="请输入免堆期(天)" />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="超期费" prop="overFee">
              <el-input v-model="form.overFee" placeholder="请输入超期费" />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="超期费用类型" prop="overFeeType">
              <el-select v-model="form.overFeeType" placeholder="请选择超期费用类型">
                <el-option
                  v-for="dict in dict.type.jiayuhua_over_fee_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="装箱费" prop="packageFee">
              <el-input v-model="form.packageFee" placeholder="请输入装箱费" />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="装箱费类型" prop="packageFeeType">
              <el-select v-model="form.packageFeeType" placeholder="请选择装箱费类型">
                <el-option
                  v-for="dict in dict.type.jiayuhua_package_fee_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="拖车费" prop="trailerFee">
              <el-input v-model="form.trailerFee" placeholder="请输入拖车费" />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="过磅费" prop="weighingFee">
              <el-input v-model="form.weighingFee" placeholder="请输入过磅费" />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="过磅费类型" prop="weighingFeeType">
              <el-select v-model="form.weighingFeeType" placeholder="请选择过磅费类型">
                <el-option
                  v-for="dict in dict.type.jiayuhua_weighing_fee_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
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
import { listStore_agreement, getStore_agreement, delStore_agreement, addStore_agreement, updateStore_agreement } from "@/api/store/store_agreement";
import StoreUnitSelect from "@/components/StoreUnit/StoreUnitSelect.vue";
import {checkParam} from "../../utils/ruoyi";

export default {
  props: {
    value: {
      type: Number
    },
    dialog: {
      type: Boolean,
      default: false,
    }
  },
  watch: {
    value: {
      handler(newValue) {
        this.queryParams.storeId = newValue;
        this.getList();
      }
    },
  },
  components: {StoreUnitSelect},
  dicts: ['jiayuhua_over_fee_type', 'jiayuhua_package_fee_type', 'jiayuhua_weighing_fee_type'],
  data() {
    return {
      // 信息弹窗
      infoDisplay: {
        open: false,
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
      store_agreementList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        storeId: this.value,
        agreementStartDate: null,
        agreementEndDate: null,
        rent: null,
        freeDay: null,
        overFee: null,
        overFeeType: null,
        packageFee: null,
        packageFeeType: null,
        trailerFee: null,
        weighingFee: null,
        weighingFeeType: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        storeId: [
          { required: true, message: "仓库id不能为空", trigger: "blur" }
        ],
        agreementStartDate: [
          { required: true, message: "协议开始时间不能为空", trigger: "blur" }
        ],
        agreementEndDate: [
          { required: true, message: "协议结束时间不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    checkParam,
    /** 查询仓储协议列表 */
    getList() {
      this.loading = true;
      listStore_agreement(this.queryParams).then(response => {
        this.store_agreementList = response.rows;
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
        storeId: this.value,
        agreementStartDate: null,
        agreementEndDate: null,
        rent: null,
        freeDay: null,
        overFee: null,
        overFeeType: null,
        packageFee: null,
        packageFeeType: null,
        trailerFee: null,
        weighingFee: null,
        weighingFeeType: null,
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
    /** 行点击按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加仓储协议";
    },
    /** 修改按钮操作 */
    handleInfoDisplay(row) {
      this.reset();
      const id = row.id || this.ids
      getStore_agreement(id).then(response => {
        this.form = response.data;
        this.infoDisplay.open = true;
      });
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.open = true;
      this.title = "修改仓储协议";
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateStore_agreement(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addStore_agreement(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除仓储协议编号为"' + ids + '"的数据项？').then(function() {
        return delStore_agreement(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
        this.infoDisplay.open = false;
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('store/store_agreement/export', {
        ...this.queryParams
      }, `store_agreement_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
