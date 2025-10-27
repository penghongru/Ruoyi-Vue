<template>

  <!-- 添加或修改员工配置对话框 -->
  <el-dialog :title="title" :visible.sync="open" width="600px" append-to-body>
    <el-form ref="form" :model="form" :rules="rules" label-width="80px">
      <el-row>
        <el-col :span="24">
          <el-form-item label="用户昵称" prop="nickName">
            <el-input v-model="form.nickName" placeholder="请输入用户昵称" maxlength="30"/>
          </el-form-item>
        </el-col>
        <!-- 隐藏归属部门字段 -->
      </el-row>
      <el-row>
        <el-col :span="12">
          <el-form-item label="手机号码" prop="phonenumber">
            <el-input v-model="form.phonenumber" placeholder="请输入手机号码" maxlength="11"/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="邮箱" prop="email">
            <el-input v-model="form.email" placeholder="请输入邮箱" maxlength="50"/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row>
        <el-col :span="12">
          <el-form-item v-if="form.userId == undefined" label="登录帐号" prop="userName">
            <el-input v-model="form.userName" placeholder="请输入登录帐号" maxlength="30"/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item v-if="form.userId == undefined" label="登录密码" prop="password">
            <el-input v-model="form.password" placeholder="请输入登录密码" type="password" maxlength="20"
                      show-password/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row>
        <el-col :span="12">
          <el-form-item label="用户性别">
            <el-select v-model="form.sex" placeholder="请选择性别">
              <el-option
                v-for="dict in dict.type.sys_user_sex"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              ></el-option>
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="状态">
            <el-radio-group v-model="form.status">
              <el-radio
                v-for="dict in dict.type.sys_normal_disable"
                :key="dict.value"
                :label="dict.value"
              >{{ dict.label }}
              </el-radio>
            </el-radio-group>
          </el-form-item>
        </el-col>
        <el-col :span="12">
           <el-form-item label="角色">
             <!-- 管理员用户：隐藏角色选择器，显示提示信息 -->
             <div v-if="isAdminUser" class="admin-role-tip">
               <i class="el-icon-info"></i>
               <span>该用户为管理员用户，角色不可修改</span>
             </div>
             <!-- 普通用户：显示角色选择器 -->
             <el-select
               v-else
               v-model="form.roleIds"
               multiple
               placeholder="请选择角色"
             >
               <el-option
                 v-for="item in roleOptions"
                 :key="item.roleId"
                 :label="item.roleName"
                 :value="item.roleId"
                 :disabled="item.status == 1"
               ></el-option>
             </el-select>
           </el-form-item>
         </el-col>
      </el-row>
      <el-row v-if="false">
        <el-col :span="12">
          <el-form-item label="岗位">
            <el-select v-model="form.postIds" multiple placeholder="请选择岗位">
              <el-option
                v-for="item in postOptions"
                :key="item.postId"
                :label="item.postName"
                :value="item.postId"
                :disabled="item.status == 1"
              ></el-option>
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
           <el-form-item label="角色">
             <!-- 管理员用户：隐藏角色选择器，显示提示信息 -->
             <div v-if="isAdminUser" class="admin-role-tip">
               <i class="el-icon-info"></i>
               <span>该用户为管理员用户，角色不可修改</span>
             </div>
             <!-- 普通用户：显示角色选择器 -->
             <el-select
               v-else
               v-model="form.roleIds"
               multiple
               placeholder="请选择角色"
             >
               <el-option
                 v-for="item in roleOptions"
                 :key="item.roleId"
                 :label="item.roleName"
                 :value="item.roleId"
                 :disabled="item.status == 1"
               ></el-option>
             </el-select>
           </el-form-item>
         </el-col>
      </el-row>
      <el-row>
        <el-col :span="24">
          <el-form-item label="大屏类型" prop="dashboardFlag">
            <el-select v-model="form.dashboardFlag" placeholder="请选择大屏类型" style="width: 100%">
              <el-option
                v-for="dict in dict.type.end_customer_dashboard_flag"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              ></el-option>
            </el-select>
            <div class="el-form-item-tip" v-if="adminDashboardInfo">
              <i class="el-icon-info"></i>
              <span>默认继承管理员（{{ adminDashboardInfo.adminUserName }}）的配置</span>
            </div>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row>
        <el-col :span="24">
          <el-form-item label="备注">
            <el-input v-model="form.remark" type="textarea" placeholder="请输入内容"></el-input>
          </el-form-item>
        </el-col>
      </el-row>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button type="primary" @click="submitForm">确 定</el-button>
      <el-button @click="cancel">取 消</el-button>
    </div>
  </el-dialog>
</template>
<script>

import {addUser, getUser, updateUser, getAdminDashboardFlag} from "@/api/system/user";

