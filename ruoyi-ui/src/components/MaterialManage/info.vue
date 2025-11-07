<template>
  <span>
    <span v-if="materialInfo.id" class="df-c f14">
      {{ materialInfo.name }}
    </span>
    <span v-if="!materialInfo.id">
      <i class="el-icon-loading"></i>
      <span>
       ...
     </span>
    </span>
  </span>
</template>

<script>
import { getMaterial_config, listMaterial_config } from "@/api/basic/material_config";

export default {
  name: 'ProductInfo',
  components: {
  },
  props: {
    materialId: {
      type: Number,
      default: 0
    },
    materialCode: {
      type: [Number, String],
      default: 0
    }
  },
  data () {
    return {
      materialInfo: {}
    }
  },
  computed: {
  },
  watch: {
    'materialId': function () {
      this.getMaterial_config()
    },
    'materialCode': function () {
      this.getMaterial_config()
    },
  },
  methods: {
    getMaterial_config () {
      console.log(this.materialId)
      if (this.materialId && !window.materialInfoList['material-' + this.materialId]) {
        window.materialInfoList['material-' + this.materialId] = 'loading'
        getMaterial_config(this.materialId).then((response) => {
          console.log(response)
          if (response.code === 200) {
            window.materialInfoList['material-' + this.materialId] = response.data
          } else {
            window.materialInfoList['material-' + this.materialId] = {
              id: this.materialId,
              name: '-'
            }
          }
          this.$set(this, 'materialInfo', window.materialInfoList['material-' + this.materialId])
        })
      } else if (this.materialCode && !window.materialInfoList['material-' + this.materialCode]) {
        window.materialInfoList['material-' + this.materialCode] = 'loading'
        if (this.materialCode) {
          listMaterial_config({ code: this.materialCode }).then((response) => {
            console.log(response)
            if (response.code === 200) {
              window.materialInfoList['material-' + this.materialCode] = response.rows[0] ? response.rows[0] : {
                id: this.materialCode,
                name: '-'
              }
            } else {
              window.materialInfoList['material-' + this.materialCode] = {
                id: this.materialCode,
                name: '-'
              }
            }
            this.$set(this, 'materialInfo', window.materialInfoList['material-' + this.materialCode])
          })
        }
      } else if (window.materialInfoList['material-' + this.materialId] === 'loading') {
        setTimeout(() => {
          this.getMaterial_config()
        }, Math.random() * 1000)
      } else {
        if (this.materialId) {
          this.$set(this, 'materialInfo', window.materialInfoList['material-' + this.materialId])
        } else if (this.materialCode) {
          this.$set(this, 'materialInfo', window.materialInfoList['material-' + this.materialCode])
        }
      }
    }
  },
  mounted () {
    if (!window.materialInfoList) {
      window.materialInfoList = {}
    }
    window.materialInfoList['material-0'] = {
      id: '0',
      name: '-'
    }
    setTimeout(() => {
      this.getMaterial_config()
    }, Math.random() * 1000)
  }
}
</script>
