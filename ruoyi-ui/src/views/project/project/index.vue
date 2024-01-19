<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="项目名称" prop="projectName">
        <el-input
          v-model="queryParams.projectName"
          placeholder="请输入项目名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="项目类型" prop="projectType">
        <el-select v-model="queryParams.projectType" placeholder="请选择项目类型" clearable>
          <el-option
            v-for="dict in dict.type.bm_project_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="项目状态" prop="projectStatus">
        <el-select v-model="queryParams.projectStatus" placeholder="请选择项目状态" clearable>
          <el-option
            v-for="dict in dict.type.bm_project_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="开始时间">
        <el-date-picker
          v-model="daterangeStartDate"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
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
          v-hasPermi="['project:project:add']"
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
          v-hasPermi="['project:project:edit']"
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
          v-hasPermi="['project:project:remove']"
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
          v-hasPermi="['project:project:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="projectList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="渠道名称" align="center" prop="channelName"/>
      <el-table-column label="项目名称" align="center" prop="projectName"/>
      <el-table-column label="项目类型" align="center" prop="projectType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.bm_project_type" :value="scope.row.projectType"/>
        </template>
      </el-table-column>
      <el-table-column label="项目状态" align="center" prop="projectStatus">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.bm_project_status" :value="scope.row.projectStatus"/>
        </template>
      </el-table-column>
      <el-table-column label="预算" align="center" prop="budget"/>
      <el-table-column label="项目期限" align="center" prop="workDay"/>
      <el-table-column label="开始时间" align="center" prop="startDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.startDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['project:project:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['project:project:remove']"
          >删除
          </el-button>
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

    <!-- 添加或修改项目对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="60vw" append-to-body>
      <el-form ref="form" label-position="left" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="项目名称" prop="projectName">
              <el-input v-model="form.projectName" placeholder="请输入项目名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="渠道名称" prop="channelName" @click="selectChannel">
              <div @click="selectChannel">
                <el-input v-model="form.channelName" placeholder="请输入渠道名称" readonly/>
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="项目类型" prop="projectType">
              <el-select v-model="form.projectType" placeholder="请选择项目类型">
                <el-option
                  v-for="dict in dict.type.bm_project_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="项目状态" prop="projectStatus">
              <el-select v-model="form.projectStatus" placeholder="请选择项目状态">
                <el-option
                  v-for="dict in dict.type.bm_project_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="预算" prop="budget">
              <el-input v-model="form.budget" placeholder="请输入预算"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="项目期限" prop="workDay">
              <el-input v-model="form.workDay" placeholder="请输入项目期限"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="开始时间" prop="startDate">
              <el-date-picker clearable
                              v-model="form.startDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择开始时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="交付时间" prop="deliverDate">
              <el-date-picker clearable
                              v-model="form.deliverDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择交付时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="实际结束时间" prop="endDate">
              <el-date-picker clearable
                              v-model="form.endDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择实际结束时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注">
              <editor v-model="form.remark" :min-height="192"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-divider content-position="center">款项信息</el-divider>
            <el-row :gutter="10" class="mb8">
              <el-col :span="1.5">
                <el-button type="primary" icon="el-icon-plus" size="mini" @click="handleAddPayment">添加</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" icon="el-icon-delete" size="mini" @click="handleDeletePayment">删除</el-button>
              </el-col>
            </el-row>
            <el-table :data="paymentList" :row-class-name="rowPaymentIndex"
                      @selection-change="handlePaymentSelectionChange" ref="payment">
              <el-table-column type="selection" width="50" align="center"/>
              <el-table-column label="序号" align="center" prop="index" width="50"/>
              <el-table-column label="款项类型" prop="paymentType" width="150">
                <template slot-scope="scope">
                  <el-select v-model="scope.row.paymentType" placeholder="请选择款项类型">
                    <el-option
                      v-for="dict in dict.type.bm_payment_type"
                      :key="dict.value"
                      :label="dict.label"
                      :value="dict.value"
                    ></el-option>
                  </el-select>
                </template>
              </el-table-column>
              <el-table-column label="款项金额" prop="amount" width="150">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.amount" placeholder="请输入款项金额"/>
                </template>
              </el-table-column>
              <el-table-column label="款项状态" prop="paymentStatus" width="150">
                <template slot-scope="scope">
                  <el-select v-model="scope.row.paymentStatus" placeholder="请选择款项状态">
                    <el-option
                      v-for="dict in dict.type.bm_payment_status"
                      :key="dict.value"
                      :label="dict.label"
                      :value="dict.value"
                    ></el-option>
                  </el-select>
                </template>
              </el-table-column>
            </el-table>
          </el-col>
          <el-col :span="12">
            <el-divider content-position="center">参与者信息</el-divider>
            <el-row :gutter="10" class="mb8">
              <el-col :span="1.5">
                <el-button type="primary" icon="el-icon-plus" size="mini" @click="handleAddPartner">添加</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" icon="el-icon-delete" size="mini" @click="handleDeletePartner">删除</el-button>
              </el-col>
            </el-row>
            <el-table :data="partnerList" :row-class-name="rowPartnerIndex"
                      @selection-change="handlePartnerSelectionChange" ref="partner">
              <el-table-column type="selection" width="50" align="center"/>
              <el-table-column label="序号" align="center" prop="index" width="50"/>
              <el-table-column label="参与人" prop="userName" width="150">
                <template slot-scope="scope">
                  <div @click="selectPartner(scope.$index)">
                    <el-input v-model="scope.row.userName" placeholder="请选择参与人" readonly/>
                  </div>
                </template>
              </el-table-column>
              <el-table-column label="参与者类型" prop="partnerType" width="150">
                <template slot-scope="scope">
                  <el-select v-model="scope.row.partnerType" placeholder="请选择参与者类型">
                    <el-option
                      v-for="dict in dict.type.bm_partner_type"
                      :key="dict.value"
                      :label="dict.label"
                      :value="dict.value"
                    ></el-option>
                  </el-select>
                </template>
              </el-table-column>
              <el-table-column label="分成方式" prop="allocateType" width="150">
                <template slot-scope="scope">
                  <el-select v-model="scope.row.allocateType" placeholder="请选择分成方式">
                    <el-option
                      v-for="dict in dict.type.bm_partner_allocate"
                      :key="dict.value"
                      :label="dict.label"
                      :value="dict.value"
                    ></el-option>
                  </el-select>
                </template>
              </el-table-column>
              <el-table-column label="分配值" prop="allocate" width="150">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.allocate" placeholder="请输入分配值"/>
                </template>
              </el-table-column>
            </el-table>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <!-- 渠道选择对话框 -->
    <el-dialog title="选择渠道" :visible.sync="channelSelect.open" width="60vw" append-to-body>
      <channel :single-select="true" @onSingleSelect="onChannelSelect"/>
    </el-dialog>
    <!-- 参与人选择对话框 -->
    <el-dialog title="选择参与人" :visible.sync="partnerSelect.open" width="60vw" append-to-body>
      <user :single-select="true" @onSingleSelect="onPartnerSelect"/>
    </el-dialog>


  </div>
