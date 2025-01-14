<template>
  <div class="navbar">
    <!-- <hamburger id="hamburger-container" :is-active="sidebar.opened" class="hamburger-container" @toggleClick="toggleSideBar" /> -->

    <!-- <breadcrumb id="breadcrumb-container" class="breadcrumb-container" v-if="!topNav"/>
    <top-nav id="topmenu-container" class="topmenu-container" v-if="topNav"/> -->
    <div class="navbar-title">
      <div class="navbar-box1"></div>
      <div class="navbar-box2"></div>
      <div class="navbar-box3"></div>
      固定式危废规范化管理终端<span class="small">HDSZ1.0.5.4</span>
      <div class="navbar-line"></div>
    </div>


    <div class="right-menu">
      <div style="color: #fff;">
        当前平台：{{ configObj.flag }}
        <el-button :loading="loading" @click="getConfig" icon="el-icon-refresh" circle size="mini" style="margin-left: 5px;"></el-button>
      </div>

      <div class="navbar-time-box">
        {{ name }}
        <div style="font-size: 14px;">
          {{ nowTime }}
        </div>
      </div>

      <div v-if="$route.path === '/index'">
        <el-button @click="logout" type="primary" round size="small" class="navbar-button">
          <div class="navbar-div">
            <svg class="icon navbar-svg" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="5292" width="22" height="22"><path d="M445.741176 620.423529c-12.047059 12.047059-12.047059 36.141176 0 48.188236 6.023529 6.023529 18.070588 12.047059 24.094118 12.047059s18.070588-6.023529 24.094118-12.047059l138.541176-138.541177c12.047059-12.047059 12.047059-36.141176 0-54.211764L493.929412 349.364706c-12.047059-12.047059-36.141176-12.047059-48.188236 0-12.047059 12.047059-12.047059 36.141176 0 48.188235l72.282353 72.282353h-481.882353c-18.070588 6.023529-36.141176 24.094118-36.141176 42.164706s18.070588 36.141176 36.141176 36.141176h481.882353l-72.282353 72.282353z" fill="#89b3f2db" p-id="5293"></path><path d="M981.835294 313.223529c-24.094118-60.235294-60.235294-114.447059-108.423529-162.635294S771.011765 66.258824 710.776471 42.164706C650.541176 12.047059 578.258824 0 512 0 433.694118 0 355.388235 18.070588 283.105882 54.211765c-72.282353 36.141176-132.517647 84.329412-180.705882 150.588235-12.047059 12.047059-6.023529 36.141176 6.023529 48.188235 18.070588 12.047059 36.141176 6.023529 48.188236-6.023529 48.188235-54.211765 96.376471-96.376471 156.611764-126.494118s126.494118-48.188235 198.776471-48.188235c60.235294 0 114.447059 12.047059 168.658824 36.141176 54.211765 24.094118 102.4 54.211765 138.541176 96.376471s72.282353 90.352941 96.376471 138.541176c24.094118 54.211765 36.141176 114.447059 36.141176 168.658824s-12.047059 114.447059-36.141176 168.658824c-24.094118 54.211765-54.211765 102.4-96.376471 138.541176-42.164706 42.164706-90.352941 72.282353-138.541176 96.376471-54.211765 24.094118-114.447059 36.141176-168.658824 36.141176-72.282353 0-138.541176-18.070588-198.776471-48.188235s-114.447059-72.282353-150.588235-126.494118c-12.047059-18.070588-36.141176-18.070588-48.188235-6.023529s-18.070588 36.141176-6.02353 48.188235c48.188235 60.235294 108.423529 114.447059 174.682353 144.564706 72.282353 42.164706 150.588235 60.235294 228.894118 60.235294 66.258824 0 138.541176-12.047059 198.776471-42.164706 60.235294-24.094118 114.447059-60.235294 162.635294-108.423529s84.329412-102.4 108.423529-162.635294c24.094118-60.235294 42.164706-132.517647 42.164706-198.776471s-12.047059-138.541176-42.164706-198.776471z" fill="#89b3f2db" p-id="5294"></path></svg>
            退出
          </div>
        </el-button>
      </div>

      <div v-else>
        <router-link to="/index" type="primary" round size="small" class="el-button navbar-button el-button--primary el-button--small is-round">
          <div class="navbar-div">
            <svg class="icon navbar-svg" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="4734" width="22" height="22"><path d="M779.6224 923.2896H250.4704c-81.1008 0-147.0464-65.9968-147.0464-147.0464V444.5696c0-49.1008 21.0432-95.9488 57.7536-128.5632l178.5856-158.5152a269.24032 269.24032 0 0 1 362.1376 3.2768l169.2672 155.8016a172.288 172.288 0 0 1 55.5008 126.464v333.2096c0.0512 81.1008-65.9456 147.0464-147.0464 147.0464zM519.0656 150.6304c-49.3568 0-98.7648 17.5616-138.496 52.7872L201.984 361.9328a110.46912 110.46912 0 0 0-37.12 82.5856v331.6736c0 47.2064 38.4 85.6064 85.6064 85.6064h529.152c47.2064 0 85.6064-38.4 85.6064-85.6064V443.0336c0-30.7712-13.0048-60.416-35.6352-81.2544l-169.2672-155.8016c-40.0384-36.864-90.624-55.3472-141.2608-55.3472z" fill="#89b3f2db" p-id="4735"></path><path d="M508.16 735.1296c-82.5856 0-149.76-67.1744-149.76-149.76 0-82.5856 67.1744-149.76 149.76-149.76s149.76 67.1744 149.76 149.76c0 82.5856-67.1744 149.76-149.76 149.76z m0-238.08c-48.6912 0-88.32 39.6288-88.32 88.32s39.6288 88.32 88.32 88.32 88.32-39.6288 88.32-88.32-39.6288-88.32-88.32-88.32z" fill="#89b3f2db" p-id="4736"></path></svg>
            返回首页
          </div>
        </router-link>
      </div>

      <screenfull id="screenfull" class="right-menu-item hover-effect" />

      <!-- <el-dropdown class="avatar-container right-menu-item hover-effect" trigger="click">
        <div class="avatar-wrapper">
          <img :src="avatar" class="user-avatar">
          <i class="el-icon-caret-bottom" />
        </div>
        <el-dropdown-menu slot="dropdown">
          <router-link to="/user/profile">
            <el-dropdown-item>个人中心</el-dropdown-item>
          </router-link>
          <el-dropdown-item divided @click.native="logout">
            <span>退出登录</span>
          </el-dropdown-item>
        </el-dropdown-menu>
      </el-dropdown> -->
    </div>
  </div>
