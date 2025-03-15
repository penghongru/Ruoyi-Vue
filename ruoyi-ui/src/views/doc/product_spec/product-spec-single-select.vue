<template>
  <el-dialog title="选择现货产品" :visible.sync="dialog.open" width="80vw" append-to-body>
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="产品名称" prop="productName">
        <el-input
          v-model="queryParams.productName"
          placeholder="请输入产品名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="规格" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="请输入规格名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-table v-loading="loading" :data="productSpecList" @row-click="onSelectProduct" height="450px" border>
      <el-table-column label="产品名称" align="center" prop="productName" width="150"/>
      <el-table-column label="规格名称" align="center" prop="name" width="150"/>
      <el-table-column label="规格参数" align="center" min-width="300">
        <template slot-scope="scope">
          <div v-if="scope.row.settle" class="spec-params-container">
            <template v-if="isValidJson(scope.row.settle)">
              <el-tag 
                v-for="(value, key) in parseJson(scope.row.settle)" 
                :key="key"
                size="small"
                class="spec-param-tag"
                :style="{ backgroundColor: getRandomLightColor(key) }">
                {{ key }}: {{ value }}
              </el-tag>
            </template>
            <span v-else>{{ scope.row.settle }}</span>
          </div>
          <span v-else>-</span>
        </template>
      </el-table-column>
      <el-table-column label="价格" align="center" prop="price">
        <template slot-scope="scope">
          <span class="price-display">¥ {{ scope.row.price || '0.00' }}</span>
        </template>
      </el-table-column>
      <el-table-column label="重量" align="center" prop="unitWeight">
        <template slot-scope="scope">
          <span>{{ scope.row.unitWeight || '0' }} kg</span>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark" min-width="150"/>
      <el-table-column label="操作" align="center" width="100">
        <template slot-scope="scope">
          <el-button size="mini" type="primary" @click.stop="onSelectProduct(scope.row)">选择</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total > 0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />
  </el-dialog>
</template>

<script>
import { listProduct_spec } from "@/api/doc/product_spec";
import Pagination from "@/components/Pagination";

export default {
  components: {
    Pagination
  },
  data() {
    return {
      dialog: {
        open: false,
      },
      callback: null,
      // 遮罩层
      loading: false,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 产品规格列表
      productSpecList: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        productName: null,
        name: null,
      }
    }
  },
  methods: {
    startSelect(callback) {
      this.callback = callback;
      this.dialog.open = true;
      this.getList();
    },
    onSelectProduct(row) {
      this.callback(row);
      this.dialog.open = false;
    },
    /** 查询产品规格列表 */
    getList() {
      this.loading = true;
      listProduct_spec(this.queryParams).then(response => {
        this.productSpecList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.queryParams = {
        pageNum: 1,
        pageSize: 10,
        productName: null,
        name: null,
      };
      this.getList();
    },
    // 重置表单
    resetForm(formRef) {
      if (this.$refs[formRef]) {
        this.$refs[formRef].resetFields();
      }
    },
    // 判断是否为有效的JSON字符串
    isValidJson(str) {
      if (typeof str !== 'string') return false;
      try {
        const obj = JSON.parse(str);
        return typeof obj === 'object' && obj !== null;
      } catch (e) {
        return false;
      }
    },
    // 解析JSON字符串
    parseJson(str) {
      try {
        return JSON.parse(str);
      } catch (e) {
        return {};
      }
    },
    // 根据文本生成随机浅色背景色
    getRandomLightColor(text) {
      if (!text) return '#f0f0f0';
      
      // 使用文本的哈希值生成固定颜色
      let hash = 0;
      for (let i = 0; i < text.length; i++) {
        hash = text.charCodeAt(i) + ((hash << 5) - hash);
      }
      
      // 确保生成的是浅色调
      const h = Math.abs(hash) % 360;
      const s = 25 + Math.abs(hash) % 20; // 低饱和度
      const l = 80 + Math.abs(hash) % 15; // 高亮度
      
      return `hsl(${h}, ${s}%, ${l}%)`;
    }
  }
}
</script>

<style scoped>
.spec-params-container {
  display: flex;
  flex-wrap: wrap;
  gap: 4px;
  justify-content: center;
  padding: 0 8px;
}

.spec-param-tag {
  margin: 2px;
  border-radius: 4px;
}

.price-display {
  font-weight: bold;
  color: #67C23A;
}
</style>
