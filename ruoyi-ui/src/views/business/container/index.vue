<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="集装箱编码" prop="code">
                    <el-input
                        v-model="queryParams.code"
                        placeholder="请输入集装箱编码"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="装货日期">
                    <el-date-picker
                        v-model="dateRangePackageDate"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="装货地址" prop="packageAddress">
                    <el-input
                        v-model="queryParams.packageAddress"
                        placeholder="请输入装货地址"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="车牌号" prop="carCode">
                    <el-input
                        v-model="queryParams.carCode"
                        placeholder="请输入车牌号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="进出港小号" prop="ioPortCode">
                    <el-input
                        v-model="queryParams.ioPortCode"
                        placeholder="请输入进出港小号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="封号" prop="sealCode">
                    <el-input
                        v-model="queryParams.sealCode"
                        placeholder="请输入封号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="海运公司编号" prop="seaTransportId">
                    <el-input
                        v-model="queryParams.seaTransportId"
                        placeholder="请输入海运公司编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="海运公司名称" prop="seaTransportName">
                    <el-input
                        v-model="queryParams.seaTransportName"
                        placeholder="请输入海运公司名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="海运单单号" prop="seaTransportCode">
                    <el-input
                        v-model="queryParams.seaTransportCode"
                        placeholder="请输入海运单单号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="陆运公司编号" prop="landTransportId">
                    <el-input
                        v-model="queryParams.landTransportId"
                        placeholder="请输入陆运公司编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="陆运公司名称" prop="landTransportName">
                    <el-input
                        v-model="queryParams.landTransportName"
                        placeholder="请输入陆运公司名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="船期" prop="shipDate">
                    <el-date-picker clearable
                                    v-model="queryParams.shipDate"
                                    type="date"
                                    value-format="yyyy-MM-dd"
                                    placeholder="请选择船期">
                    </el-date-picker>
                  </el-form-item>
                  <el-form-item label="船名航次" prop="shipName">
                    <el-input
                        v-model="queryParams.shipName"
                        placeholder="请输入船名航次"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="目的港编号" prop="targetPortId">
                    <el-input
                        v-model="queryParams.targetPortId"
                        placeholder="请输入目的港编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="目的港名称" prop="targetPortName">
                    <el-input
                        v-model="queryParams.targetPortName"
                        placeholder="请输入目的港名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="提货日期">
                    <el-date-picker
                        v-model="dateRangePickDate"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="销售订单编号" prop="salesOrderId">
                    <el-input
                        v-model="queryParams.salesOrderId"
                        placeholder="请输入销售订单编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="销售订单合同号" prop="salesOrderCode">
                    <el-input
                        v-model="queryParams.salesOrderCode"
                        placeholder="请输入销售订单合同号"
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
            v-hasPermi="['business:container:add']"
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
            v-hasPermi="['business:container:edit']"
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
            v-hasPermi="['business:container:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['business:container:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="containerList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="集装箱编号" align="center" prop="id" />
              <el-table-column label="集装箱编码" align="center" prop="code" />
              <el-table-column label="装货日期" align="center" prop="packageDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.packageDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="装货地址" align="center" prop="packageAddress" />
              <el-table-column label="车牌号" align="center" prop="carCode" />
              <el-table-column label="进出港小号" align="center" prop="ioPortCode" />
              <el-table-column label="封号" align="center" prop="sealCode" />
              <el-table-column label="北方港榜重" align="center" prop="northPortPound" />
              <el-table-column label="(北方出库磅)供应商榜重" align="center" prop="supplierPound" />
              <el-table-column label="采购单价" align="center" prop="purchasePrice" />
              <el-table-column label="采购金额" align="center" prop="purchaseAmount" />
              <el-table-column label="融资费用" align="center" prop="financeAmount" />
              <el-table-column label="海运公司编号" align="center" prop="seaTransportId" />
              <el-table-column label="海运公司名称" align="center" prop="seaTransportName" />
              <el-table-column label="海运单单号" align="center" prop="seaTransportCode" />
              <el-table-column label="陆运公司编号" align="center" prop="landTransportId" />
              <el-table-column label="陆运公司名称" align="center" prop="landTransportName" />
              <el-table-column label="船期" align="center" prop="shipDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.shipDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="船名航次" align="center" prop="shipName" />
              <el-table-column label="目的港编号" align="center" prop="targetPortId" />
              <el-table-column label="目的港名称" align="center" prop="targetPortName" />
              <el-table-column label="提货日期" align="center" prop="pickDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.pickDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="销售订单编号" align="center" prop="salesOrderId" />
              <el-table-column label="销售订单合同号" align="center" prop="salesOrderCode" />
              <el-table-column label="状态" align="center" prop="status" />
              <el-table-column label="异常描述" align="center" prop="errorDesc" />
              <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['business:container:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['business:container:remove']"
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

    <!-- 添加或修改集装箱对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="集装箱编码" prop="code">
                              <el-input v-model="form.code" placeholder="请输入集装箱编码" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="装货日期" prop="packageDate">
                              <el-date-picker clearable
                                              v-model="form.packageDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择装货日期">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="装货地址" prop="packageAddress">
                              <el-input v-model="form.packageAddress" placeholder="请输入装货地址" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="车牌号" prop="carCode">
                              <el-input v-model="form.carCode" placeholder="请输入车牌号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="进出港小号" prop="ioPortCode">
                              <el-input v-model="form.ioPortCode" placeholder="请输入进出港小号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="封号" prop="sealCode">
                              <el-input v-model="form.sealCode" placeholder="请输入封号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="海运公司编号" prop="seaTransportId">
                              <el-input v-model="form.seaTransportId" placeholder="请输入海运公司编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="海运公司名称" prop="seaTransportName">
                              <el-input v-model="form.seaTransportName" placeholder="请输入海运公司名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="海运单单号" prop="seaTransportCode">
                              <el-input v-model="form.seaTransportCode" placeholder="请输入海运单单号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="陆运公司编号" prop="landTransportId">
                              <el-input v-model="form.landTransportId" placeholder="请输入陆运公司编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="陆运公司名称" prop="landTransportName">
                              <el-input v-model="form.landTransportName" placeholder="请输入陆运公司名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="船期" prop="shipDate">
                              <el-date-picker clearable
                                              v-model="form.shipDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择船期">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="船名航次" prop="shipName">
                              <el-input v-model="form.shipName" placeholder="请输入船名航次" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="目的港编号" prop="targetPortId">
                              <el-input v-model="form.targetPortId" placeholder="请输入目的港编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="目的港名称" prop="targetPortName">
                              <el-input v-model="form.targetPortName" placeholder="请输入目的港名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="提货日期" prop="pickDate">
                              <el-date-picker clearable
                                              v-model="form.pickDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择提货日期">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="销售订单编号" prop="salesOrderId">
                              <el-input v-model="form.salesOrderId" placeholder="请输入销售订单编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="销售订单合同号" prop="salesOrderCode">
                              <el-input v-model="form.salesOrderCode" placeholder="请输入销售订单合同号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="异常描述" prop="errorDesc">
                              <el-input v-model="form.errorDesc" type="textarea" placeholder="请输入内容" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="备注" prop="remark">
                              <el-input v-model="form.remark" placeholder="请输入备注" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="删除标志" prop="delFlag">
                              <el-input v-model="form.delFlag" placeholder="请输入删除标志" />
                            </el-form-item>
                          </el-col>
        </el-row>
            <el-divider content-position="center">集装箱商品信息</el-divider>
            <el-row :gutter="10" class="mb8">
              <el-col :span="1.5">
                <el-button type="primary" icon="el-icon-plus" size="mini" @click="handleAddContainerProduct">添加</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" icon="el-icon-delete" size="mini" @click="handleDeleteContainerProduct">删除</el-button>
              </el-col>
            </el-row>
            <el-table :data="containerProductList" :row-class-name="rowContainerProductIndex" @selection-change="handleContainerProductSelectionChange" ref="containerProduct">
              <el-table-column type="selection" width="50" align="center" />
              <el-table-column label="序号" align="center" prop="index" width="50"/>
                      <el-table-column label="商品编号" prop="productId" width="150">
                        <template slot-scope="scope">
                          <el-input v-model="scope.row.productId" placeholder="请输入商品编号" />
                        </template>
                      </el-table-column>
                      <el-table-column label="商品名称" prop="productName" width="150">
                        <template slot-scope="scope">
                          <el-input v-model="scope.row.productName" placeholder="请输入商品名称" />
                        </template>
                      </el-table-column>
                      <el-table-column label="单位" prop="unit" width="150">
                        <template slot-scope="scope">
                          <el-input v-model="scope.row.unit" placeholder="请输入单位" />
                        </template>
                      </el-table-column>
                      <el-table-column label="备注" prop="remark" width="150">
                        <template slot-scope="scope">
                          <el-input v-model="scope.row.remark" placeholder="请输入备注" />
                        </template>
                      </el-table-column>
            </el-table>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
  import { listContainer, getContainer, delContainer, addContainer, updateContainer } from "@/api/business/container";

  export default {
    name: "Container",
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
        checkedContainerProduct: [],
        // 非单个禁用
        single: true,
        // 非多个禁用
        multiple: true,
        // 显示搜索条件
        showSearch: true,
        // 总条数
        total: 0,
        // 集装箱表格数据
        containerList: [],
        // 集装箱商品表格数据
        containerProductList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 更新时间时间范围
        dateRangePackageDate: [],
        // 更新时间时间范围
        dateRangePickDate: [],
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        code: null,
                        packageDate: null,
                        packageAddress: null,
                        carCode: null,
                        ioPortCode: null,
                        sealCode: null,
                        northPortPound: null,
                        supplierPound: null,
                        purchasePrice: null,
                        purchaseAmount: null,
                        financeAmount: null,
                        seaTransportId: null,
                        seaTransportName: null,
                        seaTransportCode: null,
                        landTransportId: null,
                        landTransportName: null,
                        shipDate: null,
                        shipName: null,
                        targetPortId: null,
                        targetPortName: null,
                        pickDate: null,
                        salesOrderId: null,
                        salesOrderCode: null,
                        status: null,
                        errorDesc: null,
        },
        // 表单参数
        form: {},
        // 表单校验
        rules: {
                        code: [
                    { required: true, message: "集装箱编码不能为空", trigger: "blur" }
                  ],
        }
      };
    },
    created() {
      this.getList();
    },
    methods: {
      /** 查询集装箱列表 */
      getList() {
        this.loading = true;
        this.queryParams.params = {};
        if (null != this.dateRangePackageDate && '' != this.dateRangePackageDate) {
          this.queryParams.params["beginPackageDate"] = this.dateRangePackageDate[0];
          this.queryParams.params["endPackageDate"] = this.dateRangePackageDate[1];
        }
        if (null != this.dateRangePickDate && '' != this.dateRangePickDate) {
          this.queryParams.params["beginPickDate"] = this.dateRangePickDate[0];
          this.queryParams.params["endPickDate"] = this.dateRangePickDate[1];
        }
        listContainer(this.queryParams).then(response => {
          this.containerList = response.rows;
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
                        packageDate: null,
                        packageAddress: null,
                        carCode: null,
                        ioPortCode: null,
                        sealCode: null,
                        northPortPound: null,
                        supplierPound: null,
                        purchasePrice: null,
                        purchaseAmount: null,
                        financeAmount: null,
                        seaTransportId: null,
                        seaTransportName: null,
                        seaTransportCode: null,
                        landTransportId: null,
                        landTransportName: null,
                        shipDate: null,
                        shipName: null,
                        targetPortId: null,
                        targetPortName: null,
                        pickDate: null,
                        salesOrderId: null,
                        salesOrderCode: null,
                        status: null,
                        errorDesc: null,
                        remark: null,
                        delFlag: null,
                        createBy: null,
                        createTime: null,
                        updateBy: null,
                        updateTime: null
        };
            this.containerProductList = [];
        this.resetForm("form");
      },
      /** 搜索按钮操作 */
      handleQuery() {
        this.queryParams.pageNum = 1;
        this.getList();
      },
      /** 重置按钮操作 */
      resetQuery() {
        this.dateRangePackageDate = [];
        this.dateRangePickDate = [];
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
        this.title = "添加集装箱";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getContainer(id).then(response => {
          this.form = response.data;
          this.containerProductList = response.data.containerProductList;
          this.open = true;
          this.title = "修改集装箱";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            this.form.containerProductList = this.containerProductList;
            if (this.form.id != null) {
              updateContainer(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addContainer(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除集装箱编号为"' + ids + '"的数据项？').then(function() {
          return delContainer(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 集装箱商品序号 */
  rowContainerProductIndex({ row, rowIndex }) {
    row.index = rowIndex + 1;
  },
  /** 集装箱商品添加按钮操作 */
  handleAddContainerProduct() {
    let obj = {};
    obj.productId = "";
    obj.productName = "";
    obj.count = "";
    obj.unit = "";
    obj.remark = "";
    this.containerProductList.push(obj);
  },
  /** 集装箱商品删除按钮操作 */
  handleDeleteContainerProduct() {
    if (this.checkedContainerProduct.length == 0) {
      this.$modal.msgError("请先选择要删除的集装箱商品数据");
    } else {
      const containerProductList = this.containerProductList;
      const checkedContainerProduct = this.checkedContainerProduct;
      this.containerProductList = containerProductList.filter(function(item) {
        return checkedContainerProduct.indexOf(item.index) == -1
      });
    }
  },
  /** 复选框选中数据 */
  handleContainerProductSelectionChange(selection) {
    this.checkedContainerProduct = selection.map(item => item.index)
  },
  /** 导出按钮操作 */
  handleExport() {
    this.download('business/container/export', {
      ...this.queryParams
    }, `container_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
