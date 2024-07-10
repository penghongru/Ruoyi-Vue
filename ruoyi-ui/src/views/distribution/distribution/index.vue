<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="仓库" prop="storehouseName">
        <div @click="onStorehouseSelectClick(queryParams)">
          <el-input
            v-model="queryParams.storehouseName"
            placeholder="请选择仓库"
            clearable
            @keyup.enter.native="handleQuery"
          />
        </div>
      </el-form-item>
      <el-form-item label="订单编号" prop="orderNo">
        <div @click="onOrderSelectClick(queryParams)">
          <el-input
            v-model="queryParams.orderNo"
            placeholder="请选择订单编号"
            clearable
            readonly
            @keyup.enter.native="handleQuery"
          />
        </div>
      </el-form-item>
      <el-form-item label="配货方式" prop="distributionType">
        <el-select v-model="queryParams.distributionType" placeholder="请选择配货方式" clearable>
          <el-option
            v-for="dict in dict.type.ym_distribution_deliver_method"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="负责人" prop="responseName">
        <div @click="onResponseSelectClick(queryParams)">
          <el-input
            v-model="queryParams.responseName"
            placeholder="请选择负责人"
            clearable
            readonly
            @keyup.enter.native="handleQuery"
          />
        </div>
      </el-form-item>
      <el-form-item label="商品" prop="productId">
        <div @click="onProductSelectClick(queryParams)">
          <el-input
            v-model="queryParams.productId"
            placeholder="请选择商品"
            clearable
            readonly
            @keyup.enter.native="handleQuery"
          />
        </div>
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
          v-hasPermi="['distribution:distribution:add']"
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
          v-hasPermi="['distribution:distribution:edit']"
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
          v-hasPermi="['distribution:distribution:remove']"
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
          v-hasPermi="['distribution:distribution:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="distributionList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="配货日期" align="center" prop="distributionDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.distributionDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="仓库" align="center" prop="storehouseName"/>
      <el-table-column label="订单编号" align="center" prop="orderNo"/>
      <el-table-column label="配货方式" align="center" prop="distributionType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.ym_distribution_deliver_method" :value="scope.row.distributionType"/>
        </template>
      </el-table-column>
      <el-table-column label="负责人" align="center" prop="responseName"/>
      <el-table-column label="店铺SKU" align="center" prop="storeSku"/>
      <el-table-column label="sku" align="center" prop="sku"/>
      <el-table-column label="商品编号" align="center" prop="productNo"/>
      <el-table-column label="正规JAN" align="center" prop="jan"/>
      <el-table-column label="单价" align="center" prop="unitPrice"/>
      <el-table-column label="数量" align="center" prop="count"/>
      <el-table-column label="备注" align="center" prop="remark"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['distribution:distribution:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['distribution:distribution:remove']"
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

    <!-- 添加或修改配货对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="配货日期" prop="distributionDate">
              <el-date-picker clearable
                              v-model="form.distributionDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择配货日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="仓库" prop="storehouseName">
              <div @click="onStorehouseSelectClick(form)">
                <el-input v-model="form.storehouseName" placeholder="请选择仓库" readonly/>
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="订单编号" prop="orderNo">
              <div @click="onOrderSelectClick(form)">
                <el-input v-model="form.orderNo" placeholder="请选择订单" readonly/>
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="配货方式" prop="distributionType">
              <el-select v-model="form.distributionType" placeholder="请选择配货方式">
                <el-option
                  v-for="dict in dict.type.ym_distribution_deliver_method"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="负责人" prop="responseName">
              <div @click="onResponseSelectClick(form)">
                <el-input v-model="form.responseName" placeholder="请选择负责人" readonly/>
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="商品" prop="productId">
              <div @click="onProductSelectClick(form)">
                <el-input v-model="form.productId" placeholder="请选择商品" readonly/>
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="店铺SKU" prop="storeSku">
              <el-input v-model="form.storeSku" placeholder="请输入店铺SKU"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="sku" prop="sku">
              <el-input v-model="form.sku" placeholder="请输入sku"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="商品编号" prop="productNo">
              <el-input v-model="form.productNo" placeholder="请输入商品编号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="正规JAN" prop="jan">
              <el-input v-model="form.jan" placeholder="请输入正规JAN"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="单价" prop="unitPrice">
              <el-input-number v-model="form.unitPrice" placeholder="请输入单价"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="数量" prop="count">
              <el-input-number v-model="form.count" placeholder="请输入数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <!-- 选择订单对话框 -->
    <el-dialog title="选择订单" :visible.sync="orderSelect.open" width="80vw" append-to-body>
      <order :single-select="true" @onSingleSelect="onOrderResponse"/>
    </el-dialog>
    <!-- 选择仓库对话框 -->
    <el-dialog title="选择仓库" :visible.sync="storehouseSelect.open" width="80vw" append-to-body>
      <storehouse :single-select="true" @onSingleSelect="onStorehouseResponse"/>
    </el-dialog>

    <!-- 选择负责人对话框 -->
    <el-dialog title="选择负责人" :visible.sync="responseSelect.open" width="80vw" append-to-body>
      <user :single-select="true" @onSingleSelect="onResponseResponse"/>
    </el-dialog>

    <!-- 选择商品对话框 -->
    <el-dialog title="选择商品" :visible.sync="productSelect.open" width="80vw" append-to-body>
      <product :single-select="true" @onSingleSelect="onProductResponse"/>
    </el-dialog>
  </div>
</template>

<script>
import {addDistribution, delDistribution, getDistribution, listDistribution, updateDistribution} from "@/api/distribution/distribution";
import Storehouse from "@/views/storage/storehouse/index.vue";
import Order from "@/views/order/order/index.vue";
import Product from "@/views/doc/product/index.vue";
import User from "@/views/system/user/index.vue";

export default {
  name: "Distribution",
  components: {User, Product, Order, Storehouse},
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
  },
  dicts: ['ym_distribution_deliver_method'],
  data() {
    return {
      storehouseSelect: {
        open: false,
        current: {},
      },
      responseSelect: {
        open: false,
        current: {},
      },
      orderSelect: {
        open: false,
        current: {},
      },
      productSelect: {
        open: false,
        current: {},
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
      // 配货表格数据
      distributionList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        storehouseId: null,
        storehouseName: null,
        orderId: null,
        orderNo: null,
        distributionType: null,
        responseId: null,
        responseName: null,
        productId: null,
        storeSku: null,
        sku: null,
        productNo: null,
        jan: null,
        unitPrice: null,
        year: null,
        typeId: null,
        typeName: null,
        categoryId: null,
        categoryName: null,
        img: null,
        count: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        storehouseId: [
          {required: true, message: "仓库id不能为空", trigger: "blur"}
        ],
        orderId: [
          {required: true, message: "订单id不能为空", trigger: "blur"}
        ],
        orderNo: [
          {required: true, message: "订单编号不能为空", trigger: "blur"}
        ],
        distributionType: [
          {required: true, message: "配货方式不能为空", trigger: "change"}
        ],
        responseId: [
          {required: true, message: "负责人id不能为空", trigger: "blur"}
        ],
        responseName: [
          {required: true, message: "负责人名称不能为空", trigger: "blur"}
        ],
        productId: [
          {required: true, message: "商品id不能为空", trigger: "blur"}
        ],
        storeSku: [
          {required: true, message: "店铺SKU不能为空", trigger: "blur"}
        ],
        sku: [
          {required: true, message: "sku不能为空", trigger: "blur"}
        ],
        productNo: [
          {required: true, message: "商品编号不能为空", trigger: "blur"}
        ],
        jan: [
          {required: true, message: "正规JAN不能为空", trigger: "blur"}
        ],
        count: [
          {required: true, message: "数量不能为空", trigger: "blur"}
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    onOrderSelectClick(row) {
      this.orderSelect.current = row;
      this.orderSelect.open = true;
    },
    onOrderResponse(data) {
      this.orderSelect.current.orderId = data.id;
      this.orderSelect.current.orderNo = data.orderNo;
      this.orderSelect.open = false;
    },
    onStorehouseSelectClick(row) {
      this.storehouseSelect.current = row;
      this.storehouseSelect.open = true;
    },
    onStorehouseResponse(data) {
      this.storehouseSelect.current.storehouseId = data.id;
      this.storehouseSelect.current.storehouseName = data.name;
      this.storehouseSelect.open = false;
    },
    onResponseSelectClick(row) {
      this.responseSelect.current = row;
      this.responseSelect.open = true;
    },
    onResponseResponse(data) {
      this.responseSelect.current.responseId = data.userId;
      this.responseSelect.current.responseName = data.nickName;
      this.responseSelect.open = false;
    },
    onProductSelectClick(row) {
      this.productSelect.current = row;
      this.productSelect.open = true;
    },
    onProductResponse(data) {
      this.productSelect.current.categoryId = data.categoryId;
      this.productSelect.current.categoryName = data.categoryName;
      this.productSelect.current.productId = data.id;
      this.productSelect.current.img = data.img;
      this.productSelect.current.jan = data.jan;
      this.productSelect.current.productNo = data.productNo;
      this.productSelect.current.sku = data.sku;
      this.productSelect.current.storeSku = data.storeSku;
      this.productSelect.current.typeId = data.typeId;
      this.productSelect.current.typeName = data.typeName;
      this.productSelect.current.unitPrice = data.unitPrice;
      this.productSelect.current.year = data.year;
      this.productSelect.open = false;
    },
    /** 查询配货列表 */
    getList() {
      this.loading = true;
      listDistribution(this.queryParams).then(response => {
        this.distributionList = response.rows;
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
        storehouseId: null,
        storehouseName: null,
        orderId: null,
        orderNo: null,
        distributionType: null,
        responseId: null,
        responseName: null,
        productId: null,
        storeSku: null,
        sku: null,
        productNo: null,
        jan: null,
        unitPrice: null,
        year: null,
        typeId: null,
        typeName: null,
        categoryId: null,
        categoryName: null,
        img: null,
        count: null,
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
      this.title = "添加配货";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getDistribution(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改配货";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateDistribution(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addDistribution(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除配货编号为"' + ids + '"的数据项？').then(function () {
        return delDistribution(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('distribution/distribution/export', {
        ...this.queryParams
      }, `distribution_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
