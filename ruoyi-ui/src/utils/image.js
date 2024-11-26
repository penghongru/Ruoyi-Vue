import QRCode from 'qrcode';

export function generateImages (printType, data, waste, enterprise, user) {
  printType = '3'
  console.log(JSON.stringify(data))
  console.log(JSON.stringify(waste))

  const canvas = document.createElement('canvas');
  const ctx = canvas.getContext('2d');

  // 设置 Canvas 尺寸
  switch (printType) {
    case '1':
      canvas.width = 800;
      canvas.height = 800;
      break;
    case '2':
      canvas.width = 1200;
      canvas.height = 1200;
      break;
    case '3':
      canvas.width = 1600;
      canvas.height = 1600;
      break;
  }

  // 绘制背景色
  ctx.fillStyle = "#fff";
  ctx.fillRect(0, 0, canvas.width, canvas.height);

  // wasteName
  ctx.font = "40px Arial";
  ctx.fillStyle = "black";

  var mainComponents1 = waste.mainComponents.substr(0, 27)
  var mainComponents2 = waste.mainComponents.substr(27)
  var dangerous1 = waste.dangerous.substr(0, 27)
  var dangerous2 = waste.dangerous.substr(27)
  var emergencyMeasure1 = waste.emergencyMeasure.substr(0, 27)
  var emergencyMeasure2 = waste.emergencyMeasure.substr(27)

  ctx.fillText(waste.type, 373, 215);
  ctx.fillText(data.wasteName + '/' + waste.bigNo, 373, 215 + 40 + 62);
  ctx.fillText(waste.littleNo, 373, 215 + 40 + 62 + 40 + 57);
  ctx.fillText(waste.pattern, 879, 215 + 40 + 62 + 40 + 57);
  ctx.fillText(mainComponents1, 373, 215 + 40 + 62 + 40 + 57 + 40 + 71);
  ctx.fillText(mainComponents2, 173, 215 + 40 + 62 + 40 + 57 + 40 + 71 + 40 + 52);
  ctx.fillText(dangerous1, 373, 215 + 40 + 62 + 40 + 57 + 40 + 71 + 40 + 125);
  ctx.fillText(dangerous2, 173, 215 + 40 + 62 + 40 + 57 + 40 + 71 + 40 + 125 + 40 + 52);
  ctx.fillText(emergencyMeasure1, 373, 215 + 40 + 62 + 40 + 57 + 40 + 71 + 40 + 125 + 40 + 52 + 40 + 69);
  ctx.fillText(emergencyMeasure2, 173, 215 + 40 + 62 + 40 + 57 + 40 + 71 + 40 + 125 + 40 + 52 + 40 + 69 + 40 + 55);
  ctx.fillText('数字识别码', 500, 215 + 40 + 62 + 40 + 57 + 40 + 71 + 40 + 125 + 40 + 52 + 40 + 69 + 40 + 55 + 40 + 56);

  ctx.fillText(enterprise, 510, 215 + 40 + 62 + 40 + 57 + 40 + 71 + 40 + 125 + 40 + 52 + 40 + 69 + 40 + 55 + 40 + 56 + 40 + 67);
  ctx.fillText(user, 530, 215 + 40 + 62 + 40 + 57 + 40 + 71 + 40 + 125 + 40 + 52 + 40 + 69 + 40 + 55 + 40 + 56 + 40 + 67 + 40 + 48);
  ctx.fillText(data.createTime, 373, 215 + 40 + 62 + 40 + 57 + 40 + 71 + 40 + 125 + 40 + 52 + 40 + 69 + 40 + 55 + 40 + 56 + 40 + 67 + 40 + 48 + 40 + 57);
  ctx.fillText(data.weight + ' ' + data.unit, 879, 215 + 40 + 62 + 40 + 57 + 40 + 71 + 40 + 125 + 40 + 52 + 40 + 69 + 40 + 55 + 40 + 56 + 40 + 67 + 40 + 48 + 40 + 57);

  // waste.dangerFeature = '腐蚀,毒性,易燃,反应'
  let arr = waste.dangerFeature.split(',')

  // 设置线条样式
  ctx.lineWidth = 5; // 设置线条宽度
  ctx.strokeStyle = '#000'; // 设置线条颜色为绿色

  for (var idx in arr) {
    switch (arr[idx]) {
      case '腐蚀':
      case '腐蚀性':
        ctx.beginPath();
        ctx.moveTo(1161, 411); // 起点
        ctx.lineTo(1170, 421); // 画到第二个点
        ctx.lineTo(1190, 401); // 画到第三个点，形成勾形
        ctx.stroke(); // 渲染路径
        break;
      case '毒性':
        ctx.beginPath();
        ctx.moveTo(1281, 411); // 起点
        ctx.lineTo(1290, 421); // 画到第二个点
        ctx.lineTo(1310, 401); // 画到第三个点，形成勾形
        ctx.stroke(); // 渲染路径
        break;
      case '易燃':
      case '易燃性':
        ctx.beginPath();
        ctx.moveTo(1161, 488); // 起点
        ctx.lineTo(1170, 498); // 画到第二个点
        ctx.lineTo(1190, 478); // 画到第三个点，形成勾形
        ctx.stroke(); // 渲染路径
        break;
      case '反应':
      case '反应性':
        ctx.beginPath();
        ctx.moveTo(1281, 488); // 起点
        ctx.lineTo(1290, 498); // 画到第二个点
        ctx.lineTo(1310, 478); // 画到第三个点，形成勾形
        ctx.stroke(); // 渲染路径
        break;
    }
  }

  // 获取图像数据 URL
  const imgData = canvas.toDataURL("image/png");
  return imgData

}
