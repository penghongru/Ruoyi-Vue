<template>
  <div class="app-overview">
    <!-- 加载中 -->
    <div v-if="loading" class="loading-container">
      <i class="el-icon-loading"></i>
      <p>加载组态中...</p>
    </div>

    <!-- 未找到组态 -->
    <div v-else-if="!configData" class="empty-container">
      <i class="el-icon-warning-outline"></i>
      <p class="empty-title">未找到对应的组态配置</p>
      <p class="empty-tip">网关编码: {{ gatewayCode }}</p>
      <p class="empty-hint">请在PC端"项目监控-组态管理"中为该网关配置安卓大屏组态</p>
    </div>

    <!-- 组态详情 -->
    <div v-else class="preview-container">
      <!-- 手动刷新按钮 -->
      <div class="refresh-button" @click="handleRefresh">
        <i :class="refreshing ? 'el-icon-loading' : 'el-icon-refresh'"></i>
        <span>{{ refreshing ? '刷新中...' : '刷新' }}</span>
      </div>

      <Preview
        :title="configData.name"
        :background-img="backgroundImg"
        :metadata="metadata"
        :active="0"
        :is-show="true"
        :style-str="previewStyle"
        ref-time-color="#333"
      />
    </div>
  </div>
</template>

<script>
import { getByGatewayCode } from '@/api/project/customer_configuration'
import { setToken, removeToken } from '@/utils/auth'
import Preview from '@/views/project/customer_configuration/components/preview.vue'

