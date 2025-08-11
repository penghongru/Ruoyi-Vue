<template>
  <div v-if="dataTypeList[dataType]">
    <el-dropdown placement="bottom-start" @command="handleCommand">
      <el-button type="primary" size="mini">
        {{ dataTypeList[dataType].title }}导入
        <i class="el-icon-arrow-down el-icon--right"></i>
      </el-button>
      <el-dropdown-menu slot="dropdown">
        <el-dropdown-item command="template">
          <div class="p-r-lg">下载{{ dataTypeList[dataType].title }}导入模版</div>
        </el-dropdown-item>
        <el-dropdown-item command="import">
          <div class="p-r-lg">导入{{ dataTypeList[dataType].title }}模版</div>
        </el-dropdown-item>
      </el-dropdown-menu>
    </el-dropdown>

    <el-dialog :title="'导入' + dataTypeList[dataType].title + '初始化数据'" :visible.sync="importDialog.open" width="40vw" append-to-body>
      <el-button type="primary" size="mini" @click="importTemplate" class="pull-right">
        下载{{ dataTypeList[dataType].title }}导入模版
      </el-button>

      <file-upload
        :file-type="importDialog.fileType"
        v-model="importDialog.fileUrl"
        :limit="importDialog.limit"
      />
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="importData">确 定</el-button>
        <el-button @click="cancelImport" class="m-r">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>
<script>
import { importData } from "@/api/basic/initial";

export default {
  name: "ImportData",
  props: {
    dataType: {
      type: String
    }
  },
  data() {
    return {
      dataTypeList: {
        material: {
          title: '物料配置',
          uri: 'material_config'
        },
        production_device: {
          title: '生产设备配置',
          uri: 'production_device'
        }
      },
      importDialog: {
        fileUrl: '',
        limit: 1,
        fileType: ['xlsx'],
        open: false,
      },
    }
  },
  methods: {
    handleCommand (command) {
      switch (command) {
        case 'template':
          this.importTemplate()
          break;
        case 'import':
          this.importDialog.open = true;
          break;
      }
    },
    importData() {
      console.log(this.dataTypeList)
      console.log(this.dataType)
      var data = this.dataTypeList[this.dataType]
      if (data) {
        try {
          var file = this.importDialog.fileUrl

          if (!file) {
            this.$modal.msgError("请上传到导入的文件");
            return
          }
          importData(data.uri, file).then((res) => {
            if (res.code === 200) {
              this.$modal.msgSuccess(res.msg || "导入成功");

              this.importDialog.open = false;
              this.importDialog.fileUrl = '';

              // 触发导入成功事件，通知父组件刷新列表
              this.$emit('import-success', res);
            }
          })
        } catch (e) {
          this.$modal.msgError("请选择正确的文件");
          return
        }
      }
    },
    cancelImport() {
      this.importDialog.open = false;
    },
    importTemplate () {
      var data = this.dataTypeList[this.dataType]
      if (data) {
        this.download('/basic/' + data.uri + '/import/template', {}, data.title + `模版导出.xlsx`)
      }
    },
  }
}

</script>


<style scoped lang="scss">

</style>
