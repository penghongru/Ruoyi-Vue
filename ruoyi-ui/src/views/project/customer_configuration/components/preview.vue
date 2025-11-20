<template>
  <div class="pos-r">
    <div v-if="!isShow">
      <div v-if="show === 'project'">
        <div class="f12 t-c m-b">
          <el-select v-model="nowPc" style="width: 220px;" size="small" @change="getPcSize" class="t-l">
            <el-option v-for="(pc, idx) in pcModel" :value="idx" :label="pc.name + '(' + pc.width + ' x ' + pc.height + ')'" :key="idx">{{ pc.name }} ({{ pc.width }} x {{ pc.height }})</el-option>
          </el-select>

          <el-button type="primary" class="m-l" size="small" @click="setActive(null)">设置组态界面</el-button>
        </div>

        <div class="pos-r b-white" :style="' margin: 0 auto; border-radius: 0 0 5px 5px; overflow: hidden;' + pageStyle">
          <div class="p-t-xs p-b-xs kk-simulator-top">
            <div class="kk-title16">
              <i class="el-icon-close pull-left m-t-xs m-l"></i>
              <i class="el-icon-more pull-right m-t-xs m-r"></i>
              {{ title }}
            </div>
          </div>
          <div class="kk-simulator-body">
            <div class="pos-r wh-100">
              <div style="width: 200%; height: 200%; transform: scale(0.5); position: absolute; left: -50%; bottom: -50%;">
                <div :style="'position: relative; width: 100%; height: 100%; background-image: url(\'' + backgroundImg + '\'); background-repeat: no-repeat; background-size: 100%;'">
                  <Material :obj="item" :idx="idx" v-for="(item, idx) in metadata.list" :key="idx" @setActive="setActive" :class="active === idx ? 'b-all' : 'material-item'" />
                  <div v-if="metadata.show_box === 'true'" class="pos-a" style="top: 100px; right: 10px; height: calc(100% - 150px); padding: 10px; background-color: rgb(0 35 115 / 70%); width: 480px;">
                    <ShowBox />
                  </div>
                  <div class="t-c" style="position: absolute; top: 10px; left: 0px; width: 100%; font-size: 46px; color: #fff; font-weight: 500;">
                    {{ metadata.title }}
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
      <div v-else class="p-l p-r">
        <div class="dashboard-div pos-r" style="width: 75%; height: 240px; margin: auto;">
          <div class="dashboard-div-title">
            系统流程图
          </div>

          <div :style="'position: relative; width: 100%; height: 100%; background-repeat: no-repeat; background-size: 100%;'">
            <Material :obj="item" :show="show" :idx="idx" v-for="(item, idx) in metadata.list" :key="idx" @setActive="setActive" />
          </div>
        </div>
      </div>
    </div>
    <div v-else :style="styleStr">
      <div :style="'position: relative; width: 100%; height: 100%; background-image: url(\'' + backgroundImg + '\'); background-repeat: no-repeat; background-size: cover; background-position: top center;'">
        <Material :obj="item" :show="show" :idx="idx" v-for="(item, idx) in metadata.list" :key="idx" class="material-item" :is-show="isShow" :hide-box="hideBox" />
        <div v-if="metadata.show_box === 'true'" class="pos-a" style="top: 100px; right: 10px; height: calc(100% - 150px); padding: 10px; background-color: rgb(0 35 115 / 70%); width: 480px;">
          <ShowBox :list="metadata.list" @upRefTime="upRefTime" />
        </div>
        <div v-if="type === '1' && !hideRefTime" class="t-c" :style="'position: absolute; top: 10px; left: 10px; font-size: 14px; color: ' + refTimeColor + ';'">
          刷新时间：{{ refTime }}
        </div>
        <div class="t-c" style="position: absolute; top: 10px; left: 0px; width: 100%; font-size: 42px; color: #fff; font-weight: 500;">
          {{ metadata.title }}
        </div>
      </div>
    </div>
  </div>
</template>
<script>
import { pcModel } from '@/utils/enumeration.js'
import Material from './material.vue'
import ShowBox from './showBox.vue'

