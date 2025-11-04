<template>
  <div class="app-container">
    <!--    <el-form class="search-box" :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">-->
    <!--      <el-form-item label="电费配置编号" prop="code">-->
    <!--        <el-input-->
    <!--            v-model="queryParams.code"-->
    <!--            placeholder="请输入电费配置编号"-->
    <!--            clearable-->
    <!--            @keyup.enter.native="handleQuery"-->
    <!--        />-->
    <!--      </el-form-item>-->
    <!--      &lt;!&ndash; <el-form-item label="客户编号" prop="customerId">-->
    <!--        <el-input-->
    <!--            v-model="queryParams.customerId"-->
    <!--            placeholder="请输入客户编号"-->
    <!--            clearable-->
    <!--            @keyup.enter.native="handleQuery"-->
    <!--        />-->
    <!--      </el-form-item>-->
    <!--      <el-form-item label="客户名称" prop="customerName">-->
    <!--        <el-input-->
    <!--            v-model="queryParams.customerName"-->
    <!--            placeholder="请输入客户名称"-->
    <!--            clearable-->
    <!--            @keyup.enter.native="handleQuery"-->
    <!--        />-->
    <!--      </el-form-item>-->
    <!--      <el-form-item label="代理商编号" prop="agentId">-->
    <!--        <el-input-->
    <!--            v-model="queryParams.agentId"-->
    <!--            placeholder="请输入代理商编号"-->
    <!--            clearable-->
    <!--            @keyup.enter.native="handleQuery"-->
    <!--        />-->
    <!--      </el-form-item>-->
    <!--      <el-form-item label="代理商名称" prop="agentName">-->
    <!--        <el-input-->
    <!--            v-model="queryParams.agentName"-->
    <!--            placeholder="请输入代理商名称"-->
    <!--            clearable-->
    <!--            @keyup.enter.native="handleQuery"-->
    <!--        />-->
    <!--      </el-form-item> &ndash;&gt;-->
    <!--      <el-form-item label="电费价格" prop="value">-->
    <!--        <el-input-->
    <!--            v-model="queryParams.value"-->
    <!--            placeholder="请输入电费价格"-->
    <!--            clearable-->
    <!--            @keyup.enter.native="handleQuery"-->
    <!--        />-->
    <!--      </el-form-item>-->
    <!--      <el-form-item>-->
    <!--        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>-->
    <!--        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>-->
    <!--      </el-form-item>-->
    <!--    </el-form>-->

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-edit"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['basic:electricity_tariff:add']"
        >配置
        </el-button>
      </el-col>
      <!--      <el-col :span="1.5">-->
      <!--        <el-button-->
      <!--            type="success"-->
      <!--            plain-->
      <!--            icon="el-icon-edit"-->
      <!--            size="mini"-->
      <!--            :disabled="single"-->
      <!--            @click="handleUpdate"-->
      <!--            v-hasPermi="['basic:electricity_tariff:edit']"-->
      <!--        >修改</el-button>-->
      <!--      </el-col>-->
      <!--      <el-col :span="1.5">-->
      <!--        <el-button-->
      <!--            type="danger"-->
      <!--            plain-->
      <!--            icon="el-icon-delete"-->
      <!--            size="mini"-->
      <!--            :disabled="multiple"-->
      <!--            @click="handleDelete"-->
      <!--            v-hasPermi="['basic:electricity_tariff:remove']"-->
      <!--        >删除</el-button>-->
      <!--      </el-col>-->
      <!--      <el-col :span="1.5">-->
      <!--        <el-button-->
      <!--            type="warning"-->
      <!--            plain-->
      <!--            icon="el-icon-download"-->
      <!--            size="mini"-->
      <!--            @click="handleExport"-->
      <!--            v-hasPermi="['basic:electricity_tariff:export']"-->
      <!--        >导出</el-button>-->
      <!--      </el-col>-->
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="electricity_tariffList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column label="电费配置编号" align="center" prop="code" width="200"/>
      <el-table-column label="阶梯电费配置" align="left" min-width="600">
        <template slot-scope="scope">
          <div v-if="scope.row.tieredConfig">
            <el-tag
              v-for="(zone, index) in parseTieredConfig(scope.row.tieredConfig)"
              :key="index"
              type="info"
              size="small"
              style="margin-right: 8px; margin-bottom: 4px;"
            >
              <span v-if="zone.zoneName" style="font-weight: bold;">{{ zone.zoneName }}：</span>
              {{ zone.startTime }}-{{ zone.endTime }}
              <span style="color: #E6A23C; font-weight: bold;">{{ zone.price }}元/度</span>
            </el-tag>
          </div>
          <span v-else style="color: #909399;">未配置</span>
        </template>
      </el-table-column>
    </el-table>

    <el-row :gutter="20" v-if="multipleSelect">
      <el-col :span="1.5" :offset="22" style="margin-top: 20px">
        <el-button type="primary" @click="onMultipleSelectSure">确定</el-button>
      </el-col>
    </el-row>

    <!--    <pagination-->
    <!--        v-if="!multipleSelect"-->
    <!--        v-show="total>0"-->
    <!--        :total="total"-->
    <!--        :page.sync="queryParams.pageNum"-->
    <!--        :limit.sync="queryParams.pageSize"-->
    <!--        @pagination="getList"-->
    <!--    />-->

    <!-- 添加或修改电费配置对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="1000px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="120px" class="m-t-lg p-r-lg">
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="阶梯电费配置" required>
              <el-table :data="tieredZones" border style="width: 100%">
                <el-table-column label="分区名称" min-width="150">
                  <template slot-scope="scope">
                    <el-input
                      v-model="scope.row.zoneName"
                      placeholder="如：低谷时段"
                      size="small"
                    />
                  </template>
                </el-table-column>
                <el-table-column label="开始时间" min-width="150">
                  <template slot-scope="scope">
                    <el-time-select
                      v-model="scope.row.startTime"
                      :picker-options="{
                        start: '00:00',
                        step: '00:15',
                        end: '23:45'
                      }"
                      placeholder="选择时间"
                      size="small"
                      :disabled="scope.$index === 0"
                      @change="handleStartTimeChange(scope.$index)"
                      style="width: 100%;"
                    />
                  </template>
                </el-table-column>
                <el-table-column label="结束时间" min-width="150">
                  <template slot-scope="scope">
                    <el-time-select
                      v-model="scope.row.endTime"
                      :picker-options="{
                        start: '00:00',
                        step: '00:15',
                        end: '24:00'
                      }"
                      placeholder="选择时间"
                      size="small"
                      @change="handleEndTimeChange(scope.$index)"
                      style="width: 100%;"
                    />
                  </template>
                </el-table-column>
                <el-table-column label="电费价格（元/度）" min-width="180">
                  <template slot-scope="scope">
                    <el-input
                      v-model="scope.row.price"
                      placeholder="请输入价格"
                      size="small"
                      type="number"
                      step="0.01"
                    >
                      <template slot="append">元/度</template>
                    </el-input>
                  </template>
                </el-table-column>
                <el-table-column label="操作" width="100" align="center" fixed="right">
                  <template slot-scope="scope">
                    <el-button
                      size="mini"
                      type="text"
                      icon="el-icon-delete"
                      @click="handleDeleteZone(scope.$index)"
                      :disabled="tieredZones.length <= 1"
                    >删除</el-button>
                  </template>
                </el-table-column>
              </el-table>
              <el-button
                type="primary"
                size="small"
                icon="el-icon-plus"
                style="margin-top: 10px;"
                @click="handleAddZone"
              >
                添加时段
              </el-button>
              <div style="margin-top: 10px; color: #E6A23C; font-size: 12px;">
                <i class="el-icon-warning"></i>
                提示：时段必须完整覆盖00:00-24:00，不能有缺失。分区遵循前闭后开原则。
              </div>
              <div v-if="tieredValidationError" style="margin-top: 5px; color: #F56C6C; font-size: 12px;">
                <i class="el-icon-error"></i>
                {{ tieredValidationError }}
              </div>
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
  addElectricity_tariff,
  delElectricity_tariff,
  getElectricity_tariff,
  listElectricity_tariff,
  updateElectricity_tariff
} from "@/api/basic/electricity_tariff";

