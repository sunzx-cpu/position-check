<template>
	<view>
		<camera device-position="front" flash="off" @error="error" style="width: 100%; height: 300px;"></camera>
		<view class="margin">
			<button type="primary" @click="selectPhoto">选择照片</button>
		</view>
		<view class="margin">
			<button type="primary" @click="takePhoto">拍照</button>
		</view>
		<view v-if="faceUrl" class="margin">
			<view>我的人脸预览</view>
			<image mode="widthFix" :src="faceUrl"></image>
		</view>
		<view v-else class="margin">
			<view>请注册人脸</view>
		</view>
	</view>
</template>

<script>
	import {
		registerFace,
		getFace
	} from '@/api/gps/gps'
	import config from '@/config'
	import {
		uploadImage
	} from "@/api/system/user"

	export default {
		data() {
			return {
				faceUrl: ''
			}
		},
		onShow() {
			getFace().then(res => {
				if (res.data) {
					this.faceUrl = config.baseUrl + res.data.faceUrl
					console.log(this.faceUrl)
				}
			})
		},
		methods: {
			selectPhoto() {
				let that = this
				uni.chooseImage({
					count: 1, //默认9
					sizeType: ['original', 'compressed'], //可以指定是原图还是压缩图，默认二者都有
					sourceType: ['album'], //从相册选择
					success: function (res) {
						console.log(JSON.stringify(res.tempFilePaths));
						that.faceUrl = res.tempFilePaths[0]
						that.registerFace()
					}
				});
			},
			takePhoto() {
				// #ifdef MP
				const ctx = uni.createCameraContext();
				ctx.takePhoto({
					quality: 'high',
					success: (res) => {
						this.faceUrl = res.tempImagePath
						this.registerFace()
					}
				});
				// #endif
				
				// #ifdef APP
				let that = this
				plus.camera.getCamera().captureImage(function(e) {
					plus.io.resolveLocalFileSystemURL(e, function(entry) {
						entry.file(function(file) {
							that.faceUrl = entry.toLocalURL() //图片的本地路径
							// console.log(that.faceUrl);
							// this.imgfile = file.name //图片的文件名
							that.registerFace()
						})
					}, function(e) {
						console.log("读取拍照文件错误：" + e.message);
					});
				});
				// #endif
				
			},
			error(e) {
				console.log(e.detail);
			},
			registerFace() {
				let data = {
					name: 'file',
					filePath: this.faceUrl
				}
				uploadImage(data).then(response => {
					let param = {
						faceUrl: response.url
					}
					registerFace(param).then(res => {
						this.$modal.msg("人脸注册成功")
					})
				})
			}
		}
	}
</script>

<style>

</style>