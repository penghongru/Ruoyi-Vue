<template>
  <company type="6" :singleSelect="true" :ControlsButtonStatus="'1'" :ModifyButtonStatus="'1'" :QueryButtonStatus="'1'"
           v-on:onSingleSelect='showMsgfromChild'/>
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
  data() {
    return {};
  },
  methods: {
    showMsgfromChild(row) {

      this.$emit('StorageCompany', row)
    }
  },

}
</script>
