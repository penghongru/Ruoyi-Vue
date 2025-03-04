<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="仓库编号" prop="storehouseId">
                    <el-input
                        v-model="queryParams.storehouseId"
                        placeholder="请输入仓库编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="仓库名称" prop="storehouseName">
                    <el-input
                        v-model="queryParams.storehouseName"
                        placeholder="请输入仓库名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="协议编码" prop="code">
                    <el-input
                        v-model="queryParams.code"
                        placeholder="请输入协议编码"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="协议有效期开始时间">
                    <el-date-picker
                        v-model="dateRangeStartTime"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="协议有效期结束时间">
                    <el-date-picker
                        v-model="dateRangeEndTime"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="协议是否过期" prop="available">
                    <el-input
                        v-model="queryParams.available"
                        placeholder="请输入协议是否过期"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="合作形式" prop="contractType">
                    <el-input
                        v-model="queryParams.contractType"
                        placeholder="请输入合作形式"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="容量" prop="capacity">
                    <el-input
                        v-model="queryParams.capacity"
                        placeholder="请输入容量"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="位置" prop="location">
                    <el-input
                        v-model="queryParams.location"
                        placeholder="请输入位置"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="是否包到港" prop="isArrivePort">
                    <el-input
                        v-model="queryParams.isArrivePort"
                        placeholder="请输入是否包到港"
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
            v-hasPermi="['storage:storehouse_contract:add']"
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
            v-hasPermi="['storage:storehouse_contract:edit']"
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
            v-hasPermi="['storage:storehouse_contract:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['storage:storehouse_contract:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="storehouse_contractList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="仓库编号" align="center" prop="storehouseId" />
              <el-table-column label="仓库名称" align="center" prop="storehouseName" />
              <el-table-column label="协议编码" align="center" prop="code" />
              <el-table-column label="协议有效期开始时间" align="center" prop="startTime" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.startTime, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="协议有效期结束时间" align="center" prop="endTime" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.endTime, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="协议是否过期" align="center" prop="available" />
              <el-table-column label="合作形式" align="center" prop="contractType" />
              <el-table-column label="容量" align="center" prop="capacity" />
              <el-table-column label="附件" align="center" prop="appendix" />
              <el-table-column label="位置" align="center" prop="location" />
              <el-table-column label="是否包到港" align="center" prop="isArrivePort" />
              <el-table-column label="收费标准" align="center" prop="feeInfo" />
              <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['storage:storehouse_contract:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['storage:storehouse_contract:remove']"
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

    <!-- 添加或修改仓储协议对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="仓库编号" prop="storehouseId">
                              <el-input v-model="form.storehouseId" placeholder="请输入仓库编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="仓库名称" prop="storehouseName">
                              <el-input v-model="form.storehouseName" placeholder="请输入仓库名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="协议编码" prop="code">
                              <el-input v-model="form.code" placeholder="请输入协议编码" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="协议有效期开始时间" prop="startTime">
                              <el-date-picker clearable
                                              v-model="form.startTime"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择协议有效期开始时间">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="协议有效期结束时间" prop="endTime">
                              <el-date-picker clearable
                                              v-model="form.endTime"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择协议有效期结束时间">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="协议是否过期" prop="available">
                              <el-input v-model="form.available" placeholder="请输入协议是否过期" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="合作形式" prop="contractType">
                              <el-input v-model="form.contractType" placeholder="请输入合作形式" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="容量" prop="capacity">
                              <el-input v-model="form.capacity" placeholder="请输入容量" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="附件" prop="appendix">
                              <el-input v-model="form.appendix" type="textarea" placeholder="请输入内容" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="位置" prop="location">
                              <el-input v-model="form.location" placeholder="请输入位置" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="是否包到港" prop="isArrivePort">
                              <el-input v-model="form.isArrivePort" placeholder="请输入是否包到港" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="收费标准" prop="feeInfo">
                              <el-input v-model="form.feeInfo" type="textarea" placeholder="请输入内容" />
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
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
  import { listStorehouse_contract, getStorehouse_contract, delStorehouse_contract, addStorehouse_contract, updateStorehouse_contract } from "@/api/storage/storehouse_contract";

  export default {
    name: "Storehouse_contract",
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
        // 仓储协议表格数据
        storehouse_contractList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 删除标志时间范围
        dateRangeStartTime: [],
        // 删除标志时间范围
        dateRangeEndTime: [],
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        storehouseId: null,
                        storehouseName: null,
                        code: null,
                        startTime: null,
                        endTime: null,
                        available: null,
                        contractType: null,
                        capacity: null,
                        appendix: null,
                        location: null,
                        isArrivePort: null,
                        feeInfo: null,
        },
        // 表单参数
        form: {},
        // 表单校验
        rules: {
                        storehouseId: [
                    { required: true, message: "仓库编号不能为空", trigger: "blur" }
                  ],
        }
      };
    },
    created() {
      this.getList();
    },
    methods: {
      /** 查询仓储协议列表 */
      getList() {
        this.loading = true;
        this.queryParams.params = {};
        if (null != this.dateRangeStartTime && '' != this.dateRangeStartTime) {
          this.queryParams.params["beginStartTime"] = this.dateRangeStartTime[0];
          this.queryParams.params["endStartTime"] = this.dateRangeStartTime[1];
        }
        if (null != this.dateRangeEndTime && '' != this.dateRangeEndTime) {
          this.queryParams.params["beginEndTime"] = this.dateRangeEndTime[0];
          this.queryParams.params["endEndTime"] = this.dateRangeEndTime[1];
        }
        listStorehouse_contract(this.queryParams).then(response => {
          this.storehouse_contractList = response.rows;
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
                        storehouseId: null,
                        storehouseName: null,
                        code: null,
                        startTime: null,
                        endTime: null,
                        available: null,
                        contractType: null,
                        capacity: null,
                        appendix: null,
                        location: null,
                        isArrivePort: null,
                        feeInfo: null,
                        remark: null,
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
        this.dateRangeStartTime = [];
        this.dateRangeEndTime = [];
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
        this.title = "添加仓储协议";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getStorehouse_contract(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改仓储协议";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              updateStorehouse_contract(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addStorehouse_contract(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除仓储协议编号为"' + ids + '"的数据项？').then(function() {
          return delStorehouse_contract(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('storage/storehouse_contract/export', {
      ...this.queryParams
    }, `storehouse_contract_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
