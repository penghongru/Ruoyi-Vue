<template>
  <el-dialog
    title="JSON导出"
    :visible.sync="visible"
    width="700px"
    append-to-body
    :close-on-click-modal="false"
    @close="handleClose"
  >
    <div class="export-container">
      <!-- 导出配置 -->
      <el-card class="config-card" shadow="never">
        <div slot="header">
          <i class="el-icon-setting"></i>
          <span>导出配置</span>
        </div>
        <el-form :model="exportConfig" label-width="120px">
          <el-form-item label="文件名称">
            <el-input
              v-model="exportConfig.fileName"
              placeholder="请输入文件名称"
              suffix-icon="el-icon-document"
            >
              <template slot="append">.json</template>
            </el-input>
          </el-form-item>
          <el-form-item label="导出格式">
            <el-radio-group v-model="exportConfig.format">
              <el-radio label="pretty">
                <i class="el-icon-view"></i>
                格式化 (便于阅读)
              </el-radio>
              <el-radio label="compact">
                <i class="el-icon-document"></i>
                压缩格式 (文件更小)
              </el-radio>
            </el-radio-group>
          </el-form-item>
          <el-form-item label="包含字段">
            <el-checkbox-group v-model="exportConfig.includeFields">
              <el-checkbox label="id">ID</el-checkbox>
              <el-checkbox label="createTime">创建时间</el-checkbox>
              <el-checkbox label="updateTime">更新时间</el-checkbox>
              <el-checkbox label="createBy">创建人</el-checkbox>
              <el-checkbox label="updateBy">更新人</el-checkbox>
            </el-checkbox-group>
          </el-form-item>
        </el-form>
      </el-card>

      <!-- 导出数据预览 -->
      <el-card class="preview-card" shadow="never">
        <div slot="header">
          <i class="el-icon-view"></i>
          <span>导出数据预览 ({{ selectedData.length }} 条记录)</span>
        </div>
        <el-table :data="selectedData" max-height="300" stripe>
          <el-table-column prop="code" label="审批编号" width="140" show-overflow-tooltip />
          <el-table-column prop="name" label="审批名称" show-overflow-tooltip />
          <el-table-column label="步骤数" width="80" align="center">
            <template slot-scope="scope">
              <el-tag size="mini" type="success">{{ scope.row.stepCount || 0 }} 步</el-tag>
            </template>
          </el-table-column>
          <el-table-column label="状态" width="80" align="center">
            <template slot-scope="scope">
              <el-tag size="mini" :type="scope.row.status === '1' ? 'success' : 'danger'">
                {{ scope.row.status === '1' ? '启用' : '禁用' }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="创建时间" width="160" show-overflow-tooltip>
            <template slot-scope="scope">
              {{ parseTime(scope.row.createTime, '{y}-{m}-{d}') }}
            </template>
          </el-table-column>
        </el-table>
      </el-card>

      <!-- JSON预览 -->
      <el-card v-if="jsonPreview" class="json-card" shadow="never">
        <div slot="header">
          <i class="el-icon-document"></i>
          <span>JSON预览</span>
          <div class="header-actions">
            <el-button size="mini" @click="copyToClipboard">
              <i class="el-icon-document-copy"></i>
              复制
            </el-button>
          </div>
        </div>
        <div class="json-preview">
          <pre>{{ jsonPreview }}</pre>
        </div>
      </el-card>
    </div>

    <div slot="footer" class="dialog-footer">
      <div class="footer-left">
        <el-button @click="generatePreview">
          <i class="el-icon-view"></i>
          生成预览
        </el-button>
      </div>
      <div class="footer-right">
        <el-button @click="handleClose">取 消</el-button>
        <el-button
          type="primary"
          @click="handleExport"
          :loading="exporting"
          :disabled="selectedData.length === 0"
        >
          <i class="el-icon-download"></i>
          导出文件
        </el-button>
      </div>
    </div>
  </el-dialog>
</template>

<script>
import { exportTenantApprovalJson } from "@/api/basic/tenantApproval";

export default {
  name: 'JsonExportDialog',
  props: {
    value: {
      type: Boolean,
      default: false
    },
    selectedIds: {
      type: Array,
      default: () => []
    },
    selectedData: {
      type: Array,
      default: () => []
    }
  },
  data() {
    return {
      visible: this.value,
      exporting: false,
      jsonPreview: '',
      exportConfig: {
        fileName: `tenant_approval_${new Date().toISOString().slice(0, 10)}`,
        format: 'pretty',
        includeFields: []
      }
    };
  },
  watch: {
    value(val) {
      this.visible = val;
    },
    visible(val) {
      this.$emit('input', val);
      if (val) {
        this.initConfig();
      }
    }
  },
  methods: {
    initConfig() {
      this.exportConfig.fileName = `tenant_approval_${new Date().toISOString().slice(0, 10)}`;
      this.jsonPreview = '';
    },

    async generatePreview() {
      if (this.selectedIds.length === 0) {
        this.$message.warning('请选择要导出的数据');
        return;
      }

      try {
        const response = await exportTenantApprovalJson(this.selectedIds);
        let jsonData = JSON.parse(response.data);

        // 根据配置过滤字段
        if (this.exportConfig.includeFields.length > 0) {
          jsonData = jsonData.map(item => {
            const filteredItem = { ...item };
            const fieldsToRemove = ['id', 'createTime', 'updateTime', 'createBy', 'updateBy']
              .filter(field => !this.exportConfig.includeFields.includes(field));

            fieldsToRemove.forEach(field => {
              delete filteredItem[field];
              if (filteredItem.bsTenantApprovalStepList) {
                filteredItem.bsTenantApprovalStepList.forEach(step => {
                  delete step[field];
                });
              }
            });

            return filteredItem;
          });
        }

        // 格式化JSON
        if (this.exportConfig.format === 'pretty') {
          this.jsonPreview = JSON.stringify(jsonData, null, 2);
        } else {
          this.jsonPreview = JSON.stringify(jsonData);
        }

        this.$message.success('预览生成成功');
      } catch (error) {
        this.$message.error('预览生成失败：' + error.message);
      }
    },

    async handleExport() {
      if (this.selectedIds.length === 0) {
        this.$message.warning('请选择要导出的数据');
        return;
      }

      try {
        this.exporting = true;

        const response = await exportTenantApprovalJson(this.selectedIds);
        let jsonData = JSON.parse(response.data);

        // 根据配置过滤字段
        if (this.exportConfig.includeFields.length > 0) {
          jsonData = jsonData.map(item => {
            const filteredItem = { ...item };
            const fieldsToRemove = ['id', 'createTime', 'updateTime', 'createBy', 'updateBy']
              .filter(field => !this.exportConfig.includeFields.includes(field));

            fieldsToRemove.forEach(field => {
              delete filteredItem[field];
              if (filteredItem.bsTenantApprovalStepList) {
                filteredItem.bsTenantApprovalStepList.forEach(step => {
                  delete step[field];
                });
              }
            });

            return filteredItem;
          });
        }

        // 格式化并下载
        let jsonString;
        if (this.exportConfig.format === 'pretty') {
          jsonString = JSON.stringify(jsonData, null, 2);
        } else {
          jsonString = JSON.stringify(jsonData);
        }

        this.downloadJson(jsonString, this.exportConfig.fileName + '.json');
        this.$message.success('导出成功');
        this.handleClose();
      } catch (error) {
        this.$message.error('导出失败：' + error.message);
      } finally {
        this.exporting = false;
      }
    },

    downloadJson(content, fileName) {
      const blob = new Blob([content], { type: 'application/json' });
      const url = window.URL.createObjectURL(blob);
      const link = document.createElement('a');
      link.href = url;
      link.download = fileName;
      document.body.appendChild(link);
      link.click();
      document.body.removeChild(link);
      window.URL.revokeObjectURL(url);
    },

    copyToClipboard() {
      if (!this.jsonPreview) {
        this.$message.warning('请先生成预览');
        return;
      }

      navigator.clipboard.writeText(this.jsonPreview).then(() => {
        this.$message.success('已复制到剪贴板');
      }).catch(() => {
        // 兼容性处理
        const textArea = document.createElement('textarea');
        textArea.value = this.jsonPreview;
        document.body.appendChild(textArea);
        textArea.select();
        document.execCommand('copy');
        document.body.removeChild(textArea);
        this.$message.success('已复制到剪贴板');
      });
    },

    handleClose() {
      this.visible = false;
      this.jsonPreview = '';
      this.exportConfig = {
        fileName: `tenant_approval_${new Date().toISOString().slice(0, 10)}`,
        format: 'pretty',
        includeFields: []
      };
    }
  }
};
</script>

<style lang="scss" scoped>
.export-container {
  .config-card, .preview-card, .json-card {
    margin-bottom: 20px;
    border: 1px solid #e4e7ed;

    ::v-deep .el-card__header {
      background: #f8f9fa;
      font-weight: 600;
      color: #303133;
      display: flex;
      justify-content: space-between;
      align-items: center;

      i {
        margin-right: 8px;
        color: #409eff;
      }

      .header-actions {
        margin-left: auto;
      }
    }
  }

  .json-card {
    .json-preview {
      max-height: 300px;
      overflow-y: auto;
      background: #f5f7fa;
      border: 1px solid #e4e7ed;
      border-radius: 4px;
      padding: 16px;

      pre {
        margin: 0;
        font-size: 12px;
        color: #606266;
        white-space: pre-wrap;
        word-break: break-all;
      }
    }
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
