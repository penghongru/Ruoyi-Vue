<template>
  <el-dialog
    title="选择待审批数据"
    :visible.sync="visible"
    width="80%"
    append-to-body
    :close-on-click-modal="false"
    @close="handleClose"
  >
    <div class="data-selector">
      <!-- 搜索区域 -->
      <div class="search-area">
        <el-form :inline="true" :model="queryParams" class="demo-form-inline">
          <el-form-item label="关键词">
            <el-input
              v-model="queryParams.keyword"
              placeholder="请输入关键词搜索"
              clearable
              size="small"
              style="width: 200px"
              @keyup.enter.native="handleQuery"
            />
          </el-form-item>
          <el-form-item>
            <el-button type="primary" icon="el-icon-search" size="small" @click="handleQuery">搜索</el-button>
            <el-button icon="el-icon-refresh" size="small" @click="resetQuery">重置</el-button>
          </el-form-item>
        </el-form>
      </div>

      <!-- 数据表格 -->
      <el-table
        v-loading="loading"
        :data="dataList"
        @selection-change="handleSelectionChange"
        @row-click="handleRowClick"
        height="400px"
      >
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="序号" type="index" width="50" align="center" />

        <!-- 动态列，根据审批类型显示不同字段 -->
        <template v-if="approvalType === 'production_record'">
          <el-table-column label="记录编号" prop="code" width="140" />
          <el-table-column label="客户名称" prop="customerName" width="150" />
          <el-table-column label="产值" prop="productionValue" width="100">
            <template slot-scope="scope">
              {{ scope.row.productionValue }}元
            </template>
          </el-table-column>
          <el-table-column label="记录日期" prop="recordDay" width="120">
            <template slot-scope="scope">
              {{ parseTime(scope.row.recordDay, '{y}-{m}-{d}') }}
            </template>
          </el-table-column>
          <el-table-column label="审批状态" prop="approvalStatus" width="100">
            <template slot-scope="scope">
              <el-tag :type="scope.row.approvalStatus === '已审批' ? 'success' : 'warning'" size="mini">
                {{ scope.row.approvalStatus || '待审批' }}
              </el-tag>
            </template>
          </el-table-column>
        </template>

        <template v-else-if="approvalType === 'material_loss' || approvalType === 'material_cost'">
          <el-table-column label="损耗编号" prop="code" width="140" />
          <el-table-column label="物料名称" prop="materialName" width="120" />
          <el-table-column label="损耗数量" prop="lossQuantity" width="80" />
          <el-table-column label="单价" prop="price" width="80">
            <template slot-scope="scope">
              {{ scope.row.price }}元
            </template>
          </el-table-column>
          <el-table-column label="损耗原因" prop="lossReason" />
          <el-table-column label="记录日期" prop="recordDay" width="120">
            <template slot-scope="scope">
              {{ parseTime(scope.row.recordDay, '{y}-{m}-{d}') }}
            </template>
          </el-table-column>
        </template>

        <template v-else-if="approvalType === 'device_downtime' || approvalType === 'device_stop'">
          <el-table-column label="停机编号" prop="code" width="140" />
          <el-table-column label="设备型号" prop="deviceName" width="120" />
          <el-table-column label="停机时长" prop="downtimeHours" width="100">
            <template slot-scope="scope">
              {{ scope.row.downtimeHours }}小时
            </template>
          </el-table-column>
          <el-table-column label="开始时间" prop="startTime" width="150">
            <template slot-scope="scope">
              {{ parseTime(scope.row.startTime, '{y}-{m}-{d} {h}:{i}') }}
            </template>
          </el-table-column>
          <el-table-column label="结束时间" prop="endTime" width="150">
            <template slot-scope="scope">
              {{ parseTime(scope.row.endTime, '{y}-{m}-{d} {h}:{i}') }}
            </template>
          </el-table-column>
        </template>

        <template v-else-if="approvalType === 'power_consumption' || approvalType === 'electricity_cost'">
          <el-table-column label="记录编号" prop="code" width="140" />
          <el-table-column label="客户名称" prop="deviceName" width="150" />
          <el-table-column label="电耗量" prop="powerConsumption" width="100">
            <template slot-scope="scope">
              {{ scope.row.powerConsumption }}kWh
            </template>
          </el-table-column>
          <el-table-column label="记录日期" prop="recordDay" width="120">
            <template slot-scope="scope">
              {{ parseTime(scope.row.recordDay, '{y}-{m}-{d}') }}
            </template>
          </el-table-column>
        </template>

        <template v-else-if="approvalType === 'water_consumption' || approvalType === 'water_cost'">
          <el-table-column label="记录编号" prop="code" width="140" />
          <el-table-column label="客户名称" prop="deviceName" width="150" />
          <el-table-column label="水耗量" prop="waterConsumption" width="100">
            <template slot-scope="scope">
              {{ scope.row.waterConsumption }}m³
            </template>
          </el-table-column>
          <el-table-column label="记录日期" prop="recordDay" width="120">
            <template slot-scope="scope">
              {{ parseTime(scope.row.recordDay, '{y}-{m}-{d}') }}
            </template>
          </el-table-column>
        </template>

        <!-- 默认通用列 -->
        <template v-else>
          <el-table-column label="数据ID" prop="id" width="80" />
          <el-table-column label="数据名称" prop="name" />
          <el-table-column label="创建时间" prop="createTime" width="150" />
        </template>

        <el-table-column label="状态" width="80" align="center">
          <template slot-scope="scope">
            <el-tag :type="scope.row.status === '1' ? 'success' : 'danger'" size="mini">
              {{ scope.row.status === '1' ? '正常' : '异常' }}
            </el-tag>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <pagination
        v-show="total > 0"
        :total="total"
        :page.sync="queryParams.pageNum"
        :limit.sync="queryParams.pageSize"
        @pagination="getList"
      />
    </div>

    <div slot="footer" class="dialog-footer">
      <el-button @click="handleClose">取 消</el-button>
      <el-button type="primary" @click="handleConfirm" :disabled="selectedData.length === 0">
        确 定 ({{ selectedData.length }})
      </el-button>
    </div>
  </el-dialog>
