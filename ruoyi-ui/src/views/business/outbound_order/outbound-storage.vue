<template>
  <div class="app-container">
    <el-form v-show="showSearch" ref="queryForm" :inline="true" :model="queryParams" label-width="68px" size="small">
      <el-form-item label="仓库名称" prop="companyName">
        <div @click="selectCompanyClick('1')">
          <el-input
            v-model="queryParams.companyName"
            placeholder="请输入仓库名称"
            clearable
            readonly
            @keyup.enter.native="handleQuery"
          />
        </div>
      </el-form-item>
      <el-form-item label="入库日期" prop="storageDate">
        <el-date-picker v-model="queryParams.storageDate"
                        clearable
                        placeholder="请选择入库日期"
                        type="date"
                        value-format="yyyy-MM-dd">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="损耗" prop="loss">
        <el-input
          v-model="queryParams.loss"
          clearable
          placeholder="请输入损耗"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button icon="el-icon-search" size="mini" type="primary" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:storage_order:add']"
          icon="el-icon-plus"
          plain
          size="mini"
          type="primary"
          @click="handleAdd"
        >新增
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:storage_order:edit']"
          :disabled="single"
          icon="el-icon-edit"
          plain
          size="mini"
          type="success"
          @click="handleUpdate"
        >修改
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:storage_order:remove']"
          :disabled="multiple"
          icon="el-icon-delete"
          plain
          size="mini"
          type="danger"
          @click="handleDelete"
        >删除
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:storage_order:export']"
          icon="el-icon-download"
          plain
          size="mini"
          type="warning"
          @click="handleExport"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table ref="multipleTable" v-loading="loading" :data="storage_orderList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column align="center" type="selection" width="55"/>
      <el-table-column align="center" type="index" label="No." />
      <el-table-column align="center" label="入库id" prop="storageOrderId"/>
<!--      <el-table-column align="center" label="仓库id" prop="companyId"/>-->
      <el-table-column align="center" label="仓库名称" prop="companyName"/>
      <el-table-column align="center" label="入库日期" prop="storageDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.storageDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="入库单状态:0-待入库;1-已入库;2-已出清" prop="orderStatus"/>
      <el-table-column align="center" label="费用信息" prop="feeInfo"/>
      <el-table-column align="center" label="损耗" prop="loss"/>
      <el-table-column align="center" label="备注" prop="remark"/>
      <el-table-column align="center" class-name="small-padding fixed-width" label="操作">
        <template slot-scope="scope">
          <el-button
            v-hasPermi="['business:storage_order:edit']"
            icon="el-icon-edit"
            size="mini"
            type="text"
            @click="handleUpdate(scope.row)"
          >修改
          </el-button>
          <el-button
            v-hasPermi="['business:storage_order:remove']"
            icon="el-icon-delete"
            size="mini"
            type="text"
            @click="handleDelete(scope.row)"
          >删除
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total>0"
      :limit.sync="queryParams.pageSize"
      :page.sync="queryParams.pageNum"
      :total="total"
      @pagination="getList"
    />

    <!-- 添加或修改入库单对话框 -->
    <el-dialog :title="title" :visible.sync="open" append-to-body width="80vw">
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
          </el-col>
          <el-col :span="6">
            <el-form-item label="仓库名称" prop="companyName">
              <div @click="selectCompanyClick('0')">
                <el-input
                  v-model="form.companyName"
                  placeholder="请输入仓库名称"
                  clearable
                  readonly
                  @keyup.enter.native="handleQuery"
                />
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="入库日期" prop="storageDate">
              <el-date-picker v-model="form.storageDate"
                              clearable
                              placeholder="请选择入库日期"
                              type="date"
                              value-format="yyyy-MM-dd">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="费用信息" prop="feeInfo">
              <el-input v-model="form.feeInfo" placeholder="请输入内容" type="textarea"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="损耗" prop="loss">
              <el-input v-model="form.loss" placeholder="请输入损耗"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="20">
            <el-form-item label="备注" prop="remark">
              <el-input
                v-model="form.remark"
                :rows="3"
                type="textarea"
                placeholder="Please input"
              ></el-input>
            </el-form-item>

          </el-col>

        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer" v-if="productId != null && companyId != null">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <el-dialog title="选择仓储" :visible.sync="dialog.selectStorage" width="60vw" append-to-body>
      <storageCompany :singleSelect="true"  v-on:StorageCompany = 'showStorageCompany'  />
    </el-dialog>
  </div>
