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
      <el-form-item label="订单编码" prop="orderCode">
        <el-input
          v-model="queryParams.orderCode"
          placeholder="请输入订单编码"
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
      <el-form-item label="下单日期">
        <el-date-picker
          v-model="dateRangeOrderDate"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="出货日期">
        <el-date-picker
          v-model="dateRangeDeliveryDate"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
          <el-option label="制单中" value="制单中"/>
          <el-option label="已核价" value="已核价"/>
          <el-option label="已完成" value="已完成"/>
          <el-option label="已取消" value="已取消"/>
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <!-- 添加数据统计卡片 -->
    <el-row :gutter="20" style="margin-bottom: 20px;">
      <el-col :span="6">
        <el-card shadow="hover" class="data-card">
          <div class="data-card-item">
            <div class="data-card-icon blue">
              <i class="el-icon-s-order"></i>
            </div>
            <div class="data-card-info">
              <div class="data-card-title">核价单总数</div>
              <div class="data-card-value">{{ statisticsData.totalCount }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="data-card">
          <div class="data-card-item">
            <div class="data-card-icon green">
              <i class="el-icon-money"></i>
            </div>
            <div class="data-card-info">
              <div class="data-card-title">制单中</div>
              <div class="data-card-value">{{ statisticsData.draftCount }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="data-card">
          <div class="data-card-item">
            <div class="data-card-icon orange">
              <i class="el-icon-s-cooperation"></i>
            </div>
            <div class="data-card-info">
              <div class="data-card-title">已核价</div>
              <div class="data-card-value">{{ statisticsData.quotedCount }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="data-card">
          <div class="data-card-item">
            <div class="data-card-icon purple">
              <i class="el-icon-check"></i>
            </div>
            <div class="data-card-info">
              <div class="data-card-title">本月核价单</div>
              <div class="data-card-value">{{ statisticsData.monthlyCount }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="10" class="mb8">
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <!-- 添加视图切换按钮 -->
    <el-radio-group v-model="viewMode" size="small" style="margin-bottom: 15px;">
      <el-radio-button label="table">表格视图</el-radio-button>
      <el-radio-button label="card">卡片视图</el-radio-button>
    </el-radio-group>

    <!-- 表格视图 -->
    <el-table
      v-if="viewMode === 'table'"
      v-loading="loading"
      :data="custom_quotationList"
      @selection-change="handleSelectionChange"
      @row-click="onRowClick"
      border
      style="width: 100%">
      <el-table-column type="selection" width="50" align="center"/>
      <el-table-column label="核价单号" align="center" prop="code" width="260">
        <template slot-scope="scope">
          <span class="quotation-code">{{ scope.row.code }}</span>
        </template>
      </el-table-column>
      <el-table-column label="订单信息" align="center" width="260">
        <template slot-scope="scope">
          <div class="info-item">
            <span class="label"><i class="el-icon-s-order"></i> 订单编码:</span>
            <span class="value">{{ scope.row.orderCode }}</span>
          </div>
          <div class="info-item">
            <span class="label"><i class="el-icon-user"></i> 下单人:</span>
            <span class="value">{{ scope.row.orderUser }}</span>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="日期信息" align="center" width="180">
        <template slot-scope="scope">
          <div class="info-item">
            <span class="label"><i class="el-icon-date"></i> 下单日期:</span>
            <span class="value date-value">{{ parseTime(scope.row.orderDate, '{y}-{m}-{d}') }}</span>
          </div>
          <div class="info-item">
            <span class="label"><i class="el-icon-truck"></i> 出货日期:</span>
            <span class="value date-value">{{ parseTime(scope.row.deliveryDate, '{y}-{m}-{d}') }}</span>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="团队" align="center" prop="team" width="300"/>
      <el-table-column label="货架类型" align="center" prop="shelfType" width="110"/>
      <el-table-column label="生产单号" align="center" prop="productionOrderNo"/>
      <el-table-column label="状态" align="center" prop="status" width="90">
        <template slot-scope="scope">
          <el-tag :type="getStatusType(scope.row.status)" effect="dark">
            {{ scope.row.status }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" width="340">
        <template slot-scope="scope">
          <div class="table-operation-buttons">
            <el-button
              size="mini"
              type="primary"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              round
            >修改
            </el-button>
            <el-button
              v-if="scope.row.status === '制单中'"
              size="mini"
              type="success"
              icon="el-icon-s-promotion"
              @click="handleCreateDesignOrder(scope.row)"
              round
            >下发设计
            </el-button>
            <el-button
              size="mini"
              type="danger"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              round
            >删除
            </el-button>
          </div>
        </template>
      </el-table-column>
    </el-table>

    <!-- 卡片视图 -->
    <div v-if="viewMode === 'card'">
      <el-row :gutter="20">
        <el-col :span="8" v-for="(item, index) in custom_quotationList" :key="index" style="margin-bottom: 20px;">
          <el-card shadow="hover" class="quotation-card" @click.native="onRowClick(item)">
            <div slot="header" class="clearfix">
              <span class="quotation-card-code">{{ item.code }}</span>
              <el-tag :type="getStatusType(item.status)" effect="dark" class="quotation-card-status">{{
                  item.status
                }}
              </el-tag>
            </div>
            <div class="quotation-card-body">
              <!-- 卡片内容区域 - 网格布局 -->
              <div class="quotation-card-grid">
                <!-- 左侧列 - 订单信息 -->
                <div class="grid-column">
                  <div class="quotation-card-section">
                    <div class="section-title">
                      <i class="el-icon-s-order"></i> 订单信息
                    </div>
                    <div class="info-item">
                      <span class="label">订单编码:</span>
                      <span class="value">{{ item.orderCode }}</span>
                    </div>
                    <div class="info-item">
                      <span class="label">下单人:</span>
                      <span class="value">{{ item.orderUser }}</span>
                    </div>
                    <div class="info-item">
                      <span class="label">团队:</span>
                      <span class="value">{{ item.team || '未设置' }}</span>
                    </div>
                  </div>
                </div>

                <!-- 中间列 - 日期信息 -->
                <div class="grid-column">
                  <div class="quotation-card-section">
                    <div class="section-title">
                      <i class="el-icon-date"></i> 日期信息
                    </div>
                    <div class="info-item">
                      <span class="label">下单日期:</span>
                      <span class="value">{{ parseTime(item.orderDate, '{y}-{m}-{d}') }}</span>
                    </div>
                    <div class="info-item">
                      <span class="label">出货日期:</span>
                      <span class="value">{{ parseTime(item.deliveryDate, '{y}-{m}-{d}') }}</span>
                    </div>
                    <div class="info-item">
                      <span class="label">创建时间:</span>
                      <span class="value">{{ parseTime(item.createTime, '{y}-{m}-{d}') }}</span>
                    </div>
                  </div>
                </div>

                <!-- 右侧列 - 产品信息 -->
                <div class="grid-column">
                  <div class="quotation-card-section">
                    <div class="section-title">
                      <i class="el-icon-goods"></i> 产品信息
                    </div>
                    <div class="info-item">
                      <span class="label">货架类型:</span>
                      <span class="value">{{ item.shelfType || '未设置' }}</span>
                    </div>
                    <div class="info-item">
                      <span class="label">生产单号:</span>
                      <span class="value">{{ item.productionOrderNo || '未设置' }}</span>
                    </div>
                    <div class="info-item">
                      <span class="label">备注:</span>
                      <span class="value">{{ item.remark ? '有' : '无' }}</span>
                    </div>
                  </div>
                </div>
              </div>
            </div>
            <div class="quotation-card-footer">
              <div class="card-operation-buttons">
                <el-button size="mini" type="primary" icon="el-icon-edit" @click.stop="handleUpdate(item)" round>修改
                </el-button>
                <el-button
                  v-if="item.status === '制单中'"
                  size="mini"
                  type="success"
                  icon="el-icon-s-promotion"
                  @click.stop="handleCreateDesignOrder(item)"
                  round
                >下发设计
                </el-button>
                <el-button size="mini" type="danger" icon="el-icon-delete" @click.stop="handleDelete(item)" round>删除
                </el-button>
              </div>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </div>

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
    <el-dialog :title="title" :visible.sync="open" width="85vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="24" style="display: flex;justify-content: center">
            <el-tag type="primary" size="large" effect="dark">
              <i class="el-icon-money"></i> {{ title }}
            </el-tag>
          </el-col>
          <el-col :span="24">
            <el-divider>基础信息</el-divider>
          </el-col>
          <el-col :span="6">
            <el-form-item label="核价单号" prop="code">
              <el-input v-model="form.code" placeholder="请输入核价单号" :disabled="form.id != null"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="订单编码" prop="orderCode">
              <el-input v-model="form.orderCode" placeholder="请输入订单编码" :disabled="form.id != null"/>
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
            <el-form-item label="货架类型" prop="shelfType">
              <el-input v-model="form.shelfType" placeholder="请输入货架类型"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="生产单号" prop="productionOrderNo">
              <el-input v-model="form.productionOrderNo" placeholder="请输入生产单号"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注">
              <editor v-model="form.remark" :min-height="120"/>
            </el-form-item>
          </el-col>
        </el-row>

        <el-divider content-position="center">
          <i class="el-icon-goods"></i> 定制核价单明细
        </el-divider>

        <!-- 产品明细展示区域 -->
        <div v-if="customQuotationItemList.length === 0" class="empty-state">
          <i class="el-icon-box"></i>
          <p>暂无产品明细</p>
          <p>请通过订单创建核价单或手动添加产品</p>
        </div>

        <!-- 产品卡片式展示 -->
        <el-row :gutter="15" class="mb8" v-if="customQuotationItemList.length > 0">
          <el-col :span="8" v-for="(quotationItem, index) in customQuotationItemList" :key="index">
            <el-card class="box-card quotation-product-card" shadow="hover">
              <div slot="header" class="clearfix">
                <el-row :gutter="20">
                  <el-col :span="16">
                    <el-form-item label-width="0">
                      <div class="product-header">
                        <i class="el-icon-goods"></i>
                        <span class="product-name">{{ quotationItem.productName }}</span>
                      </div>
                    </el-form-item>
                  </el-col>
                  <el-col :span="8">
                    <el-form-item label-width="0">
                      <div class="spec-info">
                        <span class="spec-label">规格:</span>
                        <span class="spec-value">{{ quotationItem.name }}</span>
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
                  <el-divider>规格参数</el-divider>
                </el-col>
                <el-form label-width="100px">
                  <el-col :span="12" v-for="(value, key) in getSettleParams(quotationItem)" :key="key"
                          class="spec-param-item">
                    <el-form-item :label="`${key}`">
                      <el-input v-model="getSettleParams(quotationItem)[key]" disabled>
                        <template slot="append">{{ getParamUnit(quotationItem, key) }}</template>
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
  listCustom_quotation,
  getCustom_quotation,
  delCustom_quotation,
  addCustom_quotation,
  updateCustom_quotation
} from "@/api/order/custom_quotation";
import {createDesignOrderFromQuotation} from "@/api/production/design_order";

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
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 子表选中数据
      checkedCustom_quotationItem: [],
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
      },
      // 视图模式
      viewMode: 'table',
      // 日期范围
      dateRangeOrderDate: [],
      dateRangeDeliveryDate: [],
      // 统计数据
      statisticsData: {
        totalCount: 0,
        draftCount: 0,
        quotedCount: 0,
        monthlyCount: 0,
      },
    };
  },
  created() {
    this.getList();
    this.getStatistics();
  },
  methods: {
    /** 查询定制核价单明细列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.dateRangeOrderDate && this.dateRangeOrderDate.length === 2) {
        this.queryParams.params["beginOrderDate"] = this.dateRangeOrderDate[0];
        this.queryParams.params["endOrderDate"] = this.dateRangeOrderDate[1];
      }
      if (null != this.dateRangeDeliveryDate && this.dateRangeDeliveryDate.length === 2) {
        this.queryParams.params["beginDeliveryDate"] = this.dateRangeDeliveryDate[0];
        this.queryParams.params["endDeliveryDate"] = this.dateRangeDeliveryDate[1];
      }
      listCustom_quotation(this.queryParams).then(response => {
        this.custom_quotationList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    /** 查询统计数据 */
    getStatistics() {
      // 查询制单中数量
      const draftParams = {...this.queryParams, status: '制单中'};
      listCustom_quotation(draftParams).then(response => {
        this.statisticsData.draftCount = response.total;
      });

      // 查询已核价数量
      const quotedParams = {...this.queryParams, status: '已核价'};
      listCustom_quotation(quotedParams).then(response => {
        this.statisticsData.quotedCount = response.total;
      });

      // 查询总数量
      const totalParams = {...this.queryParams};
      delete totalParams.status;
      listCustom_quotation(totalParams).then(response => {
        this.statisticsData.totalCount = response.total;
      });

      // 查询本月数量（简化实现）
      const now = new Date();
      const firstDay = new Date(now.getFullYear(), now.getMonth(), 1);
      const lastDay = new Date(now.getFullYear(), now.getMonth() + 1, 0);
      const monthlyParams = {
        ...this.queryParams,
        params: {
          beginOrderDate: this.formatDate(firstDay),
          endOrderDate: this.formatDate(lastDay)
        }
      };
      listCustom_quotation(monthlyParams).then(response => {
        this.statisticsData.monthlyCount = response.total;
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
      this.getStatistics();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.dateRangeOrderDate = [];
      this.dateRangeDeliveryDate = [];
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
      this.title = "添加定制核价单";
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

            // 确保数量字段存在
            if (!item.quantity && item.count) {
              item.quantity = parseInt(item.count) || 1;
            }

            return item;
          });
        }

        this.open = true;
        this.title = "修改定制核价单";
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
              this.getStatistics();
            });
          } else {
            addCustom_quotation(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
              this.getStatistics();
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除定制核价单编号为"' + ids + '"的数据项？').then(function () {
        return delCustom_quotation(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
        this.getStatistics();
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
    },
    /** 获取状态类型 */
    getStatusType(status) {
      switch (status) {
        case '制单中':
          return 'info';
        case '已核价':
          return 'success';
        case '已完成':
          return 'success';
        case '已取消':
          return 'danger';
        default:
          return '';
      }
    },
    /** 查看详情 */
    handleViewDetail(row) {
      this.reset();
      const id = row.id || this.ids;
      getCustom_quotation(id).then(response => {
        this.form = response.data;
        this.customQuotationItemList = response.data.customQuotationItemList.map(item => {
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
          if (item.totalPrice !== null && item.totalPrice !== undefined) {
            item.totalPrice = parseFloat(item.totalPrice) || 0;
          } else {
            item.totalPrice = 0;
          }
          if (!item.quantity && item.count) {
            item.quantity = parseInt(item.count) || 1;
          }
          return item;
        });
        this.open = true;
        this.title = "查看定制核价单详情";
      });
    },
    /** 格式化日期 */
    formatDate(date) {
      if (!date) return '';
      const year = date.getFullYear();
      const month = String(date.getMonth() + 1).padStart(2, '0');
      const day = String(date.getDate()).padStart(2, '0');
      return `${year}-${month}-${day}`;
    },
    /** 下发设计订单 */
    handleCreateDesignOrder(row) {
      this.$modal.confirm('是否确认将此定制核价单下发设计？').then(function () {
        return createDesignOrderFromQuotation(row.id);
      }).then(response => {
        this.$modal.msgSuccess("设计单创建成功");
        this.getList();
        this.getStatistics();
      }).catch(() => {
      });
    }
  }
};
</script>

