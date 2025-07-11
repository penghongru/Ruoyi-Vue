<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="单号" prop="code">
        <el-input
          v-model="queryParams.code"
          placeholder="请输入单号"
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
      <el-form-item label="核价单编码" prop="quotationCode">
        <el-input
          v-model="queryParams.quotationCode"
          placeholder="请输入核价单编码"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="设计单编码" prop="designOrderCode">
        <el-input
          v-model="queryParams.designOrderCode"
          placeholder="请输入设计单编码"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="联系人" prop="contactPerson">
        <el-input
          v-model="queryParams.contactPerson"
          placeholder="请输入联系人"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="制单日期" prop="orderDate">
        <el-date-picker clearable
                        v-model="queryParams.orderDate"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择制单日期">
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
      <el-form-item label="主管" prop="manager">
        <el-input
          v-model="queryParams.manager"
          placeholder="请输入主管"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="审核" prop="auditor">
        <el-input
          v-model="queryParams.auditor"
          placeholder="请输入审核"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="制单" prop="orderCreator">
        <el-input
          v-model="queryParams.orderCreator"
          placeholder="请输入制单"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="问题联系人" prop="problemContact">
        <el-input
          v-model="queryParams.problemContact"
          placeholder="请输入问题联系人"
          clearable
          @keyup.enter.native="handleQuery"
        />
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
              <i class="el-icon-s-data"></i>
            </div>
            <div class="data-card-info">
              <div class="data-card-title">生产单总数</div>
              <div class="data-card-value">{{ statisticsData.totalCount }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="data-card">
          <div class="data-card-item">
            <div class="data-card-icon green">
              <i class="el-icon-s-promotion"></i>
            </div>
            <div class="data-card-info">
              <div class="data-card-title">等待生产</div>
              <div class="data-card-value">{{ statisticsData.waitingCount }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="data-card">
          <div class="data-card-item">
            <div class="data-card-icon orange">
              <i class="el-icon-loading"></i>
            </div>
            <div class="data-card-info">
              <div class="data-card-title">生产中</div>
              <div class="data-card-value">{{ statisticsData.producingCount }}</div>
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
              <div class="data-card-title">生产完成</div>
              <div class="data-card-value">{{ statisticsData.completedCount }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['production:production_order:add']"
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
          v-hasPermi="['production:production_order:edit']"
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
          v-hasPermi="['production:production_order:remove']"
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
          v-hasPermi="['production:production_order:export']"
        >导出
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
      :data="production_orderList"
      @selection-change="handleSelectionChange"
      @row-click="onRowClick"
      border
      style="width: 100%">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="生产单号" align="center" prop="code" min-width="200">
        <template slot-scope="scope">
          <span class="production-order-code">{{ scope.row.code }}</span>
        </template>
      </el-table-column>
      <el-table-column label="相关编码" align="center" width="320">
        <template slot-scope="scope">
          <div class="info-item">
            <span class="label"><i class="el-icon-s-order"></i> 订单编码:</span>
            <span class="value">{{ scope.row.orderCode }}</span>
          </div>
          <div class="info-item">
            <span class="label"><i class="el-icon-money"></i> 核价单编码:</span>
            <span class="value">{{ scope.row.quotationCode }}</span>
          </div>
          <div class="info-item">
            <span class="label"><i class="el-icon-document"></i> 设计单编码:</span>
            <span class="value">{{ scope.row.designOrderCode }}</span>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="状态" align="center" prop="status" width="100">
        <template slot-scope="scope">
          <el-tag :type="getStatusType(scope.row.status)" effect="dark">
            {{ scope.row.status }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="人员信息" align="center" min-width="200">
        <template slot-scope="scope">
          <div class="info-item">
            <span class="label"><i class="el-icon-user-solid"></i> 联系人:</span>
            <span class="value">{{ scope.row.contactPerson }}</span>
          </div>
          <div class="info-item">
            <span class="label"><i class="el-icon-service"></i> 主管:</span>
            <span class="value">{{ scope.row.manager }}</span>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="产品类型" align="center" prop="productType" min-width="120"/>
      <el-table-column label="制单日期" align="center" prop="orderDate" min-width="140">
        <template slot-scope="scope">
          <div class="info-item">
            <span class="label"><i class="el-icon-date"></i></span>
            <span class="value date-value">{{ parseTime(scope.row.orderDate, '{y}-{m}-{d}') }}</span>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="出货日期" align="center" prop="deliveryDate" min-width="140">
        <template slot-scope="scope">
          <div class="info-item">
            <span class="label"><i class="el-icon-date"></i></span>
            <span class="value date-value">{{ parseTime(scope.row.deliveryDate, '{y}-{m}-{d}') }}</span>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark" min-width="150" show-overflow-tooltip/>
      <el-table-column label="操作" align="center" width="280" fixed="right">
        <template slot-scope="scope">
          <div class="table-operation-buttons">
            <el-button
              size="mini"
              type="primary"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['production:production_order:edit']"
              round
            >修改
            </el-button>
            <el-button
              size="mini"
              type="success"
              icon="el-icon-truck"
              v-if="scope.row.status === '生产完成'"
              @click="createShippingOrder(scope.row)"
              round
            >创建出货单
            </el-button>
            <el-button
              size="mini"
              type="danger"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['production:production_order:remove']"
              round
            >删除
            </el-button>
          </div>
        </template>
      </el-table-column>
    </el-table>

    <!-- 卡片视图 -->
    <div v-if="viewMode === 'card'" class="production-order-card-grid">
      <el-card
        v-for="item in production_orderList"
        :key="item.id"
        class="production-order-card"
        shadow="hover"
        @click.native="onRowClick(item)">
        <div slot="header" class="clearfix">
          <span class="production-order-card-code">{{ item.code }}</span>
          <el-tag :type="getStatusType(item.status)" effect="dark" class="production-order-card-status">
            {{ item.status }}
          </el-tag>
        </div>
        <div class="production-order-card-grid">
          <div class="grid-column">
            <div class="production-order-card-section">
              <div class="section-title">
                <i class="el-icon-s-order"></i>
                相关编码
              </div>
              <div class="info-item">
                <span class="label">订单编码:</span>
                <span class="value">{{ item.orderCode }}</span>
              </div>
              <div class="info-item">
                <span class="label">核价单编码:</span>
                <span class="value">{{ item.quotationCode }}</span>
              </div>
              <div class="info-item">
                <span class="label">设计单编码:</span>
                <span class="value">{{ item.designOrderCode }}</span>
              </div>
            </div>
          </div>
          <div class="grid-column">
            <div class="production-order-card-section">
              <div class="section-title">
                <i class="el-icon-user"></i>
                人员信息
              </div>
              <div class="info-item">
                <span class="label">联系人:</span>
                <span class="value">{{ item.contactPerson }}</span>
              </div>
              <div class="info-item">
                <span class="label">主管:</span>
                <span class="value">{{ item.manager }}</span>
              </div>
              <div class="info-item">
                <span class="label">审核:</span>
                <span class="value">{{ item.auditor }}</span>
              </div>
            </div>
          </div>
          <div class="grid-column">
            <div class="production-order-card-section">
              <div class="section-title">
                <i class="el-icon-date"></i>
                生产信息
              </div>
              <div class="info-item">
                <span class="label">制单日期:</span>
                <span class="value">{{ parseTime(item.orderDate, '{y}-{m}-{d}') }}</span>
              </div>
              <div class="info-item">
                <span class="label">出货日期:</span>
                <span class="value">{{ parseTime(item.deliveryDate, '{y}-{m}-{d}') }}</span>
              </div>
              <div class="info-item">
                <span class="label">产品类型:</span>
                <span class="value">{{ item.productType }}</span>
              </div>
            </div>
          </div>
        </div>
        <div class="production-order-card-footer">
          <div class="card-operation-buttons">
            <el-button
              type="primary"
              icon="el-icon-edit"
              size="small"
              @click.stop="handleUpdate(item)"
              v-hasPermi="['production:production_order:edit']"
              round
            >修改
            </el-button>
            <el-button
              type="success"
              icon="el-icon-truck"
              size="small"
              v-if="item.status === '生产完成'"
              @click.stop="createShippingOrder(item)"
              round
            >创建出货单
            </el-button>
            <el-button
              type="danger"
              icon="el-icon-delete"
              size="small"
              @click.stop="handleDelete(item)"
              v-hasPermi="['production:production_order:remove']"
              round
            >删除
            </el-button>
          </div>
        </div>
      </el-card>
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

    <!-- 添加或修改生产单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="单号" prop="code">
              <el-input v-model="form.code" placeholder="请输入单号" disabled/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="订单编码" prop="orderCode">
              <el-input v-model="form.orderCode" placeholder="订单编码" disabled/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="核价单编码" prop="quotationCode">
              <el-input v-model="form.quotationCode" placeholder="核价单编码" disabled/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="设计单编码" prop="designOrderCode">
              <el-input v-model="form.designOrderCode" placeholder="设计单编码" disabled/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="状态" prop="status">
              <el-select v-model="form.status" placeholder="请选择状态" disabled>
                <el-option label="等待生产" value="等待生产"></el-option>
                <el-option label="生产中" value="生产中"></el-option>
                <el-option label="生产完成" value="生产完成"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="联系人" prop="contactPerson">
              <el-input v-model="form.contactPerson" placeholder="请输入联系人"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="产品类型" prop="productType">
              <el-input v-model="form.productType" placeholder="请输入产品类型"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="制单日期" prop="orderDate">
              <el-date-picker clearable
                              v-model="form.orderDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择制单日期"
                              disabled>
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
            <el-form-item label="主管" prop="manager">
              <el-input v-model="form.manager" placeholder="请输入主管"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="审核" prop="auditor">
              <el-input v-model="form.auditor" placeholder="请输入审核"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="制单" prop="orderCreator">
              <el-input v-model="form.orderCreator" placeholder="请输入制单" disabled/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="问题联系人" prop="problemContact">
              <el-input v-model="form.problemContact" placeholder="请输入问题联系人"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注">
              <editor v-model="form.remark" :min-height="192"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-tabs type="card">
          <el-tab-pane label="生产单产品">
            <!-- 删除顶部的添加和删除按钮 -->

            <!-- 产品明细展示区域 -->
            <div v-if="productionProductList.length === 0" class="empty-state">
              <i class="el-icon-box"></i>
              <p>暂无产品明细</p>
              <p>生产单产品来源于设计单，无法直接添加或删除</p>
            </div>

            <!-- 产品卡片式展示 -->
            <el-row :gutter="15" class="mb8" v-if="productionProductList.length > 0">
              <el-col :span="8" v-for="(productionProduct, index) in productionProductList" :key="index">
                <el-card class="box-card production-product-card" shadow="hover">
                  <div slot="header" class="clearfix">
                    <el-row :gutter="20">
                      <el-col :span="24">
                        <el-form-item label-width="0">
                          <div class="product-header">
                            <i class="el-icon-goods"></i>
                            <span class="product-name">{{
                                productionProduct && productionProduct.productName ? productionProduct.productName : '未知产品'
                              }}</span>
                          </div>
                        </el-form-item>
                      </el-col>
                    </el-row>
                  </div>

                  <el-row :gutter="20">
                    <el-col :span="12">
                      <el-form-item label="产品名称">
                        <el-input v-model="productionProduct.productName" placeholder="请输入产品名称"/>
                      </el-form-item>
                    </el-col>
                    <el-col :span="12">
                      <el-form-item label="产品类型">
                        <el-input v-model="productionProduct.productType" placeholder="请输入产品类型"/>
                      </el-form-item>
                    </el-col>
                  </el-row>

                  <el-row :gutter="20">
                    <el-col :span="12">
                      <el-form-item label="总数量">
                        <el-input v-model="productionProduct.quantity" disabled>
                          <template slot="append">件</template>
                        </el-input>
                      </el-form-item>
                    </el-col>
                    <el-col :span="12">
                      <el-form-item label="成品数量">
                        <el-input-number v-model="productionProduct.completedQuantity" :min="0" placeholder="成品数量"
                                         style="width: 100%" disabled/>
                      </el-form-item>
                    </el-col>
                  </el-row>

                  <el-row :gutter="20">
                    <el-col :span="12">
                      <el-form-item label="下料数量">
                        <el-input-number v-model="productionProduct.materialQuantity" :min="0" placeholder="下料数量"
                                         style="width: 100%"/>
                      </el-form-item>
                    </el-col>
                    <el-col :span="12">
                      <el-form-item label="重量(kg)">
                        <el-input v-model="productionProduct.weight" placeholder="重量" type="number">
                          <template slot="append">kg</template>
                        </el-input>
                      </el-form-item>
                    </el-col>
                  </el-row>

                  <el-row :gutter="20">
                    <el-col :span="12">
                      <el-form-item label="出货方式">
                        <el-input v-model="productionProduct.shippingMethod" placeholder="出货方式"/>
                      </el-form-item>
                    </el-col>
                    <el-col :span="12">
                      <el-form-item label="负责人">
                        <el-input v-model="productionProduct.responsiblePerson" placeholder="负责人"/>
                      </el-form-item>
                    </el-col>
                  </el-row>

                  <!-- 生产工序流程管理 -->
                  <el-row>
                    <el-col :span="24">
                      <el-form-item label="生产工序流程" class="production-process-form-item">
                        <div class="process-timeline-container">
                          <div class="process-timeline"
                               v-if="getProductionProcessList(productionProduct) && getProductionProcessList(productionProduct).length > 0">

                            <!-- 工序时间轴展示 -->
                            <div
                              v-for="(process, pIndex) in getProductionProcessList(productionProduct)"
                              :key="pIndex"
                              class="process-timeline-item"
                              :class="{
                                'is-first': pIndex === 0,
                                'is-last': pIndex === getProductionProcessList(productionProduct).length - 1,
                                'is-active': getProcessStatus(productionProduct, pIndex) === 'active',
                                'is-completed': getProcessStatus(productionProduct, pIndex) === 'completed'
                              }"
                            >
                              <!-- 时间轴节点 -->
                              <div class="timeline-node">
                                <div class="timeline-icon" :data-process="process">
                                  <span class="process-number">{{ pIndex + 1 }}</span>
                                </div>
                                <div class="timeline-line" v-if="!isLastProcess(productionProduct, pIndex)"></div>
                              </div>

                              <!-- 工序内容 -->
                              <div class="timeline-content">
                                <div class="process-header">
                                  <h4 class="process-title">{{ process }}</h4>
                                  <el-tag
                                    :type="getProcessTagType(productionProduct, pIndex)"
                                    size="mini"
                                    class="process-status-tag"
                                  >
                                    {{ getProcessStatusText(productionProduct, pIndex) }}
                                  </el-tag>
                                </div>

                                <!-- 数量统计 -->
                                <div class="process-quantities">
                                  <div class="quantity-row">
                                    <div class="quantity-item">
                                      <span class="quantity-label">正在生产:</span>
                                      <span class="quantity-value producing">{{
                                          getProcessQuantity(productionProduct, pIndex, 'producing')
                                        }}</span>
                                    </div>
                                    <div class="quantity-item">
                                      <span class="quantity-label">已完成:</span>
                                      <span class="quantity-value completed">{{
                                          getProcessQuantity(productionProduct, pIndex, 'completed')
                                        }}</span>
                                    </div>
                                  </div>
                                  <div class="quantity-row">
                                    <div class="quantity-item">
                                      <span class="quantity-label">已交付:</span>
                                      <span class="quantity-value delivered">{{
                                          getProcessQuantity(productionProduct, pIndex, 'delivered')
                                        }}</span>
                                    </div>
                                    <div class="quantity-item">
                                      <span class="quantity-label">待交付:</span>
                                      <span class="quantity-value pending">{{
                                          getProcessQuantity(productionProduct, pIndex, 'pending')
                                        }}</span>
                                    </div>
                                  </div>
                                </div>

                                <!-- 操作按钮 -->
                                <div class="process-actions">
                                  <!-- 第一道工序：开始生产按钮 -->
                                  <el-button
                                    v-if="pIndex === 0"
                                    type="primary"
                                    size="mini"
                                    icon="el-icon-video-play"
                                    @click="showStartProductionDialog(productionProduct, pIndex)"
                                    :disabled="!canStartProduction(productionProduct)"
                                  >
                                    开始生产
                                  </el-button>

                                  <!-- 非最后道工序：下发下道工序按钮 -->
                                  <el-button
                                    v-if="!isLastProcess(productionProduct, pIndex)"
                                    type="success"
                                    size="mini"
                                    icon="el-icon-right"
                                    @click="showTransferNextProcessDialog(productionProduct, pIndex)"
                                    :disabled="!canTransferNext(productionProduct, pIndex)"
                                  >
                                    下发下道工序
                                  </el-button>

                                  <!-- 最后道工序：生产完成按钮 -->
                                  <el-button
                                    v-if="isLastProcess(productionProduct, pIndex)"
                                    type="warning"
                                    size="mini"
                                    icon="el-icon-check"
                                    @click="showCompleteProductionDialog(productionProduct, pIndex)"
                                    :disabled="!canCompleteProduction(productionProduct, pIndex)"
                                  >
                                    生产完成
                                  </el-button>
                                </div>
                              </div>
                            </div>
                          </div>

                          <!-- 空状态 -->
                          <div v-else class="process-empty">
                            <i class="el-icon-setting"></i>
                            <span>暂无工序流程</span>
                          </div>
                        </div>
                      </el-form-item>
                    </el-col>
                  </el-row>

                  <!-- 产品规格信息 -->
                  <el-row v-if="Object.keys(getSpecificationParams(productionProduct)).length > 0">
                    <el-col :span="24">
                      <el-form-item label="产品规格" class="product-spec-form-item">
                        <div class="product-spec-container">
                          <el-tag
                            v-for="(value, key) in getSpecificationParams(productionProduct)"
                            :key="key"
                            type="info"
                            size="small"
                            class="spec-tag"
                          >
                            {{ key }}: {{
                              value
                            }}{{
                              getParamUnit(productionProduct, key) ? ' ' + getParamUnit(productionProduct, key) : ''
                            }}
                          </el-tag>
                        </div>
                      </el-form-item>
                    </el-col>
                  </el-row>
                </el-card>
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

    <!-- 开始生产对话框 -->
    <el-dialog title="开始生产" :visible.sync="startProductionDialogVisible" width="500px" append-to-body>
      <el-form ref="startProductionForm" :model="startProductionForm" :rules="startProductionRules" label-width="120px">
        <el-form-item label="工序名称">
          <el-input :value="startProductionForm.processName" disabled/>
        </el-form-item>
        <el-form-item label="待生产数量">
          <el-input :value="startProductionForm.availableQuantity" disabled>
            <template slot="append">件</template>
          </el-input>
        </el-form-item>
        <el-form-item label="开始生产数量" prop="quantity" required>
          <el-input-number
            v-model="startProductionForm.quantity"
            :min="1"
            :max="startProductionForm.availableQuantity"
            :precision="0"
            style="width: 100%"
          />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="startProductionDialogVisible = false">取 消</el-button>
        <el-button type="primary" @click="confirmStartProduction">确 定</el-button>
      </div>
    </el-dialog>

    <!-- 下发下道工序对话框 -->
    <el-dialog title="下发下道工序" :visible.sync="transferNextDialogVisible" width="500px" append-to-body>
      <el-form ref="transferNextForm" :model="transferNextForm" :rules="transferNextRules" label-width="120px">
        <el-form-item label="当前工序">
          <el-input :value="transferNextForm.currentProcessName" disabled/>
        </el-form-item>
        <el-form-item label="下道工序">
          <el-input :value="transferNextForm.nextProcessName" disabled/>
        </el-form-item>
        <el-form-item label="可交付数量">
          <el-input :value="transferNextForm.availableQuantity" disabled>
            <template slot="append">件</template>
          </el-input>
        </el-form-item>
        <el-form-item label="交付数量" prop="quantity" required>
          <el-input-number
            v-model="transferNextForm.quantity"
            :min="1"
            :max="transferNextForm.availableQuantity"
            :precision="0"
            style="width: 100%"
          />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="transferNextDialogVisible = false">取 消</el-button>
        <el-button type="success" @click="confirmTransferNext">确 定</el-button>
      </div>
    </el-dialog>

    <!-- 生产完成对话框 -->
    <el-dialog title="生产完成" :visible.sync="completeProductionDialogVisible" width="500px" append-to-body>
      <el-form ref="completeProductionForm" :model="completeProductionForm" :rules="completeProductionRules"
               label-width="120px">
        <el-form-item label="工序名称">
          <el-input :value="completeProductionForm.processName" disabled/>
        </el-form-item>
        <el-form-item label="正在生产数量">
          <el-input :value="completeProductionForm.availableQuantity" disabled>
            <template slot="append">件</template>
          </el-input>
        </el-form-item>
        <el-form-item label="完成数量" prop="quantity" required>
          <el-input-number
            v-model="completeProductionForm.quantity"
            :min="1"
            :max="completeProductionForm.availableQuantity"
            :precision="0"
            style="width: 100%"
          />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="completeProductionDialogVisible = false">取 消</el-button>
        <el-button type="warning" @click="confirmCompleteProduction">确 定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  listProduction_order,
  getProduction_order,
  delProduction_order,
  addProduction_order,
  updateProduction_order
} from "@/api/production/production_order";
import request from '@/utils/request';

export default {
  name: "Production_order",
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
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 生产单表格数据
      production_orderList: [],
      // 生产单产品表格数据
      productionProductList: [],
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
        orderCode: null,
        quotationCode: null,
        designOrderCode: null,
        status: null,
        contactPerson: null,
        productType: null,
        orderDate: null,
        deliveryDate: null,
        manager: null,
        auditor: null,
        orderCreator: null,
        problemContact: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        delFlag: [
          {required: true, message: "删除标记不能为空", trigger: "blur"}
        ],
      },
      // 开始生产表单验证规则
      startProductionRules: {
        quantity: [
          {required: true, message: '请输入开始生产数量', trigger: 'blur'},
          {type: 'number', min: 1, message: '数量必须大于0', trigger: 'blur'}
        ]
      },
      // 下发下道工序表单验证规则
      transferNextRules: {
        quantity: [
          {required: true, message: '请输入交付数量', trigger: 'blur'},
          {type: 'number', min: 1, message: '数量必须大于0', trigger: 'blur'}
        ]
      },
      // 开始生产对话框
      startProductionDialogVisible: false,
      // 下发下道工序对话框
      transferNextDialogVisible: false,
      // 开始生产表单
      startProductionForm: {
        processName: '',
        availableQuantity: 0,
        quantity: 0,
        productionProduct: null,
        processIndex: -1
      },
      // 下发下道工序表单
      transferNextForm: {
        currentProcessName: '',
        nextProcessName: '',
        availableQuantity: 0,
        quantity: 0,
        productionProduct: null,
        processIndex: -1
      },
      // 生产完成对话框
      completeProductionDialogVisible: false,
      // 生产完成表单
      completeProductionForm: {
        processName: '',
        availableQuantity: 0,
        quantity: 0,
        productionProduct: null,
        processIndex: -1
      },
      // 生产完成表单验证规则
      completeProductionRules: {
        quantity: [
          {required: true, message: '请输入完成数量', trigger: 'blur'},
          {type: 'number', min: 1, message: '数量必须大于0', trigger: 'blur'}
        ]
      },
      // 视图模式
      viewMode: 'table',
      // 统计数据
      statisticsData: {
        totalCount: 0,
        waitingCount: 0,
        producingCount: 0,
        completedCount: 0
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询生产单列表 */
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
      listProduction_order(this.queryParams).then(response => {
        this.production_orderList = response.rows;
        this.total = response.total;
        this.loading = false;
        this.calculateStatistics();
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
        orderCode: null,
        quotationCode: null,
        designOrderCode: null,
        status: null,
        contactPerson: null,
        productType: null,
        orderDate: null,
        deliveryDate: null,
        remark: null,
        manager: null,
        auditor: null,
        orderCreator: null,
        problemContact: null,
        tenantId: null,
        version: null,
        delFlag: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      };
      this.productionProductList = [];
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
      this.title = "添加生产单";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getProduction_order(id).then(response => {
        this.form = response.data;
        // 处理生产产品列表的metadata字段
        this.productionProductList = response.data.productionProductList.map(product => {
          const productCopy = {...product};
          // 将metadata JSON字符串解析为对象
          if (productCopy.metadata && typeof productCopy.metadata === 'string') {
            try {
              productCopy.metadata = JSON.parse(productCopy.metadata);
            } catch (e) {
              console.warn('解析产品metadata失败:', e);
              productCopy.metadata = {};
            }
          } else if (!productCopy.metadata) {
            productCopy.metadata = {};
          }
          return productCopy;
        });

        // 检查并更新生产单状态
        this.updateProductionOrderStatus();

        this.open = true;
        this.title = "修改生产单";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          // 准备提交数据，确保metadata字段格式正确
          const formData = {...this.form};
          formData.productionProductList = this.productionProductList.map(product => {
            const productCopy = {...product};
            // 将metadata对象转换为JSON字符串
            if (productCopy.metadata && typeof productCopy.metadata === 'object') {
              productCopy.metadata = JSON.stringify(productCopy.metadata);
            }
            return productCopy;
          });

          if (this.form.id != null) {
            updateProduction_order(formData).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addProduction_order(formData).then(response => {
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
      this.$modal.confirm('是否确认删除生产单编号为"' + ids + '"的数据项？').then(function () {
        return delProduction_order(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 生产单产品序号 */
    rowProductionProductIndex({row, rowIndex}) {
      row.index = rowIndex + 1;
    },
    /** 获取生产工序列表 */
    getProductionProcessList(productionProduct) {
      if (!productionProduct || !productionProduct.productionProcessList) {
        return [];
      }

      try {
        if (typeof productionProduct.productionProcessList === 'string') {
          return JSON.parse(productionProduct.productionProcessList);
        } else if (Array.isArray(productionProduct.productionProcessList)) {
          return productionProduct.productionProcessList;
        }
      } catch (e) {
        console.warn('解析生产工序列表失败:', e);
      }

      return [];
    },
    /** 获取规格参数 */
    getSpecificationParams(productionProduct) {
      if (!productionProduct) {
        return {};
      }

      // 优先使用 specification 字段
      if (productionProduct.specification) {
        try {
          let spec;
          if (typeof productionProduct.specification === 'string') {
            spec = JSON.parse(productionProduct.specification);
          } else if (typeof productionProduct.specification === 'object') {
            spec = productionProduct.specification;
          }

          if (spec) {
            // 处理规格参数格式，将复杂格式转换为简单显示格式
            const result = {};
            Object.keys(spec).forEach(key => {
              const value = spec[key];
              if (typeof value === 'object' && value.value !== undefined) {
                // 复杂格式：{"value": "100", "unit": "mm"}
                result[key] = value.value;
              } else {
                // 简单格式：直接是值
                result[key] = value;
              }
            });
            return result;
          }
        } catch (e) {
          console.warn('解析规格配置失败:', e);
        }
      }

      // 兼容 productParams 字段
      if (productionProduct.productParams) {
        try {
          let params;
          if (typeof productionProduct.productParams === 'string') {
            params = JSON.parse(productionProduct.productParams);
          } else if (typeof productionProduct.productParams === 'object') {
            params = productionProduct.productParams;
          }

          if (params) {
            // 处理产品参数格式
            const result = {};
            Object.keys(params).forEach(key => {
              const value = params[key];
              if (typeof value === 'object' && value.value !== undefined) {
                result[key] = value.value;
              } else {
                result[key] = value;
              }
            });
            return result;
          }
        } catch (e) {
          console.warn('解析产品参数失败:', e);
        }
      }

      return {};
    },
    /** 获取参数单位 */
    getParamUnit(productionProduct, key) {
      if (!productionProduct) {
        return '';
      }

      // 尝试从 specification 获取单位
      if (productionProduct.specification) {
        try {
          let spec;
          if (typeof productionProduct.specification === 'string') {
            spec = JSON.parse(productionProduct.specification);
          } else if (typeof productionProduct.specification === 'object') {
            spec = productionProduct.specification;
          }

          if (spec && spec[key] && typeof spec[key] === 'object' && spec[key].unit) {
            return spec[key].unit;
          }
        } catch (e) {
          // 忽略解析错误
        }
      }

      // 尝试从 productParams 获取单位
      if (productionProduct.productParams) {
        try {
          let params;
          if (typeof productionProduct.productParams === 'string') {
            params = JSON.parse(productionProduct.productParams);
          } else if (typeof productionProduct.productParams === 'object') {
            params = productionProduct.productParams;
          }

          if (params && params[key] && typeof params[key] === 'object' && params[key].unit) {
            return params[key].unit;
          }
        } catch (e) {
          // 忽略解析错误
        }
      }

      return '';
    },
    /** 获取工序状态 */
    getProcessStatus(productionProduct, index) {
      if (!productionProduct || !productionProduct.productionProcessList || productionProduct.productionProcessList.length === 0) {
        return 'pending'; // 没有工序流程时默认为待交付
      }

      const processList = this.getProductionProcessList(productionProduct);
      if (index >= processList.length) {
        return 'pending'; // 超出工序流程时默认为待交付
      }

      const process = processList[index];
      const quantities = this.getProcessQuantities(productionProduct, index);

      // 判断当前工序是否已完成
      if (quantities.producing === 0 && quantities.completed === quantities.total) {
        return 'completed';
      }

      // 判断当前工序是否正在生产
      if (quantities.producing > 0) {
        return 'active';
      }

      // 其他情况默认为待交付
      return 'pending';
    },
    /** 获取工序数量统计 */
    getProcessQuantities(productionProduct, index) {
      if (!productionProduct || !productionProduct.productionProcessList || productionProduct.productionProcessList.length === 0) {
        return {total: 0, producing: 0, completed: 0, delivered: 0, pending: 0};
      }

      const processList = this.getProductionProcessList(productionProduct);
      if (index >= processList.length) {
        return {total: 0, producing: 0, completed: 0, delivered: 0, pending: 0};
      }

      // 基础数量从产品的总数量开始
      const totalQuantity = productionProduct.quantity || 0;
      const completedQuantity = productionProduct.completedQuantity || 0;

      // 初始化数量结构
      const quantities = {
        total: totalQuantity,
        producing: 0,
        completed: 0,
        delivered: 0,
        pending: 0
      };

      // 从产品元数据中获取工序进度信息
      try {
        if (productionProduct.metadata) {
          let processData = {};
          if (typeof productionProduct.metadata === 'string') {
            processData = JSON.parse(productionProduct.metadata);
          } else {
            processData = productionProduct.metadata;
          }

          // 获取该工序的数量信息
          if (processData.processQuantities && processData.processQuantities[index]) {
            const processInfo = processData.processQuantities[index];
            quantities.producing = processInfo.producing || 0;
            quantities.completed = processInfo.completed || 0;
            quantities.delivered = processInfo.delivered || 0;
          }
        }
      } catch (e) {
        console.warn('解析工序数量数据失败:', e);
      }

      // 计算待交付数量，支持分批次生产
      if (index === 0) {
        // 第一道工序：待交付数量 = 总数量 - 成品数量 - 所有工序正在生产的数量
        let totalProducingQuantity = 0;
        for (let i = 0; i < processList.length; i++) {
          try {
            if (productionProduct.metadata) {
              let processData = {};
              if (typeof productionProduct.metadata === 'string') {
                processData = JSON.parse(productionProduct.metadata);
              } else {
                processData = productionProduct.metadata;
              }
              if (processData.processQuantities && processData.processQuantities[i]) {
                totalProducingQuantity += processData.processQuantities[i].producing || 0;
              }
            }
          } catch (e) {
            // 忽略解析错误
          }
        }
        quantities.pending = Math.max(0, totalQuantity - completedQuantity - totalProducingQuantity);
      } else {
        // 其他工序：待交付数量根据上一工序的交付数量计算
        quantities.pending = Math.max(0, totalQuantity - quantities.producing - quantities.completed - quantities.delivered);
      }

      return quantities;
    },
    /** 获取工序数量 */
    getProcessQuantity(productionProduct, index, type) {
      const quantities = this.getProcessQuantities(productionProduct, index);
      if (type === 'producing') {
        return quantities.producing;
      } else if (type === 'completed') {
        return quantities.completed;
      } else if (type === 'delivered') {
        return quantities.delivered;
      } else if (type === 'pending') {
        return quantities.pending;
      }
      return 0;
    },
    /** 判断是否是最后一道工序 */
    isLastProcess(productionProduct, index) {
      const processList = this.getProductionProcessList(productionProduct);
      return index === processList.length - 1;
    },
    /** 获取工序标签类型 */
    getProcessTagType(productionProduct, index) {
      const status = this.getProcessStatus(productionProduct, index);
      if (status === 'active') {
        return 'primary';
      } else if (status === 'completed') {
        return 'success';
      } else {
        return 'info';
      }
    },
    /** 获取工序状态文本 */
    getProcessStatusText(productionProduct, index) {
      const status = this.getProcessStatus(productionProduct, index);
      if (status === 'active') {
        return '进行中';
      } else if (status === 'completed') {
        return '已完成';
      } else {
        return '待交付';
      }
    },
    /** 是否可以开始生产 */
    canStartProduction(productionProduct) {
      if (!productionProduct) {
        return false;
      }

      const totalQuantity = productionProduct.quantity || 0;
      const completedQuantity = productionProduct.completedQuantity || 0;

      // 支持分批次生产：只要成品数量小于总数量，就可以开始新的生产批次
      return totalQuantity > 0 && completedQuantity < totalQuantity;
    },
    /** 是否可以下发下道工序 */
    canTransferNext(productionProduct, index) {
      const quantities = this.getProcessQuantities(productionProduct, index);
      // 只有当前工序有正在生产的数量时才能下发下道工序
      return quantities.total > 0 && quantities.producing > 0;
    },
    /** 是否可以完成生产 */
    canCompleteProduction(productionProduct, index) {
      const quantities = this.getProcessQuantities(productionProduct, index);
      // 只有当前工序有正在生产的数量时才能完成生产
      return quantities.total > 0 && quantities.producing > 0;
    },
    /** 显示开始生产对话框 */
    showStartProductionDialog(productionProduct, index) {
      // 验证参数
      if (!productionProduct || !productionProduct.productionProcessList || index < 0) {
        this.$modal.msgError('工序信息不完整');
        return;
      }

      // 获取正确解析的工序列表
      const processList = this.getProductionProcessList(productionProduct);
      if (index >= processList.length) {
        this.$modal.msgError('工序索引超出范围');
        return;
      }

      // 计算可开始生产的数量（支持分批次生产）
      const totalQuantity = productionProduct.quantity || 0;
      const completedQuantity = productionProduct.completedQuantity || 0;

      // 计算所有工序正在生产的总数量
      let totalProducingQuantity = 0;
      for (let i = 0; i < processList.length; i++) {
        totalProducingQuantity += this.getProcessQuantity(productionProduct, i, 'producing');
      }

      // 可开始生产数量 = 总数量 - 成品数量 - 所有工序正在生产的数量
      const availableQuantity = Math.max(0, totalQuantity - completedQuantity - totalProducingQuantity);

      // 重置表单
      this.startProductionForm = {
        processName: processList[index] || '未知工序',
        availableQuantity: availableQuantity,
        quantity: Math.min(1, availableQuantity), // 默认数量为1，但不能超过可用数量
        productionProduct: productionProduct,
        processIndex: index
      };

      // 显示对话框
      this.startProductionDialogVisible = true;

      // 在下一个 tick 后重置表单验证状态
      this.$nextTick(() => {
        if (this.$refs.startProductionForm) {
          this.$refs.startProductionForm.clearValidate();
        }
      });
    },
    /** 显示下发下道工序对话框 */
    showTransferNextProcessDialog(productionProduct, index) {
      // 验证参数
      if (!productionProduct || !productionProduct.productionProcessList || index < 0) {
        this.$modal.msgError('工序信息不完整');
        return;
      }

      const processList = this.getProductionProcessList(productionProduct);
      if (index >= processList.length - 1) {
        this.$modal.msgError('已经是最后一道工序，无法下发');
        return;
      }

      // 重置表单
      this.transferNextForm = {
        currentProcessName: processList[index] || '未知工序',
        nextProcessName: processList[index + 1] || '未知工序',
        availableQuantity: this.getProcessQuantity(productionProduct, index, 'producing'),
        quantity: 1, // 默认数量为1
        productionProduct: productionProduct,
        processIndex: index
      };

      // 显示对话框
      this.transferNextDialogVisible = true;

      // 在下一个 tick 后重置表单验证状态
      this.$nextTick(() => {
        if (this.$refs.transferNextForm) {
          this.$refs.transferNextForm.clearValidate();
        }
      });
    },
    /** 显示生产完成对话框 */
    showCompleteProductionDialog(productionProduct, index) {
      // 验证参数
      if (!productionProduct || !productionProduct.productionProcessList || index < 0) {
        this.$modal.msgError('工序信息不完整');
        return;
      }

      const processList = this.getProductionProcessList(productionProduct);
      if (index >= processList.length) {
        this.$modal.msgError('工序索引超出范围');
        return;
      }

      // 重置表单
      this.completeProductionForm = {
        processName: processList[index] || '未知工序',
        availableQuantity: this.getProcessQuantity(productionProduct, index, 'producing'),
        quantity: 1, // 默认数量为1
        productionProduct: productionProduct,
        processIndex: index
      };

      // 显示对话框
      this.completeProductionDialogVisible = true;

      // 在下一个 tick 后重置表单验证状态
      this.$nextTick(() => {
        if (this.$refs.completeProductionForm) {
          this.$refs.completeProductionForm.clearValidate();
        }
      });
    },
    /** 确认开始生产 */
    confirmStartProduction() {
      // 检查表单引用是否存在
      if (!this.$refs.startProductionForm) {
        this.$modal.msgError('表单引用不存在');
        return;
      }

      this.$refs.startProductionForm.validate(valid => {
        if (!valid) {
          this.$modal.msgError('请检查输入信息');
          return;
        }

        const form = this.startProductionForm;
        const productionProduct = form.productionProduct;
        const index = form.processIndex;

        // 验证必要数据
        if (!productionProduct || index < 0) {
          this.$modal.msgError('生产产品信息不完整');
          return;
        }

        if (!form.quantity || form.quantity <= 0) {
          this.$modal.msgError('请输入有效的生产数量');
          return;
        }

        if (form.quantity > form.availableQuantity) {
          this.$modal.msgError(`开始生产数量不能超过待交付数量（${form.availableQuantity}）`);
          return;
        }

        // 更新工序数量统计
        this.updateProcessQuantities(productionProduct, index, 'start_production', form.quantity);

        // 成功处理
        this.$modal.msgSuccess(`工序 "${form.processName}" 开始生产 ${form.quantity} 件`);
        this.startProductionDialogVisible = false;

        // 重置表单
        this.startProductionForm = {
          processName: '',
          availableQuantity: 0,
          quantity: 0,
          productionProduct: null,
          processIndex: -1
        };

        // 自动更新生产单状态
        this.updateProductionOrderStatus();

        // 由于是在同一个组件内更新数据，不需要重新获取列表，Vue会自动响应数据变化
        // this.getList(); // 如果需要持久化到后端，可以调用API保存数据
      });
    },
    /** 确认下发下道工序 */
    confirmTransferNext() {
      // 检查表单引用是否存在
      if (!this.$refs.transferNextForm) {
        this.$modal.msgError('表单引用不存在');
        return;
      }

      this.$refs.transferNextForm.validate(valid => {
        if (!valid) {
          this.$modal.msgError('请检查输入信息');
          return;
        }

        const form = this.transferNextForm;
        const productionProduct = form.productionProduct;
        const index = form.processIndex;

        // 验证必要数据
        if (!productionProduct || index < 0) {
          this.$modal.msgError('生产产品信息不完整');
          return;
        }

        if (!form.quantity || form.quantity <= 0) {
          this.$modal.msgError('请输入有效的交付数量');
          return;
        }

        if (form.quantity > form.availableQuantity) {
          this.$modal.msgError(`交付数量不能超过正在生产数量（${form.availableQuantity}）`);
          return;
        }

        // 更新当前工序和下一工序的数量统计
        this.updateProcessQuantities(productionProduct, index, 'transfer_to_next', form.quantity);

        // 成功处理
        this.$modal.msgSuccess(`工序 "${form.currentProcessName}" 向 "${form.nextProcessName}" 交付 ${form.quantity} 件`);
        this.transferNextDialogVisible = false;

        // 重置表单
        this.transferNextForm = {
          currentProcessName: '',
          nextProcessName: '',
          availableQuantity: 0,
          quantity: 0,
          productionProduct: null,
          processIndex: -1
        };

        // 自动更新生产单状态
        this.updateProductionOrderStatus();

        // 由于是在同一个组件内更新数据，不需要重新获取列表，Vue会自动响应数据变化
        // this.getList(); // 如果需要持久化到后端，可以调用API保存数据
      });
    },
    /** 确认生产完成 */
    confirmCompleteProduction() {
      // 检查表单引用是否存在
      if (!this.$refs.completeProductionForm) {
        this.$modal.msgError('表单引用不存在');
        return;
      }

      this.$refs.completeProductionForm.validate(valid => {
        if (!valid) {
          this.$modal.msgError('请检查输入信息');
          return;
        }

        const form = this.completeProductionForm;
        const productionProduct = form.productionProduct;
        const index = form.processIndex;

        // 验证必要数据
        if (!productionProduct || index < 0) {
          this.$modal.msgError('生产产品信息不完整');
          return;
        }

        if (!form.quantity || form.quantity <= 0) {
          this.$modal.msgError('请输入有效的完成数量');
          return;
        }

        if (form.quantity > form.availableQuantity) {
          this.$modal.msgError(`完成数量不能超过正在生产数量（${form.availableQuantity}）`);
          return;
        }

        // 更新工序数量统计
        this.updateProcessQuantities(productionProduct, index, 'complete_production', form.quantity);

        // 成功处理
        this.$modal.msgSuccess(`工序 "${form.processName}" 生产完成 ${form.quantity} 件`);
        this.completeProductionDialogVisible = false;

        // 重置表单
        this.completeProductionForm = {
          processName: '',
          availableQuantity: 0,
          quantity: 0,
          productionProduct: null,
          processIndex: -1
        };

        // 自动更新生产单状态
        this.updateProductionOrderStatus();

        // 由于是在同一个组件内更新数据，不需要重新获取列表，Vue会自动响应数据变化
        // this.getList(); // 如果需要持久化到后端，可以调用API保存数据
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('production/production_order/export', {
        ...this.queryParams
      }, `production_order_${new Date().getTime()}.xlsx`)
    },
    /** 更新工序数量统计 */
    updateProcessQuantities(productionProduct, index, action, quantity) {
      if (!productionProduct || !productionProduct.productionProcessList || productionProduct.productionProcessList.length === 0) {
        return;
      }

      const processList = this.getProductionProcessList(productionProduct);
      if (index >= processList.length) {
        return;
      }

      // 初始化或解析现有的 metadata
      let metadata = {};
      try {
        if (productionProduct.metadata) {
          if (typeof productionProduct.metadata === 'string') {
            metadata = JSON.parse(productionProduct.metadata);
          } else {
            metadata = {...productionProduct.metadata};
          }
        }
      } catch (e) {
        console.warn('解析metadata失败，使用空对象:', e);
        metadata = {};
      }

      // 确保 processQuantities 对象存在
      if (!metadata.processQuantities) {
        metadata.processQuantities = {};
      }

      if (action === 'start_production') {
        // 开始生产：支持分批次生产，直接增加正在生产数量
        const currentQuantities = this.getProcessQuantities(productionProduct, index);

        // 更新当前工序的数量（第一道工序通常是index=0）
        metadata.processQuantities[index] = {
          processName: processList[index],
          producing: (currentQuantities.producing || 0) + quantity,
          completed: currentQuantities.completed || 0,
          delivered: currentQuantities.delivered || 0,
          pending: currentQuantities.pending || 0 // 待交付数量保持不变，支持分批次生产
        };

      } else if (action === 'transfer_to_next') {
        // 下发下道工序：当前工序的正在生产数量转移到已交付，下一工序增加待交付数量
        const currentQuantities = this.getProcessQuantities(productionProduct, index);
        const nextIndex = index + 1;

        // 更新当前工序的数量
        metadata.processQuantities[index] = {
          processName: processList[index],
          producing: Math.max(0, (currentQuantities.producing || 0) - quantity),
          completed: currentQuantities.completed || 0,
          delivered: (currentQuantities.delivered || 0) + quantity,
          pending: currentQuantities.pending || 0
        };

        // 如果有下一工序，更新下一工序的待交付数量
        if (nextIndex < processList.length) {
          const nextQuantities = this.getProcessQuantities(productionProduct, nextIndex);
          metadata.processQuantities[nextIndex] = {
            processName: processList[nextIndex],
            producing: (nextQuantities.producing || 0) + quantity, // 直接进入正在生产状态
            completed: nextQuantities.completed || 0,
            delivered: nextQuantities.delivered || 0,
            pending: nextQuantities.pending || 0
          };
        }
      } else if (action === 'complete_production') {
        // 生产完成：从正在生产数量转移到已完成数量
        const currentQuantities = this.getProcessQuantities(productionProduct, index);

        // 更新当前工序的数量
        metadata.processQuantities[index] = {
          processName: processList[index],
          producing: Math.max(0, (currentQuantities.producing || 0) - quantity),
          completed: (currentQuantities.completed || 0) + quantity,
          delivered: currentQuantities.delivered || 0,
          pending: currentQuantities.pending || 0
        };

        // 如果是最后一道工序，将完成的数量加到产品的成品数量上
        if (index === processList.length - 1) {
          productionProduct.completedQuantity = (productionProduct.completedQuantity || 0) + quantity;
        }
      }

      // 更新生产产品的 metadata 字段
      this.$set(productionProduct, 'metadata', metadata);
    },
    /** 计算统计数据 */
    calculateStatistics() {
      this.statisticsData = {
        totalCount: this.production_orderList.length,
        waitingCount: this.production_orderList.filter(item => item.status === '等待生产').length,
        producingCount: this.production_orderList.filter(item => item.status === '生产中').length,
        completedCount: this.production_orderList.filter(item => item.status === '生产完成').length
      };
    },
    /** 获取状态类型 */
    getStatusType(status) {
      if (status === '等待生产') {
        return 'info';
      } else if (status === '生产中') {
        return 'warning';
      } else if (status === '生产完成') {
        return 'success';
      }
      return 'info';
    },
    /** 更新生产单状态 */
    updateProductionOrderStatus() {
      if (!this.productionProductList || this.productionProductList.length === 0) {
        return;
      }

      // 检查是否有产品开始生产
      const hasProductionStarted = this.checkIfProductionStarted();

      // 检查是否所有产品都已完成
      const allProductsCompleted = this.checkIfAllProductsCompleted();

      let newStatus = this.form.status; // 保持当前状态作为默认值

      if (allProductsCompleted) {
        // 所有产品都完成时，状态为'生产完成'
        newStatus = '生产完成';
      } else if (hasProductionStarted) {
        // 有产品开始生产时，状态为'生产中'
        newStatus = '生产中';
      } else {
        // 没有产品开始生产时，状态为'等待生产'
        newStatus = '等待生产';
      }

      // 更新状态（后端会自动处理相关模块状态同步）
      if (this.form.status !== newStatus) {
        this.form.status = newStatus;
        console.log(`生产单状态自动切换为: ${newStatus}`);
      }
    },
    /** 同步更新订单状态为生产完成 */
    async updateOrderStatusToCompleted() {
      if (!this.form.orderCode) {
        console.warn('订单编码不存在，无法同步更新订单状态');
        return;
      }

      try {
        // 调用后端接口同步更新订单状态
        const response = await request({
          url: '/production/production_order/syncOrderStatus',
          method: 'post',
          data: {
            productionOrderId: this.form.id,
            orderCode: this.form.orderCode,
            status: '生产完成'
          }
        });

        console.log(`订单 ${this.form.orderCode} 状态已同步更新为: 生产完成`);
        this.$message.success('生产单已完成，订单状态已同步更新');
      } catch (error) {
        console.error('同步更新订单状态失败:', error);
        this.$message.warning('生产单状态已更新，但订单状态同步失败，请手动处理');
      }
    },
    /** 创建出货单 */
    createShippingOrder(row) {
      if (!row.orderCode) {
        this.$modal.msgError('生产单未关联订单，无法创建出货单');
        return;
      }

      this.$modal.confirm(`确认要为生产单"${row.code}"创建出货单吗？\n将基于关联订单"${row.orderCode}"创建出货单。`).then(async () => {
        this.loading = true;
        try {
          // 首先根据订单编码获取订单ID
          const orderResponse = await request({
            url: '/order/order/getByCode/' + row.orderCode,
            method: 'get'
          });
          const orderId = orderResponse.data.id;

          if (!orderId) {
            throw new Error('未找到关联的订单信息');
          }

          // 调用创建出货单接口
          const response = await request({
            url: '/shipping/shipping_order/createFromOrder/' + orderId,
            method: 'post'
          });
          this.$modal.msgSuccess(response.msg || '出货单创建成功');
          this.getList();
        } catch (error) {
          console.error('创建出货单失败:', error);
          this.$modal.msgError(error.response?.data?.msg || error.msg || '创建出货单失败，请稍后重试');
        } finally {
          this.loading = false;
        }
      }).catch(() => {
        // 用户取消操作
      });
    },
    /** 检查是否有产品开始生产 */
    checkIfProductionStarted() {
      for (let productionProduct of this.productionProductList) {
        const processList = this.getProductionProcessList(productionProduct);
        if (processList && processList.length > 0) {
          for (let i = 0; i < processList.length; i++) {
            const producingQuantity = this.getProcessQuantity(productionProduct, i, 'producing');
            if (producingQuantity > 0) {
              return true; // 有产品正在生产
            }
          }
        }
      }
      return false;
    },
    /** 检查是否所有产品都已完成 */
    checkIfAllProductsCompleted() {
      if (!this.productionProductList || this.productionProductList.length === 0) {
        return false;
      }

      for (let productionProduct of this.productionProductList) {
        const totalQuantity = productionProduct.quantity || 0;
        const completedQuantity = productionProduct.completedQuantity || 0;

        if (totalQuantity > 0 && completedQuantity < totalQuantity) {
          return false; // 还有产品未完成
        }
      }
      return true; // 所有产品都已完成
    },
  }
};
</script>

<style scoped>
/* 生产单产品卡片样式 */
.production-product-card {
  margin-bottom: 20px;
  border: 1px solid #EBEEF5;
  transition: all 0.3s ease;
}

.production-product-card:hover {
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  border-color: #409EFF;
}

.production-product-card .el-card__header {
  background-color: #f0f9ff;
  border-bottom: 1px solid #EBEEF5;
  padding: 15px 20px;
}

.production-product-card .el-card__body {
  padding: 20px;
}

/* 产品头部样式 */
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

/* 生产工序配置样式 */
.production-process-form-item .el-form-item__label {
  color: #409EFF !important;
  font-weight: bold !important;
}

/* 工序流程样式 */
.process-timeline-container {
  width: 100%;
  min-height: 45px;
  border: 1px solid #EBEEF5;
  border-radius: 4px;
  padding: 6px;
  background-color: #fafafa;
}

.process-timeline {
  display: flex;
  flex-direction: column;
  gap: 10px; /* 调整时间轴项之间的间距 */
  padding: 0 10px; /* 为时间轴项添加左右内边距 */
}

.process-timeline-item {
  display: flex;
  align-items: center;
  position: relative;
  padding-left: 20px; /* 为每个工序项添加左侧内边距，使其对齐时间轴 */
}

.process-timeline-item.is-first {
  padding-top: 10px; /* 第一项上方有更多空间 */
}

.process-timeline-item.is-last {
  padding-bottom: 10px; /* 最后一项下方有更多空间 */
}

.process-timeline-item.is-active {
  border-left: 2px solid #409EFF; /* 激活状态左侧边框 */
}

.process-timeline-item.is-completed {
  border-left: 2px solid #67C23A; /* 完成状态左侧边框 */
}

.timeline-node {
  position: absolute;
  left: -10px; /* 将节点定位到时间轴线的左侧 */
  top: 50%;
  transform: translateY(-50%);
  z-index: 1;
}

.timeline-icon {
  width: 20px;
  height: 20px;
  border-radius: 50%;
  background-color: #409EFF;
  color: white;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 12px;
  font-weight: bold;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  transition: all 0.3s ease;
}

/* 工序状态颜色 */
.process-timeline-item.is-active .timeline-icon {
  background-color: #409EFF;
  box-shadow: 0 0 8px rgba(64, 158, 255, 0.4);
}

.process-timeline-item.is-completed .timeline-icon {
  background-color: #67C23A;
  box-shadow: 0 0 8px rgba(103, 194, 58, 0.4);
}

/* 不同工序的颜色主题（基础色调） */
.timeline-icon[data-process="滚扎"] {
  background: linear-gradient(135deg, #8B5CF6, #A78BFA);
}

.timeline-icon[data-process="冲压"] {
  background: linear-gradient(135deg, #EF4444, #F87171);
}

.timeline-icon[data-process="剪板"] {
  background: linear-gradient(135deg, #F59E0B, #FBBF24);
}

.timeline-icon[data-process="折弯"] {
  background: linear-gradient(135deg, #10B981, #34D399);
}

.timeline-icon[data-process="激光切割"] {
  background: linear-gradient(135deg, #3B82F6, #60A5FA);
}

.timeline-icon[data-process="焊接"] {
  background: linear-gradient(135deg, #F97316, #FB923C);
}

.timeline-icon[data-process="喷涂"] {
  background: linear-gradient(135deg, #EC4899, #F472B6);
}

/* 默认颜色（未匹配的工序） */
.timeline-icon:not([data-process]) {
  background: linear-gradient(135deg, #6B7280, #9CA3AF);
}

.timeline-line {
  position: absolute;
  left: -1px; /* 连接线从左侧开始 */
  top: 0;
  bottom: 0;
  width: 1px;
  background-color: #EBEEF5;
  z-index: -1;
}

.timeline-content {
  flex: 1;
  padding: 0 10px; /* 工序内容与时间轴节点之间有间距 */
  min-width: 0; /* 防止内容溢出 */
}

.process-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 8px;
}

.process-title {
  margin: 0;
  font-size: 14px;
  font-weight: bold;
  color: #303133;
  flex: 1;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.process-status-tag {
  margin-left: 10px;
  font-weight: 500;
}

.process-quantities {
  margin-bottom: 10px;
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
  font-size: 12px;
  color: #606266;
}

.quantity-row {
  display: flex;
  gap: 15px;
}

.quantity-item {
  display: flex;
  align-items: center;
}

.quantity-label {
  margin-right: 5px;
}

.quantity-value {
  font-weight: bold;
  color: #409EFF;
}

.quantity-value.producing {
  color: #F56C6C; /* 红色，表示正在生产 */
}

.quantity-value.completed {
  color: #67C23A; /* 绿色，表示已完成 */
}

.quantity-value.delivered {
  color: #E6A23C; /* 橙色，表示已交付 */
}

.quantity-value.pending {
  color: #909399; /* 灰色，表示待交付 */
}

.process-actions {
  display: flex;
  gap: 8px;
  margin-top: 10px;
}

.process-actions .el-button {
  flex: 1;
}

/* 产品规格信息样式 */
.product-spec-form-item .el-form-item__label {
  color: #409EFF !important;
  font-weight: bold !important;
}

.product-spec-container {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  padding: 5px 0;
  min-height: 32px;
}

.spec-tag {
  background-color: #ecf5ff;
  border-color: #d9ecff;
  color: #409EFF;
  font-weight: 500;
  padding: 0 8px;
  height: 24px;
  line-height: 22px;
  border-radius: 4px;
  font-size: 12px;
}

/* 表单项优化 */
.el-form-item {
  margin-bottom: 15px;
}

/* 禁用输入框样式优化 */
.el-input.is-disabled .el-input__inner {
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

/* 响应式设计 */
@media (max-width: 1200px) {
  .product-spec-container {
    gap: 6px;
  }

  .spec-tag {
    font-size: 11px;
    padding: 0 6px;
    height: 22px;
    line-height: 20px;
  }
}

@media (max-width: 768px) {
  .production-product-card {
    margin-bottom: 15px;
  }

  .production-product-card .el-card__body {
    padding: 15px;
  }

  .product-spec-container {
    gap: 4px;
  }

  .spec-tag {
    font-size: 10px;
    padding: 0 4px;
    height: 20px;
    line-height: 18px;
  }

  .process-timeline {
    padding: 0 5px;
  }

  .process-timeline-item {
    padding-left: 15px;
  }

  .timeline-node {
    left: -8px;
  }

  .timeline-line {
    left: -0.5px;
  }

  .process-header {
    flex-direction: column;
    align-items: flex-start;
    gap: 5px;
  }

  .process-title {
    width: 100%;
    text-align: left;
  }

  .process-status-tag {
    margin-left: 0;
  }

  .quantity-row {
    flex-direction: column;
    gap: 5px;
  }

  .quantity-item {
    width: 100%;
    justify-content: space-between;
  }

  .quantity-label {
    margin-right: 0;
  }

  .process-actions {
    flex-direction: column;
    gap: 5px;
  }

  .process-actions .el-button {
    width: 100%;
  }
}

/* 数据统计卡片样式 */
.data-card {
  height: 100px;
  display: flex;
  align-items: center;
  justify-content: space-around;
  background-color: #f5f7fa;
  border-radius: 8px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  transition: all 0.3s ease;
}

.data-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 4px 16px 0 rgba(0, 0, 0, 0.2);
}

.data-card-item {
  display: flex;
  align-items: center;
}

.data-card-icon {
  width: 50px;
  height: 50px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 24px;
  margin-right: 15px;
}

.data-card-icon.blue {
  background-color: #e6f7ff;
  color: #1890ff;
}

.data-card-icon.green {
  background-color: #e1f3d8;
  color: #52c41a;
}

.data-card-icon.orange {
  background-color: #fffbe6;
  color: #faad14;
}

.data-card-icon.purple {
  background-color: #f9f0ff;
  color: #722ed1;
}

.data-card-info {
  display: flex;
  flex-direction: column;
}

.data-card-title {
  font-size: 14px;
  color: #606266;
  margin-bottom: 5px;
}

.data-card-value {
  font-size: 24px;
  font-weight: bold;
  color: #303133;
}

/* 表格视图样式 */
.production-order-code {
  font-size: 16px;
  font-weight: bold;
  color: #409EFF;
}

.info-item {
  display: flex;
  margin-bottom: 5px;
}

.info-item .label {
  font-size: 14px;
  color: #909399;
  margin-right: 10px;
}

.info-item .value {
  font-size: 14px;
  color: #303133;
  font-weight: 500;
}

.date-value {
  font-size: 14px;
  color: #606266;
}

.table-operation-buttons {
  display: flex;
  gap: 8px;
  flex-wrap: wrap;
}

.table-operation-buttons .el-button {
  margin: 0;
}

/* 卡片视图样式 */
.production-order-card-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 20px;
  margin-top: 20px;
}

.production-order-card {
  cursor: pointer;
  transition: all 0.3s ease;
  border: 1px solid #EBEEF5;
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.production-order-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 4px 16px 0 rgba(0, 0, 0, 0.2);
  border-color: #409EFF;
}

.production-order-card .el-card__header {
  background-color: #f0f9ff;
  border-bottom: 1px solid #EBEEF5;
  padding: 15px 20px;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.production-order-card .el-card__body {
  padding: 20px;
}

.production-order-card-code {
  font-size: 18px;
  font-weight: bold;
  color: #303133;
  margin-right: 10px;
}

.production-order-card-status {
  font-size: 14px;
  font-weight: 500;
}

.production-order-card-section {
  margin-bottom: 15px;
}

.section-title {
  font-size: 15px;
  font-weight: bold;
  color: #303133;
  margin-bottom: 10px;
  display: flex;
  align-items: center;
}

.section-title .el-icon {
  margin-right: 8px;
  font-size: 18px;
  color: #409EFF;
}

.card-operation-buttons {
  display: flex;
  gap: 8px;
  justify-content: flex-end;
  flex-wrap: wrap;
}

.card-operation-buttons .el-button {
  flex: none;
  margin: 0;
}
</style>
