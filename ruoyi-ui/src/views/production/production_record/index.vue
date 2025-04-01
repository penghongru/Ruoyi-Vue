<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="记录单号" prop="code">
        <el-input
          v-model="queryParams.code"
          placeholder="请输入记录单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="生产单号" prop="productionOrderCode">
        <el-input
          v-model="queryParams.productionOrderCode"
          placeholder="请输入生产单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="生产单产品名称" prop="productionProductName">
        <el-input
          v-model="queryParams.productionProductName"
          placeholder="请输入生产单产品名称"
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
      <el-form-item label="下单人" prop="orderUser">
        <el-input
          v-model="queryParams.orderUser"
          placeholder="请输入下单人"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="客户姓名" prop="customerName">
        <el-input
          v-model="queryParams.customerName"
          placeholder="请输入客户姓名"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="出货方式" prop="shippingMethod">
        <el-input
          v-model="queryParams.shippingMethod"
          placeholder="请输入出货方式"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="冲压总数量" prop="stampingTotal">
        <el-input
          v-model="queryParams.stampingTotal"
          placeholder="请输入冲压总数量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="正在冲压数量" prop="stampingInProgress">
        <el-input
          v-model="queryParams.stampingInProgress"
          placeholder="请输入正在冲压数量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="冲压完成数量" prop="stampingCompleted">
        <el-input
          v-model="queryParams.stampingCompleted"
          placeholder="请输入冲压完成数量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="滚轧总数量" prop="rollingTotal">
        <el-input
          v-model="queryParams.rollingTotal"
          placeholder="请输入滚轧总数量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="正在滚轧数量" prop="rollingInProgress">
        <el-input
          v-model="queryParams.rollingInProgress"
          placeholder="请输入正在滚轧数量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="滚轧完成数量" prop="rollingCompleted">
        <el-input
          v-model="queryParams.rollingCompleted"
          placeholder="请输入滚轧完成数量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="剪板总数量" prop="shearingTotal">
        <el-input
          v-model="queryParams.shearingTotal"
          placeholder="请输入剪板总数量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="正在剪板数量" prop="shearingInProgress">
        <el-input
          v-model="queryParams.shearingInProgress"
          placeholder="请输入正在剪板数量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="剪板完成数量" prop="shearingCompleted">
        <el-input
          v-model="queryParams.shearingCompleted"
          placeholder="请输入剪板完成数量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="折弯总数量" prop="bendingTotal">
        <el-input
          v-model="queryParams.bendingTotal"
          placeholder="请输入折弯总数量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="正在折弯数量" prop="bendingInProgress">
        <el-input
          v-model="queryParams.bendingInProgress"
          placeholder="请输入正在折弯数量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="折弯完成数量" prop="bendingCompleted">
        <el-input
          v-model="queryParams.bendingCompleted"
          placeholder="请输入折弯完成数量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="激光切割总数量" prop="laserCuttingTotal">
        <el-input
          v-model="queryParams.laserCuttingTotal"
          placeholder="请输入激光切割总数量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="正在激光切割数量" prop="laserCuttingInProgress">
        <el-input
          v-model="queryParams.laserCuttingInProgress"
          placeholder="请输入正在激光切割数量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="激光切割完成数量" prop="laserCuttingCompleted">
        <el-input
          v-model="queryParams.laserCuttingCompleted"
          placeholder="请输入激光切割完成数量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="焊接总数量" prop="weldingTotal">
        <el-input
          v-model="queryParams.weldingTotal"
          placeholder="请输入焊接总数量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="正在焊接数量" prop="weldingInProgress">
        <el-input
          v-model="queryParams.weldingInProgress"
          placeholder="请输入正在焊接数量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="焊接完成数量" prop="weldingCompleted">
        <el-input
          v-model="queryParams.weldingCompleted"
          placeholder="请输入焊接完成数量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="喷涂总数量" prop="coatingTotal">
        <el-input
          v-model="queryParams.coatingTotal"
          placeholder="请输入喷涂总数量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="正在喷涂数量" prop="coatingInProgress">
        <el-input
          v-model="queryParams.coatingInProgress"
          placeholder="请输入正在喷涂数量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="喷涂完成数量" prop="coatingCompleted">
        <el-input
          v-model="queryParams.coatingCompleted"
          placeholder="请输入喷涂完成数量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="是否备货" prop="isPrepared">
        <el-input
          v-model="queryParams.isPrepared"
          placeholder="请输入是否备货"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="是否打包" prop="isPacked">
        <el-input
          v-model="queryParams.isPacked"
          placeholder="请输入是否打包"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="是否装车" prop="isLoaded">
        <el-input
          v-model="queryParams.isLoaded"
          placeholder="请输入是否装车"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="是否发车" prop="isShipped">
        <el-input
          v-model="queryParams.isShipped"
          placeholder="请输入是否发车"
          clearable
          @keyup.enter.native="handleQuery"
        />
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
          v-hasPermi="['production:production_record:add']"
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
          v-hasPermi="['production:production_record:edit']"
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
          v-hasPermi="['production:production_record:remove']"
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
          v-hasPermi="['production:production_record:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="production_recordList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="编号" align="center" prop="id"/>
      <el-table-column label="记录单号" align="center" prop="code"/>
      <el-table-column label="生产单号" align="center" prop="productionOrderCode"/>
      <el-table-column label="生产单产品名称" align="center" prop="productionProductName"/>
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
      <el-table-column label="下单人" align="center" prop="orderUser"/>
      <el-table-column label="客户姓名" align="center" prop="customerName"/>
      <el-table-column label="出货方式" align="center" prop="shippingMethod"/>
      <el-table-column label="冲压总数量" align="center" prop="stampingTotal"/>
      <el-table-column label="正在冲压数量" align="center" prop="stampingInProgress"/>
      <el-table-column label="冲压完成数量" align="center" prop="stampingCompleted"/>
      <el-table-column label="滚轧总数量" align="center" prop="rollingTotal"/>
      <el-table-column label="正在滚轧数量" align="center" prop="rollingInProgress"/>
      <el-table-column label="滚轧完成数量" align="center" prop="rollingCompleted"/>
      <el-table-column label="剪板总数量" align="center" prop="shearingTotal"/>
      <el-table-column label="正在剪板数量" align="center" prop="shearingInProgress"/>
      <el-table-column label="剪板完成数量" align="center" prop="shearingCompleted"/>
      <el-table-column label="折弯总数量" align="center" prop="bendingTotal"/>
      <el-table-column label="正在折弯数量" align="center" prop="bendingInProgress"/>
      <el-table-column label="折弯完成数量" align="center" prop="bendingCompleted"/>
      <el-table-column label="激光切割总数量" align="center" prop="laserCuttingTotal"/>
      <el-table-column label="正在激光切割数量" align="center" prop="laserCuttingInProgress"/>
      <el-table-column label="激光切割完成数量" align="center" prop="laserCuttingCompleted"/>
      <el-table-column label="焊接总数量" align="center" prop="weldingTotal"/>
      <el-table-column label="正在焊接数量" align="center" prop="weldingInProgress"/>
      <el-table-column label="焊接完成数量" align="center" prop="weldingCompleted"/>
      <el-table-column label="喷涂总数量" align="center" prop="coatingTotal"/>
      <el-table-column label="正在喷涂数量" align="center" prop="coatingInProgress"/>
      <el-table-column label="喷涂完成数量" align="center" prop="coatingCompleted"/>
      <el-table-column label="是否备货" align="center" prop="isPrepared"/>
      <el-table-column label="是否打包" align="center" prop="isPacked"/>
      <el-table-column label="是否装车" align="center" prop="isLoaded"/>
      <el-table-column label="是否发车" align="center" prop="isShipped"/>
      <el-table-column label="状态" align="center" prop="status"/>
      <el-table-column label="备注" align="center" prop="remark"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['production:production_record:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['production:production_record:remove']"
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

    <!-- 添加或修改生产记录对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="记录单号" prop="code">
              <el-input v-model="form.code" placeholder="请输入记录单号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="生产单号" prop="productionOrderCode">
              <el-input v-model="form.productionOrderCode" placeholder="请输入生产单号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="生产单产品名称" prop="productionProductName">
              <el-input v-model="form.productionProductName" placeholder="请输入生产单产品名称"/>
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
            <el-form-item label="下单人" prop="orderUser">
              <el-input v-model="form.orderUser" placeholder="请输入下单人"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="客户姓名" prop="customerName">
              <el-input v-model="form.customerName" placeholder="请输入客户姓名"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="出货方式" prop="shippingMethod">
              <el-input v-model="form.shippingMethod" placeholder="请输入出货方式"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="冲压总数量" prop="stampingTotal">
              <el-input v-model="form.stampingTotal" placeholder="请输入冲压总数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="正在冲压数量" prop="stampingInProgress">
              <el-input v-model="form.stampingInProgress" placeholder="请输入正在冲压数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="冲压完成数量" prop="stampingCompleted">
              <el-input v-model="form.stampingCompleted" placeholder="请输入冲压完成数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="滚轧总数量" prop="rollingTotal">
              <el-input v-model="form.rollingTotal" placeholder="请输入滚轧总数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="正在滚轧数量" prop="rollingInProgress">
              <el-input v-model="form.rollingInProgress" placeholder="请输入正在滚轧数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="滚轧完成数量" prop="rollingCompleted">
              <el-input v-model="form.rollingCompleted" placeholder="请输入滚轧完成数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="剪板总数量" prop="shearingTotal">
              <el-input v-model="form.shearingTotal" placeholder="请输入剪板总数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="正在剪板数量" prop="shearingInProgress">
              <el-input v-model="form.shearingInProgress" placeholder="请输入正在剪板数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="剪板完成数量" prop="shearingCompleted">
              <el-input v-model="form.shearingCompleted" placeholder="请输入剪板完成数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="折弯总数量" prop="bendingTotal">
              <el-input v-model="form.bendingTotal" placeholder="请输入折弯总数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="正在折弯数量" prop="bendingInProgress">
              <el-input v-model="form.bendingInProgress" placeholder="请输入正在折弯数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="折弯完成数量" prop="bendingCompleted">
              <el-input v-model="form.bendingCompleted" placeholder="请输入折弯完成数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="激光切割总数量" prop="laserCuttingTotal">
              <el-input v-model="form.laserCuttingTotal" placeholder="请输入激光切割总数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="正在激光切割数量" prop="laserCuttingInProgress">
              <el-input v-model="form.laserCuttingInProgress" placeholder="请输入正在激光切割数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="激光切割完成数量" prop="laserCuttingCompleted">
              <el-input v-model="form.laserCuttingCompleted" placeholder="请输入激光切割完成数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="焊接总数量" prop="weldingTotal">
              <el-input v-model="form.weldingTotal" placeholder="请输入焊接总数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="正在焊接数量" prop="weldingInProgress">
              <el-input v-model="form.weldingInProgress" placeholder="请输入正在焊接数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="焊接完成数量" prop="weldingCompleted">
              <el-input v-model="form.weldingCompleted" placeholder="请输入焊接完成数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="喷涂总数量" prop="coatingTotal">
              <el-input v-model="form.coatingTotal" placeholder="请输入喷涂总数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="正在喷涂数量" prop="coatingInProgress">
              <el-input v-model="form.coatingInProgress" placeholder="请输入正在喷涂数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="喷涂完成数量" prop="coatingCompleted">
              <el-input v-model="form.coatingCompleted" placeholder="请输入喷涂完成数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="是否备货" prop="isPrepared">
              <el-input v-model="form.isPrepared" placeholder="请输入是否备货"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="是否打包" prop="isPacked">
              <el-input v-model="form.isPacked" placeholder="请输入是否打包"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="是否装车" prop="isLoaded">
              <el-input v-model="form.isLoaded" placeholder="请输入是否装车"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="是否发车" prop="isShipped">
              <el-input v-model="form.isShipped" placeholder="请输入是否发车"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注">
              <editor v-model="form.remark" :min-height="192"/>
            </el-form-item>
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
  listProduction_record,
  getProduction_record,
  delProduction_record,
  addProduction_record,
  updateProduction_record
} from "@/api/production/production_record";

