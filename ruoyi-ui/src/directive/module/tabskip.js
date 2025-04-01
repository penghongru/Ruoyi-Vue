/**
 * 禁止元素及其所有子元素被Tab键选中
 */
export default {
  inserted(el) {
    // 设置当前元素的tabindex为-1
    el.setAttribute('tabindex', '-1');
    
    // 递归处理所有子元素
    const processChildren = (element) => {
      // 跳过输入框元素
      if (element.tagName === 'INPUT' || 
          element.tagName === 'TEXTAREA' || 
          element.tagName === 'SELECT' ||
          element.className.includes('el-input') ||
          element.className.includes('el-select')) {
        return;
      }
      
      // 为非输入框元素设置tabindex=-1
      element.setAttribute('tabindex', '-1');
      
      // 处理所有子元素
      const children = element.children;
      if (children && children.length > 0) {
        for (let i = 0; i < children.length; i++) {
          processChildren(children[i]);
        }
      }
    };
    
    // 处理所有子元素
    const children = el.children;
    if (children && children.length > 0) {
      for (let i = 0; i < children.length; i++) {
        processChildren(children[i]);
      }
    }
  }
} 