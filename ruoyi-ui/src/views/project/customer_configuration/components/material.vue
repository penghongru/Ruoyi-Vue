<template>
  <div
    class="draggable"
    @mousedown="onMouseDown"
    @mousemove="onMouseMove"
    @mouseup="onMouseUp"
    :style="getItemStyle()"
  >
    <img :src="baseUrl + obj.img" class="w100" draggable="false" />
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
    }
  },
  data() {
    return {
      isDragging: false,
      offsetX: 0,
      offsetY: 0,
      left: 0,
      top: 0,
      baseUrl: process.env.VUE_APP_BASE_API,
    };
  },
  methods: {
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
