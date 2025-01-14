<template>
  <div class="login">
    <el-card shadow="always" style="border-radius: 20px;background-color: rgba(255,255,255,0.6)">
      <el-form ref="loginForm" :model="loginForm" :rules="loginRules" class="login-form">
        <el-form-item>
          <div class="d-fr" style="padding: 0 25px;">
            <img src="@/assets/logo/logo.png" class="w100 m-b" />
          </div>
        </el-form-item>
        <el-form-item prop="tenantName" v-if="tenantEnable">
          <el-input v-model="loginForm.tenantName" type="text" auto-complete="off" placeholder="请输入租户名称">
            <svg-icon slot="prefix" icon-class="international" class="el-input__icon input-icon"/>
          </el-input>
        </el-form-item>
        <el-form-item prop="username" v-if="type === 'input'">
          <div class="d-f">
            <el-input
              v-model="loginForm.username"
              type="text"
              auto-complete="off"
              placeholder="账号"
            >
              <svg-icon slot="prefix" icon-class="user" class="el-input__icon input-icon"/>
            </el-input>
            <span @click="setType('select')" style="font-size: 12px; margin-left: 10px; width: 90px;">快捷登陆</span>
          </div>
        </el-form-item>
        <el-form-item prop="username" v-if="type === 'select'">
          <div class="d-f">
            <el-select
              v-model="loginForm.username"
              type="text"
              auto-complete="off"
              placeholder="账号"
              class="w100"
            >
              <svg-icon slot="prefix" icon-class="user" class="el-input__icon input-icon"/>
              <!-- <el-option value="admin">admin</el-option> -->
              <el-option :value="user" v-for="user in userList">{{ user }}</el-option>
            </el-select>
            <a @click="setType('input')" style="font-size: 12px; margin-left: 10px; width: 90px;">其他账号</a>
          </div>
        </el-form-item>
        <el-form-item prop="password">
          <el-input
            v-model="loginForm.password"
            type="password"
            auto-complete="off"
            placeholder="密码"
            @keyup.enter.native="handleLogin"
          >
            <svg-icon slot="prefix" icon-class="password" class="el-input__icon input-icon"/>
          </el-input>
        </el-form-item>
        <el-form-item prop="code" v-if="captchaEnabled">
          <el-input
            v-model="loginForm.code"
            auto-complete="off"
            placeholder="验证码"
            style="width: 63%"
            @keyup.enter.native="handleLogin"
          >
            <svg-icon slot="prefix" icon-class="validCode" class="el-input__icon input-icon"/>
          </el-input>
          <div class="login-code">
            <img :src="codeUrl" @click="getCode" class="login-code-img"/>
          </div>
        </el-form-item>
        <!-- <el-checkbox v-model="loginForm.rememberMe" style="margin:0px 0px 25px 0px; transform: scale(1);">记住密码</el-checkbox> -->
        <el-form-item style="width:100%;">
          <el-button
            :loading="loading"
            size="medium"
            type="primary"
            style="width:100%;border-radius: 5px"
            @click.native.prevent="handleLogin"
          >
            <span v-if="!loading">登 录</span>
            <span v-else>登 录 中...</span>
          </el-button>
          <div style="float: right;" v-if="register">
            <router-link class="link-type" :to="'/register'">立即注册</router-link>
          </div>
        </el-form-item>
      </el-form>
    </el-card>
    <!--  底部  -->
    <div class="el-login-footer">
      <span>Copyright © 2024 合德数智 All Rights Reserved.</span>
    </div>
  </div>
</template>

<script>
import {getCodeImg} from "@/api/login";
import {userAll} from "@/api/platform/action";
import Cookies from "js-cookie";
import {decrypt, encrypt} from '@/utils/jsencrypt'
import {getTenantEnable} from "@/api/system/config";

