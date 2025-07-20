<template>
  <div>
    <!-- {{ item }} -->
    <div class="f14">
      {{ item.name }} / {{ item.code }}
    </div>

    <LineChart :chart-data="line" height="275px" />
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
      list: [],
      line: {}
    }
  },
  watch: {
  },
  methods: {
    doLine () {
      let base = +new Date(1988, 9, 3);
      let oneDay = 24 * 3600 * 1000;
      let data = [[base, Math.random() * 300]];
      for (let i = 1; i < 20000; i++) {
        let now = new Date((base += oneDay));
        data.push([+now, Math.round((Math.random() - 0.5) * 20 + data[i - 1][1])]);
      }
      this.line = {
        tooltip: {
          trigger: 'axis',
          position: function (pt) {
            return [pt[0], '0px'];
          }
        },
        xAxis: {
          type: 'time',
          boundaryGap: false
        },
        yAxis: {
          type: 'value',
          boundaryGap: [0, '100%']
        },
        dataZoom: [
          {
            type: 'inside',
            start: 0,
            end: 100
          },
          {
            start: 0,
            end: 100
          }
        ],
        series: [
          {
            name: '',
            type: 'line',
            smooth: true,
            symbol: 'none',
            areaStyle: {},
            data: data
          }
        ]
      };
    },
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
    this.doLine()
    this.getDeviceHistoryByPropertyId()
  }
}
</script>