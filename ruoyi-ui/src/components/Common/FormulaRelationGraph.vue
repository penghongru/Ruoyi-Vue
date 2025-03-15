<template>
  <div class="formula-relation-container">
    <div ref="graphContainer" class="graph-container"></div>
    <div v-if="loading" class="loading-overlay">
      <i class="el-icon-loading"></i>
      <span>正在加载依赖关系图...</span>
    </div>
    <div class="graph-empty" v-if="!loading && !hasData">
      <i class="el-icon-warning-outline"></i>
      <span>暂无依赖关系数据</span>
    </div>
    <div class="graph-toolbar" v-if="hasData">
      <el-tooltip content="放大" placement="top">
        <el-button size="mini" icon="el-icon-zoom-in" circle @click="zoomIn"></el-button>
      </el-tooltip>
      <el-tooltip content="缩小" placement="top">
        <el-button size="mini" icon="el-icon-zoom-out" circle @click="zoomOut"></el-button>
      </el-tooltip>
      <el-tooltip content="重置视图" placement="top">
        <el-button size="mini" icon="el-icon-refresh" circle @click="resetView"></el-button>
      </el-tooltip>
    </div>
    <div class="graph-legend" v-if="hasData">
      <div class="legend-item">
        <span class="legend-marker input-marker"></span>
        <span class="legend-text">输入参数</span>
      </div>
      <div class="legend-item">
        <span class="legend-marker formula-marker"></span>
        <span class="legend-text">公式字段</span>
      </div>
      <div class="legend-item">
        <span class="legend-marker active-marker"></span>
        <span class="legend-text">当前活动</span>
      </div>
    </div>
  </div>
</template>

<script>
// 修改：使用完整导入echarts而不是按需导入
import * as echarts from 'echarts'

