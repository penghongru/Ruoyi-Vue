<template>
  <company type="8"
           :ControlsButtonStatus="'1'"
           :QueryButtonStatus="'1'"
           :ModifyButtonStatus="'1'"
  />
</template>

<script>
import Company from "@/components/Company/index.vue";

export default {
  components: {Company}
}
</script>
