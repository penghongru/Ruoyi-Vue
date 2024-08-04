<template>
  <div class="app-container" style="background-color: whitesmoke">
    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-select v-model="timeValue" size="mini" style="width: 70px;" @change="changeSelect">
          <el-option
            v-for="item in refreshTime"
            :key="item.value"
            :label="item.label"
            :value="item.value"
          >
          </el-option>
        </el-select>
      </el-col>
      <el-col :span="1.5">
        <el-button plain size="mini" @click="getList">刷新({{displayTime}})</el-button>
      </el-col>
    </el-row>
    <el-row :gutter="20">
      <el-table v-loading="loading" :data="recordList">
        <el-table-column label="选手名称" align="center" prop="playerName">
          <template slot-scope="scope">
            <div style="cursor:pointer" @click="jump2Register(scope.row)">{{scope.row.playerName}}</div>
          </template>
        </el-table-column>
        <el-table-column label="钻石" align="center" prop="diamondCount"/>
        <el-table-column label="是否支付" align="center" prop="status">
          <template slot-scope="scope">
            <dict-tag :options="dict.type.tn_yes_no" :value="scope.row.status"/>
            <span>{{ parseTime(scope.row.createTime, '{d} {h}:{i}') }}</span>
          </template>
        </el-table-column>
      </el-table>
    </el-row>
  </div>
</template>
<script>
import {listRecord, getRecord, delRecord, addRecord, updateRecord} from "@/api/business/record";
import customNote from "@/components/CustomComponent/customNote.vue";
import customPlayer from "@/components/CustomComponent/customPlayer.vue";
import {getNote} from "@/api/business/note";
import path from 'path'
export default {
  name: "RecordView",
  components: {customNote,customPlayer},
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
  },
  dicts: ['tn_yes_no'],
  data() {
    return {
      timeValue:5,
      displayTime:5,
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
      dialog: {
        selectCustomNote: false,
        selectCustomPlayer:false,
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
      // 投票记录表格数据
      recordList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 30,
        playerId: null,
        noteId: null,
        customerId: null,
        playerName: null,
        noteName: null,
        diamondCount: 0,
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
  watch:{
    displayTime:{
      handler(newValue,oldValue){
        this.displayTime = newValue
      }
    }
  },
  mounted(){
    let max = this.displayTime
    setInterval(()=>{
      if (this.displayTime===0){
        this.getList()
        this.displayTime = this.timeValue
      }
      this.displayTime--
    }, 1000)
  },
  methods: {
    jump2Register(row){
      getNote(row.noteId).then(res => {
        let url = window.location.origin
          + '/note/registrationManagement?noteId='
          + res.data.noteId
          +'&title='
          + res.data.title
          +'&joinEndDate='
          + res.data.joinEndDate;
        window.location.href = url;
      })
    },
    changeSelect(val){
      this.displayTime = val
    },
    /** 查询投票记录列表 */
    getList() {
      this.loading = true;
      listRecord(this.queryParams).then(response => {
        this.recordList = response.rows;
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
