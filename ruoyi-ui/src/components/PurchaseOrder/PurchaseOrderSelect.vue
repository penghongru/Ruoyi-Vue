<script>
import UserSelect from "@/components/SysUser/UserSelect.vue";
import TemplateTableSelect from "@/components/template/TemplateTableSelect.vue";
import {listOrder} from "@/api/purchase/order";

export default {
  components: {TemplateTableSelect, UserSelect},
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
          label: '合同号',
          prop: 'orderNum',
          type: 'text',
          width: 80
        },
        {
          label: '供应商',
          prop: 'supplierInfo.name',
          type: 'text',
          width: 80
        },
        {
          label: '我司负责人',
          prop: 'principalInfo.userName',
          type: 'text',
          width: 120
        }
      ],
      queryColumns: [
        {
          label: '采购单名称',
          type: 'text',
          prop: 'orderNum',
          placeholder: '请输入采购单名称',
          label_width: '100px'
        }
      ],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        orderNum: null,
        supplierId: null,
        principal: null,
        type: null,
      },
    }
  },
  methods: {
    transRow2Label(row) {
      return row.orderNum;
    },
    queryDataList(queryParams, callback) {
      listOrder(queryParams).then(response => {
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
    placeholder="请选择采购单"
  />
</template>

<style scoped lang="scss">

</style>
