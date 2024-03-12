<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch"  label-width="68px">

      <el-form-item label="拜访状态" prop="visitStatus">
        <el-select v-model="queryParams.visitStatus" placeholder="请选择拜访状态" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_company_visit_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>

      <el-form-item label="负责人" prop="responsePersonName">

        <div  @click="selectUserClick('1')">
          <el-input v-model="queryParams.responsePersonName"  placeholder="请输入我司负责人名称"  />
        </div>

      </el-form-item>
      <el-form-item label="拜访时间">
        <el-date-picker
          v-model="daterangeVisitDate"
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
          v-hasPermi="['business:visit_record:add']"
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
          v-hasPermi="['business:visit_record:edit']"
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
          v-hasPermi="['business:visit_record:remove']"
        >删除</el-button>
      </el-col>
<!--      <el-col :span="1.5">-->
<!--        <el-button-->
<!--          type="warning"-->
<!--          plain-->
<!--          icon="el-icon-download"-->
<!--          size="mini"-->
<!--          @click="handleExport"-->
<!--          v-hasPermi="['business:visit_record:export']"-->
<!--        >导出</el-button>-->
<!--      </el-col>-->
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="visit_recordList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column label="No." type="index"  width="50"></el-table-column>
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="拜访记录id" align="center" prop="storageAgreementId" />
<!--      <el-table-column label="客户id" align="center" prop="companyId" />-->
      <el-table-column label="客户名称" align="center" prop="companyName" />
      <el-table-column label="拜访状态" align="center" prop="visitStatus">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_company_visit_status" :value="scope.row.visitStatus"/>
        </template>
      </el-table-column>
<!--      <el-table-column label="我司负责人id" align="center" prop="responsePersonId" />-->
      <el-table-column label="我司负责人名称" align="center" prop="responsePersonName" />
      <el-table-column label="拜访时间" align="center" prop="visitDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.visitDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['business:visit_record:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['business:visit_record:remove']"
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

    <!-- 添加或修改拜访记录对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
<!--          <el-col :span="6">-->
<!--            <el-form-item label="客户id" prop="companyId">-->
<!--              <el-input v-model="form.companyId" placeholder="请输入客户id" />-->
<!--            </el-form-item>-->
<!--          </el-col>-->
          <el-col :span="6">
<!--            <el-form-item label="客户名称" prop="companyName">-->
<!--              <el-input v-model="form.companyName" placeholder="请输入客户名称" />-->
<!--            </el-form-item>-->
          </el-col>
          <el-col :span="6">
            <el-form-item label="拜访状态" prop="visitStatus">
              <el-select v-model="form.visitStatus" placeholder="请选择拜访状态">
                <el-option
                  v-for="dict in dict.type.jiayuhua_company_visit_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
<!--          <el-col :span="6">-->
<!--            <el-form-item label="我司负责人id" prop="responsePersonId">-->
<!--              <el-input v-model="form.responsePersonId" placeholder="请输入我司负责人id" />-->
<!--            </el-form-item>-->
<!--          </el-col>-->
          <el-col :span="6">

            <div @click="selectUserClick('0')">
              <el-form-item label="负责人" prop="responsePersonName">
                <el-input v-model="form.responsePersonName"  placeholder="请选择我司负责人名称" readonly/>
              </el-form-item>
            </div>





<!--              <User></User>-->

          </el-col>
          <el-col :span="6">
            <el-form-item label="拜访时间" prop="visitDate">
              <el-date-picker clearable
                              v-model="form.visitDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择拜访时间">
              </el-date-picker>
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
    <el-dialog :visible.sync="UniversalState.PersonState.PersonOpen" width="60vw" append-to-body>

      <User :single-select="true" @onSingleSelect="onUserSelect"></User>
    </el-dialog>

  </div>
</template>

<script>
import { listVisit_record, getVisit_record, delVisit_record, addVisit_record, updateVisit_record } from "@/api/business/visit_record";
import User from "@/views/system/user/index.vue";
export default {
  name: "Visit_record",
  components: {User},
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
    passValue: Object,
  },
  dicts: ['jiayuhua_company_visit_status'],
  data() {
    return {
      //通用状态
      UniversalState:{
        PersonState:{
          PersonOpen:false,

        },

      },
      select: {
        input: false,
        query: false,
      },
      userRow:{},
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
      // 拜访记录表格数据
      visit_recordList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 备注时间范围
      daterangeVisitDate: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        companyId: null,
        companyName: null,
        visitStatus: null,
        responsePersonId: null,
        responsePersonName: null,
        visitDate: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
      }
    };
  },
  created() {

  },

  // mounted: function () {
  //   this.$nextTick(function () {
  //     this.$on('childMethod', function () {
  //       console.log('监听成功')
  //     })
  //   })
  // },

  methods: {
    ziSublime(row) {
      // 自组件的点击事件
      this.userRow = row
      this.getList()
    },
    /** 查询拜访记录列表 */
    getList() {
      let _that = this
      _that.loading = true;
      _that.queryParams.params = {};
      //this.queryParams.companyId = row.companyId
      // this.queryParams.companyName = row.companyName

      if (null != _that.daterangeVisitDate && '' != _that.daterangeVisitDate) {
        _that.queryParams.params["beginVisitDate"] = _that.daterangeVisitDate[0];
        _that.queryParams.params["endVisitDate"] = _that.daterangeVisitDate[1];
      }
      listVisit_record(_that.queryParams).then(response => {
        _that.visit_recordList = response.rows;
          for (let i = 0; i <_that.visit_recordList.length ; i++) {
            _that.visit_recordList[i].companyName = _that.userRow.companyName
            _that.visit_recordList[i].companyId = _that.userRow.companyId
          }
        //this.visit_recordList.companyName = this.passValue.companyName
        _that.total = response.total;
        _that.loading = false;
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
        storageAgreementId: null,
        companyId: null,
        companyName: null,
        visitStatus: null,
        responsePersonId: null,
        responsePersonName: null,
        visitDate: null,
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
      this.daterangeVisitDate = [];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.storageAgreementId)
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
      this.title = "添加拜访记录";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const storageAgreementId = row.storageAgreementId || this.ids
      getVisit_record(storageAgreementId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改拜访记录";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.form.companyName = this.userRow.companyName
          this.form.companyId = this.userRow.companyId
          if (this.form.storageAgreementId != null) {
            updateVisit_record(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addVisit_record(this.form).then(response => {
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
      const storageAgreementIds = row.storageAgreementId || this.ids;
      this.$modal.confirm('是否确认删除拜访记录编号为"' + storageAgreementIds + '"的数据项？').then(function() {
        return delVisit_record(storageAgreementIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/visit_record/export', {
        ...this.queryParams
      }, `visit_record_${new Date().getTime()}.xlsx`)
    },

    onUserSelect(row) {
      if (this.select.input) {
        this.form.responsePersonId = row.userId;
        this.form.responsePersonName = row.nickName;
      }
      if (this.select.query) {

        this.queryParams.responsePersonId = row.userId;
        this.queryParams.responsePersonName = row.nickName;
      }
      this.UniversalState.PersonState.PersonOpen = false;
      this.select.input = false;
      this.select.query = false;
    },

    selectUserClick(type) {
      if (type === '0') {
        this.select.input = true;
      } else if (type === '1') {
        this.select.query = true;
      }
      this.UniversalState.PersonState.PersonOpen = true;
    },


  }
};
</script>

