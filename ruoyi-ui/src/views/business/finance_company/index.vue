<template>
  <company
    :ControlsButtonStatus="'1'"
    :VisitLogStatus="'1'"
    :QueryButtonStatus="'1'"
    :ModifyButtonStatus="'1'"
    type="1"/>
</template>

<script>
import Company from "@/components/Company/index.vue";

export default {
  components: {Company}
}
</script>
