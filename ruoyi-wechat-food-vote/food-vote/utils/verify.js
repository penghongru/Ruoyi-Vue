// 判断不为空
export function nonNull(data) {

	return data !== null && data !== undefined && data !== ''
}

// 判断为空
export function isNull(data) {

	return data === null || data === undefined || data === ''
}