</template>

<script>
import {addProject, delProject, getProject, listProject, updateProject} from "@/api/project/project";
import Channel from "@/views/project/channel/index.vue";
import User from "@/views/system/user/index.vue";

export default {
  name: "Project",
  components: {User, Channel},
  dicts: ['bm_project_status', 'bm_payment_type', 'bm_project_type', 'bm_payment_status', 'bm_partner_type', 'bm_partner_allocate'],
  data() {
    return {
      channelSelect: {
        open: false,
      },
      partnerSelect: {
        open: false,
      },
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 款项选中数据
      checkedPayment: [],
      // 参与者选中数据
      checkedPartner: [],
      partnerSelectRow: {
        userId: "",
        userName: "",
      },
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 项目表格数据
      projectList: [],
      // 款项表格数据
      paymentList: [],
      // 参与者表格数据
      partnerList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 更新时间时间范围
      daterangeStartDate: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        projectName: null,
        projectType: null,
        projectStatus: null,
        budget: null,
        workDay: null,
        startDate: null,
        updateTime: null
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
    /** 查询项目列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.daterangeStartDate && '' != this.daterangeStartDate) {
        this.queryParams.params["beginStartDate"] = this.daterangeStartDate[0];
        this.queryParams.params["endStartDate"] = this.daterangeStartDate[1];
      }
      listProject(this.queryParams).then(response => {
        this.projectList = response.rows;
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
        projectId: null,
        projectName: null,
        projectType: null,
        projectStatus: null,
        budget: null,
        workDay: null,
        startDate: null,
        deliverDate: null,
        endDate: null,
        remark: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      };
      this.paymentList = [];
      this.partnerList = [];
      this.resetForm("form");
    },
    selectChannel(row) {
      this.channelSelect.open = true;
    },
    onChannelSelect(row) {
      this.form.channelId = row.channelId;
      this.form.channelName = row.channelName;
      this.channelSelect.open = false;
    },
    selectPartner(index) {
      console.log(this.partnerList)
      this.partnerSelectRow = this.partnerList[index];
      this.partnerSelect.open = true;
    },
    onPartnerSelect(row) {
      console.log('userInfo',row)
      console.log('selectPartner',this.partnerSelectRow)
      this.partnerSelectRow.userId = row.userId;
      this.partnerSelectRow.userName = row.nickName;
      this.partnerSelect.open = false;
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.daterangeStartDate = [];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.projectId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加项目";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const projectId = row.projectId || this.ids
      getProject(projectId).then(response => {
        this.form = response.data;
        this.paymentList = response.data.paymentList;
        this.partnerList = response.data.partnerList;
        this.open = true;
        this.title = "修改项目";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.form.paymentList = this.paymentList;
          this.form.partnerList = this.partnerList;
          if (this.form.projectId != null) {
            updateProject(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addProject(this.form).then(response => {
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
      const projectIds = row.projectId || this.ids;
      this.$modal.confirm('是否确认删除项目编号为"' + projectIds + '"的数据项？').then(function () {
        return delProject(projectIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 款项序号 */
    rowPaymentIndex({row, rowIndex}) {
      row.index = rowIndex + 1;
    },
    /** 款项添加按钮操作 */
    handleAddPayment() {
      let obj = {};
      obj.paymentType = "";
      obj.amount = "";
      obj.paymentStatus = "";
      this.paymentList.push(obj);
    },
    /** 款项删除按钮操作 */
    handleDeletePayment() {
      if (this.checkedPayment.length == 0) {
        this.$modal.msgError("请先选择要删除的款项数据");
      } else {
        const paymentList = this.paymentList;
        const checkedPayment = this.checkedPayment;
        this.paymentList = paymentList.filter(function (item) {
          return checkedPayment.indexOf(item.index) == -1
        });
      }
    },
    /** 复选框选中数据 */
    handlePaymentSelectionChange(selection) {
      this.checkedPayment = selection.map(item => item.index)
    },
    /** 参与者序号 */
    rowPartnerIndex({row, rowIndex}) {
      row.index = rowIndex + 1;
    },
    /** 参与者添加按钮操作 */
    handleAddPartner() {
      let obj = {};
      obj.userId = "";
      obj.userName = "";
      obj.partnerType = "";
      obj.allocateType = "";
      obj.allocate = "";
      this.partnerList.push(obj);
    },
    /** 参与者删除按钮操作 */
    handleDeletePartner() {
      if (this.checkedPartner.length == 0) {
        this.$modal.msgError("请先选择要删除的参与者数据");
      } else {
        const partnerList = this.partnerList;
        const checkedPartner = this.checkedPartner;
        this.partnerList = partnerList.filter(function (item) {
          return checkedPartner.indexOf(item.index) == -1
        });
      }
    },
    /** 复选框选中数据 */
    handlePartnerSelectionChange(selection) {
      this.checkedPartner = selection.map(item => item.index)
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('project/project/export', {
        ...this.queryParams
      }, `project_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
