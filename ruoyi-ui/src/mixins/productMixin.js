/**
 * 产品管理通用混入
 * 提供产品管理相关的通用方法
 */
export default {
  methods: {
    /**
     * 安全解析JSON字符串
     * @param {string} jsonString - 要解析的JSON字符串
     * @param {object} defaultValue - 解析失败时返回的默认值
     * @returns {object} 解析结果或默认值
     */
    parseJsonSafely(jsonString, defaultValue = {}) {
      if (!jsonString) {
        return defaultValue;
      }
      
      try {
        const result = JSON.parse(jsonString);
        return result || defaultValue;
      } catch (e) {
        this.$message.warning('数据解析失败，将使用默认值');
        return defaultValue;
      }
    },

    /**
     * 检查参数名称是否有重复
     * @param {array} params - 参数数组
     * @param {string} name - 要检查的名称
     * @param {string} excludeName - 要排除的名称(编辑场景)
     * @returns {boolean} 是否存在重复
     */
    checkDuplicateParamName(params, name, excludeName = '') {
      if (!name) {
        return false;
      }
      
      return params.some(param => 
        param.name === name && param.name !== excludeName
      );
    },

    /**
     * 安全获取对象属性
     * @param {object} obj - 源对象
     * @param {string} path - 属性路径，如 'user.address.city'
     * @param {any} defaultValue - 默认值
     * @returns {any} 属性值或默认值
     */
    getProperty(obj, path, defaultValue = undefined) {
      if (!obj || !path) {
        return defaultValue;
      }
      
      const keys = path.split('.');
      let result = obj;
      
      for (const key of keys) {
        result = result?.[key];
        if (result === undefined || result === null) {
          return defaultValue;
        }
      }
      
      return result;
    },

    /**
     * 格式化表单数据用于提交
     * @param {object} formData - 表单数据
     * @returns {object} 格式化后的数据
     */
    formatFormDataForSubmit(formData) {
      const result = { ...formData };
      
      // 将对象转为JSON字符串
      if (result.specModal && typeof result.specModal === 'object') {
        result.specModal = JSON.stringify(result.specModal);
      }
      
      if (result.operationFormula && typeof result.operationFormula === 'object') {
        result.operationFormula = JSON.stringify(result.operationFormula);
      }
      
      return result;
    },
    
    /**
     * 深拷贝对象
     * @param {object} obj - 要复制的对象
     * @returns {object} 新对象
     */
    deepClone(obj) {
      if (obj === null || typeof obj !== 'object') {
        return obj;
      }
      
      return JSON.parse(JSON.stringify(obj));
    }
  }
}; 