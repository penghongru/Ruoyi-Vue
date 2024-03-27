

<template>
  <div class="app-container">
    <iframe :src="link" style="width: 90vw;height: 90vh">

    </iframe>
  </div>
</template>
<script>

export default {
  name: 'KimiAI',
  props: {
  },
  data() {
    return {
      link: 'https://kimi.moonshot.cn/chat/cnviljcbbvdg9bvjsqog'
    };
  },
  computed: {
  },
  methods: {
  }
}
</script>
<style scoped lang="scss">

</style>
