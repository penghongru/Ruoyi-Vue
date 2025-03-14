/**
 * 修复Quill富文本编辑器DOMNodeInserted事件废弃警告
 * 该补丁通过在Quill初始化前添加修复函数，替换原生的DOM事件监听为MutationObserver
 */

export function applyQuillPatch() {
  // 检查是否已经打过补丁
  if (window.__QUILL_PATCHED__) {
    return;
  }

  // 保存原始的addEventListener方法
  const originalAddEventListener = Element.prototype.addEventListener;
  window.__ORIGINAL_ADD_EVENT_LISTENER__ = originalAddEventListener;

  // 重写addEventListener方法，拦截DOMNodeInserted事件
  Element.prototype.addEventListener = function (type, listener, options) {
    if (type === 'DOMNodeInserted') {
      // 创建MutationObserver替代DOMNodeInserted
      const target = this;
      const observer = new MutationObserver((mutations) => {
        mutations.forEach((mutation) => {
          if (mutation.type === 'childList' && mutation.addedNodes.length > 0) {
            // 处理每个添加的节点
            mutation.addedNodes.forEach(node => {
              // 创建一个可以代理的伪事件对象
              const fakeEvent = {
                bubbles: true,
                cancelable: true,
                target: node,
                relatedNode: target,
                preventDefault: function () {
                },
                stopPropagation: function () {
                }
              };

              // 调用原始的事件处理程序，传入伪事件对象
              try {
                listener.call(target, fakeEvent);
              } catch (e) {
                console.warn('Quill patch error:', e);
              }
            });
          }
        });
      });

      // 开始观察DOM变化
      observer.observe(this, {
        childList: true,
        subtree: true
      });

      // 存储observer实例，以便可能的清理
      if (!this.__mutationObservers__) {
        this.__mutationObservers__ = [];
      }
      this.__mutationObservers__.push(observer);

      // 不再调用原始方法
      return;
    }

    // 对于其他事件类型，使用原始方法
    return originalAddEventListener.call(this, type, listener, options);
  };

  // 标记已打补丁
  window.__QUILL_PATCHED__ = true;
  console.log('Quill DOMNodeInserted patch applied');
}

// 清理补丁（如果需要）
export function cleanupQuillPatch() {
  if (window.__QUILL_PATCHED__) {
    // 恢复原始的addEventListener方法
    Element.prototype.addEventListener = window.__ORIGINAL_ADD_EVENT_LISTENER__;

    // 清理所有已创建的MutationObserver
    document.querySelectorAll('*').forEach(el => {
      if (el.__mutationObservers__) {
        el.__mutationObservers__.forEach(observer => observer.disconnect());
        delete el.__mutationObservers__;
      }
    });

    delete window.__QUILL_PATCHED__;
    console.log('Quill patch cleaned up');
  }
}
