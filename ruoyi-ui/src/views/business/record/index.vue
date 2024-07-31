<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="选手编号" prop="playerId">
        <div @click="selectCustomPlayerClick('1')">
          <el-input v-model="queryParams.playerId" placeholder="请选择选手编号"
          />
        </div>

      </el-form-item>
      <el-form-item label="投票编号" prop="noteId">
        <div @click="selectCustomNoteClick('1')">
          <el-input v-model="queryParams.noteId" placeholder="请选择投票编号"
          />
        </div>
      </el-form-item>
<!--      <el-form-item label="选手名称" prop="playerName">-->
<!--        <el-input-->
<!--          v-model="queryParams.playerName"-->
<!--          placeholder="请输入选手名称"-->
<!--          clearable-->
<!--          @keyup.enter.native="handleQuery"-->
<!--        />-->
<!--      </el-form-item>-->
      <el-form-item label="投票名称" prop="noteName">
        <el-input
          v-model="queryParams.noteName"
          placeholder="请输入投票名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>

      <el-form-item label="微信订单号" prop="wechatOrderId">
        <el-input
          v-model="queryParams.wechatOrderId"
          placeholder="请输入微信订单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="IP" prop="ip">
        <el-input
          v-model="queryParams.ip"
          placeholder="请输入IP"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="是否支付" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择支付" clearable>
          <el-option
            v-for="dict in dict.type.sys_yes_no"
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
          v-hasPermi="['business:record:add']"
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
          v-hasPermi="['business:record:edit']"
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
          v-hasPermi="['business:record:remove']"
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
          v-hasPermi="['business:record:export']"
        >导出
        </el-button>
      </el-col>
      <el-col :span="3">
        <div>总计: {{totalReceive}}</div>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="recordList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
<!--      <el-table-column label="记录编号" align="center" prop="recordId"/>-->
      <el-table-column label="选手编号" align="center" prop="playerId"/>
      <el-table-column label="选手名称" align="center" prop="playerName"/>
      <el-table-column label="投票编号" align="center" prop="noteId"/>
      <el-table-column label="用户id" align="center" prop="customerId"/>
      <el-table-column label="投票名称" align="center" prop="noteName"/>
      <el-table-column label="钻石" align="center" prop="diamondCount"/>
      <el-table-column label="微信订单号" align="center" prop="wechatOrderId"/>
      <el-table-column label="IP" align="center" prop="ip"/>
      <el-table-column label="是否支付" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_yes_no" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['business:record:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['business:record:remove']"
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

    <!-- 添加或修改投票记录对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="选手编号" prop="playerId">
              <div @click="selectCustomPlayerClick('0')" >
                <el-input v-model="form.playerId" placeholder="请选择投票编号" readonly/>
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="投票编号" prop="noteId">
              <div @click="selectCustomNoteClick('0')" >
                <el-input v-model="form.noteId" placeholder="请选择投票编号" readonly/>
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="用户id" prop="customerId">
              <el-input v-model="form.customerId" placeholder="请输入用户id"/>
            </el-form-item>
          </el-col>

          <el-col :span="6">
            <el-form-item label="选手名称" prop="playerName">
              <el-input v-model="form.playerName" placeholder="请输入选手名称" :readonly="true"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="投票名称" prop="noteName">
              <el-input v-model="form.noteName" placeholder="请输入投票名称" :readonly="true"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="钻石" prop="diamondCount">
              <el-input v-model="form.diamondCount" placeholder="请输入钻石"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="微信订单号" prop="wechatOrderId">
              <el-input v-model="form.wechatOrderId" placeholder="请输入微信订单号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="IP" prop="ip">
              <el-input v-model="form.ip" placeholder="请输入IP"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="是否支付" prop="status">
              <el-select v-model="form.status" placeholder="请选择支付">
                <el-option
                  v-for="dict in dict.type.sys_yes_no"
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
    <el-dialog title="选择投票编号" :visible.sync="dialog.selectCustomNote" width="60vw" append-to-body>
      <customNote :singleSelect="true" @onSingleSelect="onCustomNoteSelect"></customNote>
    </el-dialog>
    <el-dialog title="选择选手编号" :visible.sync="dialog.selectCustomPlayer" width="60vw" append-to-body>
      <customPlayer :singleSelect="true" @onSingleSelect="onCustomPlayerSelect"></customPlayer>
    </el-dialog>
  </div>
</template>

<script>
import {listRecord, getRecord, delRecord, addRecord, updateRecord} from "@/api/business/record";
import customNote from "@/components/CustomComponent/customNote.vue";
import customPlayer from "@/components/CustomComponent/customPlayer.vue";
export default {
  name: "Record",
  components: {customNote,customPlayer},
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
      dialog: {
        selectCustomNote: false,
        selectCustomPlayer:false,
      },
      select: {
        input: false,
        query: false,
      },
      totalReceive:0,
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
      // 投票记录表格数据
      recordList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        playerId: null,
        noteId: null,
        customerId: null,
        playerName: null,
        noteName: null,
        diamondCount: null,
        wechatOrderId: null,
        ip: null,
        status: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        playerId: [
          {required: true, message: "选手编号不能为空", trigger: "change"}
        ],
        noteId: [
          {required: true, message: "投票编号不能为空", trigger: "change"}
        ],
        customerId: [
          {required: true, message: "用户id不能为空", trigger: "blur"}
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询投票记录列表 */
    getList() {
      this.loading = true;
      listRecord(this.queryParams).then(response => {
        this.recordList = response.rows;
        this.totalReceive = response.attrs.total;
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
        recordId: null,
        playerId: null,
        noteId: null,
        customerId: null,
        playerName: null,
        noteName: null,
        diamondCount: null,
        wechatOrderId: null,
        ip: null,
        status: null,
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
      this.ids = selection.map(item => item.recordId)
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
      this.title = "添加投票记录";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const recordId = row.recordId || this.ids
      getRecord(recordId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改投票记录";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.recordId != null) {
            updateRecord(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addRecord(this.form).then(response => {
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
      const recordIds = row.recordId || this.ids;
      this.$modal.confirm('是否确认删除投票记录编号为"' + recordIds + '"的数据项？').then(function () {
        return delRecord(recordIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/record/export', {
        ...this.queryParams
      }, `record_${new Date().getTime()}.xlsx`)
    },
    onCustomNoteSelect(row) {

      if (this.select.input) {
        this.form.noteId = row.noteId;
        this.form.noteName = row.title;
      }
      if (this.select.query) {
        this.queryParams.noteId = row.noteId;
         this.queryParams.noteName = row.title;
      }
      this.dialog.selectCustomNote = false;
      this.select.input = false;
      this.select.query = false;
    },

    onCustomPlayerSelect(row){

      if (this.select.input) {
        this.form.playerId = row.playerId;
        this.form.playerName = row.playerName;
      }
      if (this.select.query) {
        this.queryParams.playerId = row.playerId;
        this.queryParams.playerName = row.playerName;
      }
      this.dialog.selectCustomPlayer = false;
      this.select.input = false;
      this.select.query = false;
    },
    selectCustomNoteClick(type) {
      if (type === '0') {
        this.select.input = true;
      } else if (type === '1') {
        this.select.query = true;
      }
      this.dialog.selectCustomNote = true;
    },

    selectCustomPlayerClick(type){
      if (type === '0') {
        this.select.input = true;
      } else if (type === '1') {
        this.select.query = true;
      }
      this.dialog.selectCustomPlayer = true;
    },

    // 刷新当前页签
    // this.$tab.refreshPage();


  }
};
</script>
