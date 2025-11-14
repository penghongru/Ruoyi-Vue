<template>
  <div class="app-container home">
    <el-card class="box-card">
      <div slot="header" class="clearfix">
        <svg class="icon svg-icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="6095" width="16" height="16"><path d="M348.7 628.9c-5.1 0-10.3-1.6-14.6-5-10.5-8.1-12.5-23.2-4.4-33.7l95.8-124.4c3.9-5.1 9.7-8.4 16-9.2 6.4-0.8 12.8 1 17.8 4.9l90.3 70.8 78.9-101.9c8.1-10.5 23.2-12.4 33.7-4.3 10.5 8.1 12.4 23.2 4.3 33.7l-93.7 121c-3.9 5.1-9.7 8.3-16 9.1-6.3 0.8-12.7-1-17.8-4.9l-90.2-70.8-81 105.2c-4.8 6.2-11.9 9.5-19.1 9.5z" fill="#ffffff" opacity=".4" p-id="6096"></path><path d="M756.7 351.8c-47.2 0-85.5-38.3-85.5-85.5s38.4-85.5 85.5-85.5 85.5 38.3 85.5 85.5-38.4 85.5-85.5 85.5z m0-123c-20.7 0-37.5 16.8-37.5 37.5s16.8 37.5 37.5 37.5 37.5-16.8 37.5-37.5-16.8-37.5-37.5-37.5z" fill="#ffffff" p-id="6097"></path><path d="M637.1 843.2H361.9c-107.7 0-180.1-75.7-180.1-188.3V396.3c0-112.8 72.4-188.6 180.1-188.6h232.5c13.2 0 24 10.7 24 24s-10.7 24-24 24H361.9c-80.3 0-132.1 55.2-132.1 140.6v258.6c0 86.6 50.6 140.3 132.1 140.3h275.2c80.3 0 132.1-55.1 132.1-140.3V429.7c0-13.2 10.7-24 24-24 13.2 0 24 10.7 24 24v225.2c0 112.6-72.4 188.3-180.1 188.3z" fill="#ffffff" p-id="6098"></path></svg>
        </svg>
        <span class="ml-10">数据暂存</span>
      </div>
      <div class="d-f">
        <div style="width: 360px;" class="pr-15">
          <div class="w100 d-f">
            <div class="box-title mini-title ma-c">选择废物</div>
          </div>

          <div class="mt-10">
            <el-button @click="queryParams.wasteId = null" :type="queryParams.wasteId === null ? 'primary' : 'default'" round size="small" class="el-button el-button--small is-round w100">
              全部废物
            </el-button>
          </div>
          <div class="mt-15" v-for="(item, idx) in wasteList">
            <el-button @click="queryParams.wasteId = item.id" :type="queryParams.wasteId === item.id ? 'primary' : 'default'" round size="small" class="el-button el-button--small is-round w100">
              {{ item.name }} / {{ item.type }}
            </el-button>
          </div>

        </div>
        <div class="bl pl-15 w100">
          <el-table v-loading="loading" :data="WarehouseRecordList" @selection-change="handleSelectionChange" @row-click="onRowClick" :height="tableHeight">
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
            <!-- <el-table-column label="产品设施" align="center" prop="flag" /> -->
            <el-table-column label="贮存设施" align="center" prop="storageName" />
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
                    icon="el-icon-edit"
                    @click="handleUpdate(scope.row)"
                >数据修正</el-button>
                <el-button
                    size="mini"
                    type="text"
                    icon="el-icon-delete"
                    @click="handleDelete(scope.row)"
                >删除</el-button>
              </template>
            </el-table-column>
          </el-table>

          <el-row :gutter="20" v-if="multipleSelect">
            <el-col :span="1.5" :offset="22" style="margin-top: 20px">
              <el-button type="primary" @click="onMultipleSelectSure">确定</el-button>
            </el-col>
          </el-row>

          <div class="mt-10" style="display: flex ; justify-content: space-between; align-items: center; align-content: center;">
            <div style="margin-top: 5px;">
              <el-button type="primary" @click="mergeData">合并数据</el-button>
            </div>

            <div>
              <pagination
                v-if="!multipleSelect"
                v-show="total>0"
                :total="total"
                layout="sizes, prev, pager, next"
                :page.sync="queryParams.pageNum"
                :limit.sync="queryParams.pageSize"
                @pagination="getList"
                style="margin-top: 0 !important; padding: 0 !important;"
                />
            </div>
          </div>

          <div class="t-c p-20" style="margin-top: 30px;">
            <el-button type="primary" class="big-button" @click="submitTypeForm">确 认 提 交</el-button>
          </div>
        </div>
      </div>
    </el-card>

    <el-dialog title="数据修正" width="520px" :visible.sync="open" :show-close="false">
      <div>

        <div>
          当前重量
          <span style="color: #a7c4dd; font-weigh: 500;">{{ form.weight }}{{ form.unit }}</span>
        </div>
        <div class="mt-10">
          <el-input v-model="postWeight" />
        </div>


        <div class="mt-15" style="text-align: right;">
          <el-button @click="open = false">取消</el-button>
          <el-button type="primary" @click="submitForm()" style="margin-left: 15px;">确定</el-button>
        </div>
      </div>
    </el-dialog>

  </div>
