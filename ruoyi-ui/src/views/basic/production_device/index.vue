<template>
  <div class="app-container">
    <el-form class="search-box" :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="生产设备编号" prop="code">
        <el-input
          v-model="queryParams.code"
          placeholder="请输入生产设备编号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <!--                  <el-form-item label="客户编号" prop="customerId">-->
      <!--                    <el-input-->
      <!--                        v-model="queryParams.customerId"-->
      <!--                        placeholder="请输入客户编号"-->
      <!--                        clearable-->
      <!--                        @keyup.enter.native="handleQuery"-->
      <!--                    />-->
      <!--                  </el-form-item>-->
      <!--                  <el-form-item label="客户名称" prop="customerName">-->
      <!--                    <el-input-->
      <!--                        v-model="queryParams.customerName"-->
      <!--                        placeholder="请输入客户名称"-->
      <!--                        clearable-->
      <!--                        @keyup.enter.native="handleQuery"-->
      <!--                    />-->
      <!--                  </el-form-item>-->
      <!--                  <el-form-item label="代理商编号" prop="agentId">-->
      <!--                    <el-input-->
      <!--                        v-model="queryParams.agentId"-->
      <!--                        placeholder="请输入代理商编号"-->
      <!--                        clearable-->
      <!--                        @keyup.enter.native="handleQuery"-->
      <!--                    />-->
      <!--                  </el-form-item>-->
      <!--                  <el-form-item label="代理商名称" prop="agentName">-->
      <!--                    <el-input-->
      <!--                        v-model="queryParams.agentName"-->
      <!--                        placeholder="请输入代理商名称"-->
      <!--                        clearable-->
      <!--                        @keyup.enter.native="handleQuery"-->
      <!--                    />-->
      <!--                  </el-form-item>-->
      <el-form-item label="生产设备名称" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="请输入生产设备名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="安装时间" prop="installDate">
        <el-date-picker clearable
                        v-model="queryParams.installDate"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择安装时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="影响设备数" prop="affectDeviceCount">
        <el-input
          v-model="queryParams.affectDeviceCount"
          placeholder="请输入影响设备数"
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
          v-hasPermi="['basic:production_device:add']"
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
          v-hasPermi="['basic:production_device:edit']"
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
          v-hasPermi="['basic:production_device:remove']"
        >删除
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          :disabled="multiple"
          @click="handleExport"
          v-hasPermi="['basic:production_device:export']"
        >导出
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="info"
          plain
          icon="el-icon-upload2"
          size="mini"
          @click="handleImport"
          v-hasPermi="['basic:production_device:import']"
        >导入
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="production_deviceList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="编号" align="center" prop="id" width="120" />
      <el-table-column label="生产设备编号" align="center" prop="code"/>
      <!--              <el-table-column label="客户编号" align="center" prop="customerId" />-->
      <!--              <el-table-column label="客户名称" align="center" prop="customerName" />-->
      <!--              <el-table-column label="代理商编号" align="center" prop="agentId" />-->
      <!--              <el-table-column label="代理商名称" align="center" prop="agentName" />-->
      <el-table-column label="生产设备名称" align="center" prop="name"/>
      <el-table-column label="功能描述" align="center" prop="description"/>
      <el-table-column label="安装时间" align="center" prop="installDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.installDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="影响设备数" align="center" prop="affectDeviceCount"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['basic:production_device:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['basic:production_device:remove']"
          >删除
          </el-button>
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

    <!-- 添加或修改生产设备对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
         <el-col :span="12">
           <el-form-item label="生产设备编号" prop="code">
             <el-input v-model="form.code" placeholder="请输入生产设备编号"/>
           </el-form-item>
          </el-col>
