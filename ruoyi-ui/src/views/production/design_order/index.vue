<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="120px">
      <el-form-item label="设计单号" prop="code">
        <el-input
          v-model="queryParams.code"
          placeholder="请输入设计单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="核价单编号" prop="quotationId">
        <el-input
          v-model="queryParams.quotationId"
          placeholder="请输入核价单编号"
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
      <el-form-item label="业务员" prop="businessUser">
        <el-input
          v-model="queryParams.businessUser"
          placeholder="请输入业务员"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="出货方式" prop="deliveryMethod">
        <el-input
          v-model="queryParams.deliveryMethod"
          placeholder="请输入出货方式"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="接单人" prop="receiver">
        <el-input
          v-model="queryParams.receiver"
          placeholder="请输入接单人"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="设计日期" prop="designDate">
        <el-date-picker clearable
                        v-model="queryParams.designDate"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择设计日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
          <el-option
            v-for="dict in dict.type.cy_design_order_status"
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
          v-hasPermi="['production:design_order:add']"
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
          v-hasPermi="['production:design_order:edit']"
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
          v-hasPermi="['production:design_order:remove']"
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
          v-hasPermi="['production:design_order:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="design_orderList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="编号" align="center" prop="id"/>
      <el-table-column label="设计单号" align="center" prop="code"/>
      <el-table-column label="定制核价单编号" align="center" prop="quotationId"/>
      <el-table-column label="订单编号" align="center" prop="orderId"/>
      <el-table-column label="业务员" align="center" prop="businessUser"/>
      <el-table-column label="出货方式" align="center" prop="deliveryMethod"/>
      <el-table-column label="接单人" align="center" prop="receiver"/>
      <el-table-column label="设计日期" align="center" prop="designDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.designDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="状态" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.cy_design_order_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['production:design_order:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['production:design_order:remove']"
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

    <!-- 添加或修改设计单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="85vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="24" style="display: flex;justify-content: center">
            <el-tag type="success" size="large" effect="dark">
              <i class="el-icon-s-promotion"></i> {{ title }}
            </el-tag>
          </el-col>
          <el-col :span="24">
            <el-divider>基础信息</el-divider>
          </el-col>
          <el-col :span="6">
            <el-form-item label="设计单号" prop="code">
              <el-input v-model="form.code" placeholder="请输入设计单号" :disabled="form.id != null"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="核价单编号" prop="quotationId">
              <el-input v-model="form.quotationId" placeholder="请输入核价单编号" :disabled="true"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="订单编号" prop="orderId">
              <el-input v-model="form.orderId" placeholder="请输入订单编号" :disabled="true"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="业务员" prop="businessUser">
              <el-input v-model="form.businessUser" placeholder="请输入业务员" :disabled="true"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="出货方式" prop="deliveryMethod">
              <el-input v-model="form.deliveryMethod" placeholder="请输入出货方式"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="接单人" prop="receiver">
              <el-input v-model="form.receiver" placeholder="请输入接单人"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="设计日期" prop="designDate">
              <el-date-picker clearable
                              v-model="form.designDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择设计日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="状态" prop="status">
              <el-select v-model="form.status" placeholder="请选择状态">
                <el-option
                  v-for="dict in dict.type.cy_design_order_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注">
              <editor v-model="form.remark" :min-height="120"/>
            </el-form-item>
          </el-col>
        </el-row>

        <el-divider content-position="center">
          <i class="el-icon-s-promotion"></i> 设计单明细
        </el-divider>

        <!-- 产品明细展示区域 -->
        <div v-if="cyDesignOrderItemList.length === 0" class="empty-state">
          <i class="el-icon-box"></i>
          <p>暂无产品明细</p>
          <p>产品明细信息将从定制核价单自动复制</p>
        </div>

        <!-- 产品卡片式展示 -->
        <el-row :gutter="15" class="mb8" v-if="cyDesignOrderItemList.length > 0">
          <el-col :span="8" v-for="(designItem, index) in cyDesignOrderItemList" :key="index">
            <el-card class="box-card design-product-card" shadow="hover">
              <div slot="header" class="clearfix">
                <el-row :gutter="20">
                  <el-col :span="16">
                    <el-form-item label-width="0">
                      <div class="product-header">
                        <i class="el-icon-goods"></i>
                        <span class="product-name">{{ designItem.productName }}</span>
                      </div>
                    </el-form-item>
                  </el-col>
                  <el-col :span="8">
                    <el-form-item label-width="0">
                      <div class="spec-info">
                        <span class="spec-label">规格:</span>
                        <span class="spec-value">{{ designItem.name }}</span>
                      </div>
                    </el-form-item>
                  </el-col>
                </el-row>
              </div>

              <el-row :gutter="20">
                <el-col :span="12">
                  <el-form-item label="数量">
                    <el-input-number v-model="designItem.quantity" :min="1" disabled/>
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="总价" class="total-amount-form-item">
                    <el-input v-model="designItem.totalPrice" placeholder="总价" type="number" disabled>
                      <template slot="append">元</template>
                    </el-input>
                  </el-form-item>
                </el-col>
              </el-row>

              <el-row :gutter="20">
                <el-col :span="12">
                  <el-form-item label="产品类型">
                    <el-input v-model="designItem.productType" disabled/>
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="状态">
                    <el-select v-model="designItem.status" placeholder="请选择状态">
                      <el-option
                        v-for="dict in dict.type.cy_design_order_status"
                        :key="dict.value"
                        :label="dict.label"
                        :value="dict.value"
                      />
                    </el-select>
                  </el-form-item>
                </el-col>
              </el-row>

              <el-row>
                <el-col :span="24">
                  <el-form-item label="生产工序配置" class="production-process-form-item">
                    <el-select
                      v-model="designItem.productionProcessArray"
                      multiple
                      placeholder="请选择生产工序"
                      style="width: 100%"
                      @change="updateProductionProcess(designItem)"
                    >
                      <el-option
                        v-for="dict in dict.type.cy_production_process"
                        :key="dict.value"
                        :label="dict.label"
                        :value="dict.value"
                      />
                    </el-select>
                  </el-form-item>
                </el-col>
              </el-row>

              <el-row>
                <el-col :span="24">
                  <el-divider>规格参数</el-divider>
                </el-col>
                <el-form label-width="100px">
                  <el-col :span="12" v-for="(value, key) in getSettleParams(designItem)" :key="key"
                          class="spec-param-item">
                    <el-form-item :label="`${key}`">
                      <el-input v-model="getSettleParams(designItem)[key]" disabled>
                        <template slot="append">{{ getParamUnit(designItem, key) }}</template>
                      </el-input>
                    </el-form-item>
                  </el-col>
                </el-form>
              </el-row>
            </el-card>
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
import {
  listDesign_order,
  getDesign_order,
  delDesign_order,
  addDesign_order,
  updateDesign_order
} from "@/api/production/design_order";

