<template>
  <div class="app-container home">
    <el-card class="box-card">
      <div slot="header" class="clearfix">
        <svg class="icon svg-icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="8509" width="16" height="16"><path d="M733.866667 853.333333h-136.533334v-34.133333h-34.133333v51.2a17.066667 17.066667 0 0 0 17.066667 17.066667h170.666666a17.066667 17.066667 0 0 0 17.066667-17.066667v-51.2h-34.133333z m0 0M512 409.6v136.533333a17.066667 17.066667 0 0 0 17.066667 17.066667h51.2v-34.133333h-34.133334v-102.4h34.133334v-34.133334h-51.2a17.066667 17.066667 0 0 0-17.066667 17.066667z m0 0M785.066667 409.6v136.533333a17.066667 17.066667 0 0 0 17.066666 17.066667h51.2v-34.133333h-34.133333v-102.4h34.133333v-34.133334h-51.2a17.066667 17.066667 0 0 0-17.066666 17.066667z m0 0M324.266667 204.8h34.133333c0-84.834133-68.765867-153.6-153.6-153.6S51.2 119.965867 51.2 204.8h34.133333c0-65.984 53.482667-119.466667 119.466667-119.466667s119.466667 53.482667 119.466667 119.466667z m0 0" p-id="8510" fill="#ffffff"></path><path d="M221.866667 209.5424V136.533333H187.733333v73.009067a34.129067 34.129067 0 0 0-15.899733 38.4 34.129067 34.129067 0 0 0 65.9328 0 34.129067 34.129067 0 0 0-15.899733-38.4z m0 0" p-id="8511" fill="#ffffff"></path><path d="M1006.933333 921.6h-17.066666v-187.733333a17.066667 17.066667 0 0 0-17.066667-17.066667h-17.066667V221.866667a17.066667 17.066667 0 0 0-17.066666-17.066667h-204.8a17.066667 17.066667 0 0 0-17.066667 17.066667v494.933333h-34.133333V221.866667a17.066667 17.066667 0 0 0-17.066667-17.066667h-204.8a17.066667 17.066667 0 0 0-17.066667 17.066667v494.933333h-85.333333a17.066667 17.066667 0 0 0-17.066667 17.066667v187.733333h-85.333333V375.466667h102.4c28.2752 0 51.2-22.9248 51.2-51.2V51.2c0-28.2752-22.9248-51.2-51.2-51.2H51.2C22.9248 0 0 22.9248 0 51.2v273.066667c0 28.2752 22.9248 51.2 51.2 51.2h102.4v546.133333H17.066667a17.066667 17.066667 0 0 0-17.066667 17.066667v68.266666a17.066667 17.066667 0 0 0 17.066667 17.066667h989.866666a17.066667 17.066667 0 0 0 17.066667-17.066667v-68.266666a17.066667 17.066667 0 0 0-17.066667-17.066667zM750.933333 238.933333h170.666667v477.866667h-170.666667z m-273.066666 0h170.666666v477.866667h-170.666666z m-102.4 512h580.266666v170.666667H375.466667zM34.133333 324.266667V51.2a17.066667 17.066667 0 0 1 17.066667-17.066667h307.2a17.066667 17.066667 0 0 1 17.066667 17.066667v273.066667a17.066667 17.066667 0 0 1-17.066667 17.066666H51.2a17.066667 17.066667 0 0 1-17.066667-17.066666z m153.6 51.2h34.133334v546.133333H187.733333z m802.133334 614.4H34.133333v-34.133334h955.733334z m0 0" p-id="8512" fill="#ffffff"></path>
        </svg>
        <span class="ml-10">称重上报</span>
      </div>
      <div v-if="nowPage === 'select'" style="overflow: auto; height: 100%;">
        <div class="w100 p-10 d-f">
          <div class="box-title mini-title ma-c">废物类别</div>
        </div>
        <div class="w100 p-10">
          <el-row :gutter="20">
            <el-col :span="6" v-for="(item, idx) in list" :key="'f-' + idx">
              <div style="padding-bottom: 21px;">
                <el-button @click="setType(item)" class="large-button">
                  <div class="title">{{ item.name }}</div>
                  <div class="desc">{{ item.type }}</div>
                  <div class="tag">{{ item.bigNo }}</div>
                </el-button>
              </div>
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
            <div class="w100 t-c">
              {{ type.name }}
            </div>
            <div class="w100 p-10 d-f mt-10" v-if="configObj.flag !== '广东'">
              <div class="box-title mini-title ma-c">请选择该废物的产废设施</div>
            </div>
            <div class="w100 t-c" v-if="configObj.flag !== '广东'">
              <el-select v-model="postData.wasteSourceId" placeholder="请选择" class="w100">
                <el-option
                  v-for="item in sourceList"
                  :key="item.id"
                  :label="item.facilityName"
                  :value="item.id">
                </el-option>
              </el-select>
            </div>
            <div class="w100 p-10 d-f mt-10">
              <div class="box-title mini-title ma-c">选择贮存库</div>
            </div>
            <div class="w100 t-c">
              <el-select v-model="postData.storageId" placeholder="请选择" class="w100">
                <el-option
                  v-for="item in storageList"
                  :key="item.id"
                  :label="item.storageName"
                  :value="item.id">
                </el-option>
              </el-select>
            </div>
            <div class="w100 p-10 d-f mt-10">
              <div class="box-title mini-title ma-c">去向</div>
            </div>
            <div class="w100 t-c">
              <el-button :type="postData.type === 0 ? 'primary' : 'default'" @click="postData.type = 0">称重入库</el-button>
              <el-button :type="postData.type === 1 ? 'primary' : 'default'" @click="postData.type = 1">数据暂存</el-button>
            </div>
            <div class="w100 p-10 d-f mt-10">
              <div class="box-title mini-title ma-c">备注</div>
            </div>
            <div class="w100">
              <el-input
                type="textarea"
                autosize
                placeholder="请输入备注内容"
                v-model="postData.remark"
                :autosize="{ minRows: 3, maxRows: 5}">
              </el-input>
            </div>
          </div>
          <div class="bl pl-15 w100" style="height: 100%; padding-left: 30px; padding-right: 20px; padding-top: 20px;">
            <div v-if="postData.type === 0" style="margin-bottom: 50px;">
              <div class="w100 p-10 d-f mt-10" v-if="configObj.flag !== '浙江'">
                <div class="box-title mini-title ma-c">标签打印</div>
              </div>

              <div class="w100 t-c" v-if="configObj.flag !== '浙江'">
                <!-- <el-button :type="postData.printType === '1' ? 'primary' : 'default'" @click="postData.printType = '1'">100*100</el-button>
                <el-button :type="postData.printType === '2' ? 'primary' : 'default'" @click="postData.printType = '2'">150*150</el-button> -->
                <el-button :type="postData.printType === '3' ? 'primary' : 'default'" @click="postData.printType = '3'">200*200</el-button>
                <el-button :type="postData.printType === '0' ? 'primary' : 'default'" @click="postData.printType = '0'">无需打印</el-button>
              </div>
            </div>

            <div class="box-main">
              <div class="w100 p-10 d-f">
                <div class="box-title mini-title ma-c">本次实时称重</div>
              </div>
              <div class="w100 t-c">
                <span style="font-size: 100px; font-weight: 500; color: #fff;">
                  {{ postData.weight || '--' }}<span style="font-size: 50px; margin-left: 3px;">{{ postData.unit }}</span>
                </span>
              </div>
              <div class="w100 p-10 t-c">
                <el-button @click="getWeight" class="medium-button">开始称重</el-button>
              </div>
            </div>
          </div>
        </div>

        <div class="t-c p-20 mt-10">
          <el-button @click="nowPage = 'select'" class="big-button">上 一 步</el-button>
          <el-button type="primary" class="big-button" @click="submitForm" style="margin-left: 30px;">确 认 提 交</el-button>
        </div>

      </div>
    </el-card>

    <el-dialog :visible.sync="submitDialog.isOpen" :show-close="false">
      <div class="t-c">
        <div v-if="submitDialog.isPost">
          <i class="el-icon-loading" style="font-size: 62px;"></i>

          <div class="p-10">
            提交中...
          </div>
        </div>
        <div v-if="submitDialog.isSuccess">
          <i class="el-icon-success" style="font-size: 62px; color: #49cc90;"></i>

          <div class="p-10">
            提交成功
          </div>
        </div>

        <div v-if="postData.type === 0 && postData.printType === '3'">
          <img :src="printObj.image" style="width: 600px;" />
        </div>

        <div class="t-c p-20 mt-10">
          <el-button @click="goSelect()">返回首页</el-button>
          <el-button @click="printImage()" v-if="postData.type === 0 && postData.printType === '3'" style="margin-left: 15px;">打印</el-button>
          <el-button type="primary" @click="submitDialog.isOpen = false" style="margin-left: 15px;">继续添加</el-button>
        </div>
      </div>
    </el-dialog>

  </div>
