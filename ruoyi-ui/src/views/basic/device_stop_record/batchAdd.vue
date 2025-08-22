<template>
  <el-dialog
    title="批量录入设备停机记录"
    :visible.sync="open"
    width="95%"
    append-to-body
    :close-on-click-modal="false"
    class="batch-add-dialog"
  >
    <!-- 操作按钮区域 -->
    <div class="batch-header">
      <div class="header-left">
        <el-button type="primary" icon="el-icon-plus" size="small" @click="showDeviceSelector">
          添加设备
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
        <span class="device-count">已添加设备：{{ deviceList.length }} 项</span>
      </div>
    </div>

    <!-- 批量录入表格 -->
    <el-table
      ref="batchTable"
      v-loading="loading"
      :data="deviceList"
      @selection-change="handleSelectionChange"
      height="400"
      style="margin-top: 10px; width: 100%;"
    >
      <el-table-column type="selection" width="50" align="center" />
      <el-table-column label="序号" type="index" width="60" align="center" />
      <el-table-column label="设备编号" align="center" prop="deviceCode" min-width="130" show-overflow-tooltip />
      <el-table-column label="设备名称" align="center" prop="deviceName" min-width="160" show-overflow-tooltip />
      <el-table-column label="设备型号" align="center" prop="deviceModel" min-width="120" show-overflow-tooltip />
      <el-table-column label="关联影响设备数" align="center" width="130">
        <template slot-scope="scope">
          <span style="color: #606266; font-weight: 500;">{{ scope.row.linkCount || 0 }}</span>
        </template>
      </el-table-column>
      <el-table-column label="停机开始时间" align="center" width="200">
        <template slot-scope="scope">
          <el-date-picker
            v-model="scope.row.startTime"
            type="datetime"
            placeholder="选择开始时间"
            size="small"
            style="width: 100%;"
            value-format="yyyy-MM-dd HH:mm:ss"
            format="yyyy-MM-dd HH:mm:ss"
            :picker-options="getStartTimePickerOptions(scope.row)"
            @change="handleStartTimeChange(scope.row, scope.$index)"
          />
        </template>
      </el-table-column>
      <el-table-column label="停机结束时间" align="center" width="200">
        <template slot-scope="scope">
          <el-date-picker
            v-model="scope.row.endTime"
            type="datetime"
            placeholder="选择结束时间"
            size="small"
            style="width: 100%;"
            value-format="yyyy-MM-dd HH:mm:ss"
            format="yyyy-MM-dd HH:mm:ss"
            :picker-options="getEndTimePickerOptions(scope.row)"
            @change="handleEndTimeChange(scope.row, scope.$index)"
          />
        </template>
      </el-table-column>
      <el-table-column label="记录时间" align="center" width="140">
        <template slot-scope="scope">
          <el-date-picker
            v-model="scope.row.recordTime"
            type="date"
            placeholder="选择记录时间"
            size="small"
            style="width: 100%;"
            value-format="yyyy-MM-dd"
            format="yyyy-MM-dd"
            @change="handleRecordTimeChange(scope.row, scope.$index)"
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
            @click="deleteDevice(scope.$index)"
          >删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 设备选择弹窗 -->
    <MultiChoiceProductionDevice
      :visible.sync="deviceSelectorVisible"
      @confirm="handleDeviceSelected"
    />

    <!-- 底部按钮 -->
    <div slot="footer" class="dialog-footer">
      <el-button type="primary" @click="submitBatch" :disabled="deviceList.length === 0">
        确定提交
      </el-button>
      <el-button @click="cancel">取 消</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { addDevice_stop_recordBatch } from "@/api/basic/device_stop_record";
import { MultiChoiceProductionDevice } from "@/components/ProductionDeviceManage";
import { parseTime } from "@/utils/ruoyi";

