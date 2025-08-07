<template>
  <span>
    <span v-if="agentInfo.id" class="df-c f14">
      {{ agentInfo.name }}
    </span>
    <span v-if="!agentInfo.id">
      <i class="el-icon-loading"></i>
      <span>
       ...
     </span>
    </span>
  </span>
</template>

<script>
import { getAgent } from "@/api/business/agent";

export default {
  name: 'DeviceInfo',
  components: {
  },
  props: {
    agentId: {
      type: Number,
      default: 0
    }
  },
  data () {
    return {
      agentInfo: {}
    }
  },
  computed: {
  },
  watch: {
    'agentId': function () {
      this.getAgent()
    }
  },
  methods: {
    getAgent () {
      if (this.agentId === null) {
        this.$set(this, 'agentInfo', {
          id: -9,
          name: '未选择'
        })
      } else if (!window.agentInfoList['agent-' + this.agentId]) {
        window.agentInfoList['agent-' + this.agentId] = 'loading'
        getAgent(this.agentId).then((response) => {
          console.log(response)
          if (response.code === 200) {
            window.agentInfoList['agent-' + this.agentId] = response.data
          } else {
            window.agentInfoList['agent-' + this.agentId] = {
              id: this.agentId,
              name: '-'
            }
          }
          this.$set(this, 'agentInfo', window.agentInfoList['agent-' + this.agentId])
        })
      } else if (window.agentInfoList['agent-' + this.agentId] === 'loading') {
        setTimeout(() => {
          this.getAgent()
        }, Math.random() * 1000)
      } else {
        this.$set(this, 'agentInfo', window.agentInfoList['agent-' + this.agentId])
      }
    }
  },
  mounted () {
    if (!window.agentInfoList) {
      window.agentInfoList = {}
    }
    window.agentInfoList['agent-0'] = {
      id: '0',
      name: '未选择'
    }
    setTimeout(() => {
      this.getAgent()
    }, Math.random() * 1000)
  }
}
</script>
