<script>
import {listUser} from "@/api/system/user";

export default {
  props: {
    value: {
      type: Number
    }
  },
  created() {
    this.getUserList({})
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
      this.selectedUserId = data.userName;
      console.log(data)
      this.$emit('change', data)
      this.$emit('input',data.userId)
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
  <el-select v-model="selectedUserId" placeholder="请选择负责人" @change="onSelectChange" clearable filterable
             :filter-method="dataFilter" @clear="clear">
    <el-option v-for="user in userList" :key="user.userId" :label="user.userName" :value="user"/>
  </el-select>
</template>

<style scoped lang="scss">

</style>
