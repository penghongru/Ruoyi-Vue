<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="运输编号" prop="transportNo">
                    <el-input
                        v-model="queryParams.transportNo"
                        placeholder="请输入运输编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="起点" prop="startPoint">
                    <el-input
                        v-model="queryParams.startPoint"
                        placeholder="请输入起点"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="终点" prop="endPoint">
                    <el-input
                        v-model="queryParams.endPoint"
                        placeholder="请输入终点"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="运输公司id" prop="companyId">
                    <el-input
                        v-model="queryParams.companyId"
                        placeholder="请输入运输公司id"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="运输公司名称" prop="companyName">
                    <el-input
                        v-model="queryParams.companyName"
                        placeholder="请输入运输公司名称"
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
            v-hasPermi="['business:transport:add']"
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
            v-hasPermi="['business:transport:edit']"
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
            v-hasPermi="['business:transport:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['business:transport:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="transportList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="运输ID" align="center" prop="transportId" />
              <el-table-column label="运输类型: 0-陆运;1-海运" align="center" prop="transportType" />
              <el-table-column label="运输状态: 0-装货;1-运输;2-卸货" align="center" prop="transportStatus" />
              <el-table-column label="运输编号" align="center" prop="transportNo" />
              <el-table-column label="起点" align="center" prop="startPoint" />
              <el-table-column label="终点" align="center" prop="endPoint" />
              <el-table-column label="运输公司id" align="center" prop="companyId" />
              <el-table-column label="运输公司名称" align="center" prop="companyName" />
              <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['business:transport:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['business:transport:remove']"
          >删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
        v-show="total>0"
        :total="total"
        :page.sync="queryParams.pageNum"
        :limit.sync="queryParams.pageSize"
        @pagination="getList"
    />

    <!-- 添加或修改运输对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="运输编号" prop="transportNo">
                              <el-input v-model="form.transportNo" placeholder="请输入运输编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="起点" prop="startPoint">
                              <el-input v-model="form.startPoint" placeholder="请输入起点" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="终点" prop="endPoint">
                              <el-input v-model="form.endPoint" placeholder="请输入终点" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="运输公司id" prop="companyId">
                              <el-input v-model="form.companyId" placeholder="请输入运输公司id" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="运输公司名称" prop="companyName">
                              <el-input v-model="form.companyName" placeholder="请输入运输公司名称" />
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
  import { listTransport, getTransport, delTransport, addTransport, updateTransport } from "@/api/business/transport";

  export default {
    name: "Transport",
    props: {
      // 数量限制
      singleSelect: {
        type: Boolean,
        default: false,
      },
    },
    data() {
      return {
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
        // 运输表格数据
              transportList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        transportType: null,
                        transportStatus: null,
                        transportNo: null,
                        startPoint: null,
                        endPoint: null,
                        companyId: null,
                        companyName: null,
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
      /** 查询运输列表 */
      getList() {
        this.loading = true;
        listTransport(this.queryParams).then(response => {
          this.transportList = response.rows;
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
                        transportId: null,
                        transportType: null,
                        transportStatus: null,
                        transportNo: null,
                        startPoint: null,
                        endPoint: null,
                        companyId: null,
                        companyName: null,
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
        this.ids = selection.map(item => item.transportId)
        this.single = selection.length!==1
        this.multiple = !selection.length
      },
      onRowClick(row){
        if (!this.singleSelect) {
          return;
        }
        this.$emit('onSingleSelect',row)
      },
      /** 新增按钮操作 */
      handleAdd() {
        this.reset();
        this.open = true;
        this.title = "添加运输";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const transportId = row.transportId || this.ids
        getTransport(transportId).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改运输";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.transportId != null) {
              updateTransport(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addTransport(this.form).then(response => {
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
        const transportIds = row.transportId || this.ids;
        this.$modal.confirm('是否确认删除运输编号为"' + transportIds + '"的数据项？').then(function() {
          return delTransport(transportIds);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('business/transport/export', {
      ...this.queryParams
    }, `transport_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