</template>

<script>
import {
  addStorage_order,
  delStorage_order,
  getStorage_order,
  listStorage_order,
  updateStorage_order
} from "@/api/business/storage_order";

import storageCompany from "@/views/business/storage_company/index.vue";




export default {
  components: {storageCompany},
  name: "testStorage_order",
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
    // 入库单表格数据
    storage_orderList: {
      type: Array,
      default: []
    },
    companyId: {
      type: Number,
      default: null
    },
    productId: {
      type: Number,
      default: null
    }

  },
  data() {
    return {
      dialog: {
        selectStorage: false,
        selectStorageAgreement:false,
      },
      select: {
        input: false,
        query: false,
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
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        companyId: null,
        companyName: null,
        storageDate: null,
        orderStatus: null,
        feeInfo: null,
        loss: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {}
    };
  },
  created() {
    this.getList();
  },
  methods: {
    setStorageOrder(storageOrderList) {
      this.storage_orderList = storageOrderList;
    },
    getStorageOrder() {
      return this.storage_orderList;
    },
    setCompanyId(companyId) {
      this.companyId = companyId;
    },
    setProductId(productId) {
      this.productId = productId;
    },
    /** 查询入库单列表 */
    getList() {
      this.loading = true;
      listStorage_order(this.queryParams).then(response => {
        this.storage_orderList = response.rows;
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
        storageOrderId: null,
        companyId: null,
        companyName: null,
        storageDate: null,
        orderStatus: null,
        feeInfo: null,
        loss: null,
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
      this.ids = selection.map(item => item.storageOrderId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
      this.$emit('listStorageOrder',selection)
    },
    onRowClick(row) {
      if (!this.singleSelect) {
        return;
      }
      this.$emit('onSingleSelect', row)
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加入库单";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const storageOrderId = row.storageOrderId || this.ids
      getStorage_order(storageOrderId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改入库单";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          console.log('提交数据',this.form)
          if (this.form.storageOrderId != null) {
            updateStorage_order(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addStorage_order(this.form).then(response => {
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
      const storageOrderIds = row.storageOrderId || this.ids;
      this.$modal.confirm('是否确认删除入库单编号为"' + storageOrderIds + '"的数据项？').then(function () {
        return delStorage_order(storageOrderIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/storage_order/export', {
        ...this.queryParams
      }, `storage_order_${new Date().getTime()}.xlsx`)
    },
    selectCompanyClick(type) {
      if (type === '0') {
        this.select.input = true;
      } else if (type === '1') {
        this.select.query = true;
      }
      this.dialog.selectStorage = true;
    },

    onSelectStorageAgreementClick(type){
      if (type === '0') {
        this.select.input = true;
      } else if (type === '1') {
        this.select.query = true;
      }
      this.dialog.selectStorageAgreement = true;
    },
    // onRowClick(row) {
    //   if (!this.singleSelect) {
    //     return;
    //   }
    //
    //   this.$emit('onSingleSelect', row)
    // },


    showStorageCompany(row){
      if (this.select.input) {
        this.form.companyId = row.companyId;
        this.form.companyName = row.companyName;
      }
      if (this.select.query) {
        this.queryParams.companyId = row.companyId;
        this.queryParams.companyName = row.companyName;
      }
      this.dialog.selectStorage = false;
      this.select.input = false;
      this.select.query = false;
    },

    /**清除选中的数据**/
    clearCheck(){
      this.$refs.multipleTable.clearSelection();
    },

  }
};
</script>
