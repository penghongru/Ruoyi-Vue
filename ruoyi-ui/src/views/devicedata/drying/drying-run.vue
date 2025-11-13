<template>
  <div style="width: 75%; border-radius: 4px; height: 100%; background-color: #aee4ff; overflow: hidden;" class="pos-r">
    <!-- 背景图ref保持不变 -->
    <div 
      class="pos-a" 
      :style="`width: 100%; height: 100%; background-image: url(${dryingBg});`" 
      v-if="isBg"
      ref="background"
    ></div>
    <div style="display: grid;" ref="imageContainer">
      <img 
        src="@/assets/images/drying-run.png" 
        style="height: 100%;" 
        :class="{'x-axis': isMovingUp, 'x-axis-reverse': !isMovingUp}" 
      />
      <img 
        src="@/assets/images/drying-run.png" 
        style="height: 100%;" 
        :class="{'x-axis': isMovingUp, 'x-axis-reverse': !isMovingUp, 'm-t': true}" 
      />
    </div>
  </div>
</template>

<script>
import dryingBg from '@/assets/images/drying-bg.png'

export default {
  name: 'DryingRun',
  props: {
    isBg: {
      type: Boolean,
      default: false
    },
    initialDirectionUp: {
      type: Boolean,
      default: true
    },
    maxTop: {
      type: Number,
      default: -500 // 视觉向上最大移动距离（实际Y轴负值）
    },
    maxBottom: {
      type: Number,
      default: 500 // 视觉向下最大移动距离（实际Y轴正值）
    },
    bgSpeedRatio: {
      type: Number,
      default: 0.5 // 背景移动速度比例（0-1）
    }
  },
  data() {
    return {
      dryingBg: dryingBg,
      translateDistance: 0, // 图片位移距离
      moveTimer: null,
      speed: 0.5, // 图片移动速度
      isMovingUp: this.initialDirectionUp // 控制视觉方向
    }
  },
  methods: {
    startMoving() {
      this.stopMoving()
      
      this.moveTimer = setInterval(() => {
        // 图片位移逻辑保持不变
        if (this.isMovingUp) {
          this.translateDistance = Math.max(this.translateDistance + this.speed, this.maxTop)
        } else {
          this.translateDistance = Math.min(this.translateDistance + this.speed, this.maxBottom)
        }
        
        // 核心修复：背景图位移取反（解决方向相反问题）
        const bgTranslate = -this.translateDistance * this.bgSpeedRatio
        
        // 更新图片样式
        const images = this.$refs.imageContainer.querySelectorAll('img')
        images.forEach(img => {
          img.style.transform = `rotateX(${this.isMovingUp ? 180 : 0}deg) translateY(${this.translateDistance}px)`
        })
        
        // 更新背景图样式（方向已修正）
        if (this.isBg && this.$refs.background) {
          this.$refs.background.style.transform = `translateY(${bgTranslate}px)`
        }
      }, 30)
    },
    
    toggleDirection() {
      this.isMovingUp = !this.isMovingUp
      this.startMoving()
    },
    
    moveUp() {
      this.isMovingUp = true
      this.startMoving()
    },
    
    moveDown() {
      this.isMovingUp = false
      this.translateDistance = -100
      this.startMoving()
    },
    
    stopMoving() {
      if (this.moveTimer) {
        clearInterval(this.moveTimer)
        this.moveTimer = null
      }
    },
    
    resetPosition() {
      this.stopMoving()
      this.translateDistance = 0
      this.isMovingUp = this.initialDirectionUp
      
      // 重置图片
      const images = this.$refs.imageContainer.querySelectorAll('img')
      images.forEach(img => {
        img.style.transform = `rotateX(${this.isMovingUp ? 180 : 0}deg) translateY(0)`
      })
      
      // 重置背景图
      if (this.isBg && this.$refs.background) {
        this.$refs.background.style.transform = 'translateY(0)'
      }
    }
  },
  mounted() {
    // this.startMoving()
  },
  beforeDestroy() {
    this.stopMoving()
  }
}
</script>

<style>
.x-axis {}
.x-axis-reverse {}
.m-t {
  margin-top: 10px;
}
</style>