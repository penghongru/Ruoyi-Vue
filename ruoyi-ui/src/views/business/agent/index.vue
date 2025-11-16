<template>
  <div class="app-container">
    <el-form class="search-box" :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="100px">
      <el-form-item label="代理商编码" prop="code">
        <el-input
            v-model="queryParams.code"
            placeholder="请输入代理商编码"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="代理商名称" prop="name">
        <el-input
            v-model="queryParams.name"
            placeholder="请输入代理商名称"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="管理员登录账号" prop="userName">
        <el-input
            v-model="queryParams.userName"
            placeholder="请输入管理员登录账号"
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
      <el-form-item label="销售人员名称" prop="salesName">
        <el-input
            v-model="queryParams.salesName"
            placeholder="请输入销售人员名称"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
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
            v-hasPermi="['business:agent:add']"
        >新增
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="success"
            plain
            icon="el-icon-edit"
            size="mini"
            :disabled="single"
            @click="handleUpdate"
            v-hasPermi="['business:agent:edit']"
        >修改
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="danger"
            plain
            icon="el-icon-delete"
            size="mini"
            :disabled="multiple"
            @click="handleDelete"
            v-hasPermi="['business:agent:remove']"
        >删除
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            :disabled="multiple"
            @click="handleExport"
            v-hasPermi="['business:agent:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="agentList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="代理商编码" align="center" prop="code"/>
      <el-table-column label="代理商名称" align="center" prop="name"/>
      <el-table-column label="管理员登录账号" align="center" prop="userName"/>
      <el-table-column label="负责人名称" align="center" prop="chargerName"/>
      <el-table-column label="数据统计" align="center">
        <el-table-column label="客户数量" align="center" prop="customerCount"/>
        <el-table-column label="压缩空气数量" align="center" prop="airCompressCount"/>
        <el-table-column label="干燥机数量" align="center" prop="dryCompressCount"/>
        <el-table-column label="其他件数量" align="center" prop="extCount"/>
      </el-table-column>
      <el-table-column label="销售人员名称" align="center" prop="salesName"/>
      <el-table-column label="联系电话" align="center" prop="phone"/>
      <el-table-column label="联系地址" align="center" prop="address"/>
      <el-table-column label="描述" align="center" prop="description"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleEmployee(scope.row)"
              v-hasPermi="['business:agent:employee:manage']"
          >账户管理
          </el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['business:agent:edit']"
          >修改
          </el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-refresh"
              @click="handleSyncSales(scope.row)"
              v-hasPermi="['business:agent:edit']"
          >销售人员同步
          </el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['business:agent:remove']"
          >删除
          </el-button>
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

    <!-- 添加或修改代理商对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="名称" prop="name">
              <el-input v-model="form.name" placeholder="请输入代理商名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6" v-if="form.id !== null">
            <el-form-item label="系统用户" prop="userName">
              <el-tag v-if="form.userName !== null && form.userName !== undefined && form.userName !== ''">{{form.userName}}</el-tag>
              <el-button
                @click="createSysUser(form)"
                type="info"
                v-if="form.userName === null || form.userName === undefined || form.userName === ''">创建系统用户</el-button>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="负责人" prop="chargerName">
              <div @click="selectCharger(form)">
                <el-input v-model="form.chargerName" placeholder="请选择负责人" readonly/>
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="联系电话" prop="phone">
              <el-input v-model="form.phone" placeholder="请输入联系电话"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="联系地址" prop="address">
              <el-input v-model="form.address" placeholder="请输入联系地址"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="销售人员" prop="salesId">
            <ChoiceSales v-model="form.salesId" :obj="form" obj-key="salesName" item-key="nickName"/>
              <!-- <div @click="selectSales(form)">
                <el-input v-model="form.salesName" placeholder="请选择销售人员" readonly/>
              </div>-->
            </el-form-item> 
          </el-col>
          <el-col :span="6">
            <el-form-item label="运行省市区" prop="areaType">
              <el-input v-model="form.areaType" placeholder="请输入运行数据省市区"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="压缩空气名称" prop="airCompressRatio">
              <el-input v-model="form.airCompressRatio" placeholder="请输入压缩空气名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="坐标" prop="coordinate">
              <el-input v-model="form.coordinate" placeholder="请输入坐标"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="描述" prop="description">
              <el-input v-model="form.description" type="textarea" placeholder="请输入内容"/>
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
    <employee-form ref="employeeForm"/>
    <device-auth-dialog ref="deviceAuthDialog"/>
    <el-dialog title="员工管理" :visible.sync="employeeDialog.open" width="80vw" append-to-body>
      <el-row :gutter="10" class="mb8">
        <el-col :span="1.5">
          <el-button
            type="primary"
            plain
            icon="el-icon-plus"
            size="mini"
            @click="createEmployee(form)"
            v-hasPermi="['business:agent:employee:manage']"
          >新增员工</el-button>
        </el-col>
      </el-row>
      <el-table v-loading="loading" :data="employeeDialog.userList">
        <el-table-column label="登录账号" align="center" key="userName" prop="userName"  :show-overflow-tooltip="true" />
        <el-table-column label="用户昵称" align="center" key="nickName" prop="nickName"  :show-overflow-tooltip="true" />
        <el-table-column label="手机号码" align="center" key="phonenumber" prop="phonenumber"  width="120" />
        <el-table-column label="用户类型" align="center" width="100">
          <template slot-scope="scope">
            <el-tag v-if="scope.row.userId === form.userId" type="success" size="mini">管理员</el-tag>
            <el-tag v-else type="info" size="mini">普通员工</el-tag>
          </template>
        </el-table-column>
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
          width="200"
          class-name="small-padding fixed-width"
        >
          <template slot-scope="scope" v-if="scope.row.userId !== 1">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleEmployeeUpdate(scope.row)"
              v-hasPermi="['business:agent:employee:manage']"
            >修改</el-button>
            <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleEmployeeDelete(scope.row)"
              v-hasPermi="['business:agent:employee:manage']"
            >删除</el-button>
            <el-button
              size="mini"
              type="text"
              icon="el-icon-setting"
              @click="handleDeviceAuth(scope.row)"
              v-hasPermi="['business:agent:device:auth']"
            >设备授权</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-dialog>
  </div>
