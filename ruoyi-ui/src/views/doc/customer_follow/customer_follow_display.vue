<template>
  <div>
    <el-dialog :title="title" :visible.sync="dialog.open" width="70%" append-to-body>
      <div v-loading="loading">
        <!-- 状态筛选 -->
        <div class="filter-container">
          <span class="filter-label">状态筛选：</span>
          <el-radio-group v-model="filterStatus" size="small" @change="handleFilterChange">
            <el-radio-button label="">全部</el-radio-button>
            <el-radio-button v-for="dict in dict.type.cw_customer_follow_status"
                             :key="dict.value"
                             :label="dict.value">
              {{ dict.label }}
            </el-radio-button>
          </el-radio-group>
        </div>

        <div v-if="filteredRecords.length === 0" class="record-empty">
          <i class="el-icon-document record-empty-icon"></i>
          <div>暂无跟进记录</div>
        </div>
        <div v-else class="record-list">
          <div v-for="(record, index) in filteredRecords" :key="index" class="record-list-item">
            <div class="record-header">
              <div class="record-title">{{ record.title || '客户跟进记录' }}</div>
              <div class="record-info">
                <span>处理人: {{ record.chargeName || '未指定' }}</span>
                <span class="record-status" :style="getStatusStyleByText(record.status)">
                  {{ record.status }}
                </span>
                <el-button type="text" icon="el-icon-edit" @click="handleEdit(record)">编辑</el-button>
              </div>
            </div>
            <div class="record-content" v-html="record.content"></div>
            <div class="record-footer">
              <div class="record-charge">
                <i class="el-icon-time record-charge-icon"></i>
                <span>跟进日期: {{ record.followDate }}</span>
              </div>
              <div>
                创建时间: {{ record.createTime }}
              </div>
            </div>
          </div>
        </div>
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialog.open = false">关 闭</el-button>
      </div>
    </el-dialog>

    <!-- 编辑记录对话框 -->
    <el-dialog title="编辑跟进记录" :visible.sync="editDialog.open" width="60%" append-to-body>
      <el-form ref="editForm" :model="editForm" :rules="editRules" label-width="100px">
        <el-form-item label="跟进日期" prop="followDate">
          <el-date-picker
            v-model="editForm.followDate"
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
              v-for="dict in dict.type.cw_customer_follow_status"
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
import {listCustomer_follow, updateCustomer_follow} from "@/api/doc/customer_follow";
import {parseTime} from '@/utils/ruoyi';
import Editor from "@/components/Editor";