</template>

<script>
import { getApprovalDataList } from '@/api/basic/tenantApprovalOrder'
import { parseTime } from '@/utils/ruoyi'

export default {
  name: 'DataSelector',
  props: {
    value: {
      type: Boolean,
      default: false
    },
    approvalType: {
      type: String,
      default: ''
    },
    multiple: {
      type: Boolean,
      default: false
    }
  },
  data() {
    return {
      visible: this.value,
      loading: false,
      dataList: [],
      selectedData: [],
      total: 0,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        keyword: '',
        approvalType: ''
      }
    }
  },
  watch: {
    value(val) {
      this.visible = val
      if (val) {
        this.queryParams.approvalType = this.approvalType
        this.getList()
      }
    },
    visible(val) {
      this.$emit('input', val)
    },
    approvalType(val) {
      this.queryParams.approvalType = val
      if (this.visible && val) {
        this.getList()
      }
    }
  },
  methods: {
    parseTime,

    /** 查询数据列表 */
    getList() {
      if (!this.approvalType) {
        this.$message.warning('请先选择审批类型')
        return
      }

      this.loading = true
      getApprovalDataList(this.queryParams).then(response => {
        this.dataList = response.rows
        this.total = response.total
        this.loading = false
      }).catch(() => {
        this.loading = false
      })
    },

    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },

    /** 重置按钮操作 */
    resetQuery() {
      this.queryParams.keyword = ''
      this.queryParams.pageNum = 1
      this.getList()
    },

    /** 多选框选中数据 */
    handleSelectionChange(selection) {
      this.selectedData = selection
    },

    /** 行点击事件 */
    handleRowClick(row) {
      if (!this.multiple) {
        this.selectedData = [row]
        this.handleConfirm()
      }
    },

    /** 确认选择 */
    handleConfirm() {
      if (this.selectedData.length === 0) {
        this.$message.warning('请选择数据')
        return
      }

      this.$emit('confirm', this.selectedData)
      this.handleClose()
    },

    /** 关闭对话框 */
    handleClose() {
      this.visible = false
      this.selectedData = []
      this.dataList = []
      this.queryParams.keyword = ''
      this.queryParams.pageNum = 1
    }
  }
}
</script>

<style lang="scss" scoped>
.data-selector {
  .search-area {
    margin-bottom: 20px;
    padding: 16px;
    background-color: #f8f9fa;
    border-radius: 4px;
  }
}

.dialog-footer {
  text-align: right;
}
</style>
