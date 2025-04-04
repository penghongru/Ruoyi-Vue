<template>
  <div class="read-command">
    <div class="w100 block">
      <el-button @click="addItem" type="primary" class="pull-right m-t-xs" size="mini">添加</el-button>
    </div>

    <div class="w100 d-fr">
      <div v-for="(item, idx) in arr" :key="idx" class="m-t-xs d-f">
        <el-input v-model="arr[idx]" placeholder="请输入指令" clearable @change="change" size="mini"></el-input>
        <el-button @click="removeItem(idx)" type="danger" class="pull-right m-t-xs m-l" size="mini">删除</el-button>
      </div>
    </div>
  </div>
</template>
<script>
export default {
  name: "ReadCommand",
  props: {
    value: {
      type: String
    }
  },
  data() {
    return {
      arr: []
    };
  },
  watch: {
    'value': function () {
      this.refArr()
    }
  },
  computed: {
  },
  created() {
    this.refArr()
  },
  methods: {
    refArr () {
      if (!this.value) {
        return this.arr = []
      }
      try {
        this.arr = JSON.parse(this.value)
      } catch (e) {
        this.arr = []
      }
    },
    setValue (value) {
      this.$emit('input', value)
      this.open = false
    },

    change () {
      this.setValue(JSON.stringify(this.arr)  )
    },

    addItem () {
      this.arr.push('')
    },
    removeItem (idx) {
      this.arr.splice(idx, 1)
      this.change()
    }
  }
}
</script>
<style scoped>
</style>