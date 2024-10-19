<template>
  <div>
    <!-- 入库记录 / 出库记录 / 入库记录（状态是取消 status 前端自定义） -->
    <div class="d-f">
      <router-link to="/terminal/ledger" type="primary" round size="small" :class="'el-button terminal-button el-button--small is-round ' + (selected === 't1' ? 'el-button--primary' : '')">
        <div class="terminal-div">
          称重入库台账
        </div>
      </router-link>
      <router-link to="/terminal/ledger-t2" type="primary" round size="small" :class="'el-button terminal-button el-button--small is-round ' + (selected === 't2' ? 'el-button--primary' : '')">
        <div class="terminal-div">
          出库台账
        </div>
      </router-link>
      <router-link to="/terminal/ledger-t3" type="primary" round size="small" :class="'el-button terminal-button el-button--small is-round ' + (selected === 't3' ? 'el-button--primary' : '')">
        <div class="terminal-div">
          取消称重台账
        </div>
      </router-link>
    </div>
  </div>
</template>
<script>
export default {
  name: 'Setting',
  props: {
    selected: {
      type: String
    }
  },
  data () {
    return {
      model: []
    }
  },
  watch: {
  },
  methods: {
  },
  mounted () {
  }
}
</script>
