<template>
  <div class="user-selector">
    <el-select
      v-model="selectedUserId"
      placeholder="请选择租户内的审批人员"
      filterable
      remote
      reserve-keyword
      :remote-method="searchUsers"
      :loading="loading"
      @change="handleUserChange"
      style="width: 100%"
    >
      <el-option
        v-if="userOptions.length === 0 && !loading"
        value=""
        disabled
      >
        <div class="empty-option">
          <i class="el-icon-warning"></i>
          <span>当前租户下暂无可选用户</span>
        </div>
      </el-option>
      <el-option
        v-for="user in userOptions"
        :key="user.userId"
        :label="`${user.nickName}(${user.userName})`"
        :value="user.userId"
      >
        <div class="user-option">
          <div class="user-info">
            <span class="user-name">{{ user.nickName }}</span>
            <span class="user-account">{{ user.userName }}</span>
          </div>
          <div class="user-dept" v-if="user.deptName">
            <el-tag size="mini" type="info">{{ user.deptName }}</el-tag>
          </div>
        </div>
      </el-option>
    </el-select>
  </div>
</template>

<script>
import { getTenantUserList } from '@/api/basic/tenantApproval'

export default {
  name: 'UserSelector',
  props: {
    value: {
      type: [String, Number],
      default: null
    },
    userName: {
      type: String,
      default: ''
    }
  },
  data() {
    return {
      selectedUserId: this.value,
      userOptions: [],
      loading: false,
      allUsers: [] // 缓存所有用户
    }
  },
  watch: {
    value(newVal) {
      this.selectedUserId = newVal
      if (newVal && this.userName) {
        // 如果有传入的用户名，添加到选项中
        const existingUser = this.userOptions.find(user => user.userId == newVal)
        if (!existingUser) {
          this.userOptions.unshift({
            userId: newVal,
            nickName: this.userName,
            userName: this.userName
          })
        }
      }
    }
  },
  mounted() {
    this.loadAllUsers()
  },
  methods: {
    async loadAllUsers() {
      try {
        this.loading = true

        // 使用专门的租户用户列表接口
        const response = await getTenantUserList()
        this.allUsers = response.data || []
        this.userOptions = this.allUsers.slice(0, 20) // 默认显示前20个

        // 如果有初始值，确保在选项中
        if (this.value && this.userName) {
          const existingUser = this.userOptions.find(user => user.userId == this.value)
          if (!existingUser) {
            this.userOptions.unshift({
              userId: this.value,
              nickName: this.userName,
              userName: this.userName,
              deptName: '未知部门'
            })
          }
        }
      } catch (error) {
        console.error('加载租户用户列表失败:', error)
        this.$message.error('加载租户用户列表失败')
      } finally {
        this.loading = false
      }
    },

    searchUsers(query) {
      if (query !== '') {
        this.loading = true
        setTimeout(() => {
          this.userOptions = this.allUsers.filter(user => {
            return user.nickName.toLowerCase().includes(query.toLowerCase()) ||
                   user.userName.toLowerCase().includes(query.toLowerCase())
          })
          this.loading = false
        }, 200)
      } else {
        this.userOptions = this.allUsers.slice(0, 20)
      }
    },

    handleUserChange(userId) {
      const selectedUser = this.userOptions.find(user => user.userId == userId)
      this.$emit('input', userId)
      this.$emit('user-change', {
        userId: userId,
        userName: selectedUser ? selectedUser.nickName : '',
        userAccount: selectedUser ? selectedUser.userName : ''
      })
    }
  }
}
</script>

<style scoped>
.user-selector {
  width: 100%;
}

.user-option {
  display: flex;
  justify-content: space-between;
  align-items: center;
  width: 100%;
}

.user-info {
  display: flex;
  flex-direction: column;
  flex: 1;
}

.user-name {
  font-size: 14px;
  color: #303133;
  font-weight: 500;
}

.user-account {
  font-size: 12px;
  color: #909399;
  margin-top: 2px;
}

.user-dept {
  margin-left: 8px;
}

.empty-option {
  display: flex;
  align-items: center;
  justify-content: center;
  color: #909399;
  font-size: 14px;
  padding: 8px 0;
}

.empty-option i {
  margin-right: 8px;
  color: #f56c6c;
}
</style>
