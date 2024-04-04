<template>
  <company :ModifyButtonStatus="'1'" :QueryButtonStatus="'1'" type="9" :VisitLogStatus="'1'"/>
</template>

<script>
import Company from "@/components/Company/index.vue";

export default {
  name: "sales_customer",
  components: {Company},
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
    // 操作按钮状态 0/隐藏, 1/显示
    ControlsButtonStatus: {
      type: String,
      default: '0',
    },
    //增加按钮状态 0/隐藏, 1/显示
    AddButtonStatus: {
      type: String,
      default: '0',
    },
    //修改按钮状态 0/隐藏, 1/显示
    ModifyButtonStatus: {
      type: String,
      default: '0',
    },
    //查询按钮状态 0/隐藏, 1/显示
    QueryButtonStatus: {
      type: String,
      default: '0',
    },
  },
  data() {
    return {}
  },
  methods: {
    MotorcadeSelectList(row) {

      this.$emit('onSingleSelectMotorcade', row)
    },
  },
}
</script>