export default {
  components: {
    Material,
    ShowBox
  },
  props: {
    title: {
      type: String,
    },
    type: {
      type: String,
      default: '1'
    },
    show: {
      type: String,
      default: 'project'
    },
    backgroundImg: {
      type: String,
    },
    metadata: {
      type: Object,
      required: true,
    },
    active: {
      type: Number
    },
    isShow: {
      type: Boolean,
      default: false
    },
    isShow: {
      type: Boolean,
      default: false
    },
    hideBox: {
      type: Boolean,
      default: false
    },
    styleStr: {
      type: String,
      default: 'position: fixed; width: 100vw; height: 100vh; left: 0; top: 0; z-index: 9999;'
    },
    refTimeColor: {
      type: String,
      default: '#fff'
    },
    hideRefTime: {
      type: Boolean,
      default: false
    },
    // ⭐ 新增：内层内容的缩放比例（用于APP端适配）
    contentScale: {
      type: Number,
      default: 1
    }
  },
  data() {
    return {
      nowPc: 0,
      pcModel: pcModel(),
      refTime: '',
      pageStyle: ''
    };
  },
  created() {
    this.initCanvasSize()
    this.getPcSize()
    this.upRefTime()
  },
  mounted() {
    this.upRefTime()
  },
  watch: {
    metadata: {
      handler(newVal) {
        this.upRefTime()
        // 当metadata变化时，检查是否需要更新画布尺寸选择
        if (newVal.canvas_width && newVal.canvas_height) {
          this.initCanvasSize()
        }
      },
      deep: true
    }
  },
  methods: {
    initCanvasSize() {
      // 从metadata中读取画布尺寸，自动选择对应的画布选项
      if (this.metadata.canvas_width && this.metadata.canvas_height) {
        const targetWidth = parseInt(this.metadata.canvas_width)
        const targetHeight = parseInt(this.metadata.canvas_height)

        // 在pcModel中查找匹配的画布尺寸
        const index = this.pcModel.findIndex(pc =>
          pc.width === targetWidth && pc.height === targetHeight
        )

        if (index !== -1) {
          this.nowPc = index
          console.log('📐 自动选择画布:', this.pcModel[index].name, targetWidth + 'x' + targetHeight)

          // 重要：调用getPcSize()来实际更新画布显示尺寸
          this.$nextTick(() => {
            this.getPcSize()
          })
        } else {
          console.log('⚠️ 未找到匹配的画布尺寸:', targetWidth + 'x' + targetHeight)
        }
      }
    },
    upRefTime () {
      this.refTime = new Date().toLocaleString()
    },
    setActive (idx) {
      this.$emit('setActive', idx)
    },
    getPcSize () {
      if (this.isShow) {
        return
      }

      this.$nextTick(() => {
        if (!this.pcModel[this.nowPc]) {
          this.pageStyle = 'width: 1366px; height: 768px;'
        }
        var nowPc = this.pcModel[this.nowPc]

        // 通知父组件画布尺寸已改变
        this.$emit('canvasSizeChange', {
          width: nowPc.width,
          height: nowPc.height,
          name: nowPc.name
        })

        var pcWidth = document.getElementById('pc-container').clientWidth
        if (pcWidth > nowPc.width + 20) {
          this.pageStyle = 'width: ' + nowPc.width + 'px; height: ' + nowPc.height + 'px;'
        } else {
          var width = pcWidth - 20
          var height = nowPc.height / (nowPc.width / width)
          this.pageStyle = 'width: ' + width + 'px; height: ' + height + 'px;'
        }
      })
    },
    getItemStyle () {
      var style = {}
      style.position = 'absolute'
      style.top = this.obj.top + 'px'
      style.left = this.obj.left + 'px'
      style.width = this.obj.width + 'px'
      style.height = this.obj.height + 'px'
      style.transform = 'rotate(' + this.obj.rotate + 'deg)'
      if (this.isDragging) {
        style.zIndex = 9999
      } else {
        style.zIndex = this.obj.zIndex
      }
      return style
    },
    onMouseDown(event) {
      this.isDragging = true;
      this.offsetX = event.clientX - this.obj.left;
      this.offsetY = event.clientY - this.obj.top;
      this.$emit('setActive', this.idx)
    },
    onMouseMove(event) {
      if (this.isDragging) {
        this.obj.left = event.clientX - this.offsetX;
        this.obj.top = event.clientY - this.offsetY;
      }
    },
    onMouseUp() {
      this.isDragging = false;
    },
  },
};
</script>

<style scoped>
.draggable {
  position: absolute;
  cursor: move;
}
</style>
