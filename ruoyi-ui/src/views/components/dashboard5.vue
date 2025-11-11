<template>
  <div class="pos-r">
    <Preview :title="title" :background-img="backgroundImg" :metadata="metadata" :active="0" :is-show="true" 
     style-str="width: calc(100%); height: calc(100vh - 100px); left: 0; top: 0; z-index: 9999;" />
  </div>
</template>
<script>
import { listCustomer_configuration, getCustomer_configuration } from "@/api/project/customer_configuration";
import Preview from '../project/customer_configuration/components/preview.vue'

export default {
  name: 'Design',
  components: {
    Preview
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
    this.getList()
  },
  methods: {
    getList () {
      listCustomer_configuration({ type: 1 }).then(response => {
        this.getCustomer_configuration(response.rows[0].id)
      });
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