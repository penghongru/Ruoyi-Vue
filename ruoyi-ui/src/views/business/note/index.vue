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
    <el-divider></el-divider>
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
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:note:add']"
          size="mini"
          @click="timeQuery('0')"
        >所有
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:note:add']"
          size="mini"
          @click="timeQuery('1')"
        >未开始
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:note:add']"
          size="mini"
          @click="timeQuery('2')"
        >进行中
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:note:add']"
          size="mini"
          @click="timeQuery('3')"
        >已结束
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:note:add']"
          size="mini"
          @click="timeQuery('4')"
        >今日开始
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:note:add']"
          size="mini"
          @click="timeQuery('5')"
        >今日结束
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>
    <el-table v-loading="loading" :data="noteList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="轮播图" align="center" prop="banner" width="100">
        <template v-slot="scope">
          <image-preview :src="scope.row.banner" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="标题" prop="title" width="250">
        <template v-slot="scope">
          <el-link :underline="false" @click="onSignUp(scope.row)">{{ scope.row.title }}</el-link>
          <el-link v-if="scope.row.sortWeight >= 0" style="margin-left: 5px" @click="onPinned(scope.row)">置顶</el-link>
          <el-link v-if="scope.row.sortWeight < 0" style="margin-left: 5px;color: red" @click="untopPinned(scope.row)">置顶</el-link>
        </template>
      </el-table-column>
      <el-table-column align="center" label="人气" prop="totalNote">
      </el-table-column>

      <el-table-column align="center" label="报名时间" prop="joinStartDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.joinStartDate, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
          <br/>
          <span>{{ parseTime(scope.row.joinEndDate, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="投票时间" prop="noteStartDate" width="180">
        <template v-slot="scope">
          <div v-if="scope.row.registrationStatus==='1'" style="background-color: red">
            <span>{{ parseTime(scope.row.noteStartDate, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
            <br/>
            <span>{{ parseTime(scope.row.noteEndDate, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
          </div>
          <div v-if="scope.row.registrationStatus==='2'" style="background-color: #32CD32">
            <span>{{ parseTime(scope.row.noteStartDate, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
            <br/>
            <span>{{ parseTime(scope.row.noteEndDate, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
          </div>
          <div v-if="scope.row.registrationStatus==='3'">
            <span>{{ parseTime(scope.row.noteStartDate, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
            <br/>
            <span>{{ parseTime(scope.row.noteEndDate, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
          </div>

        </template>
      </el-table-column>
      <el-table-column align="center" label="钻石" prop="totalDiamond" width="200">
        <template v-slot="scope">
          <span style="font-size: 20px ;font-weight: bold; color: red">{{ scope.row.totalDiamond }} </span>
          <br/>
          今日普票:<span style="color: #1C00FF">{{ scope.row.todayNote }} </span>
          <br/>
          今日金额:<span style="color: #1C00FF">{{ scope.row.todayCash }} </span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="投票" prop="totalNote">
      </el-table-column>
      <el-table-column align="center" label="-" prop="totalRealNote">
        <template v-slot="scope">
          <span style="font-size: 18px ;color: #1C00FF;font-weight: bold;">{{ scope.row.totalRealNote }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="业务员" prop="businessName"/>
      <el-table-column label="录单员" align="center" prop="recordName"/>
      <el-table-column align="center" class-name="small-padding fixed-width" label="操作" width="420">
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
            v-hasPermi="['business:registrationManagement:list']"
            icon="el-icon-circle-plus"
            size="mini"
            type="text"
            @click="onSignUp(scope.row)"
          >报名
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
          >修改
          </el-button>
          <template>
            <el-button v-hasPermi="['business:note:view_edit']" v-if="scope.row.isVisible==='Y'" size="small" type="success" @click="updateIsVisible(scope.row)">可访问</el-button>
            <el-button v-hasPermi="['business:note:view_edit']" v-if="scope.row.isVisible==='N'" size="small" type="info" @click="updateIsVisible(scope.row)">已关闭</el-button>
          </template>
          <template>
            <el-button v-hasPermi="['business:note:audit']" v-if="scope.row.needSure==='1'" size="small" type="success" @click="updateAudit(scope.row)">审核</el-button>
            <el-button v-hasPermi="['business:note:audit']" v-if="scope.row.needSure==='0'" size="small" type="info" @click="updateAudit(scope.row)">审核</el-button>
          </template>
          <template>
            <el-button v-hasPermi="['business:note:auto_add']" v-if="scope.row.isAuto==='Y'" size="small" type="success" @click="updateIsAuto(scope.row)">自动</el-button>
            <el-button v-hasPermi="['business:note:auto_add']" v-if="scope.row.isAuto==='N'" size="small" type="info" @click="updateIsAuto(scope.row)">自动</el-button>
          </template>

          <el-dropdown>
            <el-button v-hasPermi="['business:note:edit']" size="mini" type="text">
              更多
              <i class="el-icon-arrow-down el-icon--right"></i>
              <el-icon class="el-icon--right">
              </el-icon>
            </el-button>
            <el-dropdown-menu>
              <el-dropdown-item>
                <el-button
                  v-hasPermi="['business:note:remove']"
                  icon="el-icon-delete"
                  size="mini"
                  type="text"
                  @click="handleDelete(scope.row)"
                >删除
                </el-button>
              </el-dropdown-item>
              <el-dropdown-item v-hasPermi="['business:record:list']">
                <el-button
                  icon="el-icon-s-claim"
                  size="mini"
                  type="text"
                  @click="onVote(scope.row)"
                >投票
                </el-button>
              </el-dropdown-item>
              <el-dropdown-item>
                <el-button
                  icon="el-icon-thumb"
                  size="mini"
                  type="text"
                  @click="copyInfo(scope.row)"
                >复制
                </el-button>
              </el-dropdown-item>
              <el-dropdown-item>
                <el-button
                  icon="el-icon-refresh-left"
                  size="mini"
                  type="text"
                  @click="untopPinned(scope.row)"
                >取消置顶
                </el-button>
              </el-dropdown-item>
              <el-dropdown-item v-hasRole="['admin']">
                <el-button
                  icon="el-icon-user-solid"
                  size="mini"
                  type="text"
                  @click="selectUserSettleClick(scope.row,'0')"
                >授权业务员
                </el-button>
              </el-dropdown-item>
              <el-dropdown-item v-hasRole="['admin']">
                <el-button
                  icon="el-icon-user"
                  size="mini"
                  type="text"
                  @click="selectUserSettleClick(scope.row,'2')"
                >授权录单员
                </el-button>
              </el-dropdown-item>
            </el-dropdown-menu>
          </el-dropdown>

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
      <el-form ref="form" :model="form" :rules="rules" label-width="130px">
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
                              :disabled="!checkRole(['admin'])"
                              v-model="form.joinStartDate"
                              type="datetime"
                              value-format="yyyy-MM-dd HH:mm:ss"
                              placeholder="请选择报名开始时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="报名结束时间" prop="joinEndDate">
              <el-date-picker clearable
                              :disabled="!checkRole(['admin'])"
                              v-model="form.joinEndDate"
                              type="datetime"
                              value-format="yyyy-MM-dd HH:mm:ss"
                              placeholder="请选择报名结束时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="投票开始时间" prop="noteStartDate">
              <el-date-picker clearable
                              :disabled="!checkRole(['admin'])"
                              v-model="form.noteStartDate"
                              type="datetime"
                              value-format="yyyy-MM-dd HH:mm:ss"
                              placeholder="请选择投票开始时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="投票结束时间" prop="noteEndDate">
              <el-date-picker clearable
                              :disabled="!checkRole(['admin'])"
                              v-model="form.noteEndDate"
                              type="datetime"
                              value-format="yyyy-MM-dd HH:mm:ss"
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
            <el-form-item label="每人每天对同一商户最多投票数量" prop="personOneNoteMaxCount">
              <el-input v-model="form.personOneNoteMaxCount" placeholder="请输入每人对一选手最多投票数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6" v-hasPermi="['business:note:audit']">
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
          <el-col :span="6" v-hasPermi="['business:note:auto_add']">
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
          <el-col :span="6" v-hasPermi="['business:note:view_edit']">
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
          <el-col :span="6" v-hasRole="['admin']">
            <el-form-item label="业务员" prop="businessName">
              <div @click="selectUserClick('0')">
                <el-input v-model="form.businessName" placeholder="请选择业务员名称" readonly/>
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6" v-hasRole="['admin']">
            <el-form-item label="录单员" prop="recordName">
              <div @click="selectUserClick('2')">
                <el-input v-model="form.recordName" placeholder="请输入录单员名称" readonly/>
              </div>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm"
                   v-hasPermi="['business:note:edit']">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <el-dialog title="选择人员" :visible.sync="dialog.selectUser" width="60vw" append-to-body>
      <User :singleSelect="true" @onSingleSelect="onUserSelect"/>
    </el-dialog>
    <el-dialog title="选择人员" :visible.sync="dialog.selectUserSettle" width="60vw" append-to-body>
      <User :singleSelect="true" @onSingleSelect="onUserSettle"/>
    </el-dialog>
    <el-dialog :visible.sync="dialog.selectLink" append-to-body title="链接信息" width="35vw">
      <div style="margin-left: 20px">
        <vue-qr :logoScale="0.3" :margin="0" :size="200" :text="downloadData.url" colorDark="#000000" colorLight="#fff"></vue-qr>
      </div>
      <div style="margin-top: 20px">
        <el-input v-model="downloadData.linkAddress"/>
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button @click="onOff">取 消</el-button>
        <el-button type="primary" @click="onOff">确 定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {addNote, delNote, getNote, listNote, updateNote} from "@/api/business/note";
import User from "@/views/system/user/index.vue";
import vueQr from 'vue-qr'
import {checkRole} from "@/utils/permission";

export default {
  name: "Note",
  components: {User, vueQr},
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
  },
  dicts: ['sys_yes_no', 'tn_examine'],
  data() {
    return {
      downloadData: {
        url: '',
        linkAddress: null,
      },
      dialog: {
        selectUser: false,
        selectLink: false,
        selectUserSettle: false,
      },
      select: {
        input: false,
        query: false,
        record: false,
      },
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      minSortWeight: null,//当前页面最小权重
      titles: [],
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
        dateType: null,
        joinStartDate: null,
        joinEndDate: null,
        noteStartDate: null,
        noteEndDate: null,
        personNoteMaxCount: null,
        personDayNoteMaxCount: null,
        personOneNoteMaxCount: null,
        totalDiamond: null,//总钻石
        todayNote: null,//今日投票
        todayCash: null,//今日金额
        totalNote: null,//总票数
        totalRealNote: null,//总真实得票
        realNote: null,//真实得票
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
      copyBoard: {
        noteId: null,
        banner: null,
        title: null,
        joinStartDate: null,
        joinEndDate: null,
        noteStartDate: null,
        noteEndDate: null,
        dateType: null,
        personNoteMaxCount: null,
        personDayNoteMaxCount: null,
        personOneNoteMaxCount: null,
        totalDiamond: null,//总钻石
        todayNote: null,//今日投票
        todayCash: null,//今日金额
        totalNote: null,//总票数
        totalRealNote: null,//总真实得票
        realNote: null,//真实得票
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
        recordId: null,
        recordName: null,
        createBy: null,
        createTime: null,
        updateBy: null,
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
    checkRole,
    copyInfo(row) {
      this.copyBoard = row;
      this.copyBoard.noteId = null;
      this.$modal.msgSuccess("复制成功");
    },
    updateAudit(row) {
      let needSure = ''
      if (row.needSure === '1') {
        needSure = '0'
      }
      if (row.needSure === '0') {
        needSure = '1'
      }
      let qes = {
        noteId: row.noteId,
        needSure: needSure
      }
      updateNote(qes).then(response => {
        // this.$modal.msgSuccess("修改成功");
        this.getList();
      });
    },
    updateIsAuto(row) {
      let isAuto = ''
      if (row.isAuto === 'Y') {
        isAuto = 'N'
      }
      if (row.isAuto === 'N') {
        isAuto = 'Y'
      }
      let qes = {
        noteId: row.noteId,
        isAuto: isAuto
      }
      updateNote(qes).then(response => {
        // this.$modal.msgSuccess("修改成功");
        this.getList();
      });
    },
    /** 查询投票列表 */
    getList() {
      this.loading = true;
      listNote(this.queryParams).then(response => {
        let noteList = response.rows;
        let bb = [];
        for (let i = 0; i < noteList.length; i++) {
          bb.push(noteList[i].sortWeight);
        }
        let min = Math.min(...bb);
        this.minSortWeight = min
        // console.log('投票列表max',min)
        console.log('投票列表', response.rows)
        this.noteList = this.getRegistrationStatus(noteList)
        this.total = response.total;
        this.loading = false;
      });
    },

    timeQuery(actions) {
      if (actions === '1') {
        this.queryParams.dateType = '1'

      } else if (actions === '2') {
        this.queryParams.dateType = '2'

      } else if (actions === '3') {
        this.queryParams.dateType = '3'

      } else if (actions === '4') {
        this.queryParams.dateType = '4'

      } else if (actions === '5') {
        this.queryParams.dateType = '5'

      } else {
        this.queryParams.dateType = null
      }
      this.getList()
    },

    getRegistrationStatus(data) {
      //registrationStatus 1/投票已结束,2/投票进行时.3/投票未开始 ,4/投票今天开始,5/投票今天结束
      let noteList = data
      let nDate = new Date().getTime();
      for (let i = 0; i < noteList.length; i++) {
        let noteStartDate = Date.parse(noteList[i].noteStartDate)
        let noteEndDate = Date.parse(noteList[i].noteEndDate)
        if (nDate > noteStartDate && nDate > noteEndDate) {
          noteList[i].registrationStatus = '1'
        }
        if (nDate > noteStartDate && nDate <= noteEndDate) {
          noteList[i].registrationStatus = '2'
        }
        if (nDate < noteStartDate && nDate < noteEndDate) {
          noteList[i].registrationStatus = '3'
        }
      }
      return noteList
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.resetForm("form");
      this.form = this.copyBoard;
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
      this.titles = selection.map(item => item.title)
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
      const title = row.title || this.titles
      this.$modal.confirm('是否确认删除投票标题为"' + title + '"的数据项？').then(function () {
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
        this.form.businessName = row.nickName;
      }
      if (this.select.query) {
        this.queryParams.businessId = row.userId;
        this.queryParams.businessName = row.nickName;
      }
      if (this.select.record) {
        this.form.recordId = row.userId;
        this.form.recordName = row.nickName;
      }
      this.dialog.selectUser = false;
      this.dialog.selectRecord = false;
      this.select.input = false;
      this.select.query = false;
      this.select.record = false;
    },
    onUserSettle(row) {
      if (this.select.input) {
        this.form.businessId = row.userId;
        this.form.businessName = row.nickName;
      }
      if (this.select.record) {
        this.form.recordId = row.userId;
        this.form.recordName = row.nickName;
      }
      this.dialog.selectUserSettle = false;
      this.dialog.selectRecord = false;
      this.select.input = false;
      this.select.query = false;
      this.select.record = false;
      updateNote(this.form).then(res => {
        this.$modal.msgSuccess("授权成功")
      })
    },
    selectUserClick(type) {
      if (type === '0') {
        this.select.input = true;
      } else if (type === '1') {
        this.select.query = true;
      } else if (type === '2') {
        this.select.record = true;
      }
      this.dialog.selectUser = true;
    },
    selectUserSettleClick(row, type) {
      if (type === '0') {
        this.select.input = true;
      } else if (type === '1') {
        this.select.query = true;
      } else if (type === '2') {
        this.select.record = true;
      }
      this.form = row;
      this.dialog.selectUserSettle = true;
    },
    onSignUp(row) {
      this.$router.push({
        path: "registrationManagement",
        query: {
          noteId: row.noteId,
          title: row.title,
          joinEndDate: row.joinEndDate
        }
      });
    },
    onVote(row) {
      this.$router.push("/note/record")
    },
    onLink(row) {
      if (!row || typeof row.noteId !== 'number') {
        return;
      }
      const host = 'http://app.tongchengnewss.com';
      const url = `${host}/page/index/index?noteId=${encodeURIComponent(row.noteId)}`;
      this.downloadData.url = url;
      this.downloadData.linkAddress = url;
      this.dialog.selectLink = true;
    },
    onOff() {
      this.dialog.selectLink = false
    },
    updateIsVisible(row) {
      let isVisible = ''
      if (row.isVisible === 'Y') {
        isVisible = 'N'
      }
      if (row.isVisible === 'N') {
        isVisible = 'Y'
      }
      let qes = {
        noteId: row.noteId,
        isVisible: isVisible
      }
      updateNote(qes).then(response => {
        // this.$modal.msgSuccess("修改成功");
        this.getList();
      });
    },
    onPinned(row) {
      let minSortWeight = this.minSortWeight
      let que = {
        noteId: row.noteId,
        sortWeight: minSortWeight - 1
      }
      updateNote(que).then(response => {
        this.getList();
      });

    },
    untopPinned(row) {
      let que = {
        noteId: row.noteId,
        sortWeight: 0
      }
      updateNote(que).then(response => {
        this.getList();
      });
    }

  }
};
</script>
