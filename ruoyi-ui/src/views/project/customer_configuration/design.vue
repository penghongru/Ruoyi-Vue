<template>
  <div class="project-monitor-body" v-if="type === '2'">
    <div class="left">
      <div class="title p-10 b-b">
        设备列表
      </div>

      <div class="p-l p-r">
        <el-input placeholder="按编号客户名称进行搜索" v-model="queryParams.name" class="m-t" size="mini">
          <el-button @click="getDeviceList" slot="append" icon="el-icon-search"></el-button>
        </el-input>
      </div>

      <div class="project-monitor-box b-t m-t p-10" style="height: calc((100vh - 105px) / 2 - 115px) !important;">
        <div v-if="deviceLoading" style="height: 100%;" class="df-c">
          <i class="el-icon-loading" size="60"></i>
        </div>
        <div v-else>
          <el-row>
            <el-col :span="8" v-for="(device, idx) in deviceList" :key="'device-' + idx">
              <div class="t-c p-5" @click="addMaterial('home-device', device)">
                <div class="b-all p-10 def-br pointer">
                  <div :style="'width: 80%; height: 62px; background-image: url(' + getDeviceImg(device) + '); background-size: 80%; background-position: center; background-repeat: no-repeat; background-size: contain; margin: 0 auto;'">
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

      <!-- <div class="p-l p-r">
        <el-input placeholder="按编号客户名称进行搜索" v-model="queryParams.name" class="m-t" size="mini">
          <el-button @click="getDeviceList" slot="append" icon="el-icon-search"></el-button>
        </el-input>
      </div> -->

      <div class="project-monitor-box b-t p-10" style="height: 330px !important;">
        <el-row>
          <el-col :span="6" v-for="(device, idx) in homeMetadata.list" :key="'device-' + idx">
            <div class="t-c p-5" @click="addMaterial('home-device', device)">
              <div class="b-all def-br">
                <div class="pointer p-t p-l p-r">
                  <div :style="'width: 100%; height: 40px; background-image: url(' + device.url + '); background-size: contain; background-position: center; background-repeat: no-repeat;'">
                  </div>
                </div>
                <el-tooltip effect="dark" :content="device.name" placement="top">
                  <div class="f10 ws-n t-c m-b m-t-xs" style="overflow: hidden; margin-top: 3px;">
                    {{ device.name }}
                  </div>
                </el-tooltip>
              </div>
            </div>
          </el-col>
        </el-row>
      </div>
      <div class="project-monitor-box b-t">
        <el-row class="p-10">
          <el-col :span="6" v-for="(line, idx) in lineList" :key="'monitor-' + idx">
            <div class="t-c p-5" @click="addMaterial('line', line)">
              <div class="b-all p-10 def-br pointer">
                <div class="w100 df-c">
                  <div :style="'width: 30px; height: 25px; background-image: url(' + line.url + '); background-size: contain; background-position: center; background-repeat: no-repeat; '">
                  </div>
                </div>
                <div class="f11 ws-n m-t-xs">
                  {{ line.name }}
                </div>
              </div>
            </div>
          </el-col>
        </el-row>
      </div>
    </div>
    <div class="body xh-ya" id="pc-container" :style="'padding: 20px 0; background: #e8edf0;'">
      <!-- :style="'background-image: url(\'' + this.backgroundImg + '\'); background-repeat: no-repeat;'" -->
      <Preview show="home" :title="title" :background-img="backgroundImg" :metadata="metadata" :active="active" @setActive="setActive" @canvasSizeChange="handleCanvasSizeChange" />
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
  </div>
  <div class="project-monitor-body" v-else>
    <div class="left">
      <div class="title p-10 b-b">
        设备列表
      </div>

      <div class="p-l p-r">
        <el-input placeholder="按编号客户名称进行搜索" v-model="queryParams.name" class="m-t" size="mini">
          <el-button @click="getDeviceList" slot="append" icon="el-icon-search"></el-button>
        </el-input>
      </div>

      <div class="project-monitor-box b-t m-t p-10" style="height: calc((100vh - 105px) / 2 - 115px) !important;">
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

      <div class="project-monitor-box b-t p-10" style="height: 330px !important;">
        <el-row>
          <el-col :span="6" v-for="(device, idx) in homeMetadata.list" :key="'device-' + idx">
            <div class="t-c p-5" @click="addMaterial('home-device', device)">
              <div class="b-all def-br">
                <div class="pointer p-t p-l p-r">
                  <div :style="'width: 100%; height: 40px; background-image: url(' + device.url + '); background-size: contain; background-position: center; background-repeat: no-repeat;'">
                  </div>
                </div>
                <el-tooltip effect="dark" :content="device.name" placement="top">
                  <div class="f10 ws-n t-c m-b m-t-xs" style="overflow: hidden; margin-top: 3px;">
                    {{ device.name }}
                  </div>
                </el-tooltip>
              </div>
            </div>
          </el-col>
        </el-row>
      </div>

      <div class="project-monitor-box b-t">
        <el-row class="p-10">
          <el-col :span="6" v-for="(line, idx) in lineList" :key="'monitor-' + idx">
            <div class="t-c p-5" @click="addMaterial('line', line)">
              <div class="b-all p-10 def-br pointer">
                <div class="w100 df-c">
                  <div :style="'width: 30px; height: 25px; background-image: url(' + line.url + '); background-size: contain; background-position: center; background-repeat: no-repeat; '">
                  </div>
                </div>
                <div class="f11 ws-n m-t-xs">
                  {{ line.name }}
                </div>
              </div>
            </div>
          </el-col>
        </el-row>
      </div>

      <!-- <div class="title p-10 b-b b-t l-h-32">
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
      </div> -->
    </div>
    <div class="body xh-ya" id="pc-container" :style="'padding: 20px 0; background: #e8edf0;'">
      <Preview :title="title" :background-img="backgroundImg" :metadata="metadata" :active="active" @setActive="setActive" @canvasSizeChange="handleCanvasSizeChange" />
      <!-- :style="'background-image: url(\'' + this.backgroundImg + '\'); background-repeat: no-repeat;'" -->
    </div>
    <div class="right">
      <div class="title b-b">
        <el-button class="pull-right" type="primary" size="mini" @click="submitForm">保存</el-button>
        <label class="l-h-28 f14">
          组态
        </label>
      </div>
      <div class="title" v-if="metadata.list">
        <Setting v-if="metadata.list[active]" :obj="metadata.list[active]" :idx="active" @copy="copyMaterial" @remove="removeMaterial" />
        <div class="l-h-22 f12" v-else>
          <div v-if="type === '1' || type === '3'">
            <div>
              <label>
                标题
              </label>
              <div class="m-t-xs">
                <el-input v-model="metadata.title" size="mini" />
              </div>
            </div>

            <div class="m-t-lg">
              <label>
                是否显示详情
              </label>
              <div class="m-t-xs">
                <el-radio-group v-model="metadata.show_box" size="mini">
                  <el-radio-button label="true">显示</el-radio-button>
                  <el-radio-button label="false">隐藏</el-radio-button>
                </el-radio-group>
              </div>
            </div>
          </div>
        </div>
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
import { getGatewayDevices } from '@/api/business/gateway'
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
      type: null,
      backgroundImg: '',
      homeMetadata: {
        list: [
          {
            url: require('@/assets/dashboard/device/流量计.png'),
            name: '温湿度传感器'
          },
          {
            url: require('@/assets/dashboard/device/智能电表.png'),
            name: '智能电表'
          },
          {
            url: require('@/assets/dashboard/device/空压机.png'),
            name: '空压机'
          },
          {
            url: require('@/assets/dashboard/device/干燥机.png'),
            name: '干燥机'
          },
          {
            url: require('@/assets/dashboard/device/传感器1.png'),
            name: '水表'
          },
          {
            url: require('@/assets/dashboard/device/fm.png'),
            name: '流里计'
          },
          {
            url: require('@/assets/dashboard/device/储气罐.png'),
            name: '储气罐'
          },
          {
            url: require('@/assets/dashboard/device/厂房.png'),
            name: '厂房'
          },
          {
            url: require('@/assets/dashboard/device/微粒检测仪.png'),
            name: '微粒检测仪'
          },
          {
            url: require('@/assets/dashboard/device/生产车间.png'),
            name: '生产车间'
          },
          {
            url: require('@/assets/dashboard/device/洁净车间.png'),
            name: '洁净车间'
          },
          {
            url: require('@/assets/dashboard/device/办公区.png'),
            name: '办公区'
          },
          {
            url: require('@/assets/dashboard/device/生活区.png'),
            name: '生活区'
          },
          {
            url: require('@/assets/dashboard/device/外部供电.png'),
            name: '外部供电'
          },
          {
            url: require('@/assets/dashboard/device/外部供水.png'),
            name: '外部供水'
          }
        ]
      },
      lineList: [
        {
          url: require('@/assets/line/s.jpg'),
          name: '竖线',
          color: 'red',
          line: 'horizontal',
          borderStyle: 'dashed',
          size: 'thick',
          width: 12,
          height: 100
        },
        {
          url: require('@/assets/line/h.jpg'),
          name: '横线',
          color: 'red',
          line: 'vertical',
          borderStyle: 'dashed',
          size: 'thick',
          width: 100,
          height: 12
        },
        {
          url: require('@/assets/line/sz.jpg'),
          name: '上左',
          color: 'red',
          line: 'up-left',
          borderStyle: 'dashed',
          size: 'thick',
          width: 12,
          height: 12,
          v_up: 50,
          v_left: 50
        },
        {
          url: require('@/assets/line/sy.jpg'),
          name: '上右',
          color: 'red',
          line: 'up-right',
          borderStyle: 'dashed',
          size: 'thick',
          width: 12,
          height: 12,
          v_up: 50,
          v_right: 50
        },
        {
          url: require('@/assets/line/xz.jpg'),
          name: '下左',
          color: 'red',
          line: 'down-left',
          borderStyle: 'dashed',
          size: 'thick',
          width: 12,
          height: 12,
          v_down: 50,
          v_left: 50
        },
        {
          url: require('@/assets/line/xy.jpg'),
          name: '下右',
          color: 'red',
          line: 'down-right',
          borderStyle: 'dashed',
          size: 'thick',
          width: 12,
          height: 12,
          v_down: 50,
          v_right: 50
        },
        {
          url: require('@/assets/line/dot.png'),
          name: '自定义',
          color: 'red',
          line: 'dot',
          borderStyle: 'dashed',
          size: 'thick',
          width: 20,
          height: 20,
          length: 50,
          dot: 'down'
        },
      ],
      metadata: {
        show_box: false,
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
      deviceCustomerId: null,
      gatewayCode: null,
      deviceLoading: false,
      deviceList: [],
      monitorLoading: false,
      materialList: [],
    };
  },
  created() {
    const id = this.$route.params && this.$route.params.id
    if (id !== ':id') {
      this.id = id
      this.getCustomer_configuration(id)
    }
    this.getMaterialList()

    console.log('--')
    window.addEventListener('keydown', this.handleGlobalKey)
  },
  beforeDestroy() {
    window.removeEventListener('keydown', this.handleGlobalKey)
  },
  methods: {
    handleGlobalKey(e) {
      if (this.metadata.list[this.active]) {
        switch (e.key) {
          case 'ArrowDown':
            this.metadata.list[this.active].top += 1
            break;
          case 'ArrowUp':
            this.metadata.list[this.active].top -= 1
            break;
          case 'ArrowLeft':
            this.metadata.list[this.active].left -= 1
            break;
          case 'ArrowRight':
            this.metadata.list[this.active].left += 1
            break;
        }
      }
    },
    getDeviceImg (device) {
      switch (device.flag) {
        case '空压机':
          return require('@/assets/dashboard/device2/7.png')
        case '干燥机':
          if (device.name.indexOf('干燥机') > 0) {
          return require('@/assets/dashboard/device2/12.png')
          } else if (device.name.indexOf('一体机') > 0) {
          return require('@/assets/dashboard/device2/10.png')
          } else {
          return require('@/assets/dashboard/device2/1.png')
          }
        case '传感器':
          if (device.name.indexOf('流量计') > 0) {
            return require('@/assets/dashboard/device2/6.png')
          } else if (device.name.indexOf('水表') > 0) {
            return require('@/assets/dashboard/device2/2.png')
          } else if (device.name.indexOf('电表') > 0) {
            return require('@/assets/dashboard/device2/8.png')
          } else if (device.name.indexOf('露点') > 0) {
            return require('@/assets/dashboard/device2/9.png')
          } else if (device.name.indexOf('压力') > 0) {
            return require('@/assets/dashboard/device2/3.png')
          } else {
            return require('@/assets/dashboard/device2/5.png')
          }
      }
    },
    getDeviceList () {
      this.active = null;

      // 如果是安卓大屏(type='3')且有网关编码,则根据网关获取设备列表
      if (this.type === '3' && this.gatewayCode) {
        this.deviceLoading = true;
        getGatewayDevices(this.gatewayCode).then(response => {
          if (response.rows && response.rows.length > 0) {
            this.deviceList = response.rows;
          } else {
            // 网关下没有设备
            this.$message.warning('网关下无设备,请前往网关管理关联设备');
            this.deviceList = [];
          }
          this.deviceLoading = false;
        }).catch(error => {
          // 网关不存在或查询失败
          this.$message.error('网关不存在,请检查网关编码');
          this.deviceList = [];
          this.deviceLoading = false;
        });
      } else if (this.type === '3' && !this.gatewayCode) {
        // 安卓大屏但没有网关编码
        this.$message.warning('请先绑定网关');
        this.deviceList = [];
      } else {
        // 其他类型,按原来的逻辑获取设备列表
        var queryParams = {}
        queryParams.pageNum = 1;
        queryParams.pageSize = 500;
        queryParams.delFlag = 0;
        queryParams.name = this.queryParams.name
        queryParams.customerId = this.deviceCustomerId
        this.deviceLoading = true;
        listMonitorDevice(queryParams).then(response => {
          this.deviceList = response.rows;
          this.deviceLoading = false;
        })
      }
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
      if (this.type === '2') {
        item.width = 50
        item.height = 50
      } else {
        item.width = 100
        item.height = 100
      }
      if (type === 'line') {
        item.width = 8
        item.height = 8
      }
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
        // if (material.img) {
        //   item.img = this.baseUrl + material.img
        // } else {
        // }
        item.productId = material.productId
        item.img = this.getDeviceImg(material)
      }
      if (material.url) {
        item.img = material.url
      }
      this.metadata.list.push(item)
      console.log(this.metadata.list)
    },
    handleCanvasSizeChange(canvasSize) {
      // 保存画布尺寸到metadata
      this.$set(this.metadata, 'canvas_width', canvasSize.width)
      this.$set(this.metadata, 'canvas_height', canvasSize.height)
      this.$set(this.metadata, 'canvas_name', canvasSize.name)
      console.log('📐 画布尺寸已更新:', canvasSize.width, 'x', canvasSize.height, '(' + canvasSize.name + ')')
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

            // 如果metadata中没有画布尺寸信息，使用默认值（18.5英寸）
            if (!this.metadata.canvas_width || !this.metadata.canvas_height) {
              this.$set(this.metadata, 'canvas_width', 1366)
              this.$set(this.metadata, 'canvas_height', 768)
              this.$set(this.metadata, 'canvas_name', '18.5英寸')
              console.log('⚠️ 组态未保存画布尺寸，使用默认值: 1366x768')
            } else {
              console.log('📐 组态已保存画布尺寸:', this.metadata.canvas_width, 'x', this.metadata.canvas_height)
            }
          }
          this.type = response.data.type
          this.deviceCustomerId = response.data.deviceCustomerId
          this.gatewayCode = response.data.gatewayCode
          this.getDeviceList()
        } catch (error) {
          this.metadata = {
            list: [],
            canvas_width: 1366,
            canvas_height: 768,
            canvas_name: '18.5英寸'
          };
        }
      });
    }
  }
}
</script>
