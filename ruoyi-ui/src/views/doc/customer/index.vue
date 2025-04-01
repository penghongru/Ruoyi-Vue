<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="120px">
      <el-form-item label="名称" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="请输入名称"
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
      <el-form-item label="咨询产品" prop="productName">
        <el-input
          v-model="queryParams.productName"
          placeholder="请输入咨询产品"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="店铺" prop="storeName">
        <el-input
          v-model="queryParams.storeName"
          placeholder="请输入店铺"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="旺旺" prop="wangName">
        <el-input
          v-model="queryParams.wangName"
          placeholder="请输入旺旺"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="单号" prop="orderNo">
        <el-input
          v-model="queryParams.orderNo"
          placeholder="请输入单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="交易状态" prop="dealStatus">
        <el-select v-model="queryParams.dealStatus" placeholder="请选择交易状态" clearable>
          <el-option
            v-for="dict in dict.type.cw_customer_deal_status"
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
          v-hasPermi="['business:customer:add']"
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
          v-hasPermi="['business:customer:edit']"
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
          v-hasPermi="['business:customer:remove']"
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
          v-hasPermi="['business:customer:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="customerList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="编号" align="center" prop="id"/>
      <el-table-column label="名称" align="center" prop="name"/>
      <el-table-column label="电话" align="center" prop="phone"/>
      <el-table-column label="地址" align="center" prop="address"/>
      <el-table-column label="咨询产品" align="center" prop="productName">
        <template slot-scope="scope">
          <el-link type="primary" :underline="false" @click.native.stop="handleViewProduct(scope.row)"
                   v-if="scope.row.productId">
            {{ scope.row.productName }}
          </el-link>
          <span v-else>{{ scope.row.productName }}</span>
        </template>
      </el-table-column>
      <el-table-column label="店铺" align="center" prop="storeName"/>
      <el-table-column label="旺旺" align="center" prop="wangName"/>
      <el-table-column label="单号" align="center" prop="orderNo"/>
      <el-table-column label="交易状态" align="center" prop="dealStatus">
        <template slot-scope="scope">
          <!-- 交易状态下拉菜单 -->
          <el-dropdown @command="(command) => handleStatusChange(command, scope.row)" trigger="click">
            <span class="el-dropdown-link">
              <!-- 保留原有的标签样式 -->
              <el-tag v-if="scope.row.dealStatus === '已成交'" type="success">
                {{ scope.row.dealStatus }}
              </el-tag>
              <el-tag v-else-if="scope.row.dealStatus === '未成交'" type="warning">
                {{ scope.row.dealStatus }}
              </el-tag>
              <el-tag v-else-if="scope.row.dealStatus === '跟进中'" type="warning">
                {{ scope.row.dealStatus }}
              </el-tag>
              <el-tag v-else-if="scope.row.dealStatus === '重点客户'" type="danger">
                {{ scope.row.dealStatus }}
              </el-tag>
              <el-tag v-else type="info">
                {{ scope.row.dealStatus }}
              </el-tag>
              <i class="el-icon-arrow-down el-icon--right"></i>
            </span>
            <el-dropdown-menu slot="dropdown">
              <el-dropdown-item
                v-for="dict in dict.type.cw_customer_deal_status"
                :key="dict.value"
                :command="dict.value">
                {{ dict.label }}
              </el-dropdown-item>
            </el-dropdown-menu>
          </el-dropdown>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark"/>
      <el-table-column label="操作" align="center" width="280">
        <template slot-scope="scope">
          <el-dropdown trigger="click" @command="(command) => handleRecordOperation(command, scope.row)">
            <el-button type="primary" plain size="mini" icon="el-icon-notebook-1">
              客户记录<i class="el-icon-arrow-down el-icon--right"></i>
            </el-button>
            <el-dropdown-menu slot="dropdown">
              <el-dropdown-item command="showFollow">
                <i class="el-icon-document"></i> 查看跟进记录
                <el-badge :value="scope.row.followCount || 0" :hidden="!scope.row.followCount" class="record-badge"
                          type="primary"/>
              </el-dropdown-item>
              <el-dropdown-item command="showAfter">
                <i class="el-icon-service"></i> 查看售后记录
                <el-badge :value="scope.row.afterCount || 0" :hidden="!scope.row.afterCount" class="record-badge"
                          type="success"/>
              </el-dropdown-item>
              <el-dropdown-item command="showRefund">
                <i class="el-icon-phone-outline"></i> 查看回访记录
                <el-badge :value="scope.row.refundCount || 0" :hidden="!scope.row.refundCount" class="record-badge"
                          type="warning"/>
              </el-dropdown-item>
              <el-dropdown-item command="addRecord" divided>
                <i class="el-icon-plus"></i> 添加记录
              </el-dropdown-item>
            </el-dropdown-menu>
          </el-dropdown>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['business:customer:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['business:customer:remove']"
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

    <!-- 快速添加记录对话框 -->
    <el-dialog :title="'为 ' + quickRecordForm.customerName + ' 添加记录'" :visible.sync="quickRecordDialogVisible"
               width="60vw" append-to-body>
      <el-tabs v-model="activeRecordTab" type="card">
        <el-tab-pane label="跟进记录" name="follow">
          <el-form ref="quickFollowForm" :model="quickRecordForm.follow" :rules="quickRecordRules" label-width="100px">
            <el-form-item label="跟进时间" prop="followDate">
              <el-date-picker clearable
                              v-model="quickRecordForm.follow.followDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择跟进时间">
              </el-date-picker>
            </el-form-item>
            <el-form-item label="标题" prop="title">
              <el-input v-model="quickRecordForm.follow.title" placeholder="请输入标题"/>
            </el-form-item>
            <el-form-item label="跟进内容" prop="content">
              <editor v-model="quickRecordForm.follow.content" :min-height="192"
                      :options="{theme: 'snow', placeholder: '请输入跟进内容...'}"/>
            </el-form-item>
            <el-form-item label="负责人" prop="chargeId">
              <div @click="selectUser(quickRecordForm.follow)">
                <el-input v-model="quickRecordForm.follow.chargeName" placeholder="请选择负责人" readonly>
                  <el-button slot="append" icon="el-icon-user"></el-button>
                </el-input>
              </div>
            </el-form-item>
            <el-form-item label="状态" prop="status">
              <el-select v-model="quickRecordForm.follow.status" placeholder="请选择状态">
                <el-option
                  v-for="dict in dict.type.cw_customer_follow_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                >
                  <span :style="{color: getStatusColor('follow', dict.value)}">{{ dict.label }}</span>
                </el-option>
              </el-select>
            </el-form-item>
          </el-form>
        </el-tab-pane>
        <el-tab-pane label="售后记录" name="after">
          <el-form ref="quickAfterForm" :model="quickRecordForm.after" :rules="quickRecordRules" label-width="100px">
            <el-form-item label="售后时间" prop="afterDate">
              <el-date-picker clearable
                              v-model="quickRecordForm.after.afterDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择售后时间">
              </el-date-picker>
            </el-form-item>
            <el-form-item label="标题" prop="title">
              <el-input v-model="quickRecordForm.after.title" placeholder="请输入标题"/>
            </el-form-item>
            <el-form-item label="售后内容" prop="content">
              <editor v-model="quickRecordForm.after.content" :min-height="192"
                      :options="{theme: 'snow', placeholder: '请输入售后内容...'}"/>
            </el-form-item>
            <el-form-item label="负责人" prop="chargeId">
              <div @click="selectUser(quickRecordForm.after)">
                <el-input v-model="quickRecordForm.after.chargeName" placeholder="请选择负责人" readonly>
                  <el-button slot="append" icon="el-icon-user"></el-button>
                </el-input>
              </div>
            </el-form-item>
            <el-form-item label="状态" prop="status">
              <el-select v-model="quickRecordForm.after.status" placeholder="请选择状态">
                <el-option
                  v-for="dict in dict.type.cw_customer_after_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                >
                  <span :style="{color: getStatusColor('after', dict.value)}">{{ dict.label }}</span>
                </el-option>
              </el-select>
            </el-form-item>
          </el-form>
        </el-tab-pane>
        <el-tab-pane label="回访记录" name="refund">
          <el-form ref="quickRefundForm" :model="quickRecordForm.refund" :rules="quickRecordRules" label-width="100px">
            <el-form-item label="回访时间" prop="refundDate">
              <el-date-picker clearable
                              v-model="quickRecordForm.refund.refundDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择回访时间">
              </el-date-picker>
            </el-form-item>
            <el-form-item label="标题" prop="title">
              <el-input v-model="quickRecordForm.refund.title" placeholder="请输入标题"/>
            </el-form-item>
            <el-form-item label="回访内容" prop="content">
              <editor v-model="quickRecordForm.refund.content" :min-height="192"
                      :options="{theme: 'snow', placeholder: '请输入回访内容...'}"/>
            </el-form-item>
            <el-form-item label="负责人" prop="chargeId">
              <div @click="selectUser(quickRecordForm.refund)">
                <el-input v-model="quickRecordForm.refund.chargeName" placeholder="请选择负责人" readonly>
                  <el-button slot="append" icon="el-icon-user"></el-button>
                </el-input>
              </div>
            </el-form-item>
            <el-form-item label="状态" prop="status">
              <el-select v-model="quickRecordForm.refund.status" placeholder="请选择状态">
                <el-option
                  v-for="dict in dict.type.cw_customer_refund_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                >
                  <span :style="{color: getStatusColor('refund', dict.value)}">{{ dict.label }}</span>
                </el-option>
              </el-select>
            </el-form-item>
          </el-form>
        </el-tab-pane>
      </el-tabs>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitQuickRecord">确 定</el-button>
        <el-button @click="quickRecordDialogVisible = false">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 添加或修改客户对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="名称" prop="name">
              <el-input v-model="form.name" placeholder="请输入名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="电话" prop="phone">
              <el-input v-model="form.phone" placeholder="请输入电话"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="地址" prop="address">
              <el-input v-model="form.address" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="咨询产品" prop="productId">
              <div @click="selectProduct(form)">
                <el-input v-model="form.productName" placeholder="请选择产品" readonly/>
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="店铺" prop="storeName">
              <el-input v-model="form.storeName" placeholder="请输入店铺"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="旺旺" prop="wangName">
              <el-input v-model="form.wangName" placeholder="请输入旺旺"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="单号" prop="orderNo">
              <el-input v-model="form.orderNo" placeholder="请输入单号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="交易状态" prop="dealStatus">
              <el-select v-model="form.dealStatus" placeholder="请选择交易状态">
                <el-option
                  v-for="dict in dict.type.cw_customer_deal_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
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
    <product-single-select ref="productSelector"/>
    <customer-after-display ref="customerAfterDisplay"/>
    <customer-follow-display ref="customerFollowDisplay"/>
    <customer-refund-display ref="customerRefundDisplay"/>
    <user-single-select ref="userSelector"/>
    <!-- 添加产品详情弹窗 -->
    <el-dialog :title="'产品详情 - ' + productDetail.name" :visible.sync="productDialog.open" width="70%"
               append-to-body>
      <div v-loading="productDialog.loading">
        <!-- 基本信息 -->
        <div class="detail-section">
          <div class="section-header">
            <i class="el-icon-info"></i>
            <span>基本信息</span>
          </div>
          <el-row :gutter="20">
            <el-col :span="24">
              <div class="detail-item">
                <div class="detail-label">产品名称</div>
                <div class="detail-content">{{ productDetail.name || '无' }}</div>
              </div>
            </el-col>
          </el-row>
        </div>

        <!-- 规格模板 -->
        <div class="detail-section">
          <div class="section-header">
            <i class="el-icon-set-up"></i>
            <span>规格模板</span>
          </div>
          <div
            v-if="productDetail.specModal && productDetail.parsedSpecModal && productDetail.parsedSpecModal.params && productDetail.parsedSpecModal.params.length > 0"
            class="spec-container">
            <!-- 规格参数部分 -->
            <div class="spec-params-section">
              <div class="section-subtitle">规格参数：</div>
              <div class="spec-tags-wrapper">
                <el-tag
                  v-for="(spec, index) in productDetail.parsedSpecModal.params"
                  :key="index"
                  :style="{ backgroundColor: getRandomLightColor(spec) }"
                  class="spec-tag">
                  {{ spec }}
                </el-tag>
              </div>
            </div>

            <!-- 特殊字段部分 -->
            <div class="special-fields-section"
                 v-if="productDetail.parsedSpecModal.priceField || productDetail.parsedSpecModal.weightField || productDetail.parsedSpecModal.volumeField">
              <div class="section-subtitle">特殊字段：</div>
              <div class="special-fields">
                <div v-if="productDetail.parsedSpecModal.priceField" class="special-field">
                  <span class="field-label">价格字段:</span>
                  <el-tag type="success" size="small">{{ productDetail.parsedSpecModal.priceField }}</el-tag>
                </div>
                <div v-if="productDetail.parsedSpecModal.weightField" class="special-field">
                  <span class="field-label">重量字段:</span>
                  <el-tag type="warning" size="small">{{ productDetail.parsedSpecModal.weightField }}</el-tag>
                </div>
                <div v-if="productDetail.parsedSpecModal.volumeField" class="special-field">
                  <span class="field-label">体积字段:</span>
                  <el-tag type="info" size="small">{{ productDetail.parsedSpecModal.volumeField }}</el-tag>
                </div>
              </div>
            </div>
          </div>

          <!-- 兼容旧的数据结构 -->
          <div
            v-else-if="productDetail.specModal && (Array.isArray(productDetail.specModal) && productDetail.specModal.length > 0)"
            class="product-spec-list">
            <el-tag
              v-for="(spec, index) in productDetail.specModal"
              :key="index"
              :style="{ backgroundColor: getRandomLightColor(spec) }"
              class="spec-tag">
              {{ spec }}
            </el-tag>
          </div>
          <el-empty v-else description="暂无规格模板" :image-size="80"></el-empty>
        </div>

        <!-- 运算公式 -->
        <div class="detail-section">
          <div class="section-header">
            <i class="el-icon-s-operation"></i>
            <span>运算公式</span>
          </div>
          <div v-if="isJsonFormula(productDetail.operationFormula)" class="formula-container">
            <div v-for="(formula, index) in parsedFormulas" :key="index" class="formula-item">
              <div class="formula-header">
                <el-tag type="primary" size="medium">{{ formula.name || '公式 ' + (index + 1) }}</el-tag>
                <span class="formula-desc" v-if="formula.description">{{ formula.description }}</span>
              </div>
              <div class="formula-expression">{{ formula.expression }}</div>
            </div>
          </div>
          <div v-else-if="productDetail.operationFormula" class="formula-text">
            {{ productDetail.operationFormula }}
          </div>
          <el-empty v-else description="暂无运算公式" :image-size="80"></el-empty>
        </div>

        <!-- 产品规格列表 -->
        <div class="detail-section">
          <div class="section-header">
            <i class="el-icon-receiving"></i>
            <span>产品规格</span>
          </div>
          <template v-if="productDetail.productSpecList && productDetail.productSpecList.length > 0">
            <el-table :data="productDetail.productSpecList" border style="width: 100%" max-height="300">
              <el-table-column prop="name" label="规格名称" min-width="120"></el-table-column>
              <el-table-column
                v-for="(spec, index) in productDetail.parsedSpecModal && productDetail.parsedSpecModal.params ? productDetail.parsedSpecModal.params : productDetail.specModal"
                :key="index"
                :prop="'settleList.' + spec"
                :label="spec"
                min-width="120">
                <template slot-scope="scope">
                  {{ getSpecValue(scope.row, spec) }}
                </template>
              </el-table-column>
            </el-table>
          </template>
          <el-empty v-else description="暂无产品规格" :image-size="80"></el-empty>
        </div>

        <!-- 备注信息 -->
        <div class="detail-section">
          <div class="section-header">
            <i class="el-icon-document"></i>
            <span>备注信息</span>
          </div>
          <div class="remark-container">
            {{ productDetail.remark || '无' }}
          </div>
        </div>

        <!-- 其他信息 -->
        <div class="detail-section">
          <div class="section-header">
            <i class="el-icon-more"></i>
            <span>其他信息</span>
          </div>
          <el-row :gutter="20">
            <el-col :span="6">
              <div class="detail-item">
                <div class="detail-label">创建人</div>
                <div class="detail-content">{{ productDetail.createBy || '无' }}</div>
              </div>
            </el-col>
            <el-col :span="6">
              <div class="detail-item">
                <div class="detail-label">创建时间</div>
                <div class="detail-content">{{ productDetail.createTime || '无' }}</div>
              </div>
            </el-col>
            <el-col :span="6">
              <div class="detail-item">
                <div class="detail-label">修改人</div>
                <div class="detail-content">{{ productDetail.updateBy || '无' }}</div>
              </div>
            </el-col>
            <el-col :span="6">
              <div class="detail-item">
                <div class="detail-label">修改时间</div>
                <div class="detail-content">{{ productDetail.updateTime || '无' }}</div>
              </div>
            </el-col>
          </el-row>
        </div>
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button @click="productDialog.open = false">关 闭</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {listCustomer, getCustomer, delCustomer, addCustomer, updateCustomer, exportCustomer} from "@/api/doc/customer";
import {addCustomer_follow as addFollow} from "@/api/doc/customer_follow";
import {addCustomer_after as addAfter} from "@/api/doc/customer_after";
import {addCustomer_refund as addRefund} from "@/api/doc/customer_refund";
import {getProduct} from "@/api/doc/product";
import customerFollowDisplay from '@/views/doc/customer_follow/customer_follow_display';
import customerAfterDisplay from '@/views/doc/customer_after/customer_after_display';
import customerRefundDisplay from '@/views/doc/customer_refund/customer_refund_display';
import {parseTime} from '@/utils/ruoyi';
import DictDataEdit from "@/views/system/dict/dict-data-edit.vue";
import UserSingleSelect from "@/views/system/user/user-single-select.vue";
import ProductSingleSelect from "@/views/doc/product/product-single-select.vue";
import Editor from "@/components/Editor";

export default {
  name: "Customer",
  components: {
    ProductSingleSelect,
    customerFollowDisplay,
    customerAfterDisplay,
    customerRefundDisplay,
    UserSingleSelect,
    DictDataEdit,
    Editor
  },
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
  dicts: ['cw_customer_deal_status', 'cw_customer_follow_status', 'cw_customer_after_status', 'cw_customer_refund_status'],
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
      // 客户表格数据
      customerList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        name: null,
        phone: null,
        address: null,
        productId: null,
        productName: null,
        storeName: null,
        wangName: null,
        orderNo: null,
        dealStatus: null,
        statusRemark: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {},
      // 快速添加记录相关
      quickRecordDialogVisible: false,
      activeRecordTab: 'follow',
      quickRecordForm: {
        customerName: '',
        follow: {
          followDate: '',
          title: '',
          content: '',
          status: '',
          chargeId: null,
          chargeName: ''
        },
        after: {
          afterDate: '',
          title: '',
          content: '',
          status: '',
          chargeId: null,
          chargeName: ''
        },
        refund: {
          refundDate: '',
          title: '',
          content: '',
          status: '',
          chargeId: null,
          chargeName: ''
        },
      },
      quickRecordRules: {},
      currentCustomerId: null,
      // 产品详情对话框
      productDialog: {
        open: false,
        loading: false
      },
      // 产品详情
      productDetail: {
        id: null,
        name: '',
        specModal: [],
        remark: '',
        createBy: '',
        createTime: '',
        updateBy: '',
        updateTime: ''
      }
    };
  },
  created() {
    this.getList();
    this.initQuickRecordRules();
  },
  methods: {
    displayCustomerRefund(customerId) {
      this.$refs.customerRefundDisplay.display(customerId);
    },
    displayCustomerFollow(customerId) {
      this.$refs.customerFollowDisplay.display(customerId);
    },
    displayCustomerAfter(customerId) {
      this.$refs.customerAfterDisplay.display(customerId);
    },
    selectProduct(data) {
      this.$refs.productSelector.startSelect(res => {
        data.productId = res.id;
        data.productName = res.name;
      })
    },
    // 选择负责人
    selectUser(data) {
      this.$refs.userSelector.startSelectUser(res => {
        data.chargeId = res.userId;
        data.chargeName = res.nickName;
      })
    },
    /** 查询客户列表 */
    getList() {
      this.loading = true;
      listCustomer(this.queryParams).then(response => {
        this.customerList = response.rows;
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
        name: null,
        phone: null,
        address: null,
        productId: null,
        productName: null,
        storeName: null,
        wangName: null,
        orderNo: null,
        dealStatus: null,
        statusRemark: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
        remark: null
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
      this.title = "添加客户";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getCustomer(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改客户";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateCustomer(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addCustomer(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除客户编号为"' + ids + '"的数据项？').then(function () {
        return delCustomer(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/customer/export', {
        ...this.queryParams
      }, `customer_${new Date().getTime()}.xlsx`)
    },
    handleRecordOperation(command, row) {
      this.currentCustomerId = row.id;
      switch (command) {
        case 'showFollow':
          this.$refs.customerFollowDisplay.display(row.id, row.name);
          break;
        case 'showAfter':
          this.$refs.customerAfterDisplay.display(row.id, row.name);
          break;
        case 'showRefund':
          this.$refs.customerRefundDisplay.display(row.id, row.name);
          break;
        case 'addRecord':
          this.activeRecordTab = 'follow';
          this.resetQuickRecordForm();
          this.quickRecordForm.customerId = row.id;
          this.quickRecordForm.customerName = row.name;
          this.quickRecordDialogVisible = true;
          break;
      }
    },
    initQuickRecordRules() {
      // 初始化快速添加记录的表单规则
      this.quickRecordRules = {
        follow: {
          followDate: [{required: true, message: '请选择跟进时间', trigger: 'change'}],
          title: [{required: true, message: '请输入标题', trigger: 'blur'}],
          content: [{required: true, message: '请输入跟进内容', trigger: 'blur'}],
          status: [{required: true, message: '请选择状态', trigger: 'change'}],
          chargeId: [{required: true, message: '请选择负责人', trigger: 'change'}],
        },
        after: {
          afterDate: [{required: true, message: '请选择售后时间', trigger: 'change'}],
          title: [{required: true, message: '请输入标题', trigger: 'blur'}],
          content: [{required: true, message: '请输入售后内容', trigger: 'blur'}],
          status: [{required: true, message: '请选择状态', trigger: 'change'}],
          chargeId: [{required: true, message: '请选择负责人', trigger: 'change'}],
        },
        refund: {
          refundDate: [{required: true, message: '请选择回访时间', trigger: 'change'}],
          title: [{required: true, message: '请输入标题', trigger: 'blur'}],
          content: [{required: true, message: '请输入回访内容', trigger: 'blur'}],
          status: [{required: true, message: '请选择状态', trigger: 'change'}],
          chargeId: [{required: true, message: '请选择负责人', trigger: 'change'}],
        },
      };
    },
    // 首字母大写
    capitalizeFirstLetter(string) {
      return string.charAt(0).toUpperCase() + string.slice(1);
    },
    // 根据记录类型和状态值获取对应的颜色
    getStatusColor(recordType, value) {
      // 默认颜色
      if (!value) return '#606266';

      // 跟进记录状态颜色
      if (recordType === 'follow') {
        switch (value) {
          case '0':
            return '#909399'; // 灰色 - 未处理
          case '1':
            return '#409EFF'; // 蓝色 - 跟进中
          case '2':
            return '#67C23A'; // 绿色 - 已成交
          case '3':
            return '#E6A23C'; // 黄色 - 已流失
          case '4':
            return '#F56C6C'; // 红色 - 重点客户
          default:
            return '#606266';  // 默认
        }
      }

      // 售后记录状态颜色
      if (recordType === 'after') {
        switch (value) {
          case '0':
            return '#909399'; // 灰色 - 未处理
          case '1':
            return '#409EFF'; // 蓝色 - 处理中
          case '2':
            return '#67C23A'; // 绿色 - 已解决
          case '3':
            return '#F56C6C'; // 红色 - 未解决
          default:
            return '#606266';  // 默认
        }
      }

      // 回访记录状态颜色
      if (recordType === 'refund') {
        switch (value) {
          case '0':
            return '#909399'; // 灰色 - 未回访
          case '1':
            return '#409EFF'; // 蓝色 - 已回访
          case '2':
            return '#67C23A'; // 绿色 - 满意
          case '3':
            return '#E6A23C'; // 黄色 - 一般
          case '4':
            return '#F56C6C'; // 红色 - 不满意
          default:
            return '#606266';  // 默认
        }
      }

      return '#606266'; // 默认颜色
    },
    // 重置快速记录表单
    resetQuickRecordForm() {
      const today = parseTime(new Date(), '{y}-{m}-{d}');
      this.quickRecordForm = {
        customerId: null,
        customerName: '',
        follow: {
          followDate: today,
          title: '',
          content: '',
          status: '',
          chargeId: null,
          chargeName: ''
        },
        after: {
          afterDate: today,
          title: '',
          content: '',
          status: '',
          chargeId: null,
          chargeName: ''
        },
        refund: {
          refundDate: today,
          title: '',
          content: '',
          status: '',
          chargeId: null,
          chargeName: ''
        }
      };

      // 确保富文本编辑器内容被重置
      this.$nextTick(() => {
        if (this.$refs.quickFollowForm) {
          this.$refs.quickFollowForm.resetFields();
        }
        if (this.$refs.quickAfterForm) {
          this.$refs.quickAfterForm.resetFields();
        }
        if (this.$refs.quickRefundForm) {
          this.$refs.quickRefundForm.resetFields();
        }
      });
    },
    // 提交快速记录
    submitQuickRecord() {
      const recordType = this.activeRecordTab;
      this.$refs[`quick${this.capitalizeFirstLetter(recordType)}Form`].validate(valid => {
        if (valid) {
          const formData = this.quickRecordForm[recordType];
          formData.customerId = this.quickRecordForm.customerId;

          // 根据记录类型选择对应的API方法
          if (recordType === 'follow') {
            addFollow(formData).then(response => {
              this.$modal.msgSuccess('添加成功');
              this.quickRecordDialogVisible = false;
              // 刷新列表
              this.getList();
              // 刷新跟进记录列表（如果已打开）
              if (this.$refs.customerFollowDisplay && this.$refs.customerFollowDisplay.dialog.open) {
                this.$refs.customerFollowDisplay.getList();
              }
            });
          } else if (recordType === 'after') {
            addAfter(formData).then(response => {
              this.$modal.msgSuccess('添加成功');
              this.quickRecordDialogVisible = false;
              // 刷新列表
              this.getList();
              // 刷新售后记录列表（如果已打开）
              if (this.$refs.customerAfterDisplay && this.$refs.customerAfterDisplay.dialog.open) {
                this.$refs.customerAfterDisplay.getList();
              }
            });
          } else if (recordType === 'refund') {
            addRefund(formData).then(response => {
              this.$modal.msgSuccess('添加成功');
              this.quickRecordDialogVisible = false;
              // 刷新列表
              this.getList();
              // 刷新回访记录列表（如果已打开）
              if (this.$refs.customerRefundDisplay && this.$refs.customerRefundDisplay.dialog.open) {
                this.$refs.customerRefundDisplay.getList();
              }
            });
          }
        }
      });
    },
    // 获取交易状态对应的标签类型
    getDealStatusType(status) {
      // 添加调试日志
      console.log("当前状态值:", status, "类型:", typeof status);

      // 确保状态值是字符串类型
      const statusStr = String(status);

      // 根据不同状态返回不同的标签类型
      switch (statusStr) {
        case '0':
          return 'info';     // 灰色
        case '1':
          return 'warning';  // 黄色 - 未成交
        case '2':
          return 'success';  // 绿色 - 已成交
        case '3':
          return 'warning';  // 黄色 - 未成交
        case '4':
          return 'danger';   // 红色
        default:
          console.log("未匹配到状态:", statusStr);
          return 'info';     // 默认灰色
      }
    },
    // 获取交易状态文本
    getDealStatusText(status) {
      if (this.dict.type.cw_customer_deal_status) {
        const found = this.dict.type.cw_customer_deal_status.find(dict => dict.value === status);
        if (found) {
          return found.label;
        }
      }
      return status;
    },
    // 查看产品详情
    handleViewProduct(row) {
      if (!row.productId) {
        return;
      }
      this.productDialog.open = true;
      this.productDialog.loading = true;

      getProduct(row.productId).then(response => {
        this.productDetail = response.data;

        // 解析规格模板JSON字符串
        if (this.productDetail.specModal && typeof this.productDetail.specModal === 'string') {
          try {
            // 尝试解析为新的数据结构（对象格式）
            const parsedData = JSON.parse(this.productDetail.specModal);

            // 检查是否为新格式（含params字段的对象）
            if (parsedData && typeof parsedData === 'object' && !Array.isArray(parsedData) && parsedData.params) {
              this.productDetail.parsedSpecModal = parsedData;
              this.productDetail.specModal = parsedData.params; // 兼容旧代码
            }
            // 处理旧格式（数组格式）
            else if (Array.isArray(parsedData)) {
              this.productDetail.specModal = parsedData;
              // 创建新格式的对象
              this.productDetail.parsedSpecModal = {
                params: parsedData,
                priceField: parsedData.length > 0 ? parsedData[0] : '',
                weightField: '',
                volumeField: ''
              };
            } else {
              this.productDetail.specModal = [];
              this.productDetail.parsedSpecModal = {params: []};
            }
          } catch (e) {
            console.error('解析规格模板JSON失败:', e);
            this.productDetail.specModal = [];
            this.productDetail.parsedSpecModal = {params: []};
          }
        } else if (!this.productDetail.specModal) {
          this.productDetail.specModal = [];
          this.productDetail.parsedSpecModal = {params: []};
        }

        // 处理产品规格列表
        if (this.productDetail.productSpecList && this.productDetail.productSpecList.length > 0) {
          this.productDetail.productSpecList.forEach(spec => {
            // 如果settle是字符串，解析为对象
            if (spec.settle && typeof spec.settle === 'string') {
              try {
                spec.settleList = JSON.parse(spec.settle);
              } catch (e) {
                console.error('解析产品规格settle JSON失败:', e);
                spec.settleList = {};
              }
            } else if (!spec.settle) {
              spec.settleList = {};
            }
          });
        } else {
          this.productDetail.productSpecList = [];
        }

        this.productDialog.loading = false;
      }).catch(error => {
        console.error('获取产品详情失败:', error);
        this.productDialog.loading = false;
        this.$modal.msgError('获取产品详情失败');
      });
    },
    // 生成随机浅色背景颜色
    getRandomLightColor(seed) {
      // 使用固定种子确保同一规格名称始终生成相同颜色
      const hash = this.hashCode(seed);
      const h = hash % 360; // 色相 (0-360)
      const s = 70; // 饱和度 (0-100)
      const l = 85; // 亮度 (0-100)
      return `hsl(${h}, ${s}%, ${l}%)`;
    },
    // 简单的字符串散列函数
    hashCode(str) {
      let hash = 0;
      for (let i = 0; i < str.length; i++) {
        hash = ((hash << 5) - hash) + str.charCodeAt(i);
        hash = hash & hash; // 转换为32位整数
      }
      return Math.abs(hash);
    },
    // 判断是否为JSON格式的公式
    isJsonFormula(formula) {
      if (!formula) return false;
      try {
        const parsed = JSON.parse(formula);
        return Array.isArray(parsed);
      } catch (e) {
        return false;
      }
    },
    // 获取规格值
    getSpecValue(row, specName) {
      if (!row || !specName) return '';

      if (row.settleList && typeof row.settleList === 'object') {
        return row.settleList[specName] || '';
      } else if (row.settle && typeof row.settle === 'string') {
        try {
          const settleObj = JSON.parse(row.settle);
          return settleObj[specName] || '';
        } catch (e) {
          return '';
        }
      }
      return '';
    },
    // 处理交易状态变化
    handleStatusChange(status, row) {
      if (status === row.dealStatus) {
        return;
      }

      // 查找状态标签
      const statusDict = this.dict.type.cw_customer_deal_status.find(item => item.value === status);
      const statusLabel = statusDict ? statusDict.label : status;

      this.$modal.confirm('确认要将客户 "' + row.name + '" 的交易状态修改为 "' + statusLabel + '" 吗？').then(() => {
        // 构造包含必要字段的更新对象
        const data = {
          id: row.id,
          dealStatus: status,  // 确保使用状态编码而不是文本
          name: row.name,      // 添加必要字段
          version: row.version // 添加版本号以防止并发修改问题
        };

        this.loading = true;
        updateCustomer(data).then(response => {
          this.$modal.msgSuccess("状态修改成功");
          // 刷新整行数据，确保状态显示正确
          this.getList();
        }).catch(error => {
          console.error('更新交易状态失败:', error);
          this.$modal.msgError("更新交易状态失败: " + (error.message || "服务器错误"));
        }).finally(() => {
          this.loading = false;
        });
      }).catch(() => {
      });
    },
  },
  computed: {
    parsedFormulas() {
      if (!this.productDetail.operationFormula) return [];
      try {
        const formulas = JSON.parse(this.productDetail.operationFormula);
        return Array.isArray(formulas) ? formulas : [];
      } catch (e) {
        console.error('解析运算公式JSON失败:', e);
        return [];
      }
    }
  }
};
</script>

<style scoped>
.record-badge {
  margin-left: 10px;
}

/* 富文本编辑器样式 */
/deep/ .ql-container {
  min-height: 192px;
  max-height: 400px;
  overflow-y: auto;
}

/deep/ .ql-editor {
  min-height: 192px;
}

/deep/ .ql-toolbar.ql-snow {
  border: 1px solid #DCDFE6;
  border-bottom: none;
  border-top-left-radius: 4px;
  border-top-right-radius: 4px;
}

/deep/ .ql-container.ql-snow {
  border: 1px solid #DCDFE6;
  border-bottom-left-radius: 4px;
  border-bottom-right-radius: 4px;
}

/* 产品详情样式 */
.product-spec-list {
  margin: 10px 0;
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.spec-tag {
  margin-right: 8px;
  margin-bottom: 8px;
  padding: 6px 12px;
  border-radius: 4px;
  font-weight: normal;
  font-size: 13px;
  color: #606266;
  border: none;
}

.formula-container {
  margin: 10px 0;
}

.formula-item {
  background-color: #f8f8f8;
  border-radius: 4px;
  padding: 10px 15px;
  margin-bottom: 10px;
}

.formula-header {
  display: flex;
  align-items: center;
  margin-bottom: 8px;
}

.formula-desc {
  margin-left: 10px;
  color: #909399;
  font-size: 13px;
}

.formula-expression {
  padding: 8px 12px;
  background-color: #fff;
  border-radius: 4px;
  border: 1px solid #ebeef5;
  font-family: monospace;
}

.formula-text {
  padding: 10px;
  background-color: #f8f8f8;
  border-radius: 4px;
  font-family: monospace;
}

.remark-container {
  padding: 10px;
  background-color: #f8f8f8;
  border-radius: 4px;
  min-height: 50px;
}

/* 产品详情弹窗样式 */
.detail-section {
  margin-bottom: 20px;
  background-color: #ffffff;
  border-radius: 4px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
}

.section-header {
  padding: 12px 15px;
  border-bottom: 1px solid #ebeef5;
  display: flex;
  align-items: center;
  font-weight: bold;
  font-size: 14px;
  color: #409EFF;
}

.section-header i {
  margin-right: 8px;
}

.detail-item {
  padding: 12px 15px;
}

.detail-label {
  color: #606266;
  font-size: 13px;
  margin-bottom: 4px;
}

.detail-content {
  color: #303133;
  font-size: 14px;
  word-break: break-all;
}

.product-spec-list {
  padding: 15px;
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.spec-tag {
  margin-right: 8px;
  margin-bottom: 8px;
  padding: 6px 12px;
  border-radius: 4px;
  font-weight: normal;
  font-size: 13px;
  color: #606266;
  border: none;
}

.formula-container {
  padding: 15px;
}

.formula-item {
  background-color: #f8f8f8;
  border-radius: 4px;
  padding: 10px 15px;
  margin-bottom: 10px;
}

.formula-header {
  display: flex;
  align-items: center;
  margin-bottom: 8px;
}

.formula-desc {
  margin-left: 10px;
  color: #909399;
  font-size: 13px;
}

.formula-expression {
  padding: 8px 12px;
  background-color: #fff;
  border-radius: 4px;
  border: 1px solid #ebeef5;
  font-family: monospace;
}

.formula-text {
  padding: 15px;
  background-color: #f8f8f8;
  border-radius: 4px;
  font-family: monospace;
}

.remark-container {
  padding: 15px;
  min-height: 50px;
  color: #303133;
}

/deep/ .el-empty {
  padding: 20px 0;
}

.special-fields {
  margin-top: 15px;
  padding-top: 10px;
  border-top: 1px dashed #EBEEF5;
  display: flex;
  flex-wrap: wrap;
  gap: 15px;
}

.special-field {
  display: flex;
  align-items: center;
  gap: 8px;
}

.field-label {
  font-size: 13px;
  color: #606266;
  font-weight: bold;
}

.spec-container {
  display: flex;
  flex-direction: column;
  padding: 15px;
}

.spec-params-section, .special-fields-section {
  margin-bottom: 20px;
  background-color: #fafafa;
  border-radius: 4px;
  padding: 15px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
}

.section-subtitle {
  font-weight: bold;
  margin-bottom: 12px;
  color: #409EFF;
  font-size: 14px;
  border-bottom: 1px solid #ebeef5;
  padding-bottom: 8px;
}

.spec-tags-wrapper {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  padding: 5px;
}

.special-fields {
  display: flex;
  flex-wrap: wrap;
  gap: 15px;
  padding: 5px;
}

.special-field {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-bottom: 8px;
  background-color: #fff;
  padding: 8px 12px;
  border-radius: 4px;
  box-shadow: 0 1px 2px rgba(0, 0, 0, 0.03);
}
</style>
