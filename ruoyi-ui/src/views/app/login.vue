<template>
  <div class="app-login">
    <!-- 动态背景 -->
    <div class="bg-animation">
      <div class="particle" v-for="i in 15" :key="i"></div>
    </div>

    <div class="login-box">
      <!-- Logo区域 -->
      <div class="logo-section">
        <img src="@/assets/images/logo-z.png" class="logo-img" />
        <h1 class="title">贝腾气质量智控系统</h1>
        <p class="subtitle">Biteman IoT Platform</p>
      </div>

      <!-- 表单区域 -->
      <el-form ref="loginForm" :model="loginForm" :rules="loginRules" class="login-form">
        <el-form-item prop="username">
          <el-input
            v-model="loginForm.username"
            placeholder="请输入账号"
            prefix-icon="el-icon-user"
            class="login-input"
          />
        </el-form-item>

        <el-form-item prop="password">
          <el-input
            v-model="loginForm.password"
            type="password"
            placeholder="请输入密码"
            prefix-icon="el-icon-lock"
            class="login-input"
            @keyup.enter.native="handleLogin"
          />
        </el-form-item>

        <el-form-item prop="code" v-if="captchaEnabled">
          <div class="code-row">
            <el-input
              v-model="loginForm.code"
              placeholder="验证码"
              prefix-icon="el-icon-key"
              class="login-input code-input"
              @keyup.enter.native="handleLogin"
            />
            <div class="code-box" @click="getCode">
              <img :src="codeUrl" class="code-img" />
            </div>
          </div>
        </el-form-item>

        <el-form-item>
          <el-button
            :loading="loading"
            type="primary"
            class="login-button"
            @click="handleLogin"
          >
            {{ loading ? '登录中...' : '立即登录' }}
          </el-button>
        </el-form-item>
      </el-form>

      <div class="footer-info">智能设备 · 智慧管理</div>
    </div>
  </div>
</template>

<script>
import { getCodeImg } from '@/api/login'

export default {
  name: 'AppLogin',
  data() {
    return {
      loginForm: {
        username: '',
        password: '',
        code: '',
        uuid: ''
      },
      loginRules: {
        username: [{ required: true, message: '请输入账号', trigger: 'blur' }],
        password: [{ required: true, message: '请输入密码', trigger: 'blur' }],
        code: [{ required: true, message: '请输入验证码', trigger: 'change' }]
      },
      loading: false,
      captchaEnabled: true,
      codeUrl: ''
    }
  },
  created() {
    this.getCode()
  },
  methods: {
    // 获取验证码
    getCode() {
      getCodeImg().then(res => {
        this.captchaEnabled = res.captchaEnabled === undefined ? true : res.captchaEnabled
        if (this.captchaEnabled) {
          this.codeUrl = 'data:image/gif;base64,' + res.img
          this.loginForm.uuid = res.uuid
        }
      })
    },

    // 登录
    handleLogin() {
      this.$refs.loginForm.validate(valid => {
        if (valid) {
          this.loading = true

          this.$store.dispatch('Login', this.loginForm)
            .then(() => {
              const token = this.$store.state.user.token

              console.log('✅ 登录成功,获取到token:', token ? '已获取' : '未获取')

              // 通过JSBridge将token传递给APP
              if (window.AppBridge && window.AppBridge.saveToken) {
                console.log('📱 调用APP的saveToken方法')
                window.AppBridge.saveToken(token)
                console.log('📱 等待APP端跳转到总览页...')
              } else {
                console.warn('⚠️ AppBridge不可用,可能不是在APP中打开')
                this.$router.push('/app/overview')
              }

              this.loading = false
            })
            .catch(() => {
              this.loading = false
              if (this.captchaEnabled) {
                this.getCode()
              }
            })
        }
      })
    }
  }
}
</script>

