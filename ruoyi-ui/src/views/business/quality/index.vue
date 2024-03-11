<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="集装箱id" prop="containerId">
                    <el-input
                        v-model="queryParams.containerId"
                        placeholder="请输入集装箱id"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="集装箱编号" prop="containerNo">
                    <el-input
                        v-model="queryParams.containerNo"
                        placeholder="请输入集装箱编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="水分" prop="moisture">
                    <el-input
                        v-model="queryParams.moisture"
                        placeholder="请输入水分"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="容重" prop="testWeight">
                    <el-input
                        v-model="queryParams.testWeight"
                        placeholder="请输入容重"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="霉变" prop="mildew">
                    <el-input
                        v-model="queryParams.mildew"
                        placeholder="请输入霉变"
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
            v-hasPermi="['business:quality:add']"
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
            v-hasPermi="['business:quality:edit']"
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
            v-hasPermi="['business:quality:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['business:quality:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="qualityList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="质量ID" align="center" prop="qualityId" />
              <el-table-column label="集装箱id" align="center" prop="containerId" />
              <el-table-column label="集装箱编号" align="center" prop="containerNo" />
              <el-table-column label="水分" align="center" prop="moisture" />
              <el-table-column label="容重" align="center" prop="testWeight" />
              <el-table-column label="霉变" align="center" prop="mildew" />
              <el-table-column label="毒素" align="center" prop="toxin" />
              <el-table-column label="费用信息" align="center" prop="feeInfo" />
              <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['business:quality:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['business:quality:remove']"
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

    <!-- 添加或修改质量对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="集装箱id" prop="containerId">
                              <el-input v-model="form.containerId" placeholder="请输入集装箱id" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="集装箱编号" prop="containerNo">
                              <el-input v-model="form.containerNo" placeholder="请输入集装箱编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="水分" prop="moisture">
                              <el-input v-model="form.moisture" placeholder="请输入水分" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="容重" prop="testWeight">
                              <el-input v-model="form.testWeight" placeholder="请输入容重" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="霉变" prop="mildew">
                              <el-input v-model="form.mildew" placeholder="请输入霉变" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="毒素" prop="toxin">
                              <el-input v-model="form.toxin" type="textarea" placeholder="请输入内容" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="费用信息" prop="feeInfo">
                              <el-input v-model="form.feeInfo" type="textarea" placeholder="请输入内容" />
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
  import { listQuality, getQuality, delQuality, addQuality, updateQuality } from "@/api/business/quality";

  export default {
    name: "Quality",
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
        // 质量表格数据
              qualityList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        containerId: null,
                        containerNo: null,
                        moisture: null,
                        testWeight: null,
                        mildew: null,
                        toxin: null,
                        feeInfo: null,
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
      /** 查询质量列表 */
      getList() {
        this.loading = true;
        listQuality(this.queryParams).then(response => {
          this.qualityList = response.rows;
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
                        qualityId: null,
                        containerId: null,
                        containerNo: null,
                        moisture: null,
                        testWeight: null,
                        mildew: null,
                        toxin: null,
                        feeInfo: null,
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
        this.ids = selection.map(item => item.qualityId)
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
        this.title = "添加质量";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const qualityId = row.qualityId || this.ids
        getQuality(qualityId).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改质量";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.qualityId != null) {
              updateQuality(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addQuality(this.form).then(response => {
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
        const qualityIds = row.qualityId || this.ids;
        this.$modal.confirm('是否确认删除质量编号为"' + qualityIds + '"的数据项？').then(function() {
          return delQuality(qualityIds);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('business/quality/export', {
      ...this.queryParams
    }, `quality_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
