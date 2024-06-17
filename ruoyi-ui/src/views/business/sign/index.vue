<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="活动id" prop="activityId" v-show="false">
        <el-input
          v-model="queryParams.activityId"
          placeholder="请输入活动id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="活动id" prop="userId" v-show="false">
        <el-input
          v-model="queryParams.userId"
          placeholder="请输入活动id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="活动名称" prop="activityName">
        <el-input
          v-model="queryParams.activityName"
          placeholder="请输入活动名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="姓名" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="请输入姓名"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="手机号码" prop="phone">
        <el-input
          v-model="queryParams.phone"
          placeholder="请输入手机号码"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="身份证" prop="licence">
        <el-input
          v-model="queryParams.licence"
          placeholder="请输入身份证号码"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="报名状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="报名状态" clearable>
          <el-option
            v-for="dict in dict.type.dp_activity_sign"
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
          v-hasPermi="['business:sign:add']"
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
          v-hasPermi="['business:sign:edit']"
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
          v-hasPermi="['business:sign:remove']"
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
          v-hasPermi="['business:sign:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="signList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="活动名称" align="center" prop="activityName"/>
      <el-table-column label="姓名" align="center" prop="name"/>
      <el-table-column label="性别" align="center" prop="sex">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_user_sex" :value="scope.row.sex"/>
        </template>
      </el-table-column>
      <el-table-column label="微信" align="center" prop="wechat"/>
      <el-table-column label="qq" align="center" prop="qq"/>
      <el-table-column label="职业" align="center" prop="job"/>
      <el-table-column label="学历" align="center" prop="edu">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.dp_educational_background" :value="scope.row.edu"/>
        </template>
      </el-table-column>
      <el-table-column label="婚姻状况" align="center" prop="marry">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.dp_marital_status" :value="scope.row.marry"/>
        </template>
      </el-table-column>
      <el-table-column label="身高" align="center" prop="height"/>
      <el-table-column label="报名状态:" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.dp_activity_sign" :value="scope.row.status" @click.native="onStatus(scope.row)"/>
        </template>
      </el-table-column>
      <el-table-column label="报名费用" align="center" prop="fee"/>
      <el-table-column label="是否签到" align="center" prop="sign"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['business:sign:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['business:sign:remove']"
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

    <!-- 添加或修改报名对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <!--          <el-col :span="6">-->
          <!--            <el-form-item label="活动id" prop="userId">-->
          <!--              <el-input v-model="form.userId" placeholder="请输入活动id"/>-->
          <!--            </el-form-item>-->
          <!--          </el-col>-->
          <el-col :span="6">
            <el-form-item label="活动名称" prop="activityName">
              <el-input v-model="form.activityName" placeholder="请输入活动名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="姓名" prop="name">
              <el-input v-model="form.name" placeholder="请输入姓名"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="手机号码" prop="phone">
              <el-input v-model="form.phone" placeholder="请输入手机号码"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="身份证号码" prop="licence">
              <el-input v-model="form.licence" placeholder="请输入身份证号码"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="性别" prop="sex">
              <el-select v-model="form.sex" placeholder="请选择性别">
                <el-option
                  v-for="dict in dict.type.sys_user_sex"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="婚姻状况:" prop="marry">
              <el-select v-model="form.marry" placeholder="请选择婚姻状况">
                <el-option
                  v-for="dict in dict.type.dp_marital_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="微信" prop="wechat">
              <el-input v-model="form.wechat" placeholder="请输入微信"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="qq" prop="qq">
              <el-input v-model="form.qq" placeholder="请输入qq"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="职业" prop="job">
              <el-input v-model="form.job" placeholder="请输入职业"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="学历" prop="edu">
              <el-select v-model="form.edu" placeholder="请选择学历">
                <el-option
                  v-for="dict in dict.type.dp_educational_background"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="身高" prop="height">
              <el-input type="number" v-model.number="form.height" min="0" placeholder="请输入身高"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="报名费用" prop="fee">
              <el-input type="number" v-model.number="form.fee" placeholder="请输入报名费用"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="是否签到" prop="sign">
              <el-input v-model="form.sign" placeholder="请输入是否签到"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="报名状态" prop="status">
              <el-select v-model="form.status" placeholder="请选择报名状态">
                <el-option
                  v-for="dict in dict.type.dp_activity_sign"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <el-dialog
      title="修改状态"
      :visible.sync="dialog.updateState"
      width="50%"
      append-to-body
    >
      <el-form :model="form" label-width="100px">
        <el-row :gutter="10">
          <el-col :span="6">
            <el-form-item label="活动名称" prop="activityName">
              <el-input v-model="form.activityName" :disabled="true"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="姓名" prop="name">
              <el-input v-model="form.name" :disabled="true"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="报名状态" prop="status">
              <el-select v-model="registrationStatus">
                <el-option
                  v-for="dict in dict.type.dp_activity_sign"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitStatus">确 定</el-button>
        <el-button @click="cancelStatus">取 消</el-button>
      </div>

    </el-dialog>
  </div>
</template>

<script>
import {addSign, delSign, getSign, listSign, updateSign} from "@/api/business/sign";

export default {
  name: "Sign",
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
  },
  dicts: ['dp_activity_sign', 'dp_educational_background', 'dp_marital_status', 'sys_user_sex'],
  data() {
    return {
      // 遮罩层
      loading: true,
      dialog: {
        updateState: false
      },
      registrationStatus: null,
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
      // 报名表格数据
      signList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        activityId: null,
        userId: null,
        activityName: null,
        name: null,
        sex: null,
        phone: null,
        licence: null,
        marry: null,
        wechat: null,
        qq: null,
        job: null,
        edu: null,
        height: null,
        status: null,
        fee: null,
        sign: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        activityName: [
          {required: true, message: "活动名称不能为空", trigger: "blur"}
        ],
        name: [
          {required: true, message: "姓名不能为空", trigger: "blur"}
        ],
        phone: [
          {required: true, message: "手机号码不能为空", trigger: "blur"}
        ],
        licence: [
          {required: true, message: "身份证号码不能为空", trigger: "blur"}
        ],
        status: [
          {required: true, message: "支付状态不能为空", trigger: "change"}
        ],
        marry: [
          {required: true, message: "婚姻状况不能为空", trigger: "change"}
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询报名列表 */
    getList() {
      this.loading = true;
      listSign(this.queryParams).then(response => {
        this.signList = response.rows;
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
        relId: null,
        activityId: null,
        userId: null,
        activityName: null,
        name: null,
        sex: null,
        phone: null,
        licence: null,
        marry: null,
        wechat: null,
        qq: null,
        job: null,
        edu: null,
        height: null,
        status: null,
        fee: null,
        sign: null,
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
      this.ids = selection.map(item => item.relId)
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
      this.reset();
      this.open = true;
      this.title = "添加报名";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const relId = row.relId || this.ids
      getSign(relId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改报名";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.relId != null) {
            updateSign(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addSign(this.form).then(response => {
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
      const relIds = row.relId || this.ids;
      this.$modal.confirm('是否确认删除报名编号为"' + relIds + '"的数据项？').then(function () {
        return delSign(relIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/sign/export', {
        ...this.queryParams
      }, `sign_${new Date().getTime()}.xlsx`)
    },
    onStatus(row) {
      this.form = row
      this.registrationStatus = row.status
      this.dialog.updateState = true

    },
    submitStatus() {
      if (this.form.activityId != null) {
        this.form.status = this.registrationStatus
        updateSign(this.form).then(response => {
          this.$modal.msgSuccess("修改成功");
          this.dialog.updateState = false;
          this.getList();
        });
      }
    },
    cancelStatus() {
      this.dialog.updateState = false;
      this.reset();
    },
  }
};
</script>
