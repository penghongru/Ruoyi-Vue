<template>
  <el-dialog
    title="JSON导入"
    :visible.sync="visible"
    width="800px"
    append-to-body
    :close-on-click-modal="false"
    @close="handleClose"
  >
    <div class="import-container">
      <!-- 导入方式选择 -->
      <el-card class="method-card" shadow="never">
        <div slot="header">
          <i class="el-icon-upload"></i>
          <span>选择导入方式</span>
        </div>
        <el-radio-group v-model="importMethod" @change="handleMethodChange">
          <el-radio label="file">
            <i class="el-icon-document"></i>
            文件上传
          </el-radio>
          <el-radio label="text">
            <i class="el-icon-edit-outline"></i>
            文本输入
          </el-radio>
        </el-radio-group>
      </el-card>

      <!-- 文件上传方式 -->
      <el-card v-if="importMethod === 'file'" class="upload-card" shadow="never">
        <div slot="header">
          <i class="el-icon-folder-opened"></i>
          <span>上传JSON文件</span>
        </div>
        <el-upload
          ref="upload"
          :auto-upload="false"
          :on-change="handleFileChange"
          :before-remove="handleFileRemove"
          :file-list="fileList"
          accept=".json"
          drag
          multiple
        >
          <i class="el-icon-upload"></i>
          <div class="el-upload__text">将文件拖到此处，或<em>点击上传</em></div>
          <div class="el-upload__tip" slot="tip">只能上传json文件，且不超过2MB</div>
        </el-upload>
      </el-card>

      <!-- 文本输入方式 -->
      <el-card v-if="importMethod === 'text'" class="text-card" shadow="never">
        <div slot="header">
          <i class="el-icon-edit"></i>
          <span>输入JSON数据</span>
        </div>
        <el-input
          v-model="jsonText"
          type="textarea"
          :rows="12"
          placeholder="请输入JSON格式的审批配置数据..."
          @input="validateJson"
        />
        <div class="json-status">
          <el-tag v-if="jsonValid === true" type="success" size="mini">
            <i class="el-icon-check"></i> JSON格式正确
          </el-tag>
          <el-tag v-else-if="jsonValid === false" type="danger" size="mini">
            <i class="el-icon-close"></i> JSON格式错误: {{ jsonError }}
          </el-tag>
        </div>
      </el-card>

      <!-- 租户信息配置 -->
      <el-card class="tenant-card" shadow="never">
        <div slot="header">
          <i class="el-icon-user"></i>
          <span>目标租户信息</span>
        </div>
        <el-form :model="tenantForm" :rules="tenantRules" ref="tenantForm" label-width="100px">
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="客户ID" prop="customerId">
                <el-input-number
                  v-model="tenantForm.customerId"
                  :min="1"
                  placeholder="请输入客户ID"
                  style="width: 100%"
                />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="客户名称" prop="customerName">
                <el-input
                  v-model="tenantForm.customerName"
                  placeholder="请输入客户名称"
                />
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="代理商ID" prop="agentId">
                <el-input-number
                  v-model="tenantForm.agentId"
                  :min="1"
                  placeholder="请输入代理商ID"
                  style="width: 100%"
                />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="代理商名称" prop="agentName">
                <el-input
                  v-model="tenantForm.agentName"
                  placeholder="请输入代理商名称"
                />
              </el-form-item>
            </el-col>
          </el-row>
        </el-form>
      </el-card>

      <!-- 导入预览 -->
      <el-card v-if="previewData.length > 0" class="preview-card" shadow="never">
        <div slot="header">
          <i class="el-icon-view"></i>
          <span>导入预览 ({{ previewData.length }} 条记录)</span>
        </div>
        <el-table :data="previewData" max-height="300" stripe>
          <el-table-column prop="name" label="审批名称" show-overflow-tooltip />
          <el-table-column prop="stepCount" label="步骤数" width="80" align="center">
            <template slot-scope="scope">
              <el-tag size="mini" type="success">{{ scope.row.stepCount }} 步</el-tag>
            </template>
          </el-table-column>
          <el-table-column label="状态" width="80" align="center">
            <template slot-scope="scope">
              <el-tag size="mini" :type="scope.row.status === '1' ? 'success' : 'danger'">
                {{ scope.row.status === '1' ? '启用' : '禁用' }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="remark" label="备注" show-overflow-tooltip />
        </el-table>
      </el-card>
    </div>

    <div slot="footer" class="dialog-footer">
      <div class="footer-left">
        <el-button @click="handlePreview" :disabled="!canPreview">
          <i class="el-icon-view"></i>
          预览数据
        </el-button>
      </div>
      <div class="footer-right">
        <el-button @click="handleClose">取 消</el-button>
        <el-button
          type="primary"
          @click="handleImport"
          :loading="importing"
          :disabled="!canImport"
        >
          <i class="el-icon-upload2"></i>
          开始导入
        </el-button>
      </div>
    </div>
  </el-dialog>
</template>

<script>
import { importTenantApprovalJson } from "@/api/basic/tenantApproval";

export default {
  name: 'JsonImportDialog',
  props: {
    value: {
      type: Boolean,
      default: false
    }
  },
  data() {
    return {
      visible: this.value,
      importMethod: 'file',
      fileList: [],
      jsonText: '',
      jsonValid: null,
      jsonError: '',
      previewData: [],
      importing: false,
      tenantForm: {
        customerId: null,
        customerName: '',
        agentId: null,
        agentName: ''
      },
      tenantRules: {
        customerId: [
          { required: true, message: "客户ID不能为空", trigger: "blur" }
        ],
        customerName: [
          { required: true, message: "客户名称不能为空", trigger: "blur" }
        ],
        agentId: [
          { required: true, message: "代理商ID不能为空", trigger: "blur" }
        ],
        agentName: [
          { required: true, message: "代理商名称不能为空", trigger: "blur" }
        ]
      }
    };
  },
  computed: {
    canPreview() {
      if (this.importMethod === 'file') {
        return this.fileList.length > 0;
      } else {
        return this.jsonValid === true;
      }
    },
    canImport() {
      return this.canPreview && this.previewData.length > 0;
    }
  },
  watch: {
    value(val) {
      this.visible = val;
    },
    visible(val) {
      this.$emit('input', val);
    }
  },
  methods: {
    handleMethodChange() {
      this.previewData = [];
      this.jsonValid = null;
      this.jsonError = '';
    },

    handleFileChange(file, fileList) {
      this.fileList = fileList;
      this.previewData = [];
    },

    handleFileRemove() {
      this.previewData = [];
    },

    validateJson() {
      if (!this.jsonText.trim()) {
        this.jsonValid = null;
        this.jsonError = '';
        return;
      }

      try {
        JSON.parse(this.jsonText);
        this.jsonValid = true;
        this.jsonError = '';
      } catch (e) {
        this.jsonValid = false;
        this.jsonError = e.message;
      }
    },

    async handlePreview() {
      try {
        let jsonData = '';
        
        if (this.importMethod === 'file') {
          if (this.fileList.length === 0) {
            this.$message.warning('请选择要导入的文件');
            return;
          }
          
          const file = this.fileList[0].raw;
          jsonData = await this.readFileAsText(file);
        } else {
          jsonData = this.jsonText;
        }

        const data = JSON.parse(jsonData);
        if (!Array.isArray(data)) {
          throw new Error('JSON数据必须是数组格式');
        }

        this.previewData = data.map(item => ({
          name: item.name || '未命名',
          stepCount: (item.bsTenantApprovalStepList || []).length,
          status: item.status || '1',
          remark: item.remark || ''
        }));

        this.$message.success(`预览成功，共 ${this.previewData.length} 条记录`);
      } catch (error) {
        this.$message.error('预览失败：' + error.message);
      }
    },

    handleImport() {
      this.$refs.tenantForm.validate(async (valid) => {
        if (!valid) {
          return;
        }

        try {
          this.importing = true;
          
          let jsonData = '';
          if (this.importMethod === 'file') {
            const file = this.fileList[0].raw;
            jsonData = await this.readFileAsText(file);
          } else {
            jsonData = this.jsonText;
          }

          const formData = new FormData();
          formData.append('jsonData', jsonData);
          formData.append('customerId', this.tenantForm.customerId);
          formData.append('customerName', this.tenantForm.customerName);
          formData.append('agentId', this.tenantForm.agentId);
          formData.append('agentName', this.tenantForm.agentName);

          const response = await importTenantApprovalJson(formData);
          this.$message.success(response.msg || '导入成功');
          this.$emit('success');
          this.handleClose();
        } catch (error) {
          this.$message.error('导入失败：' + (error.message || '未知错误'));
        } finally {
          this.importing = false;
        }
      });
    },

    readFileAsText(file) {
      return new Promise((resolve, reject) => {
        const reader = new FileReader();
        reader.onload = (e) => resolve(e.target.result);
        reader.onerror = (e) => reject(new Error('文件读取失败'));
        reader.readAsText(file);
      });
    },

    handleClose() {
      this.visible = false;
      this.importMethod = 'file';
      this.fileList = [];
      this.jsonText = '';
      this.jsonValid = null;
      this.jsonError = '';
      this.previewData = [];
      this.tenantForm = {
        customerId: null,
        customerName: '',
        agentId: null,
        agentName: ''
      };
      this.$refs.tenantForm && this.$refs.tenantForm.resetFields();
    }
  }
};
</script>

<style lang="scss" scoped>
.import-container {
  .method-card, .upload-card, .text-card, .tenant-card, .preview-card {
    margin-bottom: 20px;
    border: 1px solid #e4e7ed;

    ::v-deep .el-card__header {
      background: #f8f9fa;
      font-weight: 600;
      color: #303133;

      i {
        margin-right: 8px;
        color: #409eff;
      }
    }
  }

  .json-status {
    margin-top: 8px;
    text-align: right;
  }

  .dialog-footer {
    display: flex;
    justify-content: space-between;
    align-items: center;

    .footer-right {
      display: flex;
      gap: 12px;
    }
  }
}
</style>
