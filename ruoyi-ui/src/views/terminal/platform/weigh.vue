<template>
  <div class="app-container home">
    <el-card class="box-card">
      <div slot="header" class="clearfix">
        <svg class="icon svg-icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" width="16" height="16">
          <path d="M160 896H96V128a64 64 0 0 1 64-64h384a64 64 0 0 1 64 64v768h-64V128H160v768zM864 480h64v416h-64zM80 960a32 32 0 0 1 0-64H928a32 32 0 0 1 0 64H80z" fill="#fff"></path>
          <path d="M971.648 482.176a32 32 0 0 1-23.296 59.648L564.16 391.84a32 32 0 0 1 23.264-59.616l384.256 149.952zM704.384 586.016a32 32 0 1 1 0 64h-128.64a32 32 0 0 1 0-64h128.64zM704.384 714.016a32 32 0 1 1 0 64h-128.64a32 32 0 0 1 0-64h128.64zM320 576a32 32 0 0 1-64 0v-64a32 32 0 0 1 64 0v64zM320 352a32 32 0 0 1-64 0V288a32 32 0 0 1 64 0v64zM448 352a32 32 0 1 1-64 0V288a32 32 0 1 1 64 0v64zM448 576a32 32 0 0 1-64 0v-64a32 32 0 0 1 64 0v64zM320 928H256v-213.984h201.6V928h-64v-149.984H320z" fill="#fff"></path>
        </svg>
        <span class="ml-10">称重配置</span>
      </div>
      <div class="d-f">
        <div style="width: 260px;" class="pr-15">
          <Setting selected="platform-weigh" />
        </div>
        <div class="bl pl-15 w100">
          <el-form ref="form" :model="form" :rules="rules" label-width="120px">
            <el-row :gutter="20">
              <el-col :span="24">
                <el-form-item label="平台" prop="flag">
                  <el-button-group>
                    <el-button @click="form.configValue = weight" :type="form.configValue === weight ? 'primary' : 'default'" v-for="(weight, idx) in weightArr" :key="'weight-' + idx">
                      {{ weight }}
                    </el-button>
                  </el-button-group>
                </el-form-item>
              </el-col>
              <el-col :span="24">
              </el-col>
              <el-col :span="24">
                <el-form-item label="">
                  <el-button type="primary" @click="submitForm">确 定</el-button>
                </el-form-item>
              </el-col>
            </el-row>
          </el-form>
        </div>
      </div>
    </el-card>
  </div>
</template>

<script>
import { Setting } from '@/components/Navbar'
import { listConfig, getConfig, delConfig, addConfig, updateConfig, refreshCache, getConfigKey } from "@/api/system/config";
import { getTenant } from "@/utils/auth";
import { weightList, portOpen } from "@/api/native/print";

export default {
  name: "Config",
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
    multipleSelect: {
      type: Boolean,
      default: false,
    },
  },
  components: {
    Setting
  },
  data() {
    return {
      selection: [],
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      weightArr: [],
      // 平台配置表格数据
      configList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        flag: null,
        content: null,
        defFlag: null,
      },
      // 表单参数
      form: {
        configId: undefined,
        configName: undefined,
        configKey: undefined,
        configValue: undefined,
        configType: "Y",
        remark: undefined
      },
      // 表单校验
      rules: {
      },
      flagList: ['浙江', '江西', '湖南', '安徽', '广东', '上海', '湖北']
    };
  },
  created() {
    this.getWeightList()
    this.getList();
  },
  methods: {
    getWeightList () {
      weightList().then(response => {
        this.weightArr = response.data
      })
    },
    /** 查询平台配置列表 */
    getList() {
      this.loading = true;
      this.queryParams.configKey = 'sys.weight.device.port'
      listConfig(this.queryParams).then(response => {
        this.loading = false;
        if (response.rows.length === 0) {
          this.form = {
            configId: undefined,
            configName: '称重设备端口',
            configKey: this.queryParams.configKey,
            configValue: undefined,
            configType: "Y",
            remark: undefined
          };
        } else {
          this.form = response.rows[0]
        }
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
      };
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.selection = selection;
      this.ids = selection.map(item => item.id)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    onRowClick(row){
      if (!this.singleSelect) {
        return;
      }
      this.$emit('onSingleSelect',row)
    },
    onMultipleSelectSure() {
      if (!this.multipleSelect) {
        return;
      }
      this.$emit('onMultipleSelect', this.selection)
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加平台配置";
    },
    handleUseDefault(row) {
      defaultConfig(row.id).then(response => {
        this.$modal.msgSuccess("设置默认平台成功");
        this.getList();
      });
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getConfig(id).then(response => {
        response.data.content = JSON.parse(response.data.content)
        this.form = response.data;
        this.open = true;
        this.title = "修改平台配置";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          var postData = JSON.parse(JSON.stringify(this.form))

          if (postData.configId != null) {
            updateConfig(postData).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addConfig(postData).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
              this.portOpen(postData.configValue, 1);
            });
          }
        }
      });
    },
    portOpen (portName, baudRate) {
      portOpen(portName, baudRate).then(response => {
        this.$modal.msgSuccess("打开端口成功");
      })
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除平台配置编号为"' + ids + '"的数据项？').then(function() {
        return delConfig(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('basic/config/export', {
        ...this.queryParams
      }, `config_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
