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
        <Dashboard5 v-if="activeName === '4'" />
      </el-tab-pane>
      <el-tab-pane label="图表6">
        <Dashboard6 v-if="activeName === '5'" />
      </el-tab-pane>
      <el-tab-pane label="图表7">
        <img src="@/assets/dashboard/mf2.jpg" class="w100" style="" />
      </el-tab-pane>
    </el-tabs>
    <div v-else>
      <Dashboard1 v-if="rolesKey === 't1'" />
      <Dashboard2 v-else-if="rolesKey === 't2'" />
      <Dashboard3 v-else-if="rolesKey === 't3'" />
      <Dashboard4 v-else-if="rolesKey === 't4'" />
      <Dashboard5 v-else-if="rolesKey === 't5'" />
      <Dashboard6 v-else-if="rolesKey === 't6'" />
      <img src="@/assets/dashboard/mf2.jpg" class="w100" v-else />
    </div>
  </div>
</template>

<script>
import { mapGetters } from 'vuex'
import Dashboard1 from "./components/dashboard1.vue";
import Dashboard2 from "./components/dashboard2.vue";
import Dashboard3 from "./components/dashboard3.vue";
import Dashboard4 from "./components/dashboard4.vue";
import Dashboard5 from "./components/dashboard5.vue";
import Dashboard6 from "./components/dashboard6.vue";

export default {
  name: "Index",
  components: {
    Dashboard1,
    Dashboard2,
    Dashboard3,
    Dashboard4,
    Dashboard5,
    Dashboard6,
  },
  data() {
    return {
      // 版本号
      isAdmin: false,
      rolesKey: 't6',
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
    refRolet () {
      for (var idx in this.roles) {
        if (this.roles[idx] === 'admin') {
          this.isAdmin = true
        }
      }
      if (!this.isAdmin) {
        this.rolesKey = 't' + this.$store.state.user.dashboardFlag
      }
      // this.isAdmin = false
      // this.rolesKey = 't6'
    },
    goTarget(href) {
      window.open(href, "_blank");
    }
  },
  mounted() {
    this.refRolet()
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

