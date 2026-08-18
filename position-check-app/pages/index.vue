<template>
	<view>
		<uni-list>
			<uni-list-item :title="item.name" :note="'活动日期：' + item.createTime" clickable
				v-for="(item, index) in checkList" :key="index" @click="handleItemClick(item.id)">
				<template v-slot:header>
					<view style="padding-right: 20rpx;">
						<image style="width: 120px; height: 80px;" :src="item.image" mode="aspectFill"></image>
					</view>
				</template>
			</uni-list-item>
		</uni-list>
	</view>
</template>

<script>
	import {
		getCheckList
	} from '@/api/gps/gps'
	import config from '@/config'

	export default {
		data() {
			return {
				queryParams: {
					pageNum: 1,
					pageSize: 10
				},
				checkList: []
			}
		},
		mounted() {
			this.getCheckList()
		},
		methods: {
			getCheckList() {
				getCheckList(this.queryParams).then(res => {
					this.checkList = res.data
					this.checkList.forEach(item => {
						item.image = config.baseUrl + item.image
					})
				})
			},
			handleItemClick(id) {
				this.$tab.navigateTo("/pages/check/index?id=" + id);
			},
		},
		onLoad: function() {}
	}
</script>

<style>
	.uni-list-item__content-title {
		font-size: 35rpx !important;
		padding-top: 20rpx;
	}

	.uni-list-item__content-note {
		font-size: 25rpx !important;
		padding-bottom: 20rpx;
	}
</style>