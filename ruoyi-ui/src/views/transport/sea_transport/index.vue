<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="采购单id" prop="purchaseOrderId">
        <el-input
          v-model="queryParams.purchaseOrderId"
          placeholder="请输入采购单id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="船名航次" prop="voyage">
        <el-input
          v-model="queryParams.voyage"
          placeholder="请输入船名航次"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="商船公司" prop="shipCompanyId">
        <el-input
          v-model="queryParams.shipCompanyId"
          placeholder="请输入商船公司"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="订船日期" prop="orderDate">
        <el-date-picker clearable
          v-model="queryParams.orderDate"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择订船日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="开航日期" prop="sailDate">
        <el-date-picker clearable
          v-model="queryParams.sailDate"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择开航日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="启运港id" prop="startPortId">
        <el-input
          v-model="queryParams.startPortId"
          placeholder="请输入启运港id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="目的港id" prop="targetPortId">
        <el-input
          v-model="queryParams.targetPortId"
          placeholder="请输入目的港id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="负责人id" prop="principal">
        <el-input
          v-model="queryParams.principal"
          placeholder="请输入负责人id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="代订" prop="proxy">
        <el-select v-model="queryParams.proxy" placeholder="请选择代订" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_yes_no"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="运费" prop="freightFee">
        <el-input
          v-model="queryParams.freightFee"
          placeholder="请输入运费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="保险费" prop="insuranceFee">
        <el-input
          v-model="queryParams.insuranceFee"
          placeholder="请输入保险费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="代订操作费" prop="proxyFee">
        <el-input
          v-model="queryParams.proxyFee"
          placeholder="请输入代订操作费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="滞箱天数" prop="freeDays">
        <el-input
          v-model="queryParams.freeDays"
          placeholder="请输入滞箱天数"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="其他费用" prop="extFee">
        <el-input
          v-model="queryParams.extFee"
          placeholder="请输入其他费用"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="运输状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择运输状态" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_sea_tranport_status"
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
          v-hasPermi="['transport:sea_transport:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['transport:sea_transport:edit']"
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
          v-hasPermi="['transport:sea_transport:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['transport:sea_transport:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="sea_transportList" @row-click="handleInfoDisplay" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="主键id" align="center" prop="id" />
      <el-table-column label="采购单id" align="center" prop="purchaseOrderId" />
      <el-table-column label="船名航次" align="center" prop="voyage" />
      <el-table-column label="商船公司" align="center" prop="shipCompanyId" />
      <el-table-column label="订船日期" align="center" prop="orderDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.orderDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="开航日期" align="center" prop="sailDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.sailDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="启运港id" align="center" prop="startPortId" />
      <el-table-column label="目的港id" align="center" prop="targetPortId" />
      <el-table-column label="负责人id" align="center" prop="principal" />
      <el-table-column label="代订" align="center" prop="proxy">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_yes_no" :value="scope.row.proxy"/>
        </template>
      </el-table-column>
      <el-table-column label="运费" align="center" prop="freightFee" />
      <el-table-column label="保险费" align="center" prop="insuranceFee" />
      <el-table-column label="代订操作费" align="center" prop="proxyFee" />
      <el-table-column label="滞箱天数" align="center" prop="freeDays" />
      <el-table-column label="其他费用" align="center" prop="extFee" />
      <el-table-column label="运输状态" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_sea_tranport_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark" />
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />


    <!-- 海运信息对话框 -->
    <el-dialog :visible.sync="infoDisplay.open" width="60vw"
               append-to-body>
      <el-descriptions style="margin-top: 20px" title="海运信息" :column="4"  border>
        <template slot="extra">
          <el-button type="primary" size="small" @click="handleUpdate(form)">修改</el-button>
          <el-button type="primary" size="small" @click="handleDelete(form)">删除</el-button>
        </template>
                      <el-descriptions-item label="采购单id">
                        {{form.purchaseOrderId}}
                      </el-descriptions-item>
                      <el-descriptions-item label="船名航次">
                        {{form.voyage}}
                      </el-descriptions-item>
                      <el-descriptions-item label="商船公司">
                        {{form.shipCompanyId}}
                      </el-descriptions-item>
                        <el-descriptions-item label="订船日期">
                          {{parseTime(form.orderDate, '{y}-{m}-{d}')}}
                        </el-descriptions-item>
                        <el-descriptions-item label="开航日期">
                          {{parseTime(form.sailDate, '{y}-{m}-{d}')}}
                        </el-descriptions-item>
                      <el-descriptions-item label="启运港id">
                        {{form.startPortId}}
                      </el-descriptions-item>
                      <el-descriptions-item label="目的港id">
                        {{form.targetPortId}}
                      </el-descriptions-item>
                      <el-descriptions-item label="负责人id">
                        {{form.principal}}
                      </el-descriptions-item>
                        <el-descriptions-item label="代订">
                          {{form.proxy}}
                        </el-descriptions-item>
                      <el-descriptions-item label="运费">
                        {{form.freightFee}}
                      </el-descriptions-item>
                      <el-descriptions-item label="保险费">
                        {{form.insuranceFee}}
                      </el-descriptions-item>
                      <el-descriptions-item label="代订操作费">
                        {{form.proxyFee}}
                      </el-descriptions-item>
                      <el-descriptions-item label="滞箱天数">
                        {{form.freeDays}}
                      </el-descriptions-item>
                      <el-descriptions-item label="其他费用">
                        {{form.extFee}}
                      </el-descriptions-item>
                        <el-descriptions-item label="运输状态">
                          {{form.status}}
                        </el-descriptions-item>
                      <el-descriptions-item label="备注">
                        {{form.remark}}
                      </el-descriptions-item>
      </el-descriptions>
    </el-dialog>

    <!-- 添加或修改海运对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="60vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
         <el-col :span="6">
           <el-form-item label="采购单id" prop="purchaseOrderId">
             <el-input v-model="form.purchaseOrderId" placeholder="请输入采购单id" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="船名航次" prop="voyage">
             <el-input v-model="form.voyage" placeholder="请输入船名航次" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="商船公司" prop="shipCompanyId">
             <el-input v-model="form.shipCompanyId" placeholder="请输入商船公司" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="订船日期" prop="orderDate">
             <el-date-picker clearable
                             v-model="form.orderDate"
                             type="date"
                             value-format="yyyy-MM-dd"
                             placeholder="请选择订船日期">
             </el-date-picker>
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="开航日期" prop="sailDate">
             <el-date-picker clearable
                             v-model="form.sailDate"
                             type="date"
                             value-format="yyyy-MM-dd"
                             placeholder="请选择开航日期">
             </el-date-picker>
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="启运港id" prop="startPortId">
             <el-input v-model="form.startPortId" placeholder="请输入启运港id" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="目的港id" prop="targetPortId">
             <el-input v-model="form.targetPortId" placeholder="请输入目的港id" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="负责人id" prop="principal">
             <el-input v-model="form.principal" placeholder="请输入负责人id" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="代订" prop="proxy">
             <el-select v-model="form.proxy" placeholder="请选择代订">
               <el-option
                   v-for="dict in dict.type.jiayuhua_yes_no"
                   :key="dict.value"
                   :label="dict.label"
                   :value="dict.value"
               ></el-option>
             </el-select>
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="运费" prop="freightFee">
             <el-input v-model="form.freightFee" placeholder="请输入运费" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="保险费" prop="insuranceFee">
             <el-input v-model="form.insuranceFee" placeholder="请输入保险费" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="代订操作费" prop="proxyFee">
             <el-input v-model="form.proxyFee" placeholder="请输入代订操作费" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="滞箱天数" prop="freeDays">
             <el-input v-model="form.freeDays" placeholder="请输入滞箱天数" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="其他费用" prop="extFee">
             <el-input v-model="form.extFee" placeholder="请输入其他费用" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="运输状态" prop="status">
             <el-select v-model="form.status" placeholder="请选择运输状态">
               <el-option
                   v-for="dict in dict.type.jiayuhua_sea_tranport_status"
                   :key="dict.value"
                   :label="dict.label"
                   :value="dict.value"
               ></el-option>
             </el-select>
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="备注" prop="remark">
             <el-input v-model="form.remark" placeholder="请输入备注" />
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
import { listSea_transport, getSea_transport, delSea_transport, addSea_transport, updateSea_transport } from "@/api/transport/sea_transport";

