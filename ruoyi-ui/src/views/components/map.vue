<template>
  <div :style="{height: '600px', width:'100%'}" :id="id"></div>
</template>
<script>
import * as echarts from 'echarts'
import 'echarts/theme/infographic.js'
import chinaGeo from './china.json'
import { mapStatistic } from '@/api/dashboard'

var keyList = {
  'ip': 'IP数',
  'pv': '浏览量(PV)',
  'uv': '访客数(UV)',
  'nuv': '新访客'
}
export default {
  data () {
    return {
      array: {},
      id: 'my-chart-map-' + Math.round(Math.random() * 100000000)
    }
  },
  methods: {
    refLine () {
      this.mapStatistic()
    },
    mapStatistic () {
      mapStatistic().then(response => {
        this.array = response.data
        this.drawLine()
      })
    },
    drawLine () {
      var maxValue = 0
      var seriesData = []
      var array = this.array
      var obj = {}
      for (var city in array) {

        var c = 0
        for (var key in array[city]) {
          for (var c in array[city][key]) {
            c += parseInt(array[city][key][c].count)
          }  
        }

        seriesData.push({
          name: city.substr(0, city.length - 1),
          value: c
        })
        obj[city.substr(0, city.length - 1)] = array[city]

        if (c > maxValue) {
          maxValue = c
        }
      }
      let charts = echarts.init(this.$el, 'macarons')
      echarts.registerMap('china', chinaGeo)
      charts.setOption({
        geo: {
          type: 'map',
          map: 'china',
          label: {
            normal: {
              color: '#000000',
              show: true
            }
          }
        },
        tooltip: {
          trigger: 'item',
          showDelay: 0,
          transitionDuration: 0.2,
          formatter: function (params) {
            var str = params.name + '<br />'
            if (obj[params.name]) {
              for (var c in obj[params.name]) {
                for (var k in obj[params.name][c]) {
                  str += obj[params.name][c][k].name + ': <strong>' + obj[params.name][c][k].count + '</strong><br />'
                }
              }
            }
            return '<div style="padding: 5px; text-align: left;">' + str + '</div>'
          }
        },
        visualMap: {
          left: 'right',
          min: 0,
          max: maxValue * 1.01,
          text: ['High', 'Low'],
          realtime: false,
          calculable: true,
          inRange: {
            color: ["#F0F8FF", "#E8F5FF", "#D0E8FF", "#AEC6FF", "#87CEFF", "#64B0FF", "#4096FF"]
          }
        },
        grid: {
          left: '3%',
          right: '4%',
          bottom: '3%',
          containLabel: true
        },
        series: [
          {
            type: 'map',
            map: 'china',
            label: {
              show: true
            },
            data: seriesData
          }
        ]
      })

      console.log(seriesData)

      window.addEventListener('resize', function () {
        charts.resize()
      })
    }
  },
  mounted () {
    this.mapStatistic()
  }
}
</script>
