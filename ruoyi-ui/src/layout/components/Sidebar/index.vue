<template>
    <div :class="{'has-logo':showLogo}" :style="{ backgroundColor: settings.sideTheme === 'theme-dark' ? variables.menuBackground : variables.menuLightBackground }">
        <!-- <logo v-if="showLogo" :collapse="isCollapse" /> -->

        <div style="display: flex;">
          <main-menu id="main-menu" class="main-menu" :processing-total="processingTotal" :sequence-apply-total="sequenceApplyTotal" />

          <div class="sidebar-box">
            <el-scrollbar :class="settings.sideTheme" wrap-class="scrollbar-wrapper">22
              <el-menu
                  :default-active="activeMenu"
                  :collapse="isCollapse"
                  :background-color="settings.sideTheme === 'theme-dark' ? variables.menuBackground : variables.menuLightBackground"
                  :text-color="settings.sideTheme === 'theme-dark' ? variables.menuColor : variables.menuLightColor"
                  :unique-opened="true"
                  :active-text-color="settings.theme"
                  :collapse-transition="false"
                  mode="vertical"
              >
                  <sidebar-item
                      v-for="(route, index) in sidebarRouters"
                      :key="route.path  + index"
                      :item="route"
                      :base-path="route.path"
                      :processing-total="processingTotal"
                      :sequence-apply-total="sequenceApplyTotal"
                  />
              </el-menu>
            </el-scrollbar>
          </div>
        </div>
    </div>
</template>

<script>
import { mapGetters, mapState } from "vuex";
import Logo from "./Logo";
import MainMenu from '@/components/MainMenu'
import SidebarItem from "./SidebarItem";
import variables from "@/assets/styles/variables.scss";
import { listPendingTenantApprovalOrder } from "@/api/basic/tenantApprovalOrder";
import { listSequence_apply } from "@/api/business/sequence_apply";

export default {
    components: { SidebarItem, Logo, MainMenu },
    data () {
        return {
            processingTotal: 0,
            sequenceApplyTotal: 0
        }
    },
    computed: {
        ...mapState(["settings"]),
        ...mapGetters(["sidebarRouters", "sidebar"]),
        activeMenu() {
            const route = this.$route;
            const { meta, path } = route;
            // if set path, the sidebar will highlight the path you set
            if (meta.activeMenu) {
                return meta.activeMenu;
            }
            return path;
        },
        showLogo() {
            return this.$store.state.settings.sidebarLogo;
        },
        variables() {
            return variables;
        },
        isCollapse() {
            return !this.sidebar.opened;
        }
    },
    methods: {
        /** 查询我的待审批租户审批单数量 */
        getList() {
            listPendingTenantApprovalOrder().then(response => {
                this.processingTotal = response.total;
            });
            listSequence_apply({ status: '0' }).then(response => {
                this.sequenceApplyTotal = response.total;
            });
        },
    },
    created() {
        this.getList();
        // 监听审批单更新事件
        this.$bus.$on('updateTenantApprovalBadge', this.getList);
    },
    beforeDestroy() {
        // 移除事件监听
        this.$bus.$off('updateTenantApprovalBadge', this.getList);
    },
};
</script>
