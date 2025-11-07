<template>
  <div class="app-container home">
    <el-card class="box-card">
      <div slot="header" class="clearfix">
        <svg class="icon svg-icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" width="16" height="16">
          <path d="M160 896H96V128a64 64 0 0 1 64-64h384a64 64 0 0 1 64 64v768h-64V128H160v768zM864 480h64v416h-64zM80 960a32 32 0 0 1 0-64H928a32 32 0 0 1 0 64H80z" fill="#fff"></path>
          <path d="M971.648 482.176a32 32 0 0 1-23.296 59.648L564.16 391.84a32 32 0 0 1 23.264-59.616l384.256 149.952zM704.384 586.016a32 32 0 1 1 0 64h-128.64a32 32 0 0 1 0-64h128.64zM704.384 714.016a32 32 0 1 1 0 64h-128.64a32 32 0 0 1 0-64h128.64zM320 576a32 32 0 0 1-64 0v-64a32 32 0 0 1 64 0v64zM320 352a32 32 0 0 1-64 0V288a32 32 0 0 1 64 0v64zM448 352a32 32 0 1 1-64 0V288a32 32 0 1 1 64 0v64zM448 576a32 32 0 0 1-64 0v-64a32 32 0 0 1 64 0v64zM320 928H256v-213.984h201.6V928h-64v-149.984H320z" fill="#fff"></path>
        </svg>
        <span class="ml-10">平台配置</span>
      </div>
      <div class="d-f">
        <div style="width: 260px;" class="pr-15">
          <Setting selected="platform" />
        </div>
        <div class="bl pl-15 w100">
          <el-row :gutter="10" class="mb8">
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
                  v-hasPermi="['basic:config:add']"
              >新增</el-button>
            </el-col>
            <el-col :span="1.5" v-if="configObj.flag === '江西' || configObj.flag === '广东' || configObj.flag === '浙江' || configObj.flag === '上海' || configObj.flag === '湖北' || configObj.flag === '山西' || configObj.flag === '内蒙古'">
              <el-button
                  type="primary"
                  plain
                  icon="el-icon-refresh-left"
                  size="mini"
                  :loading="isInitial"
                  @click="initial">更新使用危废类型</el-button>
            </el-col>
            <el-col :span="1.5" v-if="configObj.flag === '安徽' || configObj.flag === '山东'">
              <el-button
                  type="primary"
                  plain
                  icon="el-icon-upload"
                  size="mini"
                  @click="clickUploadType">导入危废类型</el-button>
            </el-col>
            <!-- <el-col :span="1.5">
              <el-button
                  type="success"
                  plain
                  icon="el-icon-edit"
                  size="mini"
                  :disabled="single"
                  @click="handleUpdate"
                  v-hasPermi="['basic:config:edit']"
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
                  v-hasPermi="['basic:config:remove']"
              >删除</el-button>
            </el-col>
            <el-col :span="1.5">
              <el-button
                  type="warning"
                  plain
                  icon="el-icon-download"
                  size="mini"
                  @click="handleExport"
                  v-hasPermi="['basic:config:export']"
              >导出</el-button>
            </el-col> -->
          </el-row>

          <el-table v-loading="loading" :data="configList" @selection-change="handleSelectionChange" @row-click="onRowClick">
            <el-table-column label="平台" align="center" prop="flag" />
            <!-- <el-table-column label="平台配置信息" align="center" prop="content" /> -->
            <el-table-column label="别名" align="center" prop="defFlag" >
              <template slot-scope="scope">
                {{ scope.row.defFlag }}
              </template>
            </el-table-column>
            <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
              <template slot-scope="scope">
                <!-- <el-button
                    size="mini"
                    type="text"
                    icon="el-icon-open"
                    @click="handleUseDefault(scope.row)"
                    v-hasPermi="['basic:config:edit']"
                > 使用</el-button> -->
                <el-button
                    size="mini"
                    type="text"
                    icon="el-icon-edit"
                    @click="handleUpdate(scope.row)"
                    v-hasPermi="['basic:config:edit']"
                >修改</el-button>
                <el-button
                    size="mini"
                    type="text"
                    icon="el-icon-delete"
                    @click="handleDelete(scope.row)"
                    v-hasPermi="['basic:config:remove']"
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

          <el-dialog title="导入危废类型" :visible.sync="uploadTypeObj.isOpen" width="620px" append-to-body>

            <div>选择文件类型</div>
            <div class="mt5">
              <el-button :type="uploadTypeObj.type === 'storage' ? 'primary' : 'default'" @click="uploadTypeObj.type = 'storage'">导入贮存设备列表</el-button>
              <el-button :type="uploadTypeObj.type === 'waste' ? 'primary' : 'default'" @click="uploadTypeObj.type = 'waste'">导入危废列表</el-button>
              <el-button :type="uploadTypeObj.type === 'waste_source' ? 'primary' : 'default'" @click="uploadTypeObj.type = 'waste_source'">导入产废设施列表</el-button>
            </div>

            <div class="mt20">文件数据模版</div>
            <div class="mt5">
              <el-link v-show="uploadTypeObj.type === 'storage'" href="/xlsx/贮存标识.xlsx" target="_blank" style="color: #fff;">
                <i class="el-icon-download"></i> 贮存标识.xlsx
              </el-link>
              <el-link v-show="uploadTypeObj.type === 'waste'" href="/xlsx/生产设施.xlsx" target="_blank" style="color: #fff;">
                <i class="el-icon-download"></i> 生产设施.xlsx
              </el-link>
              <el-link v-show="uploadTypeObj.type === 'waste_source'" href="/xlsx/危废标识.xlsx" target="_blank" style="color: #fff;">
                <i class="el-icon-download"></i> 危废标识.xlsx
              </el-link>

              <div v-show="uploadTypeObj.type === ''">
                <el-alert
                  title="请选择文件类型"
                  type="info"
                  show-icon>
                </el-alert>
              </div>
            </div>

            <div class="mt20">选择文件</div>
            <div class="mt5">
              <FileUpload v-model="uploadTypeObj.filePath" :file-type="['xlsx']" />
            </div>

            <div slot="footer" class="dialog-footer">
              <el-button @click="uploadTypeObj.isOpen = false">取 消</el-button>
              <el-button :loading="uploadTypeObj.isPost" type="primary" @click="submitImportFile">确 定</el-button>
            </div>

          </el-dialog>

          <!-- 添加或修改平台配置对话框 -->
          <el-dialog :title="title" :visible.sync="open" width="880px" append-to-body>
            <el-form ref="form" :model="form" :rules="rules" label-width="130px">
              <el-form-item label="别名" prop="defFlag">
                <el-input v-model="form.defFlag" placeholder="请输入别名" style="width: 300px;" />
              </el-form-item>
              <el-row :gutter="20">
                <el-col :span="24">
                  <el-form-item label="平台" prop="flag">
                    <el-button-group>
                      <el-button @click="form.flag = flag" :type="form.flag === flag ? 'primary' : 'default'" v-for="(flag, idx) in flagList" :key="'flag-' + idx">
                        {{ flag }}
                      </el-button>
                    </el-button-group>
                  </el-form-item>
                </el-col>
                <el-col :span="24">
                  <el-form-item label="平台配置信息">
                    <div class="box" style="width: 445px;">
                      <el-form-item label="收集单位" prop="enterprise">
                        <el-input v-model="form.content.enterprise" placeholder="请输入收集单位" style="width: 300px;" />
                      </el-form-item>

                      <template v-if="form.flag === '浙江'">
                        <el-form-item label="Tp Open Id" prop="tpOpenId">
                          <el-input v-model="form.content.tpOpenId" placeholder="请输入Tp Open Id" style="width: 300px;" />
                        </el-form-item>
                        <el-form-item label="Tpw User Name" prop="tpwUserName">
                          <el-input v-model="form.content.tpwUserName" placeholder="请输入Tpw User Name" style="width: 300px;" />
                        </el-form-item>
                        <el-form-item label="Bci Open Id" prop="bciOpenId">
                          <el-input v-model="form.content.bciOpenId" placeholder="请输入Bci Open Id" style="width: 300px;" />
                        </el-form-item>
                        <el-form-item label="Bci Name" prop="bciName">
                          <el-input v-model="form.content.bciName" placeholder="请输入Bci Name" style="width: 300px;" />
                        </el-form-item>
                        <el-form-item label="贮存部门经办人ID" prop="zcjbr">
                          <el-input v-model="form.content.zcjbr" placeholder="请输入贮存部门经办人ID" style="width: 300px;" />
                        </el-form-item>
                        <el-form-item label="运送部分经办人ID" prop="ysjbr">
                          <el-input v-model="form.content.ysjbr" placeholder="请输入运送部分经办人ID" style="width: 300px;" />
                        </el-form-item>
                      </template>

                      <template v-if="form.flag === '江西' || form.flag === '湖南' || form.flag === '安徽' || form.flag === '上海' || configObj.flag === '山东'">
                        <el-form-item label="Token" prop="token">
                          <el-input v-model="form.content.token" placeholder="请输入Token" style="width: 300px;" />
                        </el-form-item>
                        <el-form-item label="Ent Id" prop="entId">
                          <el-input v-model="form.content.entId" placeholder="请输入Ent Id" style="width: 300px;" />
                        </el-form-item>
                      </template>

                      <template v-if="form.flag === '广东'">
                        <el-form-item label="Token" prop="token">
                          <el-input v-model="form.content.token" placeholder="请输入Token" style="width: 300px;" />
                        </el-form-item>
                        <el-form-item label="key" prop="key">
                          <el-input v-model="form.content.key" placeholder="请输入Key" style="width: 300px;" />
                        </el-form-item>
                      </template>

                      <template v-if="form.flag === '湖北'">
                        <el-form-item label="key" prop="key">
                          <el-input v-model="form.content.key" placeholder="请输入key" style="width: 300px;" />
                        </el-form-item>
                        <el-form-item label="iv" prop="iv">
                          <el-input v-model="form.content.iv" placeholder="请输入iv" style="width: 300px;" />
                        </el-form-item>
                        <el-form-item label="account" prop="登陆的用户名">
                          <el-input v-model="form.content.account" placeholder="请输入登陆的用户名" style="width: 300px;" />
                        </el-form-item>
                        <el-form-item label="compName" prop="企业名称">
                          <el-input v-model="form.content.compName" placeholder="请输入企业名称" style="width: 300px;" />
                        </el-form-item>
                        <el-form-item label="creditCode" prop="统一社会信用代码">
                          <el-input v-model="form.content.creditCode" placeholder="请输入统一社会信用代码" style="width: 300px;" />
                        </el-form-item>
                        <el-form-item label="csssjbr" prop="产生设施经办人">
                          <el-input v-model="form.content.csssjbr" placeholder="请输入产生设施经办人" style="width: 300px;" />
                        </el-form-item>
                        <el-form-item label="zcssjbr" prop="贮存设施经办人">
                          <el-input v-model="form.content.zcssjbr" placeholder="请输入贮存设施经办人" style="width: 300px;" />
                        </el-form-item>
                        <el-form-item label="ysbmjbr" prop="运送部门经办人">
                          <el-input v-model="form.content.ysbmjbr" placeholder="请输入运送部门经办人" style="width: 300px;" />
                        </el-form-item>
                      </template>

                      <template v-if="form.flag === '山西'">
                        <el-form-item label="token" prop="token">
                          <el-input v-model="form.content.token" placeholder="请输入token" style="width: 300px;" />
                        </el-form-item>
                        <el-form-item label="企业ID" prop="qyid">
                          <el-input v-model="form.content.qyid" placeholder="请输入企业ID" style="width: 300px;" />
                        </el-form-item>
                        <el-form-item label="物联网设备编号" prop="wlwsbtybh">
                          <el-input v-model="form.content.wlwsbtybh" placeholder="请输入物联网设备统一编号" style="width: 300px;" />
                        </el-form-item>
                        <el-form-item label="产生部门经办人" prop="csbmjbr">
                          <el-input v-model="form.content.csbmjbr" placeholder="请输入产生部门经办人" style="width: 300px;" />
                        </el-form-item>
                        <el-form-item label="运送部门经办人" prop="ysbmjbr">
                          <el-input v-model="form.content.ysbmjbr" placeholder="请输入运送部门经办人" style="width: 300px;" />
                        </el-form-item>
                        <el-form-item label="贮存部门经办人" prop="zcbmjbr">
                          <el-input v-model="form.content.zcbmjbr" placeholder="请输入贮存部门经办人" style="width: 300px;" />
                        </el-form-item>
                      </template>

                      <template v-if="form.flag === '内蒙古'">
                        <el-form-item label="Token" prop="token">
                          <el-input v-model="form.content.token" placeholder="请输入Token" style="width: 300px;" />
                        </el-form-item>
                        <el-form-item label="Ent Id" prop="entId">
                          <el-input v-model="form.content.entId" placeholder="请输入Ent Id" style="width: 300px;" />
                        </el-form-item>
                      </template>
                    </div>

                  </el-form-item>
                </el-col>
                <el-col :span="24" v-if="form.flag === '广东'">
                  <el-form-item label="出库经办人" prop="ckjbr">
                    <el-input v-model="form.content.ckjbr" placeholder="请输入出库经办人" />
                  </el-form-item>
                </el-col>
                <el-col :span="24" v-if="form.flag === '广东'">
                  <el-form-item label="运输经办人" prop="ysjbr">
                    <el-input v-model="form.content.ysjbr" placeholder="请输入运输经办人" />
                  </el-form-item>
                </el-col>
                <el-col :span="24" v-if="form.flag === '广东'">
                  <el-form-item label="贮存经办人" prop="zcjbr">
                    <el-input v-model="form.content.zcjbr" placeholder="请输入贮存经办人" />
                  </el-form-item>
                </el-col>
                <el-col :span="24">
                  <el-form-item label="绑定用户">
                    <ChoiceUser v-model="form.userId" :multiple="true" class="w100" />
                  </el-form-item>
                </el-col>
                <!-- <el-col :span="6">
                  <el-form-item label="当前使用平台" prop="defFlag">
                    <el-input v-model="form.defFlag" placeholder="请输入当前使用平台" />
                  </el-form-item>
                </el-col> -->
              </el-row>
            </el-form>
            <div slot="footer" class="dialog-footer">
              <el-button @click="cancel">取 消</el-button>
              <el-button type="primary" @click="submitForm">确 定</el-button>
            </div>
          </el-dialog>
        </div>
      </div>
    </el-card>
  </div>
