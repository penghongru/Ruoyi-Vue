<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="采购单id" prop="orderId">
        <el-input
          v-model="queryParams.orderId"
          placeholder="请输入采购单id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="商品id" prop="productId">
        <el-input
          v-model="queryParams.productId"
          placeholder="请输入商品id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="单价" prop="unitPrice">
        <el-input
          v-model="queryParams.unitPrice"
          placeholder="请输入单价"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="数量" prop="count">
        <el-input
          v-model="queryParams.count"
          placeholder="请输入数量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="结算磅" prop="settlePound">
        <el-select v-model="queryParams.settlePound" placeholder="请选择结算磅" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_settle_pound"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="箱数" prop="boxCount">
        <el-input
          v-model="queryParams.boxCount"
          placeholder="请输入箱数"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="包到港" prop="delivery">
        <el-select v-model="queryParams.delivery" placeholder="请选择包到港" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_yes_no"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="开票" prop="invoicing">
        <el-select v-model="queryParams.invoicing" placeholder="请选择开票" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_yes_no"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="开始交货时间" prop="deliveryStartDate">
        <el-date-picker clearable
          v-model="queryParams.deliveryStartDate"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择开始交货时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="截止交货时间" prop="deliveryEndDate">
        <el-date-picker clearable
          v-model="queryParams.deliveryEndDate"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择截止交货时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="付款时间" prop="paymentDate">
        <el-date-picker clearable
          v-model="queryParams.paymentDate"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择付款时间">
        </el-date-picker>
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
          v-hasPermi="['purchase:order_detail:add']"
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
          v-hasPermi="['purchase:order_detail:edit']"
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
          v-hasPermi="['purchase:order_detail:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['purchase:order_detail:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="order_detailList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="主键id" align="center" prop="id" />
      <el-table-column label="采购单id" align="center" prop="orderId" />
      <el-table-column label="商品id" align="center" prop="productId" />
      <el-table-column label="单价" align="center" prop="unitPrice" />
      <el-table-column label="数量" align="center" prop="count" />
      <el-table-column label="结算磅" align="center" prop="settlePound">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_settle_pound" :value="scope.row.settlePound"/>
        </template>
      </el-table-column>
      <el-table-column label="箱数" align="center" prop="boxCount" />
      <el-table-column label="包到港" align="center" prop="delivery">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_yes_no" :value="scope.row.delivery"/>
        </template>
      </el-table-column>
      <el-table-column label="开票" align="center" prop="invoicing">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_yes_no" :value="scope.row.invoicing"/>
        </template>
      </el-table-column>
      <el-table-column label="开始交货时间" align="center" prop="deliveryStartDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.deliveryStartDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="截止交货时间" align="center" prop="deliveryEndDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.deliveryEndDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="付款时间" align="center" prop="paymentDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.paymentDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['purchase:order_detail:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['purchase:order_detail:remove']"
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

    <!-- 添加或修改采购单详情对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="采购单id" prop="orderId">
          <el-input v-model="form.orderId" placeholder="请输入采购单id" />
        </el-form-item>
        <el-form-item label="商品id" prop="productId">
          <el-input v-model="form.productId" placeholder="请输入商品id" />
        </el-form-item>
        <el-form-item label="单价" prop="unitPrice">
          <el-input v-model="form.unitPrice" placeholder="请输入单价" />
        </el-form-item>
        <el-form-item label="数量" prop="count">
          <el-input v-model="form.count" placeholder="请输入数量" />
        </el-form-item>
        <el-form-item label="结算磅" prop="settlePound">
          <el-select v-model="form.settlePound" placeholder="请选择结算磅">
            <el-option
              v-for="dict in dict.type.jiayuhua_settle_pound"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="箱数" prop="boxCount">
          <el-input v-model="form.boxCount" placeholder="请输入箱数" />
        </el-form-item>
        <el-form-item label="包到港" prop="delivery">
          <el-select v-model="form.delivery" placeholder="请选择包到港">
            <el-option
              v-for="dict in dict.type.jiayuhua_yes_no"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="开票" prop="invoicing">
          <el-select v-model="form.invoicing" placeholder="请选择开票">
            <el-option
              v-for="dict in dict.type.jiayuhua_yes_no"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="开始交货时间" prop="deliveryStartDate">
          <el-date-picker clearable
            v-model="form.deliveryStartDate"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择开始交货时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="截止交货时间" prop="deliveryEndDate">
          <el-date-picker clearable
            v-model="form.deliveryEndDate"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择截止交货时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="付款时间" prop="paymentDate">
          <el-date-picker clearable
            v-model="form.paymentDate"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择付款时间">
          </el-date-picker>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listOrder_detail, getOrder_detail, delOrder_detail, addOrder_detail, updateOrder_detail } from "@/api/purchase/order_detail";

export default {
  name: "Order_detail",
  dicts: ['jiayuhua_settle_pound', 'jiayuhua_yes_no'],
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
      // 采购单详情表格数据
      order_detailList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        orderId: null,
        productId: null,
        unitPrice: null,
        count: null,
        settlePound: null,
        boxCount: null,
        delivery: null,
        invoicing: null,
        deliveryStartDate: null,
        deliveryEndDate: null,
        paymentDate: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        orderId: [
          { required: true, message: "采购单id不能为空", trigger: "blur" }
        ],
        productId: [
          { required: true, message: "商品id不能为空", trigger: "blur" }
        ],
        deliveryStartDate: [
          { required: true, message: "开始交货时间不能为空", trigger: "blur" }
        ],
        deliveryEndDate: [
          { required: true, message: "截止交货时间不能为空", trigger: "blur" }
        ],
        paymentDate: [
          { required: true, message: "付款时间不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询采购单详情列表 */
    getList() {
      this.loading = true;
      listOrder_detail(this.queryParams).then(response => {
        this.order_detailList = response.rows;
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
        orderId: null,
        productId: null,
        unitPrice: null,
        count: null,
        settlePound: null,
        boxCount: null,
        delivery: null,
        invoicing: null,
        deliveryStartDate: null,
        deliveryEndDate: null,
        paymentDate: null,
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
      this.title = "添加采购单详情";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getOrder_detail(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改采购单详情";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateOrder_detail(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addOrder_detail(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除采购单详情编号为"' + ids + '"的数据项？').then(function() {
        return delOrder_detail(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('purchase/order_detail/export', {
        ...this.queryParams
      }, `order_detail_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
