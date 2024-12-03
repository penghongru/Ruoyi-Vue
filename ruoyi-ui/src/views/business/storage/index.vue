<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="省" prop="provinceName">
        <el-select v-model="queryParams.provinceName" placeholder="请选择省" clearable :disabled="!locationLimit.province">
          <el-option
            v-for="dict in queryData.provinces"
            :key="dict.deptId"
            :label="dict.deptName"
            :value="dict.deptName"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="区域" prop="areaName">
        <el-select v-model="queryParams.areaName" placeholder="请选择区域" clearable :disabled="!locationLimit.area">
          <el-option
            v-for="dict in queryData.areas"
            :key="dict.deptId"
            :label="dict.deptName"
            :value="dict.deptName"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="门店" prop="storeName">
        <el-select v-model="queryParams.storeName" placeholder="请选择门店" clearable :disabled="!locationLimit.store">
          <el-option
            v-for="dict in queryData.stores"
            :key="dict.deptId"
            :label="dict.deptName"
            :value="dict.deptName"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="物品名称" prop="productName">
        <el-input
          v-model="queryParams.productName"
          placeholder="请输入物品名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="日期">
        <el-date-picker
          v-model="dateRangeStorageDate"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="审核状态" prop="audit">
        <el-select v-model="queryParams.audit" placeholder="请选择审核状态" clearable>
          <el-option
            v-for="dict in dict.type.gw_simple_audit_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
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
          v-hasPermi="['business:storage:add']"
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
          v-hasPermi="['business:storage:edit']"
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
          v-hasPermi="['business:storage:remove']"
        >删除
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['business:storage:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="storageList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="省名" align="center" prop="provinceName"/>
      <el-table-column label="区域名称" align="center" prop="areaName"/>
      <el-table-column label="门店名称" align="center" prop="storeName"/>
      <el-table-column label="物品名称" align="center" prop="productName"/>
      <el-table-column label="日期" align="center" prop="storageDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.storageDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="入库信息">
        <el-table-column label="5L*4桶装" align="center" prop="barreled1Storage"/>
        <el-table-column label="12升装" align="center" prop="barreled2Storage"/>
        <el-table-column label="15升装" align="center" prop="barreled3Storage"/>
        <el-table-column label="18.9升装" align="center" prop="barreled4Storage"/>
        <el-table-column label="小瓶水(箱)" align="center" prop="bottledStorage"/>
        <el-table-column label="托盘(个)" align="center" prop="trayStorage"/>
      </el-table-column>
      <el-table-column label="出库信息">
        <el-table-column label="5L*4桶装" align="center" prop="barreled1Outbound"/>
        <el-table-column label="12升装" align="center" prop="barreled2Outbound"/>
        <el-table-column label="15升装" align="center" prop="barreled3Outbound"/>
        <el-table-column label="18.9升装" align="center" prop="barreled4Outbound"/>
        <el-table-column label="小瓶水(箱)" align="center" prop="bottledOutbound"/>
        <el-table-column label="托盘(个)" align="center" prop="trayOutbound"/>
      </el-table-column>
      <el-table-column label="审核状态" align="center" prop="audit">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.gw_simple_audit_status" :value="scope.row.audit"/>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark"/>
      <el-table-column label="审核" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            :disabled="scope.row.audit === '2' || scope.row.audit === '3'"
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="auditAction(scope.row,'2')"
            v-hasPermi="['business:storage:audit']"
          >驳回
          </el-button>
          <el-button
            :disabled="scope.row.audit === '2' || scope.row.audit === '3'"
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="auditAction(scope.row,'1')"
            v-hasPermi="['business:storage:audit']"
          >通过
          </el-button>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['business:storage:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['business:storage:remove']"
          >删除
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改出入库对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="省" prop="provinceName">
              <el-select v-model="form.provinceName" placeholder="请选择省" clearable :disabled="!locationLimit.province">
                <el-option
                  v-for="dict in formData.provinces"
                  :key="dict.deptId"
                  :label="dict.deptName"
                  :value="dict.deptName"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="区域" prop="areaName">
              <el-select v-model="form.areaName" placeholder="请选择区域" clearable :disabled="!locationLimit.area">
                <el-option
                  v-for="dict in formData.areas"
                  :key="dict.deptId"
                  :label="dict.deptName"
                  :value="dict.deptName"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="门店" prop="storeName">
              <el-select v-model="form.storeName" placeholder="请选择门店" clearable :disabled="!locationLimit.store">
                <el-option
                  v-for="dict in formData.stores"
                  :key="dict.deptId"
                  :label="dict.deptName"
                  :value="dict.deptName"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="日期" prop="storageDate">
              <el-date-picker clearable
                              v-model="form.storageDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="物品名称" prop="productName">
              <el-input v-model="form.productName" placeholder="请输入物品名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="审核状态" prop="audit" v-hasRole="['admin']">
              <el-select v-model="form.audit" placeholder="请选择审核状态">
                <el-option
                  v-for="dict in dict.type.gw_simple_audit_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-divider>入库信息</el-divider>
          </el-col>
          <el-col :span="6">
            <el-form-item label="5L*4桶装" prop="barreled1Storage">
              <el-input-number v-model="form.barreled1Storage" placeholder="请输入5L*4桶装"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="12升装" prop="barreled2Storage">
              <el-input-number v-model="form.barreled2Storage" placeholder="请输入12升装"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="15升装" prop="barreled3Storage">
              <el-input-number v-model="form.barreled3Storage" placeholder="请输入15升装"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="18.9升装" prop="barreled4Storage">
              <el-input-number v-model="form.barreled4Storage" placeholder="请输入18.9升装"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="小瓶水(箱)" prop="bottled">
              <el-input-number v-model="form.bottledStorage" placeholder="请输入小瓶水(箱)"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="托盘(个)" prop="tray">
              <el-input-number v-model="form.trayStorage" placeholder="请输入小瓶水(箱)"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-divider>出库信息</el-divider>
          </el-col>
          <el-col :span="6">
            <el-form-item label="5L*4桶装" prop="barreled1Outbound">
              <el-input-number v-model="form.barreled1Outbound" placeholder="请输入5L*4桶装"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="12升装" prop="barreled2Outbound">
              <el-input-number v-model="form.barreled2Outbound" placeholder="请输入12升装"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="15升装" prop="barreled3Outbound">
              <el-input-number v-model="form.barreled3Outbound" placeholder="请输入15升装"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="18.9升装" prop="barreled4Outbound">
              <el-input-number v-model="form.barreled4Outbound" placeholder="请输入18.9升装"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="小瓶水(箱)" prop="bottled">
              <el-input-number v-model="form.bottledOutbound" placeholder="请输入小瓶水(箱)"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="托盘(个)" prop="tray">
              <el-input-number v-model="form.trayOutbound" placeholder="请输入小瓶水(箱)"/>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {addStorage, delStorage, getStorage, listStorage, updateStorage} from "@/api/business/storage";
import {getUserProfile, listUser} from "@/api/system/user";
import {getIo_detail, updateIo_detail} from "@/api/business/io_detail";
import {getDept, listDept} from "@/api/system/dept";

export default {
  name: "Storage",
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
    locationLimit: {
      type: Object,
      default: () => ({
        province: true,
        area: true,
        store: true,
        provinceName: null,
        areaName: null,
        storeName: null,
      })
    },
  },
  dicts: ['sys_yes_no', 'gw_io_type', 'gw_simple_audit_status'],
  data() {
    return {
      userInfo: {
        nickName: '',
        roles: [],
        dept: {},
      },
      location: {},
      queryData: {
        provinces: [],
        areas: [],
        stores: [],
      },
      formData: {
        provinces: [],
        areas: [],
        stores: [],
        provinceManages: [],
      },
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
      // 出入库表格数据
      storageList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 备注时间范围
      dateRangeStorageDate: [],
      // 备注时间范围
      dateRangeCreateTime: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        provinceName: null,
        areaName: null,
        storeName: null,
        productName: null,
        storageDate: null,
        barreled1Storage: null,
        barreled2Storage: null,
        barreled3Storage: null,
        barreled4Storage: null,
        barreled1Outbound: null,
        barreled2Outbound: null,
        barreled3Outbound: null,
        barreled4Outbound: null,
        bottled: null,
        tray: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        provinceName: [
          {required: true, message: "省名不能为空", trigger: "blur"}
        ],
        areaName: [
          {required: true, message: "区域名称不能为空", trigger: "blur"}
        ],
        storeName: [
          {required: true, message: "门店名称不能为空", trigger: "blur"}
        ],
        storageDate: [
          {required: true, message: "日期不能为空", trigger: "blur"}
        ],
      }
    };
  },
  created() {
    this.initLocation();
  },
  watch: {
    'queryParams.provinceName': {
      handler(newValue, oldValue) {
        this.queryData.provinces.forEach(province => {
          if (province.deptName === newValue) {
            this.queryData.areas = province.children;
          }
        })
      }
    },
    'queryParams.areaName': {
      handler(newValue, oldValue) {
        this.queryData.areas.forEach(area => {
          if (area.deptName === newValue) {
            this.queryData.stores = area.children;
          }
        })
      }
    },
    'form.provinceName': {
      handler(newValue, oldValue) {
        this.formData.provinces.forEach(province => {
          if (province.deptName === newValue) {
            this.formData.areas = province.children;
            listUser({
              pageNum: 1,
              pageSize: 100,
              deptId: province.deptId,
            }).then(res => {
              this.formData.provinceManages = res.rows;
            })
          }
        })
      }
    },
    'form.areaName': {
      handler(newValue, oldValue) {
        this.formData.areas.forEach(area => {
          if (area.deptName === newValue) {
            this.formData.stores = area.children;
          }
        })
      }
    },
  },
  methods: {
    setProvinceName(name) {
      this.locationLimit.provinceName = name;
      this.queryParams.provinceName = name;
    },
    setAreaName(name) {
      this.locationLimit.areaName = name;
      this.queryParams.areaName = name;
    },
    setStoreName(name) {
      this.locationLimit.storeName = name;
      this.queryParams.storeName = name;
    },
    auditAction(row, status) {
      this.reset();
      const storageId = row.storageId
      getStorage(storageId).then(response => {
        this.form = response.data;
        if (this.userInfo.roles.indexOf('省总经理') > -1 && this.form.audit === '1') {
          this.$modal.msgWarning("无操作权限")
          return;
        }
        if (this.userInfo.roles.indexOf('省总经理') > -1) {
          this.form.provinceManage = this.userInfo.nickName
          this.form.audit = status === '1' ? '1' : '3';
        } else if (this.userInfo.roles.indexOf('admin')) {
          this.form.audit = status === '1' ? '2' : '3';
        }
        updateStorage(this.form).then(response => {
          this.$modal.msgSuccess("修改成功");
          this.open = false;
          this.getList();
        });
      });
    },
    /**
     * 初始化位置信息
     */
    initLocation() {
      listDept().then(res => {
        let deptList = this.handleTree(res.data, "deptId");
        deptList[0].children.forEach(item => {
          if (item.deptName === '分公司') {
            this.location = item;
            this.queryData.provinces = this.location.children;
            this.formData.provinces = this.location.children;
            this.initLimit();
          }
        })
      })
    },
    initLimit() {
      getUserProfile().then(response => {
        this.userInfo.nickName = response.data.nickName;
        this.userInfo.roles = response.data.roles.map(role => role.roleName);
        this.userInfo.dept = response.data.dept;
        this.setLimit();
      })
    },
    setLimit() {
      if (this.userInfo.roles.indexOf('超级管理员') > -1 || this.userInfo.roles.indexOf("总部财务") > -1) {
        this.getList();
      } else if (this.userInfo.roles.indexOf('省总经理') > -1 || this.userInfo.roles.indexOf('厂长') > -1 || this.userInfo.roles.indexOf('工厂观察董事') > -1) {
        this.locationLimit.province = false;
        this.queryParams.provinceName = this.userInfo.dept.deptName;
        this.locationLimit.provinceName = this.userInfo.dept.deptName;
        this.getList();
      } else if (this.userInfo.roles.indexOf('区域经理') > -1) {
        this.locationLimit.province = false;
        this.locationLimit.area = false;
        getDept(this.userInfo.dept.parentId).then(response => {
          this.queryParams.provinceName = response.data.deptName;
          this.locationLimit.provinceName = response.data.deptName;
          this.queryParams.areaName = this.userInfo.dept.deptName;
          this.locationLimit.areaName = this.userInfo.dept.deptName;
          this.getList();
        })
      } else if (this.userInfo.roles.indexOf('单店店长') > -1) {
        this.locationLimit.province = false;
        this.locationLimit.area = false;
        this.locationLimit.store = false;
        getDept(this.userInfo.dept.parentId).then(response => {
          let mid = response.data;
          getDept(mid.parentId).then(response => {
            this.queryParams.provinceName = response.data.deptName;
            this.queryParams.areaName = mid.deptName;
            this.queryParams.storeName = this.userInfo.dept.deptName;
            this.locationLimit.provinceName = response.data.deptName;
            this.locationLimit.areaName = mid.deptName;
            this.locationLimit.storeName = this.userInfo.dept.deptName;
            this.getList();
          })
        })
      }
    },
    /** 查询出入库列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.dateRangeStorageDate && '' != this.dateRangeStorageDate) {
        this.queryParams.params["beginStorageDate"] = this.dateRangeStorageDate[0];
        this.queryParams.params["endStorageDate"] = this.dateRangeStorageDate[1];
      }
      if (null != this.dateRangeCreateTime && '' != this.dateRangeCreateTime) {
        this.queryParams.params["beginCreateTime"] = this.dateRangeCreateTime[0];
        this.queryParams.params["endCreateTime"] = this.dateRangeCreateTime[1];
      }
      listStorage(this.queryParams).then(response => {
        this.storageList = response.rows;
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
        storageId: null,
        provinceName: this.locationLimit.provinceName,
        areaName: this.locationLimit.areaName,
        storeName: this.locationLimit.storeName,
        productName: null,
        storageDate: null,
        barreled1Storage: 0,
        barreled2Storage: 0,
        barreled3Storage: 0,
        barreled4Storage: 0,
        barreled1Outbound: 0,
        barreled2Outbound: 0,
        barreled3Outbound: 0,
        barreled4Outbound: 0,
        bottledStorage: 0,
        trayStorage: 0,
        bottledOutbound: 0,
        trayOutbound: 0,
        audit: '1',
        remark: null,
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
      this.dateRangeStorageDate = [];
      this.dateRangeCreateTime = [];
      this.queryParams = {
        pageNum: 1,
        pageSize: 10,
        provinceName: this.locationLimit.provinceName,
        areaName: this.locationLimit.areaName,
        storeName: this.locationLimit.storeName,
        productName: null,
        storageDate: null,
        barreled1Storage: null,
        barreled2Storage: null,
        barreled3Storage: null,
        barreled4Storage: null,
        barreled1Outbound: null,
        barreled2Outbound: null,
        barreled3Outbound: null,
        barreled4Outbound: null,
        bottled: null,
        tray: null,
      }
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.storageId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    onRowClick(row) {
      if (!this.singleSelect) {
        return;
      }
      this.$emit('onSingleSelect', row)
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加出入库";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const storageId = row.storageId || this.ids
      getStorage(storageId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改出入库";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.storageId != null) {
            updateStorage(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addStorage(this.form).then(response => {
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
      const storageIds = row.storageId || this.ids;
      this.$modal.confirm('是否确认删除出入库编号为"' + storageIds + '"的数据项？').then(function () {
        return delStorage(storageIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/storage/export', {
        ...this.queryParams
      }, `storage_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
