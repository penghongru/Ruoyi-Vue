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
      <!-- 刷新时间显示(固定在屏幕左上角) -->
      <div class="refresh-time">
        刷新时间：{{ refTime }}
      </div>

      <!-- 手动刷新按钮 -->
      <div class="refresh-button" @click="handleRefresh">
        <i :class="refreshing ? 'el-icon-loading' : 'el-icon-refresh'"></i>
        <span>{{ refreshing ? '刷新中...' : '刷新' }}</span>
      </div>

      <!-- 调试信息面板 -->
      <div class="debug-panel" v-if="showDebug">
        <div class="debug-header" @click="toggleDebug">
          <i class="el-icon-info"></i>
          <span>调试信息</span>
          <i :class="debugExpanded ? 'el-icon-arrow-up' : 'el-icon-arrow-down'"></i>
        </div>
        <div class="debug-content" v-show="debugExpanded">
          <div class="debug-item">
            <span class="debug-label">屏幕尺寸:</span>
            <span class="debug-value">{{ debugInfo.screenWidth }} x {{ debugInfo.screenHeight }}</span>
          </div>
          <div class="debug-item">
            <span class="debug-label">画布尺寸:</span>
            <span class="debug-value">{{ canvasWidth }} x {{ canvasHeight }}</span>
          </div>
          <div class="debug-item">
            <span class="debug-label">缩放比例:</span>
            <span class="debug-value">{{ debugInfo.scale }}</span>
          </div>
          <div class="debug-item">
            <span class="debug-label">缩放后尺寸:</span>
            <span class="debug-value">{{ debugInfo.scaledWidth }} x {{ debugInfo.scaledHeight }}</span>
          </div>
          <div class="debug-item">
            <span class="debug-label">屏幕占用:</span>
            <span class="debug-value">{{ debugInfo.screenUsagePercent }}</span>
          </div>
          <div class="debug-item">
            <span class="debug-label">网关编码:</span>
            <span class="debug-value">{{ gatewayCode }}</span>
          </div>
          <div class="debug-item">
            <span class="debug-label">组态名称:</span>
            <span class="debug-value">{{ configData ? configData.name : '-' }}</span>
          </div>
        </div>
      </div>

      <Preview
        :title="configData.name"
        :background-img="backgroundImg"
        :metadata="metadata"
        :active="0"
        :is-show="true"
        :style-str="previewStyle"
        ref-time-color="#333"
        :hide-ref-time="true"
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
      previewStyle: '',
      refTime: '', // 刷新时间
      canvasWidth: 1174, // 画布宽度，默认为安卓大屏尺寸
      canvasHeight: 660,  // 画布高度，默认为安卓大屏尺寸
      showDebug: true, // 是否显示调试面板
      debugExpanded: true, // 调试面板是否展开
      debugInfo: { // 调试信息
        screenWidth: 0,
        screenHeight: 0,
        scale: 0,
        scaledWidth: 0,
        scaledHeight: 0,
        screenUsagePercent: '-',
        offsetX: 0,
        offsetY: 0,
        actualPosition: '-'
      }
    }
  },
  created() {
    this.initPage()
  },
  mounted() {
    // 计算并应用缩放
    this.$nextTick(() => {
      this.calculateScale()
    })
  },
  beforeDestroy() {
    // 清理工作
  },
  methods: {
    // 已移除固定viewport设置，使用默认的device-width
    // viewport会在public/index.html中设置为width=device-width

    // 切换调试面板展开/收起
    toggleDebug() {
      this.debugExpanded = !this.debugExpanded
    },

    // 计算缩放比例并应用
    // ⭐ 简化版本：不再手动缩放，让WebView的LoadWithOverviewMode自动处理
    calculateScale() {
      this.$nextTick(() => {
        // 使用组态配置的画布尺寸
        const designWidth = this.canvasWidth
        const designHeight = this.canvasHeight

        // 获取实际屏幕尺寸（仅用于调试信息显示）
        const screenWidth = window.innerWidth
        const screenHeight = window.innerHeight

        console.log('📐 屏幕尺寸:', screenWidth, 'x', screenHeight)
        console.log('📐 画布尺寸:', designWidth, 'x', designHeight)
        console.log('📐 缩放模式: WebView自动缩放（LoadWithOverviewMode）')

        // 更新调试信息
        this.debugInfo = {
          screenWidth: Math.round(screenWidth),
          screenHeight: Math.round(screenHeight),
          scale: 'auto',
          scaledWidth: designWidth,
          scaledHeight: designHeight,
          screenUsagePercent: 'WebView自动',
          offsetX: 0,
          offsetY: 0,
          actualPosition: 'WebView自动适配'
        }

        // ⭐ 不再使用transform缩放，让WebView自动处理
        // 只设置画布的原始尺寸
        this.previewStyle = `
          width: ${designWidth}px;
          height: ${designHeight}px;
        `

        console.log('✅ 画布已设置为原始尺寸，由WebView自动缩放')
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

              // 从metadata中提取画布尺寸（仅用于显示，不影响实际渲染）
              if (this.metadata.canvas_width && this.metadata.canvas_height) {
                const configWidth = parseInt(this.metadata.canvas_width)
                const configHeight = parseInt(this.metadata.canvas_height)
                console.log('📐 组态配置的画布尺寸:', configWidth, 'x', configHeight)

                // 检查是否为安卓大屏尺寸
                if (configWidth === 1174 && configHeight === 660) {
                  console.log('✅ 组态使用安卓大屏尺寸，完美匹配')
                } else {
                  console.warn('⚠️ 组态使用其他尺寸，建议使用安卓大屏(1174x660)以获得最佳显示效果')
                }
              }
            } catch (error) {
              console.error('❌ metadata解析失败:', error)
              this.metadata = { list: [] }
            }
          }

          console.log('✅ 组态加载成功:', this.configData.name)

          // 更新刷新时间
          this.updateRefTime()

          // 计算并应用缩放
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

    // 更新刷新时间
    updateRefTime() {
      this.refTime = new Date().toLocaleString()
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

// 刷新时间显示
.refresh-time {
  position: fixed;
  top: 20px;
  left: 10px;
  z-index: 9999;
  display: flex;
  align-items: center;
  height: 44px;
  padding: 0 15px;
  font-size: 14px;
  color: #333;
  background: rgba(255, 255, 255, 0.9);
  border-radius: 4px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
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

// 调试面板
.debug-panel {
  position: fixed;
  bottom: 20px;
  right: 20px;
  z-index: 9999;
  background: rgba(0, 0, 0, 0.85);
  border-radius: 8px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.3);
  min-width: 280px;
  max-width: 400px;
  overflow: hidden;
  backdrop-filter: blur(10px);
}

.debug-header {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 12px 16px;
  background: rgba(102, 126, 234, 0.2);
  color: #fff;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  user-select: none;
  transition: background 0.3s ease;

  &:hover {
    background: rgba(102, 126, 234, 0.3);
  }

  i:last-child {
    margin-left: auto;
  }
}

.debug-content {
  padding: 12px 16px;
  max-height: 400px;
  overflow-y: auto;
}

.debug-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 8px 0;
  border-bottom: 1px solid rgba(255, 255, 255, 0.1);
  font-size: 12px;

  &:last-child {
    border-bottom: none;
  }
}

.debug-label {
  color: #999;
  font-weight: 500;
  min-width: 100px;
}

.debug-value {
  color: #67c23a;
  font-family: 'Courier New', monospace;
  text-align: right;
  word-break: break-all;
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
