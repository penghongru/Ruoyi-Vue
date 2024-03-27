<template>
  <company type="2"  :singleSelect="true"
           :ControlsButtonStatus="'1'"
           :QueryButtonStatus="'1'"
           :ModifyButtonStatus="'1'" @onSingleSelect="MotorcadeSelectList"/>
</template>

<script>
import Company from "@/components/Company/index.vue";

export default {
  name: "fleet",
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
  methods:{
    MotorcadeSelectList(row){

      this.$emit('onSingleSelectMotorcade', row)
    },
  },
}
</script>
