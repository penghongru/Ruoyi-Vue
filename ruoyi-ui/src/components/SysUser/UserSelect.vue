<script>
import {listUser} from "@/api/system/user";
import {listSupplier} from "@/api/purchase/supplier";

export default {
  props: {
    value: {
      type: Number
    },
    disable: {
      type: Boolean,
      default: false,
    }
  },
  watch:{
    value(data) {
      if (data === null) {
        this.selectedUserId = null;
        return;
      }
      listUser({}).then(res => {
        this.userList = res.rows;
        this.userList.forEach(user => {
          if (user.userId === this.value) {
            this.selectedUserId = user.userName;
          }
        })
      });
    }
  },
  created() {
    listUser({}).then(res => {
      this.userList = res.rows;
        this.userList.forEach(user => {
          if (user.userId === this.value) {
            this.selectedUserId = user.userName;
          }
        })
    })
  },
  data() {
    return {
      selectedUserId: '',
      queryParams: {
        belong: '',
      },
      userList: [],
    }
  },
  methods: {
    getUserList(query) {
      listUser(query).then(res => {
        this.userList = res.rows;
      })
    },
    onSelectChange(data) {
      this.selectedUserId = data;
      var userInfo = {};
      this.userList.forEach(user => {
        if (user.userName === this.selectedUserId) {
          userInfo = user;
        }
      })
      console.log(userInfo)
      this.$emit('change', userInfo)
      this.$emit('input',userInfo.userId)
    },
    dataFilter(val) {
      this.selectedUserId = val;
      this.getUserList({
        userName: val
      });
    },
    clear(){
      this.dataFilter('')
    }
  }
}
</script>

<template>
  <el-select v-model="selectedUserId" placeholder="请选择负责人" @change="onSelectChange" clearable filterable :disabled="disable"
             :filter-method="dataFilter" @clear="clear">
    <el-option v-for="user in userList" :key="user.userId" :label="user.userName" :value="user.userName"/>
  </el-select>
</template>

<style scoped lang="scss">

</style>