</template>

<script>
import { initialWaste, initialWasteSource, initialWasteStorage } from "@/api/basic/initial"
import { storageImport, wasteImport, wasteSourceImport } from '@/api/platform/ah'
import { Setting } from '@/components/Navbar'
import { ChoiceUser } from '@/components/User'
import FileUpload from '@/components/FileUpload/index'
import { listConfig, getConfig, delConfig, addConfig, updateConfig, defaultConfig } from "@/api/basic/config"
import { currentConfig } from "@/api/basic/config"

export default {
  name: "Config",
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
    Setting,
    FileUpload,
    ChoiceUser
  },
  data() {
    return {
      isInitial: false,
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
      // 平台配置表格数据
      configList: [],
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
      form: {
        content: {}
      },
      // 表单校验
      rules: {
      },
      configObj: {},
      flagList: ['浙江', '江西', '湖南', '安徽', '广东', '上海', '湖北', '山东', '山西', '内蒙古'],
      uploadTypeObj: {
        isOpen: false,
        isPost: false,
        type: '',
        filePath: ''
      }
    };
  },
  created() {
    this.getConfig()
    this.getList();
  },
  methods: {
    submitImportFile () {
      if (this.uploadTypeObj.type === '') {
        this.$modal.msgSuccess("请选择文件类型");
        return
      }
      if (this.uploadTypeObj.filePath === '') {
        this.$modal.msgSuccess("请上传文件");
        return
      }

      this.uploadTypeObj.isPost = true
      switch (this.uploadTypeObj.type) {
        case 'storage':
          storageImport({ filePath:  this.uploadTypeObj.filePath }).then(response => {
            this.uploadTypeObj.isOpen = false
            this.uploadTypeObj.isPost = false
            this.$modal.msgSuccess("导入成功")
          })
          break;
        case 'waste':
          wasteImport({ filePath:  this.uploadTypeObj.filePath }).then(response => {
            this.uploadTypeObj.isOpen = false
            this.uploadTypeObj.isPost = false
            this.$modal.msgSuccess("导入成功")
          })
          break;
        case 'waste_source':
          wasteSourceImport({ filePath:  this.uploadTypeObj.filePath }).then(response => {
            this.uploadTypeObj.isOpen = false
            this.uploadTypeObj.isPost = false
            this.$modal.msgSuccess("导入成功")
          })
          break;
        default:
          this.uploadTypeObj.isPost = false
          this.$modal.msgSuccess("未知的文件类型");
      }
    },
    getConfig() {
      this.loading = true;
      currentConfig().then(response => {
        response.data.content = JSON.parse(response.data.content)
        this.configObj = response.data;
      });
    },
    /** 查询平台配置列表 */
    getList() {
      this.loading = true;
      listConfig(this.queryParams).then(response => {
        this.configList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    clickUploadType ()  {
      this.uploadTypeObj.isOpen = true
    },
    initial () {
      this.isInitial = true
      initialWaste().then(response => {
        initialWasteSource().then(response => {
          initialWasteStorage().then(response => {
            this.isInitial = false
          })
        })
      })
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
    handleUseDefault(row) {
      defaultConfig(row.id).then(response => {
        this.$modal.msgSuccess("设置默认平台成功");
        this.getList();
      });
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getConfig(id).then(response => {
        response.data.content = JSON.parse(response.data.content)
        if (response.data.userId) {
          response.data.userId = response.data.userId.split(',')
        } else {
          response.data.userId = []
        }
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
          postData.userId = postData.userId.join(',')

          if (this.form.id != null) {
            updateConfig(postData).then(response => {
              this.getConfig()
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addConfig(postData).then(response => {
              this.getConfig()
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
        return delConfig(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('basic/config/export', {
        ...this.queryParams
      }, `config_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
