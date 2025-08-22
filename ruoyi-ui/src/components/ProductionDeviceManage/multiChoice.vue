<template>
  <div>
    <!-- 设备选择弹窗 -->
    <el-dialog title="选择设备" :visible.sync="open" width="80%" append-to-body>
      <!-- 搜索条件 -->
      <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" label-width="68px">
        <el-form-item label="设备名称" prop="name">
          <el-input
            v-model="queryParams.name"
            placeholder="请输入设备名称"
            clearable
            @keyup.enter.native="getList"
          />
        </el-form-item>
        <el-form-item label="设备型号" prop="model">
          <el-input
            v-model="queryParams.model"
            placeholder="请输入设备型号"
            clearable
            @keyup.enter.native="getList"
          />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="el-icon-search" size="mini" @click="getList">搜索</el-button>
          <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-form>

      <!-- 设备列表 -->
      <el-table
        v-loading="loading"
        :data="dataList"
        @selection-change="handleSelectionChange"
        height="400"
      >
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="设备编号" align="center" prop="code" />
        <el-table-column label="设备名称" align="center" prop="name" />
        <el-table-column label="设备型号" align="center" prop="model" />
        <el-table-column label="功能描述" align="center" prop="description" show-overflow-tooltip />
        <el-table-column label="安装时间" align="center" prop="installDate" width="120">
          <template slot-scope="scope">
            {{ parseTime(scope.row.installDate, '{y}-{m}-{d}') }}
          </template>
        </el-table-column>
        <el-table-column label="影响设备数" align="center" prop="affectDeviceCount" />
      </el-table>

      <!-- 分页 -->
      <pagination
        v-show="total > 0"
        :total="total"
        :page.sync="queryParams.pageNum"
        :limit.sync="queryParams.pageSize"
        @pagination="getList"
      />

      <!-- 底部按钮 -->
      <div slot="footer" class="dialog-footer">
        <div class="selection-info">
          <span v-if="selectedDevices.length > 0" class="selected-count">
            <i class="el-icon-check"></i>
            已选择 {{ selectedDevices.length }} 个设备
          </span>
          <span v-else class="no-selection">
            请选择需要添加的设备
          </span>
        </div>
        <div class="dialog-buttons">
          <el-button 
            type="primary" 
            @click="confirmSelection"
            :disabled="selectedDevices.length === 0"
          >
            确定选择 ({{ selectedDevices.length }})
          </el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listProduction_device } from "@/api/basic/production_device";
import { parseTime } from "@/utils/ruoyi";

export default {
  name: 'MultiChoiceProductionDevice',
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
      dataList: [],
      total: 0,
      selectedDevices: [], // 选中的设备列表
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        name: null,
        model: null
      }
    }
  },
  watch: {
    visible(val) {
      this.open = val;
      if (val) {
        this.getList();
      }
    },
    open(val) {
      if (!val) {
        this.$emit('update:visible', false);
        this.resetSelection();
      }
    }
  },
  methods: {
    /** 查询生产设备列表 */
    getList() {
      this.loading = true;
      listProduction_device(this.queryParams).then(response => {
        this.dataList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    
    /** 重置查询条件 */
    resetQuery() {
      this.queryParams = {
        pageNum: 1,
        pageSize: 10,
        name: null,
        model: null
      };
      this.getList();
    },
    
    /** 多选框选中数据 */
    handleSelectionChange(selection) {
      this.selectedDevices = selection;
    },
    
    /** 确认选择 */
    confirmSelection() {
      if (this.selectedDevices.length === 0) {
        this.$modal.msgWarning("请至少选择一个设备");
        return;
      }
      
      // 显示选择确认信息
      const deviceNames = this.selectedDevices.map(d => d.name).join('、');
      console.log(`用户选择了 ${this.selectedDevices.length} 个设备：${deviceNames}`);
      
      // 发送选中的设备数据给父组件
      this.$emit('confirm', this.selectedDevices);
      this.cancel();
    },
    
    /** 取消选择 */
    cancel() {
      this.open = false;
      this.resetSelection();
    },
    
    /** 重置选择 */
    resetSelection() {
      this.selectedDevices = [];
      this.$refs.queryForm && this.$refs.queryForm.resetFields();
    },

    /** 时间格式化 */
    parseTime
  }
}
</script>

<style scoped>
.dialog-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 15px 0 0 0;
  border-top: 1px solid #EBEEF5;
  margin-top: 15px;
}

.selection-info {
  flex: 1;
  text-align: left;
}

.selected-count {
  color: #67C23A;
  font-weight: 500;
  font-size: 14px;
}

.selected-count i {
  margin-right: 5px;
}

.no-selection {
  color: #909399;
  font-size: 14px;
}

.dialog-buttons {
  display: flex;
  gap: 10px;
}
</style>
