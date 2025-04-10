<template>
  <div>
    <el-row>
      <el-col :span="11">
        <div class="p-20">
          <img src="@/assets/images/compressor-p.png" class="w100" />
        </div>
      </el-col>
      <el-col :span="13">
        <div class="p-20">
          <div class="t-c">
            空压机参数
          </div>
          <div class="box-card-xs lh25">
            <el-row class="m-t">
              <el-col :span="5">
                供气压力
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  0.78
                </div>
              </el-col>
              <el-col :span="3">
                MPa
              </el-col>
              <el-col :span="5">
                排气温度
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  78.12
                </div>
              </el-col>
              <el-col :span="3">
                ℃
              </el-col>
            </el-row>

            <el-row class="m-t">
              <el-col :span="5">
                运行时间
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  18375
                </div>
              </el-col>
              <el-col :span="3">
                h
              </el-col>
              <el-col :span="5">
                加载时间
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  16628
                </div>
              </el-col>
              <el-col :span="3">
                h
              </el-col>
            </el-row>

            <el-row class="m-t">
              <el-col :span="5">
                主机电流
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  --
                </div>
              </el-col>
              <el-col :span="3">
                A
              </el-col>
              <el-col :span="5">
                主机电压
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  --
                </div>
              </el-col>
              <el-col :span="3">
                V
              </el-col>
            </el-row>

            <el-row class="m-t">
              <el-col :span="5">
                油分使用时间
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  2475
                </div>
              </el-col>
              <el-col :span="3">
                h
              </el-col>
              <el-col :span="5">
                运行状态
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  --
                </div>
              </el-col>
            </el-row>

            <el-row class="m-t m-b">
              <el-col :span="5">
                启动/停止
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  --
                </div>
              </el-col>
              <el-col :span="5" :offset="3">
                加/卸载
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  --
                </div>
              </el-col>
            </el-row>
          </div>


          <div class="t-c m-t-lg">
            空压机参数
          </div>
          <div class="box-card-xs lh25">
            <el-row class="m-t">
              <el-col :span="5">
                A相电压
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  232.5
                </div>
              </el-col>
              <el-col :span="5" :offset="3">
                A相电流
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  0.2
                </div>
              </el-col>
            </el-row>
            <el-row class="m-t m-b">
              <el-col :span="5">
                总有功功率
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  52
                </div>
              </el-col>
              <el-col :span="5" :offset="3">
                总有功电能
              </el-col>
              <el-col :span="4">
                <div class="t-c b-black-1" style="width: 90%;">
                  143166.4
                </div>
              </el-col>
            </el-row>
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