<template>
  <div>
    <!-- {{ item }} -->
    <div class="f14">
      {{ item.name }} / {{ item.code }}
    </div>

    <LineChart :chart-data="{}" height="275px" />
  </div>
</template>

<script>
import { getDeviceHistoryByPropertyId } from '@/api/business/device'
import LineChart from '../../dashboard/LineChart.vue'

export default {
  name: "DeviceHistoryProperty",
  components: {
    LineChart
  },
  props: {
    item: {
      type: Object,
      default: {}
    }
  },
  data() {
    return {
      loading: false,
      query: {},
      list: []
    }
  },
  watch: {
  },
  methods: {
    getDeviceHistoryByPropertyId () {
      console.log(this.item.history)
      this.loading = true
      getDeviceHistoryByPropertyId(this.item.history[0].deviceId, this.item.history[0].propertyId, this.query).then(response => {
        this.loading = false
        console.log(response.data)
        this.list = response.data
      })
    }
  },
  created() {
    this.getDeviceHistoryByPropertyId()
  }
}
</script>