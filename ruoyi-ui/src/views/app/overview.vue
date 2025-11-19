<template>
  <div class="app-overview">
    <div class="header">
      <h2>设备总览</h2>
      <div class="gateway-info">
        <span>网关: {{ gatewayCode }}</span>
        <el-button type="text" size="small" @click="handleLogout">退出</el-button>
      </div>
    </div>

    <div class="content">
      <el-card shadow="hover">
        <div slot="header">
          <span>设备列表</span>
          <el-button style="float: right; padding: 3px 0" type="text" @click="refreshData">
            刷新
          </el-button>
        </div>

        <div class="placeholder">
          <p>网关编号: {{ gatewayCode }}</p>
          <p>此处由前端程序员实现设备管理相关内容</p>
          <el-button type="primary" @click="loadDeviceData">加载设备数据(示例)</el-button>
        </div>
      </el-card>
    </div>
  </div>
</template>

<script>
import { getDeviceRealtimeByGatewayCode } from '@/api/business/device'
import { setToken, removeToken } from '@/utils/auth'

export default {
  name: 'AppOverview',
  data() {
    return {
      gatewayCode: '',
      deviceData: null
    }
  },
  created() {
    this.initPage()
  },
  methods: {
    // 初始化页面
    initPage() {
      // 1. 从URL获取网关编码
      this.gatewayCode = this.$route.query.gatewayCode || ''

      // 2. 通过JSBridge获取token(不从URL获取,更安全)
      let token = ''
      if (window.AppBridge && window.AppBridge.getToken) {
        token = window.AppBridge.getToken()
        console.log('✅ 从APP获取token:', token ? '已获取' : '未获取')
      } else {
        console.warn('⚠️ AppBridge不可用,可能不是在APP中打开')
      }

      // 3. 设置token到Cookie和Vuex
      if (token) {
        // 设置到Cookie(axios会从这里读取)
        setToken(token)

        // 设置到Vuex
        this.$store.commit('SET_TOKEN', token)

        console.log('✅ Token已设置,后续API请求会自动携带此token')
      } else {
        // 没有token,跳转到登录页
        console.warn('❌ 未获取到token,跳转到登录页')
        this.$router.push('/app/login')
        return
      }

      // 4. 如果没有网关编号,尝试从APP获取
      if (!this.gatewayCode && window.AppBridge && window.AppBridge.getGatewayCode) {
        this.gatewayCode = window.AppBridge.getGatewayCode()
        console.log('✅ 从APP获取网关编号:', this.gatewayCode)
      }

      // 5. 加载数据(可选,由前端程序员决定何时加载)
      // if (this.gatewayCode) {
      //   this.loadDeviceData()
      // }
    },

    // 加载设备数据(示例方法,供前端程序员参考)
    loadDeviceData() {
      if (!this.gatewayCode) {
        this.$message.warning('网关编号不能为空')
        return
      }

      console.log('📡 调用API,axios会自动在请求头中添加token')

      // 这个API调用会自动携带token
      getDeviceRealtimeByGatewayCode(this.gatewayCode)
        .then(response => {
          this.deviceData = response.data
          console.log('✅ 数据加载成功:', this.deviceData)
          this.$message.success('数据加载成功')
          // TODO: 前端程序员在这里处理数据展示
        })
        .catch(error => {
          console.error('❌ 加载设备数据失败:', error)

          // 检查是否是401错误(token过期)
          if (error.response && error.response.status === 401) {
            this.$message.error('登录已过期,请重新登录')
            this.handleTokenExpired()
          } else {
            this.$message.error('加载数据失败')
          }
        })
    },

    // 刷新数据
    refreshData() {
      this.loadDeviceData()
    },

    // Token过期处理
    handleTokenExpired() {
      // 1. 清除Cookie中的token
      removeToken()

      // 2. 清除Vuex中的token
      this.$store.commit('SET_TOKEN', '')

      // 3. 通知APP清除SharedPreferences中的token
      if (window.AppBridge && window.AppBridge.clearToken) {
        console.log('📱 通知APP清除token')
        window.AppBridge.clearToken()
        // APP端会自动重新加载登录页面
      } else {
        // 如果不是在APP中,直接跳转到登录页
        this.$router.push('/app/login')
      }
    },

    // 退出登录
    handleLogout() {
      this.$confirm('确定要退出登录吗?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.handleTokenExpired()
      })
    }
  }
}
</script>

<style scoped lang="scss">
.app-overview {
  min-height: 100vh;
  background: #f0f2f5;
}

.header {
  background: white;
  padding: 15px 20px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  display: flex;
  justify-content: space-between;
  align-items: center;

  h2 {
    margin: 0;
    font-size: 20px;
    color: #333;
  }

  .gateway-info {
    display: flex;
    align-items: center;
    gap: 15px;
    font-size: 14px;
    color: #666;
  }
}

.content {
  padding: 20px;
}

.placeholder {
  text-align: center;
  padding: 40px 20px;
  color: #666;

  p {
    margin: 10px 0;
  }
}
</style>
