// 导出所有产品规格相关组件
import SpecList from './SpecList.vue'
import SpecCard from './SpecCard.vue'
import SpecParamForm from './SpecParamForm.vue'

// 导出单个组件，便于单独引用
export { SpecList, SpecCard, SpecParamForm }

// 批量导出所有组件
export default {
  install(Vue) {
    Vue.component('SpecList', SpecList)
    Vue.component('SpecCard', SpecCard)
    Vue.component('SpecParamForm', SpecParamForm)
  }
} 