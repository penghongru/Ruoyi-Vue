// 指定时间转换为时间戳
export function toTimeStamp(dateString) {
	// dateString例如:'2022-03-05'
	// 例如返回:1646611200000
	return new Date(dateString) - 0
}

// 计算两个日期距离的天数
export function getDistanceDays(date1, date2) {
	// date1例如:'2022-03-05',date2例如:'2022-03-06'
	const date1_timeStamp = toTimeStamp(date1)
	const date2_timeStamp = toTimeStamp(date2)
	let max = '',
		min = ''
	if (date1_timeStamp > date2_timeStamp) {
		max = date1_timeStamp
		min = date2_timeStamp
	} else {
		max = date2_timeStamp
		min = date1_timeStamp
	}
	// 例如返回:'1'
	return (max - min) / (24 * 60 * 60 * 1000)
}

//计算身份证号年龄
export function analyzeIDCard(IDCard) {
	var age = 0,
		yearBirth, monthBirth, dayBirth;
	//获取用户身份证号码
	var userCard = IDCard;
	//如果身份证号码为undefind则返回空
	if (!userCard) {
		return age;
	}
	var reg = /(^\d{15}$)|(^\d{17}([0-9]|X)$)/; //验证身份证号码的正则
	if (reg.test(userCard)) {
		if (userCard.length == 15) {
			var org_birthday = userCard.substring(6, 12);
			//获取出生年月日
			yearBirth = "19" + org_birthday.substring(0, 2);
			monthBirth = org_birthday.substring(2, 4);
			dayBirth = org_birthday.substring(4, 6);
		} else if (userCard.length == 18) {
			//获取出生年月日
			yearBirth = userCard.substring(6, 10);
			monthBirth = userCard.substring(10, 12);
			dayBirth = userCard.substring(12, 14);

		}
		//获取当前年月日并计算年龄
		var myDate = new Date();
		var monthNow = myDate.getMonth() + 1;
		var dayNow = myDate.getDate();
		var age = myDate.getFullYear() - yearBirth;
		if (monthNow < monthBirth || (monthNow == monthBirth && dayNow < dayBirth)) {
			age--;
		}
		//返回年龄
		return age;
	} else {
		return ''
	}

}

//根据身份证判断性别
export function getSex(idCard) {
	let sexStr = '';
	if (parseInt(idCard.slice(-2, -1)) % 2 === 1) {
		sexStr = 'man';
	} else {
		sexStr = 'woman';
	}
	return sexStr;
}

export function getLocalTime() {
	var now = new Date();
	var year = now.getFullYear();
	var month = now.getMonth() + 1;
	var date = now.getDate();
	var hour = (now.getHours() < 10) ? ("0" + now.getHours()) : now.getHours();
	var minute = (now.getMinutes() < 10) ? ("0" + now.getMinutes()) : now.getMinutes();
	var second = (now.getSeconds() < 10) ? ("0" + now.getSeconds()) : now.getSeconds();
	return year + "/" + month + "/" + date + " " + hour + ":" + minute + ":" + second;
}

//获取当前时间
export function getNowDate() {
	const myDate = new Date();

	myDate.getYear(); //获取当前年份(2位)
	myDate.getFullYear(); //获取完整的年份(4位,1970-????)
	myDate.getMonth(); //获取当前月份(0-11,0代表1月)
	myDate.getDate(); //获取当前日(1-31)
	myDate.getDay(); //获取当前星期X(0-6,0代表星期天)
	myDate.getTime(); //获取当前时间(从1970.1.1开始的毫秒数)
	myDate.getHours(); //获取当前小时数(0-23)
	myDate.getMinutes(); //获取当前分钟数(0-59)
	myDate.getSeconds(); //获取当前秒数(0-59)
	myDate.getMilliseconds(); //获取当前毫秒数(0-999)
	myDate.toLocaleDateString(); //获取当前日期
	var mytime = myDate.toLocaleTimeString(); //获取当前时间
	myDate.toLocaleString(); //获取日期与时间

	const formattedTime = year + month + day + hours + minutes + seconds;

	return formattedTime

}

//随机整数
export function randomNum(m, n) {
	var num = Math.floor(Math.random() * (m - n) + n);
	return num;
}


//计算日期和当前日期相差天数、小时数、分钟数
export function calculateDifference(dateStr) {
	var targetDate = new Date(dateStr);
	var startDate = new Date();
	console.log('startDate',startDate);
	console.log('targetDate',targetDate);
	// 计算两个日期之间的毫秒差
	const diff = Math.floor((targetDate - startDate) / 1000);
	console.log('diff', diff)
	// 计算天数
	const days = Math.floor(diff / 86400);
	// 计算剩余小时数（除去天数后的毫秒数转换为小时）
	const hours = Math.floor(diff % 86400 / 3600);
	// 计算剩余分钟数（除去天数和小时数后的毫秒数转换为分钟）
	const minutes = Math.floor(diff % 3600 / 60);
	const seconds = Math.floor(diff % 60);

	return {
		days: days,
		hours: hours,
		minutes: minutes,
		seconds: seconds
	};
}

//日期后面添加时间格式
export function addTimeToDateString(dateStr) {
	const dateObj = new Date(dateStr);
	const formattedDateStr = dateObj.toISOString().slice(0, 19);
	return formattedDateStr;
}