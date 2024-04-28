<template>
  <company type="8"
           :singleSelect="true"
           :ControlsButtonStatus="'1'"
           :QueryButtonStatus="'1'"
           :ModifyButtonStatus="'1'"
           @onSingleSelect="portSelectList"
  />
</template>

<script>
import Company from "@/components/Company/index.vue";

export default {
  name: "port",
  components: {Company},
  data() {
    return {}
  },
  methods: {
    portSelectList(row) {
      this.$emit('onSingleSelectPort', row)
    },
  }
}
</script>