export default {
  name: "CustomerFollowDisplay",
  components: {
    Editor
  },
  dicts: ['cw_customer_follow_status'],
  data() {
    return {
      // 遮罩层
      loading: false,
      // 弹出层
      dialog: {
        open: false
      },
      // 标题
      title: '客户跟进记录',
      // 列表数据
      list: [],
      // 查询参数
      queryParams: {
        customerId: null,
        pageNum: 1,
        pageSize: 9999,
        orderByColumn: 'create_time',
        isAsc: 'desc'
      },
      // 编辑对话框
      editDialog: {
        open: false
      },
      // 编辑表单
      editForm: {
        id: null,
        title: '',
        status: '',
        followDate: '',
        content: '',
        version: 0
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
      // 状态选项
      statusOptions: [],
      // 状态筛选
      filterStatus: '',
    };
  },
  computed: {
    // 添加计算属性访问记录列表（保持兼容）
    recordList() {
      return this.list;
    },

    // 筛选后的记录
    filteredRecords() {
      if (!this.filterStatus) {
        return this.list;
      }

      return this.list.filter(record =>
        record.status === this.filterStatus ||
        // 如果status是值而不是文本标签，则尝试匹配
        record.status === this.getStatusText(this.filterStatus)
      );
    }
  },
  created() {
    // 加载状态选项
    this.getDicts("cw_customer_follow_status").then(response => {
      console.log("跟进记录状态字典数据:", response.data);
      this.statusOptions = response.data;
      if (this.statusOptions && this.statusOptions.length > 0) {
        console.log("成功加载状态选项:", this.statusOptions);
      } else {
        console.error("状态选项为空!");
      }
    }).catch(error => {
      console.error("加载状态字典数据失败:", error);
    });
  },
  methods: {
    parseTime,
    /**
     * 显示跟进记录
     * @param {number} customerId 客户ID
     * @param {string} customerName 客户名称
     */
    display(customerId, customerName = '') {
      this.reset();
      this.queryParams.customerId = customerId;
      console.log("跟进记录请求参数:", {customerId: customerId, customerName: customerName});
      this.title = (customerName ? customerName + ' 的' : '客户') + '跟进记录';
      this.dialog.open = true;
      this.getList();
    },

    // 获取状态文本
    getStatusText(status) {
      const statusMap = {
        '0': '未处理',
        '1': '跟进中',
        '2': '已成交',
        '3': '已流失',
        '4': '重点客户'
      };

      // 优先使用字典中的标签
      if (this.dict && this.dict.type && this.dict.type.cw_customer_follow_status) {
        const found = this.dict.type.cw_customer_follow_status.find(item => item.value === status);
        if (found) {
          return found.label;
        }
      }

      // 回退到硬编码的标签
      return statusMap[status] || '未知状态';
    },

    // 为兼容性添加别名
    getStatusLabel(status) {
      return this.getStatusText(status);
    },

    // 重置查询参数和筛选
    reset() {
      this.list = [];
      this.filterStatus = '';
      this.queryParams = {
        customerId: null,
        pageNum: 1,
        pageSize: 9999,
        orderByColumn: 'create_time',
        isAsc: 'desc'
      };
    },

    // 获取跟进记录列表
    getList() {
      this.loading = true;
      console.log("跟进记录查询参数:", this.queryParams);

      // 确保客户ID正确传递
      const params = {
        ...this.queryParams,
        customerId: Number(this.queryParams.customerId) || null
      };

      listCustomer_follow(params).then(response => {
        console.log("跟进记录API返回数据:", response);
        this.list = response.rows || [];
        console.log("跟进记录列表数据:", this.list);
        this.loading = false;
      }).catch((error) => {
        console.error("跟进记录API错误:", error);
        this.loading = false;
      });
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

    // 获取状态样式（基于文本状态）
    getStatusStyleByText(status) {
      const styles = {
        '待跟进': {backgroundColor: '#F4F4F5', color: '#909399'},
        '跟进中': {backgroundColor: '#ECF5FF', color: '#409EFF'},
        '已成交': {backgroundColor: '#F0F9EB', color: '#67C23A'},
        '已流失': {backgroundColor: '#FDF6EC', color: '#E6A23C'},
        '重点客户': {backgroundColor: '#FEF0F0', color: '#F56C6C'}
      };
      return styles[status] || {};
    },

    // 处理编辑操作
    handleEdit(record) {
      this.editForm = {
        id: record.id,
        title: record.title,
        status: record.status,
        followDate: record.followDate,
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
          updateCustomer_follow(this.editForm).then(response => {
            this.$modal.msgSuccess("修改成功");
            this.editDialog.open = false;
            this.getList(); // 刷新列表
          }).catch(error => {
            console.error("更新跟进记录失败:", error);
          }).finally(() => {
            this.loading = false;
          });
        }
      });
    },

    // 处理筛选变化
    handleFilterChange() {
      console.log("筛选状态变更为:", this.filterStatus);
    }
  }
};
</script>

<style scoped>
.content-box {
  margin: 10px 0;
  max-height: 200px;
  overflow-y: auto;
}

.record-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-top: 10px;
  font-size: 12px;
  color: #909399;
}

.empty-data {
  text-align: center;
  padding: 30px 0;
  color: #909399;
  font-size: 14px;
}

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
