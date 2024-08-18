<template>
  <div>
    <el-button
      type="primary"
      plain
      icon="el-icon-download"
      size="mini"
      @click="startImport"
    >{{ buttonText }}
    </el-button>
    <el-dialog :title="title" :visible.sync="dialog.open" width="30vw" append-to-body>
      <el-row :gutter="20">
        <el-col :span="24">
          <el-button
            type="primary"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleDownloadTemplate"
          >下载导入模版
          </el-button>
        </el-col>
        <el-col :span="24" style="margin-top: 40px">
          <file-upload :value="value" :limit="limit" :file-size="fileSize" :file-type="fileType" :is-show-tip="isShowTip"/>
        </el-col>
        <el-col :span="1.5" :offset="18" style="margin-top: 40px">
          <el-button type="info" @click="close">取消</el-button>
        </el-col>
        <el-col :span="1.5" style="margin-top: 40px">
          <el-button type="primary" @click="sureImport">确认</el-button>
        </el-col>
      </el-row>
    </el-dialog>
  </div>
</template>
<script>


export default {
  props: {
    buttonText: {
      type: String,
      default: '导入',
    },
    templateUrl: {
      type: String,
      default: '',
    },
    templateName: {
      type: String,
      default: '导入模版',
    },
    title: {
      type: String,
      default: '数据导入',
    },
    limit: {
      type: Number,
      default: 1,
    },
    // 大小限制(MB)
    fileSize: {
      type: Number,
      default: 5,
    },
    // 文件类型, 例如['png', 'jpg', 'jpeg']
    fileType: {
      type: Array,
      default: () => ["xlsx"],
    },
    // 是否显示提示
    isShowTip: {
      type: Boolean,
      default: true
    },
    uploadAction: {
      type: Function,
      default: (value) => {
        console.log(value)
      },
    }
  },
  data() {
    return {
      dialog: {
        open: false,
      },
      value: '',
    }
  },
  methods: {
    sureImport() {
      this.uploadAction(this.value);
      this.dialog.open = false;
    },
    close() {
      this.dialog.open = false;
    },
    handleDownloadTemplate() {
      this.download(this.templateUrl, {}, this.templateName)
    },
    startImport() {
      this.dialog.open = true;
    },
  }
}
</script>


<style scoped lang="scss">

</style>