export default {
  name: "Login",
  data() {
    return {
      codeUrl: "",
      type: 'select',
      loginForm: {
        tenantName: '',
        username: "",
        password: "",
        rememberMe: false,
        code: "",
        uuid: ""
      },
      loginRules: {
        tenantName: [
          {required: true, trigger: "blur", message: "请输入您的租户"}
        ],
        username: [
          {required: true, trigger: "blur", message: "请输入您的账号"}
        ],
        password: [
          {required: true, trigger: "blur", message: "请输入您的密码"}
        ],
        // code: [{required: true, trigger: "change", message: "请输入验证码"}]
      },
      loading: false,
      // 验证码开关
      captchaEnabled: true,
      // 注册开关
      register: false,
      redirect: undefined,
      tenantEnable: false,
      userList: []
    };
  },
  watch: {
    $route: {
      handler: function (route) {
        this.redirect = route.query && route.query.redirect;
      },
      immediate: true
    }
  },
  created() {
    this.userAll()
    this.getTenantConfig();
    this.getCode();
    // this.getCookie();
  },
  methods: {
    userAll () {
      userAll().then(res => {
        for (var idx in res.data) {
          if (res.data[idx] !== 'admin' && res.data[idx] !== 'test') {
            this.userList.push(res.data[idx])
          }
        }
      })
    },
    setType (type) {
      this.type = type
    },
    getTenantConfig() {
      getTenantEnable().then(res => {
        if (res.msg === 'false') {
          this.tenantEnable = false;
        } else if (res.msg === 'true') {
          this.tenantEnable = true;
        }
      })
    },
    getCode() {
      getCodeImg().then(res => {
        this.captchaEnabled = res.captchaEnabled === undefined ? true : res.captchaEnabled;
        if (this.captchaEnabled) {
          this.codeUrl = "data:image/gif;base64," + res.img;
          this.loginForm.uuid = res.uuid;
        }
      });
    },
    getCookie() {
      const tenantName = localStorage.getItem("tenantName");
      const username = localStorage.getItem("username");
      const password = localStorage.getItem("password");
      const rememberMe = localStorage.getItem('rememberMe')
      this.loginForm = {
        tenantName: tenantName === undefined ? this.loginForm.tenantName : tenantName,
        username: username === undefined ? this.loginForm.username : username,
        password: password === undefined ? this.loginForm.password : decrypt(password),
        rememberMe: rememberMe === undefined ? false : Boolean(rememberMe)
      };
    },
    handleLogin() {
      this.$refs.loginForm.validate(valid => {
        if (valid) {
          this.loading = true;
          if (this.loginForm.rememberMe) {
            localStorage.setItem("tenantName", this.loginForm.tenantName, {expires: 21600});
            localStorage.setItem("username", this.loginForm.username, {expires: 21600});
            localStorage.setItem("password", encrypt(this.loginForm.password), {expires: 21600});
            localStorage.setItem('rememberMe', this.loginForm.rememberMe, {expires: 21600});
          } else {
            localStorage.removeItem("tenantName");
            localStorage.removeItem("username");
            localStorage.removeItem("password");
            localStorage.removeItem('rememberMe');
          }
          this.$store.dispatch("Login", this.loginForm).then(() => {
            this.$router.push({path: this.redirect || "/"}).catch(() => {
            });
          }).catch(() => {
            this.loading = false;
            if (this.captchaEnabled) {
              this.getCode();
            }
          });
        }
      });
    }
  }
};
</script>

<style rel="stylesheet/scss" lang="scss">
.login {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100%;
  background-image: url("../assets/images/login-background.jpg");
  background-size: cover;
}

.title {
  margin: 0px auto 30px auto;
  text-align: center;
  color: #707070;
}

.login-form {
  width: 420px;
  padding: 25px 25px 5px 25px;

  .el-input {
    height: 38px;

    input {
      height: 38px;
    }
  }

  .input-icon {
    height: 39px;
    width: 14px;
    margin-left: 2px;
  }
}

.login-tip {
  font-size: 13px;
  text-align: center;
  color: #bfbfbf;
}

.login-code {
  width: 33%;
  height: 38px;
  float: right;

  img {
    cursor: pointer;
    vertical-align: middle;
  }
}

.el-login-footer {
  height: 40px;
  line-height: 40px;
  position: fixed;
  bottom: 0;
  width: 100%;
  text-align: center;
  color: #fff;
  font-family: Arial;
  font-size: 12px;
  letter-spacing: 1px;
}

.login-code-img {
  height: 38px;
}
</style>
