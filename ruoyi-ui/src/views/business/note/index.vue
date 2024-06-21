<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="标题" prop="title">
        <el-input
          v-model="queryParams.title"
          placeholder="请输入标题"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="审核" prop="needSure">
        <el-select v-model="queryParams.needSure" placeholder="请选择审核" clearable>
          <el-option
            v-for="dict in dict.type.tn_examine"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="自动" prop="isAuto">
        <el-select v-model="queryParams.isAuto" placeholder="请选择自动" clearable>
          <el-option
            v-for="dict in dict.type.sys_yes_no"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="访问" prop="isVisible">
        <el-select v-model="queryParams.isVisible" placeholder="请选择访问" clearable>
          <el-option
            v-for="dict in dict.type.sys_yes_no"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="业务员ID" prop="businessId" v-show="false">
        <el-input
          v-model="queryParams.businessId"
          placeholder="请输入业务员ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="业务员" prop="businessName">
          <div @click="selectUserClick('1')">
              <el-input v-model="queryParams.businessName" placeholder="请选择我司负责人名称"
                        />
          </div>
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
          v-hasPermi="['business:note:add']"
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
          v-hasPermi="['business:note:edit']"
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
          v-hasPermi="['business:note:remove']"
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
          v-hasPermi="['business:note:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="noteList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="编号" prop="noteId" align="center"></el-table-column>
      <el-table-column label="轮播图" align="center" prop="banner" width="100">
        <template v-slot="scope">
          <image-preview :src="scope.row.banner" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="标题" align="center" prop="title"/>
      <el-table-column label="报名开始时间" align="center" prop="joinStartDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.joinStartDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="报名结束时间" align="center" prop="joinEndDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.joinEndDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="投票开始时间" align="center" prop="noteStartDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.noteStartDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="投票结束时间" align="center" prop="noteEndDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.noteEndDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="审核" align="center" prop="needSure">
        <template v-slot="scope">
          <dict-tag :options="dict.type.tn_examine" :value="scope.row.needSure"/>
        </template>
      </el-table-column>
      <el-table-column label="自动" align="center" prop="isAuto">
        <template v-slot="scope">
          <dict-tag :options="dict.type.sys_yes_no" :value="scope.row.isAuto"/>
        </template>
      </el-table-column>
      <el-table-column label="访问" align="center" prop="isVisible">
        <template v-slot="scope">
          <dict-tag :options="dict.type.sys_yes_no" :value="scope.row.isVisible"/>
        </template>
      </el-table-column>
      <el-table-column label="业务员名称" align="center" prop="businessName"/>
      <el-table-column align="center" class-name="small-padding fixed-width" label="操作" width="220">
        <template v-slot="scope">
          <el-button
            v-hasPermi="['business:note:edit']"
            icon="el-icon-s-promotion"
            size="mini"
            type="text"
            @click="onLink(scope.row)"
          >链接
          </el-button>
          <el-button
            v-hasPermi="['business:note:edit']"
            icon="el-icon-circle-plus"
            size="mini"
            type="text"
            @click="onSignUp"
          >报名
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['business:note:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['business:note:remove']"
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

    <!-- 添加或修改投票对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="轮播图" prop="banner">
              <image-upload v-model="form.banner"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="标题" prop="title">
              <el-input v-model="form.title" placeholder="请输入标题"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="报名开始时间" prop="joinStartDate">
              <el-date-picker clearable
                              v-model="form.joinStartDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择报名开始时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="报名结束时间" prop="joinEndDate">
              <el-date-picker clearable
                              v-model="form.joinEndDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择报名结束时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="投票开始时间" prop="noteStartDate">
              <el-date-picker clearable
                              v-model="form.noteStartDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择投票开始时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="投票结束时间" prop="noteEndDate">
              <el-date-picker clearable
                              v-model="form.noteEndDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择投票结束时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="每人最多投票数量" prop="personNoteMaxCount">
              <el-input v-model="form.personNoteMaxCount" placeholder="请输入每人最多投票数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="每人每天最多投票数量" prop="personDayNoteMaxCount">
              <el-input v-model="form.personDayNoteMaxCount" placeholder="请输入每人每天最多投票数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="每人对一选手最多投票数量" prop="personOneNoteMaxCount">
              <el-input v-model="form.personOneNoteMaxCount" placeholder="请输入每人对一选手最多投票数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="审核" prop="needSure">
              <el-radio-group v-model="form.needSure">
                <el-radio :label="'0'">不需要</el-radio>
                <el-radio :label="'1'">需要</el-radio>

              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="公告内容" prop="notice">
              <el-input v-model="form.notice" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="投票内容介绍">
              <editor v-model="form.introduce" :min-height="192"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="奖品设置">
              <editor v-model="form.prizeSet" :min-height="192"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="排序权重" prop="sortWeight">
              <el-input v-model="form.sortWeight" placeholder="请输入排序权重"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="自动" prop="isAuto">
              <el-select v-model="form.isAuto" placeholder="请选择自动">
                <el-option
                  v-for="dict in dict.type.sys_yes_no"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="访问" prop="isVisible">
              <el-select v-model="form.isVisible" placeholder="请选择访问">
                <el-option
                  v-for="dict in dict.type.sys_yes_no"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="负责人" prop="businessName">
              <div @click="selectUserClick('0')" >
                <el-input v-model="form.businessName" placeholder="请选择业务员名称" readonly/>
              </div>
            </el-form-item>
<!--            <el-form-item label="业务员" prop="businessName">-->
<!--              <el-input v-model="form.businessName" placeholder="请输入业务员名称"/>-->
<!--            </el-form-item>-->
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <el-dialog title="选择参与人" :visible.sync="dialog.selectUser" width="60vw" append-to-body>
      <User :singleSelect="true" @onSingleSelect="onUserSelect"/>
    </el-dialog>
    <el-dialog :visible.sync="dialog.selectLink" append-to-body title="链接信息" width="35vw">
      <div style="margin-left: 20px">
        <vue-qr :logoScale="0.3" :margin="0" :size="200" :text="downloadData.url" colorDark="#000000" colorLight="#fff"></vue-qr>
      </div>
      <div style="margin-top: 20px">
        <el-input />
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button @click="onOff">取 消</el-button>
        <el-button type="primary" @click="onOff">确 定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {listNote, getNote, delNote, addNote, updateNote} from "@/api/business/note";
import User from "@/views/system/user/index.vue";
import vueQr from 'vue-qr'
export default {
  name: "Note",
  components: {User,vueQr},
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
  },
  dicts: ['sys_yes_no','tn_examine'],
  data() {

    return {
      downloadData: {
        // url: 'https://www.baidu.com/',   // 扫码访问的链接地址
        url: process.env.VUE_APP_BASE_API
      },
      dialog: {
        selectUser: false,
        selectLink:false,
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
      // 投票表格数据
      noteList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        banner: null,
        title: null,
        joinStartDate: null,
        joinEndDate: null,
        noteStartDate: null,
        noteEndDate: null,
        personNoteMaxCount: null,
        personDayNoteMaxCount: null,
        personOneNoteMaxCount: null,
        needSure: null,
        notice: null,
        introduce: null,
        prizeSet: null,
        sortWeight: null,
        isAuto: null,
        isVisible: null,
        businessId: null,
        businessName: null,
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
    /** 查询投票列表 */
    getList() {
      this.loading = true;
      listNote(this.queryParams).then(response => {
        this.noteList = response.rows;
        console.log('投票列表',response.rows)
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
        noteId: null,
        banner: null,
        title: null,
        joinStartDate: null,
        joinEndDate: null,
        noteStartDate: null,
        noteEndDate: null,
        personNoteMaxCount: null,
        personDayNoteMaxCount: null,
        personOneNoteMaxCount: null,
        needSure: null,
        notice: null,
        introduce: null,
        prizeSet: null,
        remark: null,
        sortWeight: null,
        isAuto: null,
        isVisible: null,
        businessId: null,
        businessName: null,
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
      this.ids = selection.map(item => item.noteId)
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
      this.title = "添加投票";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const noteId = row.noteId || this.ids
      getNote(noteId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改投票";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.noteId != null) {
            updateNote(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addNote(this.form).then(response => {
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
      const noteIds = row.noteId || this.ids;
      this.$modal.confirm('是否确认删除投票编号为"' + noteIds + '"的数据项？').then(function () {
        return delNote(noteIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/note/export', {
        ...this.queryParams
      }, `note_${new Date().getTime()}.xlsx`)
    },
    onUserSelect(row) {
      if (this.select.input) {
        this.form.businessId = row.userId;
        this.form.businessName = row.userName;
      }
      if (this.select.query) {
        this.queryParams.businessId = row.userId;
        this.queryParams.businessName = row.userName;
      }
      this.dialog.selectUser = false;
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
    onSignUp(){
      this.$router.push("/note/player")
    },
    onLink(row){
      // console.log('row1111',row)
      // console.log('url',this.downloadData.url)
      this.dialog.selectLink = true
    },
    onOff(){
      this.dialog.selectLink = false
    }
  }
};
</script>