export default {
  name: "Sea_transport",
  dicts: ['jiayuhua_sea_tranport_status', 'jiayuhua_yes_no'],
  data() {
    return {
      // 信息弹窗
      infoDisplay: {
        open: false,
      },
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
      // 海运表格数据
      sea_transportList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        purchaseOrderId: null,
        voyage: null,
        shipCompanyId: null,
        orderDate: null,
        sailDate: null,
        startPortId: null,
        targetPortId: null,
        principal: null,
        proxy: null,
        freightFee: null,
        insuranceFee: null,
        proxyFee: null,
        freeDays: null,
        extFee: null,
        status: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询海运列表 */
    getList() {
      this.loading = true;
      listSea_transport(this.queryParams).then(response => {
        this.sea_transportList = response.rows;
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
        purchaseOrderId: null,
        voyage: null,
        shipCompanyId: null,
        orderDate: null,
        sailDate: null,
        startPortId: null,
        targetPortId: null,
        principal: null,
        proxy: null,
        freightFee: null,
        insuranceFee: null,
        proxyFee: null,
        freeDays: null,
        extFee: null,
        status: null,
        remark: null,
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
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 行点击按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加海运";
    },
    /** 修改按钮操作 */
    handleInfoDisplay(row) {
      this.reset();
      const id = row.id || this.ids
      getSea_transport(id).then(response => {
        this.form = response.data;
        this.infoDisplay.open = true;
      });
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.open = true;
      this.title = "修改海运";
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateSea_transport(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
              getSea_transport(this.form.id).then(response => {
                this.form = response.data;
              });
            });
          } else {
            addSea_transport(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除海运编号为"' + ids + '"的数据项？').then(function() {
        return delSea_transport(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
        this.infoDisplay.open = false;
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('transport/sea_transport/export', {
        ...this.queryParams
      }, `sea_transport_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
