
export function generateImages () {
  // 获取画布元素
  var canvas = document.getElementById('myCanvas');
  var ctx = canvas.getContext('2d');

  // 绘制一个简单的矩形
  ctx.fillStyle = 'white'; // 红色填充
  ctx.fillRect(10, 10, 180, 180); // 在画布上绘制一个矩形

  // 绘制文本
  ctx.fillStyle = 'black'; // 白色填充
  ctx.font = '16px Arial';
  ctx.fillText('Hello, World!', 50, 100); // 在画布上绘制文本

  // 保存为图片
  var dataURL = canvas.toDataURL('image/png'); // 转换为PNG格式的图片数据

  // 创建一个链接元素，用于下载图片
  var link = document.createElement('a');
  link.download = 'myCanvas.png'; // 设置下载的文件名
  link.href = dataURL; // 设置图片数据
  link.click(); // 触发下载
}
