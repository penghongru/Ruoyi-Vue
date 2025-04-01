<template>
  <div :class="classObj" class="app-wrapper" :style="{'--current-color': theme}">
    <div v-if="device==='mobile'&&sidebar.opened" class="drawer-bg" @click="handleClickOutside"/>
    <sidebar class="sidebar-container"  :style="sidebarRouters.length > 0 ? 'width: 200px !important;' : 'width: 55px !important;'" />
    <div class="pos-a p-t p-l-xs" :style="sidebarRouters.length > 0 ? 'left: 210px;  top: 10px; z-index: 9;' : 'left: 65px;  top: 10px; z-index: 9;'">
      {{ $route.meta.title }}
    </div>
    <div :class="{hasTagsView:needTagsView}" class="main-container" :style="sidebarRouters.length > 0 ? 'margin-left: 200px;' : 'margin-left: 50px; padding-left: 10px;'">
      <div :class="{'fixed-header':fixedHeader}">
        <navbar />
        <!-- <tags-view v-if="needTagsView" /> -->
      </div>
      <app-main class="p-10" />
      <!-- <right-panel>
        <settings />
      </right-panel> -->
    </div>
  </div>
</template>

<script>
import RightPanel from '@/components/RightPanel'
import { AppMain, Navbar, Settings, Sidebar, TagsView } from './components'
import ResizeMixin from './mixin/ResizeHandler'
import { mapGetters, mapState } from 'vuex'
import variables from '@/assets/styles/variables.scss'
// import { listSystem_settle } from '@/api/system/settle'

export default {
  name: 'Layout',
  components: {
    AppMain,
    Navbar,
    RightPanel,
    Settings,
    Sidebar,
    TagsView
  },
  mixins: [ResizeMixin],
  computed: {
    ...mapState({
      theme: state => state.settings.theme,
      sideTheme: state => state.settings.sideTheme,
      sidebar: state => state.app.sidebar,
      device: state => state.app.device,
      needTagsView: state => state.settings.tagsView,
      fixedHeader: state => state.settings.fixedHeader
    }),
    ...mapGetters(["sidebarRouters"]),
    classObj() {
      if (this.device !== 'mobile') {
        this.sidebar.opened = true
      }
      return {
        hideSidebar: !this.sidebar.opened,
        openSidebar: this.sidebar.opened,
        withoutAnimation: this.sidebar.withoutAnimation,
        mobile: this.device === 'mobile'
      }
    },
    variables() {
      return variables;
    }
  },
  data () {
    return {
      settle: {}
    }
  },
  created () {
    // this.getSettle()
  },
  methods: {
    getSettle () {
      listSystem_settle({ domain: window.document.domain }).then((res) => {
        if (res.rows.length === 0) {
          listSystem_settle({ domain: 'default' }).then((res) => {
            res.rows[0].settle = JSON.parse(res.rows[0].settle)
            this.$set(this, 'settle', res.rows[0])
          })
        } else {
          res.rows[0].settle = JSON.parse(res.rows[0].settle)
          this.$set(this, 'settle', res.rows[0])
        }
      })
    },
    handleClickOutside() {
      this.$store.dispatch('app/closeSideBar', { withoutAnimation: false })
    }
  }
}
</script>

<style lang="scss" scoped>
  @import "~@/assets/styles/mixin.scss";
  @import "~@/assets/styles/variables.scss";

  .app-wrapper {
    @include clearfix;
    position: relative;
    height: 100%;
    width: 100%;

    &.mobile.openSidebar {
      position: fixed;
      top: 0;
    }
  }

  .drawer-bg {
    background: #000;
    opacity: 0.3;
    width: 100%;
    top: 0;
    height: 100%;
    position: absolute;
    z-index: 999;
  }

  .fixed-header {
    position: fixed;
    top: 0;
    right: 0;
    z-index: 9;
    width: calc(100% - #{$base-sidebar-width});
    transition: width 0.28s;
  }

  .hideSidebar .fixed-header {
    width: calc(100% - 54px);
  }

  .mobile .fixed-header {
    width: 100%;
  }
</style>
