<script>
import TemplateTableSelect from "@/components/template/TemplateTableSelect.vue";
import {listUser} from "@/api/system/user";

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
          label: '用户编号',
          prop: 'userId',
          type: 'text',
          width: 180
        },
        {
          label: '用户名称',
          prop: 'userName',
          type: 'text',
          width: 80
        },
        {
          label: '用户昵称',
          prop: 'nickName',
          type: 'text',
          width: 80
        },
        {
          label: '部门',
          prop: 'dept.deptName',
          type: 'text',
          width: 80
        },
        {
          label: '手机号码',
          prop: 'phonenumber',
          type: 'text',
          width: 100
        }
      ],
      queryColumns: [
        {
          label: '用户名称',
          type: 'text',
          prop: 'userName',
          placeholder: '请输入用户名称',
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
      return row.userName;
    },
    queryDataList(queryParams, callback) {
      queryParams.status = 0;
      listUser(queryParams).then(response => {
        console.log(response)
        callback(response)
      });
    },
    transRow2Value(row) {
      return row.userId;
    }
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
    :trans-row2-value="transRow2Value"
    placeholder="请选择供应商"
  />
</template>

<style scoped lang="scss">

</style>