</template>

<script>
import { initialWaste, initialWasteSource, initialWasteStorage } from "@/api/basic/initial";
import { listWaste } from "@/api/business/waste"
import { currentConfig } from "@/api/basic/config"
import { getUserProfile } from "@/api/system/user"
import { getWeight } from "@/api/native/print";
import { listWasteSource } from "@/api/business/wasteSource";
import { listStorage } from "@/api/business/storage";
import { addWarehouseRecord, getWarehouseRecord } from "@/api/business/warehouseRecord";
import { generateImages } from '@/utils/image'
import axios from 'axios'
import { imagePrint, cut } from '@/api/business/print'
import { getToken } from "@/utils/auth";

export default {
  name: "Index",
  data() {
    return {
      uploadFileUrl: process.env.VUE_APP_BASE_API + "common/upload",
      user: {},
      wasteList: [],
      configObj: {},
      postTime: 0,
      list: [],
      sourceList: [],
      storageList: [],
      type: {},
      postData: {
        type: null,
        printType: '0',
        weight: null,
        unit: '吨'
      },
      nowPage: 'select',
      options: [],
      submitDialog: {
        isOpen: false,
        isPost: false,
        isSuccess: false
      },
      printObj: {
        isOpen: false,
        printType: '1',
        image: '',
        row: {},
        data: {}
      }
    };
  },
  created() {
    this.getUser()
    this.getConfig()

    this.getList()
    this.getListWasteSource()
    this.getListStorage()
    // this.initial()
  },
  methods: {
    kgToTonnes (kg) {
      return (kg / 1000).toFixed(2);  // 保留两位小数
    },
    clickPrint(id) {
      this.printObj.isOpen = true
      this.printObj.image = ''
      getWarehouseRecord(id).then(response => {
        this.printObj.data = response.data
        this.getPrintImage()
      });
    },
    getPrintImage () {
      try {
        var isIn = false
        for (var idx in this.list) {
          if (this.list[idx].id === this.printObj.data.wasteId) {
            isIn = true
            var image = generateImages(this.configObj.flag, this.printObj.printType, this.printObj.data, this.list[idx], this.configObj.content.enterprise, this.user.nickName + '/' + this.user.phonenumber)
            this.printObj.image = image
          }
        }
        if (!isIn) {
          this.$modal.msgError("获取打印配置失败，检查系统是否存在该危废类别：" + this.printObj.data.wasteId);
        }
      } catch (error) {
        this.$modal.msgError("打印失败：" + error);
      }
    },
    convertBase64ToFile(base64) {
      const [metadata, base64Data] = base64.split(',');
      const mimeType = metadata.split(';')[0].split(':')[1]; // 获取 MIME 类型
      const byteCharacters = atob(base64Data); // 解码 Base64
      const byteArrays = [];

      // 将 Base64 解码为二进制数据
      for (let offset = 0; offset < byteCharacters.length; offset += 1024) {
        const slice = byteCharacters.slice(offset, offset + 1024);
        const byteNumbers = new Array(slice.length);
        for (let i = 0; i < slice.length; i++) {
          byteNumbers[i] = slice.charCodeAt(i);
        }
        const byteArray = new Uint8Array(byteNumbers);
        byteArrays.push(byteArray);
      }

      // 创建 File 对象
      const file = new File(byteArrays, 'image.png', { type: mimeType });
      return file; // 将文件存储在 data 中
    },
    printImage () {
      const formData = new FormData();
      formData.append('file', this.convertBase64ToFile(this.printObj.image));

      try {
        var that = this
        // 使用 Axios 发送 POST 请求上传文件
        axios.post(this.uploadFileUrl, formData, {
          headers: {
            'Authorization': "Bearer " + getToken(),
          },
        }).then(response => {
          console.log('文件上传成功:', response.data.fileName);
          that.postPrint(response.data.fileName)
        })
      } catch (error) {
        this.$modal.msgError("打印图片上传失败，无法打印。请联系管理员");
      }
    },
    postPrint (path) {
      imagePrint(0, path).then(response => {
        cut().then(response => {})
      })
    },

    getUser() {
      getUserProfile().then(response => {
        this.user = response.data;
      });
    },
    /** 查询平台配置列表 */
    getConfig() {
      this.loading = true;
      currentConfig().then(response => {
        response.data.content = JSON.parse(response.data.content)
        this.configObj = response.data;
      });
    },

    // printImage (printData) {
    //   for (var idx in this.wasteList) {
    //     if (this.wasteList[idx].id === printData.wasteId) {
    //       var image = generateImages(this.printObj.printType, printData, this.wasteList[idx], this.configObj.content.enterprise, this.user.nickName + '/' + this.user.phonenumber)
    //       this.printObj.image = image
    //     }
    //   }
    // },

    goSelect () {
       this.nowPage = 'select'
       this.submitDialog.isOpen = false
       this.$router.push('/index')
    },
    setType (type) {
      this.nowPage = 'weigh'
      this.type = type
    },
    initial () {
      initialWaste().then(response => {
        initialWasteSource().then(response => {
        })
      })
      initialWasteStorage().then(response => {
      })
    },
    getList () {
      listWaste({ available:'Y', pageSize: 500 }).then(response => {
        console.log(response)
        this.list = response.rows
        // if (this.list.length === 0) {
        //   this.initial()
        // }
      })
    },
    getListWasteSource () {
      listWasteSource({ pageSize: 500 }).then(response => {
        console.log(response)
        this.wasteList = response.rows
        this.sourceList = response.rows
      })
    },
    getListStorage () {
      listStorage({ pageSize: 500 }).then(response => {
        this.storageList = response.rows
      })
    },
    getWeight () {
      getWeight().then(response => {
        if (response.data.unit === 'kg') {
          this.postData.weight = this.kgToTonnes(response.data.weight)
          this.postData.unit = '吨'
        } else {
          this.postData.weight = response.data.weight
          this.postData.unit = response.data.unit
        }
        // this.postData.weight = 0.01
      })
    },
    submitForm () {
      // 入库记录 新增
      this.printObj.image = ''
      if (!this.postData.storageId) {
        this.$message.error('请选择贮存库');
        return false
      }
      for (var idx in this.sourceList) {
        if (this.postData.wasteSourceId === this.sourceList[idx].id) {
          this.postData.wasteSourceName = this.sourceList[idx].facilityName
        }
      }
      if (!this.postData.wasteSourceId) {
        this.postData.wasteSourceId = 0
        this.postData.wasteSourceName = '-'
      }
      for (var idx in this.storageList) {
        if (this.postData.storageId === this.storageList[idx].id) {
          this.postData.storageName = this.storageList[idx].storageName
        }
      }
      if (this.postData.type === null) {
        this.$message.error('请选择去向');
        return false
      }
      if (this.postData.weight === null) {
        this.$message.error('请称重');
        return false
      }
      this.postData.wasteId = this.type.id
      this.postData.wasteName = this.type.name
      this.postData.status = 1

      if (this.postTime && new Date().getTime() - this.postTime < 1000 * 60 * 5) {
        var postData = localStorage.getItem('_ADD_WAREHOUSE_RECORD')
        if (postData) {
          postData = JSON.parse(postData)
          if (postData.wasteSourceId === this.postData.wasteSourceId && postData.storageId === this.postData.storageId && postData.weight === this.postData.weight) {
            this.$confirm('当前提交与上次提交一致，是否继续提交？').then(_ => {
              this.doPosting()
            })
            .catch(_ => {});
          } else {
            this.doPosting()
          }
        } else {
          this.doPosting()
        }
      } else {
        this.doPosting()
      }
    },
    doPosting () {

    localStorage.setItem('_ADD_WAREHOUSE_RECORD', JSON.stringify(this.postData))
    this.postTime = new Date().getTime()

      this.submitDialog.isOpen = true
      this.submitDialog.isPost = true
      this.submitDialog.isSuccess = false
      addWarehouseRecord(this.postData).then(response => {
        if (response.code === 200) {
          this.submitDialog.isSuccess = true
          this.submitDialog.isPost = false

          if (this.postData.type === 0 && this.postData.printType !== '0') {
            this.clickPrint(response.data.id)
          }
        }
      })
    },
    goTarget(href) {
      window.open(href, "_blank");
    }
  }
};
</script>


<style scoped>
</style>
