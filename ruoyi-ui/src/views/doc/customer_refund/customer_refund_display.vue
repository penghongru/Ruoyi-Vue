<template>
  <div>
    <el-dialog :title="customerName ? customerName + ' 的回访记录' : '回访记录'" :visible.sync="dialog.open" width="70%"
               append-to-body>
      <div v-loading="loading">
        <!-- 添加状态筛选 -->
        <div class="filter-container">
          <span class="filter-label">状态筛选：</span>
          <el-radio-group v-model="filterStatus" size="small" @change="handleFilterChange">
            <el-radio-button label="">全部</el-radio-button>
            <el-radio-button v-for="dict in dict.type.cw_customer_refund_status"
                             :key="dict.value"
                             :label="dict.value">
              {{ dict.label }}
            </el-radio-button>
          </el-radio-group>
        </div>

        <!-- 记录为空时的提示 -->
        <div v-if="filteredRecordList.length === 0" class="record-empty">
          <i class="el-icon-document record-empty-icon"></i>
          <div>暂无回访记录</div>
        </div>

        <!-- 记录列表 -->
        <div v-else class="record-list">
          <!-- 列表项 -->
          <div v-for="(item, index) in filteredRecordList" :key="index" class="record-list-item">
            <!-- 记录头部 -->
            <div class="record-header">
              <div class="record-title">{{ item.title }}</div>
              <div class="record-info">
                <span class="record-date">{{ item.refundDate }}</span>
                <span class="record-status" :style="getStatusStyleByText(item.status)">
                  {{ item.status }}
                </span>
                <el-button type="text" icon="el-icon-edit" @click="handleEdit(item)">编辑</el-button>
              </div>
            </div>

            <!-- 记录内容 -->
            <div class="record-content" v-html="item.content"></div>

            <!-- 记录底部 -->
            <div class="record-footer">
              <div class="record-charge">
                <i class="el-icon-user record-charge-icon"></i>
                <span>{{ item.chargeName || '未指定' }}</span>
              </div>
              <div>
                创建时间: {{ item.createTime }}
              </div>
            </div>
          </div>
        </div>
      </div>

      <div slot="footer">
        <el-button @click="dialog.open = false">关闭</el-button>
      </div>
    </el-dialog>

    <!-- 编辑记录对话框 -->
    <el-dialog title="编辑回访记录" :visible.sync="editDialog.open" width="60%" append-to-body>
      <el-form ref="editForm" :model="editForm" :rules="editRules" label-width="100px">
        <el-form-item label="回访日期" prop="refundDate">
          <el-date-picker
            v-model="editForm.refundDate"
            type="date"
            placeholder="选择日期"
            value-format="yyyy-MM-dd">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="标题" prop="title">
          <el-input v-model="editForm.title" placeholder="请输入标题"></el-input>
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-select v-model="editForm.status" placeholder="请选择状态">
            <el-option
              v-for="dict in dict.type.cw_customer_refund_status"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="内容" prop="content">
          <editor v-model="editForm.content" :min-height="192"></editor>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitEdit">保 存</el-button>
        <el-button @click="editDialog.open = false">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {listCustomer_refund, updateCustomer_refund} from "@/api/doc/customer_refund";
import Editor from "@/components/Editor";

