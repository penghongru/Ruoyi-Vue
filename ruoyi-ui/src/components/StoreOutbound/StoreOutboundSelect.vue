<script>
import {listSupplier} from "@/api/purchase/supplier";
import TemplateTableSelect from "@/components/template/TemplateTableSelect.vue";
import {listOutbound} from "@/api/store/outbound";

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
          label: '出库单号',
          prop: 'num',
          type: 'text',
          width: 180
        },
        {
          label: '仓库',
          prop: 'storeUnitInfo.name',
          type: 'text',
          width: 80
        },
        {
          label: '出库日期',
          prop: 'outboundDate',
          type: 'date',
          format: '{y}-{m}-{d}',
          width: 180
        },
        {
          label: '采购单',
          prop: 'purchaseOrderInfo.orderNum',
          type: 'text',
          width: 120
        },
        {
          label: '采购客户',
          prop: 'purchaseOrderInfo.supplierInfo.name',
          type: 'text',
          width: 100
        },
        {
          label: '负责人',
          prop: 'principalInfo.userName',
          type: 'text',
          width: 180
        },
      ],
      queryColumns: [
        {
          label: '出库单号',
          type:'text',
          prop: 'num',
          placeholder: '请输入出库单号',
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
      return row.num;
    },
    queryDataList(queryParams, callback) {
      listOutbound(queryParams).then(response => {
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
    placeholder="请选择供应商"
  />
</template>

<style scoped lang="scss">

</style>
