<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="集装箱" prop="packageId" v-if="!dialog">
        <container-select v-model="queryParams.packageId"/>
      </el-form-item>
      <el-form-item label="异常类型" prop="exceptionType">
        <el-select v-model="queryParams.exceptionType" placeholder="请选择异常类型" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_package_exception_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_package_exception_status"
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
          v-hasPermi="['transport:package_exception:add']"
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
          v-hasPermi="['transport:package_exception:edit']"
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
          v-hasPermi="['transport:package_exception:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5" v-if="false">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['transport:package_exception:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="package_exceptionList" @row-click="handleInfoDisplay" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="集装箱" align="center" prop="shipPackageInfo.num" />
      <el-table-column label="异常类型" align="center" prop="exceptionType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_package_exception_type" :value="scope.row.exceptionType"/>
        </template>
      </el-table-column>
      <el-table-column label="异常标题" align="center" prop="title" />
      <el-table-column label="异常说明" align="center" prop="des" />
      <el-table-column label="状态" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_package_exception_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="处理结果" align="center" prop="result" />
      <el-table-column label="异常处理费用" align="center" prop="dealFee" />
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />


    <!-- 集装箱异常信息对话框 -->
    <el-dialog :visible.sync="infoDisplay.open" width="60vw"
               append-to-body>
      <el-descriptions style="margin-top: 20px" title="集装箱异常信息" :column="4"  border>
        <template slot="extra">
          <el-button type="primary" size="small" @click="handleShipPackageSplit(form)">拆箱</el-button>
          <el-button type="primary" size="small" @click="handleUpdate(form)">修改</el-button>
          <el-button type="primary" size="small" @click="handleDelete(form)">删除</el-button>
        </template>
        <el-descriptions-item label="集装箱">
          {{checkParam(form.shipPackageInfo) ? '' : form.shipPackageInfo.num}}
        </el-descriptions-item>
        <el-descriptions-item label="异常类型">
          {{form.exceptionType}}
        </el-descriptions-item>
        <el-descriptions-item label="异常标题">
          {{form.title}}
        </el-descriptions-item>
        <el-descriptions-item label="异常说明">
          {{form.des}}
        </el-descriptions-item>
        <el-descriptions-item label="状态">
          {{form.status}}
        </el-descriptions-item>
        <el-descriptions-item label="处理结果">
          {{form.result}}
        </el-descriptions-item>
        <el-descriptions-item label="异常处理费用">
          {{form.dealFee}}
        </el-descriptions-item>
      </el-descriptions>
    </el-dialog>

    <!-- 添加或修改集装箱异常对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="60vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="集装箱" prop="packageId">
              <container-select v-model="form.packageId"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="异常类型" prop="exceptionType">
              <el-select v-model="form.exceptionType" placeholder="请选择异常类型">
                <el-option
                  v-for="dict in dict.type.jiayuhua_package_exception_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="异常标题" prop="title">
              <el-input v-model="form.title" placeholder="请输入异常标题" />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="异常说明" prop="des">
              <el-input v-model="form.des" placeholder="请输入异常说明" />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="状态" prop="status">
              <el-select v-model="form.status" placeholder="请选择状态">
                <el-option
                  v-for="dict in dict.type.jiayuhua_package_exception_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="处理结果">
              <editor v-model="form.result" :min-height="192"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="异常处理费用" prop="dealFee">
              <el-input v-model="form.dealFee" placeholder="请输入异常处理费用" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <!-- 拆箱对话框 -->
    <el-dialog :title="shipPackageSplit.title" :visible.sync="shipPackageSplit.open" width="70vw" append-to-body>
      <div style="width: 100%;height: 100%">
        <ship-package-split-view v-model="shipPackageSplit.shipPackageId" @childCreateResponse="handleChildCreateResponse"/>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listPackage_exception, getPackage_exception, delPackage_exception, addPackage_exception, updatePackage_exception } from "@/api/transport/package_exception";
import ShipPackageSelect from "@/components/ShipPackage/ShipPackageSelect.vue";
import ShipPackageTable from "@/components/ShipPackage/ShipPackageTable.vue";
import ShipPackageSplitView from "@/components/ShipPackageException/ShipPackageSplitView.vue";
import ContainerSelect from "@/components/Container/ContainerSelect.vue";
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
        this.queryParams.packageId = newValue;
        this.getList();
      }
    },
  },
  components: {ContainerSelect, ShipPackageSplitView, ShipPackageTable, ShipPackageSelect},
  dicts: ['jiayuhua_package_exception_type', 'jiayuhua_package_exception_status'],
  data() {
    return {
      shipPackageSplit: {
        open: false,
        shipPackageId: '',
        title: '',
      },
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
      // 集装箱异常表格数据
      package_exceptionList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        packageId: this.value,
        exceptionType: null,
        des: null,
        status: null,
        result: null,
        dealFee: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        packageId: [
          { required: true, message: "集装箱不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    checkParam,
    handleChildCreateResponse() {
      this.shipPackageSplit.open = false;
    },
    handleShipPackageSplit(row) {
      this.shipPackageSplit.open = true;
      this.shipPackageSplit.shipPackageId = row.packageId;
      this.shipPackageSplit.title = "拆箱操作"
    },
    /** 查询集装箱异常列表 */
    getList() {
      this.loading = true;
      listPackage_exception(this.queryParams).then(response => {
        this.package_exceptionList = response.rows;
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
        packageId: this.value,
        exceptionType: null,
        des: null,
        status: null,
        result: null,
        dealFee:null,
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
      this.title = "添加集装箱异常";
    },
    /** 修改按钮操作 */
    handleInfoDisplay(row) {
      this.reset();
      const id = row.id || this.ids
      getPackage_exception(id).then(response => {
        this.form = response.data;
        this.infoDisplay.open = true;
      });
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.open = true;
      this.title = "修改集装箱异常";
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updatePackage_exception(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addPackage_exception(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除集装箱异常编号为"' + ids + '"的数据项？').then(function() {
        return delPackage_exception(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('transport/package_exception/export', {
        ...this.queryParams
      }, `package_exception_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
