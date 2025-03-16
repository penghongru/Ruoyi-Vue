<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="单号" prop="code">
        <el-input
          v-model="queryParams.code"
          placeholder="请输入单号关键字"
          clearable
          @keyup.enter.native="handleQuery" />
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
          @click="handleAdd">
          新增
        </el-button>
      </el-col>
    </el-row>

    <el-table
      v-loading="loading"
      :data="orderList"
      @selection-change="handleSelectionChange"
      border>
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="编号" align="center" prop="id" width="60" />
      <el-table-column label="单号" align="center" prop="serialNumber" />
      <el-table-column label="客户" align="center" prop="customerName" />
      <el-table-column label="订单类型" align="center" prop="type" />
      <el-table-column label="总金额" align="center" prop="totalAmount" />
      <el-table-column label="状态" align="center" prop="status" />
      <el-table-column label="下单日期" align="center" prop="orderDate" width="100" />
      <el-table-column label="操作" align="center" width="180">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)">修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)">删除
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total > 0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <!-- 添加或修改订单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="type-selector">
              <el-form-item label="订单类型" prop="type" required>
                <el-radio-group
                  v-model="form.type"
                  @change="handleTypeChange"
                  :class="{ 'type-spot': form.type === '现货', 'type-custom': form.type === '定制' }">
                  <el-radio label="现货">
                    <span class="radio-label-content">
                      <i class="el-icon-shopping-cart-2"></i> 现货订单
                    </span>
                  </el-radio>
                  <el-radio label="定制">
                    <span class="radio-label-content">
                      <i class="el-icon-set-up"></i> 定制订单
                    </span>
                  </el-radio>
                </el-radio-group>
              </el-form-item>
            </div>
          </el-col>
          <el-col :span="6">
            <el-form-item label="客户" prop="customerName">
              <el-input v-model="form.customerName" placeholder="选择客户" />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="下单日期" prop="orderDate">
              <el-date-picker
                clearable
                v-model="form.orderDate"
                type="date"
                value-format="yyyy-MM-dd"
                placeholder="请选择下单日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input
                v-model="form.remark"
                type="textarea"
                placeholder="请输入内容"
                style="width: 100%;" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-divider content-position="center">产品信息</el-divider>
        <el-row :gutter="10" class="mb8">
          <el-col :span="1.5" v-if="form.type === '定制'">
            <el-button
              type="primary"
              icon="el-icon-plus"
              size="mini"
              @click="selectCustomizedProduct">选择定制产品</el-button>
          </el-col>
          <el-col :span="1.5" v-if="form.type === '现货'">
            <el-button
              type="primary"
              icon="el-icon-plus"
              size="mini"
              @click="selectSpotProduct">选择现货产品</el-button>
          </el-col>
        </el-row>
        <div class="order-product-section">
          <div class="product-cards-container">
            <div
              v-for="(product, productIndex) in orderProductList"
              :key="'product-' + productIndex"
              class="product-card-wrapper">
              <el-card class="product-card" shadow="hover">
                <div slot="header" class="product-card-header">
                  <span class="product-name">{{ product.productName }}</span>
                  <el-button
                    type="danger"
                    icon="el-icon-delete"
                    size="mini"
                    circle
                    @click="removeProduct(productIndex)"></el-button>
                </div>

                <div class="product-specs">
                  <el-collapse v-model="activeSpecs">
                    <el-collapse-item
                      :title="`产品规格列表 (${product.specList ? product.specList.length : 0}个规格)`"
                      :name="'spec-' + productIndex">
                      <div v-if="product.specList && product.specList.length > 0">
                        <el-row :gutter="10" class="mb8">
                          <el-col :span="1.5">
                            <el-button
                              type="primary"
                              size="mini"
                              icon="el-icon-plus"
                              @click="handleAddOrderProduct(product)"
                              v-if="form.type !== '现货'">添加规格</el-button>
                          </el-col>
                        </el-row>

                        <!-- 使用优化后的SpecList组件 -->
                        <spec-list 
                          :product="product"
                          :specs="product.specList"
                          :spec-modals="product.specModals"
                          :all-fields-read-only="form.type === '现货'"
                          :editable="form.type !== '现货'"
                          :can-add="form.type !== '现货'"
                          :can-delete="form.type !== '现货'"
                          @spec-param-change="handleSpecParamChange(product, $event.spec, $event.field)"
                          @delete-spec="removeSpec(product, $event)"
                          @add-spec="handleAddOrderProduct(product)"
                          ref="specLists">
                          <!-- 使用新增的命名插槽 -->
                          <template #header>
                            <div class="spec-header-title">
                              <h4>{{ product.productName }} - 规格列表</h4>
                            </div>
                          </template>
                          
                          <!-- 添加自定义底部 -->
                          <template #footer>
                            <div class="spec-footer-summary">
                              <p>总规格数: {{ product.specList.length }}</p>
                              <p>总金额: {{ calculateProductTotal(product) }} 元</p>
                            </div>
                          </template>
                        </spec-list>
                      </div>
                      <el-empty v-else description="暂无产品规格" :image-size="80"></el-empty>
                    </el-collapse-item>
                  </el-collapse>
                </div>
              </el-card>
            </div>

            <el-empty
              v-if="!orderProductList || orderProductList.length === 0"
              description="暂无产品，请点击添加按钮选择产品"
              :image-size="100"></el-empty>
          </div>
        </div>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
