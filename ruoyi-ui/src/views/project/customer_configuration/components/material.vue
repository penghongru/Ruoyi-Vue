<template>
  <div
    class="draggable pos-r"
    @mousedown="onMouseDown"
    @mousemove="onMouseMove"
    @mouseup="onMouseUp"
    :style="getItemStyle()"
  >
    <img :src="obj.img" class="w100" draggable="false" />
    <div class="pos-a box-card-xs m-b p-0" style="width: 180px; left: 100%; top: 0; margin-left: 10px;" v-if="obj.type === 'device' && !hideBox">
      <div class="f16 b-blue c-white p-l p-t-xs p-b-xs l-h-30">{{ obj.name }}</div>
      <div class="p-10">
        进气温度：{{ obj.temperature }}℃<br />
        进气压力：{{ obj.pressure }}kPa<br />
        排气温度：{{ obj.outTemperature }}℃<br />
        排气压力：{{ obj.outPressure }}kPa<br />
        运行时间：{{ obj.runTime }}小时<br />
      </div>
    </div>
  </div>
</template>

<script>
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
    };
  },
  methods: {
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
  },
};
</script>

<style scoped>
.draggable {
  position: absolute;
  cursor: move;
}
</style>
