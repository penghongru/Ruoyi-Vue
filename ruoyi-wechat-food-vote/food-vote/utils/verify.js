import env from './../utils/env.js';


// 判断不为空
export function nonNull(data) {

	return data !== null && data !== undefined && data !== ''
}

// 判断为空
export function isNull(data) {

	return data === null || data === undefined || data === ''
}


export function interceptString(string) {
	if (string !== null && string !== undefined && string !== '') {
		let splitArray = string.split(",")
		let targetArray = [];
		for (let i = 0; i < splitArray.length; i++) {

			targetArray[i] = env.baseUrl + splitArray[i];

		}
		return targetArray
	}
}

//获取第一个逗号前的数据
export function getFirstPartBeforeComma(str) {
	if(isNull(str)){
		return str;
	}
	// 使用 indexOf 找到第一个逗号的位置

	const commaIndex = str.indexOf(',');


	// 如果找到了逗号，则截取逗号前的字符串；否则返回原字符串

	return commaIndex !== -1 ? str.substring(0, commaIndex) : str;

}