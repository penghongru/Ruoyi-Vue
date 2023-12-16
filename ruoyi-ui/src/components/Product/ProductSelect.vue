<script>
import UserSelect from "@/components/SysUser/UserSelect.vue";
import TemplateTableSelect from "@/components/template/TemplateTableSelect.vue";
import {listProduct} from "@/api/basic/product";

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
          label: '商品名称',
          prop: 'name',
          type: 'text',
          width: 180
        },
        {
          label: '单位',
          prop: 'unit',
          type: 'text',
          width: 80
        },
      ],
      queryColumns: [
        {
          label: '商品名称',
          type:'text',
          prop: 'name',
          placeholder: '请输入商品名称',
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
      listProduct(queryParams).then(response => {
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
    placeholder="请选择商品"
  />
</template>

<style scoped lang="scss">

</style>
