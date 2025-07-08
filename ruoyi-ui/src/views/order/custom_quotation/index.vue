<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="核价单号" prop="code">
        <el-input
          v-model="queryParams.code"
          placeholder="请输入核价单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="订单编号" prop="orderId">
        <el-input
          v-model="queryParams.orderId"
          placeholder="请输入订单编号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="团队" prop="team">
        <el-input
          v-model="queryParams.team"
          placeholder="请输入团队"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="下单人" prop="orderUser">
        <el-input
          v-model="queryParams.orderUser"
          placeholder="请输入下单人"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="下单日期" prop="orderDate">
        <el-date-picker clearable
                        v-model="queryParams.orderDate"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择下单日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="出货日期" prop="deliveryDate">
        <el-date-picker clearable
                        v-model="queryParams.deliveryDate"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择出货日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="生产单号" prop="productionOrderNo">
        <el-input
          v-model="queryParams.productionOrderNo"
          placeholder="请输入生产单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-table v-loading="loading" :data="custom_quotationList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="编号" align="center" prop="id"/>
      <el-table-column label="核价单号" align="center" prop="code"/>
      <el-table-column label="订单编号" align="center" prop="orderId"/>
      <el-table-column label="团队" align="center" prop="team"/>
      <el-table-column label="下单人" align="center" prop="orderUser"/>
      <el-table-column label="下单日期" align="center" prop="orderDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.orderDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="出货日期" align="center" prop="deliveryDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.deliveryDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="生产单号" align="center" prop="productionOrderNo"/>
      <el-table-column label="货架类型" align="center" prop="shelfType"/>
      <el-table-column label="状态" align="center" prop="status"/>
      <el-table-column label="备注" align="center" prop="remark"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['order:custom_quotation:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['order:custom_quotation:remove']"
          >删除
          </el-button>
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

    <!-- 添加或修改定制核价单明细对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="核价单号" prop="code">
              <el-input v-model="form.code" placeholder="请输入核价单号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="订单编号" prop="orderId">
              <el-input v-model="form.orderId" placeholder="请输入订单编号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="团队" prop="team">
              <el-input v-model="form.team" placeholder="请输入团队"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="下单人" prop="orderUser">
              <el-input v-model="form.orderUser" placeholder="请输入下单人"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="下单日期" prop="orderDate">
              <el-date-picker clearable
                              v-model="form.orderDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择下单日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="出货日期" prop="deliveryDate">
              <el-date-picker clearable
                              v-model="form.deliveryDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择出货日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="生产单号" prop="productionOrderNo">
              <el-input v-model="form.productionOrderNo" placeholder="请输入生产单号"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注">
              <editor v-model="form.remark" :min-height="192"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="拓展元数据" prop="metadata">
              <el-input v-model="form.metadata" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-tabs type="card">
          <el-tab-pane label="定制核价单明细">
            <!-- 删除添加和删除按钮区域 -->

            <!-- 产品卡片式展示 -->
            <el-row :gutter="10" class="mb8">
              <el-col :span="8" v-for="(quotationItem, index) in customQuotationItemList" :key="index">
                <el-card class="box-card quotation-product-card" shadow="hover">
                  <div slot="header" class="clearfix">
                    <el-row :gutter="20">
                      <el-col :span="16">
                        <el-form-item label-width="120">
                          <div style="font-size: 18px;font-weight: bold;color: #30B08F">
                            产品: {{ quotationItem.productName }}
                          </div>
                        </el-form-item>
                      </el-col>
                      <el-col :span="8">
                        <el-form-item label-width="120">
                          <div style="display: flex;align-items: center;justify-content: center">
                            <span
                              style="font-size: 14px;font-weight: bold;color: #004d8c;display: flex;align-items: center;justify-content: center;width: 50px;margin-right: 5px">
                              规格:
                            </span>
                            <span style="color: #606266; font-size: 14px;">{{ quotationItem.name }}</span>
                          </div>
                        </el-form-item>
                      </el-col>
                    </el-row>
                  </div>

                  <el-row :gutter="20">
                    <el-col :span="12">
                      <el-form-item label="数量">
                        <el-input-number v-model="quotationItem.quantity" :min="1" disabled/>
                      </el-form-item>
                    </el-col>
                    <el-col :span="12">
                      <el-form-item label="总价" class="total-amount-form-item">
                        <el-input v-model="quotationItem.totalPrice" placeholder="请输入总价" type="number">
                          <template slot="append">元</template>
                        </el-input>
                      </el-form-item>
                    </el-col>
                  </el-row>

                  <el-row>
                    <el-col :span="24">
                      <el-divider>规格参数（只读）</el-divider>
                    </el-col>
                    <el-form label-width="120">
                      <template v-if="getSettleParams(quotationItem)">
                        <el-col :span="8" v-for="(value, key) in getSettleParams(quotationItem)" :key="key"
                                class="spec-param-item">
                          <el-form-item :label="`${key}`">
                            <el-input v-model="getSettleParams(quotationItem)[key]" disabled>
                              <template slot="append">{{ getParamUnit(quotationItem, key) }}</template>
                            </el-input>
                          </el-form-item>
                        </el-col>
                      </template>
                      <el-col :span="24"
                              v-if="!getSettleParams(quotationItem) || Object.keys(getSettleParams(quotationItem)).length === 0">
                        <div style="text-align: center; color: #909399; padding: 20px;">
                          暂无规格参数
                        </div>
                      </el-col>
                    </el-form>
                  </el-row>
                </el-card>
              </el-col>
            </el-row>

            <!-- 当没有产品时显示提示 -->
            <el-row v-if="customQuotationItemList.length === 0">
              <el-col :span="24">
                <div style="text-align: center; padding: 50px; color: #909399;">
                  <i class="el-icon-box" style="font-size: 48px; display: block; margin-bottom: 16px;"></i>
                  <p>暂无产品数据</p>
                  <p style="font-size: 12px;">产品数据将在创建核价单时从订单中自动复制</p>
                </div>
              </el-col>
            </el-row>
          </el-tab-pane>
        </el-tabs>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  listCustom_quotation,
  getCustom_quotation,
  delCustom_quotation,
  addCustom_quotation,
  updateCustom_quotation
} from "@/api/order/custom_quotation";

