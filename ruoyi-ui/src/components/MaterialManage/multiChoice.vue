<template>
  <div>
    <!-- 物料选择弹窗 -->
    <el-dialog title="选择物料" :visible.sync="open" width="80%" append-to-body>
      <!-- 搜索条件 -->
      <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" label-width="68px">
        <el-form-item label="物料名称" prop="name">
          <el-input
            v-model="queryParams.name"
            placeholder="请输入物料名称"
            clearable
            @keyup.enter.native="getList"
          />
        </el-form-item>
        <el-form-item label="物料规格" prop="spec">
          <el-input
            v-model="queryParams.spec"
            placeholder="请输入物料规格"
            clearable
            @keyup.enter.native="getList"
          />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="el-icon-search" size="mini" @click="getList">搜索</el-button>
          <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-form>

      <!-- 物料列表 -->
      <el-table
        v-loading="loading"
        :data="dataList"
        @selection-change="handleSelectionChange"
        height="400"
      >
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="物料编号" align="center" prop="code" />
        <el-table-column label="物料名称" align="center" prop="name" />
        <el-table-column label="物料规格" align="center" prop="spec" />
        <el-table-column label="物料价格" align="center" prop="price">
          <template slot-scope="scope">
            ¥{{ scope.row.price }}
          </template>
        </el-table-column>
        <el-table-column label="单位" align="center" prop="unit" />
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
          <span v-if="selectedMaterials.length > 0" class="selected-count">
            <i class="el-icon-check"></i>
            已选择 {{ selectedMaterials.length }} 个物料
          </span>
          <span v-else class="no-selection">
            请选择需要添加的物料
          </span>
        </div>
        <div class="dialog-buttons">
          <el-button
            type="primary"
            @click="confirmSelection"
            :disabled="selectedMaterials.length === 0"
          >
            确定选择 ({{ selectedMaterials.length }})
          </el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listMaterial_config } from "@/api/basic/material_config";

export default {
  name: 'MultiChoiceMaterialConfig',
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
      selectedMaterials: [], // 选中的物料列表
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        name: null,
        spec: null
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
    /** 查询物料配置列表 */
    getList() {
      this.loading = true;
      listMaterial_config(this.queryParams).then(response => {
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
        spec: null
      };
      this.getList();
    },

    /** 多选框选中数据 */
    handleSelectionChange(selection) {
      this.selectedMaterials = selection;
    },

    /** 确认选择 */
    confirmSelection() {
      if (this.selectedMaterials.length === 0) {
        this.$modal.msgWarning("请至少选择一个物料");
        return;
      }

      // 显示选择确认信息
      const materialNames = this.selectedMaterials.map(m => m.name).join('、');
      console.log(`用户选择了 ${this.selectedMaterials.length} 个物料：${materialNames}`);

      // 发送选中的物料数据给父组件
      this.$emit('confirm', this.selectedMaterials);
      this.cancel();
    },

    /** 取消选择 */
    cancel() {
      this.open = false;
      this.resetSelection();
    },

    /** 重置选择 */
    resetSelection() {
      this.selectedMaterials = [];
      this.$refs.queryForm && this.$refs.queryForm.resetFields();
    }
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