export default {
  name: "Electricity_tariff",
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
      // 电费配置表格数据
      electricity_tariffList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 1,
        code: null,
        customerId: null,
        customerName: null,
        agentId: null,
        agentName: null,
        value: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {},
      // 阶梯电费时段配置
      tieredZones: [],
      // 阶梯电费验证错误信息
      tieredValidationError: ''
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 解析阶梯电费配置 */
    parseTieredConfig(tieredConfigStr) {
      if (!tieredConfigStr) {
        return [];
      }
      try {
        return JSON.parse(tieredConfigStr);
      } catch (e) {
        console.error('解析阶梯电费配置失败:', e);
        return [];
      }
    },
    /** 查询电费配置列表 */
    getList() {
      this.loading = true;
      listElectricity_tariff(this.queryParams).then(response => {
        this.electricity_tariffList = response.rows;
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
        customerId: null,
        customerName: null,
        agentId: null,
        agentName: null,
        value: null,
        tieredConfig: null,
        delFlag: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      };
      this.tieredZones = [];
      this.tieredValidationError = '';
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

      // 检查是否已有配置数据
      if (this.electricity_tariffList && this.electricity_tariffList.length > 0) {
        // 如果已有配置，则加载现有配置进行修改
        const existingConfig = this.electricity_tariffList[0];
        this.form = { ...existingConfig };
        this.title = "修改电费配置";

        // 解析阶梯电费配置
        if (this.form.tieredConfig) {
          try {
            this.tieredZones = JSON.parse(this.form.tieredConfig);
          } catch (e) {
            console.error('解析阶梯电费配置失败:', e);
            // 如果解析失败，初始化一个默认时段
            this.tieredZones = [{
              zoneName: '',
              startTime: '00:00',
              endTime: '24:00',
              price: null
            }];
          }
        } else {
          // 如果没有配置，初始化一个默认时段
          this.tieredZones = [{
            zoneName: '',
            startTime: '00:00',
            endTime: '24:00',
            price: null
          }];
        }
      } else {
        // 如果没有配置，则新增
        this.title = "添加电费配置";
        // 初始化一个默认时段
        this.tieredZones = [{
          zoneName: '',
          startTime: '00:00',
          endTime: '24:00',
          price: null
        }];
      }

      this.open = true;
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getElectricity_tariff(id).then(response => {
        this.form = response.data;

        // 解析阶梯电费配置
        if (this.form.tieredConfig) {
          try {
            this.tieredZones = JSON.parse(this.form.tieredConfig);
          } catch (e) {
            console.error('解析阶梯电费配置失败:', e);
            // 如果解析失败，初始化一个默认时段
            this.tieredZones = [{
              zoneName: '',
              startTime: '00:00',
              endTime: '24:00',
              price: null
            }];
          }
        } else {
          // 如果没有配置，初始化一个默认时段
          this.tieredZones = [{
            zoneName: '',
            startTime: '00:00',
            endTime: '24:00',
            price: null
          }];
        }

        this.open = true;
        this.title = "修改电费配置";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          // 验证阶梯电费配置
          const validation = this.validateTieredZones();
          if (!validation.valid) {
            this.tieredValidationError = validation.message;
            return;
          }

          // 将阶梯配置转换为JSON字符串
          this.form.tieredConfig = JSON.stringify(this.tieredZones);

          if (this.form.id != null) {
            updateElectricity_tariff(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addElectricity_tariff(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除电费配置编号为"' + ids + '"的数据项？').then(function () {
        return delElectricity_tariff(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('basic/electricity_tariff/export', {
        ...this.queryParams
      }, `electricity_tariff_${new Date().getTime()}.xlsx`)
    },

    /** 添加时段 */
    handleAddZone() {
      const lastZone = this.tieredZones[this.tieredZones.length - 1];
      const newZone = {
        zoneName: '',
        startTime: lastZone ? lastZone.endTime : '00:00',
        endTime: '24:00',
        price: null
      };
      this.tieredZones.push(newZone);
      this.tieredValidationError = '';
    },

    /** 删除时段 */
    handleDeleteZone(index) {
      if (this.tieredZones.length <= 1) {
        this.$message.warning('至少保留一个时段');
        return;
      }
      this.tieredZones.splice(index, 1);
      this.tieredValidationError = '';
    },

    /** 开始时间变化处理 */
    handleStartTimeChange(index) {
      // 第一个时段的开始时间固定为00:00
      if (index === 0) {
        this.tieredZones[0].startTime = '00:00';
      }
      this.tieredValidationError = '';
    },

    /** 结束时间变化处理 */
    handleEndTimeChange(index) {
      // 自动更新下一个时段的开始时间
      if (index < this.tieredZones.length - 1) {
        this.tieredZones[index + 1].startTime = this.tieredZones[index].endTime;
      }
      this.tieredValidationError = '';
    },

    /** 验证阶梯时段配置 */
    validateTieredZones() {
      if (!this.tieredZones || this.tieredZones.length === 0) {
        return { valid: false, message: '请至少配置一个时段' };
      }

      // 验证每个时段的数据完整性
      for (let i = 0; i < this.tieredZones.length; i++) {
        const zone = this.tieredZones[i];

        if (!zone.startTime) {
          return { valid: false, message: `第${i + 1}个时段的开始时间不能为空` };
        }
        if (!zone.endTime) {
          return { valid: false, message: `第${i + 1}个时段的结束时间不能为空` };
        }
        if (!zone.price || zone.price <= 0) {
          return { valid: false, message: `第${i + 1}个时段的电费价格必须大于0` };
        }

        // 验证时间格式
        const startParts = zone.startTime.split(':');
        const endParts = zone.endTime.split(':');
        if (startParts.length !== 2 || endParts.length !== 2) {
          return { valid: false, message: `第${i + 1}个时段的时间格式不正确` };
        }

        // 验证开始时间小于结束时间
        const startMinutes = parseInt(startParts[0]) * 60 + parseInt(startParts[1]);
        const endMinutes = parseInt(endParts[0]) * 60 + parseInt(endParts[1]);
        if (startMinutes >= endMinutes) {
          return { valid: false, message: `第${i + 1}个时段的开始时间必须小于结束时间` };
        }
      }

      // 验证时段连续性
      for (let i = 0; i < this.tieredZones.length - 1; i++) {
        if (this.tieredZones[i].endTime !== this.tieredZones[i + 1].startTime) {
          return { valid: false, message: `第${i + 1}个时段和第${i + 2}个时段之间存在时间缺失` };
        }
      }

      // 验证第一个时段从00:00开始
      if (this.tieredZones[0].startTime !== '00:00') {
        return { valid: false, message: '第一个时段必须从00:00开始' };
      }

      // 验证最后一个时段到24:00结束
      const lastZone = this.tieredZones[this.tieredZones.length - 1];
      if (lastZone.endTime !== '24:00') {
        return { valid: false, message: '最后一个时段必须到24:00结束' };
      }

      return { valid: true, message: '' };
    }
  }
};
</script>
