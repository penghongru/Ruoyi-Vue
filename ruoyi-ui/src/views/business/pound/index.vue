<template>
  <div class="app-container">
    <el-form v-show="showSearch" ref="queryForm" :inline="true" :model="queryParams" label-width="68px" size="small"
             v-if="QueryButtonStatus==='1'">
      <el-form-item label="集装箱ID" prop="containerId" v-show="false">
        <el-input
          v-model="queryParams.containerId"
          clearable
          placeholder="请输入集装箱ID"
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
      <el-form-item label="磅单编号" prop="poundNo">
        <el-input
          v-model="queryParams.poundNo"
          clearable
          placeholder="请输入磅单编号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>

      <el-form-item label="负责人id" prop="principalId" v-show="false">
        <el-input
          v-model="queryParams.principalId"
          clearable
          placeholder="请输入负责人id"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="负责人" prop="principleName">
        <div @click="selectUserClick('1')" style="width: 220px">
          <el-input v-model="queryParams.principleName" placeholder="请选择我司负责人名称" readonly/>
        </div>
        <!--        <el-input-->
        <!--          v-model="queryParams.principleName"-->
        <!--          clearable-->
        <!--          placeholder="请输入负责人名称"-->
        <!--          @keyup.enter.native="handleQuery"-->
        <!--        />-->
      </el-form-item>
      <el-form-item>
        <el-button icon="el-icon-search" size="mini" type="primary" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col v-if="ModifyButtonStatus==='1'" :span="1.5">
        <el-button
          v-hasPermi="['business:pound:add']"
          icon="el-icon-plus"
          plain
          size="mini"
          type="primary"
          @click="handleAdd"
        >新增
        </el-button>
      </el-col>
      <el-col v-if="ModifyButtonStatus==='1'" :span="1.5">
        <el-button
          v-hasPermi="['business:pound:edit']"
          :disabled="single"
          icon="el-icon-edit"
          plain
          size="mini"
          type="success"
          @click="handleUpdate"
        >修改
        </el-button>
      </el-col>
      <el-col v-if="ModifyButtonStatus==='1'" :span="1.5">
        <el-button
          v-hasPermi="['business:pound:remove']"
          :disabled="multiple"
          icon="el-icon-delete"
          plain
          size="mini"
          type="danger"
          @click="handleDelete"
        >删除
        </el-button>
      </el-col>
      <el-col v-if="ModifyButtonStatus==='1'" :span="1.5">
        <el-button
          v-hasPermi="['business:pound:export']"
          icon="el-icon-download"
          plain
          size="mini"
          type="warning"
          @click="handleExport"
        >导出
        </el-button>
      </el-col>
      <el-col v-if="AddButtonStatus==='1'" :span="1.5">
        <el-button
          :disabled="ButtonState.Compare"
          icon="el-icon-s-unfold"
          plain
          size="mini"
          type="primary"
          @click="handleCompare"
        >对比
        </el-button>
      </el-col>
      <right-toolbar v-if="toolbarStatus==='1'" :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>

    </el-row>
    <el-table v-loading="loading" :data="poundList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column align="center" type="selection" width="55"/>
      <el-table-column align="center" label="No." prop="poundId"/>
      <el-table-column align="center" label="磅单编号" prop="poundNo"/>
      <el-table-column align="center" label="集装箱箱号" prop="containerNo"/>
      <el-table-column align="center" label="磅重集装箱数量" prop="poundContainerCount"/>
      <el-table-column align="center" label="称重时间" prop="poundDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.poundDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="磅重数量" prop="poundWeight"/>
      <el-table-column align="center" label="磅重异常" prop="poundException"/>
      <el-table-column align="center" label="磅单类型" prop="poundType">
        <template v-slot="scope">
          <dict-tag :options="dict.type.jiayuhua_pound_type" :value="scope.row.poundType"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="异常状态" prop="exceptionStatus">
        <template v-slot="scope">
          <dict-tag :options="dict.type.jiayuhua_pound_exception_status" :value="scope.row.exceptionStatus"/>
        </template>
      </el-table-column>
      <!--      <el-table-column align="center" label="负责人id" prop="principalId"/>-->
      <el-table-column align="center" label="负责人名称" prop="principleName"/>
      <el-table-column align="center" label="备注" prop="remark"/>
      <el-table-column v-if="ControlsButtonStatus==='1'" align="center" class-name="small-padding fixed-width"
                       label="操作">
        <template v-slot="scope">
          <el-button
            v-hasPermi="['business:pound:edit']"
            icon="el-icon-edit"
            size="mini"
            type="text"
            @click="handleUpdate(scope.row)"
          >修改
          </el-button>
          <el-button
            v-hasPermi="['business:pound:remove']"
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

    <!-- 添加或修改磅单对话框 -->
    <el-dialog :title="title" :visible.sync="open" append-to-body width="80vw">
      <el-form ref="form" :model="form" :rules="rules" label-width="auto">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="磅单编号" prop="poundNo">
              <div style="width: 215px">
                <el-input v-model="form.poundNo" placeholder="请输入磅单编号"/>
              </div>

            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="集装箱" prop="containerNo">
              <!--              <el-input v-model="form.containerNo" placeholder="请输入集装箱箱号"/>-->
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
            <el-form-item label="磅单类型" prop="poundType">
              <el-select v-model="form.poundType" clearable>
                <el-option
                  v-for="dict in dict.type.jiayuhua_pound_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="异常状态" prop="exceptionStatus">
              <el-select v-model="form.exceptionStatus" clearable>
                <el-option
                  v-for="dict in dict.type.jiayuhua_pound_exception_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>

        </el-row>

        <el-row :gutter="20">

          <el-col :span="6">
            <el-form-item label="负责人" prop="principleName">
              <div @click="selectUserClick('0')" style="width: 220px">
                <el-input v-model="form.principleName" placeholder="请选择我司负责人名称" readonly/>
              </div>
            </el-form-item>

          </el-col>

          <el-col :span="6">
            <el-form-item label="磅重数量" prop="poundWeight">
              <el-input-number v-model="form.poundWeight" :controls="false"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="磅重集装箱数量" prop="poundContainerCount">
              <el-input-number v-model="form.poundContainerCount" :controls="false"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="称重时间" prop="poundDate">
              <el-date-picker v-model="form.poundDate"
                              clearable
                              placeholder="请选择称重时间"
                              type="date"
                              value-format="yyyy-MM-dd">
              </el-date-picker>
            </el-form-item>

          </el-col>
        </el-row>
        <el-row>

          <el-col :span="6">
            <el-form-item label="磅重异常" prop="poundException">
              <div style="width: 220px">
                <el-input v-model="form.poundException" placeholder="请输入磅重异常"/>
              </div>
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
    <el-dialog title="选择参与人" :visible.sync="dialog.selectUser" width="60vw" append-to-body>
      <user :singleSelect="true" @onSingleSelect="onUserSelect"/>
    </el-dialog>
    <el-dialog title="对比数据" :visible.sync="dialog.selectDiffTable" width="78vw" append-to-body>
      <DiffTable :data-group="[poundRawData, poundCompareData]" :columns="tableColumns"></DiffTable>
    </el-dialog>
  </div>
