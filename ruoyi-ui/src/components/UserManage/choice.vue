<template>
  <div>
    <div clearable class="user-select w100">
      <div v-if="!model" class="pl5">请选择用户</div>
      <UserInfo v-else :user-id="model" placeholder="请选择用户" style="transform: scale(0.86)"></UserInfo>
      <el-button slot="append" icon="el-icon-search" @click="clickOpen" size="mini"></el-button>
    </div>

    <el-dialog title="选择用户" :visible.sync="open" width="70%" append-to-body>
      <el-form class="search-box" :model="queryParams" ref="queryForm" :inline="true">
        <el-form-item label="工号" prop="userName">
          <el-input
            v-model="queryParams.userName"
            placeholder="请输入工号"
            clearable
            size="small"
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item label="用户名" prop="nickName">
          <el-input
            v-model="queryParams.nickName"
            placeholder="请输入用户名"
            clearable
            size="small"
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item label="手机号码" prop="phonenumber">
          <el-input
            v-model="queryParams.phonenumber"
            placeholder="请输入手机号码"
            clearable
            size="small"
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
          <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-form>

      <el-table
          v-loading="loading"
          :data="dataList"
        >
          <el-table-column
            label="用户编号"
            align="center"
            key="userId"
            prop="userId"
            width="100"
          />
          <el-table-column
            label="工号"
            align="center"
            key="userName"
            prop="userName"
            :show-overflow-tooltip="true"
          />
          <el-table-column
            label="用户名"
            align="center"
            key="nickName"
            prop="nickName"
            :show-overflow-tooltip="true"
          />
          <el-table-column
            label="部门"
            align="center"
            key="deptName"
            prop="dept.deptName"
            :show-overflow-tooltip="true"
          />
          <el-table-column
            label="手机号码"
            align="center"
            key="phonenumber"
            prop="phonenumber"
            width="120"
          />
          <el-table-column
            label="创建时间"
            align="center"
            prop="createTime"
            width="160"
          >
            <template slot-scope="scope">
              <span>{{ parseTime(scope.row.createTime) }}</span>
            </template>
          </el-table-column>
          <el-table-column
            label="操作"
            align="center"
            width="160"
            class-name="small-padding fixed-width"
          >
            <template slot-scope="scope">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-user-solid"
                @click="setValue(scope.row)"
                >选择用户</el-button
              >
            </template>
          </el-table-column>
        </el-table>

        <pagination
          v-show="total > 0"
          :total="total"
          :page.sync="queryParams.pageNum"
          :limit.sync="queryParams.pageSize"
          @pagination="getList"
        />
    </el-dialog>
  </div>
</template>

<script>
import { listUser } from '@/api/system/user'
import UserInfo from './info.vue'

export default {
  components: {
    UserInfo
  },
  props: {
    value: {
      type: [Number, String, Array]
    },
    obj: {
      type: Object,
      required: false
    },
    userNameKey: {
      type: String,
      default: ''
    },
    phoneKey: {
      type: String,
      default: ''
    }
  },
	data() {
		return {
      loading: false,
      model: null,
      open: false,
			dataList: [],
      total: 0,
      queryParams: {
        pageNum: 1,
        pageSize: 10
      }
		}
	},
	watch: {
    'model': function () {
      if (this.model) {
        this.setValue({userId: this.model, init: true})
      }
    },
    'value': function () {
      this.model = this.value
      console.log(this.model)
    }
	},
	methods: {
    clickOpen () {
      this.open = true
      this.getList()
    },
    setValue (value) {
      this.model = value.userId
      this.$emit('input', value.userId)
      this.open = false
      if (this.obj) {
        if (this.userNameKey && !value.init) {
          this.obj[this.userNameKey] = value.nickName
        }
        if (this.phoneKey && !value.init) {
          this.obj[this.phoneKey] = value.phonenumber
        }
      }
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    getList() {
      this.loading = true
      listUser(this.queryParams).then((response) => {
        this.dataList = response.rows
        this.total = response.total - 1
        this.loading = false
      })
    },
	},
  created() {
    this.model = this.value
    this.getList()
	}
}
</script>
