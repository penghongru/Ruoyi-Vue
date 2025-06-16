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

    <div class="w100" style="position: absolute; top: 0px; left: 0px; z-index: 99; padding: 20px;">
      <el-row class="w100" :gutter="20">
        <el-col :span="7">
          <div class="zt-box">
            <div class="icon-quan">
              <svg  class="icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="3677" width="32" height="32"><path d="M768 1024H256C115.2 1024 0 908.8 0 768V256C0 115.2 115.2 0 256 0h512c140.8 0 256 115.2 256 256v512c0 140.8-115.2 256-256 256z" fill="#10C7C1" p-id="3678"></path><path d="M426.666667 268.8c0 38.4 29.866667 68.266667 68.266666 68.266667s68.266667-29.866667 68.266667-68.266667-29.866667-68.266667-66.133333-68.266667-70.4 32-70.4 68.266667z m-198.4 394.666667c19.2 32 61.866667 44.8 93.866666 25.6 32-19.2 44.8-61.866667 25.6-93.866667-12.8-21.333333-34.133333-34.133333-59.733333-34.133333-23.466667 0-46.933333 12.8-59.733333 34.133333-12.8 21.333333-12.8 46.933333 0 68.266667z m441.6 25.6c21.333333 12.8 46.933333 12.8 68.266666 0s34.133333-34.133333 34.133334-59.733334-12.8-46.933333-34.133334-59.733333c-21.333333-12.8-46.933333-12.8-68.266666 0s-34.133333 34.133333-34.133334 59.733333 12.8 49.066667 34.133334 59.733334z m-260.266667-185.6c0 46.933333 38.4 85.333333 85.333333 85.333333s85.333333-38.4 85.333334-85.333333-38.4-85.333333-85.333334-85.333334-85.333333 38.4-85.333333 85.333334z m209.066667 76.8c23.466667-40.533333 70.4-57.6 115.2-42.666667 12.8-104.533333-44.8-204.8-142.933334-247.466667-10.666667 44.8-49.066667 76.8-96 76.8s-85.333333-32-96-76.8c-96 42.666667-155.733333 142.933333-142.933333 247.466667 42.666667-12.8 91.733333 4.266667 113.066667 44.8 23.466667 40.533333 14.933333 89.6-19.2 121.6 85.333333 64 200.533333 64 285.866666 0-32-32-40.533333-83.2-17.066666-123.733333z m-123.733334 44.8c-66.133333 0-121.6-53.333333-121.6-121.6s53.333333-121.6 121.6-121.6 121.6 53.333333 121.6 121.6-55.466667 121.6-121.6 121.6z" fill="#FFFFFF" p-id="3679"></path></svg>
            </div>

            <div class="m-l">
              运行
              <div class="f22 strong c-success">
                {{ deviceStatusObj.online_count }}
              </div>
            </div>
          </div>
        </el-col>
        <el-col :span="7">
          <div class="zt-box">
            <div class="icon-quan">
              <svg t="1750011219519" class="icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="1754" width="32" height="32"><path d="M768 1024H256C115.2 1024 0 908.8 0 768V256C0 115.2 115.2 0 256 0h512c140.8 0 256 115.2 256 256v512c0 140.8-115.2 256-256 256z" fill="#FF9A2E" p-id="1755"></path><path d="M755.2 640h-192c-6.4 0-10.666667-4.266667-10.666667-10.666667v-23.466666c0-25.6-19.2-44.8-44.8-44.8h-44.8c-25.6 0-44.8 19.2-44.8 44.8v23.466666c0 6.4-4.266667 10.666667-10.666666 10.666667h-192C189.866667 640 170.666667 661.333333 170.666667 684.8v34.133333c0 25.6 19.2 44.8 44.8 44.8h539.733333c25.6 0 44.8-19.2 44.8-44.8v-34.133333c0-23.466667-19.2-44.8-44.8-44.8z" fill="#FFFFFF" p-id="1756"></path><path d="M507.733333 147.2l51.2 102.4c4.266667 6.4 10.666667 12.8 19.2 12.8l113.066667 17.066667c12.8 2.133333 23.466667 14.933333 21.333333 29.866666 0 4.266667-4.266667 10.666667-6.4 12.8l-81.066666 76.8c-6.4 6.4-8.533333 14.933333-6.4 23.466667l19.2 108.8c2.133333 12.8-6.4 25.6-19.2 29.866667-6.4 2.133333-10.666667 0-14.933334-2.133334l-102.4-53.333333c-6.4-4.266667-14.933333-4.266667-23.466666 0l-102.4 53.333333c-12.8 6.4-27.733333 2.133333-32-10.666666-2.133333-4.266667-2.133333-10.666667-2.133334-14.933334l19.2-108.8c2.133333-8.533333-2.133333-17.066667-6.4-23.466666l-78.933333-76.8c-10.666667-10.666667-10.666667-25.6 0-36.266667 4.266667-4.266667 8.533333-6.4 12.8-6.4l113.066667-17.066667c8.533333-2.133333 14.933333-6.4 19.2-12.8L471.466667 149.333333c6.4-12.8 19.2-17.066667 32-10.666666-2.133333 0 2.133333 4.266667 4.266666 8.533333z" fill="#FFFFFF" p-id="1757"></path></svg>
            </div>

            <div class="m-l">
              保养
              <div class="f22 strong c-orange">
                {{ deviceStatusObj.offline_count }}
              </div>
            </div>
          </div>
        </el-col>
        <el-col :span="7">
          <div class="zt-box">
            <div class="icon-quan">
              <svg t="1750011194851" class="icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="1531" width="32" height="32"><path d="M768 1024H256C115.2 1024 0 908.8 0 768V256C0 115.2 115.2 0 256 0h512c140.8 0 256 115.2 256 256v512c0 140.8-115.2 256-256 256z" fill="#F85835" p-id="1532"></path><path d="M753.066667 501.333333c0-4.266667 2.133333-6.4 2.133333-10.666666 0-106.666667-85.333333-192-189.866667-192-46.933333 0-93.866667 17.066667-130.133333 49.066666-76.8-25.6-160 17.066667-185.6 96-8.533333 27.733333-8.533333 57.6-2.133333 85.333334-49.066667 32-64 98.133333-29.866667 147.2 19.2 29.866667 53.333333 49.066667 89.6 49.066666h362.666667c70.4 0 128-57.6 128-128 0-36.266667-17.066667-72.533333-44.8-96m-360.533334 10.666667c0 12.8-8.533333 21.333333-21.333333 21.333333s-21.333333-8.533333-21.333333-21.333333v-42.666667c0-12.8 8.533333-21.333333 21.333333-21.333333s21.333333 8.533333 21.333333 21.333333v42.666667z m85.333334 0c0 12.8-8.533333 21.333333-21.333334 21.333333s-21.333333-8.533333-21.333333-21.333333v-42.666667c0-12.8 8.533333-21.333333 21.333333-21.333333s21.333333 8.533333 21.333334 21.333333v42.666667z m85.333333 0c0 12.8-8.533333 21.333333-21.333333 21.333333s-21.333333-8.533333-21.333334-21.333333v-42.666667c0-12.8 8.533333-21.333333 21.333334-21.333333s21.333333 8.533333 21.333333 21.333333v42.666667z m85.333333 0c0 12.8-8.533333 21.333333-21.333333 21.333333s-21.333333-8.533333-21.333333-21.333333v-42.666667c0-12.8 8.533333-21.333333 21.333333-21.333333s21.333333 8.533333 21.333333 21.333333v42.666667z m-10.666666 138.666667h-277.333334c-17.066667 0-32-14.933333-32-32s14.933333-32 32-32h277.333334c17.066667 0 32 14.933333 32 32s-14.933333 32-32 32" fill="#FFFFFF" p-id="1533"></path></svg>
            </div>

            <div class="m-l">
              数据异常
              <div class="f22 strong c-red">
                {{ deviceStatusObj.error_count }}
              </div>
            </div>
          </div>
        </el-col>
      </el-row>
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
  props: {
    deviceStatusObj: {
      type: Object
    }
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

      var length = this.array.length > 250 ? 250 : this.array.length;
      for (let i = 0; i < length; i++) {
        const element = this.array[i];
        if (element.type !== '终端客户') {
          console.log(element)
        }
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
          
          if (element.type === '终端客户') {
            infoWindow.setContent('<div style="color: #000; text-align: left; font-size: 12px;">' + element.name + '<br />用户类型' + element.type + '<br />' + (element.type === '终端客户' ? '拥有数量：' : '售出数量：') + '：' + element.count + '</div>');
          } else {
            if (element.bi_count > 0) {
              infoWindow.setContent('<div style="color: #000; text-align: left; font-size: 12px;">' + element.name + '<br />用户类型' + element.type + '<br />终端用户(BI)：' + element.count + '</div>');
            } else if (element.air_dry_count > 0) {
              infoWindow.setContent('<div style="color: #000; text-align: left; font-size: 12px;">' + element.name + '<br />用户类型' + element.type + '<br />终端用户(干燥机)：' + element.count + '</div>');
            } else {
              infoWindow.setContent('<div style="color: #000; text-align: left; font-size: 12px;">' + element.name + '<br />用户类型' + element.type + '<br />' + (element.type === '终端客户' ? '拥有数量：' : '售出数量：') + '：' + element.count + '</div>');
            }
          }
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