</template>

<script>
import {addPound, delPound, getPound, listPound, updatePound} from "@/api/business/pound";

import Container from "@/views/business/container/index.vue";
import User from "@/views/system/user/index.vue";
import {getQuality, listQuality} from "@/api/business/quality";
import DiffTable from "@/components/DiffTable/index.vue";


export default {
  name: "Pound",
  components: {DiffTable, User, Container},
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
    toolbarStatus: {
      type: String,
      default: '1'
    },
    poundOrders: Array,

  },
  dicts: ['jiayuhua_pound_type', 'jiayuhua_pound_exception_status'],
  data() {
    return {

      dialog: {
        selectContainer: false,
        selectUser: false,
        selectDiffTable: false,
      },

      select: {
        input: false,
        query: false,
      },
      ButtonState: {
        Compare: true,
      },

      poundRawData: [],
      poundCompareData: [],

      tableColumns: [
        {label: "集装箱编号", prop: "containerNo"},
        {label: "磅单编号", prop: "poundNo"},
        {label: "磅重集装箱数量", prop: "poundContainerCount"},
        {label: "称重时间", prop: "poundDate"},
        {label: "磅重数量", prop: "poundWeight"},
        {label: "磅重异常", prop: "poundException"},
        // {label: "磅单类型", prop: "poundType"},
        // {label: "异常状态", prop: "exceptionStatus"},
        {label: "负责人名称", prop: "principleName"},

      ],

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
      // 磅单表格数据
      poundList: [],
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
        poundNo: null,
        poundContainerCount: null,
        poundDate: null,
        poundWeight: null,
        poundException: null,
        poundType: null,
        exceptionStatus: null,
        principalId: null,
        principleName: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        poundNo: [{required: true, message: "磅单编号必填", trigger: 'blur'}],
        containerNo: [{type: 'string', required: true, message: "集装箱编号必填", trigger: 'blur'}],
        poundType: [{required: true, message: "磅单类型必填", trigger: 'change'}],
        principleName: [{required: true, message: "负责人必填", trigger: 'change'}],
        poundWeight: [{required: true, message: "磅重数量必填", trigger: 'blur'}],
        poundDate: [{required: true, message: "日期必填", trigger: 'change'}],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询磅单列表 */
    getList() {
      if (this.originalPage === '1') {
        this.loading = true;
        listPound(this.queryParams).then(response => {
          this.poundList = response.rows;
          this.total = response.total;
          this.loading = false;
        });
      } else {
        this.poundList = []
        this.loading = false;
      }

    },

    //获取集装箱关联磅单
    getPoundRelevance() {
      this.loading = true;
      this.queryParams.containerId = this.containerId
      this.queryParams.containerNo = this.containerNo
      listPound(this.queryParams).then(response => {
        let poundList = response.rows
        this.poundList = poundList;
        this.$emit('selectPoundOrdersData', poundList)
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
        poundId: null,
        containerId: null,
        containerNo: null,
        poundNo: null,
        poundContainerCount: 1,
        poundDate: null,
        poundWeight: null,
        poundException: null,
        poundType: null,
        exceptionStatus: null,
        principalId: null,
        principleName: null,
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
      this.ids = selection.map(item => item.poundId)
      this.single = selection.length !== 1
      this.ButtonState.Compare = selection.length !== 2;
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
      this.title = "添加磅单";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const poundId = row.poundId || this.ids
      getPound(poundId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改磅单";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.poundId != null) {
            updatePound(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addPound(this.form).then(response => {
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
      const poundIds = row.poundId || this.ids;
      this.$modal.confirm('是否确认删除磅单编号为"' + poundIds + '"的数据项？').then(function () {
        return delPound(poundIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/pound/export', {
        ...this.queryParams
      }, `pound_${new Date().getTime()}.xlsx`)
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
      console.log('row', row)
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

    selectUserClick(type) {
      if (type === '0') {
        this.select.input = true;
      } else if (type === '1') {
        this.select.query = true;
      }
      this.dialog.selectUser = true;
    },


    onUserSelect(row) {
      if (this.select.input) {
        this.form.principalId = row.userId;
        this.form.principleName = row.userName;
      }
      if (this.select.query) {
        this.queryParams.principalId = row.userId;
        this.queryParams.principleName = row.userName;
      }
      this.dialog.selectUser = false;
      this.select.input = false;
      this.select.query = false;
    },

    handleCompare(row) {
      const poundRawData = row.qualityId || this.ids[0];
      const poundCompareData = this.ids[1];
      this.poundRawData = this.getPoundId(poundRawData);
      this.poundCompareData = this.getPoundId(poundCompareData);
      this.dialog.selectDiffTable = true;
    },

    getPoundId(qualityId) {
      let CompareData = []
      getPound(qualityId).then(response => {
        CompareData.push(response.data)
      });
      return CompareData;
    },

    //清空子组件数据
    handleDeleteAllDetails() {
      this.poundList = []
    }


  }
};
</script>
<style scoped>

</style>