<style scoped>
/* 核价单号样式 */
.quotation-code {
  font-weight: bold;
  color: #30B08F;
}

/* 日期值样式 */
.date-value {
  color: #606266;
}

/* 表格信息项样式 */
.info-item {
  margin-bottom: 4px;
  display: flex;
  font-size: 12px;
  line-height: 1.5;
}

.info-item .label {
  width: 80px;
  color: #909399;
  flex-shrink: 0;
  text-align: left;
  margin-right: 5px;
  font-size: 12px;
}

.info-item .value {
  flex: 1;
  color: #606266;
  word-break: break-all;
  font-size: 12px;
}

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

  .quotation-card-grid {
    grid-template-columns: 1fr 1fr;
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

  .quotation-card-grid {
    grid-template-columns: 1fr;
  }

  .data-card {
    margin-bottom: 15px;
  }
}

/* 数据统计卡片样式 */
.data-card {
  height: 100px;
  display: flex;
  align-items: center;
  justify-content: space-around;
  background-color: #f8f9fa;
  border-radius: 8px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.05);
  transition: all 0.3s ease;
}

.data-card:hover {
  box-shadow: 0 4px 16px 0 rgba(0, 0, 0, 0.1);
  transform: translateY(-3px);
}

.data-card-item {
  display: flex;
  align-items: center;
}