export default {
  dicts: ['sys_normal_disable', 'sys_user_sex', 'end_customer_dashboard_flag'],
  data() {
    return {
      open: false,
      title: "添加员工",
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        userName: [
          {required: true, message: "用户名称不能为空", trigger: "blur"},
          {min: 2, max: 20, message: '用户名称长度必须介于 2 和 20 之间', trigger: 'blur'}
        ],
        nickName: [
          {required: true, message: "用户昵称不能为空", trigger: "blur"}
        ],
        password: [
          {required: true, message: "用户密码不能为空", trigger: "blur"},
          {min: 5, max: 20, message: '用户密码长度必须介于 5 和 20 之间', trigger: 'blur'},
          {pattern: /^[^<>"'|\\]+$/, message: "不能包含非法字符：< > \" ' \\\ |", trigger: "blur"}
        ],
        email: [
          {
            type: "email",
            message: "请输入正确的邮箱地址",
            trigger: ["blur", "change"]
          }
        ],
        phonenumber: [
          {
            pattern: /^1[3|4|5|6|7|8|9][0-9]\d{8}$/,
            message: "请输入正确的手机号码",
            trigger: "blur"
          }
        ]
      },
      // 岗位选项
      postOptions: [],
      // 角色选项
      roleOptions: [],
      // 回调函数
      callback:() => {},
      // 默认密码
      initPassword: undefined,
      // 是否为管理员用户
      isAdminUser: false,
      // 当前部门的管理员用户ID
      adminUserId: null,
      // 管理员大屏配置信息
      adminDashboardInfo: null
    }
  },
  created() {
    this.getConfigKey("sys.user.initPassword").then(response => {
      this.initPassword = response.msg;
    });
  },
  methods: {
    cancel() {
      this.open = false;
    },
         /** 修改按钮操作 */
     handleUpdate(userId, callback, adminUserId = null) {
       this.callback = callback;
       this.adminUserId = adminUserId;
       this.reset();
       // 重新设置adminUserId，因为reset()会重置它
       this.adminUserId = adminUserId;
       getUser(userId).then(response => {
         this.form = response.data;
         this.postOptions = response.posts;
         this.roleOptions = response.roles;
         this.$set(this.form, "postIds", response.postIds);
         this.$set(this.form, "roleIds", response.roleIds);

         // 判断是否为管理员用户 - 使用严格比较，确保类型一致
         this.isAdminUser = this.adminUserId && String(this.form.userId) === String(this.adminUserId);

         this.open = true;
         this.title = "修改员工";
         this.form.password = "";
       });
     },
    /** 新增按钮操作 */
    handleAdd(formInit, callback) {
      this.callback = callback;
      this.reset();

      // 获取用户基础数据
      getUser().then(response => {
        this.postOptions = response.posts;
        this.roleOptions = response.roles;

        this.open = true;
        this.title = "添加员工";
        this.form.password = this.initPassword;

        // 获取租户管理员的大屏配置
        this.loadAdminDashboardFlag();

        // 初始化表单
        if (formInit) {
          formInit(this.form);
        }
      });
    },
    /** 加载租户管理员的大屏配置 */
    loadAdminDashboardFlag() {
      getAdminDashboardFlag().then(response => {
        if (response.code === 200) {
          this.adminDashboardInfo = {
            dashboardFlag: response.data.dashboardFlag,
            adminUserName: response.data.adminUserName
          };
          // 默认继承管理员的大屏配置
          if (!this.form.dashboardFlag && this.adminDashboardInfo.dashboardFlag) {
            this.form.dashboardFlag = this.adminDashboardInfo.dashboardFlag;
          }
        }
      }).catch(() => {
        // 如果获取失败，不影响表单的其他功能
        this.adminDashboardInfo = null;
      });
    },
         /** 提交按钮 */
     submitForm: function() {
       this.$refs["form"].validate(valid => {
         if (valid) {
           if (this.form.userId != undefined) {
             // 修改用户
             updateUser(this.form).then(response => {
               this.$modal.msgSuccess("修改成功");
               this.open = false;
               this.callback(response)
             });
           } else {
             // 新增用户
             addUser(this.form).then(response => {
               this.$modal.msgSuccess("新增成功");
               this.open = false;
               this.callback(response)
             });
           }
         }
       });
     },
         // 表单重置
     reset() {
       this.form = {
         userId: undefined,
         deptId: undefined,
         userName: undefined,
         nickName: undefined,
         password: undefined,
         phonenumber: undefined,
         email: undefined,
         sex: undefined,
         status: "0",
         remark: undefined,
         postIds: [],
         roleIds: [],
         dashboardFlag: undefined
       };
       this.resetForm("form");
       // 重置管理员用户状态
       this.isAdminUser = false;
       this.adminUserId = null;
       // 重置管理员大屏配置信息
       this.adminDashboardInfo = null;
     }
  }
}
</script>

<style scoped lang="scss">
.el-form-item-tip {
  margin-top: 8px;
  font-size: 12px;
  color: #909399;
  display: flex;
  align-items: center;

  i {
    margin-right: 4px;
    color: #409EFF;
  }
}

.admin-role-tip {
  display: flex;
  align-items: center;
  padding: 12px 16px;
  background: linear-gradient(135deg, #e3f2fd 0%, #f3e5f5 100%);
  border: 1px solid #e1bee7;
  border-radius: 8px;
  color: #7b1fa2;
  font-size: 14px;
  box-shadow: 0 2px 8px rgba(123, 31, 162, 0.1);
  transition: all 0.3s ease;

  &:hover {
    box-shadow: 0 4px 12px rgba(123, 31, 162, 0.15);
    transform: translateY(-1px);
  }

  i {
    margin-right: 8px;
    font-size: 16px;
    color: #9c27b0;
  }

  span {
    font-weight: 500;
    line-height: 1.4;
  }
}
</style>
