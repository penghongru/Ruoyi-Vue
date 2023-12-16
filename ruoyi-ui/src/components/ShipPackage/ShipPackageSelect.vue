<script>
import TemplateTableSelect from "@/components/template/TemplateTableSelect.vue";
import {listShip_package} from "@/api/transport/ship_package";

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
          label: '编号',
          prop: 'packageNum',
          type: 'text',
          width: 120
        },
        {
          label: '商品',
          prop: 'productInfo.name',
          type: 'text',
          width: 80
        },
        {
          label: '商品数量',
          prop: 'productCount',
          type: 'text',
          width: 80
        },
        {
          label: '天气',
          prop: 'weather',
          type: 'text',
          width: 100
        },
        {
          label: '启运港',
          prop: 'shipOrderInfo.startPortInfo.name',
          type: 'text',
          width: 80
        },
        {
          label: '目的港',
          prop: 'shipOrderInfo.targetPortInfo.name',
          type: 'text',
          width: 80
        },
        {
          label: '商船航次',
          prop: 'shipOrderInfo.shipNum',
          type: 'text',
          width: 120
        },
        {
          label: '车队',
          prop: 'fleetInfo.name',
          type: 'text',
          width: 180
        },

      ],
      queryColumns: [
        {
          label: '集装箱编号',
          type:'text',
          prop: 'packageNum',
          placeholder: '请输入集装箱编号',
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
      return row.packageNum;
    },
    queryDataList(queryParams, callback) {
      listShip_package(queryParams).then(response => {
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
    placeholder="请选择集装箱"
  />
</template>

<style scoped lang="scss">

</style>
