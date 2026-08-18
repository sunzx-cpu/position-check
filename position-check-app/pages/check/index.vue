<template>
	<view>
		<view style="padding-right: 30rpx;">
			<view class="margin-left margin-bottom margin-top">
				<image style="width: 100%;" :src="checkInfo.image" mode="heightFix"></image>
			</view>
			<view class="slot-text margin-left">
				<view style="padding-top: 20rpx;font-size: 22px;">{{checkInfo.name}}</view>
				<view style="padding-top: 20rpx;font-size: 15px;color: #666;">活动日期：{{checkInfo.createTime}}</view>
				<view style="padding-top: 20rpx;font-size: 15px;color: #666;">签到类型：位置签到</view>
				<view style="padding-top: 20rpx;font-size: 15px;color: red;" v-if="checkUserInfo.status === '1'">
					签到位置：{{checkUserInfo.location}}</view>
			</view>
		</view>

		<view class="margin-top" style="padding-left: 20rpx;padding-right: 20rpx;">
			<button type="default" disabled v-if="checkUserInfo.status === '1'">您已经签到过了</button>
			<button type="primary" @click="compareFace" v-else>点击进行人脸位置签到</button>
		</view>
	</view>
</template>

<script>
	import {
		getCheckInfo,
		isCheck,
		check,
		saveGps
	} from '@/api/gps/gps'
	import config from '@/config'

	// 腾讯地图配置
	const key = 'R5QBZ-VWQ3O-5HMWV-SMTJM-STAY6-LABQF'

	export default {
		data() {
			return {
				id: '',
				checkInfo: {},
				longitude: '',
				latitude: '',
				checkUserInfo: {},
				location: ''
			}
		},
		onLoad(e) {
			this.id = e.id
			this.getCurrentLocation()
			let that = this
			uni.$on('compareResult', function(data) {
				console.log(data)
				if (data) {
					that.check()
				}
				console.log('监听到事件来自 compareResult ，携带参数为：' + data);
			})
		},
		onUnload(){
		    uni.$off('compareResult')
		},
		mounted() {
			this.getCheckInfo()
		},
		methods: {
			getCheckInfo() {
				getCheckInfo(this.id).then(res => {
					this.checkInfo = res.data
					this.checkInfo.image = config.baseUrl + this.checkInfo.image
					this.isCheck()
				})
			},
			//获取当前定位
			getCurrentLocation() {
				uni.getLocation({
					type: 'wgs84',
					success: (res => {
						this.latitude = res.latitude
						this.longitude = res.longitude
					})
				});
			},
			compareFace() {
				// 人脸识别
				this.$tab.navigateTo("/pages/check/compareFace/index");
			},
			check() {
				// 保存实时位置
				this.saveGps()
				let that = this
				// 计算距离
				let from = that.latitude + ',' + that.longitude
				let to = that.checkInfo.latitude + ',' + that.checkInfo.longitude
				wx.request({
					url: `https://apis.map.qq.com/ws/distance/v1/matrix/?mode=walking&from=${from}&to=${to}&key=${key}`,
					success(response) {
						let distance = response.data.result.rows[0].elements[0].distance
						console.log(distance)
						if (distance > that.checkInfo.distance) {
							that.$modal.alert(`你和签到位置距离${distance}米，${that.checkInfo.distance}米以内才可以签到`);
							return
						}
						// 执行签到逻辑
						let param = {
							checkId: that.checkInfo.id,
							status: '1',
							location: that.location
						}
						check(param).then(res => {
							that.$modal.msg("签到成功")
							that.getCheckInfo()
						})
					}
				})
			},
			isCheck() {
				isCheck(this.checkInfo.id).then(res => {
					console.log(res)
					this.checkUserInfo = res.data
				})
			},
			saveGps() {
				let that = this
				let location = that.latitude + ',' + that.longitude
				wx.request({
					url: `https://apis.map.qq.com/ws/geocoder/v1/?location=${location}&key=${key}`,
					success(response) {
						// console.log(response)
						this.location = response.data.result.address
						let param = {
							location: response.data.result.address,
							latitude: that.latitude,
							longitude: that.longitude
						}
						saveGps(param).then(res => {})
					}
				})
			}
		}
	}
</script>

<style>
	page {
		background-color: #FFF;
	}

	.slot-text {
		display: flex;
		flex-direction: column;
	}
</style>