<template>
  <div class="app-container">
    <el-scrollbar style="height:100%">
      <el-row :gutter="20">
        <el-col :span="24" style="background-color: #6dcaee;">
          <el-row :gutter="20">
            <el-col :span="1.5">
              <el-image style="height: 10vh;padding-left: 30px;padding-top: 30px;padding-bottom: 30px" :src="require('@/assets/logo/store.png')"/>
            </el-col>
            <el-col :span="16">
              <el-row :gutter="20">
                <el-col :span="6" style="color: white;font-size: 28px;margin-top: 2vh;margin-left: 1vw" v-show="indexShow">
                  店仓运营每月报销审核表
                </el-col>
                <el-col :span="3" style="color: white;font-size: 16px;margin-top: 3vh;margin-left: 1vw" v-hasRole="['admin','省总经理']" v-show="dataShow">
                  收支明细待审核: {{ statistics.auditInfo.detail }}
                </el-col>
                <el-col :span="3" style="color: white;font-size: 16px;margin-top: 3vh;margin-left: 1vw" v-hasRole="['admin']" v-show="dataShow">
                  桶押金待审核: {{ statistics.auditInfo.deposit }}
                </el-col>
                <el-col :span="3" style="color: white;font-size: 16px;margin-top: 3vh;margin-left: 1vw" v-hasRole="['admin']" v-show="dataShow">
                  用户增长待审核: {{ statistics.auditInfo.increase }}
                </el-col>
                <el-col :span="24" style="color: white;font-size: 16px;margin-top: 1vh" v-show="indexShow">
                  <el-row :gutter="20">
                    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" label-width="68px" class="item">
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
                      <el-form-item label="年">
                        <el-input-number v-model="queryParams.year"/>
                      </el-form-item>
                      <el-form-item label="月">
                        <el-input-number v-model="queryParams.month"/>
                      </el-form-item>
                      <el-form-item>
                        <el-button type="primary" icon="el-icon-search" size="mini" @click="search">搜索</el-button>
                      </el-form-item>
                    </el-form>
                  </el-row>
                </el-col>
              </el-row>
            </el-col>
            <el-col :span="6">
              <div style="color: white;font-size: 22px;height: 10vh;display: flex;align-items: center;justify-content: center;">
                用户:{{ userInfo.userName }} 部门: {{ userInfo.deptName }} 角色: {{ userInfo.roles.join(',') }}
              </div>
            </el-col>
          </el-row>
        </el-col>
        <el-col ref="dataBoard" :span="24" v-show="dataShow">
          <el-row :gutter="20">
            <el-col :span="24">
              <el-row :gutter="20">
                <el-col :span="6" style="padding: 1.5vw;">
                  <el-card style="height: 100%;width: 100%;background-color: #f1e6ba">
                    <el-row :gutter="20">
                      <el-col :span="18" style="padding-left: 2vw">
                        <el-row :gutter="20">
                          <el-col :span="24" style="color: #7ce3e0;font-size: 24px;margin-top: 2vh">
                            本月销售额
                          </el-col>
                          <el-col :span="24" style="color: gray;font-size: 24px;margin-top: 1vh">
                            {{ statistics.statistics.sales }}
                          </el-col>
                        </el-row>
                      </el-col>
                      <el-col :span="6">
                        <el-image :src="require('@/assets/logo/sales.png')" style="height: 10vh;padding-left: 30px;padding-top: 30px;padding-bottom: 30px"/>
                      </el-col>
                    </el-row>
                  </el-card>
                </el-col>
                <el-col :span="6" style="padding: 1.5vw;">
                  <el-card style="height: 100%;width: 100%;background-color: #f1e6ba">
                    <el-row :gutter="20">
                      <el-col :span="18" style="padding-left: 2vw">
                        <el-row :gutter="20">
                          <el-col :span="24" style="color: #7ce3e0;font-size: 24px;margin-top: 2vh">
                            本月桶押金|30元/个
                          </el-col>
                          <el-col :span="24" style="color: gray;font-size: 24px;margin-top: 1vh">
                            {{ statistics.statistics.deposit }}
                          </el-col>
                        </el-row>
                      </el-col>
                      <el-col :span="6">
                        <el-image :src="require('@/assets/logo/deposit.png')" style="height: 10vh;padding-left: 30px;padding-top: 30px;padding-bottom: 30px"/>
                      </el-col>
                    </el-row>
                  </el-card>
                </el-col>
                <el-col :span="6" style="padding: 1.5vw;">
                  <el-card style="height: 100%;width: 100%;background-color: #f1e6ba">
                    <el-row :gutter="20">
                      <el-col :span="18" style="padding-left: 2vw">
                        <el-row :gutter="20">
                          <el-col :span="24" style="color: #7ce3e0;font-size: 24px;margin-top: 2vh">
                            本月会员部收/支/总
                          </el-col>
                          <el-col :span="24" style="color: gray;font-size: 24px;margin-top: 1vh">
                            +{{ statistics.statistics.customer.receive }}/-{{ statistics.statistics.customer.pay }}/{{ (statistics.statistics.customer.receive - statistics.statistics.customer.pay).toFixed(2) }}
                          </el-col>
                        </el-row>
                      </el-col>
                      <el-col :span="6">
                        <el-image :src="require('@/assets/logo/customer.png')" style="height: 10vh;padding-left: 30px;padding-top: 30px;padding-bottom: 30px"/>
                      </el-col>
                    </el-row>
                  </el-card>
                </el-col>
                <el-col :span="6" style="padding: 1.5vw;">
                  <el-card style="height: 100%;width: 100%;background-color: #f1e6ba">
                    <el-row :gutter="20">
                      <el-col :span="18" style="padding-left: 2vw">
                        <el-row :gutter="20">
                          <el-col :span="24" style="color: #7ce3e0;font-size: 24px;margin-top: 2vh">
                            本月配送部收/支/总
                          </el-col>
                          <el-col :span="24" style="color: gray;font-size: 24px;margin-top: 1vh">
                            +{{ statistics.statistics.delivery.receive }}/-{{ statistics.statistics.delivery.pay }}/{{ (statistics.statistics.delivery.receive - statistics.statistics.delivery.pay).toFixed(2) }}
                          </el-col>
                        </el-row>
                      </el-col>
                      <el-col :span="6">
                        <el-image :src="require('@/assets/logo/delivery.png')" style="height: 10vh;padding-left: 30px;padding-top: 30px;padding-bottom: 30px"/>
                      </el-col>
                    </el-row>
                  </el-card>
                </el-col>
              </el-row>
            </el-col>
            <el-col :span="24">
              <el-divider/>
            </el-col>
            <el-col :span="12" style="height: 30vh;padding: 10px">
              <sales-line-chart ref="salesLineChart" :chart-data="statistics.sales"/>
            </el-col>
            <el-col :span="12" style="height: 30vh;">
              <customer-increase-line-chart ref="customerIncreaseLineChart" :chart-data="statistics.increase"/>
            </el-col>
            <el-col :span="24">
              <el-card>
                <div slot="header">
                  <span style="font-weight: bold;font-size: 28px">每月流水明细</span>
                </div>
                <io_detail :location-limit="locationLimit" ref="ioDetail" :desktop="true"/>
              </el-card>
            </el-col>
            <el-col :span="15" style="margin-top: 20px">
              <el-card>
                <div slot="header">
                  <span style="font-weight: bold;font-size: 28px">桶押金收支汇总</span>
                </div>
                <deposit :location-limit="locationLimit" ref="deposit" :desktop="true"/>
              </el-card>
            </el-col>
            <el-col :span="9" style="margin-top: 20px">
              <el-card>
                <div slot="header">
                  <span style="font-weight: bold;font-size: 28px">会员增长汇总</span>
                </div>
                <increase :location-limit="locationLimit" ref="increase" :desktop="true"/>
              </el-card>
            </el-col>
          </el-row>
        </el-col>
      </el-row>
    </el-scrollbar>
  </div>
