<template>
  <div>
    <el-table v-loading="loading" :data="list">
      <el-table-column label="#" align="center" prop="id" width="80" />
      <el-table-column label="维修单号" align="center" prop="code" />
      <el-table-column label="维修单类型" align="center" prop="billType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.beta_repaire_bill_type" :value="scope.row.billType"/>
        </template>
      </el-table-column>
      <el-table-column label="维修类型" align="center" prop="repairType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.beta_repaire_type" :value="scope.row.repairType"/>
        </template>
      </el-table-column>
      <el-table-column label="设备编号" align="center" prop="deviceId" />
      <el-table-column label="设备名称" align="center" prop="deviceName" />
      <el-table-column label="代理商编号" align="center" prop="agentId" />
      <el-table-column label="代理商名称" align="center" prop="agentName" />
      <el-table-column label="客户编号" align="center" prop="customerId" />
      <el-table-column label="客户名称" align="center" prop="customerName" />
      <el-table-column label="客户联系人" align="center" prop="customerContract" />
      <el-table-column label="客户联系人电话" align="center" prop="customerContractPhone" />
      <el-table-column label="项目编号" align="center" prop="projectId" />
      <el-table-column label="项目名称" align="center" prop="projectName" />
      <el-table-column label="派工审核状态" align="center" prop="dispatchApprovalStatus">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.beta_repaire_dispatch_approval_status" :value="scope.row.dispatchApprovalStatus"/>
        </template>
      </el-table-column>
      <el-table-column label="配件审核状态" align="center" prop="partApprovalStatus">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.beta_repaire_part_request_approval_status" :value="scope.row.partApprovalStatus"/>
        </template>
      </el-table-column>
      <el-table-column label="维修状态" align="center" prop="repairStatus">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.beta_repaire_status" :value="scope.row.repairStatus"/>
        </template>
      </el-table-column>
      <el-table-column label="维修金额" align="center" prop="repairAmount" />
      <el-table-column label="维修工程师编号" align="center" prop="repairEngineerId" />
      <el-table-column label="维修工程师名称" align="center" prop="repairEngineerName" />
      <el-table-column label="维修工程师联系方式" align="center" prop="repairEngineerContract" />
      <el-table-column label="是否保质期内" align="center" prop="isShelfLife">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_int_yes_no" :value="scope.row.isShelfLife"/>
        </template>
      </el-table-column>
      <el-table-column label="是否收费" align="center" prop="isCharge">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_int_yes_no" :value="scope.row.isCharge"/>
        </template>
      </el-table-column>
      <el-table-column label="是否延期付款" align="center" prop="isPostponePayment">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_int_yes_no" :value="scope.row.isPostponePayment"/>
        </template>
      </el-table-column>
      <el-table-column label="是否更换配件" align="center" prop="isChangePart">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_int_yes_no" :value="scope.row.isChangePart"/>
        </template>
      </el-table-column>
      <el-table-column label="故障类型" align="center" prop="faultType" />
      <el-table-column label="故障描述" align="center" prop="faultDescription" />
      <el-table-column label="故障图片" align="center" prop="faultImg" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.faultImg" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="解决方案" align="center" prop="solveMethod" />
      <el-table-column label="解决图片" align="center" prop="solveImg" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.solveImg" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="报修时间" align="center" prop="reportTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.reportTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="维修时间" align="center" prop="repairTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.repairTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="要求到达时间" align="center" prop="requireArriveTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.requireArriveTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="派工时间" align="center" prop="dispatchTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.dispatchTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="接单时间" align="center" prop="receiveTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.receiveTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="完成时间" align="center" prop="finishTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.finishTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="验收时间" align="center" prop="checkTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.checkTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="验收评分" align="center" prop="checkRate" />
      <el-table-column label="验收描述" align="center" prop="checkDescription" />
      <el-table-column label="验收书" align="center" prop="checkImg" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.checkImg" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="验收签名" align="center" prop="checkSignImg" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.checkSignImg" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="付款信息" align="center" prop="paymentLog" />
      <el-table-column label="操作日志" align="center" prop="operationLog" />
    </el-table>
  </div>
</template>
<script>
import { listRepaire_bill } from "@/api/after/repaire_bill";

export default {
  name: "DryingInfo",
  dicts: ['sys_int_yes_no', 'beta_repaire_bill_type', 'beta_repaire_part_request_approval_status', 'beta_repaire_dispatch_approval_status', 'beta_repaire_status', 'beta_repaire_type'],
  components: {
  },
  props: {
    device: {
      type: Object
    },
    deviceObj: {
      type: Array
    }
  },
  data() {
    return {
      loading: false,
      list: []
    }
  },
  watch: {
    device () {
      this.refData()
    }
  },
  methods: {
    refData () {
      listRepaire_bill({ deviceId: this.device.id }).then(response => {
        this.list = response.rows
      })
    }
  },
  created() {
    this.refData()
  }
}
</script>