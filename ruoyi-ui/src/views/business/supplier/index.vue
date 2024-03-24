<template>
  <company :ControlsButtonStatus="'1'"
           :VisitLogStatus="'1'"
           :QueryButtonStatus="'1'"
           :ModifyButtonStatus="'1'"

           type="0"/>
</template>

<script>
import Company from "@/components/Company/index.vue";

export default {
  components: {Company}
}
</script>
