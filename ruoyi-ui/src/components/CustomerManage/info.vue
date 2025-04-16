<template>
  <span>
    <span v-if="userInfo.userId" class="df-c f14">
      <el-avatar v-show="show === 'all' || show === 'avatar'" v-if="userInfo.avatar" :src="userInfo.avatar" class="m-r-xs" :size="avatarSize"/>
      <el-avatar v-show="show === 'all' || show === 'avatar'" v-if="!userInfo.avatar" :src="userInfo.avatar" class="m-r-xs" :size="avatarSize" :style="userInfo.id >= 0 ? 'background-color: #87d068;' : 'background-color: red;'">
        <!-- {{ userInfo.nickName[0].toUpperCase() }} -->
      </el-avatar>
      <span v-show="show === 'all' || show === 'nickname'">
        {{ userInfo.nickName }}
        <sup v-show="userInfo.status === 0" style="background: #f00; color: #fff; padding: 3px; zoom: 0.9; border-radius: 4px;">u</sup>
      </span>
    </span>
    <span v-if="!userInfo.userId">
      <span v-show="show === 'all' || show === 'avatar'" :class="'m-r-xs ivu-avatar ivu-avatar-circle ivu-avatar-' + avatarSize">
        <i class="el-icon-loading"></i>
      </span>
      <span v-show="show === 'all' || show === 'nickname'">
       ...
     </span>
    </span>
  </span>
</template>

<script>
import { getCustomer } from '@/api/sales/customer'

export default {
  name: 'CustomerInfo',
  components: {
  },
  props: {
    userId: {
      type: Number,
      default: 0
    },
    show: {
      type: String,
      default: 'all'
    },
    avatarSize: {
      type: String,
      default: 'small'
    }
  },
  data () {
    return {
      userInfo: {}
    }
  },
  computed: {
  },
  watch: {
    'userId': function () {
      this.getCustomer()
    }
  },
  methods: {
    getCustomer () {
      if (this.userId === null) {
        this.$set(this, 'userInfo', {
          userId: -9,
          nickName: '未选择'
        })
      } else if (!window.userInfoList['user-' + this.userId]) {
        window.userInfoList['user-' + this.userId] = 'loading'
        getCustomer(this.userId).then((response) => {
          console.log(response)
          if (response.code === 200) {
            window.userInfoList['user-' + this.userId] = response.data
          } else {
            window.userInfoList['user-' + this.userId] = {
              userId: this.userId,
              nickName: '-'
            }
          }
          this.$set(this, 'userInfo', window.userInfoList['user-' + this.userId])
        })
      } else if (window.userInfoList['user-' + this.userId] === 'loading') {
        setTimeout(() => {
          this.getCustomer()
        }, Math.random() * 1000)
      } else {
        this.$set(this, 'userInfo', window.userInfoList['user-' + this.userId])
      }
    }
  },
  mounted () {
    if (!window.userInfoList) {
      window.userInfoList = {}
    }
    window.userInfoList['user-0'] = {
      userId: '0',
      nickName: '系统账号'
    }
    setTimeout(() => {
      this.getCustomer()
    }, Math.random() * 1000)
  }
}
</script>
