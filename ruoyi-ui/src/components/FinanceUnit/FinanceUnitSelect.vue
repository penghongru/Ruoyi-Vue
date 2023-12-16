<script>
import UserSelect from "@/components/SysUser/UserSelect.vue";
import {listSupplier} from "@/api/purchase/supplier";
import TemplateTableSelect from "@/components/template/TemplateTableSelect.vue";
import {listFinance_unit} from "@/api/purchase/finance_unit";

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
          label: '名称',
          prop: 'name',
          type: 'text',
          width: 180
        },
        {
          label: '负责人',
          prop: 'principalInfo.userName',
          type: 'text',
          width: 80
        },
        {
          label: '业务负责人',
          prop: 'businessPrincipal',
          type: 'text',
          width: 120
        },
        {
          label: '业务负责电话',
          prop: 'businessPrincipalTel',
          type: 'text',
          width: 100
        },
        {
          label: '邮箱',
          prop: 'email',
          type: 'text',
          width: 180
        },
        {
          label: '传真',
          prop: 'fax',
          type: 'text',
          width: 60
        },
        {
          label: '执照到期时间',
          prop: 'licenseExpiry',
          type: 'date',
          format: '{y}-{m}-{d}',
          width: 180
        },
      ],
      //
      queryColumns: [
        {
          label: '融资单位名称',
          type: 'text',
          prop: 'name',
          placeholder: '融资单位名称',
          label_width: '100px'
        }
      ],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        principal:null,
        name: null,
        licenseExpiry: null,
      },
    }
  },
  methods: {
    transRow2Label(row) {
      return row.name;
    },
    queryDataList(queryParams, callback) {
      listFinance_unit(queryParams).then(response => {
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
    placeholder="请选择融资单位"
  />
</template>

<style scoped lang="scss">

</style>
