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
      <el-form-item label="报名开始时间" prop="joinStartDate">
        <el-date-picker clearable
                        v-model="queryParams.joinStartDate"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择报名开始时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="报名结束时间" prop="joinEndDate">
        <el-date-picker clearable
                        v-model="queryParams.joinEndDate"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择报名结束时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="投票开始时间" prop="noteStartDate">
        <el-date-picker clearable
                        v-model="queryParams.noteStartDate"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择投票开始时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="投票结束时间" prop="noteEndDate">
        <el-date-picker clearable
                        v-model="queryParams.noteEndDate"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择投票结束时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="每人最多投票数量" prop="personNoteMaxCount">
        <el-input
          v-model="queryParams.personNoteMaxCount"
          placeholder="请输入每人最多投票数量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="每人每天最多投票数量" prop="personDayNoteMaxCount">
        <el-input
          v-model="queryParams.personDayNoteMaxCount"
          placeholder="请输入每人每天最多投票数量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="每人对一选手最多投票数量" prop="personOneNoteMaxCount">
        <el-input
          v-model="queryParams.personOneNoteMaxCount"
          placeholder="请输入每人对一选手最多投票数量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="报名是否需要审核: 0-不需要;1-需要" prop="needSure">
        <el-select v-model="queryParams.needSure" placeholder="请选择报名是否需要审核: 0-不需要;1-需要" clearable>
          <el-option
            v-for="dict in dict.type.sys_yes_no"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="排序权重" prop="sortWeight">
        <el-input
          v-model="queryParams.sortWeight"
          placeholder="请输入排序权重"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="是否自动增长: 0-不自动;1-自动" prop="isAuto">
        <el-select v-model="queryParams.isAuto" placeholder="请选择是否自动增长: 0-不自动;1-自动" clearable>
          <el-option
            v-for="dict in dict.type.sys_yes_no"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="是否可访问: 0-可访问;1-不可访问" prop="isVisible">
        <el-select v-model="queryParams.isVisible" placeholder="请选择是否可访问: 0-可访问;1-不可访问" clearable>
          <el-option
            v-for="dict in dict.type.sys_yes_no"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="业务员ID" prop="businessId">
        <el-input
          v-model="queryParams.businessId"
          placeholder="请输入业务员ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="业务员名称" prop="businessName">
        <el-input
          v-model="queryParams.businessName"
          placeholder="请输入业务员名称"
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
      <el-table-column label="投票id" align="center" prop="noteId"/>
      <el-table-column label="轮播图" align="center" prop="banner" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.banner" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="标题" align="center" prop="title"/>
      <el-table-column label="报名开始时间" align="center" prop="joinStartDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.joinStartDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="报名结束时间" align="center" prop="joinEndDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.joinEndDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="投票开始时间" align="center" prop="noteStartDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.noteStartDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="投票结束时间" align="center" prop="noteEndDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.noteEndDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="每人最多投票数量" align="center" prop="personNoteMaxCount"/>
      <el-table-column label="每人每天最多投票数量" align="center" prop="personDayNoteMaxCount"/>
      <el-table-column label="每人对一选手最多投票数量" align="center" prop="personOneNoteMaxCount"/>
      <el-table-column label="报名是否需要审核: 0-不需要;1-需要" align="center" prop="needSure">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_yes_no" :value="scope.row.needSure"/>
        </template>
      </el-table-column>
      <el-table-column label="公告内容" align="center" prop="notice"/>
      <el-table-column label="投票内容介绍" align="center" prop="introduce"/>
      <el-table-column label="奖品设置" align="center" prop="prizeSet"/>
      <el-table-column label="备注" align="center" prop="remark"/>
      <el-table-column label="排序权重" align="center" prop="sortWeight"/>
      <el-table-column label="是否自动增长: 0-不自动;1-自动" align="center" prop="isAuto">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_yes_no" :value="scope.row.isAuto"/>
        </template>
      </el-table-column>
      <el-table-column label="是否可访问: 0-可访问;1-不可访问" align="center" prop="isVisible">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_yes_no" :value="scope.row.isVisible"/>
        </template>
      </el-table-column>
      <el-table-column label="业务员ID" align="center" prop="businessId"/>
      <el-table-column label="业务员名称" align="center" prop="businessName"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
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
            <el-form-item label="报名是否需要审核: 0-不需要;1-需要" prop="needSure">
              <el-select v-model="form.needSure" placeholder="请选择报名是否需要审核: 0-不需要;1-需要">
                <el-option
                  v-for="dict in dict.type.sys_yes_no"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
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
            <el-form-item label="是否自动增长: 0-不自动;1-自动" prop="isAuto">
              <el-select v-model="form.isAuto" placeholder="请选择是否自动增长: 0-不自动;1-自动">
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
            <el-form-item label="是否可访问: 0-可访问;1-不可访问" prop="isVisible">
              <el-select v-model="form.isVisible" placeholder="请选择是否可访问: 0-可访问;1-不可访问">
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
            <el-form-item label="业务员ID" prop="businessId">
              <el-input v-model="form.businessId" placeholder="请输入业务员ID"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="业务员名称" prop="businessName">
              <el-input v-model="form.businessName" placeholder="请输入业务员名称"/>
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
import {listNote, getNote, delNote, addNote, updateNote} from "@/api/business/note";

export default {
  name: "Note",
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
  },
  dicts: ['sys_yes_no'],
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
    }
  }
};
</script>
