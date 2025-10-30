import QRCode from 'qrcode';
// import JSEncrypt from 'jsencrypt';
//
// const publicKey = `-----BEGIN PUBLIC KEY-----
// MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA7Q2WsFJ5CT9JYp7cYhI8
// eypcnWk7BtmC6PB0dEgjxgdYff3Mpphf3c6H6K4zOeTfgQ6aBhrh4TIyY4cOCur4
// T1tA0t3jjS+APtd7l4rTjS6Yh6RhNIT/z/AxegbcUkHc9yP6J5pL3CdsLljpF6GT
// HvIjBz3n1HvmTbMdkPa5AYd00GzghavjeH1TfT30V6Q56XXkbhcQK1w5wrSvL0cb
// 1ce3zqow2L3odmNpq6WTffTGKn7j0p9H6SyVf+G7LU9mTfuVbFxdmeJKq2/BzVZI
// QL1FFiHgIkU+Xz+JlHtT6rbf/YHo8vD9+1eDwskjoRO5pcr5zvULqJ4p03Jxdl+3
// FQIDAQAB
// -----END PUBLIC KEY-----`;
//
// const privateKey = `-----BEGIN PRIVATE KEY-----
// MIIBPAIBADANBgkqhkiG9w0BAQEFAASCAT9wggE6AgEAAkEAtjlE43z/DKmhfFn0
// 8/JhDovpqaLgFO+Py8ijWk34cqUxlQMyH6hrMlHgOe2LBQnJ8T9Y/xfoAPFdDbMb
// M5J4OBshZrsUJrJv6Or9twIu9jlgYloyHwaYYGJz/ygPntjl9mPbLRhL92oiIhYe
// Jk9MNKveX4DR5R0fONQ3NGggXX7I3OVYlsF3hHYwxht60FVltxmp1ld01EdHqbeD
// bvhgqP2jj39WcCKaaJqeoKZNoY3ISptVhtgDZTnQ+dyBNzGAQ69zFuhtqTpX0yjs
// 50zPbuymSXYzY2Bf9fDVmewO4FyMJgI+lfnVrVZ3hf3q1RZ1VY9dGh1BzGIsUxiY
// q60gppnXyXw9Jm/yIhoDFM44fPpBf0YHzJc/xGqA9Wbcabm4H7VCPq4eFnR7KNG3
// j8Zg4Lsmhw5Iug1HpiznR2sGBaIrmh3+/LB00sIRHTgQggGzAXCg04dPY9xg74qu
// bA==
// -----END PRIVATE KEY-----`;

export function mmToPx (mm) {
  // 1 英寸 = 25.4 毫米
  var dpi = 96
  return parseInt(mm * (dpi / 25.4))
}

