<template>
  <div v-if="!loading" class="w100">
    <el-select v-model="model" filterable :multiple="multiple" clearable class="w100">
      <el-option v-for="(option, idx) in listData" :value="option.userId + ''" :key="idx" :label="option.userName">
        <span>{{ option.userName }}</span>
        <span style="float:right;color:#ccc" class="m-l">
          {{ option.nickName }}
        </span>
      </el-option>
    </el-select>
  </div>
</template>
<script>
import { listUser } from "@/api/system/user";

export default {
  components: {
  },
  props: {
    value: {
      type: [String, Array]
    },
    multiple: {
      type: Boolean,
      default: false
    }
  },
  data () {
    return {
      loading: false,
      model: null,
      listData: []
    }
  },
  watch: {
    'value': function () {
      this.model = this.value
    },
    'model': function () {
      this.setValue(this.model)
    }
  },
  methods: {
    setValue (value) {
      this.$emit('input', value)
    },
    getMyUsers () {
      this.$set(this, 'loading', true)
      listUser({ pageSize: 500 }).then(response => {
        this.listData = response.rows;
        this.loading = false;
      });
    }
  },
  mounted () {
    this.model = this.value
    this.getMyUsers()
  }
}
</script>
