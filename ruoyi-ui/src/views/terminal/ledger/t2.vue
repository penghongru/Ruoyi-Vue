<template>
  <div class="app-container home">
    <el-card class="box-card">
      <div slot="header" class="clearfix">
        <svg class="icon svg-icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" width="16" height="16">
          <path d="M160 896H96V128a64 64 0 0 1 64-64h384a64 64 0 0 1 64 64v768h-64V128H160v768zM864 480h64v416h-64zM80 960a32 32 0 0 1 0-64H928a32 32 0 0 1 0 64H80z" fill="#fff"></path>
          <path d="M971.648 482.176a32 32 0 0 1-23.296 59.648L564.16 391.84a32 32 0 0 1 23.264-59.616l384.256 149.952zM704.384 586.016a32 32 0 1 1 0 64h-128.64a32 32 0 0 1 0-64h128.64zM704.384 714.016a32 32 0 1 1 0 64h-128.64a32 32 0 0 1 0-64h128.64zM320 576a32 32 0 0 1-64 0v-64a32 32 0 0 1 64 0v64zM320 352a32 32 0 0 1-64 0V288a32 32 0 0 1 64 0v64zM448 352a32 32 0 1 1-64 0V288a32 32 0 1 1 64 0v64zM448 576a32 32 0 0 1-64 0v-64a32 32 0 0 1 64 0v64zM320 928H256v-213.984h201.6V928h-64v-149.984H320z" fill="#fff"></path>
        </svg>
        <span class="ml-10">称重入库台账</span>
      </div>
      <div class="d-fr">
        <div class="pr-15">
          <Ledger selected="t2" />
        </div>
        <div class="w100 mt-15">
          <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
            <!-- <el-form-item label="包装查询" prop="flag">
              <el-select v-model="queryParams.type" placeholder="请选择包装查询" clearable>
                <el-option
                  v-for="dict in dict.type.packaging_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item> -->
            <el-form-item label="选择废物" prop="defFlag">
              <el-select v-model="queryParams.wasteId" placeholder="选择废物名称" clearable>
                <el-option
                  v-for="waste in wasteList"
                  :key="waste.id"
                  :label="waste.name"
                  :value="waste.id"
                />
              </el-select>
            </el-form-item>
            <el-form-item label="创建时间" prop="defFlag">
              <el-date-picker
                v-model="generateDate"
                type="daterange"
                align="right"
                unlink-panels
                range-separator="至"
                start-placeholder="开始日期"
                end-placeholder="结束日期"
                value-format="yyyy-MM-dd"
                :picker-options="pickerOptions">
              </el-date-picker>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
              <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
            </el-form-item>
          </el-form>
          <el-row :gutter="10" class="mb8" v-if="false">
            <el-col :span="1.5">
              <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
            </el-col>
            <el-col :span="1.5">
              <el-button
                  type="primary"
                  plain
                  icon="el-icon-plus"
                  size="mini"
                  @click="handleAdd"
                  v-hasPermi="['basic:OutboundRecord:add']"
              >新增</el-button>
            </el-col>
            <!-- <el-col :span="1.5">
              <el-button
                  type="success"
                  plain
                  icon="el-icon-edit"
                  size="mini"
                  :disabled="single"
                  @click="handleUpdate"
                  v-hasPermi="['basic:OutboundRecord:edit']"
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
                  v-hasPermi="['basic:OutboundRecord:remove']"
              >删除</el-button>
            </el-col>
            <el-col :span="1.5">
              <el-button
                  type="warning"
                  plain
                  icon="el-icon-download"
                  size="mini"
                  @click="handleExport"
                  v-hasPermi="['basic:OutboundRecord:export']"
              >导出</el-button>
            </el-col> -->
          </el-row>

          <el-table v-loading="loading" :data="OutboundRecordList" @selection-change="handleSelectionChange" @row-click="onRowClick" :height="cardHeight">
            <el-table-column label="序号" align="center" width="80" prop="id" />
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
            <el-table-column label="废物代码" align="center" class-name="small-padding fixed-width">
              <template slot-scope="scope">
                <span v-for="(item, idx) in wasteList" v-if="item.id === scope.row.wasteId">
                  {{ item.littleNo }}
                </span>
              </template>
            </el-table-column>
            <el-table-column label="废物重量" align="center">
              <template slot-scope="scope">
                {{ scope.row.weight }}{{ scope.row.unit }}
              </template>
            </el-table-column>

            <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
              <template slot-scope="scope">
                <el-button
                  @click="clickInfo(scope.row)"
                  size="mini"
                  type="text"
                >查看详情</el-button>
              </template>
            </el-table-column>
          </el-table>

          <el-row :gutter="20" v-if="multipleSelect">
            <el-col :span="1.5" :offset="22" style="margin-top: 20px">
              <el-button type="primary" @click="onMultipleSelectSure">确定</el-button>
            </el-col>
          </el-row>

          <pagination
              v-if="!multipleSelect"
              v-show="total>0"
              :total="total"
              :page.sync="queryParams.pageNum"
              :limit.sync="queryParams.pageSize"
              @pagination="getList"
          />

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
      </div>
    </div>
  </el-card>
