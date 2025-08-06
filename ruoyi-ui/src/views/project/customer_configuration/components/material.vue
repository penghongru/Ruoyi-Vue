<template>
  <div
    class="draggable pos-r"
    @mousedown="onMouseDown"
    @mousemove="onMouseMove"
    @mouseup="onMouseUp"
    :style="getItemStyle()"
  >
    <template v-if="hideBox">
      <div v-if="isLine()" :style="getLineStyle()"></div>
      <img v-else :src="getImg()" class="w100" draggable="false" />
    </template>
    <template v-else>
      <img :src="obj.img" class="w100" draggable="false" />
    </template>
    <div class="pos-a box-card-xs m-b p-0" :style="obj.position === '右' ? 'width: 180px; left: 100%; top: 0; margin-left: 10px;' : 'width: 180px; left: -190px; top: 0; margin-right: 10px;'" v-if="obj.type === 'device' && !hideBox">
      <div class="f16 b-blue c-white p-l p-t-xs p-b-xs l-h-30">{{ obj.name }}</div>
      <div class="p-10">
        <div v-for="(item, idx) in propertiesList" :key="'properties-' + idx">
          {{ item.name }}：
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { getProduct } from "@/api/business/product";

export default {
  props: {
    obj: {
      type: Object,
      required: true,
    },
    idx: {
      type: Number,
      required: true,
    },
    isShow: {
      type: Boolean,
      default: false
    },
    hideBox: {
      type: Boolean,
      default: false
    }
  },
  data() {
    return {
      isDragging: false,
      offsetX: 0,
      offsetY: 0,
      left: 0,
      top: 0,
      propertiesList: []
    };
  },
  methods: {
    getLineStyle () {
      var style = {}
      if (this.obj.type === 'material') {
        if (this.obj.name.indexOf('横直') >= 0 || this.obj.name.indexOf('横直管带接头') >= 0) {
          style.width = '100%'
          style.height = '100%'
          style['background-image'] = `url('${require('@/assets/dashboard/device/lx-h.png')}')`
          style['background-size'] = '25%'
          style['background-repeat'] = 'repeat-x'
          style['background-position'] = 'center'
        } else if (this.obj.name.indexOf('直管道') >= 0 || this.obj.name.indexOf('无端口直管道') >= 0) {
          style.width = '100%'
          style.height = '60%'
          style['background-image'] = `url('${require('@/assets/dashboard/device/lx-s.png')}')`
          style['background-size'] = '35%'
          style['background-repeat'] = 'repeat-y'
          style['background-position'] = 'center'
        } else if (this.obj.name.indexOf('阀门管道') >= 0) {
          style.width = '100%'
          style.height = '100%'
          style['background-image'] = `url('${require('@/assets/dashboard/device/fm.png')}')`
          style['background-size'] = '50%'
          style['background-repeat'] = 'no-repeat'
          style['background-position'] = '50% 40%'
        } else {
          console.log(this.obj.name)
        }
      }
      return style
    },
    isLine () {
      if (this.obj.type === 'material') {
        if (this.obj.name.indexOf('横直') >= 0) {
          return true
        }
        if (this.obj.name.indexOf('直管道') >= 0) {
          return true
        }
        return true
      }
      return false
    },
    getImg () {
      console.log(this.obj.type)
      if (this.obj.type === 'material') {
        return this.obj.img
      } else {
        if (this.obj.flag === '传感器') {
          if (this.obj.name.indexOf('流量计') > 0) {
            return require('@/assets/dashboard/device/流量计.png')
          } else {
            return require('@/assets/dashboard/device/智能电表.png')
          }
        }
        return require('@/assets/dashboard/device/' + this.obj.flag + '.png')
      }
    },
    getItemStyle () {
      var style = {}
      style.position = 'absolute'
      if (this.hideBox) {
        style.top = (this.obj.top * 0.5) + 'px'
      } else {
        style.top = this.obj.top + 'px'
      }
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
      if (!this.isShow) {
        this.isDragging = true;
        this.offsetX = event.clientX * 2 - this.obj.left;
        this.offsetY = event.clientY * 2 - this.obj.top;
        this.$emit('setActive', this.idx)
      }
    },
    onMouseMove(event) {
      if (!this.isShow) {
        if (this.isDragging) {
          this.obj.left = event.clientX * 2 - this.offsetX;
          this.obj.top = event.clientY * 2 - this.offsetY;
        }
      }
    },
    onMouseUp() {
      if (!this.isShow) {
        this.isDragging = false;
      }
    },
    getProduct () {
      if (this.obj.productId) {
        getProduct(this.obj.productId).then(response => {
          console.log(response.data)
          this.propertiesList = []
          for (var idx in response.data.properties) {
            if (response.data.properties[idx].isGroup === '1') {
              this.propertiesList.push(response.data.properties[idx])
            }
          }
        })
      }
    }
  },
  mounted () {
    this.getProduct()
  }
};
</script>

<style scoped>
.draggable {
  position: absolute;
  cursor: move;
}
</style>
