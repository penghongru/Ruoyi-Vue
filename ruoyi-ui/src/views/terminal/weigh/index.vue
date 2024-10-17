<template>
  <div class="app-container home">
    <el-card class="box-card">
      <div slot="header" class="clearfix">
        <svg class="icon svg-icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="8509" width="16" height="16"><path d="M733.866667 853.333333h-136.533334v-34.133333h-34.133333v51.2a17.066667 17.066667 0 0 0 17.066667 17.066667h170.666666a17.066667 17.066667 0 0 0 17.066667-17.066667v-51.2h-34.133333z m0 0M512 409.6v136.533333a17.066667 17.066667 0 0 0 17.066667 17.066667h51.2v-34.133333h-34.133334v-102.4h34.133334v-34.133334h-51.2a17.066667 17.066667 0 0 0-17.066667 17.066667z m0 0M785.066667 409.6v136.533333a17.066667 17.066667 0 0 0 17.066666 17.066667h51.2v-34.133333h-34.133333v-102.4h34.133333v-34.133334h-51.2a17.066667 17.066667 0 0 0-17.066666 17.066667z m0 0M324.266667 204.8h34.133333c0-84.834133-68.765867-153.6-153.6-153.6S51.2 119.965867 51.2 204.8h34.133333c0-65.984 53.482667-119.466667 119.466667-119.466667s119.466667 53.482667 119.466667 119.466667z m0 0" p-id="8510" fill="#ffffff"></path><path d="M221.866667 209.5424V136.533333H187.733333v73.009067a34.129067 34.129067 0 0 0-15.899733 38.4 34.129067 34.129067 0 0 0 65.9328 0 34.129067 34.129067 0 0 0-15.899733-38.4z m0 0" p-id="8511" fill="#ffffff"></path><path d="M1006.933333 921.6h-17.066666v-187.733333a17.066667 17.066667 0 0 0-17.066667-17.066667h-17.066667V221.866667a17.066667 17.066667 0 0 0-17.066666-17.066667h-204.8a17.066667 17.066667 0 0 0-17.066667 17.066667v494.933333h-34.133333V221.866667a17.066667 17.066667 0 0 0-17.066667-17.066667h-204.8a17.066667 17.066667 0 0 0-17.066667 17.066667v494.933333h-85.333333a17.066667 17.066667 0 0 0-17.066667 17.066667v187.733333h-85.333333V375.466667h102.4c28.2752 0 51.2-22.9248 51.2-51.2V51.2c0-28.2752-22.9248-51.2-51.2-51.2H51.2C22.9248 0 0 22.9248 0 51.2v273.066667c0 28.2752 22.9248 51.2 51.2 51.2h102.4v546.133333H17.066667a17.066667 17.066667 0 0 0-17.066667 17.066667v68.266666a17.066667 17.066667 0 0 0 17.066667 17.066667h989.866666a17.066667 17.066667 0 0 0 17.066667-17.066667v-68.266666a17.066667 17.066667 0 0 0-17.066667-17.066667zM750.933333 238.933333h170.666667v477.866667h-170.666667z m-273.066666 0h170.666666v477.866667h-170.666666z m-102.4 512h580.266666v170.666667H375.466667zM34.133333 324.266667V51.2a17.066667 17.066667 0 0 1 17.066667-17.066667h307.2a17.066667 17.066667 0 0 1 17.066667 17.066667v273.066667a17.066667 17.066667 0 0 1-17.066667 17.066666H51.2a17.066667 17.066667 0 0 1-17.066667-17.066666z m153.6 51.2h34.133334v546.133333H187.733333z m802.133334 614.4H34.133333v-34.133334h955.733334z m0 0" p-id="8512" fill="#ffffff"></path>
        </svg>
        <span class="ml-10">称重上报</span>
      </div>
      <div v-if="nowPage === 'select'">
        <div class="w100 p-10 d-f">
          <div class="box-title mini-title ma-c">废物类别</div>
        </div>
        <div class="w100 p-10">
          <el-row :gutter="20">
            <el-col :span="6">
              <el-button @click="setType(1)" class="large-button">
                <div class="title">废切削液</div>
                <div class="desc">废切削液</div>
                <div class="tag">废切削液</div>
              </el-button>
            </el-col>
            <el-col :span="6">
              <el-button @click="setType(2)" class="large-button">
                <div class="title">废切削液</div>
                <div class="desc">废切削液</div>
                <div class="tag">废切削液</div>
              </el-button>
            </el-col>
          </el-row>
        </div>
      </div>

      <div v-if="nowPage === 'weigh'" style="height: 100%;">

        <div class="d-f" style="height: calc(100% - 130px);">
          <div style="width: 50vw;" class="pr-15">
            <div class="w100 p-10 d-f">
              <div class="box-title mini-title ma-c">废物名称</div>
            </div>
            <div class="w100 p-10 d-f">
              <div class="box-title mini-title ma-c">请选择该废物的产废设施</div>
            </div>
            <div class="w100 p-10 t-c">
              <el-select v-model="postData.value" placeholder="请选择" class="w100">
                <el-option
                  v-for="item in options"
                  :key="item.value"
                  :label="item.label"
                  :value="item.value">
                </el-option>
              </el-select>
            </div>
            <div class="w100 p-10 d-f">
              <div class="box-title mini-title ma-c">选择贮存库</div>
            </div>
            <div class="w100 p-10 t-c">
              <el-select v-model="postData.value" placeholder="请选择" class="w100">
                <el-option
                  v-for="item in options"
                  :key="item.value"
                  :label="item.label"
                  :value="item.value">
                </el-option>
              </el-select>
            </div>
            <div class="w100 p-10 d-f">
              <div class="box-title mini-title ma-c">去向</div>
            </div>
            <div class="w100 p-10 t-c">
              <el-button>称重入库</el-button>
              <el-button>数据展存</el-button>
            </div>
          </div>
          <div class="bl pl-15 w100" style="height: 100%; padding-left: 30px; padding-right: 20px; padding-top: 20px;">
            <div class="box-main">
              <div class="w100 p-10 d-f">
                <div class="box-title mini-title ma-c">本次实时称重</div>
              </div>
              <div class="w100 t-c">
                <span style="font-size: 100px; font-weight: 500; color: #fff;">
                  --KG
                </span>
              </div>
              <div class="w100 p-10 t-c">
                <el-button>开始称重</el-button>
              </div>
            </div>
          </div>
        </div>

        <div class="t-c p-20 mt-10">
          <el-button @click="nowPage = 'select'" class="big-button">上 一 步</el-button>
          <el-button type="primary" class="big-button" @click="submitForm" style="margin-left: 30px;">确 定 提 交</el-button>
        </div>

      </div>
    </el-card>

    <el-dialog :visible.sync="submitDialog.isOpen" :show-close="false">
      <div class="t-c">
        <i class="el-icon-loading" style="font-size: 62px;"></i>

        <div class="p-10">
          提交中...
        </div>

        <div class="t-c p-20 mt-10">
          <el-button @click="nowPage = 'select'">返回首页</el-button>
          <el-button type="primary" @click="submitDialog.isOpen = false" style="margin-left: 15px;">继续添加</el-button>
        </div>
      </div>
    </el-dialog>

  </div>
</template>

<script>
import { initialWaste, initialWasteSource, initialWasteStorage } from "@/api/basic/initial";
import { listWaste } from "@/api/business/waste";
import { listWasteSource } from "@/api/business/wasteSource";

export default {
  name: "Index",
  data() {
    return {
      list: [],
      postData: {},
      nowPage: 'select',
      options: [],
      submitDialog: {
        isOpen: false
      }
    };
  },
  created() {
    this.getList()
    // this.initial()
  },
  methods: {
    setType (type) {
      this.nowPage = 'weigh'
    },
    initial () {
      initialWaste().then(response => {
        initialWasteSource().then(response => {
          initialWasteStorage().then(response => {
          })
        })
      })
    },
    getList () {
      listWaste().then(response => {
        console.log(response)
      })
      listWasteSource().then(response => {
        console.log(response)
      })
    },
    submitForm () {
      this.submitDialog.isOpen = true
    },
    goTarget(href) {
      window.open(href, "_blank");
    }
  }
};
</script>


<style scoped>
</style>