</div>
</template>

<script>
import { Ledger } from '@/components/Navbar'
import { listWaste } from "@/api/business/waste"
import { listOutboundRecord, getOutboundRecord, delOutboundRecord, addOutboundRecord, updateOutboundRecord } from "@/api/business/outboundRecord";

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
    Ledger
  },
  data() {
    return {
      cardHeight: window.innerHeight - 375,
      selection: [],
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
      wasteList: [],
      // 平台配置表格数据
      OutboundRecordList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      generateDate: [],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        flag: null,
        content: null,
        defFlag: null,
      },
      pickerOptions: {
        shortcuts: [{
          text: '最近一周',
          onClick(picker) {
            const end = new Date();
            const start = new Date();
            start.setTime(start.getTime() - 3600 * 1000 * 24 * 7);
            picker.$emit('pick', [start, end]);
          }
        }, {
          text: '最近一个月',
          onClick(picker) {
            const end = new Date();
            const start = new Date();
            start.setTime(start.getTime() - 3600 * 1000 * 24 * 30);
            picker.$emit('pick', [start, end]);
          }
        }, {
          text: '最近三个月',
          onClick(picker) {
            const end = new Date();
            const start = new Date();
            start.setTime(start.getTime() - 3600 * 1000 * 24 * 90);
            picker.$emit('pick', [start, end]);
          }
        }]
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
      },
      flagList: ['浙江', '江西', '湖南', '安徽', '广东', '上海', '湖北']
    };
  },
  created() {
    this.getListWaste();
    this.getList();
  },
  methods: {
    getListWaste () {
      listWaste({ pageSize: 500 }).then(response => {
        console.log(response)
        this.wasteList = response.rows
      })
    },
    /** 查询平台配置列表 */
    getList() {
      this.loading = true;
      if (this.generateDate.length === 2) {
        this.queryParams.params = {}
        this.queryParams.params.beginGenerateDate = this.generateDate[0]
        this.queryParams.params.endGenerateDate = this.generateDate[1]
      } else {
        this.queryParams.params = null
      }
      listOutboundRecord(this.queryParams).then(response => {
        this.OutboundRecordList = response.rows;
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
    clickInfo(row) {
      this.reset();
      const id = row.id || this.ids
      getOutboundRecord(id).then(response => {
        this.form = response.data;
        this.open = true;
      });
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
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          var postData = JSON.parse(JSON.stringify(this.form))
          postData.content = JSON.stringify(postData.content)

          if (this.form.id != null) {
            updateOutboundRecord(postData).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addOutboundRecord(postData).then(response => {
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
