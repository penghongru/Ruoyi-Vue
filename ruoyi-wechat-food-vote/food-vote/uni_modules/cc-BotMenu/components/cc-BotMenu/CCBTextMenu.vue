<template>

	<view class="myupView">
     
		<view :style="{'color': upColor, 'fontWeight':fontW}" class="uptext"> {{ upText}}
		</view>
		
		
		<view :style="{'color': upColor, 'fontWeight':fontW}" class="list-textDetail">{{ downText}}
		</view>

	</view>

</template>

<script>
	export default {
		props: {
			
			upText: {
				type: String,
				default: ""
			},
			upColor: {
				type: String,
				default: "#000000"
			},
			fontW:{
				
				type: Number,
				default: 500
			},
			downText: {
				type: String,
				default: ""
			}
			

		},
		data() {
			return {

			}
		},
		methods: {

		}
	}
</script>

<style>
	.myupView {
		display: flex;
		flex-direction: column;
		width: calc((100vw - 16px)/4);
		height: 40px;
		
	}
	
	.uptext {
		
		line-height: 24px;		
		font-size: 13px;
		font-family: PingFangSC-Regular, PingFang SC;
		font-weight: 500;
		height: 24px;
		text-align: center;
		margin-top: 4px;
		color: #000000;
		

	}

	.list-textDetail {
		line-height: 24px;
		width: auto;
		height: 24px;
		text-align: center;
		font-size: 12px;
		font-family: PingFangSC-Regular, PingFang SC;
		font-weight: 400;
		color: #000000;
		
	}
</style>
