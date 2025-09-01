<template>
  <div class="app-container">
    <el-form class="search-box" v-show="showSearch" ref="queryForm" :inline="true" :model="queryParams" label-width="68px" size="small">
      <el-form-item label="硬件编号" prop="code">
        <el-input
          v-model="queryParams.code"
          clearable
          placeholder="请输入硬件编号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="硬件名称" prop="name">
        <el-input
          v-model="queryParams.name"
          clearable
          placeholder="请输入硬件名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <!-- <el-form-item label="产品编号" prop="productId">
        <el-input
          v-model="queryParams.productId"
          clearable
          placeholder="请输入产品编号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="产品名称" prop="productName">
        <el-input
          v-model="queryParams.productName"
          clearable
          placeholder="请输入产品名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="厂商名称" prop="factoryName">
        <el-input
          v-model="queryParams.factoryName"
          clearable
          placeholder="请输入厂商名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <!-- <el-form-item label="厂商编号" prop="factoryId">
        <el-input
          v-model="queryParams.factoryId"
          clearable
          placeholder="请输入厂商编号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item> -->
      <el-form-item label="硬件描述" prop="description">
        <el-input
          v-model="queryParams.description"
          clearable
          placeholder="请输入硬件描述"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="读取命令" prop="readCommand">
        <el-input
          v-model="queryParams.readCommand"
          clearable
          placeholder="请输入读取命令"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="校验方式" prop="checkMethod">
        <el-input
          v-model="queryParams.checkMethod"
          clearable
          placeholder="请输入校验方式"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item> -->
      <el-form-item>
        <el-button icon="el-icon-search" size="mini" type="primary" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:hardware:add']"
          icon="el-icon-plus"
          plain
          size="mini"
          type="primary"
          @click="handleAdd"
        >新增
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:hardware:edit']"
          :disabled="single"
          icon="el-icon-edit"
          plain
          size="mini"
          type="success"
          @click="handleUpdate"
        >修改
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:hardware:remove']"
          :disabled="multiple"
          icon="el-icon-delete"
          plain
          size="mini"
          type="danger"
          @click="handleDelete"
        >删除
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:hardware:export']"
          icon="el-icon-download"
          plain
          size="mini"
          :disabled="multiple"
          type="warning"
          @click="handleExport"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="hardwareList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column align="center" type="selection" width="55"/>
      <el-table-column align="center" label="编号" prop="id" width="75"/>
      <el-table-column align="center" label="硬件编号" prop="code"/>
      <el-table-column align="center" label="硬件名称" prop="name"/>
      <el-table-column align="center" label="产品" prop="productId"/>
      <!-- <el-table-column align="center" label="产品名称" prop="productName"/> -->
      <el-table-column align="center" label="厂商名称" prop="factoryName"/>
      <!-- <el-table-column align="center" label="厂商编号" prop="factoryId"/> -->
      <el-table-column align="center" label="硬件描述" prop="description"/>
      <!-- <el-table-column align="center" label="硬件图片" prop="hardwareImg" width="100">
        <template slot-scope="scope">
          <image-preview :height="50" :src="scope.row.hardwareImg" :width="50"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="在线图片" prop="onlineImg" width="100">
        <template slot-scope="scope">
          <image-preview :height="50" :src="scope.row.onlineImg" :width="50"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="离线图片" prop="offlineImg" width="100">
        <template slot-scope="scope">
          <image-preview :height="50" :src="scope.row.offlineImg" :width="50"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="报警图片" prop="alarmImg" width="100">
        <template slot-scope="scope">
          <image-preview :height="50" :src="scope.row.alarmImg" :width="50"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="运行图片" prop="runningImg" width="100">
        <template slot-scope="scope">
          <image-preview :height="50" :src="scope.row.runningImg" :width="50"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="读取命令" prop="readCommand"/>
      <el-table-column align="center" label="校验方式" prop="checkMethod"/> -->
      <el-table-column align="center" class-name="small-padding fixed-width" label="操作" width="110">
        <template slot-scope="scope">
          <div>
            <el-button
              v-hasPermi="['business:hardware:edit']"
              icon="el-icon-edit"
              size="mini"
              type="text"
              @click="handleUpdate(scope.row)"
            >修改硬件
            </el-button>
          </div>
          <div>
            <el-button
              v-hasPermi="['business:product:add']"
              icon="el-icon-copy-document"
              size="mini"
              type="text"
              @click="handleCopy(scope.row)"
            >复制硬件
            </el-button>
          </div>
          <div>
            <el-button
              v-hasPermi="['business:hardware:remove']"
              icon="el-icon-delete"
              size="mini"
              type="text"
              @click="handleDelete(scope.row)"
            >删除硬件
            </el-button>
          </div>
        </template>
      </el-table-column>
    </el-table>

    <el-row v-if="multipleSelect" :gutter="20">
      <el-col :offset="22" :span="1.5" style="margin-top: 20px">
        <el-button type="primary" @click="onMultipleSelectSure">确定</el-button>
      </el-col>
    </el-row>

    <pagination
      v-if="!multipleSelect"
      v-show="total>0"
      :limit.sync="queryParams.pageSize"
      :page.sync="queryParams.pageNum"
      :total="total"
      @pagination="getList"
    />

    <!-- 添加或修改硬件管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" append-to-body width="90%">
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-tabs>
          <el-tab-pane label="硬件信息">
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="硬件编号" prop="code">
                  <el-input v-model="form.code" placeholder="请输入硬件编号"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="硬件名称" prop="name">
                  <el-input v-model="form.name" placeholder="请输入硬件名称"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="产品" prop="productId">
                  <ChoiceProduct v-model="form.productId" />
                </el-form-item>
              </el-col>
              <!-- <el-col :span="12">
                <el-form-item label="产品名称" prop="productName">
                  <el-input v-model="form.productName" placeholder="请输入产品名称"/>
                </el-form-item>
              </el-col> -->
              <el-col :span="12">
                <el-form-item label="厂商名称" prop="factoryName">
                  <el-input v-model="form.factoryName" placeholder="请输入厂商名称"/>
                </el-form-item>
              </el-col>
              <!-- <el-col :span="12">
                <el-form-item label="厂商编号" prop="factoryId">
                  <el-input v-model="form.factoryId" placeholder="请输入厂商编号"/>
                </el-form-item>
              </el-col> -->
              <el-col :span="12">
                <el-form-item label="硬件描述" prop="description">
                  <el-input v-model="form.description" placeholder="请输入硬件描述"/>
                </el-form-item>
              </el-col>
            </el-row>

            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="硬件图片" prop="hardwareImg">
                  <image-upload v-model="form.hardwareImg"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="在线图片" prop="onlineImg">
                  <image-upload v-model="form.onlineImg"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="离线图片" prop="offlineImg">
                  <image-upload v-model="form.offlineImg"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="报警图片" prop="alarmImg">
                  <image-upload v-model="form.alarmImg"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="运行图片" prop="runningImg">
                  <image-upload v-model="form.runningImg"/>
                </el-form-item>
              </el-col>
              <!-- <el-col :span="12">
                <el-form-item label="删除标志" prop="delFlag">
                  <el-input v-model="form.delFlag" placeholder="请输入删除标志"/>
                </el-form-item>
              </el-col> -->
            </el-row>
          </el-tab-pane>
          <el-tab-pane label="参数信息">
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="读取命令" prop="readCommand">
                  <ReadCommand v-model="form.readCommand" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="校验方式" prop="checkMethod">
                  <el-input v-model="form.checkMethod" placeholder="请输入校验方式"/>
                </el-form-item>
              </el-col>
            </el-row>
          </el-tab-pane>
          <el-tab-pane label="硬件属性信息">
            <!-- <el-row :gutter="10" class="mb8">
              <el-col :span="1.5">
                <el-button icon="el-icon-plus" size="mini" type="primary" @click="handleAddBsHardwareProperty">添加
                </el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button icon="el-icon-delete" size="mini" type="danger" @click="handleDeleteBsHardwareProperty">删除
                </el-button>
              </el-col>
            </el-row> -->
            <el-table ref="bsHardwareProperty" :data="bsHardwarePropertyList"
                      :row-class-name="rowBsHardwarePropertyIndex" @selection-change="handleBsHardwarePropertySelectionChange">
              <!-- <el-table-column align="center" type="selection" width="50"/> -->
              <el-table-column align="center" label="序号" prop="index" width="50"/>
              <el-table-column label="属性编号" prop="code" min-width="150">
                <template slot-scope="scope">
                  <!-- <el-input v-model="scope.row.code" placeholder="请输入属性编号"/> -->
                  {{ scope.row.code }}
                </template>
              </el-table-column>
              <el-table-column label="属性名称" prop="name" min-width="150">
                <template slot-scope="scope">
                  <!-- <el-input v-model="scope.row.name" placeholder="请输入属性名称"/> -->
                  {{ scope.row.name }}
                </template>
              </el-table-column>
              <el-table-column label="属性单位" prop="unit" width="120">
                <template slot-scope="scope">
                  <!-- <el-input v-model="scope.row.unit" placeholder="请输入属性单位"/> -->
                  {{ scope.row.unit }}
                </template>
              </el-table-column>
              <el-table-column label="指令序号" prop="instructNum" width="100">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.instructNum" placeholder="请输入指令序号"/>
                </template>
              </el-table-column>
              <el-table-column label="读取位置" prop="readLocation" width="130">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.readLocation" placeholder="请输入读取位置"/>
                </template>
              </el-table-column>
              <el-table-column label="读取长度" prop="readLength" width="130">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.readLength" placeholder="请输入读取长度"/>
                </template>
              </el-table-column>
              <el-table-column label="扩大系数" prop="expandFactor" width="130">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.expandFactor" placeholder="请输入扩大系数"/>
                </template>
              </el-table-column>
              <el-table-column label="偏移量" prop="offsetValue" width="130">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.offsetValue" placeholder="请输入偏移量，默认0.0" type="number" step="0.01"/>
                </template>
              </el-table-column>
              <el-table-column label="是否小端" prop="isLittleEnd" width="90">
                <template slot-scope="scope">
                  <el-switch v-model="scope.row.isLittleEnd" active-value="1" inactive-value="0">
                  </el-switch>
                </template>
              </el-table-column>
              <el-table-column label="数据类型" prop="type" width="150">
                <template slot-scope="scope">
                  <el-select v-model="scope.row.type" placeholder="请选择数据类型">
                    <el-option
                      v-for="dict in dict.type.beta_hardware_data_type"
                      :key="dict.value"
                      :label="dict.label"
                      :value="dict.value"
                    ></el-option>
                  </el-select>
                </template>
              </el-table-column>
              <el-table-column label="数据序号" prop="serialNumber" width="150">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.serialNumber" placeholder="请输入数据序号"/>
                </template>
              </el-table-column>
            </el-table>
          </el-tab-pane>
        </el-tabs>
      </el-form>
      <div class="dialog-footer m-t p-r">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel" class="m-r">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {addHardware, delHardware, getHardware, listHardware, updateHardware} from "@/api/business/hardware";
