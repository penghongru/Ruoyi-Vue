<template>
  <div>
    <el-dialog :title="customerName ? customerName + ' 的回访记录' : '回访记录'" :visible.sync="dialog.open" width="70%"
               append-to-body>
      <div v-loading="loading">
        <!-- 记录为空时的提示 -->
        <div v-if="recordList.length === 0" class="record-empty">
          <i class="el-icon-document record-empty-icon"></i>
          <div>暂无回访记录</div>
        </div>

        <!-- 记录列表 -->
        <div v-else class="record-list">
          <!-- 列表项 -->
          <div v-for="(item, index) in recordList" :key="index" class="record-list-item">
            <!-- 记录头部 -->
            <div class="record-header">
              <div class="record-title">{{ item.title }}</div>
              <div class="record-info">
                <span class="record-date">{{ item.refundDate }}</span>
                <span class="record-status" :style="getStatusStyleByText(item.status)">
                  {{ item.status }}
                </span>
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
  </div>
</template>

<script>
import {listCustomer_refund} from "@/api/doc/customer_refund";

export default {
  name: "CustomerRefundDisplay",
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
    }
  },
  created() {
    this.getDicts("cw_customer_refund_status").then(response => {
      this.statusOptions = response.data;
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
    }
  }
}
</script>
