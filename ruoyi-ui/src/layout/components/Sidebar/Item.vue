<template>
  <span slot='title'>{{ title }}</span>
</template>
<script>
export default {
  name: 'MenuItem',
  functional: true,
  props: {
    icon: {
      type: String,
      default: ''
    },
    title: {
      type: String,
      default: ''
    },
    processingTotal: {
      type: Number,
      default: 0
    }
  },
  render(h, context) {
    const { icon, title, processingTotal } = context.props
    const vnodes = []

    if (icon) {
      vnodes.push(<svg-icon icon-class={icon}/>)
    }

    if (title) {
      if (title === '') {
        // vnodes.push(<span slot='title'><el-badge :value='{processingTotal}' class='item'>{title}</el-badge></span>)
      } else {
        vnodes.push(<span slot='title'>{title}</span>)
      }
    }
    return vnodes
  }
}
</script>
