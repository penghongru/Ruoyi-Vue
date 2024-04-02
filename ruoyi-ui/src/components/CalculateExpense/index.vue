<template>
  <el-descriptions :column="3" border v-if="Array.isArray(sumFeeInfos) && sumFeeInfos.length">
    <template v-for="(item, index) in sumFeeInfos">
      <el-descriptions-item label="费用名称">
        {{ item.feeName }}
      </el-descriptions-item>
      <el-descriptions-item label="结算单位">
        {{ item.originName }}
      </el-descriptions-item>
      <el-descriptions-item label="费用">
        {{ item.value }}
      </el-descriptions-item>
    </template>
  </el-descriptions>
  <div v-else>
    未录入费用信息, 统计信息为空
  </div>
</template>

<script>


export default {
  name: "CalculateExpense",
  components: {},
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },


  },

  data() {
    return {
      sumFeeInfos: []
    };
  },
  methods: {
    setSumFeeInfos(data) {
      this.sumFeeInfos = data
    },
  },
}
</script>

<style scoped>

</style>
