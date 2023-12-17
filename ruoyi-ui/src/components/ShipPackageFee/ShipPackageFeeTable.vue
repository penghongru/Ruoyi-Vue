<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px" v-if="!dialog">
      <el-form-item label="集装箱" prop="packageId">
        <ship-package-select v-model="queryParams.packageId"/>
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
          v-hasPermi="['transport:ship_package_fee:add']"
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
          v-hasPermi="['transport:ship_package_fee:edit']"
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
          v-hasPermi="['transport:ship_package_fee:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5" v-if="false">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['transport:ship_package_fee:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="ship_package_feeList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="集装箱" align="center" prop="shipPackageInfo.packageNum" />
      <el-table-column label="海运费" align="center" prop="seaTransportFee" />
      <el-table-column label="汽运费" align="center" prop="truckTransportFee" />
      <el-table-column label="港杂费" align="center" prop="portChargeFee" />
      <el-table-column label="打单费" align="center" prop="orderFee" />
      <el-table-column label="开票费" align="center" prop="billFee" />
      <el-table-column label="利息" align="center" prop="interest" />
      <el-table-column label="租金" align="center" prop="rent" />
      <el-table-column label="过磅费" align="center" prop="outPoundFee" />
      <el-table-column label="仓储费" align="center" prop="storeFee" />
      <el-table-column label="铁路运输费" align="center" prop="railTransportFee" />
      <el-table-column label="保险费" align="center" prop="insuranceFee" />
      <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" fixed="right">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['transport:ship_package_fee:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['transport:ship_package_fee:remove']"
          >删除</el-button>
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

    <!-- 添加或修改集装箱费用对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="30vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="集装箱" prop="packageId">
              <ship-package-select v-model="form.packageId" :disable="dialog"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="保险费" prop="insuranceFee">
              <el-input v-model="form.insuranceFee" placeholder="请输入保险费" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="海运费" prop="seaTransportFee">
              <el-input v-model="form.seaTransportFee" placeholder="请输入海运费" type="number"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="汽运费" prop="truckTransportFee">
              <el-input v-model="form.truckTransportFee" placeholder="请输入汽运费" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="港杂费" prop="portChargeFee">
              <el-input v-model="form.portChargeFee" placeholder="请输入港杂费" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="打单费" prop="orderFee">
              <el-input v-model="form.orderFee" placeholder="请输入打单费" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="开票费" prop="billFee">
              <el-input v-model="form.billFee" placeholder="请输入开票费" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="利息" prop="interest">
              <el-input v-model="form.interest" placeholder="请输入利息" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="租金" prop="rent">
              <el-input v-model="form.rent" placeholder="请输入租金" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="过磅费" prop="outPoundFee">
              <el-input v-model="form.outPoundFee" placeholder="请输入过磅费" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="仓储费" prop="storeFee">
              <el-input v-model="form.storeFee" placeholder="请输入仓储费" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="铁路运输费" prop="railTransportFee">
              <el-input v-model="form.railTransportFee" placeholder="请输入铁路运输费" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入备注" />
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
import { listShip_package_fee, getShip_package_fee, delShip_package_fee, addShip_package_fee, updateShip_package_fee } from "@/api/transport/ship_package_fee";
import ShipPackageSelect from "@/components/ShipPackage/ShipPackageSelect.vue";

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
  components: {ShipPackageSelect},
  data() {
    return {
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
      // 集装箱费用表格数据
      ship_package_feeList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        packageId: this.value,
        seaTransportFee: null,
        truckTransportFee: null,
        portChargeFee: null,
        orderFee: null,
        billFee: null,
        interest: null,
        rent: null,
        outPoundFee: null,
        storeFee: null,
        railTransportFee: null,
        insuranceFee: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询集装箱费用列表 */
    getList() {
      this.loading = true;
      listShip_package_fee(this.queryParams).then(response => {
        this.ship_package_feeList = response.rows;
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
        seaTransportFee: null,
        truckTransportFee: null,
        portChargeFee: null,
        orderFee: null,
        billFee: null,
        interest: null,
        rent: null,
        outPoundFee: null,
        storeFee: null,
        railTransportFee: null,
        insuranceFee: null,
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
      this.title = "添加集装箱费用";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getShip_package_fee(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改集装箱费用";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateShip_package_fee(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addShip_package_fee(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除集装箱费用编号为"' + ids + '"的数据项？').then(function() {
        return delShip_package_fee(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('transport/ship_package_fee/export', {
        ...this.queryParams
      }, `ship_package_fee_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