.data-card-icon {
  width: 50px;
  height: 50px;
  border-radius: 50%;
  background-color: #e1f3d8; /* 浅绿色背景 */
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 15px;
}

.data-card-icon.blue {
  background-color: #e1f3d8; /* 浅绿色背景 */
}

.data-card-icon.green {
  background-color: #e1f3d8; /* 浅绿色背景 */
}

.data-card-icon.orange {
  background-color: #e1f3d8; /* 浅绿色背景 */
}

.data-card-icon.purple {
  background-color: #e1f3d8; /* 浅绿色背景 */
}

.data-card-icon i {
  font-size: 28px;
  color: #67c23a; /* 绿色图标 */
}

.data-card-icon.blue i {
  color: #67c23a; /* 绿色图标 */
}

.data-card-icon.green i {
  color: #67c23a; /* 绿色图标 */
}

.data-card-icon.orange i {
  color: #67c23a; /* 绿色图标 */
}

.data-card-icon.purple i {
  color: #67c23a; /* 绿色图标 */
}

.data-card-info {
  flex-grow: 1;
}

.data-card-title {
  font-size: 14px;
  color: #909399;
  margin-bottom: 5px;
}

.data-card-value {
  font-size: 24px;
  font-weight: bold;
  color: #303133;
}

/* 表格视图操作按钮 */
.table-operation-buttons {
  display: flex;
  flex-wrap: nowrap;
  gap: 6px;
  justify-content: center;
  align-items: center;
}

