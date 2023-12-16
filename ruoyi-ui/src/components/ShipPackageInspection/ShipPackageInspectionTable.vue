<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="集装箱" prop="packageId" v-if="!dialog">
        <ship-package-select v-model="queryParams.packageId"/>
      </el-form-item>
      <el-form-item label="海运公司" prop="shipCompanyId">
        <ship-companyte-select v-model="queryParams.shipCompanyId"/>
      </el-form-item>
      <el-form-item label="汽运公司" prop="fleetId">
        <fleet-select v-model="queryParams.fleetId"/>
      </el-form-item>
      <el-form-item label="粘贴" prop="stick">
        <el-select v-model="queryParams.stick" placeholder="请选择是否粘贴" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_yes_no"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="打发泡" prop="foamFill">
        <el-select v-model="queryParams.foamFill" placeholder="请选择是否打发泡" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_yes_no"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="投药" prop="medicPut">
        <el-select v-model="queryParams.medicPut" placeholder="请选择是否投药" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_yes_no"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['transport:ship_package_inspection:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['transport:ship_package_inspection:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['transport:ship_package_inspection:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5" v-if="false">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['transport:ship_package_inspection:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="ship_package_inspectionList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="集装箱" align="center" prop="shipPackageInfo.packageNum" />
      <el-table-column label="质检日期" align="center" prop="inspectionDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.inspectionDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="车号" align="center" prop="carNum" />
      <el-table-column label="封号" align="center" prop="sealNum" />
      <el-table-column label="进港小号" align="center" prop="inboundTrumpet" />
      <el-table-column label="箱量" align="center" prop="packageCount" />
      <el-table-column label="箱重" align="center" prop="volume" />
      <el-table-column label="水分%" align="center" prop="moisture" />
      <el-table-column label="容重" align="center" prop="weight" />
      <el-table-column label="霉变与坏死粒%" align="center" prop="rotten" />
      <el-table-column label="其他粮质情况" align="center" prop="extQuality" />
      <el-table-column label="粮质分类" align="center" prop="qualityType" />
      <el-table-column label="产地" align="center" prop="origin" />
      <el-table-column label="海运公司" align="center" prop="shipCompanyInfo.name" />
      <el-table-column label="汽运公司" align="center" prop="fleetInfo.name" />
      <el-table-column label="是否粘贴" align="center" prop="stick">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_yes_no" :value="scope.row.stick"/>
        </template>
      </el-table-column>
      <el-table-column label="是否打发泡" align="center" prop="foamFill">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_yes_no" :value="scope.row.foamFill"/>
        </template>
      </el-table-column>
      <el-table-column label="是否投药" align="center" prop="medicPut">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_yes_no" :value="scope.row.medicPut"/>
        </template>
      </el-table-column>
      <el-table-column label="呕吐毒素检测" align="center" prop="vomit" />
      <el-table-column label="赤霉毒素检测" align="center" prop="gibberella" />
      <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column fixed="right" label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['transport:ship_package_inspection:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['transport:ship_package_inspection:remove']"
          >删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改装箱质检对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="40vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="120px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="集装箱" prop="packageId">
              <ship-package-select v-model="form.packageId" :disable="dialog"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="质检日期" prop="inspectionDate">
              <el-date-picker clearable
                              v-model="form.inspectionDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择质检日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="车号" prop="carNum">
              <el-input v-model="form.carNum" placeholder="请输入车号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="封号" prop="sealNum">
              <el-input v-model="form.sealNum" placeholder="请输入封号" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="进港小号" prop="inboundTrumpet">
              <el-input v-model="form.inboundTrumpet" placeholder="请输入进港小号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="箱量" prop="packageCount">
              <el-input v-model="form.packageCount" placeholder="请输入箱量" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="箱重" prop="volume">
              <el-input v-model="form.volume" placeholder="请输入箱重" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="水分%" prop="moisture">
              <el-input v-model="form.moisture" placeholder="请输入水分%" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="容重" prop="weight">
              <el-input v-model="form.weight" placeholder="请输入容重" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="霉变与坏死粒%" prop="rotten">
              <el-input v-model="form.rotten" placeholder="请输入霉变与坏死粒%" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="其他粮质情况" prop="extQuality">
              <el-input v-model="form.extQuality" placeholder="请输入其他粮质情况" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="产地" prop="origin">
              <el-input v-model="form.origin" placeholder="请输入产地" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="海运公司" prop="shipCompanyId">
              <ship-companyte-select v-model="form.shipCompanyId"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="汽运公司" prop="fleetId">
              <fleet-select v-model="form.fleetId"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="是否粘贴" prop="stick">
              <el-select v-model="form.stick" placeholder="请选择是否粘贴">
                <el-option
                  v-for="dict in dict.type.jiayuhua_yes_no"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否打发泡" prop="foamFill">
              <el-select v-model="form.foamFill" placeholder="请选择是否打发泡">
                <el-option
                  v-for="dict in dict.type.jiayuhua_yes_no"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="是否投药" prop="medicPut">
              <el-select v-model="form.medicPut" placeholder="请选择是否投药">
                <el-option
                  v-for="dict in dict.type.jiayuhua_yes_no"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="呕吐毒素检测" prop="vomit">
              <el-input v-model="form.vomit" placeholder="请输入呕吐毒素检测" />
            </el-form-item>

          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="赤霉毒素检测" prop="gibberella">
              <el-input v-model="form.gibberella" placeholder="请输入赤霉毒素检测" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入内容" />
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
import { listShip_package_inspection, getShip_package_inspection, delShip_package_inspection, addShip_package_inspection, updateShip_package_inspection } from "@/api/transport/ship_package_inspection";
import ShipPackageSelect from "@/components/ShipPackage/ShipPackageSelect.vue";
import ShipCompanyteSelect from "@/components/ShipCompany/ShipCompanyteSelect.vue";
import FleetSelect from "@/components/Fleet/FleetSelect.vue";

export default {
  props: {
    value: {
      type: Number
    },
    dialog: {
      type: Boolean,
      default: false,
    }
  },
  components: {FleetSelect, ShipCompanyteSelect, ShipPackageSelect},
  dicts: ['jiayuhua_yes_no'],
  data() {
    return {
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
      // 装箱质检表格数据
      ship_package_inspectionList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        packageId: this.value,
        inspectionDate: null,
        carNum: null,
        sealNum: null,
        inboundTrumpet: null,
        packageCount: null,
        volume: null,
        moisture: null,
        weight: null,
        rotten: null,
        extQuality: null,
        qualityType: null,
        origin: null,
        shipCompanyId: null,
        fleetId: null,
        stick: null,
        foamFill: null,
        medicPut: null,
        vomit: null,
        gibberella: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询装箱质检列表 */
    getList() {
      this.loading = true;
      listShip_package_inspection(this.queryParams).then(response => {
        this.ship_package_inspectionList = response.rows;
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
        packageId: this.value,
        inspectionDate: null,
        carNum: null,
        sealNum: null,
        inboundTrumpet: null,
        packageCount: null,
        volume: null,
        moisture: null,
        weight: null,
        rotten: null,
        extQuality: null,
        qualityType: null,
        origin: null,
        shipCompanyId: null,
        fleetId: null,
        stick: null,
        foamFill: null,
        medicPut: null,
        vomit: null,
        gibberella: null,
        remark: null,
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
      this.ids = selection.map(item => item.id)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加装箱质检";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getShip_package_inspection(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改装箱质检";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateShip_package_inspection(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addShip_package_inspection(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除装箱质检编号为"' + ids + '"的数据项？').then(function() {
        return delShip_package_inspection(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('transport/ship_package_inspection/export', {
        ...this.queryParams
      }, `ship_package_inspection_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
