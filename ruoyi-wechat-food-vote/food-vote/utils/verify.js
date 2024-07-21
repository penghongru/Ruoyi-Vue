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