export default {
  name: "Custom_quotation",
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
      // 子表选中数据
      checkedCustomQuotationItem: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 定制核价单明细表格数据
      custom_quotationList: [],
      // 定制核价单明细表格数据
      customQuotationItemList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 更新时间时间范围
      dateRangeCreateTime: [],
      // 更新时间时间范围
      dateRangeUpdateTime: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        code: null,
        orderId: null,
        team: null,
        orderUser: null,
        orderDate: null,
        deliveryDate: null,
        productionOrderNo: null,
        shelfType: null,
        status: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        delFlag: [
          {required: true, message: "删除标记不能为空", trigger: "blur"}
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询定制核价单明细列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.dateRangeCreateTime && '' != this.dateRangeCreateTime) {
        this.queryParams.params["beginCreateTime"] = this.dateRangeCreateTime[0];
        this.queryParams.params["endCreateTime"] = this.dateRangeCreateTime[1];
      }
      if (null != this.dateRangeUpdateTime && '' != this.dateRangeUpdateTime) {
        this.queryParams.params["beginUpdateTime"] = this.dateRangeUpdateTime[0];
        this.queryParams.params["endUpdateTime"] = this.dateRangeUpdateTime[1];
      }
      listCustom_quotation(this.queryParams).then(response => {
        this.custom_quotationList = response.rows;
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
        orderId: null,
        team: null,
        orderUser: null,
        orderDate: null,
        deliveryDate: null,
        productionOrderNo: null,
        shelfType: null,
        status: null,
        remark: null,
        metadata: null,
        tenantId: null,
        version: null,
        delFlag: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      };
      this.customQuotationItemList = [];
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.dateRangeCreateTime = [];
      this.dateRangeUpdateTime = [];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.selection = selection;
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
      this.title = "添加定制核价单明细";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getCustom_quotation(id).then(response => {
        this.form = response.data;

        // 处理产品明细数据
        if (response.data.customQuotationItemList) {
          this.customQuotationItemList = response.data.customQuotationItemList.map(item => {
            // 确保规格参数数据能被正确解析（从productParams字段）
            if (typeof item.productParams === 'string' && item.productParams) {
              try {
                // 解析productParams为规格参数对象
                const settleObj = JSON.parse(item.productParams);
                item.settleObj = settleObj;
              } catch (e) {
                console.warn('解析产品参数失败:', e);
                item.settleObj = {};
              }
            } else if (typeof item.settle === 'string' && item.settle) {
              try {
                // 兼容旧数据，从settle字段解析
                const settleObj = JSON.parse(item.settle);
                item.settleObj = settleObj;
              } catch (e) {
                console.warn('解析 settle 数据失败:', e);
                item.settleObj = {};
              }
            } else if (typeof item.settle === 'object') {
              item.settleObj = item.settle;
            } else {
              item.settleObj = {};
            }

            // 确保总价字段存在并转换为数字类型
            if (item.totalPrice !== null && item.totalPrice !== undefined) {
              item.totalPrice = parseFloat(item.totalPrice) || 0;
            } else {
              item.totalPrice = 0;
            }

            // 确保数量字段正确
            if (!item.quantity && item.count) {
              item.quantity = parseInt(item.count) || 1;
            }

            return item;
          });
        } else {
          this.customQuotationItemList = [];
        }

        this.open = true;
        this.title = "修改定制核价单明细";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          // 处理产品明细数据，确保格式正确
          const processedItemList = this.customQuotationItemList.map(item => {
            const processedItem = {...item};

            // 确保 settle 是字符串格式存储
            if (processedItem.settleObj && typeof processedItem.settleObj === 'object') {
              processedItem.settle = JSON.stringify(processedItem.settleObj);
            }

            // 确保总价是数字类型
            if (processedItem.totalPrice !== null && processedItem.totalPrice !== undefined) {
              processedItem.totalPrice = parseFloat(processedItem.totalPrice) || 0;
            } else {
              processedItem.totalPrice = 0;
            }

            // 清理不必要的临时字段
            delete processedItem.settleObj;

            return processedItem;
          });

          this.form.customQuotationItemList = processedItemList;

          if (this.form.id != null) {
            updateCustom_quotation(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addCustom_quotation(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除定制核价单明细编号为"' + ids + '"的数据项？').then(function () {
        return delCustom_quotation(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('order/custom_quotation/export', {
        ...this.queryParams
      }, `custom_quotation_${new Date().getTime()}.xlsx`)
    },
    /** 获取规格参数 */
    getSettleParams(item) {
      // 优先使用 settleObj（已处理的对象）
      if (item && item.settleObj && typeof item.settleObj === 'object') {
        return item.settleObj;
      }

      // 尝试从productParams字段解析
      if (item && item.productParams) {
        try {
          if (typeof item.productParams === 'string') {
            return JSON.parse(item.productParams);
          } else if (typeof item.productParams === 'object') {
            return item.productParams;
          }
        } catch (e) {
          console.error("解析产品参数失败:", e);
        }
      }

      // 兼容旧数据，从settle字段解析
      if (item && item.settle) {
        try {
          if (typeof item.settle === 'string') {
            return JSON.parse(item.settle);
          } else if (typeof item.settle === 'object') {
            return item.settle;
          }
        } catch (e) {
          console.error("解析规格参数失败:", e);
        }
      }

      return {};
    },
    /** 获取参数单位 */
    getParamUnit(item, key) {
      const settleParams = this.getSettleParams(item);
      if (settleParams && settleParams[key] && settleParams[key].unit) {
        return settleParams[key].unit;
      }
      return '';
    }
  }
};
</script>

<style scoped>
/* 定制核价单产品卡片样式 */
.quotation-product-card {
  margin-bottom: 20px;
  border: 1px solid #EBEEF5;
  transition: all 0.3s ease;
}

.quotation-product-card:hover {
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  border-color: #409EFF;
}

.quotation-product-card .el-card__header {
  background-color: #f8f9fa;
  border-bottom: 1px solid #EBEEF5;
  padding: 15px 20px;
}

.quotation-product-card .el-card__body {
  padding: 20px;
}

/* 规格参数项样式 */
.spec-param-item {
  padding: 0 10px;
  margin-bottom: 15px;
}

.spec-param-item .el-form-item__label {
  font-weight: 500;
  color: #606266;
}

.spec-param-item .el-input.is-disabled .el-input__inner {
  background-color: #f5f7fa;
  border-color: #e4e7ed;
  color: #606266;
  cursor: not-allowed;
}

/* 分割线样式 */
.el-divider {
  margin: 15px 0;
}

.el-divider__text {
  color: #909399;
  font-size: 13px;
}

/* 总价输入框突出显示 */
.total-amount-form-item .el-input__inner {
  border-color: #409EFF !important;
  background-color: #f0f9ff !important;
}

.total-amount-form-item .el-input__inner:focus {
  border-color: #409EFF !important;
  box-shadow: 0 0 0 2px rgba(64, 158, 255, 0.2) !important;
}

.total-amount-form-item .el-form-item__label {
  color: #409EFF !important;
  font-weight: bold !important;
}

/* 空状态样式 */
.empty-state {
  text-align: center;
  padding: 60px 20px;
  color: #909399;
}

.empty-state i {
  font-size: 64px;
  color: #C0C4CC;
  margin-bottom: 20px;
  display: block;
}

.empty-state p {
  margin: 8px 0;
  font-size: 14px;
}

.empty-state p:last-child {
  font-size: 12px;
  color: #C0C4CC;
}

/* 表单项优化 */
.el-form-item {
  margin-bottom: 15px;
}

.el-input-number.is-disabled .el-input__inner {
  background-color: #f5f7fa;
  border-color: #e4e7ed;
  color: #606266;
  cursor: not-allowed;
}

/* 删除按钮样式 */
.el-button--danger.is-circle {
  background-color: #F56C6C;
  border-color: #F56C6C;
}

.el-button--danger.is-circle:hover {
  background-color: #F78989;
  border-color: #F78989;
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .spec-param-item {
    padding: 0 5px;
  }
}

@media (max-width: 768px) {
  .quotation-product-card {
    margin-bottom: 15px;
  }

  .quotation-product-card .el-card__body {
    padding: 15px;
  }

  .spec-param-item {
    padding: 0;
  }
}
</style>
