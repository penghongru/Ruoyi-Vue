# cc-BotMenu

#### 使用方法 
```使用方法
<!-- upTextArr：上面标题数组 downTextArr：下面标题数组  selIndex：选择序列 selColor：选中颜色 @menuClick：按钮点击事件 -->
<cc-BotMenu :upTextArr="uptextArr" :downTextArr="downTextArr" :selIndex="selIndex" selColor="orange"
@menuClick="menuClick"></cc-BotMenu>					
```

#### HTML代码实现部分
```html
<template>
	<view class="content">
		<!-- 自定义等分底部菜单按钮 -->
		<view class="bottomV">
			<!-- upTextArr：上面标题数组 downTextArr：下面标题数组  selIndex：选择序列 selColor：选中颜色 @menuClick：按钮点击事件 -->
			<cc-BotMenu :upTextArr="uptextArr" :downTextArr="downTextArr" :selIndex="selIndex" selColor="orange"
				@menuClick="menuClick"></cc-BotMenu>

		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				title: 'Hello',
				uptextArr: ['1', "2", "3", "4", '5'],
				downTextArr: ['国家标准', "行业标准", "省级标准", "团体标准", '企业标准'],
				selIndex: "0",
			}
		},
		onLoad() {

		},
		methods: {
			// 按钮点击事件
			menuClick(tag) {
				// 点击序列赋值
				this.selIndex = tag;

			}
		}
	}
</script>

<style>
	page {
		background-color: lightgray;

	}

	.content {
		display: flex;
		flex-direction: column;

	}

	.bottomV {

		/* 设置视图置顶 */
		display: flex;
		flex-direction: row;
		position: fixed;
		margin-top: calc(100vh - 168px);
		height: 60px;
		z-index: 9999 !important;
		width: 100vw;
		background-color: white;
		padding-left: 0px;
		padding-bottom: 20px;
	}
</style>



```