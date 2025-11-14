<template>
  <div class="app-container home">
    <el-card class="box-card">
      <div slot="header" class="clearfix">
        <div class="d-f" style="float: right;">
          <el-input v-model="str" size="mini">
          </el-input>
          <el-button @click="clickWarehouseRecord" size="mini">Y</el-button>
        </div>
        <span class="ml-10">入库</span>
      </div>
      <div class="d-fr">
        <div class="pl-15 w100">
          <el-table ref="multipleTable" v-loading="loading" :data="OutboundRecordList" @selection-change="handleSelectionChange" @row-click="onRowClick" :height="tableHeight">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="废物类别" align="center">
              <template slot-scope="scope">
                <span v-for="(item, idx) in wasteList" v-if="item.id === scope.row.wasteId">
                  {{ item.name }}
                </span>
              </template>
            </el-table-column>
            <el-table-column label="废物代码" align="center">
              <template slot-scope="scope">
                <span v-for="(item, idx) in wasteList" v-if="item.id === scope.row.wasteId">
                  {{ item.bigNo }}
                </span>
              </template>
            </el-table-column>
            <el-table-column label="废物名称" align="center" class-name="small-padding fixed-width">
              <template slot-scope="scope">
                <span v-for="(item, idx) in wasteList" v-if="item.id === scope.row.wasteId">
                  {{ item.type }}
                </span>
              </template>
            </el-table-column>
            <el-table-column label="产生时间" align="center" prop="createTime" />
            <el-table-column label="产生批次重量" align="center">
              <template slot-scope="scope">
                {{ scope.row.weight }}{{ scope.row.unit }}
              </template>
            </el-table-column>

            <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
              <template slot-scope="scope">
                <el-button
                    size="mini"
                    type="text"
                    @click="handleInfo(scope.row)"
                >查看详情</el-button>
              </template>
            </el-table-column>
          </el-table>

          <div class="t-c" style="margin-top: 30px;">
            <!-- <el-button type="primary" class="big-button" @click="submitForm">确 定 入 库</el-button> -->
            <el-button type="primary" class="big-button" @click="submitWarehousing">确 定 入 库</el-button>
          </div>

          <el-row :gutter="20" v-if="multipleSelect">
            <el-col :span="1.5" :offset="22" style="margin-top: 20px">
              <el-button type="primary" @click="onMultipleSelectSure">确定</el-button>
            </el-col>
          </el-row>

      </div>
    </div>
  </el-card>

  <el-dialog title="详情" :visible.sync="open" width="780px" append-to-body>

    <table class="kk-table w100">
      <tr>
        <th style="width: 110px;">序号</th>
        <td style="width: 260px;">{{ form.id }}</td>
        <th style="width: 110px;"></th>
        <td style="width: 260px;"></td>
      </tr>
      <tr>
        <th>废物类别</th>
        <td>
          <span v-for="(item, idx) in wasteList" v-if="item.id === form.wasteId">
            {{ item.name }}
          </span>
        </td>
        <th>废物代码</th>
        <td>
          <span v-for="(item, idx) in wasteList" v-if="item.id === form.wasteId">
            {{ item.bigNo }}
          </span>
        </td>
      </tr>
      <tr>
        <th>废物名称</th>
        <td>
          <span v-for="(item, idx) in wasteList" v-if="item.id === form.wasteId">
            {{ item.type }}
          </span>
        </td>
        <th>贮存设施</th>
        <td>
          {{ form.storageName }}
        </td>
      </tr>
      <tr>
        <th>废物重量</th>
        <td>
          {{ form.weight }}
          {{ form.unit }}
        </td>
        <th></th>
        <td>
        </td>
      </tr>
    </table>
  </el-dialog>


  <el-dialog :visible.sync="submitDialog.isOpen" :show-close="false">
    <div class="t-c">
      <div v-if="submitDialog.isPost">
        <i class="el-icon-loading" style="font-size: 62px;"></i>

        <div class="p-10">
          提交中...
        </div>
      </div>
      <div v-if="submitDialog.isSuccess">
        <i class="el-icon-success" style="font-size: 62px; color: #49cc90;"></i>

        <div class="p-10">
          提交成功
        </div>
      </div>
      <div v-if="submitDialog.error">
        <i class="el-icon-error" style="font-size: 62px; color: red;"></i>

        <div class="p-10" style="color: red;">
          {{ submitDialog.error }}
        </div>
      </div>


      <div class="t-c p-20 mt-10">
        <el-button type="primary" @click="submitDialog.isOpen = false" style="margin-left: 15px;">继续添加</el-button>
      </div>
    </div>
  </el-dialog>
</div>
</template>

<script>
import { listWaste } from "@/api/business/waste"
import { listOutboundRecord, getOutboundRecord, delOutboundRecord, addOutboundRecordBatch, updateOutboundRecord } from "@/api/business/outboundRecord";
import { listWarehouseRecord } from "@/api/business/warehouseRecord";
import { uploadPlatformWarehousing } from '@/api/business/platform'

