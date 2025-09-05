<template>
  <el-dialog
    title="审批流程预览"
    :visible.sync="visible"
    width="800px"
    append-to-body
    :close-on-click-modal="false"
    @close="handleClose"
  >
    <div class="process-preview">
      <!-- 基本信息 -->
      <el-card class="info-card" shadow="never">
        <div slot="header">
          <i class="el-icon-info"></i>
          <span>基本信息</span>
        </div>
        <div class="info-content">
          <div class="info-item">
            <label>审批名称:</label>
            <span class="approval-name">{{ approvalData.name }}</span>
          </div>
          <div class="info-item">
            <label>审批编号:</label>
            <el-tag type="primary" size="small">{{ approvalData.code || '系统自动生成' }}</el-tag>
          </div>
          <div class="info-item">
            <label>审批步骤:</label>
            <el-tag type="success" size="small">{{ approvalData.steps.length }} 步</el-tag>
          </div>
          <div class="info-item">
            <label>状态:</label>
            <el-tag :type="approvalData.status === '1' ? 'success' : 'danger'" size="small">
              {{ approvalData.status === '1' ? '启用' : '禁用' }}
            </el-tag>
          </div>
        </div>
      </el-card>

      <!-- 流程图 -->
      <el-card class="flow-card" shadow="never">
        <div slot="header">
          <i class="el-icon-share"></i>
          <span>审批流程图</span>
          <div class="header-actions">
            <el-button-group size="mini">
              <el-button :type="viewType === 'horizontal' ? 'primary' : ''" @click="viewType = 'horizontal'">
                <i class="el-icon-right"></i>
                横向
              </el-button>
              <el-button :type="viewType === 'vertical' ? 'primary' : ''" @click="viewType = 'vertical'">
                <i class="el-icon-bottom"></i>
                纵向
              </el-button>
            </el-button-group>
          </div>
        </div>

        <div class="flow-container" :class="{ 'vertical-flow': viewType === 'vertical' }">
          <div v-if="approvalData.steps.length === 0" class="empty-flow">
            <el-empty description="暂无审批步骤" :image-size="80" />
          </div>
          <div v-else class="flow-steps">
            <!-- 开始节点 -->
            <div class="flow-node start-node">
              <div class="node-circle">
                <i class="el-icon-user"></i>
              </div>
              <div class="node-info">
                <div class="node-title">发起申请</div>
                <div class="node-desc">申请人提交审批申请</div>
              </div>
            </div>

            <!-- 审批步骤 -->
            <template v-for="(step, index) in approvalData.steps" :key="step.id || index">
              <!-- 连接线 -->
              <div class="flow-arrow">
                <i class="el-icon-right" v-if="viewType === 'horizontal'"></i>
                <i class="el-icon-bottom" v-else></i>
              </div>

              <!-- 审批节点 -->
              <div class="flow-node approval-node">
                <div class="node-circle">
                  <span class="step-number">{{ index + 1 }}</span>
                </div>
                <div class="node-info">
                  <div class="node-title">{{ step.name }}</div>
                  <div class="node-desc">{{ step.approvalPeopleName }}</div>
                  <div class="node-weight">权重: {{ step.sortWeight }}</div>
                </div>
              </div>
            </template>

            <!-- 连接线 -->
            <div class="flow-arrow">
              <i class="el-icon-right" v-if="viewType === 'horizontal'"></i>
              <i class="el-icon-bottom" v-else></i>
            </div>

            <!-- 结束节点 -->
            <div class="flow-node end-node">
              <div class="node-circle">
                <i class="el-icon-check"></i>
              </div>
              <div class="node-info">
                <div class="node-title">审批完成</div>
                <div class="node-desc">所有步骤审批通过</div>
              </div>
            </div>
          </div>
        </div>
      </el-card>

      <!-- 步骤详情 -->
      <el-card class="detail-card" shadow="never" v-if="approvalData.steps.length > 0">
        <div slot="header">
          <i class="el-icon-list"></i>
          <span>步骤详情</span>
        </div>
        <el-table :data="approvalData.steps" stripe>
          <el-table-column label="步骤" width="80" align="center">
            <template slot-scope="scope">
              <el-tag type="primary" size="small">{{ scope.$index + 1 }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="name" label="步骤名称" show-overflow-tooltip />
          <el-table-column prop="approvalPeopleName" label="审批人员" show-overflow-tooltip />
          <el-table-column prop="sortWeight" label="排序权重" width="100" align="center" />
          <el-table-column label="操作" width="120" align="center">
            <template slot-scope="scope">
              <el-button size="mini" type="text" @click="showStepDetail(scope.row)">
                <i class="el-icon-view"></i>
                详情
              </el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-card>

      <!-- 模拟审批 -->
      <el-card class="simulate-card" shadow="never" v-if="approvalData.steps.length > 0">
        <div slot="header">
          <i class="el-icon-cpu"></i>
          <span>模拟审批</span>
        </div>
        <div class="simulate-content">
          <div class="simulate-info">
            <p>您可以模拟审批流程的执行过程，查看每个步骤的流转情况。</p>
          </div>
          <div class="simulate-actions">
            <el-button type="primary" @click="startSimulation" :disabled="simulating">
              <i class="el-icon-video-play"></i>
              {{ simulating ? '模拟中...' : '开始模拟' }}
            </el-button>
            <el-button @click="resetSimulation" :disabled="!simulating && currentStep === 0">
              <i class="el-icon-refresh"></i>
              重置
            </el-button>
          </div>
          <div class="simulate-progress" v-if="simulating || currentStep > 0">
            <el-steps :active="currentStep" align-center>
              <el-step title="发起申请" icon="el-icon-user"></el-step>
              <el-step
                v-for="(step, index) in approvalData.steps"
                :key="index"
                :title="step.name"
                :description="step.approvalPeopleName"
                icon="el-icon-check"
              ></el-step>
              <el-step title="审批完成" icon="el-icon-success"></el-step>
            </el-steps>
          </div>
        </div>
      </el-card>
    </div>

    <div slot="footer" class="dialog-footer">
      <el-button @click="handleClose">关 闭</el-button>
      <el-button type="primary" @click="handleConfirm" v-if="showConfirm">
        确 定
      </el-button>
    </div>

    <!-- 步骤详情对话框 -->
    <el-dialog
      title="步骤详情"
      :visible.sync="stepDetailVisible"
      width="500px"
      append-to-body
    >
      <div class="step-detail" v-if="currentStepDetail">
        <div class="detail-item">
          <label>步骤名称:</label>
          <span>{{ currentStepDetail.name }}</span>
        </div>
        <div class="detail-item">
          <label>审批人员:</label>
          <span>{{ currentStepDetail.approvalPeopleName }}</span>
        </div>
        <div class="detail-item">
          <label>排序权重:</label>
          <span>{{ currentStepDetail.sortWeight }}</span>
        </div>
        <div class="detail-item" v-if="currentStepDetail.remark">
          <label>备注:</label>
          <span>{{ currentStepDetail.remark }}</span>
        </div>
      </div>
    </el-dialog>
  </el-dialog>
</template>

<script>
export default {
  name: 'ProcessPreview',
  props: {
    value: {
      type: Boolean,
      default: false
    },
    approvalData: {
      type: Object,
      default: () => ({
        name: '',
        code: '',
        status: '1',
        steps: []
      })
    },
    showConfirm: {
      type: Boolean,
      default: false
    }
  },
  data() {
    return {
      visible: this.value,
      viewType: 'horizontal',
      simulating: false,
      currentStep: 0,
      stepDetailVisible: false,
      currentStepDetail: null
    };
  },
  watch: {
    value(val) {
      this.visible = val;
    },
    visible(val) {
      this.$emit('input', val);
      if (!val) {
        this.resetSimulation();
      }
    }
  },
  methods: {
    showStepDetail(step) {
      this.currentStepDetail = step;
      this.stepDetailVisible = true;
    },

    startSimulation() {
      this.simulating = true;
      this.currentStep = 0;
      
      const totalSteps = this.approvalData.steps.length + 2; // 包括开始和结束
      const interval = setInterval(() => {
        this.currentStep++;
        if (this.currentStep >= totalSteps) {
          this.simulating = false;
          clearInterval(interval);
          this.$message.success('模拟审批完成');
        }
      }, 1000);
    },

    resetSimulation() {
      this.simulating = false;
      this.currentStep = 0;
    },

    handleConfirm() {
      this.$emit('confirm', this.approvalData);
      this.handleClose();
    },

    handleClose() {
      this.visible = false;
      this.resetSimulation();
    }
  }
};
</script>

<style lang="scss" scoped>
.process-preview {
  .info-card, .flow-card, .detail-card, .simulate-card {
    margin-bottom: 20px;
    border: 1px solid #e4e7ed;

    ::v-deep .el-card__header {
      background: #f8f9fa;
      font-weight: 600;
      color: #303133;
      display: flex;
      justify-content: space-between;
      align-items: center;

      i {
        margin-right: 8px;
        color: #409eff;
      }
    }
  }

  .info-content {
    display: grid;
    grid-template-columns: repeat(2, 1fr);
    gap: 16px;

    .info-item {
      display: flex;
      align-items: center;

      label {
        min-width: 80px;
        color: #606266;
        font-weight: 500;
      }

      .approval-name {
        font-size: 16px;
        font-weight: 600;
        color: #303133;
      }
    }
  }

  .flow-container {
    .empty-flow {
      text-align: center;
      padding: 40px 0;
    }

    .flow-steps {
      display: flex;
      align-items: center;
      justify-content: center;
      flex-wrap: wrap;
      gap: 20px;

      .flow-node {
        display: flex;
        flex-direction: column;
        align-items: center;
        text-align: center;
        min-width: 120px;

        .node-circle {
          width: 60px;
          height: 60px;
          border-radius: 50%;
          display: flex;
          align-items: center;
          justify-content: center;
          margin-bottom: 8px;
          font-size: 20px;
          font-weight: 600;
        }

        .node-info {
          .node-title {
            font-size: 14px;
            font-weight: 600;
            color: #303133;
            margin-bottom: 4px;
          }

          .node-desc {
            font-size: 12px;
            color: #606266;
            margin-bottom: 2px;
          }

          .node-weight {
            font-size: 11px;
            color: #909399;
          }
        }

        &.start-node .node-circle {
          background: #67c23a;
          color: white;
        }

        &.approval-node .node-circle {
          background: #409eff;
          color: white;

          .step-number {
            font-size: 16px;
          }
        }

        &.end-node .node-circle {
          background: #f56c6c;
          color: white;
        }
      }

      .flow-arrow {
        color: #409eff;
        font-size: 24px;
      }
    }

    &.vertical-flow .flow-steps {
      flex-direction: column;
      align-items: center;

      .flow-arrow {
        transform: rotate(90deg);
      }
    }
  }

  .simulate-content {
    .simulate-info {
      margin-bottom: 16px;
      color: #606266;
    }

    .simulate-actions {
      margin-bottom: 20px;
      display: flex;
      gap: 12px;
    }

    .simulate-progress {
      margin-top: 20px;
    }
  }

  .step-detail {
    .detail-item {
      display: flex;
      margin-bottom: 12px;
      padding-bottom: 8px;
      border-bottom: 1px solid #f0f0f0;

      &:last-child {
        border-bottom: none;
      }

      label {
        min-width: 80px;
        color: #606266;
        font-weight: 500;
      }

      span {
        color: #303133;
      }
    }
  }
}
</style>
