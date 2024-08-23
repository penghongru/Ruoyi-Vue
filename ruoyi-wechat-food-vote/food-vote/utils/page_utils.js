export function jump2PlayerPage(player) {
	uni.setStorageSync('currentPlayer', player);
	uni.navigateTo({
		url: "/pages/vote/vote",
	});
}

export function getPlayerPageParams() {
	return uni.getStorageSync('currentPlayer')
}

export function jump2NoteResultPage(player) {
	uni.setStorageSync('currentPlayer', player);
	uni.navigateTo({
		url: "/pages/vote_success/vote_success",
	});
}

export function jump2PayPage(player) {
	uni.setStorageSync('currentPlayer', player);
	uni.navigateTo({
		url: "/pages/pay/index",
	});
}
