<template>
  <div class="w100" style="height: 220px; margin-top: -10px;">
    <el-carousel height="215px" :interval="5000" arrow="always">
      <el-carousel-item v-for="item in list" :key="item.id" style="height: 210px; overflow: hidden;">
        <!-- <div style="height: 188px;" class="df-c t-c">
          <div v-for="(device, idx) in item.metadata.list" v-if="device.type === 'device'" :key="'device-' + idx" class="m-l m-r">
            <img :src="device.img" style="height: 120px;" />
            <div class="f12 b-blue c-white p-5">{{ device.name }}</div>
          </div>
        </div> -->
        
        <div @click="handleClick(item)">
          <Preview :metadata="item.metadata" type="2" show="home" :background-img="bgNone" :is-show="true" :hide-box="true" />
        </div>
      </el-carousel-item>
    </el-carousel>
  </div>
</template>

<script setup>
  import { listCustomer_configuration } from "@/api/project/customer_configuration";
  import Preview from '../project/customer_configuration/components/preview.vue';
  import BgNone from '@/assets/images/bg-n.png'

  export default {
    name: "Customer_configuration",
    components: {
      Preview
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
    data() {
      return {
        bgNone: BgNone,
        list: []
      }
    },
    methods: {
      handleClick (item) {
        if (item.jumpConfigurationId) {
          this.$router.push({
            path: '/project_monitor/customer_configuration/info/' + item.jumpConfigurationId
          })
        }
      },
      init() {
        listCustomer_configuration({ type: 2 }).then((res) => {
          for (var idx in res.rows) {
            res.rows[idx].metadata = JSON.parse(res.rows[idx].metadata)
          }
          this.list = res.rows
          // this.list = [res.rows[0]]
        });
      }
    },
    mounted() {
      this.init();
    }
  }
</script>

<style scoped>
</style>