<script>
import TemplateTableSelect from "@/components/template/TemplateTableSelect.vue";
import {listSea_transport} from "@/api/transport/sea_transport";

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
          label: '船名航次',
          prop: 'voyage',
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
          label: '商船公司',
          prop: 'shipCompanyInfo.name',
          type: 'text',
          width: 120
        },
        {
          label: '启运港',
          prop: 'startPortInfo.name',
          type: 'text',
          width: 60
        },
        {
          label: '目的港',
          prop: 'targetPortInfo.name',
          type: 'text',
          width: 60
        },
        {
          label: '订船日期',
          prop: 'orderDate',
          type: 'date',
          format: '{y}-{m}-{d}',
          width: 180
        },
        {
          label: '开航日期',
          prop: 'sailDate',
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
          label: '船名航次',
          type: 'text',
          prop: 'voyage',
          placeholder: '请输入船名航次',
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
      return row.voyage;
    },
    queryDataList(queryParams, callback) {
      listSea_transport(queryParams).then(response => {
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
    placeholder="请选择海运"
  />
</template>

<style scoped lang="scss">

</style>