export default {
  name: "Design_order",
  dicts: ['cy_design_order_status', 'cy_production_process'],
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
      checkedCyDesignOrderItem: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 设计单表格数据
      design_orderList: [],
      // 设计单明细表格数据
      cyDesignOrderItemList: [],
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
        quotationId: null,
        orderId: null,
        businessUser: null,
        deliveryMethod: null,
        receiver: null,
        designDate: null,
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
    /** 查询设计单列表 */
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
      listDesign_order(this.queryParams).then(response => {
        this.design_orderList = response.rows;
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
        quotationId: null,
        orderId: null,
        businessUser: null,
        deliveryMethod: null,
        receiver: null,
        designDate: null,
        status: null,
        remark: null,
        tenantId: null,
        version: null,
        delFlag: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      };
      this.cyDesignOrderItemList = [];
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
      this.title = "添加设计单";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getDesign_order(id).then(response => {
        this.form = response.data;

        // 处理设计单明细数据
        if (response.data.cyDesignOrderItemList) {
          this.cyDesignOrderItemList = response.data.cyDesignOrderItemList.map(item => {
            // 处理生产工序配置
            if (item.productionProcess && typeof item.productionProcess === 'string') {
              try {
                item.productionProcessArray = item.productionProcess.split(',');
              } catch (e) {
                item.productionProcessArray = [];
              }
            } else {
              item.productionProcessArray = [];
            }

            // 确保规格参数数据能被正确解析
            if (typeof item.productParams === 'string' && item.productParams) {
              try {
                const settleObj = JSON.parse(item.productParams);
                item.settleObj = settleObj;
              } catch (e) {
                console.warn('解析产品参数失败:', e);
                item.settleObj = {};
              }
            } else if (typeof item.settle === 'string' && item.settle) {
              try {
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

            return item;
          });
        }

        this.open = true;
        this.title = "修改设计单";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          // 处理设计单明细数据，确保格式正确
          const processedItemList = this.cyDesignOrderItemList.map(item => {
            const processedItem = {...item};

            // 处理生产工序配置
            if (processedItem.productionProcessArray && Array.isArray(processedItem.productionProcessArray)) {
              processedItem.productionProcess = processedItem.productionProcessArray.join(',');
            }

            // 清理不必要的临时字段
            delete processedItem.settleObj;
            delete processedItem.productionProcessArray;

            return processedItem;
          });

          this.form.cyDesignOrderItemList = processedItemList;
          if (this.form.id != null) {
            updateDesign_order(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addDesign_order(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除设计单编号为"' + ids + '"的数据项？').then(function () {
        return delDesign_order(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('production/design_order/export', {
        ...this.queryParams
      }, `design_order_${new Date().getTime()}.xlsx`)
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
    },
    /** 更新生产工序配置 */
    updateProductionProcess(item) {
      if (item.productionProcessArray && Array.isArray(item.productionProcessArray)) {
        item.productionProcess = item.productionProcessArray.join(',');
      } else {
        item.productionProcess = '';
      }
    }
  }
};
</script>

<style scoped>
/* 设计单产品卡片样式 */
.design-product-card {
  margin-bottom: 20px;
  border: 1px solid #EBEEF5;
  transition: all 0.3s ease;
}

.design-product-card:hover {
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  border-color: #67C23A;
}

.design-product-card .el-card__header {
  background-color: #f0f9ff;
  border-bottom: 1px solid #EBEEF5;
  padding: 15px 20px;
}

.design-product-card .el-card__body {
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

/* 生产工序配置突出显示 */
.production-process-form-item .el-form-item__label {
  color: #67C23A !important;
  font-weight: bold !important;
}

.production-process-form-item .el-select .el-input__inner {
  border-color: #67C23A !important;
  background-color: #f0f9ff !important;
}

/* 总价输入框突出显示 */
.total-amount-form-item .el-input__inner {
  border-color: #409EFF !important;
  background-color: #f0f9ff !important;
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

/* 产品头部样式 */
.product-header {
  display: flex;
  align-items: center;
  margin-bottom: 10px;
}

.product-header .el-icon-goods {
  font-size: 20px;
  color: #67C23A;
  margin-right: 8px;
}

.product-name {
  font-size: 16px;
  font-weight: bold;
  color: #303133;
}

.spec-info {
  display: flex;
  align-items: center;
}

.spec-label {
  font-size: 14px;
  color: #606266;
  font-weight: 500;
  margin-right: 8px;
}

.spec-value {
  font-size: 14px;
  color: #303133;
  font-weight: bold;
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .spec-param-item {
    padding: 0 5px;
  }
}

@media (max-width: 768px) {
  .design-product-card {
    margin-bottom: 15px;
  }

  .design-product-card .el-card__body {
    padding: 15px;
  }

  .spec-param-item {
    padding: 0;
  }
}
</style>
