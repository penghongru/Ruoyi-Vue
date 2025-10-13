<template>
  <div class="app-container body-h">
    <Preview v-if="id" :title="title" :background-img="backgroundImg" :metadata="metadata" :active="0" @setActive="setActive" :is-show="true" />
  </div>
</template>
<script>
import { getCustomer_configuration, updateCustomer_configuration } from "@/api/project/customer_configuration";
import Preview from './components/preview.vue'
import Setting from './components/setting.vue'

export default {
  name: 'Design',
  components: {
    Preview,
    Setting
  },
  data() {
    return {
      id: null,
      title: '',
      backgroundImg: '',
      metadata: {
        list: []
      },
      baseUrl: process.env.VUE_APP_BASE_API,
      materialList: [],
    };
  },
  created() {
    const id = this.$route.params && this.$route.params.id
    if (id !== ':id') {
      this.id = id
      this.getCustomer_configuration(id)
    }
  },
  methods: {
    setActive (idx) {
    },
    getCustomer_configuration (id) {
      getCustomer_configuration(id).then(response => {
        try {
          this.title = response.data.name
          this.backgroundImg = process.env.VUE_APP_BASE_API + response.data.backgroundImg
          if (response.data.metadata) {
            this.metadata = JSON.parse(response.data.metadata)
          }
        } catch (error) {
          this.metadata = {
            list: []
          };
        }
      });
    }
  }
}
</script>