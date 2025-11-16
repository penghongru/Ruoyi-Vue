<template>

  <!-- 添加或修改用户配置对话框 -->
  <el-dialog :title="title" :visible.sync="open" width="600px" append-to-body>
    <el-form ref="form" :model="form" :rules="rules" label-width="80px">
      <div v-if="isMini">
        <el-row>
          <el-col :span="24">
            <el-form-item label="用户名称" prop="userName">
              <el-input v-model="form.userName" placeholder="请输入用户名称" maxlength="30"/>
            </el-form-item>
          </el-col>
          <el-col :span="24" v-if="form.userId == undefined" prop="password">
            <el-form-item label="用户密码">
              <el-input v-model="form.password" placeholder="请输入用户密码" type="password" maxlength="20"
                        show-password/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="用户昵称" prop="nickName">
              <el-input v-model="form.nickName" placeholder="请输入用户昵称" maxlength="30"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="手机号码" prop="phonenumber">
              <el-input v-model="form.phonenumber" placeholder="请输入手机号码" maxlength="11"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="角色">
              <el-select v-model="form.roleIds" multiple placeholder="请选择角色">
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
      </div>
      <div v-else>
        <el-row>
          <el-col :span="12">
            <el-form-item label="用户昵称" prop="nickName">
              <el-input v-model="form.nickName" placeholder="请输入用户昵称" maxlength="30"/>
            </el-form-item>
          </el-col>
          <el-col :span="12" v-if="!isMini">
            <el-form-item label="归属部门" prop="deptId">
              <treeselect
                v-if="!deptDisabled"
                ref="deptTreeSelect"
                v-model="form.deptId"
                :options="deptOptions"
                :normalizer="normalizer"
                :show-count="true"
                placeholder="请选择归属部门"/>
              <el-input
                v-else
                v-model="form.deptName"
                placeholder="归属部门"
                :disabled="true"
                style="background-color: #f5f7fa;"
              >
                <template slot="prepend">
                  <i class="el-icon-office-building"></i>
                </template>
              </el-input>
              <div v-if="deptLoadFailed && !deptDisabled" style="color: #f56c6c; font-size: 12px;">部门加载异常，请重试</div>
            </el-form-item>
          </el-col>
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
            <el-form-item v-if="form.userId == undefined" label="用户名称" prop="userName">
              <el-input v-model="form.userName" placeholder="请输入用户名称" maxlength="30"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item v-if="form.userId == undefined" label="用户密码" prop="password">
              <el-input v-model="form.password" placeholder="请输入用户密码" type="password" maxlength="20"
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
            <el-form-item label="首页标识" prop="dashboardFlag">
              <el-select v-model="form.dashboardFlag" placeholder="请选择首页标识">
                <el-option label="BI大屏" value="1"></el-option>
                <el-option label="BI干燥机大屏" value="2"></el-option>
                <el-option label="贝腾大屏" value="3"></el-option>
                <el-option label="渠道商大屏" value="4"></el-option>
                <el-option label="组态大屏" value="5"></el-option>
                <el-option label="最新BI大屏" value="6"></el-option>
                <el-option label="简易大屏" value="0"></el-option>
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
              <el-select v-model="form.roleIds" multiple placeholder="请选择角色">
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
              <el-select v-model="form.roleIds" multiple placeholder="请选择角色">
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
            <el-form-item label="备注">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入内容"></el-input>
            </el-form-item>
          </el-col>
        </el-row>
      </div>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button type="primary" @click="submitForm">确 定</el-button>
      <el-button @click="cancel">取 消</el-button>
    </div>
  </el-dialog>
</template>
<script>

import Treeselect from "@riophae/vue-treeselect";
import {addUser, deptTreeSelect, getUser, updateUser} from "@/api/system/user";

