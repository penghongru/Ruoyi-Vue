<template>
  <div class="app-layout">
    <app-main />
  </div>
</template>

<script>
import { AppMain } from './components'

export default {
  name: 'AppLayout',
  components: {
    AppMain
  }
}
</script>

<style lang="scss" scoped>
.app-layout {
  width: 100%;
  height: 100vh;
  overflow: auto;
  background: #f0f2f5;
}
</style>

