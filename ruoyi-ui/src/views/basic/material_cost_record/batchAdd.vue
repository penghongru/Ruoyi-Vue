<template>
  <el-dialog
    title="批量录入物料增领"
    :visible.sync="open"
    width="95%"
    append-to-body
    :close-on-click-modal="false"
    class="batch-add-dialog"
  >
    <!-- 操作按钮区域 -->
    <div class="batch-header">
      <div class="header-left">
        <el-button type="primary" icon="el-icon-plus" size="small" @click="showMaterialSelector">
          添加物料
        </el-button>
        <el-button
          type="danger"
          icon="el-icon-delete"
          size="small"
          :disabled="selectedRows.length === 0"
          @click="batchDelete"
          plain
        >
          批量删除 ({{ selectedRows.length }})
        </el-button>
      </div>
      <div class="header-right">
        <span class="material-count">已添加物料：{{ materialList.length }} 项</span>
      </div>
    </div>

    <!-- 批量录入表格 -->
    <el-table
      ref="batchTable"
      v-loading="loading"
      :data="materialList"
      @selection-change="handleSelectionChange"
      height="400"
      style="margin-top: 10px; width: 100%;"
    >
      <el-table-column type="selection" width="50" align="center" />
      <el-table-column label="序号" type="index" width="60" align="center" />
      <el-table-column label="物料编码" align="center" prop="materialCode" min-width="160" show-overflow-tooltip />
      <el-table-column label="物料规格" align="center" prop="materialSpec" min-width="120" show-overflow-tooltip />
      <el-table-column label="物料价格" align="center" prop="materialPrice" width="100">
        <template slot-scope="scope">
          <span style="color: #E6A23C; font-weight: 500;">¥{{ scope.row.materialPrice }}</span>
        </template>
      </el-table-column>
      <el-table-column label="增领数量" align="center" width="130">
        <template slot-scope="scope">
          <el-input-number
            v-model="scope.row.count"
            :min="0"
            :precision="0"
            size="small"
            style="width: 100%;"
            controls-position="right"
          />
        </template>
      </el-table-column>
      <el-table-column label="增领原因" align="center" min-width="140">
        <template slot-scope="scope">
          <el-select v-model="scope.row.reason" placeholder="请选择" size="small" style="width: 100%;">
            <el-option
              v-for="dict in dict.type.beta_material_cost_reason"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            />
          </el-select>
        </template>
      </el-table-column>

      <el-table-column label="生产设备" align="center" min-width="140">
        <template slot-scope="scope">
          <div v-if="scope.row.reason === '生成不良'">
            <ChoiceDevice v-model="scope.row.productionDeviceId" :obj="scope.row" name-key="productionDeviceName" placeholder="请选择生产设备" />
          </div>
        </template>
      </el-table-column>

      <!-- <el-table-column label="损耗原因" align="center" min-width="140">
        <template slot-scope="scope">
          <div v-if="scope.row.reason === '其他'">
            <el-input v-model="scope.row.reasonRemark" type="textarea" :autosize="{ minRows: 2, maxRows: 4}" placeholder="请输入损耗原因" />
          </div>
        </template>
      </el-table-column> -->

      <el-table-column label="日期" align="center" width="160">
        <template slot-scope="scope">
          <el-date-picker
            v-model="scope.row.day"
            type="date"
            placeholder="选择日期"
            size="small"
            style="width: 100%;"
            value-format="yyyy-MM-dd"
          />
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" width="80" fixed="right">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            style="color: #F56C6C;"
            @click="deleteMaterial(scope.$index)"
          >删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 物料选择弹窗 -->
    <MultiChoiceMaterialConfig
      :visible.sync="materialSelectorVisible"
      @confirm="handleMaterialSelected"
    />

    <!-- 底部按钮 -->
    <div slot="footer" class="dialog-footer">
      <el-button type="primary" @click="submitBatch" :disabled="materialList.length === 0">
        确定提交
      </el-button>
      <el-button @click="cancel">取 消</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { addMaterial_cost_recordBatch } from "@/api/basic/material_cost_record";
import { MultiChoiceMaterialConfig } from "@/components/MaterialManage";
import { parseTime } from "@/utils/ruoyi";
import { ChoiceDevice } from "@/components/DeviceManage";

