<script>
import TemplateTableSelect from "@/components/template/TemplateTableSelect.vue";
import {listShip_order} from "@/api/transport/ship_order";
import {listLand_transport} from "@/api/transport/land_transport";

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
          label: '运单号',
          prop: 'num',
          type: 'text',
          width: 180
        },
        {
          label: '采购单',
          prop: 'purchaseOrderInfo.orderNum',
          type: 'text',
          width: 180
        },
        {
          label: '销售订单',
          prop: 'salesOrderInfo.orderNum',
          type: 'text',
          width: 120
        },
        {
          label: '车队',
          prop: 'fleetInfo.name',
          type: 'text',
          width: 60
        },
        {
          label: '集装箱',
          prop: 'containerInfo.num',
          type: 'text',
          width: 60
        },
        {
          label: '订车日期',
          prop: 'orderDate',
          type: 'date',
          format: '{y}-{m}-{d}',
          width: 180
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
          label: '运单号',
          type: 'text',
          prop: 'num',
          placeholder: '请输入运单号',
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
      return row.num;
    },
    queryDataList(queryParams, callback) {
      listLand_transport(queryParams).then(response => {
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
    placeholder="请选择陆运"
  />
</template>

<style scoped lang="scss">

</style>