import { getProduct } from '@/api/business/product'
import { ChoiceProduct } from '@/components/ProductManage'
import ReadCommand from './components/readCommand.vue'

export default {
  name: "Hardware",
  components: {
    ChoiceProduct,
    ReadCommand
  },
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
  dicts: ['beta_hardware_data_type'],
  data() {
    return {
      selection: [],
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 子表选中数据
      checkedBsHardwareProperty: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 硬件管理表格数据
      hardwareList: [],
      // 硬件属性表格数据
      bsHardwarePropertyList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        code: null,
        name: null,
        productId: null,
        productName: null,
        factoryId: null,
        factoryName: null,
        description: null,
        hardwareImg: null,
        onlineImg: null,
        offlineImg: null,
        alarmImg: null,
        runningImg: null,
        readCommand: null,
        checkMethod: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {}
    };
  },
  created() {
    this.getList();
  },
  watch: {
    'form.productId': function () {
      if (this.open) {
        console.log(this.form.productId)
        this.refBbsHardwarePropertyList()
      }
    }
  },
  methods: {
    refBbsHardwarePropertyList () {
      if (!this.form.productId) {
        return
      }
      var bsHardwarePropertyObj = {}
      for (var idx in this.bsHardwarePropertyList) {
        bsHardwarePropertyObj[this.bsHardwarePropertyList[idx].code] = this.bsHardwarePropertyList[idx]
      }
      getProduct(this.form.productId).then((response) => {
        var bsHardwarePropertyList = []
        console.log(response.data.properties)
        for (var idx in response.data.properties) {
          let obj = {};
          obj.code = response.data.properties[idx].code;
          obj.name = response.data.properties[idx].name;
          obj.unit = response.data.properties[idx].unit;
          if (bsHardwarePropertyObj[obj.code]) {
            obj.instructNum = bsHardwarePropertyObj[obj.code].instructNum;
            obj.readLocation = bsHardwarePropertyObj[obj.code].readLocation;
            obj.readLength = bsHardwarePropertyObj[obj.code].readLength
            obj.expandFactor = bsHardwarePropertyObj[obj.code].expandFactor
            obj.offsetValue = bsHardwarePropertyObj[obj.code].offsetValue || 0.0;
            obj.isLittleEnd = bsHardwarePropertyObj[obj.code].isLittleEnd
            obj.type = bsHardwarePropertyObj[obj.code].type;
            obj.serialNumber = bsHardwarePropertyObj[obj.code].serialNumber;
          } else {
            obj.instructNum = "";
            obj.readLocation = "";
            obj.readLength = "";
            obj.expandFactor = "";
            obj.offsetValue = 0.0;
            obj.isLittleEnd = 0;
            obj.type = response.data.properties[idx].type;
            obj.serialNumber = "";
          }
          bsHardwarePropertyList.push(obj);
        }
        this.$set(this, 'bsHardwarePropertyList', bsHardwarePropertyList)
      })
    },
    /** 查询硬件管理列表 */
    getList() {
      this.loading = true;
      listHardware(this.queryParams).then(response => {
        this.hardwareList = response.rows;
        this.total = response.total;
        this.loading = false;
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
        id: null,
        code: null,
        name: null,
        productId: null,
        productName: null,
        factoryId: null,
        factoryName: null,
        description: null,
        hardwareImg: null,
        onlineImg: null,
        offlineImg: null,
        alarmImg: null,
        runningImg: null,
        readCommand: null,
        checkMethod: null,
        delFlag: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      };
      this.bsHardwarePropertyList = [];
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
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    onRowClick(row) {
      if (!this.singleSelect) {
        return;
      }
      this.$emit('onSingleSelect', row)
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
      this.title = "添加硬件管理";
    },
    handleCopy (row) {
      this.reset();
      const id = row.id || this.ids
      getHardware(id).then(response => {
        response.data.id = null
        this.form = response.data;
        this.open = true;
        this.title = "复制硬件管理";
      });
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getHardware(id).then(response => {
        this.open = true;
        this.form = response.data;
        this.bsHardwarePropertyList = response.data.bsHardwarePropertyList;
        this.title = "修改硬件管理";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.form.bsHardwarePropertyList = this.bsHardwarePropertyList;
          if (this.form.id != null) {
            updateHardware(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addHardware(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除硬件管理编号为"' + ids + '"的数据项？').then(function () {
        return delHardware(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 硬件属性序号 */
    rowBsHardwarePropertyIndex({row, rowIndex}) {
      row.index = rowIndex + 1;
    },
    /** 硬件属性添加按钮操作 */
    handleAddBsHardwareProperty() {
      let obj = {};
      obj.code = "";
      obj.name = "";
      obj.unit = "";
      obj.instructNum = "";
      obj.readLocation = "";
      obj.readLength = "";
      obj.expandFactor = "";
      obj.offsetValue = 0.0;
      obj.isLittleEnd = "";
      obj.type = "";
      obj.serialNumber = "";
      this.bsHardwarePropertyList.push(obj);
    },
    /** 硬件属性删除按钮操作 */
    handleDeleteBsHardwareProperty() {
      if (this.checkedBsHardwareProperty.length == 0) {
        this.$modal.msgError("请先选择要删除的硬件属性数据");
      } else {
        const bsHardwarePropertyList = this.bsHardwarePropertyList;
        const checkedBsHardwareProperty = this.checkedBsHardwareProperty;
        this.bsHardwarePropertyList = bsHardwarePropertyList.filter(function (item) {
          return checkedBsHardwareProperty.indexOf(item.index) == -1
        });
      }
    },
    /** 复选框选中数据 */
    handleBsHardwarePropertySelectionChange(selection) {
      this.checkedBsHardwareProperty = selection.map(item => item.index)
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/hardware/export', {
        ...this.queryParams
      }, `hardware_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
