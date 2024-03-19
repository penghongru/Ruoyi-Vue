<template>
  <company type="9" :singleSelect="true" :operatingState="true" v-on:onSingleSelect = 'showMsgfromChild'/>
</template>

<script>
import Company from "@/components/Company/index.vue";

export default {
  components: {Company},
  props: {
    singleSelect: {
      type: Boolean,
      default: false,
    },

  },
  data(){
    return{

    };
  },
  methods:{
    showMsgfromChild(row){

      this.$emit('StorageCompany', row)
    }
  },

}
</script>
