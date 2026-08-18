<template>
	<view>
		<camera device-position="front" flash="off" @error="error" style="width: 100%; height: 800rpx;"></camera>
		<view class="margin">
			<button type="primary" @click="selectPhoto">选择照片人脸识别</button>
		</view>
		<view class="margin">
			<button type="primary" @click="takePhoto">拍照人脸识别</button>
		</view>
	</view>
</template>

<script>
	import {
		compareFaces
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
		methods: {
			selectPhoto() {
				let that = this
				uni.chooseImage({
					count: 1, //默认9
					sizeType: ['original', 'compressed'], //可以指定是原图还是压缩图，默认二者都有
					sourceType: ['album'], //从相册选择
					success: function(res) {
						console.log(JSON.stringify(res.tempFilePaths));
						that.faceUrl = res.tempFilePaths[0]
						that.compareFaces()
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
						this.compareFaces()
					}
				});
				// #endif

				// #ifdef APP
				let that = this
				plus.camera.getCamera().captureImage(function(e) {
					plus.io.resolveLocalFileSystemURL(e, function(entry) {
						entry.file(function(file) {
							that.faceUrl = entry.toLocalURL() //图片的本地路径
							console.log(that.faceUrl);
							// this.imgfile = file.name //图片的文件名
							that.compareFaces()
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
			compareFaces() {
				let that = this
				let data = {
					name: 'file',
					filePath: that.faceUrl
				}
				uploadImage(data).then(response => {
					console.log(response)
					// 人脸比较
					compareFaces({
						faceImage: response.fileName
					}).then(res => {
						if (res.data >= 0.7) {
							that.$modal.msgSuccess("识别成功")
							setTimeout(() => {
								uni.$emit('compareResult', true)
								uni.navigateBack({ //uni.navigateTo跳转的返回，默认1为返回上一级
									delta: 1
								});
							}, 1000)
						} else {
							that.$modal.msgError("人脸不匹配,，请重试")
							setTimeout(() => {
								uni.$emit('compareResult', false)
							}, 1000)
						}
					})

				})
			}
		}
	}
</script>

<style>

</style>