<template>
  <company type="2"  :singleSelect="true" @onSingleSelect="MotorcadeSelectList"/>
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
