<script>
import {listSupplier} from "@/api/purchase/supplier";
import TemplateTableSelect from "@/components/template/TemplateTableSelect.vue";
import {listSales_area} from "@/api/basic/sales_area";

export default {
  components: {TemplateTableSelect},
  props: {
    value: {
      type: Number
    },
    disable: {
      type: Boolean,
      default: false,
    }
  },
  data() {
    return {
      columns: [
        {
          label: '名称',
          prop: 'name',
          type: 'text',
          width: 180
        },
        {
          label: '负责人',
          prop: 'principalInfo.userName',
          type: 'text',
          width: 80
        },
        {
          label: '港口',
          prop: 'portInfo.name',
          type: 'text',
          width: 120
        },
      ],
      queryColumns: [
        {
          label: '名称',
          type:'text',
          prop: 'name',
          placeholder: '请输入名称',
          label_width: '100px'
        }
      ],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        principal: null,
        name: null,
        licenseExpiry: null,
        entrustExpiry: null,
      },
    }
  },
  methods: {
    transRow2Label(row){
      return row.name;
    },
    queryDataList(queryParams, callback) {
      listSales_area(queryParams).then(response => {
        callback(response)
      });
    },
  }
}

</script>

<template>
  <template-table-select
    :value="value"
    :disable="disable"
    :columns="columns"
    :query-columns="queryColumns"
    :query-params="queryParams"
    :query-data-list="queryDataList"
    :trans-row2-label="transRow2Label"
    placeholder="请选择销售区域"
  />
</template>

<style scoped lang="scss">

</style>
