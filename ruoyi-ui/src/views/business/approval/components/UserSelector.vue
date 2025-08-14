<template>
  <div class="user-selector">
    <el-select
      v-model="selectedUserId"
      placeholder="请选择审批人员"
      filterable
      remote
      reserve-keyword
      :remote-method="searchUsers"
      :loading="loading"
      @change="handleUserChange"
      style="width: 100%"
    >
      <el-option
        v-for="user in userOptions"
        :key="user.userId"
        :label="`${user.nickName}(${user.userName})`"
        :value="user.userId"
      >
        <span style="float: left">{{ user.nickName }}</span>
        <span style="float: right; color: #8492a6; font-size: 13px">{{ user.userName }}</span>
      </el-option>
    </el-select>
  </div>
</template>

<script>
import { listUser } from '@/api/system/user'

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
        const response = await listUser({ pageNum: 1, pageSize: 1000 })
        this.allUsers = response.rows || []
        this.userOptions = this.allUsers.slice(0, 20) // 默认显示前20个
        
        // 如果有初始值，确保在选项中
        if (this.value && this.userName) {
          const existingUser = this.userOptions.find(user => user.userId == this.value)
          if (!existingUser) {
            this.userOptions.unshift({
              userId: this.value,
              nickName: this.userName,
              userName: this.userName
            })
          }
        }
      } catch (error) {
        console.error('加载用户列表失败:', error)
        this.$message.error('加载用户列表失败')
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
        userName: selectedUser ? selectedUser.nickName : ''
      })
    }
  }
}
</script>

<style scoped>
.user-selector {
  width: 100%;
}
</style>