</template>

<script>
import { Setting } from '@/components/Navbar'
import { listWaste } from "@/api/business/waste"
import { listWarehouseRecord, getWarehouseRecord, delWarehouseRecord, addWarehouseRecord, updateWarehouseRecord, updateWarehouseRecordBatch } from "@/api/business/warehouseRecord";
import { uploadPlatformWeight } from '@/api/business/platform'

export default {
  name: "WarehouseRecord",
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
    Setting
  },
  data() {
    return {
      tableHeight: window.innerHeight - 410,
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
      WarehouseRecordList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        wasteId: null,
        type: 0,
        content: null,
        defFlag: null,
      },
      // 表单参数
      form: {},
      postWeight: null,
      // 表单校验
      rules: {
      },
      flagList: ['浙江', '江西', '湖南', '安徽', '广东', '上海', '湖北']
    };
  },
  created() {
    this.getListWaste()
    this.getList()
  },
  watch: {
    'queryParams.wasteId': function () {
      this.getList()
    }
  },
  methods: {
    getListWaste () {
      listWaste({ available:'Y', pageSize: 500 }).then(response => {
        console.log(response)
        this.wasteList = response.rows
      })
    },
    /** 查询平台配置列表 */
    getList() {
      this.loading = true;
      listWarehouseRecord(this.queryParams).then(response => {
        this.WarehouseRecordList = response.rows;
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
      getWarehouseRecord(id).then(response => {
        this.form = response.data;
        this.postWeight = this.form.weight
        this.open = true;
        this.title = "修改平台配置";
      });
    },
    inArray (need, array) {
      for (var idx in array) {
        if (array[idx] === need) {
          return true
        }
      }
      return false
    },
    mergeData () {
      if (this.ids.length < 2) {
        this.$modal.msgError("合并数据至少需要勾选两条");
        return false
      }
      var typeArr = []
      var idArr = []
      var weight = 0
      for (var idx in this.ids) {
        var id = this.ids[idx]
        for (var i in this.WarehouseRecordList) {
          if (this.WarehouseRecordList[i].id === id) {
            if (!this.inArray(this.WarehouseRecordList[i].wasteId, typeArr)) {
              typeArr.push(this.WarehouseRecordList[i].wasteId)
            }

            weight += this.WarehouseRecordList[i].weight
          }
        }
        if (idx > 0) {
          idArr.push(id)
        }
      }
      if (typeArr.length > 1) {
        this.$modal.msgError("要合并的废物类别必须一致");
        return false
      }

      var that = this
      this.$modal.confirm('是否合并勾选的数据？').then(function() {
        console.log(1)
        that.doMergeData()
      }).then(() => {
        console.log(2)
      }).catch(() => {});
    },
    doMergeData () {
      console.log(11)
      if (this.ids.length < 2) {
        this.$modal.msgError("合并数据至少需要勾选两条");
        return false
      }
      var typeArr = []
      var idArr = []
      var weight = 0
      for (var idx in this.ids) {
        var id = this.ids[idx]
        for (var i in this.WarehouseRecordList) {
          if (this.WarehouseRecordList[i].id === id) {
            if (!this.inArray(this.WarehouseRecordList[i].wasteId, typeArr)) {
              typeArr.push(this.WarehouseRecordList[i].wasteId)
            }

            weight += this.WarehouseRecordList[i].weight
          }
        }
        if (idx > 0) {
          idArr.push(id)
        }
      }
      if (typeArr.length > 1) {
        this.$modal.msgError("要合并的废物类别必须一致");
        return false
      }

      var postData = {}
      postData.id = this.ids[0]
      postData.weight = weight
      updateWarehouseRecord(postData).then(response => {
        delWarehouseRecord(idArr).then(response => {
          this.getList()
          this.$modal.msgSuccess("合并成功");
        })
      })
    },

    submitTypeForm () {
      this.uploadPlatformItem(0)
      var postData = []
      for (var idx in this.ids) {

        // var item = {}
        // item.id = this.ids[idx]
        // item.type = 0
        // postData.push(item)

      }

      // updateWarehouseRecord
    },
    uploadPlatformItem(idx) {
      if (this.ids[idx]) {
        var id = this.ids[idx]
        uploadPlatformWeight(id).then(response => {
          var postData = {}
          postData.id = id
          postData.type = 2
          updateWarehouseRecord(postData).then(response => {
            this.uploadPlatformItem(idx + 1)
          })
        })
      } else {
        this.$modal.msgSuccess("入库完成");
        this.getList();
      }
    },
    /** 提交按钮 */
    submitForm() {
      // var postData = JSON.parse(JSON.stringify(this.form))

      if (this.form.id != null) {
        var postData = {}
        postData.id = this.form.id
        postData.weight = this.postWeight
        updateWarehouseRecord(postData).then(response => {
          this.$modal.msgSuccess("修正成功");
          this.open = false;
          this.getList();
        });
      }
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除平台配置编号为"' + ids + '"的数据项？').then(function() {
        return delWarehouseRecord(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('basic/WarehouseRecord/export', {
        ...this.queryParams
      }, `WarehouseRecord_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
