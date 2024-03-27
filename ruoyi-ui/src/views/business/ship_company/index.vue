<template>
  <company type="3" :singleSelect="true"
           :ControlsButtonStatus="'1'"
           :QueryButtonStatus="'1'"
           :ModifyButtonStatus="'1'"
           @onSingleSelect="shipCompanySelectList"/>
</template>

<script>
import Company from "@/components/Company/index.vue";

export default {
  name:"shipCompany",
  components: {Company},
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
  },
  data(){
    return {

    }
  },
  methods: {
    shipCompanySelectList(row) {
      this.$emit('onSingleSelectShipping', row)
    },
  }
}
</script>