export default {
  name: "Production_record",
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
      // 生产记录表格数据
      production_recordList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 备注时间范围
      dateRangeCreateTime: [],
      // 备注时间范围
      dateRangeUpdateTime: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        code: null,
        productionOrderCode: null,
        productionProductName: null,
        orderDate: null,
        deliveryDate: null,
        orderUser: null,
        customerName: null,
        shippingMethod: null,
        stampingTotal: null,
        stampingInProgress: null,
        stampingCompleted: null,
        rollingTotal: null,
        rollingInProgress: null,
        rollingCompleted: null,
        shearingTotal: null,
        shearingInProgress: null,
        shearingCompleted: null,
        bendingTotal: null,
        bendingInProgress: null,
        bendingCompleted: null,
        laserCuttingTotal: null,
        laserCuttingInProgress: null,
        laserCuttingCompleted: null,
        weldingTotal: null,
        weldingInProgress: null,
        weldingCompleted: null,
        coatingTotal: null,
        coatingInProgress: null,
        coatingCompleted: null,
        isPrepared: null,
        isPacked: null,
        isLoaded: null,
        isShipped: null,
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
    /** 查询生产记录列表 */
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
      listProduction_record(this.queryParams).then(response => {
        this.production_recordList = response.rows;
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
        productionOrderCode: null,
        productionProductName: null,
        orderDate: null,
        deliveryDate: null,
        orderUser: null,
        customerName: null,
        shippingMethod: null,
        stampingTotal: null,
        stampingInProgress: null,
        stampingCompleted: null,
        rollingTotal: null,
        rollingInProgress: null,
        rollingCompleted: null,
        shearingTotal: null,
        shearingInProgress: null,
        shearingCompleted: null,
        bendingTotal: null,
        bendingInProgress: null,
        bendingCompleted: null,
        laserCuttingTotal: null,
        laserCuttingInProgress: null,
        laserCuttingCompleted: null,
        weldingTotal: null,
        weldingInProgress: null,
        weldingCompleted: null,
        coatingTotal: null,
        coatingInProgress: null,
        coatingCompleted: null,
        isPrepared: null,
        isPacked: null,
        isLoaded: null,
        isShipped: null,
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
      this.title = "添加生产记录";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getProduction_record(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改生产记录";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateProduction_record(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addProduction_record(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除生产记录编号为"' + ids + '"的数据项？').then(function () {
        return delProduction_record(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('production/production_record/export', {
        ...this.queryParams
      }, `production_record_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
