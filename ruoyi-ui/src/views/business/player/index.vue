<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="投票编号" prop="noteId">
        <div @click="selectCustomNoteClick('1')">
          <el-input v-model="queryParams.noteId" placeholder="请选择投票编号"
          />
        </div>
      </el-form-item>

      <el-form-item label="选手名称" prop="playerName">
        <el-input
          v-model="queryParams.playerName"
          placeholder="请输入选手名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="联系方式" prop="contract">
        <el-input
          v-model="queryParams.contract"
          placeholder="请输入联系方式"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
          <el-option
            v-for="dict in dict.type.tn_player_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="虚构投票" prop="fakeNote">
        <el-input
          v-model="queryParams.fakeNote"
          placeholder="请输入虚构投票"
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
          v-hasPermi="['business:player:add']"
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
          v-hasPermi="['business:player:edit']"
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
          v-hasPermi="['business:player:remove']"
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
          v-hasPermi="['business:player:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="playerList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
<!--      <el-table-column label="选手编号" align="center" prop="playerId"/>-->
      <el-table-column label="投票编号" align="center" prop="noteId"/>
      <el-table-column label="选手名称" align="center" prop="playerName"/>
      <el-table-column label="联系方式" align="center" prop="contract"/>
      <el-table-column label="选手图片" align="center" prop="face" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.face" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark"/>
      <el-table-column label="状态" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.tn_player_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="虚构投票" align="center" prop="fakeNote"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['business:player:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['business:player:remove']"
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

    <!-- 添加或修改选手对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="投票编号" prop="noteId">
              <div @click="selectCustomNoteClick('0')" >
                <el-input v-model="form.noteId" placeholder="请选择投票编号" readonly/>
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="选手名称" prop="playerName">
              <el-input v-model="form.playerName" placeholder="请输入选手名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="联系方式" prop="contract">
              <el-input v-model="form.contract" placeholder="请输入联系方式"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="选手图片" prop="face">
              <image-upload v-model="form.face"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="选手介绍">
              <editor v-model="form.introduce" :min-height="192"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="状态" prop="status">
              <el-select v-model="form.status" placeholder="请选择状态">
                <el-option
                  v-for="dict in dict.type.tn_player_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="虚构投票" prop="fakeNote">
              <el-input v-model="form.fakeNote" placeholder="请输入虚构投票"/>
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
  </div>
</template>

<script>
import {listPlayer, getPlayer, delPlayer, addPlayer, updatePlayer} from "@/api/business/player";
import customNote from "@/components/CustomComponent/customNote.vue";

export default {
  name: "Player",
  components: {customNote},
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
  },
  dicts: ['tn_player_status'],
  data() {
    return {
      dialog: {
        selectCustomNote: false,
      },
      select: {
        input: false,
        query: false,
      },

      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      players:[],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 选手表格数据
      playerList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        noteId: null,
        playerName: null,
        contract: null,
        face: null,
        introduce: null,
        status: null,
        fakeNote: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        noteId: [
          {required: true, message: "投票编号不能为空", trigger: "blur"}
        ],
      }
    };
  },
  created() {
        this.getList();
    console.log('接受',this.$route.query.row)
  },
  methods: {
    /** 查询选手列表 */
    getList() {
      this.loading = true;
      listPlayer(this.queryParams).then(response => {
        this.playerList = response.rows;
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
        playerId: null,
        noteId: null,
        playerName: null,
        contract: null,
        face: null,
        introduce: null,
        remark: null,
        status: null,
        fakeNote: null,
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
      this.ids = selection.map(item => item.playerId)
      this.players = selection.map(item => item.playerName)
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
      this.title = "添加选手";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const playerId = row.playerId || this.ids
      getPlayer(playerId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改选手";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.playerId != null) {
            updatePlayer(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addPlayer(this.form).then(response => {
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
      const playerIds = row.playerId || this.ids;
      const players = row.playerName || this.players;
      this.$modal.confirm('是否确认删除选手为"' + players + '"的数据项？').then(function () {
        return delPlayer(playerIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/player/export', {
        ...this.queryParams
      }, `player_${new Date().getTime()}.xlsx`)
    },
    onCustomNoteSelect(row) {

      if (this.select.input) {
        this.form.noteId = row.noteId;
        // this.form.businessName = row.userName;
      }
      if (this.select.query) {
        this.queryParams.noteId = row.noteId;
        // this.queryParams.businessName = row.userName;
      }
      this.dialog.selectCustomNote = false;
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
  }
};
</script>
