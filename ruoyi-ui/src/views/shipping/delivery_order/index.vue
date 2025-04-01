<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="送货单号" prop="code">
        <el-input
          v-model="queryParams.code"
          placeholder="请输入送货单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="甲方公司名称" prop="companyName">
        <el-input
          v-model="queryParams.companyName"
          placeholder="请输入甲方公司名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="收货人" prop="receiver">
        <el-input
          v-model="queryParams.receiver"
          placeholder="请输入收货人"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="收货人电话" prop="receiverPhone">
        <el-input
          v-model="queryParams.receiverPhone"
          placeholder="请输入收货人电话"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="送货日期">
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
              <i class="el-icon-tickets"></i>
            </div>
            <div class="data-card-info">
              <div class="data-card-title">送货单总数</div>
              <div class="data-card-value">{{ statisticsData.totalCount }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="data-card">
          <div class="data-card-item">
            <div class="data-card-icon green">
              <i class="el-icon-truck"></i>
            </div>
            <div class="data-card-info">
              <div class="data-card-title">本月送货</div>
              <div class="data-card-value">{{ statisticsData.monthlyCount }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="data-card">
          <div class="data-card-item">
            <div class="data-card-icon yellow">
              <i class="el-icon-location"></i>
            </div>
            <div class="data-card-info">
              <div class="data-card-title">待收货</div>
              <div class="data-card-value">{{ statisticsData.pendingCount }}</div>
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
              <div class="data-card-title">已完成</div>
              <div class="data-card-value">{{ statisticsData.completedCount }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 添加视图切换按钮 -->
    <el-radio-group v-model="viewMode" size="small" style="margin-bottom: 15px;">
      <el-radio-button label="table">表格视图</el-radio-button>
      <el-radio-button label="card">卡片视图</el-radio-button>
    </el-radio-group>

    <el-row :gutter="10" class="mb8">
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>
    <!-- 表格视图 -->
    <el-table v-if="viewMode === 'table'" v-loading="loading" :data="delivery_orderList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="送货单号" align="center" prop="code"/>
      <el-table-column label="甲方公司名称" align="center" prop="companyName"/>
      <el-table-column label="收货人" align="center" prop="receiver"/>
      <el-table-column label="收货人电话" align="center" prop="receiverPhone"/>
      <el-table-column label="收货地址" align="center" prop="deliveryAddress"/>
      <el-table-column label="送货日期" align="center" prop="deliveryDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.deliveryDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="状态" align="center" prop="status">
        <template slot-scope="scope">
          <el-tag :type="getStatusType(scope.row.status || '待送货')" effect="dark">{{ scope.row.status || '待送货' }}</el-tag>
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
            v-hasPermi="['shipping:delivery_order:edit']"
          >修改
          </el-button>
          <el-button
            v-if="scope.row.status === '待送货'"
            size="mini"
            type="text"
            icon="el-icon-close"
            @click="handleCancelDelivery(scope.row)"
            v-hasPermi="['shipping:delivery_order:edit']"
          >取消送货
          </el-button>
          <el-button
            v-if="scope.row.status === '待送货'"
            size="mini"
            type="text"
            icon="el-icon-check"
            @click="handleConfirmDelivery(scope.row)"
            v-hasPermi="['shipping:delivery_order:edit']"
          >确认送达
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 卡片视图 -->
    <div v-if="viewMode === 'card'" class="card-container">
      <el-row :gutter="20">
        <el-col :xs="24" :sm="12" :md="8" :lg="6" v-for="(item, index) in delivery_orderList" :key="index" style="margin-bottom: 20px;">
          <el-card shadow="hover" class="order-card" :class="'status-' + getStatusClass(item.status || '待送货')" @click.native="onRowClick(item)">
            <div class="status-indicator"></div>
            <div class="card-header clearfix">
              <div class="header-main">
                <span class="order-code">{{ item.code }}</span>
                <el-tag :type="getStatusType(item.status || '待送货')" effect="dark" class="order-status">{{ item.status || '待送货' }}</el-tag>
              </div>
            </div>
            <div class="order-info">
              <div class="info-section">
                <div class="section-title">基本信息</div>
                <div class="info-grid">
                  <div class="info-item">
                    <i class="el-icon-office-building"></i>
                    <span class="label">甲方公司:</span>
                    <span class="value">{{ item.companyName || '-' }}</span>
                  </div>
                  <div class="info-item">
                    <i class="el-icon-user"></i>
                    <span class="label">收货人:</span>
                    <span class="value">{{ item.receiver || '-' }}</span>
                  </div>
                  <div class="info-item">
                    <i class="el-icon-phone"></i>
                    <span class="label">联系电话:</span>
                    <span class="value">{{ item.receiverPhone || '-' }}</span>
                  </div>
                  <div class="info-item">
                    <i class="el-icon-location"></i>
                    <span class="label">收货地址:</span>
                    <span class="value">{{ item.deliveryAddress || '-' }}</span>
                  </div>
                  <div class="info-item">
                    <i class="el-icon-date"></i>
                    <span class="label">送货日期:</span>
                    <span class="value">{{ parseTime(item.deliveryDate, '{y}-{m}-{d}') || '-' }}</span>
                  </div>
                </div>
              </div>
            </div>
            <div class="order-actions">
              <el-button
                size="mini"
                type="primary"
                plain
                icon="el-icon-edit"
                @click.stop="handleUpdate(item)"
                v-hasPermi="['shipping:delivery_order:edit']">修改</el-button>
              <el-button
                v-if="item.status === '待送货'"
                size="mini"
                type="info"
                plain
                icon="el-icon-close"
                @click.stop="handleCancelDelivery(item)"
                v-hasPermi="['shipping:delivery_order:edit']">取消送货
              </el-button>
              <el-button
                v-if="item.status === '待送货'"
                size="mini"
                type="success"
                plain
                icon="el-icon-check"
                @click.stop="handleConfirmDelivery(item)"
                v-hasPermi="['shipping:delivery_order:edit']">确认送达
              </el-button>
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

    <!-- 添加或修改送货单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <!-- 基本信息分组 -->
        <div class="form-section">
          <div class="section-title">
            <i class="el-icon-document"></i> 基本信息
          </div>
          <el-row :gutter="20">
            <el-col :span="6">
              <el-form-item label="送货单号" prop="code">
                <el-input v-model="form.code" placeholder="系统自动生成" :disabled="true"/>
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item label="甲方公司名称" prop="companyName">
                <el-input v-model="form.companyName" placeholder="请输入甲方公司名称"/>
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item label="送货日期" prop="deliveryDate">
                <el-date-picker clearable
                                v-model="form.deliveryDate"
                                type="date"
                                value-format="yyyy-MM-dd"
                                placeholder="请选择送货日期">
                </el-date-picker>
              </el-form-item>
            </el-col>
          </el-row>
        </div>

        <!-- 收货人信息分组 -->
        <div class="form-section">
          <div class="section-title">
            <i class="el-icon-user"></i> 收货人信息
          </div>
          <el-row :gutter="20">
            <el-col :span="6">
              <el-form-item label="收货人" prop="receiver">
                <el-input v-model="form.receiver" placeholder="请输入收货人"/>
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item label="收货人电话" prop="receiverPhone">
                <el-input v-model="form.receiverPhone" placeholder="请输入收货人电话"/>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="收货地址" prop="deliveryAddress">
                <el-input v-model="form.deliveryAddress" placeholder="请输入收货地址"/>
              </el-form-item>
            </el-col>
          </el-row>
        </div>

        <!-- 备注信息分组 -->
        <div class="form-section">
          <div class="section-title">
            <i class="el-icon-edit-outline"></i> 备注信息
          </div>
          <el-row :gutter="20">
            <el-col :span="24">
              <el-form-item label="备注">
                <editor v-model="form.remark" :min-height="192"/>
              </el-form-item>
            </el-col>
          </el-row>
        </div>

        <!-- 送货单明细信息 -->
        <div class="form-section">
          <div class="section-title">
            <i class="el-icon-s-grid"></i> 送货单明细信息
          </div>
          <el-table :data="deliveryOrderItemList" :row-class-name="rowDeliveryOrderItemIndex"
                   @selection-change="handleDeliveryOrderItemSelectionChange" ref="deliveryOrderItem"
                   border style="width: 100%; margin-bottom: 20px;" height="auto">
            <el-table-column type="selection" width="40" align="center"/>
            <el-table-column label="序号" align="center" prop="index" width="50"/>
            <el-table-column label="产品名称" prop="productName" width="240" align="center">
              <template slot-scope="scope">
                <span>{{ scope.row.productName }}</span>
              </template>
            </el-table-column>
            <el-table-column label="规格名称" prop="specName" align="center" width="100">
              <template slot-scope="scope">
                <span>{{ scope.row.specName }}</span>
              </template>
            </el-table-column>
            <el-table-column label="规格信息" prop="productParams" min-width="160" align="center">
              <template slot-scope="scope">
                <template v-if="scope.row.productParams">
                  <div class="spec-tags-container">
                    <el-tag
                      v-for="(spec, index) in formatSpecParams(scope.row.productParams)"
                      :key="index"
                      size="small"
                      effect="plain"
                      class="spec-tag"
                      type="info">
                      {{ spec }}
                    </el-tag>
                  </div>
                </template>
                <span v-else>-</span>
              </template>
            </el-table-column>
            <el-table-column label="产品数量" prop="quantity" min-width="60" align="center">
              <template slot-scope="scope">
                <span>{{ scope.row.quantity }}</span>
              </template>
            </el-table-column>
            <el-table-column label="重量" prop="weight" min-width="60" align="center">
              <template slot-scope="scope">
                <span>{{ scope.row.weight }}</span>
              </template>
            </el-table-column>
            <el-table-column label="负责人" prop="responsiblePerson" min-width="80" align="center">
              <template slot-scope="scope">
                <el-input v-model="scope.row.responsiblePerson" placeholder="请输入负责人"/>
              </template>
            </el-table-column>
          </el-table>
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
import {
  listDelivery_order,
  getDelivery_order,
  delDelivery_order,
  addDelivery_order,
  updateDelivery_order,
  cancelDeliveryOrder,
  confirmDelivery
} from "@/api/shipping/delivery_order";

export default {
  name: "Delivery_order",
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
      checkedDeliveryOrderItem: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 送货单表格数据
      delivery_orderList: [],
      // 送货单明细表格数据
      deliveryOrderItemList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 送货日期时间范围
      dateRangeDeliveryDate: [],
      // 创建时间时间范围
      dateRangeCreateTime: [],
      // 更新时间时间范围
      dateRangeUpdateTime: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        code: null,
        companyName: null,
        receiver: null,
        receiverPhone: null,
        deliveryAddress: null,
        deliveryDate: null,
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
      // 视图模式：table表格视图，card卡片视图
      viewMode: 'table',
      // 统计数据
      statisticsData: {
        totalCount: 0,
        pendingCount: 0,
        completedCount: 0,
        monthlyCount: 0
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询送货单列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.dateRangeDeliveryDate && '' != this.dateRangeDeliveryDate) {
        this.queryParams.params["beginDeliveryDate"] = this.dateRangeDeliveryDate[0];
        this.queryParams.params["endDeliveryDate"] = this.dateRangeDeliveryDate[1];
      }
      if (null != this.dateRangeCreateTime && '' != this.dateRangeCreateTime) {
        this.queryParams.params["beginCreateTime"] = this.dateRangeCreateTime[0];
        this.queryParams.params["endCreateTime"] = this.dateRangeCreateTime[1];
      }
      if (null != this.dateRangeUpdateTime && '' != this.dateRangeUpdateTime) {
        this.queryParams.params["beginUpdateTime"] = this.dateRangeUpdateTime[0];
        this.queryParams.params["endUpdateTime"] = this.dateRangeUpdateTime[1];
      }
      listDelivery_order(this.queryParams).then(response => {
        this.delivery_orderList = response.rows;
        this.total = response.total;

        // 使用后端返回的统计数据
        if (response.statistics) {
          this.statisticsData.totalCount = response.statistics.totalCount || 0;
          this.statisticsData.pendingCount = response.statistics.pendingCount || 0;
          this.statisticsData.completedCount = response.statistics.completedCount || 0;
          this.statisticsData.monthlyCount = response.statistics.monthlyCount || 0;
        } else {
          // 如果后端未返回统计数据，则保持原来的计算方式作为备用
          this.statisticsData.totalCount = response.total || 0;
          this.statisticsData.pendingCount = 0;
          this.statisticsData.completedCount = 0;
          this.statisticsData.monthlyCount = 0;
        }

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
        companyName: null,
        receiver: null,
        receiverPhone: null,
        deliveryAddress: null,
        deliveryDate: null,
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
      this.deliveryOrderItemList = [];
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.dateRangeDeliveryDate = [];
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
      // 设置默认状态
      this.form.status = '待送货';
      this.open = true;
      this.title = "添加送货单";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getDelivery_order(id).then(response => {
        this.form = response.data;
        this.deliveryOrderItemList = response.data.deliveryOrderItemList || [];
        this.open = true;
        this.title = "修改送货单";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.form.deliveryOrderItemList = this.deliveryOrderItemList;
          if (this.form.id != null) {
            updateDelivery_order(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addDelivery_order(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除送货单编号为"' + ids + '"的数据项？').then(function () {
        return delDelivery_order(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 送货单子序号 */
    rowDeliveryOrderItemIndex({row, rowIndex}) {
      row.index = rowIndex + 1;
    },
    /** 送货单子添加按钮操作 */
    handleAddDeliveryOrderItem() {
      let obj = {};
      obj.productName = "";
      obj.specName = "";
      obj.productParams = "";
      obj.quantity = 1;
      obj.weight = 0;
      obj.responsiblePerson = "";
      obj.remark = "";
      this.deliveryOrderItemList.push(obj);
    },
    /** 送货单子删除按钮操作 */
    handleDeleteDeliveryOrderItem() {
      if (this.checkedDeliveryOrderItem.length == 0) {
        this.$modal.msgError("请先选择要删除的送货单子数据");
      } else {
        const deliveryOrderItemList = this.deliveryOrderItemList;
        const checkedDeliveryOrderItem = this.checkedDeliveryOrderItem;
        this.deliveryOrderItemList = deliveryOrderItemList.filter(function (item) {
          return checkedDeliveryOrderItem.indexOf(item.index) == -1
        });
      }
    },
    /** 复选框选中数据 */
    handleDeliveryOrderItemSelectionChange(selection) {
      this.checkedDeliveryOrderItem = selection.map(item => item.index)
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('shipping/delivery_order/export', {
        ...this.queryParams
      }, `delivery_order_${new Date().getTime()}.xlsx`)
    },
    /** 取消送货单按钮操作 */
    handleCancelDelivery(row) {
      const id = row.id;
      this.$modal.confirm('确认要取消此送货单吗？此操作不可恢复！').then(function () {
        // 调用取消送货单接口
        return cancelDeliveryOrder(id);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("送货单已成功取消");
      }).catch(() => {
        // 用户取消操作或接口调用失败，不做任何处理
      });
    },
    /** 确认送货单送达按钮操作 */
    handleConfirmDelivery(row) {
      const id = row.id;
      this.$modal.confirm('确认此送货单已送达吗？').then(function () {
        // 调用确认送达接口
        return confirmDelivery(id);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("送货单已确认送达");
      }).catch(() => {
        // 用户取消操作或接口调用失败，不做任何处理
      });
    },
    /** 获取状态对应的样式类型 */
    getStatusType(status) {
      const statusMap = {
        '待送货': 'warning',
        '已送达': 'success',
        '已签收': 'info'
      };
      return statusMap[status] || 'warning';
    },
    /** 获取状态对应的CSS类名 */
    getStatusClass(status) {
      const statusClassMap = {
        '待送货': 'pending',
        '已送达': 'delivered',
        '已签收': 'signed'
      };
      return statusClassMap[status] || 'pending';
    },
    /** 格式化规格参数以标签方式显示 */
    formatSpecParams(paramsStr) {
      if (!paramsStr) return [];

      // 尝试解析JSON格式的规格参数
      try {
        const paramsObj = JSON.parse(paramsStr);
        if (typeof paramsObj === 'object' && paramsObj !== null) {
          // 如果是对象，将每个键值对转为标签
          return Object.entries(paramsObj).map(([key, value]) => `${key}: ${value}`);
        }
      } catch (e) {
        // 如果解析失败，按照分隔符拆分
        // 假设规格参数用逗号、分号或换行符分隔
        return paramsStr.split(/[,;\n]+/).filter(item => item.trim());
      }

      // 如果不是JSON也没有分隔符，则整体作为一个标签
      return [paramsStr];
    }
  }
};
</script>

<style scoped>
.data-card {
  height: 120px;
}
.data-card-item {
  display: flex;
  align-items: center;
  height: 100%;
}
.data-card-icon {
  display: flex;
  align-items: center;
  justify-content: center;
  width: 60px;
  height: 60px;
  border-radius: 50%;
  margin-right: 15px;
}
.data-card-icon i {
  font-size: 30px;
  color: #fff;
}
.data-card-icon.blue {
  background-color: #409EFF;
}
.data-card-icon.yellow {
  background-color: #E6A23C;
}
.data-card-icon.green {
  background-color: #67C23A;
}
.data-card-icon.purple {
  background-color: #909399;
}
.data-card-info {
  flex: 1;
}
.data-card-title {
  font-size: 14px;
  color: #606266;
  margin-bottom: 10px;
}
.data-card-value {
  font-size: 24px;
  font-weight: bold;
  color: #303133;
}

/* 订单卡片样式 */
.order-card {
  cursor: pointer;
  transition: all 0.3s;
  position: relative;
  border-radius: 8px;
  overflow: hidden;
}
.order-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 4px 18px 0 rgba(0, 0, 0, 0.1);
}
.order-code {
  font-weight: bold;
  font-size: 16px;
  margin-right: 10px;
}
.order-status {
  font-size: 12px;
}
.order-info {
  margin-bottom: 15px;
}

/* 卡片视图样式 */
.card-container {
  padding: 10px 0;
}

.status-indicator {
  position: absolute;
  top: 0;
  left: 0;
  width: 4px;
  height: 100%;
  background-color: #409EFF;
}

.status-pending .status-indicator {
  background-color: #E6A23C; /* 黄色 - 待送货 */
}

.status-delivered .status-indicator {
  background-color: #67C23A; /* 绿色 - 已送达 */
}

.status-signed .status-indicator {
  background-color: #909399; /* 灰色 - 已签收 */
}

.card-header {
  padding: 0 0 15px 10px;
  border-bottom: 1px solid #EBEEF5;
  margin-bottom: 15px;
}

.header-main {
  display: flex;
  align-items: center;
  margin-bottom: 8px;
}

.info-section {
  padding: 0 0 0 10px;
}

.section-title {
  font-size: 14px;
  font-weight: bold;
  margin-bottom: 10px;
  color: #606266;
}

.info-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 10px;
}

.info-item {
  display: flex;
  align-items: center;
  margin-bottom: 6px;
}

.info-item i {
  font-size: 14px;
  margin-right: 5px;
  color: #909399;
  width: 16px;
  text-align: center;
}

.info-item .label {
  color: #909399;
  font-size: 13px;
  width: auto;
  margin-right: 5px;
}

.info-item .value {
  color: #606266;
  font-size: 13px;
  font-weight: 500;
  flex: 1;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.order-actions {
  display: flex;
  flex-wrap: wrap;
  justify-content: flex-end;
  gap: 10px;
  padding: 12px 0 0 10px;
  border-top: 1px solid #EBEEF5;
  margin-top: 10px;
}

.order-actions .el-button {
  margin-left: 0 !important;
  margin-right: 10px;
  margin-bottom: 5px;
}

/* 表单分组样式 */
.form-section {
  margin-bottom: 20px;
  padding: 15px;
  border: 1px solid #ebeef5;
  border-radius: 5px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.05);
}
.section-title {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 15px;
  padding-bottom: 10px;
  border-bottom: 1px solid #ebeef5;
}
.section-title i {
  margin-right: 5px;
}

@media screen and (max-width: 1200px) {
  .info-grid {
    grid-template-columns: 1fr;
  }
}

.spec-tags-container {
  display: flex;
  flex-wrap: wrap;
  gap: 5px;
}

.spec-tag {
  margin-right: 5px;
  margin-bottom: 5px;
}
</style>