</template>

<script>
import {addAgent, delAgent, getAgent, listAgent, updateAgent, syncSales} from "@/api/business/agent";
import UserSingleSelect from "@/views/system/user/user-single-select.vue";
import EmployeeForm from "@/views/system/user/employee-form.vue";
import DeviceAuthDialog from "@/components/DeviceAuthDialog/index.vue";
import {changeUserStatus, delUser, listUser} from "@/api/system/user";
import {ChoiceSales} from "@/components/SalesManage";
import {getEmployeeListByDept} from "@/api/business/device";
import {getDept, addDept} from "@/api/system/dept";

export default {
  name: "Agent",
  components: {EmployeeForm, ChoiceSales, UserSingleSelect, DeviceAuthDialog},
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
      // 代理商表格数据
      agentList: [],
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
        userName: null,
        chargerName: null,
        salesName: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        name: [
          { required: true, message: "名称不能为空", trigger: "blur" }
        ],
        chargerName: [
          { required: true, message: "负责人不能为空", trigger: "blur" }
        ],
        phone: [
          { required: true, message: "联系电话不能为空", trigger: "blur" },
          { pattern: /^1[3-9]\d{9}$/, message: "请输入正确的手机号码", trigger: "blur" }
        ],
        address: [
          { required: true, message: "联系地址不能为空", trigger: "blur" }
        ],
      },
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
        listUser({
          deptId: row.deptId
        }).then(res => {
          this.employeeDialog.userList = res.rows;
          this.total = res.total;
          this.employeeDialog.open = true;
        })
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});

    },
    handleEmployeeUpdate(row){
      // 确保有管理员用户ID，如果没有则从当前代理商信息中获取
      const adminUserId = this.form.userId || this.form.id;

      this.$refs.employeeForm.handleUpdate(row.userId, res => {
        listUser({
          deptId: row.deptId
        }).then(res => {
          this.employeeDialog.userList = res.rows;
          this.total = res.total;
          this.employeeDialog.open = true;
        })
      }, adminUserId) // 传递管理员用户ID，用于判断当前编辑的用户是否为管理员
    },
    createEmployee(form) {
      // 先保存代理商信息，确保有deptId
      if (!form.id) {
        this.$modal.msgError("请先保存代理商信息，再添加员工");
        return;
      }
      console.log(form)

      // 查询部门信息
      this.getDeptInfo(form.deptId).then(dept => {
        if (dept) {
          // 调用员工表单，设置部门ID
          this.$refs.employeeForm.handleAdd(defForm => {
            defForm.deptId = dept.deptId;
            defForm.deptName = dept.deptName;
          }, res => {
            console.log(res.data);
            // 刷新员工列表
            this.handleEmployee(form);
          });
        } else {
          this.$modal.msgError("获取部门信息失败，请检查代理商关联的部门是否存在");
        }
      });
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
      // 使用业务专用接口，避免数据权限过滤
      getEmployeeListByDept(row.deptId).then(res => {
        this.employeeDialog.userList = res.data;
        this.total = res.data ? res.data.length : 0;
        this.employeeDialog.open = true;
      }).catch(() => {
        // 如果新接口失败，回退到原接口
        listUser({
          deptId: row.deptId
        }).then(res => {
          this.employeeDialog.userList = res.rows;
          this.total = res.total;
          this.employeeDialog.open = true;
        });
      });

      getAgent(row.id).then(response => {
        this.form = response.data;
      });
    },
    handleDeviceAuth(row) {
      // 打开设备授权弹窗，员工授权模式
      this.$refs.deviceAuthDialog.open('employee', row.userId, {
        userName: row.userName,
        nickName: row.nickName
      });
    },
    createSysUser(form) {
      // 先保存代理商信息，确保有deptId
      if (!form.id) {
        this.$modal.msgError("请先保存代理商信息，再创建系统用户");
        return;
      }

      // 查询部门信息
      this.getDeptInfo(form.deptId).then(dept => {
        if (dept) {
          // 确保部门信息完整
          form.deptId = dept.deptId;
          form.deptName = dept.deptName;

          // 调用员工表单，设置部门ID
          this.$refs.employeeForm.handleAdd(defForm => {
            defForm.deptId = dept.deptId;
            defForm.deptName = dept.deptName;
          }, res => {
            form.userId = res.data.userId;
            form.userName = res.data.userName;
          });
        } else {
          this.$modal.msgError("获取部门信息失败，请检查代理商关联的部门是否存在");
        }
      });
    },
    selectCharger(from) {
      this.$refs.userSingleSelect.startSelectUser(res => {
        from.chargerId = res.userId;
        from.chargerName = res.nickName;
      })
    },
    selectSales(from) {
      this.$refs.userSingleSelect.startSelectUser(res => {
        from.salesId = res.userId;
        from.salesName = res.nickName;
      })
    },
    /** 查询代理商列表 */
    getList() {
      this.loading = true;
      listAgent(this.queryParams).then(response => {
        this.agentList = response.rows;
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
        userId: null,
        userName: null,
        chargerId: null,
        chargerName: null,
        customerCount: null,
        airCompressCount: null,
        dryCompressCount: null,
        extCount: null,
        salesId: null,
        salesName: null,
        phone: null,
        address: null,
        description: null,
        areaType: null,
        airCompressRatio: null,
        coordinate: null,
        delFlag: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
        deptId: null,   // 确保清除部门ID
        deptName: null  // 确保清除部门名称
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
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    onRowClick(row) {
      if (!this.singleSelect) {
        return;
      }
      this.$emit('onSingleSelect', row)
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
      this.title = "添加代理商";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getAgent(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改代理商";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateAgent(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();

              // 如果部门ID不存在，创建对应的部门
              if (!this.form.deptId) {
                this.createDeptForAgent(this.form);
              }
            });
          } else {
            addAgent(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();

              // 创建对应的部门
              if (response.data && response.data.id) {
                this.form.id = response.data.id;
                this.createDeptForAgent(this.form);
              }
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除代理商编号为"' + ids + '"的数据项？').then(function () {
        return delAgent(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 销售人员同步按钮操作 */
    handleSyncSales(row) {
      const agentName = row.name;
      const salesName = row.salesName || '空';
      this.$modal.confirm(`确认将渠道伙伴【${agentName}】的销售人员【${salesName}】同步到下级数据（终端客户、设备）吗？`).then(() => {
        return syncSales(row.id);
      }).then((response) => {
        this.getList();
        this.$modal.msgSuccess(response.msg);
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/agent/export', {
        ...this.queryParams
      }, `agent_${new Date().getTime()}.xlsx`)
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
          if (res.data) {
            resolve(res.data);
          } else {
            this.$modal.msgError("获取部门信息失败: " + res.msg);
            resolve(null);
          }
        }).catch(err => {
          console.error("获取部门信息异常:", err);
          this.$modal.msgError("获取部门信息异常");
          resolve(null);
        });
      });
    },
    // 为代理商创建对应的部门
    createDeptForAgent(agentData) {
      const dept = {
        parentId: 100, // 默认父部门ID，可以根据实际情况修改
        deptName: agentData.name + '部门', // 部门名称
        orderNum: 1, // 显示顺序
        leader: agentData.chargerName || '', // 负责人
        phone: agentData.phone || '', // 联系电话
        email: '', // 邮箱
        status: "0" // 状态：0正常 1停用
      };

      // 使用部门API创建部门
      addDept(dept).then(res => {
        if (res.code === 200) {
          // 更新代理商关联的部门ID
          const updateData = {
            id: agentData.id,
            deptId: res.data.deptId,
            deptName: res.data.deptName
          };

          updateAgent(updateData).then(() => {
            // 刷新代理商数据
            this.getList();
          });
        } else {
          this.$modal.msgError("创建部门失败: " + res.msg);
        }
      }).catch(err => {
        console.error("创建部门异常:", err);
        this.$modal.msgError("创建部门异常");
      });
    },
  }
};
</script>