export default {
  name: "OutboundRecord",
  dicts: ['packaging_type'],
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
    multipleSelect: {
      type: Boolean,
      default: false,
    },
  },
  components: {
  },
  data() {
    return {
      tableHeight: window.innerHeight - 350,
      scannedData: '', // 存储扫码枪扫描的内容
      barcodeBuffer: '', // 临时存储扫码内容
      str: '',
      selection: [],
      // 遮罩层
      loading: false,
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
      wasteList: [],
      ewmwbList: [],
      // 平台配置表格数据
      OutboundRecordList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        flag: null,
        content: null,
        defFlag: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
      },
      submitDialog: {
        isOpen: false,
        isPost: false,
        isSuccess: false,
        error: ''
      }
    };
  },
  created() {
    // for (var i = 0; i < 200; i++) {
    //   this.OutboundRecordList.push({})
    // }
    this.getListWaste()
  },
  mounted() {
    // 监听整个页面的键盘事件
    window.addEventListener('keydown', this.handleKeydown);
  },
  beforeDestroy() {
    // 组件销毁时移除事件监听
    window.removeEventListener('keydown', this.handleKeydown);
  },
  methods: {
    handleKeydown(event) {
      // 判断是否是数字、字母或特定的字符，通常扫码枪会只发送字母和数字
      if (event.key.length === 1) {
        this.barcodeBuffer += event.key; // 将按键追加到 buffer 中
      }

      // 可以根据扫码枪的扫描完成符号（比如 Enter 键或特定的结束符号）来判断扫描完成
      if (event.key === 'Enter') {
        this.scannedData = this.barcodeBuffer; // 扫描完成，将扫描结果保存
        this.barcodeBuffer = ''; // 清空临时缓存
        this.doWarehouseRecord(this.scannedData)
      }
    },
    handleInfo(row) {
      this.form = row;
      this.open = true;
    },
    clickWarehouseRecord () {
      this.doWarehouseRecord(this.str)
    },
    doWarehouseRecord (str) {
      var arr = ''
      try {
        arr = JSON.parse(str)
      } catch (e) {
      }
      var postData = {}
      if (typeof arr === 'object') {
        postData.uploadInfo = arr.ewmwb
      } else {
        postData.uploadInfo = str
      }

      listWarehouseRecord(postData).then(response => {
        if (response.rows.length === 1) {
          response.data = response.rows[0]
          this.scannedData = ''
          if (response.data.outbound) {
            this.$message.error('当前危废已出库');
            return
          }

          var isIn = false
          for (var idx in this.ewmwbList) {
            if (this.ewmwbList[idx] === arr.ewmwb) {
              isIn = true
            }
          }
          if (isIn) {
            this.$message.error('重复的数据');
          } else {
            this.ewmwbList.push(arr.ewmwb)
            this.OutboundRecordList.push(response.data)
            this.$refs.multipleTable.toggleAllSelection()
            this.str = ''
          }
        }
      });
    },
    getListWaste () {
      listWaste({ pageSize: 500 }).then(response => {
        console.log(response)
        this.wasteList = response.rows
      })
    },
    /** 查询平台配置列表 */
    // getList() {
    //   this.loading = true;
    //   listOutboundRecord(this.queryParams).then(response => {
    //     this.OutboundRecordList = response.rows;
    //     this.total = response.total;
    //     this.loading = false;
    //   });
    // },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        id: null,
        flag: null,
        content: {},
        defFlag: null,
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
      this.selection = selection;
      this.ids = selection.map(item => item.id)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    onRowClick(row){
      if (!this.singleSelect) {
        return;
      }
      this.$emit('onSingleSelect',row)
    },
    onMultipleSelectSure() {
      if (!this.multipleSelect) {
        return;
      }
      this.$emit('onMultipleSelect', this.selection)
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加平台配置";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getOutboundRecord(id).then(response => {
        response.data.content = JSON.parse(response.data.content)
        this.form = response.data;
        this.open = true;
        this.title = "修改平台配置";
      });
    },
    submitWarehousing () {
      for (var idx in this.selection) {
        uploadPlatformWarehousing(this.selection[idx].id).then(response => {
          if (response.code === 200) {
            this.$message.success('入库成功');
            this.getList()
          } else {
            this.$message.error(response.msg);
          }
        })
      }
    },
    /** 提交按钮 */
    submitForm () {
      var postData = []
      for (var idx in this.selection) {
        var item = {}
        item.recordId = this.selection[idx].id
        item.storageId = this.selection[idx].storageId
        item.storageName = this.selection[idx].storageName
        item.wasteId = this.selection[idx].wasteId
        item.wasteName = this.selection[idx].wasteName
        item.wasteSourceId = this.selection[idx].wasteSourceId
        item.wasteSourceName = this.selection[idx].wasteSourceName
        item.weight = this.selection[idx].weight
        item.unit = this.selection[idx].unit
        item.generateDate = this.selection[idx].generateDate
        postData.push(item)
      }

      this.submitDialog.isOpen = true
      this.submitDialog.isPost = true
      this.submitDialog.isSuccess = false

      addOutboundRecordBatch(postData).then(response => {
        this.submitDialog.isPost = false
        if (response.code === 200) {
          this.submitDialog.isSuccess = true
          this.OutboundRecordList = []
        } else {
          this.submitDialog.error = response.msg
        }
      }, (e) => {
        this.submitDialog.isPost = false
        this.submitDialog.error = e.message
      })
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除平台配置编号为"' + ids + '"的数据项？').then(function() {
        return delOutboundRecord(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('basic/OutboundRecord/export', {
        ...this.queryParams
      }, `OutboundRecord_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