export default {
  name: 'BatchAddMaterialCostRecord',
  dicts: ['beta_material_cost_reason'],
  components: {
    MultiChoiceMaterialConfig,
    ChoiceDevice
  },
  props: {
    visible: {
      type: Boolean,
      default: false
    }
  },
  data() {
    return {
      loading: false,
      open: false,
      materialSelectorVisible: false,
      materialList: [], // 批量录入的物料增领数据
      selectedRows: [] // 选中的行
    }
  },
  watch: {
    visible(val) {
      this.open = val;
      if (val) {
        this.reset();
      }
    },
    open(val) {
      if (!val) {
        this.$emit('update:visible', false);
      }
    }
  },
  methods: {
    /** 重置数据 */
    reset() {
      this.materialList = [];
      this.selectedRows = [];
    },

    /** 显示物料选择器 */
    showMaterialSelector() {
      this.materialSelectorVisible = true;
    },

    /** 处理物料选择确认 */
    handleMaterialSelected(selectedMaterials) {
      const today = this.parseTime(new Date(), '{y}-{m}-{d}');
      const newMaterials = []; // 新添加的物料
      const duplicateMaterials = []; // 重复的物料

      selectedMaterials.forEach(material => {
        // 检查是否已存在相同的物料（根据物料ID和名称判断）
        const exists = this.materialList.some(item =>
          item.materialId === material.id && item.materialName === material.name
        );

        if (!exists) {
          // 添加新的物料增领记录
          const newMaterial = {
            materialId: material.id,
            materialCode: material.code,
            materialName: material.name,
            materialSpec: material.spec || '',
            materialPrice: material.price || 0,
            count: 1, // 默认数量为1
            reason: '', // 默认增领原因为空
            day: today // 默认日期为今天
          };
          this.materialList.push(newMaterial);
          newMaterials.push(material);
        } else {
          // 记录重复的物料
          duplicateMaterials.push(material);
        }
      });

      // 显示操作结果提示
      this.showSelectionResult(newMaterials, duplicateMaterials);
    },

    /** 显示物料选择结果提示 */
    showSelectionResult(newMaterials, duplicateMaterials) {
      if (newMaterials.length === 0 && duplicateMaterials.length === 0) {
        return; // 没有选择任何物料
      }

      if (newMaterials.length === 0 && duplicateMaterials.length > 0) {
        // 全部都是重复的
        const duplicateList = duplicateMaterials.map(m => `• ${m.name} (${m.code})`).join('<br/>');
        this.$alert(
          `<div style="text-align: left;">
            <p style="margin-bottom: 10px; color: #E6A23C; font-weight: 500;">
              <i class="el-icon-warning" style="margin-right: 5px;"></i>
              选择的 ${duplicateMaterials.length} 个物料已存在于列表中：
            </p>
            <div style="background: #FDF6EC; padding: 10px; border-radius: 4px; border-left: 4px solid #E6A23C;">
              ${duplicateList}
            </div>
            <p style="margin-top: 10px; color: #909399; font-size: 12px;">
              提示：重复的物料已自动过滤，不会重复添加
            </p>
          </div>`,
          '物料重复提示',
          {
            dangerouslyUseHTMLString: true,
            type: 'warning'
          }
        );
      } else if (duplicateMaterials.length > 0) {
        // 有新增也有重复的
        const newList = newMaterials.map(m => `• ${m.name} (${m.code})`).join('<br/>');
        const duplicateList = duplicateMaterials.map(m => `• ${m.name} (${m.code})`).join('<br/>');

        this.$alert(
          `<div style="text-align: left;">
            <p style="margin-bottom: 10px; color: #67C23A; font-weight: 500;">
              <i class="el-icon-success" style="margin-right: 5px;"></i>
              成功添加 ${newMaterials.length} 个物料：
            </p>
            <div style="background: #F0F9FF; padding: 10px; border-radius: 4px; border-left: 4px solid #67C23A; margin-bottom: 15px;">
              ${newList}
            </div>
            <p style="margin-bottom: 10px; color: #E6A23C; font-weight: 500;">
              <i class="el-icon-warning" style="margin-right: 5px;"></i>
              以下 ${duplicateMaterials.length} 个物料已存在，已自动过滤：
            </p>
            <div style="background: #FDF6EC; padding: 10px; border-radius: 4px; border-left: 4px solid #E6A23C;">
              ${duplicateList}
            </div>
          </div>`,
          '物料添加结果',
          {
            dangerouslyUseHTMLString: true,
            type: 'info'
          }
        );
      } else {
        // 全部都是新增的
        const newList = newMaterials.map(m => `• ${m.name} (${m.code})`).join('<br/>');
        this.$alert(
          `<div style="text-align: left;">
            <p style="margin-bottom: 10px; color: #67C23A; font-weight: 500;">
              <i class="el-icon-success" style="margin-right: 5px;"></i>
              成功添加 ${newMaterials.length} 个物料：
            </p>
            <div style="background: #F0F9FF; padding: 10px; border-radius: 4px; border-left: 4px solid #67C23A;">
              ${newList}
            </div>
          </div>`,
          '添加成功',
          {
            dangerouslyUseHTMLString: true,
            type: 'success'
          }
        );
      }
    },

    /** 删除单个物料 */
    deleteMaterial(index) {
      this.materialList.splice(index, 1);
    },

    /** 多选框选中数据 */
    handleSelectionChange(selection) {
      this.selectedRows = selection;
    },

    /** 批量删除 */
    batchDelete() {
      if (this.selectedRows.length === 0) {
        this.$modal.msgWarning("请选择要删除的数据");
        return;
      }

      this.$modal.confirm('确认删除选中的物料增领记录？').then(() => {
        // 从materialList中移除选中的行
        this.selectedRows.forEach(row => {
          const index = this.materialList.indexOf(row);
          if (index > -1) {
            this.materialList.splice(index, 1);
          }
        });
        this.selectedRows = [];
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },

    /** 提交批量数据 */
    submitBatch() {
      if (this.materialList.length === 0) {
        this.$modal.msgWarning("请至少添加一条物料增领记录");
        return;
      }

      // 验证必填字段
      for (let i = 0; i < this.materialList.length; i++) {
        const item = this.materialList[i];
        if (!item.count || item.count <= 0) {
          this.$modal.msgError(`第${i + 1}行的增领数量不能为空或小于等于0`);
          return;
        }
        if (!item.reason) {
          this.$modal.msgError(`第${i + 1}行的增领原因不能为空`);
          return;
        }
        if (!item.day) {
          this.$modal.msgError(`第${i + 1}行的日期不能为空`);
          return;
        }
      }

      // 构造提交数据
      const submitData = this.materialList.map(item => ({
        materialId: item.materialId,
        name: item.materialCode, // 使用物料编码而不是物料名称
        price: item.materialPrice,
        count: item.count,
        reason: item.reason,
        reasonRemark: item.reasonRemark,
        productionDeviceId: item.productionDeviceId,
        productionDeviceName: item.productionDeviceName,
        day: item.day
      }));

      this.loading = true;
      addMaterial_cost_recordBatch(submitData).then(response => {
        this.$modal.msgSuccess("批量新增成功");
        this.loading = false;
        this.$emit('success');
        this.cancel();
      }).catch(() => {
        this.loading = false;
      });
    },

    /** 取消 */
    cancel() {
      this.open = false;
      this.reset();
    },

    /** 时间格式化 */
    parseTime
  }
}
</script>

<style scoped>
.batch-header {
  margin-bottom: 15px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 10px 0;
  border-bottom: 1px solid #EBEEF5;
}

.header-left {
  display: flex;
  gap: 10px;
  align-items: center;
}

.header-right {
  display: flex;
  align-items: center;
}

.material-count {
  color: #909399;
  font-size: 14px;
  font-weight: 500;
}

.dialog-footer {
  text-align: center;
  margin-top: 20px;
}

/* 优化表格显示 */
::v-deep .el-table {
  border: 1px solid #EBEEF5;
}

::v-deep .el-table th {
  background-color: #F5F7FA;
  font-weight: 600;
  color: #303133;
}

::v-deep .el-table td {
  padding: 8px 0;
}

/* 优化输入框和选择器在表格中的显示 */
::v-deep .el-input-number {
  width: 100% !important;
}

::v-deep .el-input-number .el-input__inner {
  text-align: center;
}

::v-deep .el-select {
  width: 100% !important;
}

::v-deep .el-date-editor {
  width: 100% !important;
}

/* 弹窗样式优化 */
::v-deep .batch-add-dialog .el-dialog__body {
  padding: 20px;
  max-height: 70vh;
  overflow-y: auto;
}

::v-deep .batch-add-dialog .el-dialog__header {
  background-color: #F5F7FA;
  border-bottom: 1px solid #EBEEF5;
}

::v-deep .batch-add-dialog .el-dialog__title {
  font-weight: 600;
  color: #303133;
}
</style>
