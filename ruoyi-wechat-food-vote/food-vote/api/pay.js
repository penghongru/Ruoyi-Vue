import request from '@/utils/request'

// 支付
export function prePay(data) {
	return request({
		url: '/wx/pay/prepay',
		method: 'post',
		data: data
	})
}