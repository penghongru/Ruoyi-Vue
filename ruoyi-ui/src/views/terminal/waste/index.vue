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
      <div>
        <el-table v-loading="loading" :data="wasteList" @selection-change="handleSelectionChange" @row-click="onRowClick">
          <el-table-column label="废物类别" align="center" prop="id" />
          <el-table-column label="废物代码" align="center" prop="bigNo" />
          <el-table-column label="废物名称" align="center" prop="littleNo" />
          <el-table-column label="产生时间" align="center" prop="dangerous" />
          <el-table-column label="产生批次重置" align="center" prop="dangerFeature" />
          <el-table-column label="计量单位" align="center" prop="dangerFeature" />
          <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
            <template slot-scope="scope">
              <el-button
                  size="mini"
                  type="text"
                  icon="el-icon-edit"
                  @click="handleUpdate(scope.row)"
                  v-hasPermi="['business:waste:edit']"
              >修改</el-button>
              <el-button
                  size="mini"
                  type="text"
                  icon="el-icon-delete"
                  @click="handleDelete(scope.row)"
                  v-hasPermi="['business:waste:remove']"
              >删除</el-button>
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

        <!-- 添加或修改危废对话框 -->
        <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
          <el-form ref="form" :model="form" :rules="rules" label-width="100px">
            <el-row :gutter="20">
              <el-col :span="6">
                <el-form-item label="产废设施id-江西,湖南,安徽平台" prop="platformId">
                  <el-input v-model="form.platformId" placeholder="请输入产废设施id-江西,湖南,安徽平台" />
                </el-form-item>
              </el-col>
              <el-col :span="6">
                <el-form-item label="名称" prop="name">
                  <el-input v-model="form.name" placeholder="请输入名称" />
                </el-form-item>
              </el-col>
              <el-col :span="6">
                <el-form-item label="大类编码" prop="bigNo">
                  <el-input v-model="form.bigNo" placeholder="请输入大类编码" />
                </el-form-item>
              </el-col>
              <el-col :span="6">
                <el-form-item label="小类编码" prop="littleNo">
                  <el-input v-model="form.littleNo" placeholder="请输入小类编码" />
                </el-form-item>
              </el-col>
              <el-col :span="6">
                <el-form-item label="有害物质名称" prop="dangerous">
                  <el-input v-model="form.dangerous" placeholder="请输入有害物质名称" />
                </el-form-item>
              </el-col>
              <el-col :span="6">
                <el-form-item label="危险特性" prop="dangerFeature">
                  <el-input v-model="form.dangerFeature" placeholder="请输入危险特性" />
                </el-form-item>
              </el-col>
              <el-col :span="6">
                <el-form-item label="计划id-浙江平台" prop="planId">
                  <el-input v-model="form.planId" placeholder="请输入计划id-浙江平台" />
                </el-form-item>
              </el-col>
              <el-col :span="6">
                <el-form-item label="台账汇总id-浙江平台" prop="ledgerId">
                  <el-input v-model="form.ledgerId" placeholder="请输入台账汇总id-浙江平台" />
                </el-form-item>
              </el-col>
              <el-col :span="6">
                <el-form-item label="物理形态-广东,江西,湖南,安徽平台" prop="pattern">
                  <el-input v-model="form.pattern" placeholder="请输入物理形态-广东,江西,湖南,安徽平台" />
                </el-form-item>
              </el-col>
              <el-col :span="6">
                <el-form-item label="计量单位-江西,湖南,安徽平台" prop="unit">
                  <el-input v-model="form.unit" placeholder="请输入计量单位-江西,湖南,安徽平台" />
                </el-form-item>
              </el-col>
              <el-col :span="6">
                <el-form-item label="主要成分-江西,湖南,安徽平台" prop="mainComponents">
                  <el-input v-model="form.mainComponents" placeholder="请输入主要成分-江西,湖南,安徽平台" />
                </el-form-item>
              </el-col>
              <el-col :span="6">
                <el-form-item label="危险情况-江西,湖南,安徽平台" prop="dangerSituation">
                  <el-input v-model="form.dangerSituation" placeholder="请输入危险情况-江西,湖南,安徽平台" />
                </el-form-item>
              </el-col>
              <el-col :span="6">
                <el-form-item label="注意事项-江西,湖南,安徽平台" prop="emergencyMeasure">
                  <el-input v-model="form.emergencyMeasure" placeholder="请输入注意事项-江西,湖南,安徽平台" />
                </el-form-item>
              </el-col>
              <el-col :span="6">
                <el-form-item label="容器材质-江西,湖南,安徽平台" prop="containerMaterial">
                  <el-input v-model="form.containerMaterial" placeholder="请输入容器材质-江西,湖南,安徽平台" />
                </el-form-item>
              </el-col>
              <el-col :span="6">
                <el-form-item label="容器容量-江西,湖南,安徽平台" prop="containerSize">
                  <el-input v-model="form.containerSize" placeholder="请输入容器容量-江西,湖南,安徽平台" />
                </el-form-item>
              </el-col>
              <el-col :span="6">
                <el-form-item label="平台标识" prop="flag">
                  <el-input v-model="form.flag" placeholder="请输入平台标识" />
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="平台数据" prop="platformInfo">
                  <el-input v-model="form.platformInfo" type="textarea" placeholder="请输入内容" />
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
  </el-card>
</div>
</template>

<script>
  import { listWaste, getWaste, delWaste, addWaste, updateWaste } from "@/api/business/waste";

  export default {
    name: "Waste",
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
    data() {
      return {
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
        // 危废表格数据
        wasteList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        platformId: null,
                        name: null,
                        bigNo: null,
                        littleNo: null,
                        dangerous: null,
                        dangerFeature: null,
                        planId: null,
                        ledgerId: null,
                        pattern: null,
                        type: null,
                        unit: null,
                        mainComponents: null,
                        dangerSituation: null,
                        emergencyMeasure: null,
                        containerType: null,
                        containerMaterial: null,
                        containerSize: null,
                        flag: null,
                        platformInfo: null,
        },
        // 表单参数
        form: {},
        // 表单校验
        rules: {
        }
      };
    },
    created() {
      this.getList();
    },
    methods: {
      /** 查询危废列表 */
      getList() {
        this.loading = true;
        listWaste(this.queryParams).then(response => {
          this.wasteList = response.rows;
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
                        platformId: null,
                        name: null,
                        bigNo: null,
                        littleNo: null,
                        dangerous: null,
                        dangerFeature: null,
                        planId: null,
                        ledgerId: null,
                        pattern: null,
                        type: null,
                        unit: null,
                        mainComponents: null,
                        dangerSituation: null,
                        emergencyMeasure: null,
                        containerType: null,
                        containerMaterial: null,
                        containerSize: null,
                        flag: null,
                        platformInfo: null,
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
        this.title = "添加危废";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getWaste(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改危废";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              updateWaste(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addWaste(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除危废编号为"' + ids + '"的数据项？').then(function() {
          return delWaste(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
      /** 导出按钮操作 */
      handleExport() {
        this.download('business/waste/export', {
          ...this.queryParams
        }, `waste_${new Date().getTime()}.xlsx`)
      }
    }
  };
</script>
