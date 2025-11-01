<template>
  <div class="app-container">
    <el-form class="search-box" :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <!-- <el-form-item label="配件申请单号" prop="code">
        <el-input
            v-model="queryParams.code"
            placeholder="请输入配件申请单号"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="故障单编号" prop="faultBillId">
        <el-input
            v-model="queryParams.faultBillId"
            placeholder="请输入故障单编号"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="故障单号" prop="faultBillCode">
        <el-input
            v-model="queryParams.faultBillCode"
            placeholder="请输入故障单号"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="维修单编号" prop="repairBillId">
        <el-input
            v-model="queryParams.repairBillId"
            placeholder="请输入维修单编号"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="维修单号" prop="repairBillCode">
        <el-input
            v-model="queryParams.repairBillCode"
            placeholder="请输入维修单号"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="项目编号" prop="projectId">
        <el-input
            v-model="queryParams.projectId"
            placeholder="请输入项目编号"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="项目名称" prop="projectName">
        <el-input
            v-model="queryParams.projectName"
            placeholder="请输入项目名称"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="设备编号" prop="deviceId">
        <el-input
            v-model="queryParams.deviceId"
            placeholder="请输入设备编号"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="设备名称" prop="deviceName">
        <el-input
            v-model="queryParams.deviceName"
            placeholder="请输入设备名称"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="代理商编号" prop="agentId">
        <el-input
            v-model="queryParams.agentId"
            placeholder="请输入代理商编号"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="代理商名称" prop="agentName">
        <el-input
            v-model="queryParams.agentName"
            placeholder="请输入代理商名称"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="客户编号" prop="customerId">
        <el-input
            v-model="queryParams.customerId"
            placeholder="请输入客户编号"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="客户名称" prop="customerName">
        <el-input
            v-model="queryParams.customerName"
            placeholder="请输入客户名称"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="客户联系人" prop="customerContract">
        <el-input
            v-model="queryParams.customerContract"
            placeholder="请输入客户联系人"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="客户联系电话" prop="customerPhone">
        <el-input
            v-model="queryParams.customerPhone"
            placeholder="请输入客户联系电话"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item> -->
      <el-form-item label="申请时间" prop="requestDate">
        <el-date-picker clearable
                        v-model="queryParams.requestDate"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择申请时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="发货时间" prop="dispatchDate">
        <el-date-picker clearable
                        v-model="queryParams.dispatchDate"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择发货时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="到货时间" prop="arriveDate">
        <el-date-picker clearable
                        v-model="queryParams.arriveDate"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择到货时间">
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
            v-hasPermi="['after:part_request_bill:add']"
        >新增</el-button>
      </el-col>
      <!-- <el-col :span="1.5">
        <el-button
            type="success"
            plain
            icon="el-icon-edit"
            size="mini"
            :disabled="single"
            @click="handleUpdate"
            v-hasPermi="['after:part_request_bill:edit']"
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
            v-hasPermi="['after:part_request_bill:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            :disabled="multiple"
            @click="handleExport"
            v-hasPermi="['after:part_request_bill:export']"
        >导出</el-button>
      </el-col> -->
      <!-- <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar> -->
    </el-row>

    <el-table v-loading="loading" :data="part_request_billList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="编号" align="center" prop="id" />
      <el-table-column label="配件申请单号" align="center" prop="code" />
      <!-- <el-table-column label="故障单编号" align="center" prop="faultBillId" />
      <el-table-column label="故障单号" align="center" prop="faultBillCode" />
      <el-table-column label="维修单编号" align="center" prop="repairBillId" />
      <el-table-column label="维修单号" align="center" prop="repairBillCode" />
      <el-table-column label="项目编号" align="center" prop="projectId" />
      <el-table-column label="项目名称" align="center" prop="projectName" /> -->
      <el-table-column label="设备编号" align="center" prop="deviceId" />
      <el-table-column label="设备名称" align="center" prop="deviceName" />
      <el-table-column label="代理商编号" align="center" prop="agentId" v-if="isAdmin" />
      <el-table-column label="代理商名称" align="center" prop="agentName" v-if="isAdmin" />
      <el-table-column label="客户编号" align="center" prop="customerId" v-if="isAdmin" />
      <el-table-column label="客户名称" align="center" prop="customerName" v-if="isAdmin" />
      <el-table-column label="创建时间" align="center" prop="createTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <!-- <el-table-column label="客户联系人" align="center" prop="customerContract" />
      <el-table-column label="客户联系电话" align="center" prop="customerPhone" />
      <el-table-column label="配件状态" align="center" prop="partStatus" />
      <el-table-column label="申请时间" align="center" prop="requestDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.requestDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="发货时间" align="center" prop="dispatchDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.dispatchDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="到货时间" align="center" prop="arriveDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.arriveDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column> -->
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['after:part_request_bill:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['after:part_request_bill:remove']"
          >删除</el-button>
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

    <!-- 添加或修改配件申请对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="120px">
        <el-tabs>
          <el-tab-pane label="基本信息">
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="设备" prop="deviceId">
                  <ChoiceDevice v-model="form.deviceId" :obj="form" placeholder="请输入设备编号" @change="handleDeviceChange" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="设备名称" prop="deviceName">
                  <el-input v-model="form.deviceName" :obj="form" placeholder="请输入设备名称" :disabled="true" />
                </el-form-item>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="项目名称" prop="projectName">
                  <el-input v-model="form.projectName" placeholder="请输入项目名称" />
                </el-form-item>
              </el-col>
            </el-row>
            <el-row :gutter="20" v-if="isAdmin">
              <el-col :span="12">
                <el-form-item label="代理商" prop="agentId">
                  <ChoiceAgent v-model="form.agentId" placeholder="请输入代理商编号"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="客户" prop="customerId">
                  <ChoiceCustomer v-model="form.customerId" placeholder="请输入客户编号"/>
                </el-form-item>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="客户联系人" prop="customerContract">
                  <el-input v-model="form.customerContract" placeholder="请输入客户联系人" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="客户联系人电话" prop="customerContractPhone">
                  <el-input v-model="form.customerContractPhone" placeholder="请输入客户联系人电话" />
                </el-form-item>
              </el-col>
            </el-row>
          </el-tab-pane>

          <!-- 配件明细Tab -->
          <el-tab-pane label="配件明细">
            <el-row :gutter="20" style="margin-bottom: 10px;">
              <el-col :span="24">
                <el-button
                  type="primary"
                  size="small"
                  icon="el-icon-plus"
                  @click="handleSelectParts"
                  :disabled="!form.deviceId">
                  选择配件
                </el-button>
                <el-button
                  type="danger"
                  size="small"
                  icon="el-icon-delete"
                  @click="handleDeleteSelectedParts"
                  :disabled="selectedPartDetails.length === 0">
                  删除选中
                </el-button>
                <span style="margin-left: 10px; color: #909399; font-size: 12px;">
                  提示: 请先选择设备后再选择配件
                </span>
              </el-col>
            </el-row>

            <!-- 配件明细表格 -->
            <el-table
              :data="partDetails"
              border
              style="width: 100%"
              @selection-change="handlePartDetailSelectionChange">
              <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="序号" type="index" width="60" align="center" />
              <el-table-column label="配件编码" prop="partCode" width="120" align="center" />
              <el-table-column label="配件名称" prop="partName" width="150" align="center" />
              <el-table-column label="配件型号" prop="partModel" width="120" align="center" />
              <el-table-column label="配件品牌" prop="partBrand" width="120" align="center" />
              <el-table-column label="数量" width="160" align="center">
                <template slot-scope="scope">
                  <el-input-number
                    v-model="scope.row.quantity"
                    :min="1"
                    :max="9999"
                    size="small"
                    @change="handleQuantityChange(scope.row)" />
                </template>
              </el-table-column>
              <el-table-column label="单价(元)" width="160" align="center">
                <template slot-scope="scope">
                  <el-input-number
                    v-model="scope.row.unitPrice"
                    :precision="2"
                    :min="0"
                    :max="999999"
                    size="small"
                    @change="handlePriceChange(scope.row)" />
                </template>
              </el-table-column>
              <el-table-column label="总价(元)" width="120" align="center">
                <template slot-scope="scope">
                  <span>{{ scope.row.totalPrice ? scope.row.totalPrice.toFixed(2) : '0.00' }}</span>
                </template>
              </el-table-column>
              <el-table-column label="操作" width="80" align="center" fixed="right">
                <template slot-scope="scope">
                  <el-button
                    type="text"
                    size="small"
                    icon="el-icon-delete"
                    @click="handleDeletePartDetail(scope.$index)">
                    删除
                  </el-button>
                </template>
              </el-table-column>
            </el-table>

            <!-- 合计信息 -->
            <el-row :gutter="20" style="margin-top: 10px;">
              <el-col :span="24" style="text-align: right;">
                <span style="font-size: 14px; font-weight: bold;">
                  配件总数: {{ totalQuantity }} 件 |
                  配件总金额: ¥{{ totalAmount.toFixed(2) }}
                </span>
              </el-col>
            </el-row>
          </el-tab-pane>
        </el-tabs>

        <el-row :gutter="20" v-if="false">
          <el-col :span="12">
            <el-form-item label="配件申请单号" prop="code">
              <el-input v-model="form.code" placeholder="请输入配件申请单号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="故障单编号" prop="faultBillId">
              <el-input v-model="form.faultBillId" placeholder="请输入故障单编号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="故障单号" prop="faultBillCode">
              <el-input v-model="form.faultBillCode" placeholder="请输入故障单号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="维修单编号" prop="repairBillId">
              <el-input v-model="form.repairBillId" placeholder="请输入维修单编号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="维修单号" prop="repairBillCode">
              <el-input v-model="form.repairBillCode" placeholder="请输入维修单号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="项目编号" prop="projectId">
              <el-input v-model="form.projectId" placeholder="请输入项目编号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="项目名称" prop="projectName">
              <el-input v-model="form.projectName" placeholder="请输入项目名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设备编号" prop="deviceId">
              <el-input v-model="form.deviceId" placeholder="请输入设备编号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设备名称" prop="deviceName">
              <el-input v-model="form.deviceName" placeholder="请输入设备名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="代理商编号" prop="agentId">
              <el-input v-model="form.agentId" placeholder="请输入代理商编号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="代理商名称" prop="agentName">
              <el-input v-model="form.agentName" placeholder="请输入代理商名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="客户编号" prop="customerId">
              <el-input v-model="form.customerId" placeholder="请输入客户编号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="客户名称" prop="customerName">
              <el-input v-model="form.customerName" placeholder="请输入客户名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="客户联系人" prop="customerContract">
              <el-input v-model="form.customerContract" placeholder="请输入客户联系人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="客户联系电话" prop="customerPhone">
              <el-input v-model="form.customerPhone" placeholder="请输入客户联系电话" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="申请时间" prop="requestDate">
              <el-date-picker clearable
                              v-model="form.requestDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择申请时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="发货时间" prop="dispatchDate">
              <el-date-picker clearable
                              v-model="form.dispatchDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择发货时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="到货时间" prop="arriveDate">
              <el-date-picker clearable
                              v-model="form.arriveDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择到货时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <!-- <el-col :span="12">
            <el-form-item label="删除标志" prop="delFlag">
              <el-input v-model="form.delFlag" placeholder="请输入删除标志" />
            </el-form-item>
          </el-col> -->
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 产品配件选择对话框 -->
    <el-dialog
      title="选择产品配件"
      :visible.sync="partSelectDialogVisible"
      width="70%"
      append-to-body>
      <el-table
        :data="availableParts"
        border
        @selection-change="handleAvailablePartsSelectionChange"
        v-loading="partsLoading">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="配件编码" prop="code" width="120" align="center" />
        <el-table-column label="配件名称" prop="name" width="200" align="center" />
        <el-table-column label="参考价格(元)" prop="price" width="120" align="center">
          <template slot-scope="scope">
            <span>{{ scope.row.price ? scope.row.price.toFixed(2) : '0.00' }}</span>
          </template>
        </el-table-column>
        <el-table-column label="备注" prop="remark" align="center" show-overflow-tooltip />
      </el-table>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="confirmSelectParts">确 定</el-button>
        <el-button @click="partSelectDialogVisible = false">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
  import { listPart_request_bill, getPart_request_bill, delPart_request_bill, addPart_request_bill, updatePart_request_bill } from "@/api/after/part_request_bill";
  import { getAvailablePartsByDeviceId, addPartRequestBillDetailBatch, listByPartRequestBillId, delByPartRequestBillId } from "@/api/after/partRequestBillDetail";
  import { ChoiceDevice } from "@/components/DeviceManage";
  import { ChoiceAgent } from "@/components/AgentManage";
  import { ChoiceCustomer } from "@/components/CustomerManage";

  export default {
    name: "Part_request_bill",
    components: {
      ChoiceDevice,
      ChoiceCustomer,
      ChoiceAgent,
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
    computed: {
      // 获取用户类型
      userType() {
        return this.$store.getters.userType || 'admin';
      },
      // 是否为admin用户
      isAdmin() {
        return this.userType === 'admin';
      }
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
        // 配件申请表格数据
        part_request_billList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        code: null,
                        faultBillId: null,
                        faultBillCode: null,
                        repairBillId: null,
                        repairBillCode: null,
                        projectId: null,
                        projectName: null,
                        deviceId: null,
                        deviceName: null,
                        agentId: null,
                        agentName: null,
                        customerId: null,
                        customerName: null,
                        customerContract: null,
                        customerPhone: null,
                        partStatus: null,
                        requestDate: null,
                        dispatchDate: null,
                        arriveDate: null,
        },
        // 表单参数
        form: {},
        // 表单校验
        rules: {
        },
        // ==================== 配件明细相关 ====================
        // 配件明细列表
        partDetails: [],
        // 选中的配件明细
        selectedPartDetails: [],
        // 产品配件选择对话框
        partSelectDialogVisible: false,
        // 可选产品配件列表
        availableParts: [],
        // 可选产品配件加载状态
        partsLoading: false,
        // 选中的可选产品配件
        selectedAvailableParts: [],
      };
    },
    computed: {
      // 配件总数量
      totalQuantity() {
        return this.partDetails.reduce((sum, item) => sum + (item.quantity || 0), 0);
      },
      // 配件总金额
      totalAmount() {
        return this.partDetails.reduce((sum, item) => sum + (item.totalPrice || 0), 0);
      }
    },
    created() {
      this.getList();
    },
    methods: {
      /** 查询配件申请列表 */
      getList() {
        this.loading = true;
        listPart_request_bill(this.queryParams).then(response => {
          this.part_request_billList = response.rows;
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
                        faultBillId: null,
                        faultBillCode: null,
                        repairBillId: null,
                        repairBillCode: null,
                        projectId: null,
                        projectName: null,
                        deviceId: null,
                        deviceName: null,
                        agentId: null,
                        agentName: null,
                        customerId: null,
                        customerName: null,
                        customerContract: null,
                        customerPhone: null,
                        partStatus: null,
                        requestDate: null,
                        dispatchDate: null,
                        arriveDate: null,
                        delFlag: null,
                        createBy: null,
                        createTime: null,
                        updateBy: null,
                        updateTime: null
        };
        this.partDetails = [];
        this.selectedPartDetails = [];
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
        this.single = selection.length!==1
        this.multiple = !selection.length
      },
      onRowClick(row){
        if (!this.singleSelect) {
          return;
        }
        this.$emit('onSingleSelect',row)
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
        this.title = "添加配件申请";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getPart_request_bill(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改配件申请";
          // 加载配件明细
          this.loadPartDetails(id);
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              // 修改配件申请
              updatePart_request_bill(this.form).then(response => {
                // 保存配件明细
                this.savePartDetails(this.form.id);
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              // 新增配件申请
              addPart_request_bill(this.form).then(response => {
                // 保存配件明细
                if (response.data && response.data.id) {
                  this.savePartDetails(response.data.id);
                }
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
        this.$modal.confirm('是否确认删除配件申请编号为"' + ids + '"的数据项？').then(function() {
          return delPart_request_bill(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
      /** 导出按钮操作 */
      handleExport() {
        this.download('after/part_request_bill/export', {
          ...this.queryParams
        }, `part_request_bill_${new Date().getTime()}.xlsx`)
      },

      // ==================== 配件明细相关方法 ====================

      /** 设备变更事件 */
      handleDeviceChange() {
        // 设备变更时清空配件明细
        this.partDetails = [];
      },

      /** 选择配件按钮 */
      handleSelectParts() {
        if (!this.form.deviceId) {
          this.$modal.msgWarning("请先选择设备");
          return;
        }
        this.partSelectDialogVisible = true;
        this.loadAvailableParts();
      },

      /** 加载可选产品配件 */
      loadAvailableParts() {
        this.partsLoading = true;
        getAvailablePartsByDeviceId(this.form.deviceId).then(response => {
          this.availableParts = response.data || [];
          this.partsLoading = false;
        }).catch(() => {
          this.partsLoading = false;
        });
      },

      /** 可选产品配件选择变更 */
      handleAvailablePartsSelectionChange(selection) {
        this.selectedAvailableParts = selection;
      },

      /** 确认选择配件 */
      confirmSelectParts() {
        if (this.selectedAvailableParts.length === 0) {
          this.$modal.msgWarning("请至少选择一个配件");
          return;
        }

        // 将选中的产品配件添加到配件明细列表
        this.selectedAvailableParts.forEach(part => {
          // 检查是否已存在
          const exists = this.partDetails.some(detail => detail.partCode === part.code);
          if (!exists) {
            this.partDetails.push({
              partCode: part.code,
              partName: part.name,
              partModel: '',
              partBrand: '',
              quantity: 1,
              unitPrice: part.price || 0,
              totalPrice: part.price || 0
            });
          }
        });

        this.partSelectDialogVisible = false;
        this.selectedAvailableParts = [];
      },

      /** 配件明细选择变更 */
      handlePartDetailSelectionChange(selection) {
        this.selectedPartDetails = selection;
      },

      /** 数量变更 */
      handleQuantityChange(row) {
        this.calculateTotalPrice(row);
      },

      /** 单价变更 */
      handlePriceChange(row) {
        this.calculateTotalPrice(row);
      },

      /** 计算总价 */
      calculateTotalPrice(row) {
        if (row.quantity && row.unitPrice) {
          row.totalPrice = row.quantity * row.unitPrice;
        } else {
          row.totalPrice = 0;
        }
      },

      /** 删除配件明细 */
      handleDeletePartDetail(index) {
        this.partDetails.splice(index, 1);
      },

      /** 删除选中的配件明细 */
      handleDeleteSelectedParts() {
        if (this.selectedPartDetails.length === 0) {
          this.$modal.msgWarning("请至少选择一条配件明细");
          return;
        }

        this.$modal.confirm('是否确认删除选中的配件明细？').then(() => {
          this.selectedPartDetails.forEach(detail => {
            const index = this.partDetails.indexOf(detail);
            if (index > -1) {
              this.partDetails.splice(index, 1);
            }
          });
          this.selectedPartDetails = [];
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },

      /** 加载配件明细 */
      loadPartDetails(partRequestBillId) {
        listByPartRequestBillId(partRequestBillId).then(response => {
          this.partDetails = response.data || [];
        });
      },

      /** 保存配件明细 */
      savePartDetails(partRequestBillId) {
        // 先删除原有的配件明细
        delByPartRequestBillId(partRequestBillId).then(() => {
          // 如果没有配件明细,直接返回
          if (this.partDetails.length === 0) {
            console.log("没有配件明细需要保存");
            return;
          }

          // 设置配件申请单ID
          const details = this.partDetails.map(detail => ({
            ...detail,
            partRequestBillId: partRequestBillId
          }));

          // 批量保存配件明细
          addPartRequestBillDetailBatch(details).then(response => {
            console.log("配件明细保存成功");
          }).catch(error => {
            console.error("配件明细保存失败", error);
          });
        }).catch(error => {
          console.error("删除原有配件明细失败", error);
        });
      }
    }
  };
</script>