// 导入服务和组件
import { SpecList, SpecCard, SpecParamForm } from "@/components/ProductSpec";
import { loadOrderDetail, saveOrder, getOrderList, removeOrder } from "@/api/services/orderService";
import { loadProductDetail } from "@/api/services/productService";
import * as productFormulaUtils from "@/utils/product/productFormulaUtils";

export default {
  name: "OrderExample",
  components: {
    SpecList,
    SpecCard,
    SpecParamForm
  },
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
      // 订单表格数据
      orderList: [],
      // 订单产品表格数据
      orderProductList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 展开的规格面板
      activeSpecs: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        code: null
      },
      // 表单参数
      form: {
        type: '现货',
        customerName: '',
        orderDate: '',
        remark: '',
        orderProductList: []
      },
      // 表单校验
      rules: {
        type: [
          { required: true, message: "订单类型不能为空", trigger: "change" }
        ],
        customerName: [
          { required: true, message: "客户名称不能为空", trigger: "blur" }
        ],
        orderDate: [
          { required: true, message: "下单日期不能为空", trigger: "change" }
        ]
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询订单列表 */
    getList() {
      this.loading = true;
      getOrderList(this.queryParams).then(response => {
        this.orderList = response.rows;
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
        type: '现货',
        customerName: '',
        orderDate: '',
        remark: '',
        orderProductList: []
      };
      this.orderProductList = [];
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
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加订单";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const orderId = row.id || this.ids;
      
      // 使用服务加载订单数据
      loadOrderDetail(orderId).then(orderData => {
        this.form = orderData;
        // 设置订单产品列表
        this.orderProductList = orderData.orderProductList || [];
        
        this.open = true;
        this.title = "修改订单";
        
        // 展开所有规格面板
        this.$nextTick(() => {
          this.activeSpecs = this.orderProductList.map((_, index) => 'spec-' + index);
        });
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          // 使用服务保存订单
          this.form.orderProductList = this.orderProductList;
          saveOrder(this.form).then(response => {
            this.$modal.msgSuccess("操作成功");
            this.open = false;
            this.getList();
          });
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除订单编号为"' + ids + '"的数据项？').then(function() {
        return removeOrder(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 选择定制产品 */
    selectCustomizedProduct() {
      // 模拟选择产品
      const productId = 1; // 假设选择了ID为1的产品
      
      // 使用服务加载产品详情
      loadProductDetail(productId).then(productData => {
        // 创建产品对象
        const product = {
          productId: productData.id,
          productName: productData.name,
          operationFormula: productData.operationFormula,
          specModals: productData.specModals,
          specList: []
        };
        
        // 创建默认规格
        const defaultSpec = {
          productId: product.productId,
          productName: product.productName,
          name: '',
          count: 1,
          totalAmount: 0,
          params: {},
          remark: ''
        };
        
        // 初始化规格参数
        if (productData.specFields && productData.specFields.length > 0) {
          productData.specFields.forEach(field => {
            defaultSpec.params[field] = '';
          });
        }
        
        // 添加规格到产品
        product.specList.push(defaultSpec);
        
        // 添加产品到订单
        this.orderProductList.unshift(product);
        
        // 展开新产品的规格面板
        this.$nextTick(() => {
          this.activeSpecs = ['spec-0'];
        });
      });
    },
    /** 选择现货产品 */
    selectSpotProduct() {
      // 与选择定制产品类似，但处理逻辑有所不同
      const productId = 2; // 假设选择了ID为2的产品
      
      // 使用服务加载产品详情
      loadProductDetail(productId).then(productData => {
        // 创建产品对象
        const product = {
          productId: productData.id,
          productName: productData.name,
          operationFormula: productData.operationFormula,
          specModals: productData.specModals,
          specList: []
        };
        
        // 创建默认规格
        const defaultSpec = {
          productId: product.productId,
          productName: product.productName,
          name: productData.name, // 使用产品名称作为规格名称
          count: 1,
          totalAmount: 0,
          params: {},
          remark: ''
        };
        
        // 初始化规格参数
        if (productData.specFields && productData.specFields.length > 0) {
          productData.specFields.forEach(field => {
            defaultSpec.params[field] = '';
          });
        }
        
        // 添加规格到产品
        product.specList.push(defaultSpec);
        
        // 添加产品到订单
        this.orderProductList.unshift(product);
        
        // 展开新产品的规格面板
        this.$nextTick(() => {
          this.activeSpecs = ['spec-0'];
        });
      });
    },
    /** 添加规格 */
    handleAddOrderProduct(product) {
      // 创建新规格
      const newSpec = {
        productId: product.productId,
        productName: product.productName,
        name: "",
        count: 1,
        totalAmount: 0,
        params: {},
        remark: ""
      };
      
      // 初始化参数
      if (product.specModals && Array.isArray(product.specModals)) {
        product.specModals.forEach(field => {
          newSpec.params[field] = '';
        });
      }
      
      // 添加到规格列表
      product.specList.unshift(newSpec);
      
      // 如果有公式，计算初始值
      if (this.form.type === '定制' && product.operationFormula) {
        try {
          const formulas = Array.isArray(product.operationFormula) 
            ? product.operationFormula
            : JSON.parse(product.operationFormula);
          
          if (Array.isArray(formulas)) {
            // 使用公式工具库计算初始值
            newSpec.params = productFormulaUtils.calculateAllFormulas(formulas, newSpec.params);
            
            // 更新特殊字段
            productFormulaUtils.updateSpecialFields(product, newSpec, newSpec.params);
            
            // 计算总价
            newSpec.totalAmount = productFormulaUtils.calculateSpecTotalAmount(newSpec, newSpec.params);
          }
        } catch (e) {
          console.error('新规格初始化计算公式失败:', e);
        }
      }
    },
    /** 删除规格 */
    removeSpec(product, specIndex) {
      product.specList.splice(specIndex, 1);
    },
    /** 删除产品 */
    removeProduct(productIndex) {
      this.orderProductList.splice(productIndex, 1);
    },
    /** 处理规格参数变化 */
    handleSpecParamChange(product, spec, fieldName) {
      // 如果是现货产品，不允许修改参数
      if (this.form.type === '现货') {
        return;
      }
      
      console.log(`参数变化: ${fieldName} = ${spec.params[fieldName]}`);
      
      // 如果有公式，计算依赖的公式结果
      if (product.operationFormula) {
        try {
          const formulas = Array.isArray(product.operationFormula) 
            ? product.operationFormula
            : JSON.parse(product.operationFormula);
          
          if (Array.isArray(formulas)) {
            // 使用公式工具库计算依赖的公式
            spec.params = productFormulaUtils.calculateDependentFormulas(
              formulas, 
              spec.params, 
              fieldName
            );
            
            // 更新特殊字段
            productFormulaUtils.updateSpecialFields(product, spec, spec.params);
            
            // 计算总价
            spec.totalAmount = productFormulaUtils.calculateSpecTotalAmount(spec, spec.params);
          }
        } catch (e) {
          console.error('计算公式失败:', e);
        }
      }
    },
    /** 处理订单类型变化 */
    handleTypeChange(value) {
      console.log('订单类型变更为:', value);
      // 清空产品列表
      this.orderProductList = [];
    },
    /** 计算产品总金额 */
    calculateProductTotal(product) {
      if (!product.specList || product.specList.length === 0) {
        return 0;
      }
      
      let total = 0;
      product.specList.forEach(spec => {
        total += parseFloat(spec.totalAmount) || 0;
      });
      
      return total.toFixed(2);
    }
  }
};
</script>

<style scoped>
.type-selector {
  margin-bottom: 20px;
}
.type-selector .el-radio-group {
  display: flex;
  gap: 20px;
}
.radio-label-content {
  display: flex;
  align-items: center;
  gap: 5px;
}
.type-spot {
  color: #409EFF;
}
.type-custom {
  color: #67C23A;
}
.spec-header-title {
  margin-bottom: 15px;
  color: #409EFF;
}
.spec-footer-summary {
  margin-top: 10px;
  padding: 10px;
  background-color: #f8f8f8;
  border-radius: 4px;
}
.product-card-wrapper {
  margin-bottom: 20px;
}
.product-card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.product-name {
  font-size: 16px;
  font-weight: bold;
}
</style> 