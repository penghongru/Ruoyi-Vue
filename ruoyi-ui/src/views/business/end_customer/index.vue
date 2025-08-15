<template>
  <div class="app-container">
    <el-form class="search-box" :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="终端客户编码" prop="code">
        <el-input
            v-model="queryParams.code"
            placeholder="请输入终端客户编码"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <!-- <el-form-item label="终端客户名称" prop="name">
        <el-input
            v-model="queryParams.name"
            placeholder="请输入终端客户名称"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="部门编号" prop="deptId">
        <el-input
            v-model="queryParams.deptId"
            placeholder="请输入部门编号"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="部门名称" prop="deptName">
        <el-input
            v-model="queryParams.deptName"
            placeholder="请输入部门名称"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="用户编号" prop="userId">
        <el-input
            v-model="queryParams.userId"
            placeholder="请输入用户编号"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item> -->
      <el-form-item label="用户名称" prop="userName">
        <el-input
            v-model="queryParams.userName"
            placeholder="请输入用户名称"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="负责人编号" prop="chargerId">
        <el-input
            v-model="queryParams.chargerId"
            placeholder="请输入负责人编号"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="负责人名称" prop="chargerName">
        <el-input
            v-model="queryParams.chargerName"
            placeholder="请输入负责人名称"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="联系电话" prop="phone">
        <el-input
            v-model="queryParams.phone"
            placeholder="请输入联系电话"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <!-- <el-form-item label="代理商编号" prop="agentId">
        <el-input
            v-model="queryParams.agentId"
            placeholder="请输入代理商编号"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="代理商名称" prop="agentName">
        <el-input
            v-model="queryParams.agentName"
            placeholder="请输入代理商名称"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="销售人员编号" prop="salesId">
        <el-input
            v-model="queryParams.salesId"
            placeholder="请输入销售人员编号"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="销售人员名称" prop="salesName">
        <el-input
            v-model="queryParams.salesName"
            placeholder="请输入销售人员名称"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item> -->
      <el-form-item label="行业" prop="industry">
        <el-select v-model="queryParams.industry" placeholder="请选择行业" clearable>
          <el-option
              v-for="dict in dict.type.beta_custoemr_industry"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="级别" prop="level">
        <el-select v-model="queryParams.level" placeholder="请选择级别" clearable>
          <el-option
              v-for="dict in dict.type.beta_end_customer_leve"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <!-- <el-form-item label="客户标识" prop="flag">
        <el-input
            v-model="queryParams.flag"
            placeholder="请输入客户标识"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item> -->
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
            type="primary"
            plain
            icon="el-icon-plus"
            size="mini"
            @click="handleAdd"
            v-hasPermi="['business:end_customer:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="success"
            plain
            icon="el-icon-edit"
            size="mini"
            :disabled="single"
            @click="handleUpdate"
            v-hasPermi="['business:end_customer:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="danger"
            plain
            icon="el-icon-delete"
            size="mini"
            :disabled="multiple"
            @click="handleDelete"
            v-hasPermi="['business:end_customer:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['business:end_customer:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="end_customerList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="编号" align="center" prop="id" />
      <el-table-column label="终端客户编码" align="center" prop="code" />
      <el-table-column label="终端客户名称" align="center" prop="name" />
      <el-table-column label="用户名称" align="center" prop="userName" />
      <el-table-column label="负责人名称" align="center" prop="chargerName" />
      <el-table-column label="联系电话" align="center" prop="phone" />
      <el-table-column label="空压机数量" align="center" prop="airCompressCount" />
      <el-table-column label="干燥机数量" align="center" prop="dryCompressCount" />
      <el-table-column label="其他件数量" align="center" prop="extCount" />
      <el-table-column label="代理商名称" align="center" prop="agentName" />
      <el-table-column label="销售人员编号" align="center" prop="salesId" />
      <el-table-column label="销售人员名称" align="center" prop="salesName" />
      <el-table-column label="行业" align="center" prop="industry">
        <template slot-scope="scope">
              <dict-tag :options="dict.type.beta_custoemr_industry" :value="scope.row.industry"/>
        </template>
      </el-table-column>
      <el-table-column label="联系地址" align="center" prop="address" />
      <el-table-column label="描述" align="center" prop="description" />
      <el-table-column label="级别" align="center" prop="level">
        <template slot-scope="scope">
              <dict-tag :options="dict.type.beta_end_customer_leve" :value="scope.row.level"/>
        </template>
      </el-table-column>
      <el-table-column label="客户标识" align="center" prop="flag" />
      <el-table-column label="组态图片" align="center" prop="materialImg" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.materialImg" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="组态链接" align="center" prop="materialLink" />
      <el-table-column label="坐标" align="center" prop="coordinate" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <div>
            <el-button
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="handleEmployee(scope.row)"
                v-hasPermi="['business:agent:edit']"
            >账户管理
            </el-button>
          </div>
          <div>
            <el-button
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="handleUpdate(scope.row)"
                v-hasPermi="['business:end_customer:edit']"
            >修改</el-button>
          </div>
          <div>
            <el-button
                size="mini"
                type="text"
                icon="el-icon-delete"
                @click="handleDelete(scope.row)"
                v-hasPermi="['business:end_customer:remove']"
            >删除</el-button>
          </div>
        </template>
      </el-table-column>
    </el-table>

    <el-row :gutter="20" v-if="multipleSelect">
      <el-col :span="1.5" :offset="22" style="margin-top: 20px">
        <el-button type="primary" @click="onMultipleSelectSure">确定</el-button>
      </el-col>
    </el-row>

    <pagination
        v-if="!multipleSelect"
        v-show="total>0"
        :total="total"
        :page.sync="queryParams.pageNum"
        :limit.sync="queryParams.pageSize"
        @pagination="getList"
    />

    <!-- 添加或修改终端客户对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="终端客户名称" prop="name">
              <el-input v-model="form.name" placeholder="请输入终端客户名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12" v-if="form.id !== null">
            <el-form-item label="系统用户" prop="userName">
              <el-tag v-if="form.userName !== null && form.userName !== undefined && form.userName !== ''">{{form.userName}}</el-tag>
              <el-button
                @click="createSysUser(form)"
                type="info"
                v-if="form.userName === null || form.userName === undefined || form.userName === ''">创建系统用户</el-button>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="负责人名称" prop="chargerName">
              <el-input v-model="form.chargerName" placeholder="请输入负责人名称">
                <el-button slot="append" icon="el-icon-search" @click="selectCharger(form)"></el-button>
              </el-input>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="联系电话" prop="phone">
              <el-input v-model="form.phone" placeholder="请输入联系电话" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="代理商名称" prop="agentName">
              <ChoiceAgentName v-model="form.agentName" placeholder="请输入代理商名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="销售人员" prop="salesId">
              <ChoiceSales v-model="form.salesId" :obj="form" obj-key="salesName" item-key="nickName" />
            </el-form-item>
          </el-col>
          <!-- <el-col :span="12">
            <el-form-item label="销售人员名称" prop="salesName">
              <el-input v-model="form.salesName" placeholder="请输入销售人员名称" />
            </el-form-item>
          </el-col> -->
          <el-col :span="12">
            <el-form-item label="行业" prop="industry">
              <el-select v-model="form.industry" placeholder="请选择行业">
                <el-option
                    v-for="dict in dict.type.beta_custoemr_industry"
                    :key="dict.value"
                    :label="dict.label"
                    :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="联系地址" prop="address">
              <el-input v-model="form.address" placeholder="请输入联系地址" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="描述" prop="description">
              <el-input v-model="form.description" type="textarea" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="级别" prop="level">
              <el-radio-group v-model="form.level">
                <el-radio
                    v-for="dict in dict.type.beta_end_customer_leve"
                    :key="dict.value"
                    :label="dict.value"
                >{{dict.label}}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="客户标识" prop="flag">
              <el-input v-model="form.flag" placeholder="请输入客户标识" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="组态图片" prop="materialImg">
              <image-upload v-model="form.materialImg"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="组态链接" prop="materialLink">
              <el-input v-model="form.materialLink" placeholder="请输入组态链接" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="坐标" prop="coordinate">
              <el-input v-model="form.coordinate" placeholder="请输入坐标" />
            </el-form-item>
          </el-col>
          <el-col :span="24" v-if="form.id !== null && (!form.deptId || !form.deptName)">
            <el-form-item>
              <el-alert
                title="提示：该终端客户尚未关联部门，需要补全关联部门后才能进行账户管理"
                type="warning"
                :closable="false"
                show-icon>
              </el-alert>
              <el-button
                type="primary"
                icon="el-icon-link"
                @click="completeRelatedDept(form)"
                style="margin-top: 10px;">
                补全关联部门
              </el-button>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <user-single-select ref="userSingleSelect"/>
    <user-form ref="userForm"/>
    <el-dialog title="员工管理" :visible.sync="employeeDialog.open" width="80vw" append-to-body>
      <!-- 没有部门时显示补全关联部门提示 -->
      <el-alert
        v-if="!form.deptId"
        title="该终端客户尚未关联部门，需要先补全关联部门才能进行员工管理"
        type="warning"
        :closable="false"
        show-icon
        style="margin-bottom: 15px;">
        <el-button
          type="primary"
          icon="el-icon-link"
          size="small"
          @click="completeRelatedDept(form)"
          style="margin-top: 10px;">
          补全关联部门
        </el-button>
      </el-alert>

      <el-row :gutter="10" class="mb8" v-if="form.deptId">
        <el-col :span="1.5">
          <el-button
            type="primary"
            plain
            icon="el-icon-plus"
            size="mini"
            @click="createEmployee(form)"
            v-hasPermi="['system:user:add']"
          >新增员工</el-button>
        </el-col>
      </el-row>
      <el-table v-if="form.deptId" v-loading="loading" :data="employeeDialog.userList">
        <el-table-column label="用户名称" align="center" key="userName" prop="userName"  :show-overflow-tooltip="true" />
        <el-table-column label="用户昵称" align="center" key="nickName" prop="nickName"  :show-overflow-tooltip="true" />
        <el-table-column label="手机号码" align="center" key="phonenumber" prop="phonenumber"  width="120" />
        <el-table-column label="状态" align="center" key="status" >
          <template slot-scope="scope">
            <el-switch
              v-model="scope.row.status"
              active-value="0"
              inactive-value="1"
              @change="handleStatusChange(scope.row)"
            ></el-switch>
          </template>
        </el-table-column>
        <el-table-column label="创建时间" align="center" prop="createTime"  width="160">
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
          <template slot-scope="scope" v-if="scope.row.userId !== 1">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleEmployeeUpdate(scope.row)"
              v-hasPermi="['system:user:edit']"
            >修改</el-button>
            <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleEmployeeDelete(scope.row)"
              v-hasPermi="['system:user:remove']"
            >删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-dialog>
  </div>