</template>

<script>
import ScrollPane from "@/layout/components/TagsView/ScrollPane.vue";
import {getUserProfile} from "@/api/system/user";
import {getDept, listDept} from "@/api/system/dept";
import LineChart from "@/views/dashboard/LineChart.vue";
import Io_detail from "@/views/business/io_detail/index.vue";
import Deposit from "@/views/business/deposit/index.vue";
import Increase from "@/views/business/increase/index.vue";
import {indexInfo} from "@/api/business";
import SalesLineChart from "@/views/dashboard/SalesLineChart.vue";
import CustomerIncreaseLineChart from "@/views/dashboard/CustomerIncreaseLineChart.vue";

function getLastDay(year, month) {
  const isLeapYear = ((year % 4) == 0) && ((year % 100) != 0) || ((year % 400) == 0)
  const maxDays = [1, 3, 5, 7, 8, 10, 12]
  const middleDays = [4, 6, 9, 11]
  month = Number(month)
  if (month == 2) {
    if (isLeapYear) {
      return 29
    } else {
      return 28
    }
  } else if (maxDays.includes(month)) {
    return 31
  } else if (middleDays.includes(month)) {
    return 30
  }
}

export default {
  name: "Index",
  components: {CustomerIncreaseLineChart, SalesLineChart, Increase, Deposit, Io_detail, LineChart, ScrollPane},
  data() {
    return {
      indexShow: true,
      dataShow: false,
      dataBoardStyle: {
        visibility: 'hidden',
      },
      statistics: {
        auditInfo: {
          "detail": 0,
          "deposit": 0,
          "increase": 0
        },
        "increase": [],
        "sales": [],
        "statistics": {
          "sales": 0,
          "deposit": 0,
          "customer": {
            "pay": 0,
            "receive": 0
          },
          "delivery": {
            "pay": 0,
            "receive": 0
          }
        }
      },
      locationLimit: {
        province: true,
        area: true,
        store: true,
        provinceName: null,
        areaName: null,
        storeName: null,
        start: null,
        end: null,
      },
      userInfo: {
        userName: null,
        roleName: null,
        deptName: null,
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
      // 查询参数
      queryParams: {
        year: '',
        month: '',
        provinceName: null,
        areaName: null,
        storeName: null,
      },
    };
  },
  created() {
    var now = new Date();
    this.queryParams.year = now.getFullYear();
    this.queryParams.month = now.getMonth() + 1;
    this.initLocation();
  },
  watch: {
    'queryParams.provinceName': {
      handler(newValue, oldValue) {
        this.$refs.ioDetail.setProvinceName(newValue);
        this.$refs.deposit.setProvinceName(newValue);
        this.$refs.increase.setProvinceName(newValue);
        this.locationLimit.provinceName = newValue;
        this.queryData.provinces.forEach(province => {
          if (province.deptName === newValue) {
            this.queryData.areas = province.children;
          }
        })
      }
    },
    'queryParams.areaName': {
      handler(newValue, oldValue) {
        this.$refs.ioDetail.setAreaName(newValue);
        this.$refs.deposit.setAreaName(newValue);
        this.$refs.increase.setAreaName(newValue);
        this.locationLimit.areaName = newValue
        this.queryData.areas.forEach(area => {
          if (area.deptName === newValue) {
            this.queryData.stores = area.children;
          }
        })
      }
    },
    'queryParams.storeName': {
      handler(newValue, oldValue) {
        this.$refs.ioDetail.setStoreName(newValue);
        this.$refs.deposit.setStoreName(newValue);
        this.$refs.increase.setStoreName(newValue);
        this.locationLimit.storeName = newValue;
      }
    },
  },
  methods: {
    search() {
      this.dataShow = true;
      this.$nextTick(() => {
        this.getInfo();
        this.$refs.salesLineChart.initChart();
        this.$refs.customerIncreaseLineChart.initChart();
      })
    },
    getInfo() {
      this.dataBoardStyle.visibility = 'visible';
      var start = this.queryParams.year + '-' + this.queryParams.month + '-01 00:00:00';
      var end = this.queryParams.year + '-' + this.queryParams.month + '-' + getLastDay(this.queryParams.year, this.queryParams.month) + ' 23:59:59'
      this.locationLimit.start = start;
      this.locationLimit.end = end;
      this.$refs.ioDetail.setDataRange(start, end);
      this.$refs.deposit.setDataRange(start, end);
      this.$refs.increase.setDataRange(start, end);
      indexInfo(this.locationLimit).then(res => {
        this.statistics = res.data;
      })
      this.$refs.ioDetail.getList();
      this.$refs.deposit.getList();
      this.$refs.increase.getList();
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
          } else {
            this.getInfo();
          }
        })
      })
    },
    initLimit() {
      getUserProfile().then(response => {
        this.userInfo.roles = response.data.roles.map(role => role.roleName);
        this.userInfo.dept = response.data.dept;
        this.userInfo.userName = response.data.nickName;
        this.userInfo.deptName = response.data.dept.deptName;
        this.userInfo.roleName = response.data.roles[0].roleName;
        this.setLimit();
      })
    },
    setLimit() {
      if (this.userInfo.roles.indexOf('观察董事') > -1 || this.userInfo.roles.indexOf('厂长') > -1 || this.userInfo.roles.indexOf('工厂观察董事') > -1) {
        this.indexShow = false;
      } else if (this.userInfo.roles.indexOf('省总经理') > -1) {
        this.locationLimit.province = false;
        this.queryParams.provinceName = this.userInfo.dept.deptName;
        this.locationLimit.provinceName = this.userInfo.dept.deptName;
        this.getInfo();
      } else if (this.userInfo.roles.indexOf('区域经理') > -1) {
        this.locationLimit.province = false;
        this.locationLimit.area = false;
        getDept(this.userInfo.dept.parentId).then(response => {
          this.queryParams.provinceName = response.data.deptName;
          this.locationLimit.provinceName = response.data.deptName;
          this.queryParams.areaName = this.userInfo.dept.deptName;
          this.locationLimit.areaName = this.userInfo.dept.deptName;
          this.getInfo();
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
            this.getInfo();
          })
        });
      }
    },
  }
};
</script>

<style lang="scss">
.item .el-form-item__label {
  color: white;
}

.invisible {

  visibility: hidden;
}

.show {
  visibility: visible;
}
</style>