export default {
  components: {Treeselect},
  dicts: ['sys_normal_disable', 'sys_user_sex'],
  props: {
    isMini: {
      type: Boolean,
      default: false
    },
    deptId: {
      type: [Number, String]
    }
  },
  data() {
    return {
      open: false,
      title: "添加用户",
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
      // 部门树选项
      deptOptions: undefined,
      // 岗位选项
      postOptions: [],
      // 角色选项
      roleOptions: [],
      // 回调函数
      callback:() => {},
      deptLoadFailed: false,
      // 部门是否禁用编辑
      deptDisabled: false
    }
  },
  created() {
    this.getDeptTree();
    this.getConfigKey("sys.user.initPassword").then(response => {
      this.initPassword = response.msg;
    });
  },
  watch: {
    // 根据名称筛选部门树
    deptName(val) {
      this.$refs.tree.filter(val);
    }
  },
  methods: {
    cancel() {
      this.open = false;
    },
    /** 修改按钮操作 */
    handleUpdate(userId,callback) {
      this.callback = callback;
      this.reset();
      getUser(userId).then(response => {
        this.form = response.data;
        this.postOptions = response.posts;
        this.roleOptions = response.roles;
        this.$set(this.form, "postIds", response.postIds);
        this.$set(this.form, "roleIds", response.roleIds);
        this.open = true;
        this.title = "修改用户";
        this.form.password = "";
      });
    },
    /** 新增按钮操作 */
    handleAdd(formInit, callback, options = {}) {
      this.callback = callback;
      this.reset();
      if (this.deptId) {
        this.form.deptId = this.deptId;
      }
      this.deptLoadFailed = false;
      // 设置部门是否禁用编辑
      this.deptDisabled = options.deptDisabled || false;

      // 先获取部门树数据
      const loadDeptTree = new Promise((resolve) => {
        deptTreeSelect().then(response => {
          this.deptOptions = response.data;
          resolve(true);
        }).catch(() => {
          this.deptLoadFailed = true;
          resolve(false);
        });
      });

      // 获取用户基础数据
      const loadUserData = new Promise((resolve) => {
        getUser().then(response => {
          this.postOptions = response.posts;
          this.roleOptions = response.roles;
          resolve(true);
        }).catch(() => {
          resolve(false);
        });
      });

      // 同时加载部门树和用户数据
      Promise.all([loadDeptTree, loadUserData]).then(([deptLoaded]) => {
        this.open = true;
        this.title = "添加用户";
        this.form.password = this.initPassword;

        // 初始化表单
        if (formInit) {
          formInit(this.form);
        }
        
        // 初始化表单
        if (formInit) {
          formInit(this.form);

          // 确保部门数据已加载且有效
          if (deptLoaded && this.form.deptId) {
            // 验证部门ID是否存在于部门树中
            const deptValid = this.validateDeptId(this.form.deptId);
            if (!deptValid && this.form.deptName) {
              // 如果部门ID无效但有部门名称，可以尝试手动查找对应部门
              this.findDeptByName(this.form.deptName);
            }

            // 延迟更新组件，确保值正确设置
            this.$nextTick(() => {
              if (this.$refs.deptTreeSelect) {
                this.$refs.deptTreeSelect.$forceUpdate();
              }
            });
          }
        }
      });
    },

    // 验证部门ID是否有效
    validateDeptId(deptId) {
      const validateDept = (tree) => {
        for (let i = 0; i < tree.length; i++) {
          if (tree[i].id === deptId) {
            return true;
          }
          if (tree[i].children && tree[i].children.length > 0) {
            if (validateDept(tree[i].children)) {
              return true;
            }
          }
        }
        return false;
      };

      return validateDept(this.deptOptions || []);
    },

    // 根据部门名称查找部门
    findDeptByName(deptName) {
      const findByName = (tree) => {
        for (let i = 0; i < tree.length; i++) {
          if (tree[i].label === deptName) {
            this.form.deptId = tree[i].id;
            return true;
          }
          if (tree[i].children && tree[i].children.length > 0) {
            if (findByName(tree[i].children)) {
              return true;
            }
          }
        }
        return false;
      };

      return findByName(this.deptOptions || []);
    },
    
    // 根据部门ID查找部门名称
    findDeptNameById(deptId) {
      const findById = (tree) => {
        for (let i = 0; i < tree.length; i++) {
          if (tree[i].id === deptId) {
            this.form.deptName = tree[i].label;
            return true;
          }
          if (tree[i].children && tree[i].children.length > 0) {
            if (findById(tree[i].children)) {
              return true;
            }
          }
        }
        return false;
      };

      return findById(this.deptOptions || []);
    },
    /** 提交按钮 */
    submitForm: function() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.userId != undefined) {
            updateUser(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.callback(response)
            });
          } else {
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
        roleIds: []
      };
      this.deptDisabled = false;
      this.resetForm("form");
    },
    /** 查询部门下拉树结构 */
    getDeptTree() {
      deptTreeSelect().then(response => {
        this.deptOptions = response.data;
      }).catch(() => {
        this.deptLoadFailed = true;
      });
    },
    normalizer(node) {
      if (node.level === 0) {
        return {
          id: node.id,
          label: node.label,
          children: node.children
        };
      }
      return {
        id: node.id,
        label: node.label
      };
    }
  }
}
</script>


<style scoped lang="scss">

</style>
