<template>
  <div class="app-container">
    <el-form v-show="showSearch" ref="queryForm" :inline="true" :model="queryParams" label-width="68px" size="small"
             v-if="QueryButtonStatus==='1'">
      <el-form-item label="集装箱id" prop="containerId" v-show="false">
        <el-input
          v-model="queryParams.containerId"
          clearable
          placeholder="请输入集装箱id"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="集装箱" prop="containerNo">
        <div @click="selectCompanyClick('1')">
          <el-input
            v-model="queryParams.containerNo"
            placeholder="请输入集装箱编号"
            clearable
            readonly
            @keyup.enter.native="handleQuery"
          />
        </div>
      </el-form-item>
      <el-form-item label="异常状态" prop="exceptionStatus">
        <el-select v-model="queryParams.exceptionStatus" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_exception_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button icon="el-icon-search" size="mini" type="primary" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8" v-if="ModifyButtonStatus==='1'">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:container_exception:add']"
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
          v-hasPermi="['business:container_exception:edit']"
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
          v-hasPermi="['business:container_exception:remove']"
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
          v-hasPermi="['business:container_exception:export']"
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

    <el-table v-loading="loading" :data="container_exceptionList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column align="center" type="selection" width="55"/>
      <el-table-column align="center" label=" No." prop="containerExceptionId"/>
      <el-table-column align="center" label="集装箱编号" prop="containerNo"/>
      <el-table-column align="center" label="异常说明" prop="exceptionTitle"/>
      <el-table-column align="center" label="异常状态" prop="exceptionStatus">
        <template v-slot="scope">
          <dict-tag :options="dict.type.jiayuhua_exception_status" :value="scope.row.exceptionStatus"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="备注" prop="remark"/>
      <el-table-column align="center" class-name="small-padding fixed-width" label="操作"
                       v-if="ControlsButtonStatus==='1'">
        <template v-slot="scope">
          <el-button
            v-hasPermi="['business:container_exception:edit']"
            icon="el-icon-edit"
            size="mini"
            type="text"
            @click="handleUpdate(scope.row)"
          >修改
          </el-button>
          <el-button
            v-hasPermi="['business:container_exception:remove']"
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

    <!-- 添加或修改集装箱异常对话框 -->
    <el-dialog :title="title" :visible.sync="open" append-to-body width="80vw">
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">

          <el-col :span="6">
            <el-form-item label="集装箱编号" prop="containerNo">
              <!--              <el-input v-model="form.containerNo" placeholder="请输入集装箱编号"/>-->
              <div @click="selectCompanyClick('0')" style="width: 220px">
                <el-input
                  v-model="form.containerNo"
                  placeholder="请输入集装箱编号"
                  clearable
                  readonly
                  @keyup.enter.native="handleQuery"
                />
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="集装箱异常状态" prop="exceptionStatus" label-width="220">
              <el-select v-model="form.exceptionStatus" clearable>
                <el-option
                  v-for="dict in dict.type.jiayuhua_exception_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="20">
            <el-form-item label="异常说明" prop="exceptionTitle">
              <el-input v-model="form.exceptionTitle" type="textarea" placeholder="请输入异常说明"/>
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
                placeholder="请输入内容"
              ></el-input>
            </el-form-item>

          </el-col>

        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <el-dialog title="选择集装箱" :visible.sync="dialog.selectContainer" width="60vw" append-to-body>
      <Container :singleSelect="true" @onSingleSelect="selectContainerList"></Container>

    </el-dialog>
  </div>
</template>

<script>
import {
  addContainer_exception,
  delContainer_exception,
  getContainer_exception,
  listContainer_exception,
  updateContainer_exception
} from "@/api/business/container_exception";
import Container from "@/views/business/container/index.vue";

export default {
  name: "Container_exception",
  components: {Container},
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },

    // 操作按钮状态 0/隐藏, 1/显示
    ControlsButtonStatus: {
      type: String,
      default: '1',
    },
    //增加按钮状态 0/隐藏, 1/显示
    AddButtonStatus: {
      type: String,
      default: '0',
    },
    //修改按钮状态 0/隐藏, 1/显示
    ModifyButtonStatus: {
      type: String,
      default: '1',
    },
    //查询按钮状态 0/隐藏, 1/显示
    QueryButtonStatus: {
      type: String,
      default: '1',
    },
    containerId: {
      type: Number,
      default: null,
    },
    containerNo: {
      type: String,
      default: null,
    },
    //是否是原始页面数据 0/否, 1/是
    originalPage: {
      type: String,
      default: '1'
    },
  },

  dicts: ['jiayuhua_exception_status'],
  data() {
    return {

      dialog: {
        selectContainer: false,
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
      // 集装箱异常表格数据
      container_exceptionList: [],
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
        exceptionTitle: null,
        exceptionStatus: null,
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
    /** 查询集装箱异常列表 */
    getList() {
      if (this.originalPage === '1') {
        this.loading = true;
        listContainer_exception(this.queryParams).then(response => {
          this.container_exceptionList = response.rows;
          this.total = response.total;
          this.loading = false;
        });
      } else {
        this.container_exceptionList = []
        this.loading = false;
      }

    },
    //获取集装箱异常
    getContainerExceptionRelevance() {
      this.loading = true;
      this.queryParams.containerId = this.containerId
      this.queryParams.containerNo = this.containerNo
      listContainer_exception(this.queryParams).then(response => {
        this.container_exceptionList = response.rows;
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
        containerExceptionId: null,
        containerId: null,
        containerNo: null,
        exceptionTitle: null,
        exceptionStatus: null,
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
      this.ids = selection.map(item => item.containerExceptionId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    onRowClick(row) {
      if (!this.singleSelect) {
        return;
      }
      this.$emit('onSingleSelect', row)
    },
    /** 新增按钮操作 */
    handleAdd() {
      if (this.originalPage === '1') {
        this.reset();
      } else {
        this.reset();
        this.form.containerId = this.containerId
        this.form.containerNo = this.containerNo
      }
      this.open = true;
      this.title = "添加集装箱异常";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const containerExceptionId = row.containerExceptionId || this.ids
      getContainer_exception(containerExceptionId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改集装箱异常";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.containerExceptionId != null) {
            updateContainer_exception(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addContainer_exception(this.form).then(response => {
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
      const containerExceptionIds = row.containerExceptionId || this.ids;
      this.$modal.confirm('是否确认删除集装箱异常编号为"' + containerExceptionIds + '"的数据项？').then(function () {
        return delContainer_exception(containerExceptionIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/container_exception/export', {
        ...this.queryParams
      }, `container_exception_${new Date().getTime()}.xlsx`)
    },
    selectCompanyClick(type) {
      if (type === '0') {
        this.select.input = true;
      } else if (type === '1') {
        this.select.query = true;
      }
      this.dialog.selectContainer = true;
    },

    selectContainerList(row) {
      if (this.select.input) {
        this.form.containerId = row.containerId;
        this.form.containerNo = row.containerNo;

      }
      if (this.select.query) {
        this.queryParams.containerId = row.containerId;
        this.queryParams.containerNo = row.containerNo;
      }
      this.dialog.selectContainer = false;
      this.select.input = false;
      this.select.query = false;
    },
//清空子组件数据
    handleDeleteAllDetails() {
      this.container_exceptionList = []
    }
  }
};
</script>
