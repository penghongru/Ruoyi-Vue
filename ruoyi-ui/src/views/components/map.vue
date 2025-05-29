<template>
  <div>
    <div :style="{height: '600px', width:'100%'}" :id="id"></div>
    <div id="tooltip" class="tooltip"></div>
  </div>
</template>
<script>
import { mapStatistic } from '@/api/dashboard'
import dian from '@/assets/images/dian.png'

export default {
  components: {
  },
  data () {
    return {
      map: null,
      array: [],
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
      var map = new TMap.Map(document.getElementById(this.id), {
        center: new TMap.LatLng(35.86166, 104.195397),
        zoom: 5,
        mapStyleId: 'style1'
      });

      for (let i = 0; i < this.array.length; i++) {
        const element = this.array[i];
        console.log(element)
        var marker = new TMap.MultiMarker({
            id: "marker-layer-" + element.id, //图层id
            map: map,
            styles: { //点标注的相关样式
                "marker": new TMap.MarkerStyle({
                    "width": 12,
                    "height": 12,
                    "anchor": { x: 6, y: 6 },
                    "src": dian,
                })
            },
            geometries: [{ //点标注数据数组
                "id": "marker-geometries-" + element.id, //图层id
                "styleId": "marker",
                "position": new TMap.LatLng(element.latitude, element.longitude),
                "properties": {
                    "title": "marker"
                }
            }]
        });

        marker.on('mouseover', (e) => {
          const { name, desc } = e.target.getProperties();
          const tooltip = document.getElementById('tooltip');
          
          // 显示悬停提示
          tooltip.textContent = `${name}: ${desc}`;
          tooltip.style.display = 'block';
          
          // 计算提示框位置（基于鼠标坐标）
          const pixel = map.pointToPixel(e.target.getPosition());
          const containerPoint = map.containerPointToPagePoint(pixel);
          tooltip.style.left = containerPoint.x + 10 + 'px';
          tooltip.style.top = containerPoint.y - 30 + 'px';
        });

        marker.on('mouseout', () => {
          document.getElementById('tooltip').style.display = 'none';
        });

      }

    },
    onMapInited (e) {
      console.log(e);
    }
  },
  mounted () {
    this.mapStatistic()
  }
}
</script>