</template>

<script>
import { mapGetters } from 'vuex'
import Breadcrumb from '@/components/Breadcrumb'
import TopNav from '@/components/TopNav'
import Hamburger from '@/components/Hamburger'
import Screenfull from '@/components/Screenfull'
import SizeSelect from '@/components/SizeSelect'
import RuoYiGit from '@/components/RuoYi/Git'
import RuoYiDoc from '@/components/RuoYi/Doc'
import { currentConfig } from "@/api/basic/config"

export default {
  components: {
    Breadcrumb,
    TopNav,
    Hamburger,
    Screenfull,
    SizeSelect,
    RuoYiGit,
    RuoYiDoc
  },
  computed: {
    ...mapGetters([
      'sidebar',
      'name',
      'avatar',
      'device'
    ]),
    setting: {
      get() {
        return this.$store.state.settings.showSettings
      },
      set(val) {
        this.$store.dispatch('settings/changeSetting', {
          key: 'showSettings',
          value: val
        })
      }
    },
    topNav: {
      get() {
        return this.$store.state.settings.topNav
      }
    }
  },
  data () {
    return {
      loading: false,
      configObj: {},
      nowTime: ''
    }
  },
  created() {
    this.getConfig()
    this.runNowTime()
  },
  methods: {
    getConfig() {
      this.loading = true
      currentConfig().then(response => {
        this.loading = false
        response.data.content = JSON.parse(response.data.content)
        this.configObj = response.data;
      });
    },
    runNowTime () {
      var date = new Date();
      var year = date.getFullYear();
      var month = date.getMonth() + 1;
      var day = date.getDate();
      var hour = date.getHours();
      var minute = date.getMinutes();
      var second = date.getSeconds();
      if (year < 10) {
        year = '0' + year
      }
      if (month < 10) {
        month = '0' + month
      }
      if (day < 10) {
        day = '0' + day
      }
      if (hour < 10) {
        hour = '0' + hour
      }
      if (minute < 10) {
        minute = '0' + minute
      }
      if (second < 10) {
        second = '0' + second
      }

      this.nowTime = year + "-" + month + "-" + day + " " + hour + ":" + minute + ":" + second

      setTimeout(() => {
        this.runNowTime()
      }, 1000)
    },
    toggleSideBar() {
      this.$store.dispatch('app/toggleSideBar')
    },
    async logout() {
      // this.$confirm('确定注销并退出系统吗？', '提示', {
      //   confirmButtonText: '确定',
      //   cancelButtonText: '取消',
      //   type: 'warning'
      // }).then(() => {
      //   this.$store.dispatch('LogOut').then(() => {
      //     location.href = '/index';
      //   })
      // }).catch(() => {});

      this.$confirm('确定注销并退出系统吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.$store.dispatch('LogOut').then(() => {
          this.$router.push('/login')
        })
      }).catch(() => {});
    }
  }
}
</script>

