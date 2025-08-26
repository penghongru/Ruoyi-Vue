<template>
  <div class="project-monitor-body">
    <div class="left">
      <div class="title p-10 b-b">
        设备列表
      </div>

      <div class="p-l p-r">
        <el-input placeholder="按编号客户名称进行搜索" v-model="queryParams.name" class="m-t" size="mini">
          <el-button @click="getDeviceList" slot="append" icon="el-icon-search"></el-button>
        </el-input>
      </div>
      
      <div class="project-monitor-box b-t m-t p-10">
        <div v-if="deviceLoading" style="height: 100%;" class="df-c">
          <i class="el-icon-loading" size="60"></i>
        </div>
        <div v-else>
          <el-row>
            <el-col :span="8" v-for="(device, idx) in deviceList" :key="'device-' + idx">
              <div class="t-c p-5" @click="addMaterial('device', device)">
                <div class="b-all p-10 def-br pointer">
                  <div :style="'width: 100%; height: 66px; background-image: url(' + getDeviceImg(device) + '); background-size: 80%; background-position: center; background-repeat: no-repeat;'">
                  </div>
                  <el-tooltip effect="dark" :content="device.name" placement="top">
                    <div class="f11 ws-n t-c" style="overflow: hidden;">
                      {{ device.name }}
                    </div>
                  </el-tooltip>
                  <el-tooltip effect="dark" :content="device.customerName" placement="top">
                    <div class="f11 ws-n t-c" style="overflow: hidden;">
                      {{ device.customerName }}
                    </div>
                  </el-tooltip>
                  <el-tooltip effect="dark" :content="device.code" placement="top">
                    <div class="f11 ws-n t-c" style="overflow: hidden;">
                      {{ device.code }}
                    </div>
                  </el-tooltip>
                </div>
              </div>
            </el-col>
          </el-row>
          <el-empty v-if="deviceList.length === 0" description="暂无设备" :image-size="160"></el-empty>
        </div>
      </div>
      <div class="title p-10 b-b b-t l-h-32">
        <el-button icon="el-icon-plus" circle type="primary" size="small" @click="handleAdd" class="pull-right"></el-button>
        素材管理
      </div>
      <div class="project-monitor-box">
        <div v-if="monitorLoading" style="height: 100%;" class="df-c">
          <i class="el-icon-loading" size="60"></i>
        </div>
        <div v-else>
          <el-row class="p-10">
            <el-col :span="8" v-for="(monitor, idx) in materialList" :key="'monitor-' + idx">
              <div class="t-c p-5" @click="addMaterial('material', monitor)">
                <div class="b-all p-10 def-br pointer">
                  <img :src="baseUrl + monitor.img" class="w100" draggable="false" />
                  <div class="f11 ws-n">
                    {{ monitor.name }}
                  </div>
                </div>
              </div>
            </el-col>
          </el-row>
          <el-empty v-if="materialList.length === 0" description="暂无素材" :image-size="160"></el-empty>
        </div>
      </div>
    </div>
    <div class="body xh-ya" id="pc-container" :style="'padding: 20px 0; background: #e8edf0;'">
      <!-- :style="'background-image: url(\'' + this.backgroundImg + '\'); background-repeat: no-repeat;'" -->
      <Preview :title="title" :background-img="backgroundImg" :metadata="metadata" :active="active" @setActive="setActive" />
    </div>
    <div class="right">
      <div class="title b-b">
        <el-button class="pull-right" type="primary" size="mini" @click="submitForm">保存</el-button>
        <label class="l-h-28 f14">
          组态
        </label>
      </div>

      <div class="title" v-if="metadata.list && metadata.list[active]">
        <Setting :obj="metadata.list[active]" :idx="active" @copy="copyMaterial" @remove="removeMaterial" />
      </div>
    </div>


    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="23">
            <el-form-item label="素材名称" prop="name">
              <el-input v-model="form.name" placeholder="请输入素材名称" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="素材图片" prop="img">
              <image-upload v-model="form.img"/>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitMaterialForm">确 定</el-button>
        <el-button @click="cancel" class="m-r">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>
