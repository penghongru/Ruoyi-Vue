<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="订单类型" prop="type">
        <el-radio-group v-model="queryParams.type">
          <el-radio-button v-for="dict in dict.type.cy_order_type" :label="dict.label" :key="dict.label"/>
        </el-radio-group>
      </el-form-item>
      <el-form-item label="客户" prop="customerName">
        <el-input
          v-model="queryParams.customerName"
          placeholder="请输入客户"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="电话" prop="phone">
        <el-input
          v-model="queryParams.phone"
          placeholder="请输入电话"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="地址" prop="address">
        <el-input
          v-model="queryParams.address"
          placeholder="请输入地址"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="业务员" prop="businessName">
        <el-input
          v-model="queryParams.businessName"
          placeholder="请输入业务员"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="下单人" prop="orderPeople">
        <el-input
          v-model="queryParams.orderPeople"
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
      <el-form-item label="安装日期">
        <el-date-picker
          v-model="dateRangeInstallDate"
          style="width: 240px"
                        value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="出货方式" prop="deliveryMethod">
        <el-select
          v-model="queryParams.deliveryMethod"
          placeholder="请选择出货方式"
          clearable
        >
          <el-option
            v-for="dict in dict.type.cy_order_delivery_method"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="货架类型" prop="shelvesType">
        <el-select v-model="queryParams.shelvesType" placeholder="请选择货架类型" clearable>
          <el-option
            v-for="dict in dict.type.cy_shelves_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="订单状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择订单状态" clearable>
          <el-option
            v-for="dict in dict.type.cy_order_staus"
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

    <!-- 添加数据统计卡片 -->
    <el-row :gutter="20" style="margin-bottom: 20px;">
      <el-col :span="6">
        <el-card shadow="hover" class="data-card">
          <div class="data-card-item">
            <div class="data-card-icon blue">
              <i class="el-icon-s-order"></i>
            </div>
            <div class="data-card-info">
              <div class="data-card-title">订单总数</div>
              <div class="data-card-value">{{ statisticsData.totalCount }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="data-card">
          <div class="data-card-item">
            <div class="data-card-icon green">
              <i class="el-icon-s-goods"></i>
            </div>
            <div class="data-card-info">
              <div class="data-card-title">现货订单</div>
              <div class="data-card-value">{{ statisticsData.spotOrderCount }}</div>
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
              <div class="data-card-title">待出货</div>
              <div class="data-card-value">{{ statisticsData.pendingCount }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="data-card">
          <div class="data-card-item">
            <div class="data-card-icon purple">
              <i class="el-icon-money"></i>
            </div>
            <div class="data-card-info">
              <div class="data-card-title">本月订单</div>
              <div class="data-card-value">{{ statisticsData.monthlyCount }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd('现货订单')"
          v-hasPermi="['order:order:add']"
        >新增现货订单
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd('定制订单')"
          v-hasPermi="['order:order:add']"
        >新增定制订单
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
          v-hasPermi="['order:order:edit']"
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
          v-hasPermi="['order:order:remove']"
        >删除
        </el-button>
      </el-col>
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
      :data="orderList"
      @selection-change="handleSelectionChange"
      @row-click="onRowClick"
      border
      style="width: 100%">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="订单类型" align="center" prop="type" width="90">
        <template slot-scope="scope">
          <el-tag :type="scope.row.type === '现货订单' ? 'success' : 'primary'" effect="dark">
            {{ scope.row.type }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="订单号" align="center" prop="code" width="180">
        <template slot-scope="scope">
          <span class="order-code">{{ scope.row.code }}</span>
        </template>
      </el-table-column>
      <el-table-column label="客户信息" align="center" prop="" width="300">
        <template slot-scope="scope">
          <el-row :gutter="20">
            <el-col :span="24" style="margin-bottom: 3px;display: flex;justify-content: center;">
              <div style="display: flex; justify-content: center; text-align: center">
                <span style="text-align: right"><i class="el-icon-user"></i> 客户:</span>
                <span style="margin-left: 10px; font-weight: bold;">{{ scope.row.customerName }}</span>
              </div>
            </el-col>
            <el-col :span="24" style="margin-bottom: 3px;display: flex;justify-content: center;">
              <div style="display: flex; justify-content: center;">
                <span style="text-align: right"><i class="el-icon-phone"></i> 电话:</span>
                <span style="margin-left: 10px">{{ scope.row.phone }}</span>
              </div>
            </el-col>
            <el-col :span="24" style="margin-bottom: 3px;display: flex;justify-content: center;">
              <div style="display: flex; justify-content: center;">
                <span style="text-align: right"><i class="el-icon-location"></i> 地址:</span>
                <span style="margin-left: 10px">{{ scope.row.address }}</span>
              </div>
            </el-col>
          </el-row>
        </template>
      </el-table-column>
      <el-table-column label="人员信息" align="center" prop="" width="160">
        <template slot-scope="scope">
          <el-row :gutter="20">
            <el-col :span="24" style="margin-bottom: 3px;display: flex;justify-content: center;">
              <div style="display: flex; justify-content: center; text-align: center; width: 100%">
                <span style="text-align: right; white-space: nowrap;"><i class="el-icon-service"></i> 业务员:</span>
                <span style="margin-left: 10px; white-space: nowrap;">{{ scope.row.businessName }}</span>
              </div>
            </el-col>
            <el-col :span="24" style="margin-bottom: 3px;display: flex;justify-content: center;">
              <div style="display: flex; justify-content: center; width: 100%">
                <span style="text-align: right; white-space: nowrap;"><i class="el-icon-s-custom"></i> 下单人:</span>
                <span style="margin-left: 10px; white-space: nowrap;">{{ scope.row.orderPeople }}</span>
              </div>
            </el-col>
          </el-row>
        </template>
      </el-table-column>
      <el-table-column label="日期" align="center" prop="orderDate" min-width="80">
        <template slot-scope="scope">
          <el-row :gutter="20">
            <el-col :span="24" style="margin-bottom: 3px;display: flex;justify-content: center; white-space: nowrap;">
              <span><i class="el-icon-date"></i> 下单日期: <span class="date-value">{{ parseTime(scope.row.orderDate, '{y}-{m}-{d}') }}</span></span>
            </el-col>
            <el-col :span="24" style="margin-bottom: 3px;display: flex;justify-content: center; white-space: nowrap;">
              <span><i class="el-icon-truck"></i> 出货日期: <span class="date-value">{{ parseTime(scope.row.deliveryDate, '{y}-{m}-{d}') }}</span></span>
            </el-col>
            <el-col :span="24" style="display: flex;justify-content: center; white-space: nowrap;">
              <span><i class="el-icon-s-cooperation"></i> 安装日期: <span class="date-value">{{ parseTime(scope.row.installDate, '{y}-{m}-{d}') }}</span></span>
            </el-col>
          </el-row>
        </template>
      </el-table-column>
      <el-table-column label="订单数据" align="center" prop="" min-width="180">
        <template slot-scope="scope">
          <el-row :gutter="20">
            <el-col :span="24" style="margin-bottom: 3px;display: flex;justify-content: center;">
              <div style="display: flex; justify-content: center; align-items: center; width: 100%">
                <span style="text-align: right; white-space: nowrap;"><i class="el-icon-money"></i> 合同总价:</span>
                <span style="margin-left: 10px; color: #F56C6C; font-weight: bold; white-space: nowrap;">{{ formatMoney(scope.row.totalAmount) }}</span>
              </div>
            </el-col>
            <el-col :span="24" style="margin-bottom: 3px;display: flex;justify-content: center;">
              <div style="display: flex; justify-content: center; align-items: center; width: 100%">
                <span style="text-align: right; white-space: nowrap;"><i class="el-icon-heavy-rain"></i> 总重量:</span>
                <span style="margin-left: 10px; white-space: nowrap;">{{ scope.row.weight }} kg</span>
              </div>
            </el-col>
            <el-col :span="24" style="margin-bottom: 3px;display: flex;justify-content: center;">
              <div style="display: flex; justify-content: center; align-items: center; width: 100%">
                <span style="text-align: right; white-space: nowrap;"><i class="el-icon-box"></i> 体积:</span>
                <span style="margin-left: 10px; white-space: nowrap;">{{ scope.row.volume }} m³</span>
              </div>
            </el-col>
            <el-col :span="24" style="margin-bottom: 3px;display: flex;justify-content: center;">
              <div style="display: flex; justify-content: center; align-items: center; width: 100%">
                <span style="text-align: right; white-space: nowrap;"><i class="el-icon-coin"></i> 利润:</span>
                <span style="margin-left: 10px; color: #67C23A; font-weight: bold; white-space: nowrap;">{{ formatMoney(scope.row.profit) }}</span>
              </div>
            </el-col>
          </el-row>
        </template>
      </el-table-column>
      <el-table-column label="出货信息" align="center" prop="" min-width="180">
        <template slot-scope="scope">
          <el-row :gutter="20">
            <el-col :span="24" style="margin-bottom: 3px;display: flex;justify-content: center;">
              <div style="display: flex; justify-content: center; text-align: center; align-items: center; width: 100%">
                <span style="text-align: right; white-space: nowrap;"><i class="el-icon-s-promotion"></i> 出货方式:</span>
                <span style="margin-left: 10px; white-space: nowrap;">
                  <dict-tag :options="dict.type.cy_order_delivery_method" :value="scope.row.deliveryMethod"/>
                </span>
              </div>
            </el-col>
            <el-col :span="24" style="margin-bottom: 3px;display: flex;justify-content: center;">
              <div style="display: flex; justify-content: center; text-align: center; align-items: center; width: 100%">
                <span style="text-align: right; white-space: nowrap;"><i class="el-icon-s-grid"></i> 货架类型:</span>
                <span style="margin-left: 10px; white-space: nowrap;">
                  <dict-tag :options="dict.type.cy_shelves_type" :value="scope.row.shelvesType"/>
                </span>
              </div>
            </el-col>
          </el-row>
        </template>
      </el-table-column>
      <el-table-column label="订单状态" align="center" width="90">
        <template slot-scope="scope">
          <div>
            <el-tag
              :type="getStatusType(scope.row.status)"
              effect="dark"
            >{{ scope.row.status }}</el-tag>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="付款状态" align="center" width="100">
        <template slot-scope="scope">
          <div>
            <el-tag v-if="scope.row.paymentCertificate" type="success" size="small">
              <i class="el-icon-check"></i> 已付款
            </el-tag>
            <el-tag v-else type="danger" size="small">
              <i class="el-icon-close"></i> 待付款
            </el-tag>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" fixed="right" width="350">
        <template slot-scope="scope">
          <div class="table-operation-buttons">
            <el-button
              size="mini"
              type="primary"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              round
            >修改</el-button>
            <el-button
              size="mini"
              type="danger"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              round
            >删除</el-button>
            <el-button
              size="mini"
              type="warning"
              icon="el-icon-money"
              v-if="scope.row.type === '定制订单' && scope.row.status === '制单中'"
              @click="handleCreateQuotation(scope.row)"
              round
            >核价
            </el-button>
            <el-button
              size="mini"
              type="success"
              icon="el-icon-truck"
              v-if="scope.row.type === '现货订单' && scope.row.status === '制单中'"
              @click="createShippingOrder(scope.row)"
              round
            >出货单</el-button>
          </div>
        </template>
      </el-table-column>
    </el-table>

    <!-- 卡片视图 -->
    <div v-if="viewMode === 'card'">
      <el-row :gutter="20">
        <el-col :span="8" v-for="(item, index) in orderList" :key="index" style="margin-bottom: 20px;">
          <el-card shadow="hover" class="order-card" @click.native="onRowClick(item)">
            <div slot="header" class="clearfix">
              <span class="order-card-code">{{ item.code }}</span>
              <el-tag :type="getStatusType(item.status)" effect="dark" class="order-card-status">{{ item.status }}</el-tag>
            </div>
            <div class="order-card-body">
              <!-- 卡片顶部区域 - 订单基本信息和类型 -->
              <div class="order-card-top">
                <div class="order-type-section">
                  <el-tag size="small" :type="item.type === '现货订单' ? 'success' : 'primary'">{{ item.type }}</el-tag>
                  <div class="payment-status">
                    <el-tag v-if="item.paymentCertificate" type="success" size="small">
                      <i class="el-icon-check"></i> 已付款
                    </el-tag>
                    <el-tag v-else type="danger" size="small">
                      <i class="el-icon-close"></i> 待付款
                    </el-tag>
                  </div>
                </div>
              </div>

              <!-- 卡片内容区域 - 网格布局 -->
              <div class="order-card-grid">
                <!-- 左侧列 - 客户和人员信息 -->
                <div class="grid-column">
                  <!-- 客户信息 -->
                  <div class="order-card-section">
                    <div class="section-title">
                      <i class="el-icon-user"></i> 客户信息
                    </div>
                    <div class="info-item">
                      <span class="label">客户名称:</span>
                      <span class="value">{{ item.customerName }}</span>
                    </div>
                    <div class="info-item">
                      <span class="label">联系电话:</span>
                      <span class="value">{{ item.phone }}</span>
                    </div>
                    <div class="info-item">
                      <span class="label">地址:</span>
                      <span class="value address-value">{{ item.address }}</span>
                    </div>
                  </div>

                  <!-- 人员信息 -->
                  <div class="order-card-section">
                    <div class="section-title">
                      <i class="el-icon-user-solid"></i> 人员信息
                    </div>
                    <div class="info-item">
                      <span class="label">业务员:</span>
                      <span class="value">{{ item.businessName }}</span>
                    </div>
                    <div class="info-item">
                      <span class="label">下单人:</span>
                      <span class="value">{{ item.orderPeople }}</span>
                    </div>
                  </div>
                </div>

                <!-- 中间列 - 日期和物流信息 -->
                <div class="grid-column">
                  <!-- 日期信息 -->
                  <div class="order-card-section">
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
                      <span class="label">安装日期:</span>
                      <span class="value">{{ parseTime(item.installDate, '{y}-{m}-{d}') }}</span>
                    </div>
                  </div>

                  <!-- 物流信息 -->
                  <div class="order-card-section">
                    <div class="section-title">
                      <i class="el-icon-truck"></i> 物流信息
                    </div>
                    <div class="info-item">
                      <span class="label">重量/体积:</span>
                      <span class="value">{{ item.weight }} kg / {{ item.volume }} m³</span>
                    </div>
                    <div class="info-item">
                      <span class="label">出货方式:</span>
                      <span class="value">{{ item.deliveryMethod }}</span>
                    </div>
                    <div class="info-item">
                      <span class="label">货架类型:</span>
                      <span class="value">{{ item.shelvesType }}</span>
                    </div>
                  </div>
                </div>

                <!-- 右侧列 - 费用和订单信息 -->
                <div class="grid-column">
                  <!-- 订单费用 -->
                  <div class="order-card-section">
                    <div class="section-title">
                      <i class="el-icon-money"></i> 订单费用
                    </div>
                    <div class="info-item">
                      <span class="label">合同总价:</span>
                      <span class="value price-value">{{ formatMoney(item.totalAmount) }} 元</span>
                    </div>
                    <div class="info-item">
                      <span class="label">利润:</span>
                      <span class="value profit-value">{{ formatMoney(item.profit) }} 元</span>
                    </div>
                    <div class="info-item">
                      <span class="label">运费:</span>
                      <span class="value">{{ formatMoney(item.transFee) }} 元</span>
                    </div>
                    <div class="info-item">
                      <span class="label">安装费:</span>
                      <span class="value">{{ formatMoney(item.installFee) }} 元</span>
                    </div>
                  </div>

                  <!-- 订单信息 -->
                  <div class="order-card-section">
                    <div class="section-title">
                      <i class="el-icon-document"></i> 订单信息
                    </div>
                    <div class="info-item">
                      <span class="label">回单:</span>
                      <span class="value">{{ item.refund || '无' }}</span>
                    </div>
                    <div class="info-item">
                      <span class="label">备注:</span>
                      <span class="value">{{ item.remark ? '有' : '无' }}</span>
                    </div>
                  </div>
                </div>
              </div>
            </div>
            <div class="order-card-footer">
              <div class="card-operation-buttons">
                <el-button size="mini" type="primary" icon="el-icon-edit" @click.stop="handleUpdate(item)" round>修改</el-button>
                <el-button size="mini" type="danger" icon="el-icon-delete" @click.stop="handleDelete(item)" round>删除</el-button>
                <el-button
                  size="mini"
                  type="warning"
                  icon="el-icon-money"
                  v-if="item.type === '定制订单' && item.status === '制单中'"
                  @click.stop="handleCreateQuotation(item)"
                  round
                >核价
                </el-button>
                <el-button
                  size="mini"
                  type="success"
                  icon="el-icon-truck"
                  v-if="item.type === '现货订单' && item.status !== '已出货'"
                  @click.stop="createShippingOrder(item)"
                  round
                >创建出货单</el-button>
                <el-button
                  size="mini"
                  type="warning"
                  icon="el-icon-view"
                  @click.stop="handleViewDetail(item)"
                  round
                >查看详情</el-button>
              </div>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </div>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改订单管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-col :span="24" style="display: flex;justify-content: center">
          <el-radio-group v-model="form.type">
            <el-radio-button v-for="dict in dict.type.cy_order_type" :label="dict.label" :key="dict.label"/>
          </el-radio-group>
        </el-col>
        <el-col :span="24">
          <el-divider>基础信息</el-divider>
        </el-col>
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="客户" prop="customerName">
              <div @click="startSelectCustomer(form)">
                <el-input v-model="form.customerName" placeholder="请选择客户"/>
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="电话" prop="phone">
              <el-input v-model="form.phone" placeholder="请输入电话"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="地址" prop="address">
              <el-input v-model="form.address" placeholder="请输入地址"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="业务员" prop="businessName">
              <div @click="startSelectUser(form)">
                <el-input v-model="form.businessName" placeholder="请选择业务员"/>
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="下单人" prop="orderPeople">
              <el-input v-model="form.orderPeople" placeholder="请输入下单人"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="回单" prop="refund">
              <el-input v-model="form.refund" placeholder="请输入回单"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="出货方式" prop="deliveryMethod">
              <el-select v-model="form.deliveryMethod" placeholder="请选择出货方式">
                <el-option
                  v-for="dict in dict.type.cy_order_delivery_method"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="货架类型" prop="shelvesType">
              <el-select v-model="form.shelvesType" placeholder="请选择货架类型">
                <el-option
                  v-for="dict in dict.type.cy_shelves_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注">
              <editor v-model="form.remark" :min-height="192"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-divider>日期信息</el-divider>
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
            <el-form-item label="安装日期" prop="installDate">
              <el-date-picker clearable
                              v-model="form.installDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择安装日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-divider>费用信息</el-divider>
          </el-col>
          <el-col :span="24">
            <el-form-item label="付款凭证" prop="paymentCertificate">
              <file-upload v-model="form.paymentCertificate"/>
            </el-form-item>
          </el-col>
          <el-col :span="4">
            <el-form-item label="合同总价" prop="totalAmount">
              <el-input type="number" @change="reactProfit(form,orderProductList)" v-model="form.totalAmount"
                        placeholder="请输入合同总价">
                <template slot="append">元</template>
              </el-input>
            </el-form-item>
          </el-col>
          <el-col :span="4">
            <el-form-item label="运费" prop="transFee">
              <el-input type="number" @change="reactProfit(form,orderProductList)" v-model="form.transFee"
                        placeholder="请输入运费">
                <template slot="append">元</template>
              </el-input>
            </el-form-item>
          </el-col>
          <el-col :span="4">
            <el-form-item label="安装费" prop="installFee">
              <el-input type="number" @change="reactProfit(form,orderProductList)" v-model="form.installFee"
                        placeholder="请输入安装费">
                <template slot="append">元</template>
              </el-input>
            </el-form-item>
          </el-col>
          <el-col :span="4">
            <el-form-item label="税金" prop="tax">
              <el-input type="number" @change="reactProfit(form,orderProductList)" v-model="form.tax"
                        placeholder="请输入税金">
                <template slot="append">元</template>
              </el-input>
            </el-form-item>
          </el-col>
          <el-col :span="4">
            <el-form-item label="其他费用" prop="extraFee">
              <el-input type="number" @change="reactProfit(form,orderProductList)" v-model="form.extraFee"
                        placeholder="请输入其他费用">
                <template slot="append">元</template>
              </el-input>
            </el-form-item>
          </el-col>
          <el-col :span="4">
            <el-form-item label="利润" prop="profit">
              <el-input type="number" v-model="form.profit" placeholder="自动计算" disabled>
                <template slot="append">元</template>
              </el-input>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-divider>产品信息</el-divider>
          </el-col>
          <el-col :span="4">
            <el-form-item label="重量" prop="weight">
              <el-input v-model="form.weight" placeholder="自动计算" disabled>
                <template slot="append">kg</template>
              </el-input>
            </el-form-item>
          </el-col>
          <el-col :span="4">
            <el-form-item label="体积" prop="volume">
              <el-input v-model="form.volume" placeholder="自动计算" disabled>
                <template slot="append">m³</template>
              </el-input>
            </el-form-item>
          </el-col>
        </el-row>
        <el-divider content-position="center">订单产品信息</el-divider>
        <el-row :gutter="10" class="mb8">
          <el-col :span="1.5">
            <el-button type="primary" icon="el-icon-plus" size="mini" @click="handleAddOrderProduct">添加</el-button>
          </el-col>
        </el-row>
        <el-row :gutter="10" class="mb8">
          <el-col :span="8" v-for="productSpec in orderProductList" :key="productSpec.id">
            <el-card class="box-card" shadow="hover">
              <div slot="header" class="clearfix">
                <el-row :gutter="20">
                  <el-col :span="12">
                    <el-form-item label-width="120">
                      <div style="font-size: 18px;font-weight: bold;color: #30B08F">产品:{{
                          productSpec.productName
                        }}
                      </div>
                    </el-form-item>
                  </el-col>
                  <el-col :span="8">
                    <el-form-item label-width="120">
                      <div style="display: flex;align-items: center;justify-content: center">
                        <span
                          style="font-size: 14px;font-weight: bold;color: #004d8c;display: flex;align-items: center;justify-content: center;width: 50px;margin-right: 5px">规格:</span>
                        <el-input v-model="productSpec.name" :disabled="form.type === '现货订单'"/>
                      </div>
                    </el-form-item>
                  </el-col>
                  <el-col :span="4">
                    <el-button style="float: right;" type="danger" icon="el-icon-delete" circle
                               @click="deleteProductSpec(productSpec,form,orderProductList)"/>
                  </el-col>
                </el-row>
              </div>
              <el-row :gutter="20">
                <el-col :span="12">
                  <el-form-item label="数量">
                    <el-input-number @change="reactProductCountChange(productSpec,form,orderProductList)"
                                     v-model="productSpec.count" :min="1"/>
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="总价">
                    <el-input v-model="productSpec.totalAmount" placeholder="自动计算" disabled>
                      <template slot="append">元</template>
                    </el-input>
                  </el-form-item>
                </el-col>
              </el-row>
              <el-row>
                <el-col :span="24">
                  <el-divider>规格参数</el-divider>
                </el-col>
                <el-form label-width="120">
                  <el-col :span="8" v-for="(value,key) in (productSpec.settleObj || {})" :key="key"
                          class="spec-param-item">
                    <el-form-item :label="`${key}`">
                      <el-input v-model="productSpec.settleObj[key]"
                                @change="handleParamChange(productSpec,key)"
                                :disabled="checkParamDisable(productSpec,key)">
                        <template slot="append">{{ getParamUnit(productSpec, key) }}</template>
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
    <customer-single-select ref="customerSingleSelect"/>
    <user-single-select ref="userSingleSelect"/>
    <product-spec-single-select ref="productSpecSingleSelect"/>
    <product-single-select ref="productSingleSelect"/>
  </div>
</template>

<script>
import {addOrder, delOrder, getOrder, listOrder, updateOrder} from "@/api/order/order";
import {addCustom_quotation} from "@/api/order/custom_quotation";
import CustomerSingleSelect from "@/views/doc/customer/customer-single-select.vue";
import UserSingleSelect from "@/views/system/user/user-single-select.vue";
import ProductSpecSingleSelect from "@/views/doc/product_spec/product-spec-single-select.vue";
import ProductSingleSelect from "@/views/doc/product/product-single-select.vue";
import {
  deleteProductSpec,
  formatProduct,
  formatProductSpec,
  getParamUnit,
  getProductSpecPrice,
  isParamEditable,
  reactParamChange,
  reactProductCountChange,
  reactProfit,
  reactWeightChange,
  reactVolumeChange,
  tranSettle
} from "@/views/order/order/productSpecUtil";
import request from "@/utils/request";

export default {
  name: "Order",
  components: {ProductSingleSelect, ProductSpecSingleSelect, UserSingleSelect, CustomerSingleSelect},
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
  dicts: ['cy_order_type', 'cy_order_delivery_method', 'cy_shelves_type', 'cy_order_staus'],
  data() {
    return {
      formOrderType: '现货订单',
      selection: [],
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 子表选中数据
      checkedOrderProduct: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 订单管理表格数据
      orderList: [],
      // 订单产品表格数据
      orderProductList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 更新时间时间范围
      dateRangeOrderDate: [],
      // 更新时间时间范围
      dateRangeDeliveryDate: [],
      // 更新时间时间范围
      dateRangeInstallDate: [],
      // 更新时间时间范围
      dateRangeCreateTime: [],
      // 更新时间时间范围
      dateRangeUpdateTime: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        code: null,
        type: null,
        customerName: null,
        phone: null,
        address: null,
        businessName: null,
        orderPeople: null,
        orderDate: null,
        deliveryDate: null,
        installDate: null,
        paymentCertificate: null,
        transFee: null,
        installFee: null,
        tax: null,
        extraFee: null,
        profit: null,
        totalAmount: null,
        refund: null,
        deliveryMethod: null,
        weight: null,
        volume: null,
        shelvesType: null,
        status: null,
      },
      // 表单参数
      form: {
        type: '现货订单'
      },
      // 表单校验
      rules: {
        delFlag: [
          {required: true, message: "删除标记: 0-正常;2-删除不能为空", trigger: "blur"}
        ],
      },
      viewMode: 'table',
      statisticsData: {
        totalCount: 0,
        spotOrderCount: 0,
        pendingCount: 0,
        monthlyCount: 0
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    isParamDisable(productSpec, param) {
      return this.form.type === '现货订单' || isParamEditable(productSpec, param);
    },
    // 工具方法声明
    reactParamChange,
    reactProductCountChange,
    deleteProductSpec,
    reactProfit,
    getParamUnit,
    startSelectCustomer(data) {
      this.$refs.customerSingleSelect.startSelect(res => {
        data.customerId = res.id;
        data.customerName = res.name;
      })
    },
    startSelectUser(data) {
      this.$refs.userSingleSelect.startSelectUser(res => {
        data.businessId = res.userId;
        data.businessName = res.nickName;
      })
    },
    /** 查询订单管理列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.dateRangeOrderDate && '' != this.dateRangeOrderDate) {
        this.queryParams.params["beginOrderDate"] = this.dateRangeOrderDate[0];
        this.queryParams.params["endOrderDate"] = this.dateRangeOrderDate[1];
      }
      if (null != this.dateRangeDeliveryDate && '' != this.dateRangeDeliveryDate) {
        this.queryParams.params["beginDeliveryDate"] = this.dateRangeDeliveryDate[0];
        this.queryParams.params["endDeliveryDate"] = this.dateRangeDeliveryDate[1];
      }
      if (null != this.dateRangeInstallDate && '' != this.dateRangeInstallDate) {
        this.queryParams.params["beginInstallDate"] = this.dateRangeInstallDate[0];
        this.queryParams.params["endInstallDate"] = this.dateRangeInstallDate[1];
      }
      if (null != this.dateRangeCreateTime && '' != this.dateRangeCreateTime) {
        this.queryParams.params["beginCreateTime"] = this.dateRangeCreateTime[0];
        this.queryParams.params["endCreateTime"] = this.dateRangeCreateTime[1];
      }
      if (null != this.dateRangeUpdateTime && '' != this.dateRangeUpdateTime) {
        this.queryParams.params["beginUpdateTime"] = this.dateRangeUpdateTime[0];
        this.queryParams.params["endUpdateTime"] = this.dateRangeUpdateTime[1];
      }
      listOrder(this.queryParams).then(response => {
        this.orderList = response.rows;
        this.total = response.total;
        this.loading = false;

        // 使用后端返回的统计数据
        if (response.statistics) {
          this.statisticsData = response.statistics;
        }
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
        type: '现货订单',
        serialNumber: null,
        customerId: null,
        customerName: null,
        phone: null,
        address: null,
        businessId: null,
        businessName: null,
        orderPeople: null,
        orderDate: null,
        deliveryDate: null,
        installDate: null,
        paymentCertificate: null,
        transFee: null,
        installFee: null,
        tax: null,
        extraFee: null,
        profit: null,
        totalAmount: null,
        refund: null,
        deliveryMethod: null,
        weight: null,
        volume: null,
        shelvesType: null,
        status: '制单中',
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
      this.dateRangeOrderDate = [];
      this.dateRangeDeliveryDate = [];
      this.dateRangeInstallDate = [];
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
    handleAdd(type) {
      this.reset();
      this.form.type = type;
      this.open = true;
      this.title = "添加订单管理";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getOrder(id).then(response => {
        this.form = response.data;
        response.data.orderProductList.forEach(item => {
          const formattedItem = formatProductSpec(item);
          // 初始化计算总价
          if (formattedItem.count && !formattedItem.totalAmount) {
            const price = getProductSpecPrice(formattedItem);
            formattedItem.totalAmount = Number((price * formattedItem.count).toFixed(2));
          }
          this.orderProductList.push(formattedItem);
        });
        // 更新表单中的总重量、总体积和利润
        reactWeightChange(this.form, this.orderProductList);
        reactVolumeChange(this.form, this.orderProductList);
        reactProfit(this.form, this.orderProductList);

        this.open = true;
        this.title = "修改订单管理";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          tranSettle(this.orderProductList)
          this.form.orderProductList = this.orderProductList;
          if (this.form.id != null) {
            updateOrder(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addOrder(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除订单管理编号为"' + ids + '"的数据项？').then(function () {
        return delOrder(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 订单产品序号 */
    rowOrderProductIndex({row, rowIndex}) {
      row.index = rowIndex + 1;
    },
    /** 订单产品添加按钮操作 */
    handleAddOrderProduct() {
      if (this.form.type === '现货订单') {
        this.$refs.productSpecSingleSelect.startSelect(res => {
          let obj = formatProductSpec(res);
          if (!this.checkSpecExist(obj)) {
            this.orderProductList.unshift(obj);
            reactProductCountChange(obj, this.form, this.orderProductList)
          }
        })
      } else {
        this.$refs.productSingleSelect.startSelect(res => {
          let obj = formatProduct(res);
          if (!this.checkSpecExist(obj)) {
            // 为定制订单初始化公式数据
            this.initProductFormulas(obj).then(() => {
              this.orderProductList.unshift(obj);
              reactProductCountChange(obj, this.form, this.orderProductList);
              // 强制更新视图
              this.$forceUpdate();
            });
          }
        })
      }
    },
    checkSpecExist(productSpec) {
      for (let i = 0; i < this.orderProductList.length; i++) {
        let product = this.orderProductList[i];
        if (product.productId === productSpec.productId && product.name === productSpec.name) {
          product.count++;
          return true;
        }
      }
      return false;
    },
    /** 订单产品删除按钮操作 */
    handleDeleteOrderProduct() {
      if (this.checkedOrderProduct.length == 0) {
        this.$modal.msgError("请先选择要删除的订单产品数据");
      } else {
        const orderProductList = this.orderProductList;
        const checkedOrderProduct = this.checkedOrderProduct;
        this.orderProductList = orderProductList.filter(function (item) {
          return checkedOrderProduct.indexOf(item.index) == -1
        });
      }
    },
    /** 复选框选中数据 */
    handleOrderProductSelectionChange(selection) {
      this.checkedOrderProduct = selection.map(item => item.index)
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('order/order/export', {
        ...this.queryParams
      }, `order_${new Date().getTime()}.xlsx`)
    },
    /** 创建出货单按钮操作 */
    createShippingOrder(row) {
      this.$modal.confirm('确认要为订单"' + row.code + '"创建出货单吗？').then(() => {
        this.loading = true;
        request.post('/shipping/shipping_order/createFromOrder/' + row.id).then(response => {
          this.$modal.msgSuccess(response.msg);
          this.getList();
          this.loading = false;
        }).catch(error => {
          this.loading = false;
        });
      }).catch(() => {
      });
    },
    getStatusType(status) {
      const statusTypeMap = {
        '制单中': 'info',
        '核价中': 'info',
        '设计中': 'primary',
        '生产中': 'warning',
        '出货中': 'warning',
        '送货中': 'warning',
        '已完成': 'success',
        '已取消': 'danger'
      };
      return statusTypeMap[status] || 'info';
    },
    handlePrint() {
      // 实现打印订单的逻辑
    },
    handleViewDetail(row) {
      // 查看详情功能实现
      this.handleUpdate(row);
    },
    // 格式化金额显示
    formatMoney(value) {
      if (!value && value !== 0) return '-';
      return value.toString().replace(/\B(?=(\d{3})+(?!\d))/g, ',');
    },
    // 包装方法：处理参数变化
    handleParamChange(productSpec, param) {
      reactParamChange(productSpec, param, this.form, this.orderProductList);
    },
    // 包装方法：检查参数是否禁用
    checkParamDisable(productSpec, param) {
      if (!productSpec || !productSpec.formulas) {
        return false;
      }
      return isParamEditable(productSpec, param);
    },
    // 包装方法：删除产品规格
    handleDeleteProductSpec(productSpec) {
      const index = this.orderProductList.findIndex(item =>
        item.productId === productSpec.productId && item.name === productSpec.name
      );
      if (index > -1) {
        this.orderProductList.splice(index, 1);
        // 重新计算订单总计
        reactWeightChange(this.form, this.orderProductList);
        reactVolumeChange(this.form, this.orderProductList);
        reactProfit(this.form, this.orderProductList);
      }
    },
    // 初始化产品公式数据
    async initProductFormulas(productSpec) {
      try {
        // 直接从产品数据中获取公式信息，而不是请求接口
        if (productSpec.specModalObj && productSpec.specModalObj.operationFormula) {
          // 如果specModalObj中有operationFormula
          productSpec.formulas = this.tryParseJSON(productSpec.specModalObj.operationFormula) || [];
        } else {
          // 从metadata中解析operationFormula
          const metadata = this.tryParseJSON(productSpec.metadata);
          if (metadata && metadata.operationFormula) {
            productSpec.formulas = this.tryParseJSON(metadata.operationFormula) || [];
          } else {
            productSpec.formulas = [];
          }
        }

        // 生成公式映射
        productSpec.formulaMap = this.generateFormulaMap(productSpec);

        console.log('初始化产品公式完成:', productSpec.formulas);
      } catch (error) {
        console.warn('初始化产品公式失败:', error);
        productSpec.formulas = [];
        productSpec.formulaMap = new Map();
      }
    },
    // 生成公式映射
    generateFormulaMap(productSpec) {
      const formulaMap = new Map();
      if (!productSpec.formulas || !productSpec.specModalObj) {
        return formulaMap;
      }

      const params = productSpec.specModalObj.params || [];
      const formulas = productSpec.formulas;

      for (let i = 0; i < formulas.length; i++) {
        const formula = formulas[i];
        const formal = formula.formal;
        const result = formula.result;
        formulaMap.set(result, {
          formal: formal,
          args: this.getFormalArgs(formal, params)
        });
      }
      return formulaMap;
    },
    // 获取公式参数
    getFormalArgs(formal, params) {
      const result = [];
      for (let i = 0; i < params.length; i++) {
        const param = params[i];
        if (formal.indexOf(param.name) !== -1) {
          result.push(param.name);
        }
      }
      return result;
    },
    // 安全解析JSON字符串
    tryParseJSON(jsonString) {
      try {
        if (typeof jsonString === 'string') {
          return JSON.parse(jsonString);
        }
        return jsonString;
      } catch (error) {
        console.warn('JSON解析失败:', error);
        return null;
      }
    },
    // 创建定制核价单
    async handleCreateQuotation(row) {
      try {
        this.$modal.confirm('确认要为订单"' + row.code + '"创建定制核价单吗？').then(async () => {
          this.loading = true;

          // 获取当前用户信息
          const userInfo = this.$store.state.user;

          // 获取订单详细信息（包含产品数据）
          const orderResponse = await getOrder(row.id);
          const orderData = orderResponse.data;

          // 生成核价单号
          const quotationCode = 'CQ' + new Date().getTime().toString().slice(-8);

          // 构建定制核价单数据
          const quotationData = {
            code: quotationCode,
            orderId: row.id,
            orderCode: row.code, // 添加订单编码
            team: '', // 可以根据需要设置团队信息
            orderUser: userInfo.name, // 使用当前用户名
            orderDate: new Date().toISOString().split('T')[0], // 当前日期
            deliveryDate: row.deliveryDate,
            shelfType: row.shelvesType,
            status: '制单中',
            customQuotationItemList: []
          };

          // 转换订单产品数据为核价单明细数据
          if (orderData.orderProductList && orderData.orderProductList.length > 0) {
            quotationData.customQuotationItemList = orderData.orderProductList.map(product => {
              // 计算产品总价
              let totalPrice = 0;
              try {
                // 尝试从settle JSON中提取产品单价
                if (product.settle) {
                  let settleData = {};
                  if (typeof product.settle === 'string') {
                    settleData = JSON.parse(product.settle);
                  } else {
                    settleData = product.settle;
                  }

                  // 从settle数据中获取产品单价
                  const productPrice = settleData['产品单价'] || settleData['单价'] || 0;
                  totalPrice = parseFloat(productPrice) * (product.count || 1);

                  console.log(`产品 ${product.productName} 计算总价: 单价=${productPrice}, 数量=${product.count}, 总价=${totalPrice}`);
                }
              } catch (error) {
                console.warn('计算产品总价失败:', error);
                totalPrice = 0;
              }

              return {
                productId: product.productId,
                productName: product.productName,
                name: product.name,
                specModal: product.specModal,
                settle: product.settle,
                quantity: product.count, // 使用数据库字段quantity
                totalPrice: totalPrice || 0, // 计算得到的总价
                productParams: product.settle, // 将规格参数存储到productParams字段
                productType: '定制产品',
                status: '制单中',
                metadata: product.metadata
              };
            });
          }

          // 创建定制核价单
          const response = await addCustom_quotation(quotationData);

          if (response.code === 200) {
            // 创建成功后，获取返回的核价单信息
            const createdQuotation = response.data || {};
            const quotationId = createdQuotation.id;

            // 更新订单的metadata和状态
            let metadata = {};
            if (orderData.metadata) {
              try {
                metadata = JSON.parse(orderData.metadata);
              } catch (e) {
                metadata = {};
              }
            }

            metadata.customQuotation = {
              id: quotationId,
              code: quotationCode
            };

            // 使用完整的订单数据进行更新，确保包含version字段
            const updateData = {
              ...orderData, // 包含所有原始数据，包括version
              status: '核价中',
              metadata: JSON.stringify(metadata)
            };

            // 更新订单状态
            await updateOrder(updateData);

            this.$modal.msgSuccess(`定制核价单创建成功！核价单号：${quotationCode}`);
            this.getList(); // 刷新列表
          } else {
            this.$modal.msgError('创建定制核价单失败：' + response.msg);
          }

          this.loading = false;
        });
      } catch (error) {
        console.error('创建定制核价单失败:', error);
        this.$modal.msgError('创建定制核价单失败，请稍后重试');
        this.loading = false;
      }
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
.data-card-icon.green {
  background-color: #67C23A;
}
.data-card-icon.orange {
  background-color: #E6A23C;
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

/* 订单表格样式 */
.order-code {
  font-weight: bold;
  color: #409EFF;
}
.date-value {
  color: #606266;
}
.price-value {
  font-weight: bold;
  color: #E6A23C;
}
.profit-value {
  font-weight: bold;
  color: #67C23A;
}

/* 订单卡片样式 */
.order-card {
  cursor: pointer;
  transition: all 0.3s;
  height: 100%;
  display: flex;
  flex-direction: column;
}
.order-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}
.order-card-code {
  font-weight: bold;
  font-size: 16px;
  color: #409EFF;
}
.order-card-status {
  float: right;
}
.order-card-body {
  flex: 1;
  margin-bottom: 10px;
  max-height: 400px;
  overflow-y: auto;
}

/* 网格布局 */
.order-card-grid {
  display: grid;
  grid-template-columns: 1fr 1fr 1fr;
  gap: 15px;
  padding: 0 5px;
}
.grid-column {
  display: flex;
  flex-direction: column;
}
.order-card-top {
  margin-bottom: 15px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 5px;
}
.order-type-section {
  display: flex;
  justify-content: space-between;
  width: 100%;
}
.payment-status {
  margin-right: 5px;
}

.order-card-section {
  margin-bottom: 12px;
  padding-bottom: 8px;
  border-bottom: 1px dashed #EBEEF5;
}
.order-card-section:last-child {
  border-bottom: none;
  margin-bottom: 0;
}
.section-title {
  font-weight: bold;
  color: #606266;
  margin-bottom: 8px;
  font-size: 13px;
  border-left: 3px solid #409EFF;
  padding-left: 8px;
}
.info-item {
  margin-bottom: 4px;
  display: flex;
  font-size: 12px;
  line-height: 1.5;
}
.info-item .label {
  width: 65px;
  color: #909399;
  flex-shrink: 0;
  text-align: right;
  margin-right: 5px;
}
.info-item .value {
  flex: 1;
  color: #606266;
  word-break: break-all;
  max-height: 36px;
  overflow: hidden;
}
.address-value {
  white-space: normal;
  overflow: hidden;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
}
.order-card-footer {
  text-align: center;
  border-top: 1px solid #EBEEF5;
  padding-top: 10px;
  display: flex;
  justify-content: center;
}

.card-operation-buttons {
  display: flex;
  flex-wrap: wrap;
  justify-content: flex-start;
  gap: 8px;
  width: 100%;
}

.table-operation-buttons {
  display: flex;
  flex-wrap: wrap;
  justify-content: center;
  gap: 8px;
}

.card-operation-buttons .el-button, .table-operation-buttons .el-button {
  padding-left: 15px;
  padding-right: 15px;
  margin: 0;
  flex-shrink: 0;
}

/* 规格参数项样式 */
.spec-param-item {
  padding: 0 10px;
  margin-bottom: 10px;
}
</style>

