<template>
  <div class="project-monitor-body">
    <div class="left">
      <div class="title p-10 b-b">
        设备列表
      </div>
      <div class="project-monitor-box">
        <el-row>
          <el-col :span="24">
          </el-col>
        </el-row>

        <el-empty description="暂无设备" :image-size="160"></el-empty>
      </div>
      <div class="title p-10 b-b l-h-32">
        <el-button icon="el-icon-plus" circle type="primary" size="small" @click="addMaterial" class="pull-right"></el-button>

        素材管理
      </div>
      <div class="project-monitor-box">
        <el-row class="p-10">
          <el-col :span="8" v-for="(monitor, idx) in monitorList" :key="'monitor-' + idx">
            <div class="t-c p-10" @click="addMaterial('monitor', monitor)">
              <div class="b-all p-10 def-br pointer">
                <img :src="monitor.img" class="w100" />
                <div class="f12">
                  {{ monitor.name }}
                </div>
              </div>
            </div>
          </el-col>
        </el-row>
      </div>
    </div>
    <div class="body" :style="'background-image: url(\'' + this.backgroundImg + '\'); background-repeat: no-repeat;'">
      <div v-for="(item, idx) in metadata.list" :key="idx" :style="getItemStyle(item)">
        <img :src="item.img" class="w100" />
      </div>

    </div>
    <div class="right">
      <div class="title b-b">
        <el-button class="pull-right" type="primary" size="mini" @click="submitForm">保存</el-button>
        <label class="l-h-28 f14">
          组态
        </label>
      </div>

      <div class="m-t">

      </div>
    </div>
  </div>
</template>
<script>
import { getCustomer_configuration, updateCustomer_configuration } from "@/api/project/customer_configuration";

export default {
  name: 'Design',
  data() {
    return {
      id: null,
      backgroundImg: '',
      metadata: {
        list: []
      },
      monitorList: [
        {
          name: '直角弯管',
          img: 'https://bitemaniot.obs.cn-south-1.myhuaweicloud.com/1693813839147_44172.png'
        },
        {
          name: '直管道',
          img: 'https://bitemaniot.obs.cn-south-1.myhuaweicloud.com/1693813818879_44679.png'
        }
      ],
    };
  },
  created() {
    const id = this.$route.params && this.$route.params.id
    if (id) {
      this.id = id
      this.getCustomer_configuration(id)
    }
  },
  methods: {
    getItemStyle (item) {
      var style = {}
      style.position = 'absolute'
      style.top = item.top + 'px'
      style.left = item.left + 'px'
      style.width = item.width + 'px'
      style.height = item.height + 'px'
      style.transform = 'rotate(' + item.rotate + 'deg)'
      style.zIndex = item.zIndex
      return style
    },
    addMaterial (type, material) {
      if (!this.metadata.list) {
        this.$set(this.metadata, 'list', [])
      }

      var item = {}
      item.type = type
      item.top = 0
      item.left = 0
      item.width = 100
      item.height = 100
      item.rotate = 0
      item.zIndex = 1
      for (var key in material)  {
        item[key] = material[key]
      }
      this.metadata.list.push(item)
      console.log(this.metadata.list)
    },
    submitForm() {
      updateCustomer_configuration({id: this.id, metadata: JSON.stringify(this.metadata)}).then(response => {
        this.$modal.msgSuccess("保存成功");
        // this.getList();
      });
    },
    getCustomer_configuration (id) {
      getCustomer_configuration(id).then(response => {
        try {
          this.backgroundImg = process.env.VUE_APP_BASE_API + response.data.backgroundImg
          if (response.data.metadata) {
            this.metadata = JSON.parse(response.data.metadata)
          }
        } catch (error) {
          this.metadata = {
            list: []
          };
        }
      });
    }
  }
}
</script>