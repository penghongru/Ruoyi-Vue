import {
	getNoteInfoById
} from "../api/note";
import {
	getPlayerInformation,
	getPlayerList
} from "../api/player";
import {
	getConfig
} from "../api/system_settle";
import {
	getUserInfo
} from "../api/user";
import env from "./env";
import {
	calculateDifference
} from "./time_util";
import {
	isNull,
	nonNull
} from "./verify";


# 获取投票信息
export async function refreshNoteInfo() {
	let noteId = uni.getStorageSync('noteId')
	let res = await getNoteInfoById(noteId);
	let noteInfo = res.data;
	noteInfo.banner = analysisNoteBanner(noteInfo.banner);
	noteInfo.playerList = await getNotePlayer(noteId);;
	noteInfo.playerCount = noteInfo.playerList.length;
	noteInfo.countDown = calculateDifference(noteInfo.noteEndDate);
	uni.setStorageSync('currentNoteInfo', noteInfo);
	return noteInfo;
}

export function getCurrentNoteInfo() {
	return uni.getStorageSync('currentNoteInfo')
}

export async function refreshPlayerInfo() {
	let playerId = uni.getStorageSync('playerId');
	let playerInfo = {};
	if (nonNull(playerId)) {
		let noteInfo = getCurrentNoteInfo();
		for (var i = 0; i < noteInfo.playerList.length; i++) {
			let player = noteInfo.playerList[i];
			if (Number(playerId) === Number(player.playerId)) {
				playerInfo = player;
				break;
			}
		}
		uni.setStorageSync('currentPlayer', playerInfo)
		uni.removeStorageSync('playerId');
		return playerInfo;
	} else {
		return uni.getStorageSync('currentPlayer');
	}
}

export async function getNotePlayer() {
	let noteId = uni.getStorageSync('noteId')
	let res = await getPlayerList(noteId);
	let playerList = res.rows;
	let publicSettle = await getPublicSettle();
	for (var i = 0; i < playerList.length; i++) {
		let player = playerList[i];
		player.totalNote = player.fakeNote + player.realNote + player.totalDiamond * publicSettle.diamondProp;
		let imgs = player.face.split(',');
		player.images = imgs;
		player.face = imgs[0]
		player.shareImg = env.baseUrl + player.face;
	}
	playerList = playerList.sort((a, b) => b.totalNote - a.totalNote);
	for (var i = 0; i < playerList.length; i++) {
		let player = playerList[i];
		player.rank = i + 1;
	}
	return playerList.sort((a, b) => b.totalNote - a.totalNote);
}

export async function getPublicSettle() {
	let res = await getConfig(102);
	return JSON.parse(res.data.configValue);
}

export function analysisNoteBanner(bannerStr) {
	if (nonNull(bannerStr)) {
		let splitArray = bannerStr.split(",")
		let targetArray = [];
		for (let i = 0; i < splitArray.length; i++) {
			targetArray[i] = env.baseUrl + splitArray[i];
		}
		return targetArray
	}
}

// 获取用户信息
export async function refreshUserInfo() {
	let res = await getUserInfo();
	return res.data;
}

export function getQueryString(name) {
	var reg = new RegExp(name + "=[^&#]+", "i");
	var r = window.location.href.match(reg);
	if (r != null) return decodeURI(r[0].split('=')[1]);
	return null;
}