</template>

<script>
  import { listEnd_customer, getEnd_customer, delEnd_customer, addEnd_customer, updateEnd_customer } from "@/api/business/end_customer";
  import { ChoiceAgentName } from "@/components/AgentManage";
  import { ChoiceSales } from "@/components/SalesManage";
  import UserSingleSelect from "@/views/system/user/user-single-select.vue";
  import UserForm from "@/views/system/user/user-form.vue";
  import {changeUserStatus, delUser, listUser} from "@/api/system/user";
  import {getDept, addDept} from "@/api/system/dept";

  export default {
    name: "End_customer",
    components: {
      ChoiceAgentName,
      ChoiceSales,
      UserSingleSelect,
      UserForm,
    },
    props: {
      // 数量限制
      singleSelect: {
        type: Boolean,
        default: false,
      },
      multipleSelect: {
        type: Boolean,
        default: false,
      },
    },
    dicts: ['beta_custoemr_industry', 'beta_end_customer_leve'],
    data() {
      return {
        selection: [],
        // 遮罩层
        loading: true,
        // 选中数组
        ids: [],
        // 非单个禁用
        single: true,
        // 非多个禁用
        multiple: true,
        // 显示搜索条件
        showSearch: true,
        // 总条数
        total: 0,
        // 终端客户表格数据
        end_customerList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
          code: null,
          name: null,
          deptId: null,
          deptName: null,
          userId: null,
          userName: null,
          chargerId: null,
          chargerName: null,
          phone: null,
          agentId: null,
          agentName: null,
          salesId: null,
          salesName: null,
          industry: null,
          level: null,
          flag: null,
        },
        // 表单参数
        form: {},
        // 表单校验
        rules: {},
        employeeDialog: {
          userList: [],
          open:false,
        }
      };
    },
    created() {
      this.getList();
    },
    methods: {
      handleEmployeeDelete(row) {
        const userIds = row.userId || this.ids;
        this.$modal.confirm('是否确认删除用户编号为"' + userIds + '"的数据项？').then(function() {
          return delUser(userIds);
        }).then(() => {
          // 使用当前表单的部门ID刷新员工列表
          listUser({
            deptId: this.form.deptId
          }).then(res => {
            this.employeeDialog.userList = res.rows;
            this.total = res.total;
            this.employeeDialog.open = true;
          })
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});

      },
      handleEmployeeUpdate(row){
        this.$refs.userForm.handleUpdate(row.userId,res => {
          // 使用当前表单的部门ID刷新员工列表
          listUser({
            deptId: this.form.deptId
          }).then(res => {
            this.employeeDialog.userList = res.rows;
            this.total = res.total;
            this.employeeDialog.open = true;
          })
        })
      },
      createEmployee(form) {
        // 先保存终端客户信息，确保有deptId
        if (!form.id) {
          this.$modal.msgError("请先保存终端客户信息，再添加员工");
          return;
        }
        console.log(form)

        // 查询部门信息
        this.getDeptInfo(form.deptId).then(dept => {
          if (dept) {
            // 调用用户表单，设置部门不可修改
            this.$refs.userForm.handleAdd(defForm => {
              defForm.deptId = dept.deptId;
              defForm.deptName = dept.deptName;
            }, res => {
              console.log(res.data);
              // 刷新员工列表
              this.handleEmployee(form);
            }, {
              deptDisabled: true // 设置部门字段不可修改
            });
          } else {
            this.$modal.msgError("获取部门信息失败，请检查终端客户关联的部门是否存在");
          }
        });
      },
      createSysUser(form) {
        // 先保存终端客户信息，确保有deptId
        if (!form.id) {
          this.$modal.msgError("请先保存终端客户信息，再创建系统用户");
          return;
        }

        // 查询部门信息
        this.getDeptInfo(form.deptId).then(dept => {
          if (dept) {
            // 确保部门信息完整
            form.deptId = dept.deptId;
            form.deptName = dept.deptName;

            // 调用用户表单，设置部门不可修改
            this.$refs.userForm.handleAdd(defForm => {
              defForm.deptId = dept.deptId;
              defForm.deptName = dept.deptName;
            }, res => {
              form.userId = res.data.userId;
              form.userName = res.data.userName;
            }, {
              deptDisabled: true // 设置部门字段不可修改
            });
          } else {
            this.$modal.msgError("获取部门信息失败，请检查终端客户关联的部门是否存在");
          }
        });
      },
      selectCharger(from) {
        this.$refs.userSingleSelect.startSelectUser(res => {
          from.chargerId = res.userId;
          from.chargerName = res.nickName;
        })
      },
      // 用户状态修改
      handleStatusChange(row) {
        let text = row.status === "0" ? "启用" : "停用";
        this.$modal.confirm('确认要"' + text + '""' + row.userName + '"用户吗？').then(function() {
          return changeUserStatus(row.userId, row.status);
        }).then(() => {
          this.$modal.msgSuccess(text + "成功");
        }).catch(function() {
          row.status = row.status === "0" ? "1" : "0";
        });
      },
      handleEmployee(row) {
        // 先获取终端客户详细信息
        getEnd_customer(row.id).then(response => {
          this.form = response.data;

          // 确保有部门ID才查询员工列表
          if (this.form.deptId) {
            listUser({
              deptId: this.form.deptId
            }).then(res => {
              this.employeeDialog.userList = res.rows;
              this.total = res.total;
              this.employeeDialog.open = true;
            });
          } else {
            this.$modal.msgWarning("该终端客户尚未关联部门，请先创建部门");
            this.employeeDialog.userList = [];
            this.employeeDialog.open = true;
          }
        });
      },

      /** 查询终端客户列表 */
      getList() {
        this.loading = true;
        listEnd_customer(this.queryParams).then(response => {
          this.end_customerList = response.rows;
          this.total = response.total;
          this.loading = false;
        });
      },
      // 取消按钮
      cancel() {
        this.open = false;
        this.reset();
      },
      // 表单重置
      reset() {
        this.form = {
                        id: null,
                        code: null,
                        name: null,
                        deptId: null,
                        deptName: null,
                        userId: null,
                        userName: null,
                        chargerId: null,
                        chargerName: null,
                        phone: null,
                        airCompressCount: null,
                        dryCompressCount: null,
                        extCount: null,
                        agentId: null,
                        agentName: null,
                        salesId: null,
                        salesName: null,
                        industry: null,
                        address: null,
                        description: null,
                        level: null,
                        flag: null,
                        materialImg: null,
                        materialLink: null,
                        coordinate: null,
                        delFlag: null,
                        createBy: null,
                        createTime: null,
                        updateBy: null,
                        updateTime: null
        };
        this.resetForm("form");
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
      // 多选框选中数据
      handleSelectionChange(selection) {
        this.selection = selection;
        this.ids = selection.map(item => item.id)
        this.single = selection.length!==1
        this.multiple = !selection.length
      },
      onRowClick(row){
        if (!this.singleSelect) {
          return;
        }
        this.$emit('onSingleSelect',row)
      },
      onMultipleSelectSure() {
        if (!this.multipleSelect) {
          return;
        }
        this.$emit('onMultipleSelect', this.selection)
      },
      /** 新增按钮操作 */
      handleAdd() {
        this.reset();
        this.open = true;
        this.title = "添加终端客户";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getEnd_customer(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改终端客户";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              updateEnd_customer(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addEnd_customer(this.form).then(response => {
                this.$modal.msgSuccess("新增成功");
                this.open = false;
                this.getList();
              });
            }
          }
        });
      },
      /** 删除按钮操作 */
      handleDelete(row) {
        const ids = row.id || this.ids;
        this.$modal.confirm('是否确认删除终端客户编号为"' + ids + '"的数据项？').then(function() {
          return delEnd_customer(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
      /** 导出按钮操作 */
      handleExport() {
        this.download('business/end_customer/export', {
          ...this.queryParams
        }, `end_customer_${new Date().getTime()}.xlsx`)
      },

      // 获取部门详细信息
      getDeptInfo(deptId) {
        return new Promise((resolve, reject) => {
          if (!deptId) {
            this.$modal.msgError("部门ID不能为空");
            resolve(null);
            return;
          }

          // 使用部门API获取部门详情
          getDept(deptId).then(res => {
            if (res.code === 200 && res.data) {
              resolve(res.data);
            } else {
              this.$modal.msgError("获取部门信息失败: " + (res.msg || '未知错误'));
              resolve(null);
            }
          }).catch(err => {
            console.error("获取部门信息异常:", err);
            this.$modal.msgError("获取部门信息异常");
            resolve(null);
          });
        });
      },
      // 补全终端客户的关联部门
      completeRelatedDept(customerData) {
        if (!customerData.id) {
          this.$modal.msgError("终端客户ID不能为空");
          return;
        }

        if (!customerData.name) {
          this.$modal.msgError("终端客户名称不能为空");
          return;
        }

        // 直接根据终端客户信息创建关联部门
        const dept = {
          deptId: customerData.id, // 部门ID使用终端客户ID
          parentId: 100, // 部门层级在root下
          deptName: customerData.name, // 部门名称使用终端客户名称
          orderNum: 1, // 显示顺序
          leader: customerData.chargerName || '', // 负责人
          phone: customerData.phone || '', // 联系电话
          email: '', // 邮箱
          status: "0" // 状态：0正常 1停用
        };

        // 使用部门API创建部门
        addDept(dept).then(res => {
          if (res.code === 200) {
            // 更新当前表单的部门信息
            this.form.deptId = customerData.id;
            this.form.deptName = customerData.name;

            // 更新终端客户关联的部门信息
            const updateData = {
              id: customerData.id,
              deptId: customerData.id, // 部门ID使用终端客户ID
              deptName: customerData.name // 部门名称使用终端客户名称
            };

            updateEnd_customer(updateData).then(() => {
              this.$modal.msgSuccess("补全关联部门成功");
              // 刷新终端客户数据
              this.getList();
              // 如果员工管理弹窗是打开的，初始化员工列表为空
              if (this.employeeDialog.open) {
                this.employeeDialog.userList = [];
              }
            }).catch(err => {
              console.error("更新终端客户信息异常:", err);
              this.$modal.msgError("更新终端客户信息失败");
            });
          } else {
            this.$modal.msgError("补全关联部门失败: " + (res.msg || '未知错误'));
          }
        }).catch(err => {
          console.error("补全关联部门异常:", err);
          this.$modal.msgError("补全关联部门异常");
        });
      },

      // 在员工管理弹窗中为终端客户创建关联部门（部门ID与终端用户ID一致）
      createDeptForCustomerInDialog(customerData) {
        if (!customerData.id) {
          this.$modal.msgError("终端客户ID不能为空");
          return;
        }

        const dept = {
          deptId: customerData.id, // 关键：部门ID与终端用户ID一致
          parentId: 100, // 默认父部门ID
          deptName: customerData.name + '部门', // 部门名称
          orderNum: 1, // 显示顺序
          leader: customerData.chargerName || '', // 负责人
          phone: customerData.phone || '', // 联系电话
          email: '', // 邮箱
          status: "0" // 状态：0正常 1停用
        };

        // 使用部门API创建部门
        addDept(dept).then(res => {
          if (res.code === 200) {
            // 更新当前表单的部门信息
            this.form.deptId = customerData.id; // 使用终端用户ID作为部门ID
            this.form.deptName = dept.deptName;

            // 更新终端客户关联的部门ID
            const updateData = {
              id: customerData.id,
              deptId: customerData.id, // 使用终端用户ID作为部门ID
              deptName: dept.deptName
            };

            updateEnd_customer(updateData).then(() => {
              this.$modal.msgSuccess("创建关联部门成功");
              // 刷新终端客户数据
              this.getList();
              // 重新加载员工列表（现在应该为空，因为刚创建的部门）
              this.employeeDialog.userList = [];
            });
          } else {
            this.$modal.msgError("创建部门失败: " + (res.msg || '未知错误'));
          }
        }).catch(err => {
          console.error("创建部门异常:", err);
          this.$modal.msgError("创建部门异常");
        });
      }
    }
  };
</script>
