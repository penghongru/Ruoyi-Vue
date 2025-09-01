<template>
  <div class="app-container">
    <el-form v-show="showSearch" ref="queryForm" :inline="true" :model="queryParams" label-width="68px" size="small">
      <el-form-item label="硬件编号" prop="hardwareId">
        <el-input
          v-model="queryParams.hardwareId"
          clearable
          placeholder="请输入硬件编号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="属性编号" prop="code">
        <el-input
          v-model="queryParams.code"
          clearable
          placeholder="请输入属性编号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="属性名称" prop="name">
        <el-input
          v-model="queryParams.name"
          clearable
          placeholder="请输入属性名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="属性单位" prop="unit">
        <el-input
          v-model="queryParams.unit"
          clearable
          placeholder="请输入属性单位"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="指令序号" prop="instructNum">
        <el-input
          v-model="queryParams.instructNum"
          clearable
          placeholder="请输入指令序号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="读取位置" prop="readLocation">
        <el-input
          v-model="queryParams.readLocation"
          clearable
          placeholder="请输入读取位置"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="读取长度" prop="readLength">
        <el-input
          v-model="queryParams.readLength"
          clearable
          placeholder="请输入读取长度"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="是否小端" prop="isLittleEnd">
        <el-input
          v-model="queryParams.isLittleEnd"
          clearable
          placeholder="请输入是否小端"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="数据类型" prop="type">
        <el-select v-model="queryParams.type" clearable placeholder="请选择数据类型">
          <el-option
            v-for="dict in dict.type.beta_hardware_data_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="数据序号" prop="serialNumber">
        <el-input
          v-model="queryParams.serialNumber"
          clearable
          placeholder="请输入数据序号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button icon="el-icon-search" size="mini" type="primary" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:hardware_property:add']"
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
          v-hasPermi="['business:hardware_property:edit']"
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
          v-hasPermi="['business:hardware_property:remove']"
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
          v-hasPermi="['business:hardware_property:export']"
          icon="el-icon-download"
          plain
          size="mini"
          type="warning"
          :disabled="multiple"
          @click="handleExport"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="hardware_propertyList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column align="center" type="selection" width="55"/>
      <el-table-column align="center" label="编号" prop="id"/>
      <el-table-column align="center" label="硬件编号" prop="hardwareId"/>
      <el-table-column align="center" label="属性编号" prop="code"/>
      <el-table-column align="center" label="属性名称" prop="name"/>
      <el-table-column align="center" label="属性单位" prop="unit"/>
      <el-table-column align="center" label="指令序号" prop="instructNum"/>
      <el-table-column align="center" label="读取位置" prop="readLocation"/>
      <el-table-column align="center" label="读取长度" prop="readLength"/>
      <el-table-column align="center" label="扩大系数" prop="expandFactor"/>
      <el-table-column align="center" label="偏移量" prop="offsetValue"/>
      <el-table-column align="center" label="是否小端" prop="isLittleEnd"/>
      <el-table-column align="center" label="数据类型" prop="type">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.beta_hardware_data_type" :value="scope.row.type"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="数据序号" prop="serialNumber"/>
      <el-table-column align="center" class-name="small-padding fixed-width" label="操作">
        <template slot-scope="scope">
          <el-button
            v-hasPermi="['business:hardware_property:edit']"
            icon="el-icon-edit"
            size="mini"
            type="text"
            @click="handleUpdate(scope.row)"
          >修改
          </el-button>
          <el-button
            v-hasPermi="['business:hardware_property:remove']"
            icon="el-icon-delete"
            size="mini"
            type="text"
            @click="handleDelete(scope.row)"
          >删除
          </el-button>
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

    <!-- 添加或修改硬件属性对话框 -->
    <el-dialog :title="title" :visible.sync="open" append-to-body width="80vw">
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="硬件编号" prop="hardwareId">
              <el-input v-model="form.hardwareId" placeholder="请输入硬件编号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="属性编号" prop="code">
              <el-input v-model="form.code" placeholder="请输入属性编号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="属性名称" prop="name">
              <el-input v-model="form.name" placeholder="请输入属性名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="属性单位" prop="unit">
              <el-input v-model="form.unit" placeholder="请输入属性单位"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="指令序号" prop="instructNum">
              <el-input v-model="form.instructNum" placeholder="请输入指令序号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="读取位置" prop="readLocation">
              <el-input v-model="form.readLocation" placeholder="请输入读取位置"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="读取长度" prop="readLength">
              <el-input v-model="form.readLength" placeholder="请输入读取长度"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="扩大系数" prop="expandFactor">
              <el-input v-model="form.expandFactor" placeholder="请输入扩大系数" type="number" step="0.01"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="偏移量" prop="offsetValue">
              <el-input v-model="form.offsetValue" placeholder="请输入偏移量，默认为0.0" type="number" step="0.01"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="是否小端" prop="isLittleEnd">
              <el-input v-model="form.isLittleEnd" placeholder="请输入是否小端"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="数据类型" prop="type">
              <el-select v-model="form.type" placeholder="请选择数据类型">
                <el-option
                  v-for="dict in dict.type.beta_hardware_data_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="数据序号" prop="serialNumber">
              <el-input v-model="form.serialNumber" placeholder="请输入数据序号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="删除标志" prop="delFlag">
              <el-input v-model="form.delFlag" placeholder="请输入删除标志"/>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  addHardware_property,
  delHardware_property,
  getHardware_property,
  listHardware_property,
  updateHardware_property
} from "@/api/business/hardware_property";

export default {
  name: "Hardware_property",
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
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 硬件属性表格数据
      hardware_propertyList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        hardwareId: null,
        code: null,
        name: null,
        unit: null,
        instructNum: null,
        readLocation: null,
        readLength: null,
        expandFactor: null,
        offsetValue: 0.0,
        isLittleEnd: null,
        type: null,
        serialNumber: null,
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
  methods: {
    /** 查询硬件属性列表 */
    getList() {
      this.loading = true;
      listHardware_property(this.queryParams).then(response => {
        this.hardware_propertyList = response.rows;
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
        hardwareId: null,
        code: null,
        name: null,
        unit: null,
        instructNum: null,
        readLocation: null,
        readLength: null,
        expandFactor: null,
        offsetValue: 0.0,
        isLittleEnd: null,
        type: null,
        serialNumber: null,
        delFlag: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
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
      this.title = "添加硬件属性";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getHardware_property(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改硬件属性";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateHardware_property(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addHardware_property(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除硬件属性编号为"' + ids + '"的数据项？').then(function () {
        return delHardware_property(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/hardware_property/export', {
        ...this.queryParams
      }, `hardware_property_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