export default {
  name: "CustomerRefundDisplay",
  components: {
    Editor
  },
  dicts: ['cw_customer_refund_status'],
  data() {
    return {
      customerId: null,
      customerName: '',
      dialog: {
        open: false,
      },
      loading: false,
      recordList: [],
      statusOptions: [],
      // 编辑对话框
      editDialog: {
        open: false
      },
      // 编辑表单
      editForm: {
        id: null,
        title: '',
        status: '',
        refundDate: '',
        content: '',
        version: 0,
        customerId: null,
        customerName: '',
        chargeId: null,
        chargeName: ''
      },
      // 表单校验
      editRules: {
        title: [
          {required: true, message: "标题不能为空", trigger: "blur"}
        ],
        status: [
          {required: true, message: "状态不能为空", trigger: "change"}
        ]
      },
      filterStatus: '',
      filteredRecordList: []
    }
  },
  created() {
    this.getDicts("cw_customer_refund_status").then(response => {
      console.log("回访记录状态字典数据:", response.data);
      this.statusOptions = response.data;
      if (this.statusOptions && this.statusOptions.length > 0) {
        console.log("成功加载回访状态选项:", this.statusOptions);
      } else {
        console.error("回访状态选项为空!");
      }
    }).catch(error => {
      console.error("加载回访状态字典数据失败:", error);
    });
  },
  methods: {
    display(customerId, customerName) {
      console.log("回访记录请求参数:", {customerId: customerId, customerName: customerName});
      this.customerId = Number(customerId) || null;
      this.customerName = customerName || '';
      this.dialog.open = true;
      this.getList();
    },
    getList() {
      this.loading = true;
      const params = {
        customerId: this.customerId,
        pageSize: 9999,
        orderByColumn: 'refundDate',
        isAsc: 'desc'
      };
      console.log("回访记录查询参数:", params);
      listCustomer_refund(params).then(response => {
        console.log("回访记录API返回数据:", response);
        this.recordList = response.rows || [];
        console.log("回访记录列表数据:", this.recordList);
        if (this.recordList.length > 0) {
          console.log("回访记录示例数据:", this.recordList[0]);
        }
        this.loading = false;
        this.filteredRecordList = this.recordList;
      }).catch((error) => {
        console.error("回访记录API错误:", error);
        this.loading = false;
      });
    },

    // 获取状态标签
    getStatusLabel(status) {
      if (!this.statusOptions || this.statusOptions.length === 0) {
        return this.getStatusText(status);
      }

      const found = this.statusOptions.find(function (item) {
        return item.value === status;
      });

      return found ? found.label : this.getStatusText(status);
    },

    // 获取状态文本（备用）
    getStatusText(status) {
      const statusMap = {
        '0': '未回访',
        '1': '已回访',
        '2': '满意',
        '3': '一般',
        '4': '不满意'
      };
      return statusMap[status] || '未知状态';
    },

    // 获取状态样式
    getStatusStyle(status) {
      const styles = {
        '0': {backgroundColor: '#F4F4F5', color: '#909399'},
        '1': {backgroundColor: '#ECF5FF', color: '#409EFF'},
        '2': {backgroundColor: '#F0F9EB', color: '#67C23A'},
        '3': {backgroundColor: '#FDF6EC', color: '#E6A23C'},
        '4': {backgroundColor: '#FEF0F0', color: '#F56C6C'}
      };
      return styles[status] || {};
    },

    // 获取状态样式（根据文本）
    getStatusStyleByText(status) {
      const styles = {
        '未回访': {backgroundColor: '#F4F4F5', color: '#909399'},
        '已回访': {backgroundColor: '#ECF5FF', color: '#409EFF'},
        '满意': {backgroundColor: '#F0F9EB', color: '#67C23A'},
        '一般': {backgroundColor: '#FDF6EC', color: '#E6A23C'},
        '不满意': {backgroundColor: '#FEF0F0', color: '#F56C6C'}
      };
      return styles[status] || {};
    },

    // 处理编辑操作
    handleEdit(record) {
      this.editForm = {
        id: record.id,
        title: record.title,
        status: record.status,
        refundDate: record.refundDate,
        content: record.content,
        version: record.version,
        customerId: record.customerId,
        customerName: record.customerName,
        chargeId: record.chargeId,
        chargeName: record.chargeName
      };
      this.editDialog.open = true;
    },

    // 提交编辑
    submitEdit() {
      this.$refs.editForm.validate(valid => {
        if (valid) {
          this.loading = true;
          updateCustomer_refund(this.editForm).then(response => {
            this.$modal.msgSuccess("修改成功");
            this.editDialog.open = false;
            this.getList(); // 刷新列表
          }).catch(error => {
            console.error("更新回访记录失败:", error);
          }).finally(() => {
            this.loading = false;
          });
        }
      });
    },

    // 处理筛选变化
    handleFilterChange() {
      console.log("回访记录筛选状态变更为:", this.filterStatus);
      if (this.filterStatus) {
        this.filteredRecordList = this.recordList.filter(item => item.status === this.filterStatus);
      } else {
        this.filteredRecordList = this.recordList;
      }
    }
  }
}
</script>

<style scoped>
.record-info {
  display: flex;
  align-items: center;
  gap: 12px;
}

.record-status {
  padding: 2px 8px;
  border-radius: 12px;
  font-size: 12px;
}

/deep/ .el-dialog__body {
  padding: 20px;
}

/deep/ .ql-container {
  min-height: 200px;
}

.filter-container {
  margin-bottom: 15px;
  padding: 8px;
  background-color: #f8f8f9;
  border-radius: 4px;
  display: flex;
  align-items: center;
}

.filter-label {
  margin-right: 10px;
  font-weight: 500;
}
</style>