export function generateImages (flag, printType, data, waste, enterprise, user) {
  printType = '3'
  var uploadInfo = null
  if (flag === '安徽' || flag === '山东') {
    if (typeof data.uploadInfo === 'string') {
      uploadInfo = JSON.parse(data.uploadInfo)
    } else {
      uploadInfo = data.uploadInfo
    }
  } else {
    // console.log(data)
    if (!data.uploadInfo) {
      throw new Error('数据未上报数据');
      return
    }
    uploadInfo = JSON.parse(data.uploadInfo)
  }
  if (flag === '湖北') {
    var patternArr = {
      'G': '气态',
      'S': '固态',
      'L': '液态',
      'SS': '半固态'
    }
    if (patternArr[waste.pattern]) {
      waste.pattern = patternArr[waste.pattern]
    }
    var dangerous = waste.dangerous
    waste.dangerous = waste.dangerFeature
    waste.dangerFeature = dangerous
  }

  // console.log(' - data ', data);
  // console.log(' - uploadInfo ', uploadInfo);

  const canvas = document.createElement('canvas');
  const qrCanvas = document.createElement('canvas');
  const ctx = canvas.getContext('2d');

  // 设置 Canvas 尺寸
  // switch (printType) {
  //   case '1':
  //     canvas.width = 800;
  //     canvas.height = 800;
  //     break;
  //   case '2':
  //     canvas.width = 1200;
  //     canvas.height = 1200;
  //     break;
  //   case '3':
  //     canvas.width = 755;
  //     canvas.height = 755;
  //     break;
  // }
  canvas.width = 755;
  canvas.height = 755;

  // 绘制背景色
  ctx.fillStyle = "#fff";
  ctx.fillRect(0, 0, canvas.width, canvas.height);

  // const encrypt = new JSEncrypt();
  // encrypt.setPublicKey(publicKey);
  // var text = encrypt.encrypt(data.id);
  // console.log('encrypt： ', text)
  //
  // const decrypt = new JSEncrypt();
  // decrypt.setPrivateKey(privateKey); // 设置私钥
  // console.log('decrypt： ', decrypt.decrypt(text))

  console.log(uploadInfo)
  var qrCode = '{"ewmwb": "' + uploadInfo.ewmwb + '"}'
  if (!uploadInfo.ewmwb && uploadInfo.data && uploadInfo.data.id) {
    qrCode = '{"ewmwb": "' + uploadInfo.data.id + '"}'
  }
  if (uploadInfo.qrCode) {
    qrCode = uploadInfo.qrCode
  }
  if (uploadInfo.qrcode) {
    qrCode = uploadInfo.qrcode
  }
  if (uploadInfo.data && uploadInfo.data.qrCode) {
    qrCode = uploadInfo.data.qrCode
  }
  if (uploadInfo.wlerEwmwb) {
    qrCode = uploadInfo.wlerEwmwb
  }
  if (uploadInfo?.data?.wxfwbqewm) {
    qrCode = uploadInfo.data.wxfwbqewm
  }

  console.log(qrCode)
  QRCode.toCanvas(qrCanvas, qrCode, {
    width: canvas.width / 5,
    height: canvas.height / 5,
    margin: 2
  }, (error) => {
    if (error) {
      console.error('二维码绘制错误:', error);
    } else {
      ctx.drawImage(qrCanvas, canvas.width - 50 - canvas.width / 5, canvas.height - 50 - canvas.height / 5, canvas.width / 5, canvas.height / 5);
    }
  });


  // wasteName
  ctx.font = "20px '黑体'";
  ctx.fillStyle = "black";

  var mainComponents1 = waste.mainComponents.substr(0, 20)
  var mainComponents2 = waste.mainComponents.substr(20)
  var emergencyMeasure1 = waste.emergencyMeasure.substr(0, 20)
  var emergencyMeasure2 = waste.emergencyMeasure.substr(20)
  var dangerous1 = waste.dangerous.substr(0, 27)
  var dangerous2 = waste.dangerous.substr(27)

  var bk = mmToPx(11)
  var h1 = bk + mmToPx(18)
  var h2 = h1 + mmToPx(15.3)
  var h3 = h2 + mmToPx(13.3)
  var h4 = h3 + mmToPx(12.3)
  var h5 = h4 + mmToPx(17.8)
  var h6 = h5 + mmToPx(28)
  var h7 = h6 + mmToPx(18)
  var h8 = h7 + mmToPx(12.5)
  var h9 = h8 + mmToPx(15)
  var h10 = h9 + mmToPx(14)
  var h11 = h10 + mmToPx(12.8)
  var w1 = mmToPx(9) + mmToPx(28.3)
  var w2 = mmToPx(47)
  var w3 = mmToPx(28)

  var numberNs = uploadInfo.szsbm
  if (uploadInfo.data && uploadInfo.data.packageCode) {
    numberNs = uploadInfo.data.packageCode
  }
  if (uploadInfo.data && uploadInfo.data.wlprNumberCode ) {
    numberNs = uploadInfo.data.wlprNumberCode
  }
  if (uploadInfo.info && uploadInfo.info.szsbm) {
    numberNs = uploadInfo.info.szsbm
  }
  if (uploadInfo.wlerNumberCode) {
    numberNs = uploadInfo.wlerNumberCode
  }
  if (uploadInfo.identifyCode) {
    numberNs = uploadInfo.identifyCode
  }
  if (uploadInfo?.data?.szsbm) {
    numberNs = uploadInfo.data.szsbm
  }
  
  // console.log(waste)

  ctx.fillText(data.wasteName, w1, h1 + 15);
  if (flag === '浙江') {
    ctx.fillText(waste.bigNo, w1, h2 + 11);
  } else {
    ctx.fillText(waste.type + '/' + waste.bigNo, w1, h2 + 11);
  }
  ctx.fillText(waste.littleNo, w1, h3 + 10.5);
  ctx.fillText(waste.pattern, w1 + w2 + w3, h3 + 10.5);
  ctx.fillText(mainComponents1, w1, h4 + 9);
  ctx.fillText(mainComponents2, bk, h4 + 9 + mmToPx(17.8) / 2);
  ctx.fillText(emergencyMeasure1, w1, h5 + 14);
  ctx.fillText(emergencyMeasure2, bk, h5 + 14 + mmToPx(27) / 2);
  ctx.fillText(dangerous1, w1, h6 + 8);
  ctx.fillText(dangerous2, bk, h6 + 8 + mmToPx(17.8) / 2);
  ctx.fillText(numberNs, mmToPx(46), h7 + 17.5);
  ctx.fillText(enterprise, mmToPx(56), h8 + 19.5);
  ctx.fillText(user, mmToPx(62), h9 + 15);
  ctx.fillText(data.createTime.substr(0, 16), w1, h10 + 12);
  ctx.fillText(data.weight + '吨', w1 + w2 + w3, h10 + 12);
  if (data.remark) {
    ctx.fillText(data.remark, w1 - 40, h11);
  }

  // waste.dangerFeature = '腐蚀,毒性,易燃,反应'
  var arr = []
  if (waste.dangerFeature) {
    arr = waste.dangerFeature.split(',')
    if (flag === '湖北') {
      var dangerous = waste.dangerous
      waste.dangerous = waste.dangerFeature
      waste.dangerFeature = dangerous
    }
  }

  // 设置线条样式
  ctx.lineWidth = 3; // 设置线条宽度
  ctx.strokeStyle = '#000'; // 设置线条颜色为绿色

  var x1 = mmToPx(135) + mmToPx(5.2)
  var x2 = mmToPx(135) + mmToPx(5.2) + mmToPx(6) + mmToPx(27.5)
  var y1 = mmToPx(26.8) + mmToPx(38)
  var y2 = mmToPx(26.8) + mmToPx(37.5) + mmToPx(6) + mmToPx(32)
  // console.log(waste.dangerFeature)
  // console.log(arr)
  for (var idx in arr) {
    switch (arr[idx]) {
      case 'T':
      case '毒性':
        ctx.beginPath();
        ctx.moveTo(x1, y1); // 起点
        ctx.lineTo(x1 + 5, y1 + 5); // 画到第二个点
        ctx.lineTo(x1 + 15, y1 - 5); // 画到第三个点，形成勾形
        ctx.stroke(); // 渲染路径
        break;
      case 'C':
      case '腐蚀':
      case '腐蚀性':
        ctx.beginPath();
        ctx.moveTo(x2, y1); // 起点
        ctx.lineTo(x2 + 5, y1 + 5); // 画到第二个点
        ctx.lineTo(x2 + 15, y1 - 5); // 画到第三个点，形成勾形
        ctx.stroke(); // 渲染路径
        break;
      case 'I':
      case '易燃':
      case '易燃性':
        ctx.beginPath();
        ctx.moveTo(x1, y2); // 起点
        ctx.lineTo(x1 + 5, y2 + 5); // 画到第二个点
        ctx.lineTo(x1 + 15, y2 - 5); // 画到第三个点，形成勾形
        ctx.stroke(); // 渲染路径
        break;
      case 'R':
      case '反应':
      case '反应性':
        ctx.beginPath();
        ctx.moveTo(x2, y2); // 起点
        ctx.lineTo(x2 + 5, y2 + 5); // 画到第二个点
        ctx.lineTo(x2 + 15, y2 - 5); // 画到第三个点，形成勾形
        ctx.stroke(); // 渲染路径
        break;
    }
  }


  // 获取图像数据 URL
  const imgData = canvas.toDataURL("image/png");
  return imgData

}
