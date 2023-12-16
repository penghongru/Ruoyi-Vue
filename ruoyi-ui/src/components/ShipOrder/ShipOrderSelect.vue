<script>
import TemplateTableSelect from "@/components/template/TemplateTableSelect.vue";
import {listShip_order} from "@/api/transport/ship_order";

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
          label: '航次',
          prop: 'shipNum',
          type: 'text',
          width: 180
        },
        {
          label: '运输面板',
          prop: 'transportPanelId',
          type: 'text',
          width: 80
        },
        {
          label: '商船公司',
          prop: 'shipCompanyInfo.name',
          type: 'text',
          width: 120
        },
        {
          label: '船名',
          prop: 'name',
          type: 'text',
          width: 100
        },
        {
          label: '商船编号',
          prop: 'no',
          type: 'text',
          width: 180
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
          label: '负责人',
          prop: 'principalInfo.userName',
          type: 'text',
          width: 60
        }
      ],
      queryColumns: [
        {
          label: '商船订单航次',
          type: 'text',
          prop: 'shipNum',
          placeholder: '请输入商船订单航次',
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
      return row.shipNum;
    },
    queryDataList(queryParams, callback) {
      listShip_order(queryParams).then(response => {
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
    placeholder="请选择商船预定"
  />
</template>

<style scoped lang="scss">

</style>
