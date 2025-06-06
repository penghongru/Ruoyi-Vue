<template>
  <div style="height: 613px; width: 100%; overflow: hidden; position: relative;">
    <div :style="{height: '750px', width:'100%'}" :id="id"></div>
    <div id="tooltip" class="tooltip"></div>
    <div style="position: absolute; bottom: 10px; left: 10px; z-index: 99;">
      <div class="df-c">
        <img :src="dian1" class="m-r-xs" />终端客户
      </div>
      <div class="df-c m-t-xs">
        <img :src="dian2" class="m-r-xs" />渠道伙伴
      </div>
    </div>
  </div>
</template>
<script>
import { mapStatistic } from '@/api/dashboard'
import dian1 from '@/assets/images/dian2.png'
import dian2 from '@/assets/images/dian1.png'

export default {
  components: {
  },
  data () {
    return {
      map: null,
      array: [],
      dian1: dian1,
      dian2: dian2,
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

      var infoWindow = new TMap.InfoWindow({
          map: map,
          position: new TMap.LatLng(39.984104, 116.307503),
      });
      infoWindow.close();

      var length = this.array.length > 1000 ? 1000 : this.array.length;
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
                    "src": element.type === '终端客户' ? dian1 : dian2,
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

        marker.on('mouseover', (evt) => {
          infoWindow.open();
          infoWindow.setPosition(evt.geometry.position);
          console.log()
          infoWindow.setContent('<div style="color: #000; text-align: left; font-size: 12px;">' + element.name + '<br />用户类型' + element.type + '<br />' + (element.type === '终端客户' ? '拥有数量：' : '售出数量：') + '：' + element.count + '</div>');
        });

        marker.on('mouseout', () => {
          // infoWindow.close()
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
