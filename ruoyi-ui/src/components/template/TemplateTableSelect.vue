<script>
export default {
  props: {
    value: {
      type: Number
    },
    disable: {
      type: Boolean,
      default: false,
    },
    placeholder: {
      type: String,
      default: "请选择"
    },
    columns: {
      type: Array,
      default: [],
    },
    queryColumns: {
      type: Array,
      default: [],
    },
    queryParams: {
      type: Object,
      default: {},
    },
    queryDataList: {
      type: Function,
      default: (queryParams,callback) => {},
    },
    transRow2Label:{
      type: Function,
      default: (row) => {}
    },
    transRow2Value:{
      type: Function,
      default: (row) => {
        return row.id;
      }
    },
  },
  data() {
    return {
      // 遮罩层
      loading: true,
      // 数据集合
      dataList: [],
      // 选择数据展示标签
      selectDataLabel: '',
      // 总条数
      total: 0,
    }
  },
  created() {
    this.getList();
  },
  watch: {
    value: function (newValue)  {
      console.log(newValue)
      if (newValue !== undefined && newValue !== null) {
        this.selectDataLabel = '';
        this.getList();
      } else {
      }
    }
  },
  methods: {
    clear() {
      this.selectDataLabel = '';
      this.$emit("input", '')
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.daterangeLicenseExpiry = [];
      this.daterangeEntrustExpiry = [];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    /** 查询数据列表 */
    getList() {
      this.loading = true;
      this.queryDataList(this.queryParams,response => {
        this.dataList = response.rows;
        this.total = response.total;
        this.loading = false;
        this.initSelectLabel();
      })
    },
    initSelectLabel() {
      if (this.value === undefined) {
        this.selectDataLabel = '';
        return
      }
      this.dataList.forEach(data => {
        if (this.transRow2Value(data) === this.value) {
          this.selectDataLabel = this.transRow2Label(data)
        }
      })
    },
    onRowClick(row) {
      this.responseSelect(row);
      this.$refs.tableSelect.blur();
    },
    responseSelect(row) {
      this.selectDataLabel = this.transRow2Label(row);
      this.$emit("input", this.transRow2Value(row));
      this.$parent.$emit("input", this.transRow2Value(row));
    },
  }
}

</script>

<template>
  <el-select ref="tableSelect" v-model="selectDataLabel" :placeholder="placeholder" clearable :disabled="disable"
             @clear="clear">
    <template #empty>
      <div class="app-container">
        <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" label-width="100px">
          <template v-for="queryColumn in queryColumns">
            <el-form-item v-if="queryColumn.type === 'text'" :label="queryColumn.label" :prop="queryColumn.prop" :label-width="queryColumn.label_width">
              <el-input
                v-model="queryParams[queryColumn.prop]"
                :placeholder="queryColumn.placeholder"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </template>
          <el-form-item>
            <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
            <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
          </el-form-item>
        </el-form>

        <el-table v-loading="loading" :data="dataList" @row-click="onRowClick">
          <template v-for="column in columns">
            <el-table-column v-if="column.type === 'text'" :label="column.label" align="center" :prop="column.prop" :min-width="column.width"/>
            <el-table-column v-if="column.type === 'date'" :label="column.label" align="center" :prop="column.prop" :min-width="column.width">
              <template slot-scope="scope">
                <span>{{ parseTime(scope.row[column.prop], column.format) }}</span>
              </template>
            </el-table-column>
          </template>
        </el-table>

        <pagination
          v-show="total>0"
          :total="total"
          :page.sync="queryParams.pageNum"
          :limit.sync="queryParams.pageSize"
          @pagination="getList"
        />

      </div>
    </template>
  </el-select>
</template>

<style scoped lang="scss">

</style>
