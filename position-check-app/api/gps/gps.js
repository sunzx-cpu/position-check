import request from '@/utils/request'

// 查询签到信息列表
export function getCheckList() {
	return request({
		url: '/api/getCheckList',
		method: 'get'
	})
}

// 查询签到信息列表
export function getCheckInfo(id) {
	return request({
		url: '/api/getCheckInfo/' + id,
		method: 'get'
	})
}

// 是否签到
export function isCheck(id) {
	return request({
		url: '/api/isCheck/' + id,
		method: 'get'
	})
}

// 签到
export function check(data) {
	return request({
		url: '/api/check',
		method: 'post',
		data: data
	})
}

// 保存用户轨迹
export function saveGps(data) {
	return request({
		url: '/api/saveGps',
		method: 'post',
		data: data
	})
}

// 查询人脸
export function getFace() {
	return request({
		url: '/api/getFace',
		method: 'get'
	})
}

// 注册人脸
export function registerFace(data) {
	return request({
		url: '/api/registerFace',
		method: 'post',
		data: data
	})
}

// 人脸识别
export function compareFaces(data) {
	return request({
		url: '/api/compareFaces',
		method: 'get',
		data: data
	})
}

// 查询用户轨迹列表
export function getGpsList() {
	return request({
		url: '/api/getGpsList',
		method: 'get'
	})
}

// 新增点位标注
export function addMarker(data) {
	return request({
		url: '/api/addMarker',
		method: 'post',
		data: data
	})
}

// 查询点位标注列表
export function getMarkerList() {
	return request({
		url: '/api/getMarkerList',
		method: 'get'
	})
}