<style lang="scss" scoped>
.navbar {
  height: 90px;
  padding: 30px 10px 0 10px;
  overflow: hidden;
  position: relative;
  // box-shadow: 0 1px 4px rgba(0,21,41,.08);

  .navbar-title {
    padding-left: 50px;
    padding-top: 5px;
    font-size: 26px;
    color: #fff;
    font-weight: 500;
    float: left;
    position: relative;

    .small {
      font-size: 12px;
      margin-left: 8px;
    }

    .navbar-line {
      width: 60vw;
      height: 5px;
      position: absolute;
      top: 42px;
      left: -10px;
      background: linear-gradient(to right, #89b3f2db 0%, #ffffff00 100%);
    }

    .navbar-box1 {
      position: absolute;
      width: 35px;
      height: 25px;
      top: -10px;
      left: 10px;
      background: #89b3f247;
      z-index: -1;
    }

    .navbar-box2 {
      position: absolute;
      width: 500px;
      height: 42px;
      top: 0px;
      left: 30px;
      background: linear-gradient(to right, #89b3f2db 0%, #ffffff00 100%);
      z-index: -2;
    }

    .navbar-box3 {
      position: absolute;
      width: 100px;
      height: 8px;
      top: 47px;
      left: -30px;
      background: linear-gradient(to left, #89b3f2db 0%, #ffffff00 100%);
      z-index: -2;
    }
  }

  .hamburger-container {
    line-height: 46px;
    height: 100%;
    float: left;
    cursor: pointer;
    transition: background .3s;
    -webkit-tap-highlight-color:transparent;

    &:hover {
      background: rgba(0, 0, 0, .025)
    }
  }

  .breadcrumb-container {
    float: left;
  }

  .topmenu-container {
    position: absolute;
    left: 50px;
  }

  .errLog-container {
    display: inline-block;
    vertical-align: top;
  }

  .right-menu {
    float: right;
    display: flex;
    height: 100%;
    line-height: 50px;

    &:focus {
      outline: none;
    }

    .right-menu-item {
      display: inline-block;
      padding: 0 8px;
      height: 100%;
      font-size: 18px;
      color: #5a5e66;
      vertical-align: text-bottom;

      &.hover-effect {
        cursor: pointer;
        transition: background .3s;

        &:hover {
          background: rgba(0, 0, 0, .025)
        }
      }
    }

    .avatar-container {
      margin-right: 30px;

      .avatar-wrapper {
        margin-top: 5px;
        position: relative;

        .user-avatar {
          cursor: pointer;
          width: 40px;
          height: 40px;
          border-radius: 10px;
        }

        .el-icon-caret-bottom {
          cursor: pointer;
          position: absolute;
          right: -20px;
          top: 25px;
          font-size: 12px;
        }
      }
    }
  }
}

.navbar-time-box {
  color: #fff;
  text-align: center;
  font-size: 13px;
  margin-right: 20px;
  line-height: 20px;
  width: 200px;
}

.navbar-button {
  border-color: #89b3f2db !important;
  color: #89b3f2db !important;
  background-color: #ffffff00 !important;
  margin-right: 10px;
}
.navbar-button:hover {
  border-color: #89b3f2db !important;
  color: #89b3f2db !important;
  background-color: #ffffff00 !important;
}
.navbar-div {
  display: flex;
  vertical-align: middle;
  justify-content: center;
  align-items: center;
  align-content: center;
  font-size: 16px;
  font-weight: 350;
}
.navbar-svg {
  cursor: pointer;
  fill: #5a5e66;;
  width: 22px;
  height: 22px;
  margin-right: 8px;
}

</style>
