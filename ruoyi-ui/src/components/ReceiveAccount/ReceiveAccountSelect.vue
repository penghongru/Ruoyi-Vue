<script>
import TemplateTableSelect from "@/components/template/TemplateTableSelect.vue";
import {listCompany_receive_account} from "@/api/finance/company_receive_account";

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
          label: '名称',
          prop: 'name',
          type: 'text',
          width: 180
        },
        {
          label: '全称',
          prop: 'totalName',
          type: 'text',
          width: 80
        },
        {
          label: '账户',
          prop: 'account',
          type: 'text',
          width: 120
        },
        {
          label: '开户行',
          prop: 'openBank',
          type: 'text',
          width: 120
        },
      ],
      queryColumns: [
        {
          label: '名称',
          type:'text',
          prop: 'name',
          placeholder: '请输入名称',
          label_width: '100px'
        },
        {
          label: '全称',
          type:'text',
          prop: 'totalName',
          placeholder: '请输入全称',
          label_width: '100px'
        },
        {
          label: '账户',
          type:'text',
          prop: 'account',
          placeholder: '请输入账户',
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
      listCompany_receive_account(queryParams).then(response => {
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
    placeholder="请选择我司账户"
  />
</template>

<style scoped lang="scss">

</style>