export default {
  name: 'FormulaRelationGraph',
  props: {
    // 依赖关系图数据
    dependencyGraph: {
      type: Object,
      default: () => ({})
    },
    // 变量数据
    variables: {
      type: Object,
      default: () => ({})
    },
    // 当前活动的字段
    activeField: {
      type: String,
      default: ''
    },
    // 显示模式：'all' - 显示所有关系, 'related' - 仅显示与活动字段相关的关系
    displayMode: {
      type: String,
      default: 'all',
      validator: value => ['all', 'related'].includes(value)
    }
  },
  data() {
    return {
      chart: null,
      loading: true,
      zoom: 1,
      hasData: false
    };
  },
  watch: {
    dependencyGraph: {
      handler() {
        this.renderGraph();
      },
      deep: true
    },
    activeField() {
      this.highlightActiveField();
    },
    displayMode() {
      this.renderGraph();
    }
  },
  mounted() {
    this.initChart();
    window.addEventListener('resize', this.resizeChart);
  },
  beforeDestroy() {
    window.removeEventListener('resize', this.resizeChart);
    if (this.chart) {
      this.chart.dispose();
      this.chart = null;
    }
  },
  methods: {
    // 初始化图表
    initChart() {
      this.chart = echarts.init(this.$refs.graphContainer);
      this.chart.on('click', this.handleNodeClick);
      this.renderGraph();
    },
    
    // 渲染依赖关系图
    renderGraph() {
      this.loading = true;
      
      setTimeout(() => {
        try {
          // 检查是否有数据
          if (Object.keys(this.dependencyGraph).length === 0) {
            this.hasData = false;
            this.loading = false;
            return;
          }
          
          this.hasData = true;
          
          // 准备图表数据
          const { nodes, links } = this.prepareGraphData();
          
          // 设置图表选项
          const option = {
            tooltip: {
              trigger: 'item',
              formatter: params => {
                if (params.dataType === 'node') {
                  const node = params.data;
                  let content = `<div style="font-weight:bold;">${node.name}</div>`;
                  if (node.isFormula) {
                    content += `<div>表达式：${node.expression || '无'}</div>`;
                  } else {
                    content += `<div>类型：输入参数</div>`;
                    if (this.variables[node.name] !== undefined) {
                      content += `<div>当前值：${this.variables[node.name]}</div>`;
                    }
                  }
                  return content;
                }
                return '';
              }
            },
            animationDurationUpdate: 300,
            animationEasingUpdate: 'quinticInOut',
            series: [{
              type: 'graph',
              layout: 'force',
              force: {
                repulsion: 300,
                edgeLength: 80
              },
              roam: true,
              label: {
                show: true,
                position: 'right',
                formatter: '{b}'
              },
              edgeLabel: {
                show: false
              },
              edgeSymbol: ['none', 'arrow'],
              data: nodes,
              links: links,
              lineStyle: {
                opacity: 0.7,
                width: 1.5,
                curveness: 0.1
              }
            }]
          };
          
          // 应用图表选项
          this.chart.setOption(option);
          
          // 高亮当前活动字段
          this.highlightActiveField();
          
        } catch (error) {
          console.error('渲染依赖关系图失败:', error);
        } finally {
          this.loading = false;
        }
      }, 100);
    },
    
    // 准备图表数据
    prepareGraphData() {
      const nodes = [];
      const links = [];
      const nodeMap = new Map();
      
      // 确定要显示的字段
      let fieldsToShow = [];
      
      if (this.displayMode === 'all' || !this.activeField) {
        // 显示所有字段
        fieldsToShow = Object.keys(this.dependencyGraph);
      } else {
        // 仅显示与活动字段相关的字段
        fieldsToShow = this.findRelatedFields(this.activeField);
      }
      
      // 添加公式字段节点
      fieldsToShow.forEach((field, index) => {
        const formula = this.dependencyGraph[field];
        if (!formula) return;
        
        nodes.push({
          id: field,
          name: field,
          symbolSize: 40,
          itemStyle: {
            color: '#409EFF'
          },
          isFormula: true,
          expression: formula.expression
        });
        nodeMap.set(field, true);
        
        // 添加依赖参数节点和连接
        formula.depends.forEach(param => {
          if (!nodeMap.has(param)) {
            nodes.push({
              id: param,
              name: param,
              symbolSize: 30,
              itemStyle: {
                color: '#67C23A'
              },
              isFormula: false
            });
            nodeMap.set(param, true);
          }
          
          // 添加从参数到公式的连接
          links.push({
            source: param,
            target: field,
            value: '依赖',
            lineStyle: {
              color: '#DCDFE6'
            }
          });
        });
      });
      
      return { nodes, links };
    },
    
    // 找出与指定字段相关的所有字段
    findRelatedFields(field) {
      const relatedFields = new Set([field]);
      const directDependents = this.findDirectDependents(field);
      const directDependencies = this.findDirectDependencies(field);
      
      // 添加直接依赖的字段
      directDependents.forEach(f => relatedFields.add(f));
      directDependencies.forEach(f => relatedFields.add(f));
      
      return Array.from(relatedFields);
    },
    
    // 找出直接依赖于指定字段的字段
    findDirectDependents(field) {
      const dependents = [];
      for (const [resultField, formula] of Object.entries(this.dependencyGraph)) {
        if (formula.depends.includes(field)) {
          dependents.push(resultField);
        }
      }
      return dependents;
    },
    
    // 找出指定字段直接依赖的字段
    findDirectDependencies(field) {
      const formula = this.dependencyGraph[field];
      return formula ? formula.depends : [];
    },
    
    // 高亮当前活动字段
    highlightActiveField() {
      if (!this.chart || !this.activeField) return;
      
      const option = this.chart.getOption();
      const seriesData = option.series[0].data;
      const seriesLinks = option.series[0].links;
      
      // 重置所有节点和连接的样式
      seriesData.forEach(node => {
        if (node.isFormula) {
          node.itemStyle = { color: '#409EFF' };
        } else {
          node.itemStyle = { color: '#67C23A' };
        }
      });
      
      seriesLinks.forEach(link => {
        link.lineStyle = { color: '#DCDFE6' };
      });
      
      // 高亮活动字段
      const activeNode = seriesData.find(node => node.id === this.activeField);
      if (activeNode) {
        activeNode.itemStyle = { color: '#F56C6C' };
        
        // 高亮相关连接
        seriesLinks.forEach(link => {
          if (link.source === this.activeField || link.target === this.activeField) {
            link.lineStyle = { color: '#F56C6C' };
          }
        });
      }
      
      this.chart.setOption(option);
    },
    
    // 处理节点点击事件
    handleNodeClick(params) {
      if (params.dataType === 'node') {
        this.$emit('node-click', params.data.id);
      }
    },
    
    // 缩放控制
    zoomIn() {
      this.zoom *= 1.2;
      this.applyZoom();
    },
    
    zoomOut() {
      this.zoom /= 1.2;
      this.applyZoom();
    },
    
    resetView() {
      this.zoom = 1;
      this.chart.dispatchAction({
        type: 'restore'
      });
    },
    
    applyZoom() {
      this.chart.setOption({
        series: [{
          zoom: this.zoom
        }]
      });
    },
    
    // 响应窗口大小变化
    resizeChart() {
      if (this.chart) {
        this.chart.resize();
      }
    }
  }
};
</script>

<style scoped>
.formula-relation-container {
  position: relative;
  width: 100%;
  height: 100%;
  min-height: 300px;
  border: 1px solid #EBEEF5;
  border-radius: 4px;
  overflow: hidden;
}

.graph-container {
  width: 100%;
  height: 100%;
}

.loading-overlay {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  background-color: rgba(255, 255, 255, 0.7);
  z-index: 10;
}

.loading-overlay i {
  font-size: 32px;
  margin-bottom: 10px;
  color: #409EFF;
}

.graph-empty {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  color: #909399;
}

.graph-empty i {
  font-size: 48px;
  margin-bottom: 10px;
}

.graph-toolbar {
  position: absolute;
  top: 10px;
  right: 10px;
  z-index: 5;
  display: flex;
  gap: 5px;
}

.graph-legend {
  position: absolute;
  bottom: 10px;
  left: 10px;
  z-index: 5;
  display: flex;
  background-color: rgba(255, 255, 255, 0.8);
  padding: 5px 10px;
  border-radius: 4px;
  border: 1px solid #EBEEF5;
}

.legend-item {
  display: flex;
  align-items: center;
  margin-right: 15px;
}

.legend-marker {
  width: 12px;
  height: 12px;
  border-radius: 50%;
  margin-right: 5px;
}

.input-marker {
  background-color: #67C23A;
}

.formula-marker {
  background-color: #409EFF;
}

.active-marker {
  background-color: #F56C6C;
}

.legend-text {
  font-size: 12px;
  color: #606266;
}
</style> 