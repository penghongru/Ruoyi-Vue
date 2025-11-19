<template>
  <div class="app-login">
    <div class="login-container">
      <div class="login-header">
        <img src="@/assets/images/logo-z.png" class="logo" />
        <h2>设备管理系统</h2>
      </div>

      <el-form ref="loginForm" :model="loginForm" :rules="loginRules" class="login-form">
        <el-form-item prop="username">
          <el-input
            v-model="loginForm.username"
            placeholder="请输入账号"
            prefix-icon="el-icon-user"
            size="large"
          />
        </el-form-item>

        <el-form-item prop="password">
          <el-input
            v-model="loginForm.password"
            type="password"
            placeholder="请输入密码"
            prefix-icon="el-icon-lock"
            size="large"
            @keyup.enter.native="handleLogin"
          />
        </el-form-item>

        <el-form-item prop="code" v-if="captchaEnabled">
          <el-row :gutter="10">
            <el-col :span="14">
              <el-input
                v-model="loginForm.code"
                placeholder="验证码"
                prefix-icon="el-icon-key"
                size="large"
                @keyup.enter.native="handleLogin"
              />
            </el-col>
            <el-col :span="10">
              <img :src="codeUrl" @click="getCode" class="code-img" />
            </el-col>
          </el-row>
        </el-form-item>

        <el-form-item>
          <el-button
            :loading="loading"
            type="primary"
            size="large"
            class="login-btn"
            @click="handleLogin"
          >
            {{ loading ? '登录中...' : '登 录' }}
          </el-button>
        </el-form-item>
      </el-form>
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
                // ⭐ APP端的saveToken方法会自动调用loadOverviewPage(),不需要前端跳转
                console.log('📱 等待APP端跳转到总览页...')
              } else {
                console.warn('⚠️ AppBridge不可用,可能不是在APP中打开')
                // 如果不是在APP中打开,直接跳转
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
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 100vh;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  padding: 20px;
}

.login-container {
  width: 100%;
  max-width: 400px;
  background: white;
  border-radius: 12px;
  padding: 40px 30px;
  box-shadow: 0 10px 40px rgba(0, 0, 0, 0.2);
}

.login-header {
  text-align: center;
  margin-bottom: 30px;

  .logo {
    width: 60px;
    height: 60px;
    margin-bottom: 10px;
  }

  h2 {
    margin: 0;
    color: #333;
    font-size: 24px;
  }
}

.login-form {
  .el-form-item {
    margin-bottom: 20px;
  }

  .code-img {
    width: 100%;
    height: 40px;
    cursor: pointer;
    border-radius: 4px;
  }

  .login-btn {
    width: 100%;
    height: 45px;
    font-size: 16px;
    border-radius: 6px;
  }
}


