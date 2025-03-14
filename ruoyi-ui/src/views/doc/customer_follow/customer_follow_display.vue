<template>
  <div>
    <el-dialog :title="title" :visible.sync="dialog.open" width="70%" append-to-body>
      <div v-loading="loading">
        <div v-if="list.length === 0" class="record-empty">
          <i class="el-icon-document record-empty-icon"></i>
          <div>暂无跟进记录</div>
        </div>
        <div v-else class="record-list">
          <div v-for="(record, index) in list" :key="index" class="record-list-item">
            <div class="record-header">
              <div class="record-title">{{ record.title || '客户跟进记录' }}</div>
              <div class="record-info">
                <span>处理人: {{ record.chargeName || '未指定' }}</span>
                <span class="record-status" :style="getStatusStyleByText(record.status)">
                  {{ record.status }}
                </span>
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
  </div>
</template>

<script>
import {listCustomer_follow} from "@/api/doc/customer_follow";
import {parseTime} from '@/utils/ruoyi';

export default {
  name: "CustomerFollowDisplay",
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
      }
    };
  },
  computed: {
    // 添加计算属性访问记录列表（保持兼容）
    recordList() {
      return this.list;
    }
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

    // 重置查询参数
    reset() {
      this.list = [];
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

/deep/ .el-timeline-item__tail {
  border-left: 2px solid #e4e7ed;
}

/deep/ .el-timeline-item__node--primary {
  background-color: #409EFF;
}

/deep/ .el-timeline-item__node--success {
  background-color: #67C23A;
}

/deep/ .el-timeline-item__node--warning {
  background-color: #E6A23C;
}

/deep/ .el-timeline-item__node--danger {
  background-color: #F56C6C;
}
</style>
