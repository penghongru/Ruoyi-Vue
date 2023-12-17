<script>
import TemplateTableSelect from "@/components/template/TemplateTableSelect.vue";
import {listSales_order} from "@/api/sell/sales_order";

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
          label: '合同编号',
          prop: 'orderNum',
          type: 'text',
          width: 180
        },
        {
          label: '订货日期',
          prop: 'orderDate',
          type: 'date',
          format: '{y}-{m}-{d}',
          width: 180
        },
        {
          label: '销售客户',
          prop: 'customerInfo.name',
          type: 'text',
          width: 80
        },
        {
          label: '商品',
          prop: 'productInfo.name',
          type: 'text',
          width: 120
        },
        {
          label: '箱数',
          prop: 'packageCount',
          type: 'text',
          width: 100
        },
        {
          label: '负责人',
          prop: 'principalInfo.userName',
          type: 'text',
          width: 60
        }
      ],
      queryColumns: [
        {
          label: '销售订单编号',
          type: 'text',
          prop: 'orderNum',
          placeholder: '清输入销售订单编号',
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
    transRow2Label(row) {
      return row.orderNum;
    },
    queryDataList(queryParams, callback) {
      listSales_order(queryParams).then(response => {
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
    placeholder="请选择销售订单"
  />
</template>

<style scoped lang="scss">

</style>