<script>
import { getCustomer_configuration, updateCustomer_configuration } from "@/api/project/customer_configuration";
import { listMonitorDevice } from '@/api/business/device'
import { listMaterial, addMaterial } from "@/api/business/material";
import Preview from './components/preview.vue'
import Setting from './components/setting.vue'

export default {
  name: 'Design',
  components: {
    Preview,
    Setting
  },
  data() {
    return {
      id: null,
      active: null,
      title: '',
      backgroundImg: '',
      metadata: {
        list: []
      },
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      form: {},
      // 表单校验
      rules: {
      },
      baseUrl: process.env.VUE_APP_BASE_API,
      queryParams: {
        name: ''
      },
      deviceLoading: false,
      deviceList: [],
      monitorLoading: false,
      materialList: [],
    };
  },
  created() {
    const id = this.$route.params && this.$route.params.id
    if (id) {
      this.id = id
      this.getCustomer_configuration(id)
    }
    this.getDeviceList()
    this.getMaterialList()
  },
  methods: {
    getDeviceImg (device) {
      switch (device.flag) {
        case '空压机':
          return require('@/assets/images/compressor.png')
        case '干燥机':
          if (device.name.indexOf('干燥机') > 0) {
            return require('@/assets/images/drying-1.png')
          } else if (device.name.indexOf('一体机') > 0) {
            return require('@/assets/images/drying-2.png')
          } else {
            return require('@/assets/images/drying-3.png')
          }
        case '传感器':
          if (device.name.indexOf('流量计') > 0) {
            return require('@/assets/images/sensor-1.png')
          } else if (device.name.indexOf('水表') > 0) {
            return require('@/assets/images/sensor-3.png')
          } else if (device.name.indexOf('露点') > 0) {
            return require('@/assets/images/sensor-4.png')
          } else if (device.name.indexOf('压力') > 0) {
            return require('@/assets/images/sensor-5.png')
          } else {
            return require('@/assets/images/sensor-2.png')
          }
      }
    },
    getDeviceList () {
      this.active = null;
      var queryParams = {}
      queryParams.pageNum = 1;
      queryParams.pageSize = 500;
      queryParams.delFlag = 0;
      queryParams.name = this.queryParams.name
      this.deviceLoading = true;
      listMonitorDevice(queryParams).then(response => {
        this.deviceList = response.rows;
        this.deviceLoading = false;
      })
    },
    getMaterialList() {
      this.monitorLoading = true;
      listMaterial({ pageSize: 500 }).then(response => {
        this.materialList = response.rows;
        this.monitorLoading = false;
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
        img: null,
        status: null,
        delFlag: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      };
      this.resetForm("form");
    },
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加组态素材管理";
    },
    submitMaterialForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateMaterial(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getMaterialList();
            });
          } else {
            addMaterial(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getMaterialList();
            });
          }
        }
      });
    },
    
    setActive (idx) {
      this.active = idx
    },
    startDrag(event) {
      this.dragging = true;
      this.startX = event.clientX - this.x;
      this.startY = event.clientY - this.y;
    },
    stopDrag() {
      this.dragging = false;
    },
    drag(event) {
      if (this.dragging) {
        this.x = event.clientX - this.startX;
        this.y = event.clientY - this.startY;
      }
    },
    getItemStyle (item) {
      var style = {}
      // style.position = 'absolute'
      style.top = item.top + 'px'
      style.left = item.left + 'px'
      style.width = item.width + 'px'
      style.height = item.height + 'px'
      style.transform = 'rotate(' + item.rotate + 'deg)'
      style.zIndex = item.zIndex
      return style
    },
    copyMaterial (obj) {
      var item = JSON.parse(JSON.stringify(obj))
      item.top = item.top + 10
      item.left = item.left + 10
      this.metadata.list.push(item)
      this.active = this.metadata.list.length - 1
    },
    removeMaterial (idx) {
      console.log(idx)
      this.metadata.list.splice(idx, 1)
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
      item.position = '右'
      for (var key in material)  {
        item[key] = material[key]
      }
      if (type === 'device') {
        item.productId = material.productId
        item.img = this.getDeviceImg(material)
      } else {
        item.img = this.baseUrl + material.img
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
          this.title = response.data.name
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