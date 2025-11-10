<template>
  <div class="l-h-22 f12">
    <div>
      <label v-if="obj.type === 'material'">
        素材
      </label>
      
      <label v-if="obj.type === 'device'">
        设备
      </label>

      <label v-if="obj.type === 'line'">
        线
      </label>
      <div>
        {{ obj.name  }}
      </div>
      
      <div class="m-t-xs">
        <el-tooltip effect="dark" content="复制副本" placement="top">
          <svg @click="copy" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="6085" width="18" height="18"><path d="M222.140621 995.443126a184.083752 184.083752 0 0 1-183.913093-183.913093V337.724852a184.083752 184.083752 0 0 1 183.913093-183.913093h473.805182a184.083752 184.083752 0 0 1 183.913093 183.913093v473.805181a184.083752 184.083752 0 0 1-183.913093 183.913093zM122.362222 325.949408l-0.739521 11.37724v474.203385a100.119717 100.119717 0 0 0 88.571818 99.721513l11.37724 0.739521h474.203385a100.290375 100.290375 0 0 0 99.721513-88.742476l0.796407-11.37724V337.667966a100.290375 100.290375 0 0 0-88.742476-99.721513l-11.377241-0.739521H221.969963a100.51792 100.51792 0 0 0-99.607741 88.742476z m818.36491 362.535769V210.299758a126.28737 126.28737 0 0 0-114.113722-126.059825l-12.344306-0.739521H392.401026a43.859262 43.859262 0 0 1-32.993998-12.685623 39.422138 39.422138 0 0 1-10.63772-27.874239 41.754473 41.754473 0 0 1 43.631718-42.835311H813.643356a210.47895 210.47895 0 0 1 209.739429 195.460993l0.625748 14.619754V688.371405a36.179625 36.179625 0 0 1-39.080821 37.374235 40.559862 40.559862 0 0 1-44.20058-37.260463z" p-id="6086"></path></svg>
        </el-tooltip>

        <el-tooltip effect="dark" content="删除" placement="top">
          <svg @click="remove" class="m-l" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="8766" width="18" height="18"><path d="M852.1 272.8c-14.5 0-26.3 11.8-26.3 26.3v476.3c0 72.4-58.9 131.4-131.4 131.4H301.9c-72.4 0-131.4-58.9-131.4-131.4V299.1c0-14.5-11.8-26.3-26.3-26.3s-26.3 11.8-26.3 26.3v476.3c0 101.4 82.5 183.9 183.9 183.9h392.5c101.4 0 183.9-82.5 183.9-183.9V299.1c0.2-14.5-11.6-26.3-26.1-26.3z" fill="#2c2c2c" p-id="8767"></path><path d="M288.8 426.9v325.7c0 14.5 11.8 26.3 26.3 26.3s26.3-11.8 26.3-26.3V426.9c0-14.5-11.8-26.3-26.3-26.3s-26.3 11.8-26.3 26.3zM485.1 392.7v394.2c0 14.5 11.8 26.3 26.3 26.3s26.3-11.8 26.3-26.3V392.7c0-14.5-11.8-26.3-26.3-26.3s-26.3 11.8-26.3 26.3zM655 426.9v325.7c0 14.5 11.8 26.3 26.3 26.3s26.3-11.8 26.3-26.3V426.9c0-14.5-11.8-26.3-26.3-26.3S655 412.4 655 426.9zM144.3 230.6h707.9c14.5 0 26.3-11.8 26.3-26.3S866.7 178 852.2 178h-154l-44.8-98.5c-4.3-9.4-13.6-15.4-23.9-15.4H366.9c-10.3 0-19.6 6-23.9 15.4L298.1 178H144.3c-14.5 0-26.3 11.8-26.3 26.3 0 14.6 11.7 26.3 26.3 26.3z m239.5-113.8h228.7l27.9 61.3H355.9l27.9-61.3z" fill="#2c2c2c" p-id="8768"></path></svg>
        </el-tooltip>
      </div>
    </div>

    <div class="m-t-lg" v-if="obj.type !== 'line'">
      <label>
          尺寸
      </label>
      <div class="m-t-xs">
        <el-input class="w-100 m-r" v-model="obj.width" size="mini">
          <template slot="append">宽</template>
        </el-input>
        <el-input class="w-100" v-model="obj.height" size="mini">
          <template slot="append">高</template>
        </el-input>
      </div>
    </div>
    <div class="m-t-lg" v-if="obj.type === 'line' && (obj.line === 'horizontal' || obj.line === 'vertical' || obj.line === 'dot')">
      <label>
          长度
      </label>
      <div class="m-t-xs">
        <el-input class="w-100 m-r" v-model="obj.width" size="mini" v-if="obj.line === 'vertical'">
          <template slot="append">宽</template>
        </el-input>
        <el-input class="w-100" v-model="obj.height" size="mini" v-if="obj.line === 'horizontal'">
          <template slot="append">高</template>
        </el-input>
        <el-input class="w-100" v-model="obj.length" size="mini" v-if="obj.line === 'dot'">
          <template slot="append">长</template>
        </el-input>
      </div>
    </div>
    <div v-else-if="obj.type === 'line'">
      <label>
          尺寸
      </label>
      <div class="m-t-xs df-l">
        <el-input class="w-100 m-r" v-model="obj.v_up" size="mini" v-if="obj.v_up">
          <template slot="append">上</template>
        </el-input>
        <el-input class="w-100 m-r" v-model="obj.v_down" size="mini" v-if="obj.v_down">
          <template slot="append">下</template>
        </el-input>
        <el-input class="w-100 m-r" v-model="obj.v_left" size="mini" v-if="obj.v_left">
          <template slot="append">左</template>
        </el-input>
        <el-input class="w-100 m-r" v-model="obj.v_right" size="mini" v-if="obj.v_right">
          <template slot="append">右</template>
        </el-input>
      </div>
    </div>
    <div class="m-t-lg" v-if="obj.type === 'line'">
      <label>
          颜色
      </label>
      <div class="m-t-xs">
        <el-radio-group v-model="obj.color" size="mini">
          <el-radio-button label="red">红色</el-radio-button>
          <el-radio-button label="green">绿色</el-radio-button>
          <el-radio-button label="blue">蓝色</el-radio-button>
        </el-radio-group>
      </div>
    </div>
    <div class="m-t-lg" v-if="obj.type === 'line'">
      <label>
          边框样式
      </label>
      <div class="m-t-xs">
        <el-radio-group v-model="obj.borderStyle" size="mini">
          <el-radio-button label="dashed">虚线</el-radio-button>
          <el-radio-button label="solid">实线</el-radio-button>
        </el-radio-group>
      </div>
    </div>
    <div class="m-t-lg" v-if="obj.type === 'line'">
      <label>
          粗细
      </label>
      <div class="m-t-xs">
        <el-radio-group v-model="obj.size" size="mini">
          <el-radio-button label="thick">粗</el-radio-button>
          <el-radio-button label="thin">细</el-radio-button>
        </el-radio-group>
      </div>
    </div>
    <div class="m-t-lg" v-if="obj.type === 'line' && obj.line === 'dot'">
      <label>
          方向
      </label>
      <div class="m-t-xs">
        <el-radio-group v-model="obj.dot" size="mini">
          <el-radio-button label="up">上</el-radio-button>
          <el-radio-button label="down">下</el-radio-button>
          <el-radio-button label="left">左</el-radio-button>
          <el-radio-button label="right">右</el-radio-button>
        </el-radio-group>
      </div>
    </div>

    <div class="m-t-lg">
      <label>
          位置
      </label>
      <div class="m-t-xs">
        <el-input class="w-100 m-r" v-model="obj.left" size="mini">
          <template slot="append">X</template>
        </el-input>
        <el-input class="w-100" v-model="obj.top" size="mini">
          <template slot="append">Y</template>
        </el-input>
      </div>
    </div>

    <div class="m-t-lg" v-if="obj.type === 'device'">
      <label>
          数据框位置
      </label>
      <div class="m-t-xs">
        <el-radio-group v-model="obj.position" size="mini">
          <el-radio-button label="上"></el-radio-button>
          <el-radio-button label="下"></el-radio-button>
          <el-radio-button label="左"></el-radio-button>
          <el-radio-button label="右"></el-radio-button>
        </el-radio-group>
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
    }
  },
  data() {
    return {
    };
  },
  methods: {
    copy () {
      this.$emit('copy', this.obj)
    },
    remove () {
      this.$emit('remove', this.idx)
    }
  },
};
</script>

<style scoped>
</style>