<style scoped lang="scss">
.app-login {
  position: relative;
  // 使用固定高度适配安卓大屏WebView（692dp可用高度，scale=0.5后为346px CSS像素）
  // 但为了兼容不同设备，使用100%填满容器
  min-height: 100%;
  height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 10px;
  background: linear-gradient(135deg, #1e3c72 0%, #2a5298 50%, #7e22ce 100%);
  overflow: hidden;
  box-sizing: border-box;
}

// 背景动画
.bg-animation {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  pointer-events: none;
  overflow: hidden;

  .particle {
    position: absolute;
    width: 4px;
    height: 4px;
    background: rgba(255, 255, 255, 0.6);
    border-radius: 50%;
    animation: float 15s linear infinite;

    @for $i from 1 through 15 {
      &:nth-child(#{$i}) {
        left: random(100) * 1%;
        animation-delay: random(5) * 1s;
        animation-duration: (10 + random(10)) * 1s;
      }
    }
  }

  @keyframes float {
    0% {
      transform: translateY(100vh) scale(0);
      opacity: 0;
    }
    10% {
      opacity: 1;
    }
    90% {
      opacity: 1;
    }
    100% {
      transform: translateY(-100px) scale(1);
      opacity: 0;
    }
  }
}

// 登录盒子
.login-box {
  position: relative;
  width: 100%;
  max-width: 320px;
  background: rgba(255, 255, 255, 0.95);
  backdrop-filter: blur(10px);
  border-radius: 16px;
  padding: 20px 24px;
  box-shadow: 0 20px 60px rgba(0, 0, 0, 0.3);
  animation: slideUp 0.5s ease-out;
  z-index: 10;

  @keyframes slideUp {
    from {
      opacity: 0;
      transform: translateY(30px);
    }
    to {
      opacity: 1;
      transform: translateY(0);
    }
  }
}

// Logo区域
.logo-section {
  text-align: center;
  margin-bottom: 16px;

  .logo-img {
    width: 50px;
    height: 50px;
    margin-bottom: 8px;
    border-radius: 12px;
    box-shadow: 0 5px 15px rgba(255, 140, 0, 0.3);
  }

  .title {
    margin: 0 0 4px 0;
    font-size: 18px;
    font-weight: 700;
    color: #1a1a1a;
    background: linear-gradient(135deg, #ff8c00 0%, #ff6b00 100%);
    -webkit-background-clip: text;
    -webkit-text-fill-color: transparent;
  }

  .subtitle {
    margin: 0;
    font-size: 10px;
    color: #999;
    letter-spacing: 1px;
    text-transform: uppercase;
  }
}

// 表单
.login-form {
  ::v-deep .el-form-item {
    margin-bottom: 12px;
  }

  ::v-deep .el-form-item__error {
    font-size: 10px;
  }

  .login-input {
    ::v-deep .el-input__inner {
      height: 36px;
      line-height: 36px;
      border-radius: 8px;
      border: 2px solid #e4e7ed;
      font-size: 13px;
      transition: all 0.3s;

      &:focus {
        border-color: #ff8c00;
        box-shadow: 0 0 0 3px rgba(255, 140, 0, 0.1);
      }
    }

    ::v-deep .el-input__prefix {
      left: 10px;
      font-size: 14px;
      color: #909399;
    }

    ::v-deep .el-input__inner {
      padding-left: 35px;
    }
  }

  .code-row {
    display: flex;
    gap: 8px;

    .code-input {
      flex: 1;
    }

    .code-box {
      width: 90px;
      height: 36px;
      border-radius: 8px;
      overflow: hidden;
      cursor: pointer;
      transition: all 0.3s;

      &:hover {
        transform: scale(1.05);
        box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
      }

      .code-img {
        width: 100%;
        height: 100%;
        display: block;
        object-fit: cover;
      }
    }
  }

  .login-button {
    width: 100%;
    height: 38px;
    font-size: 14px;
    font-weight: 600;
    border-radius: 8px;
    background: linear-gradient(135deg, #ff8c00 0%, #ff6b00 100%);
    border: none;
    box-shadow: 0 6px 20px rgba(255, 140, 0, 0.3);
    transition: all 0.3s;
    letter-spacing: 2px;

    &:hover {
      transform: translateY(-2px);
      box-shadow: 0 8px 25px rgba(255, 140, 0, 0.4);
    }

    &:active {
      transform: translateY(0);
    }
  }
}

// 底部信息
.footer-info {
  margin-top: 12px;
  text-align: center;
  font-size: 11px;
  color: #999;
  letter-spacing: 1px;
}
</style>


