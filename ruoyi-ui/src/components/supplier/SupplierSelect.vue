<script>
import UserSelect from "@/components/SysUser/UserSelect.vue";
import {listSupplier} from "@/api/purchase/supplier";

export default {
  components: {UserSelect},
  props: {
    value: {
      type: Number
    },
    disable: {
      type: Boolean,
      default: false,
    },
    placeholder: {
      type: String,
      default: "请选择"
    }
  },
  data() {
    return {
      // 遮罩层
      loading: true,
      // 数据集合
      dataList: [],
      // 选择数据展示标签
      selectDataLabel: '',
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        principal: null,
        name: null,
        licenseExpiry: null,
        entrustExpiry: null,
      },
      // 委托到期时间时间范围
      daterangeLicenseExpiry: [],
      // 委托到期时间时间范围
      daterangeEntrustExpiry: [],
      // 总条数
      total: 0,
    }
  },
  created() {
    this.getList();
  },
  methods: {
    clear() {
      this.selectDataLabel = '';
      this.$emit("input",'')
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.daterangeLicenseExpiry = [];
      this.daterangeEntrustExpiry = [];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    /** 查询供应商列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.daterangeLicenseExpiry && '' != this.daterangeLicenseExpiry) {
        this.queryParams.params["beginLicenseExpiry"] = this.daterangeLicenseExpiry[0];
        this.queryParams.params["endLicenseExpiry"] = this.daterangeLicenseExpiry[1];
      }
      if (null != this.daterangeEntrustExpiry && '' != this.daterangeEntrustExpiry) {
        this.queryParams.params["beginEntrustExpiry"] = this.daterangeEntrustExpiry[0];
        this.queryParams.params["endEntrustExpiry"] = this.daterangeEntrustExpiry[1];
      }
      listSupplier(this.queryParams).then(response => {
        this.dataList = response.rows;
        this.total = response.total;
        this.loading = false;
        this.initSelectLabel();
      });
    },
    initSelectLabel() {
      if (this.value === undefined) {
        return
      }
      this.dataList.forEach(data => {
        if (data.id === this.value) {
          this.selectDataLabel = data.name
        }
      })
    },
    onRowClick(row) {
      console.log(row)
      this.responseSelect(row);
      this.$refs.tableSelect.blur();
    },
    responseSelect(row) {
      this.selectDataLabel = row.name;
      this.$emit("input",row.id)
    }
  }
}

</script>

<template>
  <el-select ref="tableSelect" v-model="selectDataLabel" :placeholder="placeholder" clearable :disabled="disable" @clear="clear">
    <template #empty>
      <div class="app-container">
        <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" label-width="100px">
          <el-form-item label="名称" prop="name">
            <el-input
              v-model="queryParams.name"
              placeholder="请输入名称"
              clearable
              @keyup.enter.native="handleQuery"
            />
          </el-form-item>
          <el-form-item label="负责人" prop="belong">
            <user-select v-model="queryParams.principal"/>
          </el-form-item>
          <el-form-item label="执照到期时间">
            <el-date-picker
              v-model="daterangeLicenseExpiry"
              style="width: 240px"
              value-format="yyyy-MM-dd"
              type="daterange"
              range-separator="-"
              start-placeholder="开始日期"
              end-placeholder="结束日期"
            ></el-date-picker>
          </el-form-item>
          <el-form-item label="委托到期时间">
            <el-date-picker
              v-model="daterangeEntrustExpiry"
              style="width: 240px"
              value-format="yyyy-MM-dd"
              type="daterange"
              range-separator="-"
              start-placeholder="开始日期"
              end-placeholder="结束日期"
            ></el-date-picker>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
            <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
          </el-form-item>
        </el-form>

        <el-table v-loading="loading" :data="dataList" @row-click="onRowClick">
          <el-table-column label="名称" align="center" prop="name"/>
          <el-table-column label="税号" align="center" prop="taxId"/>
          <el-table-column label="信用代码" align="center" prop="creditId"/>
          <el-table-column label="负责人" align="center" prop="principalInfo.userName"/>
          <el-table-column label="业务联系人" align="center" prop="businessContract"/>
          <el-table-column label="业务联系电话" align="center" prop="businessContractTel"/>
          <el-table-column label="业务负责人" align="center" prop="businessPrincipal"/>
          <el-table-column label="业务负责电话" align="center" prop="businessPrincipalTel"/>
          <el-table-column label="对账联系人" align="center" prop="statementContract"/>
          <el-table-column label="对账联系电话" align="center" prop="statementTel"/>
          <el-table-column label="邮箱" align="center" prop="email"/>
          <el-table-column label="传真" align="center" prop="fax"/>
          <el-table-column label="执照到期时间" align="center" prop="licenseExpiry" width="180">
            <template slot-scope="scope">
              <span>{{ parseTime(scope.row.licenseExpiry, '{y}-{m}-{d}') }}</span>
            </template>
          </el-table-column>
          <el-table-column label="委托到期时间" align="center" prop="entrustExpiry" width="180">
            <template slot-scope="scope">
              <span>{{ parseTime(scope.row.entrustExpiry, '{y}-{m}-{d}') }}</span>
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

      </div>
    </template>
  </el-select>
</template>

<style scoped lang="scss">

</style>
