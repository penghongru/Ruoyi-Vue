<script>
import TemplateTableSelect from "@/components/template/TemplateTableSelect.vue";
import {listPanel} from "@/api/transport/panel";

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
          prop: 'id',
          type: 'text',
          width: 180
        },
        {
          label: '采购单',
          prop: 'purchaseOrderInfo.orderNum',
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
          label: '商品数量',
          prop: 'productCount',
          type: 'text',
          width: 100
        },
      ],
      queryColumns: [
        {
          label: '编号',
          type:'text',
          prop: 'id',
          placeholder: '请输入编号',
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
      return row.id;
    },
    queryDataList(queryParams, callback) {
      listPanel(queryParams).then(response => {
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
