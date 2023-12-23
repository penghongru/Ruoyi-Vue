<script>
import TemplateTableSelect from "@/components/template/TemplateTableSelect.vue";
import {listCompany} from "@/api/basic/company";
import {listPayment_bill} from "@/api/finance/payment_bill";
import {listReceive_bill} from "@/api/finance/receive_bill";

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
          label: '来源单号',
          prop: 'sourceNum',
          type: 'text',
          width: 100
        },
        {
          label: '应收金额',
          prop: 'salesTotal',
          type: 'text',
          width: 100
        },
        {
          label: '已收金额',
          prop: 'paymentValue',
          type: 'text',
          width: 100
        },
        {
          label: '收款单位',
          prop: 'sourceCompanyName',
          type: 'text',
          width: 100
        },
        {
          label: '日期',
          prop: 'paymentDate',
          type: 'date',
          format: '{y}-{m}-{d}',
          width: 100
        },

      ],
      queryColumns: [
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
      return row.sourceNum;
    },
    queryDataList(queryParams, callback) {
      listReceive_bill(queryParams).then(response => {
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
    placeholder="请选择收款单"
  />
</template>

<style scoped lang="scss">

</style>