.table-operation-buttons .el-button {
  margin: 0;
  min-width: 70px;
  font-size: 12px;
  padding: 4px 10px;
  border-radius: 12px;
}

.table-operation-buttons .el-button--mini {
  padding: 4px 10px;
  font-size: 12px;
  height: 28px;
  line-height: 1.2;
}

/* 确保按钮文字不被截断 */
.table-operation-buttons .el-button span {
  white-space: nowrap;
}

/* 表格整体样式优化 */
.el-table {
  border-collapse: separate;
  border-spacing: 0;
}

.el-table th,
.el-table td {
  border-right: 1px solid #EBEEF5;
  padding: 8px 0;
}

.el-table th:last-child,
.el-table td:last-child {
  border-right: none;
}

/* 表格行样式 */
.el-table .el-table__row {
  height: auto;
}

.el-table .el-table__row td {
  vertical-align: middle;
}

/* 状态列样式 */
.el-table .el-tag {
  margin: 0;
  padding: 2px 8px;
  font-size: 12px;
}

/* 卡片视图样式 */
.quotation-card {
  border: 1px solid #EBEEF5;
  transition: all 0.3s ease;
  cursor: pointer;
}

.quotation-card:hover {
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  border-color: #409EFF;
}

.quotation-card .el-card__header {
  background-color: #f8f9fa;
  border-bottom: 1px solid #EBEEF5;
  padding: 15px 20px;
}

.quotation-card .el-card__body {
  padding: 20px;
}

.quotation-card-code {
  font-size: 18px;
  font-weight: bold;
  color: #30B08F;
}

.quotation-card-status {
  float: right;
}

.quotation-card-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 20px;
}

.grid-column {
  display: flex;
  flex-direction: column;
}

.quotation-card-section {
  margin-bottom: 15px;
}

.section-title {
  font-size: 16px;
  font-weight: bold;
  color: #303133;
  margin-bottom: 10px;
  display: flex;
  align-items: center;
}

.section-title i {
  margin-right: 8px;
  font-size: 18px;
  color: #409EFF;
}

.info-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 8px;
}

.info-item .label {
  font-size: 14px;
  color: #606266;
  font-weight: 500;
}

.info-item .value {
  font-size: 14px;
  color: #303133;
  font-weight: bold;
}

.quotation-card-footer {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}

.card-operation-buttons .el-button {
  margin-right: 10px;
}

.product-header {
  display: flex;
  align-items: center;
  margin-bottom: 10px;
}

.product-header .el-icon-goods {
  font-size: 20px;
  color: #409EFF;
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
</style>
