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
        ref="dataTable"
        :key="approvalType + '_' + dataList.length"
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
          <el-table-column label="记录编号" prop="code" width="180" />
          <el-table-column label="客户名称" prop="customerName" min-width="200" />
          <el-table-column label="产值" prop="productionValue" width="120" align="right">
            <template slot-scope="scope">
              {{ scope.row.productionValue }}元
            </template>
          </el-table-column>
          <el-table-column label="记录日期" prop="recordDay" width="120">
            <template slot-scope="scope">
              {{ parseTime(scope.row.recordDay, '{y}-{m}-{d}') }}
            </template>
          </el-table-column>
        </template>

        <template v-else-if="approvalType === 'material_loss' || approvalType === 'material_cost'">
          <el-table-column label="损耗编号" prop="code" width="180" />
          <el-table-column label="物料名称" prop="materialName" min-width="150" />
          <el-table-column label="损耗数量" prop="lossQuantity" width="100" align="right">
            <template slot-scope="scope">
              {{ scope.row.lossQuantity }}个
            </template>
          </el-table-column>
          <el-table-column label="单价" prop="price" width="100" align="right">
            <template slot-scope="scope">
              {{ scope.row.price }}元
            </template>
          </el-table-column>
          <el-table-column label="损耗原因" prop="lossReason" min-width="120" />
          <el-table-column label="记录日期" prop="recordDay" width="120">
            <template slot-scope="scope">
              {{ parseTime(scope.row.recordDay, '{y}-{m}-{d}') }}
            </template>
          </el-table-column>
        </template>

        <template v-else-if="approvalType === 'device_downtime' || approvalType === 'device_stop'">
          <el-table-column label="停机编号" prop="code" width="180" />
          <el-table-column label="设备型号" prop="deviceName" min-width="150" />
          <el-table-column label="停机时长" prop="downtimeHours" width="100" align="right">
            <template slot-scope="scope">
              {{ scope.row.downtimeHours }}小时
            </template>
          </el-table-column>
          <el-table-column label="开始时间" prop="startTime" width="160">
            <template slot-scope="scope">
              {{ parseTime(scope.row.startTime, '{y}-{m}-{d} {h}:{i}') }}
            </template>
          </el-table-column>
          <el-table-column label="结束时间" prop="endTime" width="160">
            <template slot-scope="scope">
              {{ parseTime(scope.row.endTime, '{y}-{m}-{d} {h}:{i}') }}
            </template>
          </el-table-column>
        </template>

        <template v-else-if="approvalType === 'power_consumption' || approvalType === 'electricity_cost'">
          <el-table-column label="记录编号" prop="code" width="180" />
          <el-table-column label="客户名称" prop="deviceName" min-width="200" />
          <el-table-column label="电耗量" prop="powerConsumption" width="120" align="right">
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
          <el-table-column label="记录编号" prop="code" width="180" />
          <el-table-column label="客户名称" prop="deviceName" min-width="200" />
          <el-table-column label="水耗量" prop="waterConsumption" width="120" align="right">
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

        <template v-else-if="approvalType === 'dispatch_repair'">
          <el-table-column label="维修单号" prop="code" width="180" />
          <el-table-column label="故障单号" prop="faultBillCode" width="180" />
          <el-table-column label="维修人员" prop="repairEngineerName" min-width="120" />
          <el-table-column label="派工费用" prop="repairAmount" width="120" align="right">
            <template slot-scope="scope">
              {{ scope.row.repairAmount || 0 }}元
            </template>
          </el-table-column>
          <el-table-column label="派工时间" prop="dispatchTime" width="160">
            <template slot-scope="scope">
              {{ parseTime(scope.row.dispatchTime, '{y}-{m}-{d} {h}:{i}') }}
            </template>
          </el-table-column>
        </template>

        <!-- 默认通用列 -->
        <template v-else>
          <el-table-column label="数据ID" prop="id" width="80" />
          <el-table-column label="数据名称" prop="name" />
          <el-table-column label="创建时间" prop="createTime" width="150" />
        </template>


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
        this.resetData()
        this.getList()
      }
    },
    visible(val) {
      this.$emit('input', val)
      if (!val) {
        // 弹窗关闭时清空数据
        this.resetData()
      }
    },
    approvalType(val, oldVal) {
      this.queryParams.approvalType = val
      // 审批类型变化时，清空数据并重置搜索条件
      if (oldVal && oldVal !== val) {
        this.resetData()
        this.queryParams.keyword = ''
        this.queryParams.pageNum = 1
        // 强制触发响应式更新
        this.$forceUpdate()
      }
      if (this.visible && val) {
        this.getList()
      }
    }
  },
  methods: {
    parseTime,

    /** 重置数据 */
    resetData() {
      this.dataList = []
      this.selectedData = []
      this.total = 0
      this.loading = false
      // 强制刷新表格
      this.$nextTick(() => {
        if (this.$refs.dataTable) {
          this.$refs.dataTable.clearSelection()
        }
      })
    },

    /** 查询数据列表 */
    getList() {
      if (!this.approvalType) {
        this.$message.warning('请先选择审批类型')
        this.resetData()
        return
      }

      this.loading = true
      getApprovalDataList(this.queryParams).then(response => {
        this.dataList = response.rows || []
        this.total = response.total || 0
        this.loading = false
      }).catch((error) => {
        this.loading = false
        this.dataList = []
        this.total = 0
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
      this.resetData()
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
