<template>
  <div>
    <el-row>
      <el-col :span="6">
        <div class="box-card-xs m-b p-0 pos-r">
          <div class="f16 b-blue c-white p-l p-t-xs p-b-xs l-h-34">A相电压</div>
          <div class="df-c h-80">
            <div class="f25">231.9</div>
            <div class="f14 m-l-xs">v</div>
          </div>
          <div class="pos-a" style="right: 20px; bottom: 10px;">
            <el-link type="primary" class="f12">
              查看详情
            </el-link>
          </div>
        </div>
      </el-col>
    </el-row>
  </div>
</template>
<script>
export default {
  name: "CompressorInfo",
  data() {
    return {
    }
  },
  methods: {
  },
  created() {
  }
}
</script>