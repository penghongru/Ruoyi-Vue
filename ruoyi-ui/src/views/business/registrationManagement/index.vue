<template>
  <div class="app-container">
    <el-row :gutter="20" style="margin-bottom: 10px">
      <el-col :span="6">
        报名管理
        <el-link :underline="false" @click="onRandom">--</el-link>
        {{ noteParams.title }}

      </el-col>
    </el-row>
    <el-row :gutter="20" style="margin-bottom: 10px">
      <el-col :span="12">
        <span style="color: red;margin-right: 10px;"> {{ noteParams.joinEndDate }}</span>
        <countdown :start="orderInfo.orderAddtime"></countdown>
      </el-col>
      <el-col :span="3">

      </el-col>
    </el-row>
    <el-form v-show="showSearch" ref="queryForm" :inline="true" :model="queryParams" label-width="68px" size="small">
      <el-form-item label="选手名称" prop="playerName">
        <el-input
          v-model="queryParams.playerName"
          clearable
          placeholder="请输入选手名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="联系方式" prop="contract">
        <el-input
          v-model="queryParams.contract"
          clearable
          placeholder="请输入联系方式"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" clearable placeholder="请选择状态">
          <el-option
            v-for="dict in dict.type.tn_player_status"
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
    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:registrationManagement:add']"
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
          v-hasPermi="['business:registrationManagement:edit']"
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
          v-hasPermi="['business:registrationManagement:remove']"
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
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['business:registrationManagement:query']"
        >导出
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-select v-model="timeValue" size="mini" style="width: 70px;" @change="changeSelect">
          <el-option
            v-for="item in refreshTime"
            :key="item.value"
            :label="item.label"
            :value="item.value">
          </el-option>
        </el-select>
      </el-col>
      <el-col :span="1.5">
        <el-button plain size="mini" @click="getList">刷新({{ displayTime }})</el-button>
      </el-col>
      <el-col v-show="dialog.ticketRandom" :span="1.5">
        <el-button plain size="mini" @click="addRandomTicket">随机加票</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="playerList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column align="center" type="selection" width="55"/>
      <el-table-column align="center" label="选手编号" prop="playerNo"/>
      <el-table-column label="选手名称" align="center" prop="playerName">
        <template slot-scope="scope">
          <div>
            <div>{{ scope.row.playerName }}</div>
            <div style="display: flex;flex-direction: row;" v-if="scope.row.payStatus !== null">
              <dict-tag :options="dict.type.tn_yes_no" :value="scope.row.payStatus"/>
              <el-tag type="success" style="margin-left: 10px">{{ scope.row.payDiamond }}</el-tag>
              <el-tag type="warning" style="margin-left: 10px">{{ parseTime(scope.row.payDate, '{h}:{i}') }}</el-tag>
            </div>
          </div>
        </template>
      </el-table-column>
      <el-table-column align="center" label="联系方式" prop="contract"/>
      <el-table-column align="center" label="选手图片" prop="face" width="100">
        <template v-slot="scope">
          <image-preview :height="50" :src="scope.row.face" :width="50"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="备注" prop="remark"/>
      <el-table-column align="center" label="状态" prop="status">
        <template v-slot="scope">
          <dict-tag :options="dict.type.tn_player_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="人气">
        <template v-slot="scope">
          <span>{{ scope.row.fakeNote + scope.row.realNote }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="真实投票">
        <template v-slot="scope">
          <span>{{ scope.row.realNote }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="总票数" prop="fakeNote" width="320">
        <template v-slot="scope">
          <span>{{ scope.row.fakeNote + scope.row.realNote + scope.row.totalDiamond * publicSettle.diamondProp}}</span>
          <el-row>
            <el-col :span="6" style="width: 120px">
              <el-input-number v-show="dialog.ticketRandom" v-model="scope.row.addfakeNote" controls-position="right" size="small"></el-input-number>
            </el-col>
            <el-col :span="6">
              <el-button v-show="dialog.ticketRandom" type="success" @click="addRandomNote(scope.row)">+</el-button>
            </el-col>
          </el-row>
        </template>
      </el-table-column>
      <el-table-column align="center" label="钻石">
        <template v-slot="scope">
          <span style="font-size: 20px ;font-weight: bold; color: red">{{ scope.row.totalDiamond }} </span>
          <br/>
          <span>{{ scope.row.todayDiamond }} </span>
        </template>
      </el-table-column>
      <el-table-column label="距离上一名差值" align="center" prop="distance"/>
      <el-table-column align="center" class-name="small-padding fixed-width" label="操作">
        <template v-slot="scope">
          <el-button
            v-hasPermi="['business:registrationManagement:edit']"
            icon="el-icon-edit"
            size="mini"
            type="text"
            @click="handleUpdate(scope.row)"
          >修改
          </el-button>
          <el-button
            v-hasPermi="['business:registrationManagement:remove']"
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

    <!-- 添加或修改选手对话框 -->
    <el-dialog :title="title" :visible.sync="open" append-to-body width="80vw">
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col v-show="false" :span="6">
            <el-form-item label="投票编号" prop="noteId">
              <div @click="selectCustomNoteClick('0')">
                <el-input v-model="form.noteId" placeholder="请选择投票编号" readonly/>
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="选手编号" prop="playerNo">
              <el-input v-model="form.playerNo" placeholder="请输入选手编号"/>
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
              <el-input v-model="form.remark" placeholder="请输入内容" type="textarea"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="状态" prop="status" v-hasPermi="['business:registrationManagement:audit']">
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
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <el-dialog :visible.sync="dialog.selectCustomNote" append-to-body title="选择投票编号" width="60vw">
      <customNote :singleSelect="true" @onSingleSelect="onCustomNoteSelect"></customNote>
    </el-dialog>
  </div>
</template>

<script>
import {addPlayer, delPlayer, getPlayer, listPlayer, randomAddition, updatePlayer} from "@/api/business/player";
import customNote from "@/components/CustomComponent/customNote.vue";

import countdown from "@/components/Countdown/index.vue"
import moment from 'moment';
import {getConfig} from "@/api/system/config";

export default {
  name: "registrationManagement",
  components: {customNote, countdown},
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
  },
  dicts: ['tn_player_status', 'tn_yes_no'],
  data() {
    return {
      num: null,
      dialog: {
        selectCustomNote: false,
        ticketRandom: false,
      },
      select: {
        input: false,
        query: false,
      },

      orderInfo: {
        orderAddtime: null
      },
      timeValue: 5,
      displayTime: 5,
      refreshTime: [{
        value: 5,
        label: '5'
      }, {
        value: 10,
        label: '10'
      }, {
        value: 15,
        label: '15'
      }, {
        value: 20,
        label: '20'
      }, {
        value: 30,
        label: '30'
      }],
      noteParams: {},
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      players: [],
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
      },
      publicSettle: {},
    };
  },
  async created() {
    this.getPublicSettle();
    await this.getParams();
    this.getList();

  },
  watch: {
    displayTime: {
      handler(newValue, oldValue) {
        this.displayTime = newValue
      }
    }
  },
  mounted() {
    let max = this.displayTime
    setInterval(() => {
      if (this.displayTime === 0) {
        this.getList()
        this.displayTime = this.timeValue
      }
      this.displayTime--
    }, 1000)
  },

  methods: {
    getPublicSettle() {
      getConfig('102').then(res => {
        console.log(res);
        this.publicSettle = JSON.parse(res.data.configValue);
      })
    },
    /** 查询选手列表 */
    getList() {
      this.loading = true;
      this.queryParams.noteId = this.noteParams.noteId
      // console.log('noteId',this.noteParams.noteId)
      listPlayer(this.queryParams).then(response => {
        this.playerList = response.rows;
        this.playerList.sort((a, b) => {
          return (b.fakeNote + b.realNote +b.totalDiamond * this.publicSettle.diamondProp) - (a.fakeNote + a.realNote + a.totalDiamond * this.publicSettle.diamondProp)
        })
        for (let i = 0; i < this.playerList.length; i++) {
          if (i === 0) {
            this.playerList[i].distance = '-';
          } else {
            this.playerList[i].distance = (this.playerList[i - 1].fakeNote + this.playerList[i - 1].realNote) - (this.playerList[i].fakeNote + this.playerList[i].realNote);
          }
        }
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
      this.form.noteId = this.noteParams.noteId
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

    getParams() {
      this.noteParams = this.$route.query
      let timestamp = moment(this.noteParams.joinEndDate).format('X');
      let time = moment(timestamp * 1000).format('YYYY-MM-DD HH:mm:ss');
      this.orderInfo.orderAddtime = time
    },

    changeSelect(val) {
      this.displayTime = val
    },

    onRandom() {
      this.dialog.ticketRandom = !this.dialog.ticketRandom
    },

    addRandomNote(row) {
      console.log(row.addfakeNote)
      console.log(row.fakeNote + row.addfakeNote)
      if (row.addfakeNote === null || row.addfakeNote === undefined || row.addfakeNote === '') {
        this.$modal.msgError('请输入要增加的数据')
        return
      }
      let fakeNote = row.fakeNote + row.addfakeNote
      let ques = {
        playerId: row.playerId,
        fakeNote: fakeNote
      }
      updatePlayer(ques).then(response => {
        this.$modal.msgSuccess("增加成功");
        this.getList();
      });
    },

    addRandomTicket() {
      let noteId = this.noteParams.noteId
      randomAddition(noteId).then(response => {
        if (response.code === 200) {
          this.$modal.msgSuccess("增加成功");
          this.getList()
        }
      })
    },


  }
};
</script>