<!--          <el-col :span="12">-->
<!--            <el-form-item label="客户编号" prop="customerId">-->
<!--              <el-input v-model="form.customerId" placeholder="请输入客户编号"/>-->
<!--            </el-form-item>-->
<!--          </el-col>-->
<!--          <el-col :span="12">-->
<!--            <el-form-item label="客户名称" prop="customerName">-->
<!--              <el-input v-model="form.customerName" placeholder="请输入客户名称"/>-->
<!--            </el-form-item>-->
<!--          </el-col>-->
<!--          <el-col :span="12">-->
<!--            <el-form-item label="代理商编号" prop="agentId">-->
<!--              <el-input v-model="form.agentId" placeholder="请输入代理商编号"/>-->
<!--            </el-form-item>-->
<!--          </el-col>-->
<!--          <el-col :span="12">-->
<!--            <el-form-item label="代理商名称" prop="agentName">-->
<!--              <el-input v-model="form.agentName" placeholder="请输入代理商名称"/>-->
<!--            </el-form-item>-->
<!--          </el-col>-->
          <el-col :span="12">
            <el-form-item label="生产设备名称" prop="name">
              <el-input v-model="form.name" placeholder="请输入生产设备名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="功能描述" prop="description">
              <el-input v-model="form.description" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="安装时间" prop="installDate">
              <el-date-picker clearable
                              v-model="form.installDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择安装时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="影响设备数" prop="affectDeviceCount">
              <el-input v-model="form.affectDeviceCount" placeholder="请输入影响设备数"/>
            </el-form-item>
          </el-col>
          <!-- <el-col :span="12">
            <el-form-item label="删除标志" prop="delFlag">
              <el-input v-model="form.delFlag" placeholder="请输入删除标志"/>
            </el-form-item>
          </el-col> -->
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 导入对话框 -->
    <el-dialog :title="upload.title" :visible.sync="upload.open" width="400px" append-to-body>
      <el-upload
        ref="upload"
        :limit="1"
        accept=".xlsx, .xls"
        :disabled="upload.isUploading"
        :auto-upload="false"
        drag
      >
        <i class="el-icon-upload"></i>
        <div class="el-upload__text">将文件拖到此处，或<em>点击上传</em></div>
        <div class="el-upload__tip text-center" slot="tip">
          <div class="el-upload__tip" slot="tip">
            <el-checkbox v-model="upload.updateSupport">是否更新已存在的生产设备数据</el-checkbox>
          </div>
          <span>仅允许导入xls、xlsx格式文件。</span>
          <el-link type="primary" :underline="false" style="font-size:12px;vertical-align: baseline;" @click="importTemplate">下载模板</el-link>
        </div>
      </el-upload>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitFileForm">确 定</el-button>
        <el-button @click="upload.open = false">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  addProduction_device,
  delProduction_device,
  getProduction_device,
  listProduction_device,
  updateProduction_device
} from "@/api/basic/production_device";
import { getToken } from "@/utils/auth";
import request from '@/utils/request';

export default {
  name: "Production_device",
  components: {
  },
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
      // 生产设备表格数据
      production_deviceList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        code: null,
        customerId: null,
        customerName: null,
        agentId: null,
        agentName: null,
        name: null,
        description: null,
        installDate: null,
        affectDeviceCount: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {},
      // 生产设备导入参数
      upload: {
        // 是否显示弹出层（生产设备导入）
        open: false,
        // 弹出层标题（生产设备导入）
        title: "生产设备数据导入",
        // 是否禁用上传
        isUploading: false,
        // 是否更新已经存在的生产设备数据
        updateSupport: false,
        // 设置上传的请求头部
        headers: { Authorization: "Bearer " + getToken() },
        // 上传的地址
        url: process.env.VUE_APP_BASE_API + "/basic/production_device/importData"
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询生产设备列表 */
    getList() {
      this.loading = true;
      listProduction_device(this.queryParams).then(response => {
        this.production_deviceList = response.rows;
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
        code: null,
        customerId: null,
        customerName: null,
        agentId: null,
        agentName: null,
        name: null,
        description: null,
        installDate: null,
        affectDeviceCount: null,
        delFlag: null,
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
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    onRowClick(row) {
      if (!this.singleSelect) {
        return;
      }
      this.$emit('onSingleSelect', row)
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
      this.title = "添加生产设备";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getProduction_device(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改生产设备";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateProduction_device(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addProduction_device(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除生产设备编号为"' + ids + '"的数据项？').then(function () {
        return delProduction_device(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('basic/production_device/export', {
        ...this.queryParams
      }, `production_device_${new Date().getTime()}.xlsx`)
    },
    /** 导入按钮操作 */
    handleImport() {
      this.upload.title = "生产设备数据导入";
      this.upload.open = true;
    },
    /** 下载模板操作 */
    importTemplate() {
      this.download('basic/production_device/import/template', {}, `production_device_template_${new Date().getTime()}.xlsx`)
    },
    // 提交上传文件
    submitFileForm() {
      const fileList = this.$refs.upload.uploadFiles;
      if (fileList.length === 0) {
        this.$modal.msgError("请选择要上传的文件");
        return;
      }

      const file = fileList[0].raw;
      const formData = new FormData();
      formData.append('file', file);

      const url = `/basic/production_device/importData?updateSupport=${this.upload.updateSupport}`;

      this.upload.isUploading = true;
      this.$modal.loading("正在上传文件，请稍候...");

      request({
        url: url,
        method: 'post',
        data: formData,
        headers: {
          'Content-Type': 'multipart/form-data'
        }
      }).then(response => {
        this.upload.isUploading = false;
        this.$modal.closeLoading();
        this.$refs.upload.clearFiles();
        this.upload.open = false;

        this.$alert("<div style='overflow: auto;overflow-x: hidden;max-height: 70vh;padding: 10px 20px 0;'>" + response.msg + "</div>", "导入结果", { dangerouslyUseHTMLString: true });
        this.getList();
      }).catch(error => {
        this.upload.isUploading = false;
        this.$modal.closeLoading();
        this.$modal.msgError("导入失败：" + (error.msg || error.message || "未知错误"));
      });
    }
  }
};
</script>
