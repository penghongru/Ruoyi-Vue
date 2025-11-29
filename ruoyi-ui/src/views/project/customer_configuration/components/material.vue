<template>
  <div
    class="draggable pos-r df-c"
    @mousedown="onMouseDown"
    @mousemove="onMouseMove"
    @mouseup="onMouseUp"
    :style="getItemStyle()"
  >
    <template v-if="hideBox">
      <div v-if="obj.type === 'line'" :style="getPageLineStyle()">
        <div v-if="obj.line === 'horizontal' || obj.line === 'vertical' || obj.line === 'dot'" :style="getPageInLineStyle()" v-html="getPageInLineText()"></div>
        <div v-else class="pos-r">
          <div v-if="obj.v_up" :style="getPageLineStyleByKey('v_up')"></div>
          <div v-if="obj.v_left" :style="getPageLineStyleByKey('v_left')"></div>
          <div v-if="obj.v_down" :style="getPageLineStyleByKey('v_down')"></div>
          <div v-if="obj.v_right" :style="getPageLineStyleByKey('v_right')"></div>


          <div v-if="obj.v_up" :style="getPageInLineStyleByKey('v_up')"></div>
          <div v-if="obj.v_left" :style="getPageInLineStyleByKey('v_left')"></div>
          <div v-if="obj.v_down" :style="getPageInLineStyleByKey('v_down')"></div>
          <div v-if="obj.v_right" :style="getPageInLineStyleByKey('v_right')"></div>
        </div>
      </div>
      <div v-else>
        <img :src="getImg()" class="w100" draggable="false" />
      </div>
    </template>
    <template v-else>
      <div v-if="obj.type === 'line'" :style="getPageLineStyle()">
        <div v-if="obj.line === 'horizontal' || obj.line === 'vertical' || obj.line === 'dot'" :style="getPageInLineStyle()" v-html="getPageInLineText()"></div>
        <div v-else class="pos-r">
          <div v-if="obj.v_up" :style="getPageLineStyleByKey('v_up')"></div>
          <div v-if="obj.v_left" :style="getPageLineStyleByKey('v_left')"></div>
          <div v-if="obj.v_down" :style="getPageLineStyleByKey('v_down')"></div>
          <div v-if="obj.v_right" :style="getPageLineStyleByKey('v_right')"></div>


          <div v-if="obj.v_up" :style="getPageInLineStyleByKey('v_up')"></div>
          <div v-if="obj.v_left" :style="getPageInLineStyleByKey('v_left')"></div>
          <div v-if="obj.v_down" :style="getPageInLineStyleByKey('v_down')"></div>
          <div v-if="obj.v_right" :style="getPageInLineStyleByKey('v_right')"></div>
        </div>
      </div>
      <img :src="obj.img" class="w100" draggable="false" v-else />
    </template>
    <div class="pos-a box-card-xs m-b p-0" :style="getPosition(obj)" v-if="obj.type === 'device' && !hideBox">
      <div class="f14 b-blue c-white p-l p-t-xs p-b-xs l-h-30 df-l">
        <div v-if="obj.gatewayStatus == '运行'" class="device-run"></div>
        <div v-if="obj.gatewayStatus == '离线'" class="device-off"></div>
        <div class="device-name">{{ obj.name }}</div>
      </div>
      <div class="p-10 f12">
        <div v-for="(item, idx) in propertiesList" :key="'properties-' + idx">
          {{ item.name }}：{{ getPropertiesKey(item.code) }}
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { getDeviceRealtime } from '@/api/business/device'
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
    show: {
      type: String,
      default: 'project'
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
      realtimeTimer: null, // 实时数据定时器
      deviceObj: [],
      offsetX: 0,
      offsetY: 0,
      left: 0,
      top: 0,
      propertiesList: []
    };
  },
  methods: {
    getPageLineStyleByKey (key) {
      let style = {}
      style.position = 'absolute'
      style.width = '100%'
      style.height = '100%'
      if (this.obj.color === 'red') {
        style.background = '#9b838780'
      } else if (this.obj.color === 'green') {
        style.background = '#89c8ad80'
      } else if (this.obj.color === 'blue') {
        style.background = '#97b7ce80'
      }

      var width = this.obj.width
      var height = this.obj.height
      var borderWidth = 3
      if (this.obj.size !== 'thick') {
        width = width * 0.7
        height = height * 0.7
        borderWidth = 2
      }
      switch (key) {
        case 'v_up':
          style.top = '-' + this.obj.v_up + 'px'
          style.left = 0
          style.width = width + 'px'
          style.height = (parseFloat(this.obj.v_up) + borderWidth * 4) + 'px'
          break
        case 'v_left':
          style.top = 0
          style.left = '-' + this.obj.v_left + 'px'
          style.width = (parseFloat(this.obj.v_left) + borderWidth * 4) + 'px'
          style.height = height + 'px'
          break
        case 'v_down':
          style.top = 0
          style.left = 0
          style.width = width + 'px'
          style.height = (parseFloat(this.obj.v_down) + borderWidth * 4) + 'px'
          break
        case 'v_right':
          style.top = 0
          style.left = 0
          style.width = (parseFloat(this.obj.v_right) + borderWidth * 4) + 'px'
          style.height = height + 'px'
          break
      }
      // style.borderRadius = '5px'
      return style
    },
    getPageInLineStyleByKey (key) {
      let style = {}
      style.position = 'absolute'
      style.width = '100%'
      style.height = '100%'

      var width = this.obj.width
      var height = this.obj.height
      var borderWidth = 3
      if (this.obj.size !== 'thick') {
        width = width * 0.7
        height = height * 0.7
        borderWidth = 2
      }
      switch (key) {
        case 'v_up':
          style.top = '-' + (this.obj.v_up - width / 2) + 'px'
          style.left = ((height - borderWidth) / 2) + 'px'
          style.width = width + 'px'
          style.height = (parseFloat(this.obj.v_up) + borderWidth / 2) + 'px'

          style.borderWidth = '0px 0px 0px ' + borderWidth + 'px'
          break
        case 'v_left':
          style.top = '-' + ((width - borderWidth) / 2) + 'px'
          style.left = '-' + (this.obj.v_left - width / 2) + 'px'
          style.width = (parseFloat(this.obj.v_left) + borderWidth / 2) + 'px'
          style.height = height + 'px'

          style.borderWidth = '0px 0px ' + borderWidth + 'px'
          break
        case 'v_down':
          style.top = (width / 2 - borderWidth / 2) + 'px'
          style.left = ((height - borderWidth) / 2) + 'px'
          style.width = width + 'px'
          style.height = (parseFloat(this.obj.v_down) + borderWidth / 2) + 'px'

          style.borderWidth = '0px 0px 0px ' + borderWidth + 'px'
          break
        case 'v_right':
          style.top = '-' + ((width - borderWidth) / 2) + 'px'
          style.left = (height / 2 - borderWidth / 2) + 'px'
          style.width = (parseFloat(this.obj.v_right)+ borderWidth / 2) + 'px'
          style.height = height + 'px'

          style.borderWidth = '0px 0px ' + borderWidth + 'px'
          break
      }

      if (this.obj.borderStyle === 'solid') {
        style.borderStyle = 'solid'
      } else {
        style.borderStyle = 'dashed'
      }
      if (this.obj.color === 'red') {
        style.borderColor = 'rgb(255 65 65)'
      } else if (this.obj.color === 'green') {
        style.borderColor = 'rgb(145 233 196)'
      } else if (this.obj.color === 'blue') {
        style.borderColor = 'rgb(189 219 240)'
      }
      return style
    },
    getPageLineStyle () {
      let style = {}
      style.position = 'relative'
      style.width = '100%'
      style.height = '100%'
      if (this.obj.color === 'red') {
        style.background = '#9b838780'
      } else if (this.obj.color === 'green') {
        style.background = '#89c8ad80'
      } else if (this.obj.color === 'blue') {
        style.background = '#97b7ce80'
      }
      if (this.obj.line === 'dot') {
        style.backgroundSize = '100% 100%'
        style.borderRadius = '50%'
        style.border = '3px dashed '

        if (this.obj.color === 'red') {
          style.borderColor = 'rgb(255 65 65)'
        } else if (this.obj.color === 'green') {
          style.borderColor = 'rgb(115 183 154)'
        } else if (this.obj.color === 'blue') {
          style.borderColor = 'rgb(115 154 183)'
        }
      } else if (this.obj.line === 'horizontal' || this.obj.line === 'vertical'){
        // style.borderRadius = '5px'
        if (this.obj.size === 'thick') {
          style.padding = '3px 0'
        } else {
          style.padding = '0'
        }
      } else {
        // style.borderRadius = '5px'
      }
      return style
    },
    getPageInLineStyle () {
      let style = {}
      style.height = '100%'
      if (this.obj.line === 'horizontal') {
        style.height = 'calc(100% - 3px)'
        style.marginTop = '2px'
        if (this.obj.size === 'thick') {
          style.width = 'calc(50% + 1.5px)'
          style.borderRightWidth = '3px'
          style.borderLeftWidth = '0px'
          style.borderTopWidth = '0px'
          style.borderBottomWidth = '0px'
        } else {
          style.width = 'calc(50% + 1px)'
          style.borderRightWidth = '2px'
          style.borderLeftWidth = '0px'
          style.borderTopWidth = '0px'
          style.borderBottomWidth = '0px'
        }
      }
      if (this.obj.line === 'vertical') {
        style.height = 'calc(50% + 1.5px)'
        style.width = 'calc(100% - 6px)'
        style.marginLeft = '3px'
        if (this.obj.size === 'thick') {
          style.borderTopWidth = '0px'
          style.borderRightWidth = '0px'
          style.borderLeftWidth = '0px'
          style.borderBottomWidth = '3px'
        } else {
          style.borderTopWidth = '0px'
          style.borderRightWidth = '0px'
          style.borderLeftWidth = '0px'
          style.borderBottomWidth = '2px'
        }
      }
      if (this.obj.line === 'dot') {

        if (this.obj.dot === 'down') {
          style.transform = 'rotate(90deg)'
          style.transformOrigin = 'left center'
          if (this.obj.size === 'thick') {
            style.marginTop = '10px'
            style.marginLeft = '7px'
          } else {
            style.marginTop = '8px'
            style.marginLeft = '3px'
          }
        } else if (this.obj.dot === 'left') {
          style.transform = 'rotate(180deg)'
          style.transformOrigin = 'left center'

          if (this.obj.size === 'thick') {
            style.marginTop = '3px'
            style.marginLeft = '0px'
          } else {
            style.marginTop = '2px'
            style.marginLeft = '0px'
          }
        } else if (this.obj.dot === 'right') {
          style.transform = 'rotate(0deg)'
          style.transformOrigin = 'left center'
          if (this.obj.size === 'thick') {
            style.marginTop = '3px'
            style.marginLeft = '13px'
          } else {
            style.marginTop = '1px'
            style.marginLeft = '11px'
          }
        } else if (this.obj.dot === 'up') {
          style.transform = 'rotate(270deg)'
          style.transformOrigin = 'left center'
          if (this.obj.size === 'thick') {
            style.marginTop = '-5px'
            style.marginLeft = '7px'
          } else {
            style.marginTop = '-5px'
            style.marginLeft = '3px'
          }
        }

        if (this.obj.size === 'thick') {
          style.borderTopWidth = '0px'
          style.borderRightWidth = '0px'
          style.borderLeftWidth = '0px'
          style.borderBottomWidth = '3px'
        } else {
          style.borderTopWidth = '0px'
          style.borderRightWidth = '0px'
          style.borderLeftWidth = '0px'
          style.borderBottomWidth = '2px'
        }
        // style.borderColor = 'rgb(255 65 65)'

        style.width = this.obj.length + 'px'
        style.height = '3px'
      }
      if (this.obj.borderStyle === 'solid') {
        style.borderStyle = 'solid'
      } else {
        style.borderStyle = 'dashed'
      }
      if (this.obj.color === 'red') {
        style.borderColor = 'rgb(255 65 65)'
      } else if (this.obj.color === 'green') {
        style.borderColor = 'rgb(145 233 196)'
      } else if (this.obj.color === 'blue') {
        style.borderColor = 'rgb(189 219 240)'
      }
      return style
    },
    getPageInLineText () {
      var line = this.obj.line.split('-')
      if (line.length === 2) {
        return `<div class="line-${line[0]}"></div><div class="line-${line[1]}"></div>`
      }
    },
    getPosition (obj) {
      //  obj.position === '右' ? 'width: 180px; left: 100%; top: 0; margin-left: 10px;' : 'width: 180px; left: -190px; top: 0; margin-right: 10px;
      if (obj.position === '上') {
        return {
          width: 180,
          left: 0,
          top: '-160%',
        }
      } else if (obj.position === '下') {
        return {
          width: 180,
          left: 0,
          bottom: '-160%',
        }
      } else if (obj.position === '左') {
        return {
          width: 180,
          overflow: 'hidden',
          left: '-180px',
          top: 0,
          marginRight: '10px',
        }
      } else if (obj.position === '右') {
        return {
          width: 180,
          overflow: 'hidden',
          left: '100%',
          top: 0,
          marginLeft: '10px',
        }
      }
    },

    // 检测是否在Android WebView环境中（安卓大屏场景）
    isAndroidWebView() {
      return window.AppBridge && typeof window.AppBridge.getDeviceData === 'function'
    },

    // 获取实时数据，每10秒执行一次
    getDeviceRealtime (id) {
      // 确保清除之前的定时器，防止重复请求
      this.clearTimers()
      this.isRun = true;

      // 判断数据来源：安卓大屏使用JSBridge，其他环境使用后端API
      if (this.isAndroidWebView()) {
        this.getDeviceRealtimeFromApp(id)
      } else {
        this.getDeviceRealtimeFromApi(id)
      }
    },

    // 通过JSBridge从Android App获取设备数据（安卓大屏场景）
    getDeviceRealtimeFromApp(id) {
      console.log('[JSBridge] 开始从App获取设备数据, deviceId:', id)
      try {
        const jsonStr = window.AppBridge.getDeviceData(String(id))
        console.log('[JSBridge] 收到App返回数据, 长度:', jsonStr ? jsonStr.length : 0)

        const response = JSON.parse(jsonStr)
        console.log('[JSBridge] 解析后的数据:', response)

        if (response.code === 200) {
          this.processDeviceData(response)
        } else {
          console.error('[JSBridge] App返回错误:', response.msg)
        }
      } catch (error) {
        console.error('[JSBridge] 获取设备数据失败:', error)
      }

      // 继续定时获取数据
      this.realtimeTimer = setTimeout(() => {
        this.getDeviceRealtimeFromApp(id)
      }, 10 * 1000)
    },

    // 通过后端API获取设备数据（非安卓大屏场景）
    getDeviceRealtimeFromApi(id) {
      getDeviceRealtime(id).then(response => {
        this.processDeviceData(response)

        // 每10秒执行一次
        this.realtimeTimer = setTimeout(() => {
          this.getDeviceRealtimeFromApi(id)
        }, 10 * 1000)
      }).catch((error) => {
        console.error('Error fetching device realtime data:', error);
        // 出错时也要继续定时任务
        this.realtimeTimer = setTimeout(() => {
          this.getDeviceRealtimeFromApi(id)
        }, 10 * 1000)
      })
    },

    // 处理设备数据（统一处理逻辑）
    processDeviceData(response) {
      try {
        let newData = response.data || [];

        // 智能合并数据，空值属性不刷新
        if (Array.isArray(newData)) {
          const mergedData = this.mergeDeviceData(this.deviceObj, newData);
          // 清空原数组并重新赋值，确保Vue检测到变化
          this.deviceObj.splice(0, this.deviceObj.length, ...mergedData)
        } else {
          this.deviceObj = newData
        }

        // 更新最后更新时间 - 使用接口返回的 collectTime
        if (response.collectTime) {
          this.lastUpdateTime = response.collectTime
        } else {
          this.lastUpdateTime = new Date().toISOString()
        }

        // 强制更新组件以确保UI刷新
        this.$forceUpdate()
      } catch (error) {
        console.error('Error processing device realtime data:', error);
        this.deviceObj = [];
      }
    },
    // 清除定时器
    clearTimers() {
      this.isRun = false
      if (this.realtimeTimer) {
        clearTimeout(this.realtimeTimer)
        this.realtimeTimer = null
      }
    },
    // 智能合并设备实时数据
    mergeDeviceData(oldData, newData) {
      if (!oldData || oldData.length === 0) {
        return newData || [];
      }

      if (!newData || newData.length === 0) {
        return oldData;
      }

      // 创建旧数据的映射，以属性code为key
      const oldDataMap = {};
      oldData.forEach(item => {
        if (item.code) {
          oldDataMap[item.code] = item;
        }
      });

      // 处理新数据
      const mergedData = newData.map(newItem => {
        const oldItem = oldDataMap[newItem.code];

        // 如果新数据的属性值为空，且旧数据中有该属性，则使用旧数据的值
        if (this.isPropertyValueEmpty(newItem) && oldItem && !this.isPropertyValueEmpty(oldItem)) {
          return {
            ...newItem,
            history: oldItem.history,
            loadDate: oldItem.loadDate
          };
        }

        // 否则使用新数据
        return newItem;
      });

      return mergedData;
    },
    // 判断属性值是否为空
    isPropertyValueEmpty(propertyHistory) {
      if (!propertyHistory || !propertyHistory.history || propertyHistory.history.length === 0) {
        return true;
      }

      const value = propertyHistory.history[0].value;
      return value === null || value === undefined || value === '' || (typeof value === 'string' && value.trim() === '');
    },

    getPropertiesKey (code) {
      if (this.deviceObj.length > 0) {
        for (var idx in this.deviceObj) {
          if (this.deviceObj[idx].code === code && this.deviceObj[idx].history.length > 0) {
            console.log(this.deviceObj[idx].history)
            return this.deviceObj[idx].history[0].value
          }
        }
        return '--'
      }
    },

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
      return this.obj.img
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
      style.top = this.obj.top + 'px'
      style.left = this.obj.left + 'px'
      if (this.obj.type === 'line') {

        if (this.obj.size === 'thin') {
          if (this.obj.line === 'horizontal') {
            style.width = (this.obj.width / 2) + 'px'
            style.height = this.obj.height + 'px'
          } else if (this.obj.line === 'vertical') {
            style.width = this.obj.width + 'px'
            style.height = (this.obj.height / 2) + 'px'
          } else if (this.obj.line === 'dot') {
            style.width = (this.obj.width * 0.6) + 'px'
            style.height = (this.obj.height * 0.6) + 'px'
          }
        } else {
          style.width = this.obj.width + 'px'
          style.height = this.obj.height + 'px'
        }
      } else {
        style.width = this.obj.width + 'px'
        style.height = this.obj.height + 'px'
      }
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
        if (this.show === 'project') {
          this.offsetX = event.clientX * 2 - this.obj.left;
          this.offsetY = event.clientY * 2 - this.obj.top;
        } else {
          this.offsetX = event.clientX - this.obj.left;
          this.offsetY = event.clientY - this.obj.top;
        }
        this.$emit('setActive', this.idx)
      }
    },
    onMouseMove(event) {
      if (!this.isShow) {
        if (this.isDragging) {
          if (this.show === 'project') {
            this.obj.left = event.clientX * 2 - this.offsetX;
            this.obj.top = event.clientY * 2 - this.offsetY;
          } else {
            this.obj.left = event.clientX - this.offsetX;
            this.obj.top = event.clientY - this.offsetY;
          }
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
          console.log(this.obj.gatewayStatus)
          this.propertiesList = []
          for (var idx in response.data.properties) {
            if (response.data.properties[idx].isGroup === '1') {
              this.propertiesList.push(response.data.properties[idx])
            }
          }
          this.getDeviceRealtime(this.obj.id)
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
.device-run {
  width: 10px;
  height: 10px;
  background-color: #00ff00;
  border-radius: 50%;
  margin-right: 5px;
}
.device-off {
  width: 10px;
  height: 10px;
  background-color: #ff0000;
  border-radius: 50%;
  margin-right: 5px;
}
/* 不换行 */
.device-name {
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
  width: 150px;
}
</style>