export default {
  name: 'BatchAddDeviceStopRecord',
  components: {
    MultiChoiceProductionDevice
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
      deviceSelectorVisible: false,
      deviceList: [], // 批量录入的设备停机数据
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
      this.deviceList = [];
      this.selectedRows = [];
    },

    /** 显示设备选择器 */
    showDeviceSelector() {
      this.deviceSelectorVisible = true;
    },

    /** 处理设备选择确认 */
    handleDeviceSelected(selectedDevices) {
      const now = new Date();
      const todayStart = this.parseTime(now, '{y}-{m}-{d} 08:00:00'); // 默认上午8点开始
      const todayEnd = this.parseTime(now, '{y}-{m}-{d} 18:00:00'); // 默认下午6点结束
      const recordTime = this.parseTime(now, '{y}-{m}-{d}'); // 当前日期
      const newDevices = []; // 新添加的设备
      const duplicateDevices = []; // 重复的设备

      selectedDevices.forEach(device => {
        // 检查是否已存在相同的设备（根据设备ID和名称判断）
        const exists = this.deviceList.some(item =>
          item.deviceId === device.id && item.deviceName === device.name
        );

        if (!exists) {
          // 添加新的设备停机记录
          const newDevice = {
            deviceId: device.id,
            deviceCode: device.code,
            deviceName: device.name,
            deviceModel: device.model || '',
            linkCount: device.affectDeviceCount || 0, // 默认关联影响设备数
            startTime: todayStart, // 默认开始时间为今天上午8点
            endTime: todayEnd, // 默认结束时间为今天下午6点
            recordTime: recordTime // 默认记录时间为当前日期
          };
          this.deviceList.push(newDevice);
          newDevices.push(device);
        } else {
          // 记录重复的设备
          duplicateDevices.push(device);
        }
      });

      // 显示操作结果提示
      this.showSelectionResult(newDevices, duplicateDevices);
    },

    /** 显示设备选择结果提示 */
    showSelectionResult(newDevices, duplicateDevices) {
      if (newDevices.length === 0 && duplicateDevices.length === 0) {
        return; // 没有选择任何设备
      }

      if (newDevices.length === 0 && duplicateDevices.length > 0) {
        // 全部都是重复的
        const duplicateList = duplicateDevices.map(d => `• ${d.name} (${d.code})`).join('<br/>');
        this.$alert(
          `<div style="text-align: left;">
            <p style="margin-bottom: 10px; color: #E6A23C; font-weight: 500;">
              <i class="el-icon-warning" style="margin-right: 5px;"></i>
              选择的 ${duplicateDevices.length} 个设备已存在于列表中：
            </p>
            <div style="background: #FDF6EC; padding: 10px; border-radius: 4px; border-left: 4px solid #E6A23C;">
              ${duplicateList}
            </div>
            <p style="margin-top: 10px; color: #909399; font-size: 12px;">
              提示：重复的设备已自动过滤，不会重复添加
            </p>
          </div>`,
          '设备重复提示',
          {
            dangerouslyUseHTMLString: true,
            type: 'warning'
          }
        );
      } else if (duplicateDevices.length > 0) {
        // 有新增也有重复的
        const newList = newDevices.map(d => `• ${d.name} (${d.code})`).join('<br/>');
        const duplicateList = duplicateDevices.map(d => `• ${d.name} (${d.code})`).join('<br/>');

        this.$alert(
          `<div style="text-align: left;">
            <p style="margin-bottom: 10px; color: #67C23A; font-weight: 500;">
              <i class="el-icon-success" style="margin-right: 5px;"></i>
              成功添加 ${newDevices.length} 个设备：
            </p>
            <div style="background: #F0F9FF; padding: 10px; border-radius: 4px; border-left: 4px solid #67C23A; margin-bottom: 15px;">
              ${newList}
            </div>
            <p style="margin-bottom: 10px; color: #E6A23C; font-weight: 500;">
              <i class="el-icon-warning" style="margin-right: 5px;"></i>
              以下 ${duplicateDevices.length} 个设备已存在，已自动过滤：
            </p>
            <div style="background: #FDF6EC; padding: 10px; border-radius: 4px; border-left: 4px solid #E6A23C;">
              ${duplicateList}
            </div>
          </div>`,
          '设备添加结果',
          {
            dangerouslyUseHTMLString: true,
            type: 'info'
          }
        );
      } else {
        // 全部都是新增的
        const newList = newDevices.map(d => `• ${d.name} (${d.code})`).join('<br/>');
        this.$alert(
          `<div style="text-align: left;">
            <p style="margin-bottom: 10px; color: #67C23A; font-weight: 500;">
              <i class="el-icon-success" style="margin-right: 5px;"></i>
              成功添加 ${newDevices.length} 个设备：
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

    /** 删除单个设备 */
    deleteDevice(index) {
      this.deviceList.splice(index, 1);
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

      this.$modal.confirm('确认删除选中的设备停机记录？').then(() => {
        // 从deviceList中移除选中的行
        this.selectedRows.forEach(row => {
          const index = this.deviceList.indexOf(row);
          if (index > -1) {
            this.deviceList.splice(index, 1);
          }
        });
        this.selectedRows = [];
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },

    /** 提交批量数据 */
    submitBatch() {
      if (this.deviceList.length === 0) {
        this.$modal.msgWarning("请至少添加一条设备停机记录");
        return;
      }

      // 验证必填字段
      for (let i = 0; i < this.deviceList.length; i++) {
        const item = this.deviceList[i];
        if (!item.startTime) {
          this.$modal.msgError(`第${i + 1}行的停机开始时间不能为空`);
          return;
        }
        if (!item.endTime) {
          this.$modal.msgError(`第${i + 1}行的停机结束时间不能为空`);
          return;
        }
        if (!item.recordTime) {
          this.$modal.msgError(`第${i + 1}行的记录时间不能为空`);
          return;
        }
        // 验证时间逻辑
        if (new Date(item.startTime) >= new Date(item.endTime)) {
          this.$modal.msgError(`第${i + 1}行的停机开始时间必须早于结束时间`);
          return;
        }
        // 验证时间格式和合理性
        const startTime = new Date(item.startTime);
        const endTime = new Date(item.endTime);
        const recordTime = new Date(item.recordTime);
        if (isNaN(startTime.getTime()) || isNaN(endTime.getTime()) || isNaN(recordTime.getTime())) {
          this.$modal.msgError(`第${i + 1}行的时间格式不正确`);
          return;
        }
      }

      // 构造提交数据
      const submitData = this.deviceList.map(item => ({
        deviceId: item.deviceId,
        deviceName: item.deviceName,
        model: item.deviceModel,
        linkCount: item.linkCount,
        startTime: item.startTime,
        endTime: item.endTime,
        recordTime: item.recordTime
      }));

      this.loading = true;
      addDevice_stop_recordBatch(submitData).then(response => {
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

    /** 记录时间变更处理 */
    handleRecordTimeChange(row, index) {
      if (row.recordTime) {
        // 当记录时间变更时，重置停机开始时间和结束时间到当天的默认时间
        const recordDate = row.recordTime;
        row.startTime = `${recordDate} 08:00:00`;
        row.endTime = `${recordDate} 18:00:00`;
      }
    },

    /** 停机开始时间变更处理 */
    handleStartTimeChange(row, index) {
      // 如果结束时间早于或等于开始时间，自动调整结束时间
      if (row.startTime && row.endTime && new Date(row.startTime) >= new Date(row.endTime)) {
        const startTime = new Date(row.startTime);
        startTime.setHours(startTime.getHours() + 1); // 结束时间比开始时间晚1小时
        row.endTime = this.parseTime(startTime, '{y}-{m}-{d} {h}:{i}:{s}');
      }
    },

    /** 停机结束时间变更处理 */
    handleEndTimeChange(row, index) {
      // 如果结束时间早于或等于开始时间，自动调整开始时间
      if (row.startTime && row.endTime && new Date(row.startTime) >= new Date(row.endTime)) {
        const endTime = new Date(row.endTime);
        endTime.setHours(endTime.getHours() - 1); // 开始时间比结束时间早1小时
        row.startTime = this.parseTime(endTime, '{y}-{m}-{d} {h}:{i}:{s}');
      }
    },

    /** 获取停机开始时间的选择器选项 */
    getStartTimePickerOptions(row) {
      if (!row.recordTime) {
        return {};
      }

      const recordDate = row.recordTime;
      const startOfDay = new Date(`${recordDate} 00:00:00`);
      const endOfDay = new Date(`${recordDate} 23:59:59`);

      return {
        disabledDate: (time) => {
          return time.getTime() < startOfDay.getTime() || time.getTime() > endOfDay.getTime();
        },
        selectableRange: '00:00:00 - 23:59:59'
      };
    },

    /** 获取停机结束时间的选择器选项 */
    getEndTimePickerOptions(row) {
      if (!row.recordTime) {
        return {};
      }

      const recordDate = row.recordTime;
      const startOfDay = new Date(`${recordDate} 00:00:00`);
      const endOfDay = new Date(`${recordDate} 23:59:59`);

      let disabledHours = [];
      let disabledMinutes = [];
      let disabledSeconds = [];

      if (row.startTime) {
        const startTime = new Date(row.startTime);
        const startHour = startTime.getHours();
        const startMinute = startTime.getMinutes();
        const startSecond = startTime.getSeconds();

        // 禁用早于开始时间的时分秒
        disabledHours = Array.from({length: startHour}, (_, i) => i);
        if (startHour < 24) {
          disabledMinutes = (hour) => {
            if (hour === startHour) {
              return Array.from({length: startMinute}, (_, i) => i);
            }
            return [];
          };
          disabledSeconds = (hour, minute) => {
            if (hour === startHour && minute === startMinute) {
              return Array.from({length: startSecond + 1}, (_, i) => i);
            }
            return [];
          };
        }
      }

      return {
        disabledDate: (time) => {
          return time.getTime() < startOfDay.getTime() || time.getTime() > endOfDay.getTime();
        },
        disabledHours: () => disabledHours,
        disabledMinutes: disabledMinutes,
        disabledSeconds: disabledSeconds,
        selectableRange: '00:00:00 - 23:59:59'
      };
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

.device-count {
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
