<template>

	<view style="display: flex;background: white;height: 60px;">
		<view v-for="(item, index) in upTextArr" :key="index" class="uni-list-cell" hover-class="uni-list-cell-hover">

			<CCBTextMenu :downText="(downTextArr[index])" :fontW="changeFont(index)" :style="{'width': calcWidth()}"
				:upColor="changeColor(index)" :upText="upTextArr[index]" @click.native="menuClick(index)">
			</CCBTextMenu>

		</view>

	</view>




</template>

<script>
	import CCBTextMenu from './CCBTextMenu.vue'
	export default {
		components: {
			CCBTextMenu
		},
		props: {

			upTextArr: {
				type: Array,
				default () {
					return []
				}
			},
			downTextArr: {
				type: Array,
				default () {
					return []
				}
			},
			selColor: {
				type: String,
				default: "#4473FF"
			},

			selIndex: {
				type: [String, Number],
				default: 0
			},


		},
		data() {
			return {

			}
		},
		methods: {
			calcWidth() {
				return (100) / this.upTextArr.length + 'vw'
			},
			changeColor(flag) {

				return (this.selIndex == flag) ? this.selColor : "#000000";
			},
			changeFont(flag) {

				return (this.selIndex == flag) ? 600 : 500;
			},
			menuClick(tag) {

				this.$emit("menuClick", tag);




			},
		}
	}
</script>

<style>

</style>