export default {
  name: 'AppOverview',
  components: {
    Preview
  },
  data() {
    return {
      loading: true,
      refreshing: false,
      gatewayCode: '',
      configData: null,
      backgroundImg: '',
      metadata: {
        list: []
      },
      previewStyle: ''
    }
  },
  created() {
    this.initPage()
    this.calculateScale()
  },
  mounted() {
    // 监听窗口大小变化,重新计算缩放比例
    window.addEventListener('resize', this.calculateScale)
  },
  beforeDestroy() {
    window.removeEventListener('resize', this.calculateScale)
  },
  methods: {
    // 计算缩放比例
    calculateScale() {
      this.$nextTick(() => {
        // PC端组态通常是1920x1080设计的
        const designWidth = 1920
        const designHeight = 1080

        // 获取实际屏幕尺寸
        const screenWidth = window.innerWidth
        const screenHeight = window.innerHeight

        // 计算缩放比例(取宽高中较小的比例,确保内容完全显示)
        const scaleX = screenWidth / designWidth
        const scaleY = screenHeight / designHeight
        const scale = Math.min(scaleX, scaleY)

        // 计算缩放后的实际尺寸
        const scaledWidth = designWidth * scale
        const scaledHeight = designHeight * scale

        // 计算居中偏移
        const offsetX = (screenWidth - scaledWidth) / 2
        const offsetY = (screenHeight - scaledHeight) / 2

        // 设置样式
        this.previewStyle = `
          position: fixed;
          width: ${designWidth}px;
          height: ${designHeight}px;
          left: ${offsetX}px;
          top: ${offsetY}px;
          transform: scale(${scale});
          transform-origin: 0 0;
          z-index: 1;
        `

        console.log('📐 屏幕尺寸:', screenWidth, 'x', screenHeight)
        console.log('📐 设计尺寸:', designWidth, 'x', designHeight)
        console.log('📐 缩放比例:', scale)
        console.log('📐 缩放后尺寸:', scaledWidth, 'x', scaledHeight)
      })
    },

    // 初始化页面
    async initPage() {
      try {
        // 1. 从URL参数获取网关编码
        this.gatewayCode = this.$route.query.gatewayCode
        console.log('📱 网关编码:', this.gatewayCode)

        if (!this.gatewayCode) {
          this.$message.error('网关编码不能为空')
          this.loading = false
          return
        }

        // 2. 通过JSBridge获取token
        if (window.AppBridge && window.AppBridge.getToken) {
          const token = window.AppBridge.getToken()
          console.log('📱 从APP获取token:', token ? '已获取' : '未获取')

          if (token) {
            // 设置token到Cookie和Vuex
            setToken(token)
            this.$store.commit('SET_TOKEN', token)
          }
        } else {
          console.warn('⚠️ AppBridge不可用,使用现有token')
        }

        // 3. 调用API查询组态详情
        await this.loadConfiguration()

      } catch (error) {
        console.error('❌ 初始化失败:', error)
        this.$message.error('初始化失败: ' + error.message)
        this.loading = false
      }
    },

    // 加载组态配置
    async loadConfiguration() {
      try {
        console.log('📊 开始查询组态配置...')

        const response = await getByGatewayCode(this.gatewayCode)
        console.log('📊 查询结果:', response)

        if (response.code === 200 && response.data) {
          this.configData = response.data
          this.backgroundImg = process.env.VUE_APP_BASE_API + response.data.backgroundImg

          // 解析metadata
          if (response.data.metadata) {
            try {
              this.metadata = JSON.parse(response.data.metadata)
            } catch (error) {
              console.error('❌ metadata解析失败:', error)
              this.metadata = { list: [] }
            }
          }

          console.log('✅ 组态加载成功:', this.configData.name)

          // 组态加载成功后,重新计算缩放比例
          this.$nextTick(() => {
            this.calculateScale()
          })
        } else {
          console.warn('⚠️ 未找到组态配置')
          this.configData = null
        }

      } catch (error) {
        console.error('❌ 加载组态失败:', error)

        // 检测401错误(token过期)
        if (error.response && error.response.status === 401) {
          console.warn('⚠️ Token过期,清除token并跳转登录')
          this.handleTokenExpired()
        } else {
          this.$message.error('加载组态失败: ' + error.message)
        }
      } finally {
        this.loading = false
      }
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

    // 手动刷新
    async handleRefresh() {
      if (this.refreshing) {
        return
      }

      this.refreshing = true
      console.log('🔄 手动刷新组态...')

      try {
        await this.loadConfiguration()
        this.$message.success('刷新成功')
      } catch (error) {
        console.error('❌ 刷新失败:', error)
        this.$message.error('刷新失败: ' + error.message)
      } finally {
        this.refreshing = false
      }
    }
  }
}
</script>

<style scoped lang="scss">
.app-overview {
  width: 100%;
  min-height: 100vh;
  background: transparent;
  overflow: hidden;
  position: relative;
}

// 组态容器
.preview-container {
  width: 100%;
  height: 100vh;
  overflow: hidden;
  position: relative;
  background: transparent;
}

// 刷新按钮
.refresh-button {
  position: fixed;
  top: 20px;
  right: 20px;
  z-index: 9999;
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 12px 20px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  border-radius: 25px;
  box-shadow: 0 4px 15px rgba(102, 126, 234, 0.4);
  cursor: pointer;
  transition: all 0.3s ease;
  font-size: 14px;
  font-weight: 500;
  user-select: none;

  i {
    font-size: 16px;
  }

  &:hover {
    transform: translateY(-2px);
    box-shadow: 0 6px 20px rgba(102, 126, 234, 0.6);
  }

  &:active {
    transform: translateY(0);
    box-shadow: 0 2px 10px rgba(102, 126, 234, 0.4);
  }
}

// 加载中样式
.loading-container {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  min-height: 100vh;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;

  i {
    font-size: 48px;
    margin-bottom: 20px;
    animation: rotate 1.5s linear infinite;
  }

  p {
    font-size: 16px;
    letter-spacing: 1px;
  }
}

@keyframes rotate {
  from {
    transform: rotate(0deg);
  }
  to {
    transform: rotate(360deg);
  }
}

// 空状态样式
.empty-container {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  min-height: 100vh;
  padding: 40px 20px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;

  i {
    font-size: 80px;
    margin-bottom: 30px;
    opacity: 0.8;
  }

  .empty-title {
    font-size: 20px;
    font-weight: bold;
    margin: 10px 0;
  }

  .empty-tip {
    font-size: 14px;
    margin: 10px 0;
    opacity: 0.9;
  }

  .empty-hint {
    font-size: 13px;
    margin-top: 20px;
    padding: 15px 20px;
    background: rgba(255, 255, 255, 0.1);
    border-radius: 8px;
    max-width: 400px;
    text-align: center;
    line-height: 1.6;
  }
}
</style>
