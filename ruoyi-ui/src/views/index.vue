<template>
  <div class="dashboard-box">
    <el-tabs v-model="activeName" v-if="isAdmin">
      <el-tab-pane label="图表1">
        <Dashboard1 v-if="activeName === '0'" />
      </el-tab-pane>
      <el-tab-pane label="图表2">
        <Dashboard2 v-if="activeName === '1'" />
      </el-tab-pane>
      <el-tab-pane label="图表3">
        <Dashboard3 v-if="activeName === '2'" />
      </el-tab-pane>
      <el-tab-pane label="图表4">
        <Dashboard4 v-if="activeName === '3'" />
      </el-tab-pane>
      <el-tab-pane label="图表5">
        <img src="@/assets/dashboard/mf.jpg" class="w100" style="" />
      </el-tab-pane>
    </el-tabs>
    <div v-else>
      <Dashboard1 v-if="rolesKey === 't1'" />
      <Dashboard2 v-if="rolesKey === 't2'" />
      <Dashboard3 v-if="rolesKey === 't3'" />
      <Dashboard4 v-if="rolesKey === 't4'" />
      <img src="@/assets/dashboard/mf.jpg" class="w100" v-if="rolesKey === 't5'" />
    </div>
  </div>
</template>

<script>
import { mapGetters } from 'vuex'
import { getFlag } from '@/api/login'
import Dashboard1 from "./components/dashboard1.vue";
import Dashboard2 from "./components/dashboard2.vue";
import Dashboard3 from "./components/dashboard3.vue";
import Dashboard4 from "./components/dashboard4.vue";

export default {
  name: "Index",
  components: {
    Dashboard1,
    Dashboard2,
    Dashboard3,
    Dashboard4,
  },
  data() {
    return {
      // 版本号
      isAdmin: false,
      rolesKey: 't5',
      activeName: '',
      version: "3.8.7"
    };
  },
  computed: {
    ...mapGetters([
      'roles'
    ]),
  },
  watch: {
    roles(newVal, oldVal) {
      this.refRolet()
    }
  },
  methods: {
    getFlag () {
      getFlag().then(res => {
        console.log(res)
      })
    },
    refRolet () {
      for (var idx in this.roles) {
        if (this.roles[idx] === 'admin') {
          this.isAdmin = true
        }
        if (this.roles[idx] === 'end_customer_advanced') {
          this.rolesKey = 't1'
        }
        if (this.roles[idx] === 'end_customers_exclusive') {
          this.rolesKey = 't2'
        }
        var t3Arr = {
          beiteng_channel_management_personnel: true,
          beiteng_big_screen_information_and_communication_institute: true,
          beiteng_iot_management_specialist: true,
          beiteng_direct_sales_and_after_sales_engineer: true,
          beiteng_system_management_personnel: true,
          beiteng_sales_personnel: true,
          beiteng_senior_management_personnel: true,
          beiteng_after_sales_engineer: true,
          beiteng_after_sales_management_personnel: true,
          beiteng_ordinary_management_personnel: true,
          beiteng_channel_technical_support: true,
        }
        if (t3Arr[this.roles[idx]]) {
          this.rolesKey = 't3'
        }
        if (this.roles[idx] === 'end_customers_basics') {
          this.rolesKey = 't4'
        }
      }
    },
    goTarget(href) {
      window.open(href, "_blank");
    }
  },
  mounted() {
    this.refRolet()
    this.getFlag()
  }
};
</script>

<style scoped lang="scss">
.home {
  blockquote {
    padding: 10px 20px;
    margin: 0 0 20px;
    font-size: 17.5px;
    border-left: 5px solid #eee;
  }
  hr {
    margin-top: 20px;
    margin-bottom: 20px;
    border: 0;
    border-top: 1px solid #eee;
  }
  .col-item {
    margin-bottom: 20px;
  }

  ul {
    padding: 0;
    margin: 0;
  }

  font-family: "open sans", "Helvetica Neue", Helvetica, Arial, sans-serif;
  font-size: 13px;
  color: #676a6c;
  overflow-x: hidden;

  ul {
    list-style-type: none;
  }

  h4 {
    margin-top: 0px;
  }

  h2 {
    margin-top: 10px;
    font-size: 26px;
    font-weight: 100;
  }

  p {
    margin-top: 10px;

    b {
      font-weight: 700;
    }
  }

  .update-log {
    ol {
      display: block;
      list-style-type: decimal;
      margin-block-start: 1em;
      margin-block-end: 1em;
      margin-inline-start: 0;
      margin-inline-end: 0;
      padding-inline-start: 40px;
    }
  }
}
</style>

