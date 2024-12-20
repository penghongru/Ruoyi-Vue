<template>
  <div class="app-container home">
    <el-card class="box-card">
      <div slot="header" class="clearfix">
        <svg class="icon svg-icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" width="16" height="16">
          <path d="M160 896H96V128a64 64 0 0 1 64-64h384a64 64 0 0 1 64 64v768h-64V128H160v768zM864 480h64v416h-64zM80 960a32 32 0 0 1 0-64H928a32 32 0 0 1 0 64H80z" fill="#fff"></path>
          <path d="M971.648 482.176a32 32 0 0 1-23.296 59.648L564.16 391.84a32 32 0 0 1 23.264-59.616l384.256 149.952zM704.384 586.016a32 32 0 1 1 0 64h-128.64a32 32 0 0 1 0-64h128.64zM704.384 714.016a32 32 0 1 1 0 64h-128.64a32 32 0 0 1 0-64h128.64zM320 576a32 32 0 0 1-64 0v-64a32 32 0 0 1 64 0v64zM320 352a32 32 0 0 1-64 0V288a32 32 0 0 1 64 0v64zM448 352a32 32 0 1 1-64 0V288a32 32 0 1 1 64 0v64zM448 576a32 32 0 0 1-64 0v-64a32 32 0 0 1 64 0v64zM320 928H256v-213.984h201.6V928h-64v-149.984H320z" fill="#fff"></path>
        </svg>
        <span class="ml-10">危废查询</span>
      </div>

      <div class="w100 mt-15">
        <el-button
          style="float: right;"
            type="danger"
            plain
            icon="el-icon-delete"
            size="mini"
            :disabled="multiple"
            @click="handleDelete"
            v-hasPermi="['basic:config:remove']"
        >删除</el-button>

        <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
          <el-form-item label="平台" prop="defFlag">
            <el-select v-model="queryParams.flag" placeholder="选择平台" clearable>
              <el-option
                v-for="config in configList"
                :key="config.flag"
                :label="config.flag + (config.defFlag === '1' ? '（使用中）' : '')"
                :value="config.flag"
              />
            </el-select>
          </el-form-item>
          <el-form-item label="废物类别" prop="bigNo">
            <el-input v-model="queryParams.bigNo" placeholder="输入废物类别" clearable />
          </el-form-item>
          <el-form-item label="废物代码" prop="littleNo">
            <el-input v-model="queryParams.littleNo" placeholder="输入废物代码" clearable />
          </el-form-item>
          <el-form-item label="废物名称" prop="name">
            <el-input v-model="queryParams.name" placeholder="输入废物名称" clearable />
          </el-form-item>
          <el-form-item>
            <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
            <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
          </el-form-item>
        </el-form>
      </div>
      <div>
        <el-table v-loading="loading" :data="wasteList" @selection-change="handleSelectionChange" @row-click="onRowClick" :height="cardHeight">
          <el-table-column type="selection" width="55" align="center" />
          <!-- <el-table-column label="平台" width="90" align="center" prop="flag" /> -->
          <el-table-column label="废物类别" align="center" prop="bigNo" v-if="configObj.flag !== '安徽'" />
          <el-table-column label="废物代码" align="center" prop="littleNo" />
          <el-table-column label="废物名称" align="center" prop="name" />
          <el-table-column label="危废类型" align="center" prop="type" />
          <el-table-column label="废物形态" align="center" prop="pattern" v-if="configObj.flag === '安徽'" />
          <el-table-column label="危险特性" align="center" prop="dangerFeature" v-if="configObj.flag !== '安徽'" />
          <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
            <template slot-scope="scope">
              <el-button
                  size="mini"
                  type="text"
                  @click="handleEdit(scope.row)"
              >修改</el-button>
              <el-button
                  size="mini"
                  type="text"
                  @click="handleInfo(scope.row)"
              >查看详情</el-button>
            </template>
          </el-table-column>
        </el-table>

        <el-row :gutter="20" v-if="multipleSelect">
          <el-col :span="1.5" :offset="22" style="margin-top: 20px">
            <el-button type="primary" @click="onMultipleSelectSure">确定</el-button>
          </el-col>
        </el-row>

        <pagination
            v-if="!multipleSelect"
            v-show="total>0"
            :total="total"
            :page.sync="queryParams.pageNum"
            :limit.sync="queryParams.pageSize"
            @pagination="getList"
        />

      <el-dialog title="修改危废" :visible.sync="open" width="780px" append-to-body>
        <el-form ref="form" :model="form" :rules="rules" label-width="110px">
          <el-row>
            <el-col :span="12">
              <el-form-item label="废物名称" prop="name">
                {{ form.name }}
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="废物类别" prop="bigNo">
                {{ form.bigNo }}
              </el-form-item>
            </el-col>
            <!-- <el-col :span="12">
              <el-form-item label="容器编码" prop="containerNo">
                <el-input v-model="form.containerNo" placeholder="请输入容器编码" />
              </el-form-item>
            </el-col> -->
            <el-col :span="12">
              <el-form-item label="容器类型" prop="containerType">
                <el-select v-model="form.containerType" placeholder="请选择容器编码">
                  <el-option value="0" label="槽罐">槽罐</el-option>
                  <el-option value="1" label="装袋">装袋</el-option>
                  <el-option value="2" label="装桶">装桶</el-option>
                  <el-option value="9" label="其他">其他</el-option>
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="容器材质" prop="containerMaterial">
                <el-select v-model="form.containerMaterial" placeholder="请选择容器材质">
                  <el-option value="1" label="金属">金属</el-option>
                  <el-option value="2" label="塑料">塑料</el-option>
                  <el-option value="3" label="复合材料">复合材料</el-option>
                  <el-option value="9" label="其他材质">其他材质</el-option>
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="容器容量" prop="containerSize">
                <el-select v-model="form.containerSize" placeholder="请选择容器容量">
                  <el-option value="1" label="≤25L">≤25L</el-option>
                  <el-option value="2" label="50L">50L</el-option>
                  <el-option value="3" label="200L">200L</el-option>
                  <el-option value="4" label="1000L">1000L</el-option>
                  <el-option value="9" label="其他">其他</el-option>
                </el-select>
              </el-form-item>
            </el-col>

            <el-col :span="12" v-if="configObj.flag === '浙江'">
              <el-form-item label="形态" prop="pattern">
                <el-select v-model="form.pattern" placeholder="请选择形态">
                  <el-option value="SS" label="半固态">半固态</el-option>
                  <el-option value="G" label="气态">气态</el-option>
                  <el-option value="L" label="液态">液态</el-option>
                  <el-option value="S" label="固态">固态</el-option>
                </el-select>
              </el-form-item>
            </el-col>

            <el-col :span="12">
              <el-form-item label="产废设施编码" prop="productionNo">
                <el-input v-model="form.productionNo" placeholder="请输入产废设施编码" />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="产废设施名称" prop="productionName">
                <el-input v-model="form.productionName" placeholder="请输入产废设施名称" />
              </el-form-item>
            </el-col>
            <el-col :span="24">
              <el-form-item label="有害成分" prop="emergencyMeasure">
                <el-input v-model="form.emergencyMeasure" placeholder="请输入有害成分" />
              </el-form-item>
            </el-col>
            <el-col :span="24">
              <el-form-item label="主要成分" prop="mainComponents">
                <el-input v-model="form.mainComponents" placeholder="请输入主要成分" />
              </el-form-item>
            </el-col>
            <el-col :span="24">
              <el-form-item label="是否启用" prop="available">
                <el-button-group>
                  <el-button @click="form.available = 'Y'" :type="form.available === 'Y' ? 'primary' : 'default'">
                    Y
                  </el-button>
                  <el-button @click="form.available = 'N'" :type="form.available !== 'Y' ? 'primary' : 'default'">
                    N
                  </el-button>
                </el-button-group>
              </el-form-item>
            </el-col>
          </el-row>
        </el-form>
        <div slot="footer" class="dialog-footer">
          <el-button type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </el-dialog>

      <el-dialog title="详情" :visible.sync="infoOpen" width="780px" append-to-body>

        <table class="kk-table w100">
          <tr>
            <th style="width: 110px;">废物名称</th>
            <td style="width: 260px;">{{ form.name }}</td>
            <th style="width: 110px;">废物类别</th>
            <td style="width: 260px;">{{ form.bigNo }}</td>
          </tr>
          <tr>
            <th>废物代码</th>
            <td>
              {{ form.littleNo }}
            </td>
            <th>废物形态</th>
            <td>
              {{ form.pattern }}
            </td>
          </tr>
          <tr>
            <th>危废类型</th>
            <td>
              {{ form.type }}
            </td>
            <th>危险特性</th>
            <td>
              {{ form.dangerFeature }}
            </td>
          </tr>
          <tr>
            <th>有害物质名称</th>
            <td colspan="3">
              {{ form.dangerous }}
            </td>
          </tr>
        </table>

        <div>
          <el-divider content-position="left">危废配置</el-divider>
        </div>

        <table class="kk-table w100">
          <tr>
            <th style="width: 110px;">容器编码</th>
            <td style="width: 260px;">
              {{ form.containerNo }}
            </td>
            <th style="width: 110px;">容器类型</th>
            <td style="width: 260px;">
              <span v-show="form.containerType === '0'">槽罐</span>
              <span v-show="form.containerType === '1'">装袋</span>
              <span v-show="form.containerType === '2'">装桶</span>
              <span v-show="form.containerType === '9'">其他</span>
            </td>
          </tr>

          <tr>
            <th>容器材质</th>
            <td>
              <span v-show="form.containerMaterial === '1'">金属</span>
              <span v-show="form.containerMaterial === '2'">塑料</span>
              <span v-show="form.containerMaterial === '3'">复合材料</span>
              <span v-show="form.containerMaterial === '9'">其他材质</span>
            </td>
            <th>容器容量</th>
            <td>
              <span v-show="form.containerSize === '1'">≤25L</span>
              <span v-show="form.containerSize === '2'">50L</span>
              <span v-show="form.containerSize === '3'">200L</span>
              <span v-show="form.containerSize === '4'">1000L</span>
              <span v-show="form.containerSize === '9'">其他</span>
            </td>
          </tr>
          <tr>
            <th>产废设施编码</th>
            <td>
              {{ form.productionNo }}
            </td>
            <th>产废设施名称</th>
            <td>
              {{ form.productionName }}
            </td>
          </tr>
          <tr>
            <th>有害成分</th>
            <td colspan="3">
              {{ form.emergencyMeasure }}
            </td>
          </tr>
          <tr>
            <th>主要成分</th>
            <td colspan="3">
              {{ form.mainComponents }}
            </td>
          </tr>
          <tr>
            <th>是否启用</th>
            <td colspan="3">
              {{ form.available === 'Y' ? 'Y' : 'N' }}
            </td>
          </tr>
        </table>

      </el-dialog>

    </div>
  </el-card>
</div>
</template>

<script>
  import { listWaste, getWaste, delWaste, addWaste, updateWaste } from "@/api/business/waste";
  import { listConfig } from "@/api/basic/config";
  import { imagePrint, cut } from '@/api/business/print'
  import { currentConfig } from "@/api/basic/config"

  export default {
    name: "Waste",
    props: {
      // 数量限制
      singleSelect: {
        type: Boolean,
        default: false,
      },
      multipleSelect: {
        type: Boolean,
        default: false,
      },
    },
    data() {
      return {
        cardHeight: window.innerHeight - 345,
        selection: [],
        // 遮罩层
        loading: true,
        // 选中数组
        ids: [],
        // 非单个禁用
        single: true,
        // 非多个禁用
        multiple: true,
        // 显示搜索条件
        showSearch: true,
        // 总条数
        total: 0,
        configList: [],
        // 危废表格数据
        wasteList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        infoOpen: false,
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
          platformId: null,
          name: null,
          bigNo: null,
          littleNo: null,
          dangerous: null,
          dangerFeature: null,
          planId: null,
          ledgerId: null,
          pattern: null,
          type: null,
          unit: null,
          mainComponents: null,
          dangerSituation: null,
          emergencyMeasure: null,
          containerType: null,
          containerMaterial: null,
          containerSize: null,
          flag: null,
          platformInfo: null,
        },
        // 表单参数
        form: {},
        configObj: {},
        // 表单校验
        rules: {
        }
      };
    },
    created() {
      this.getConfig()
      this.getConfigList();
      this.getList();
    },
    methods: {
      getConfig() {
        this.loading = true;
        currentConfig().then(response => {
          response.data.content = JSON.parse(response.data.content)
          this.configObj = response.data;
        });
      },

      getConfigList() {
        this.loading = true;
        listConfig(this.queryParams).then(response => {
          this.configList = response.rows;
        });
      },

      /** 查询危废列表 */
      getList() {
        this.loading = true;
        listWaste(this.queryParams).then(response => {
          this.wasteList = response.rows;
          this.total = response.total;
          this.loading = false;
        });
      },
      // 取消按钮
      cancel() {
        this.open = false;
        this.reset();
      },
      // 表单重置
      reset() {
        this.form = {
                        id: null,
                        platformId: null,
                        name: null,
                        bigNo: null,
                        littleNo: null,
                        dangerous: null,
                        dangerFeature: null,
                        planId: null,
                        ledgerId: null,
                        pattern: null,
                        type: null,
                        unit: null,
                        mainComponents: null,
                        dangerSituation: null,
                        emergencyMeasure: null,
                        containerType: null,
                        containerMaterial: null,
                        containerSize: null,
                        flag: null,
                        platformInfo: null,
                        createBy: null,
                        createTime: null,
                        updateBy: null,
                        updateTime: null
        };
        this.resetForm("form");
      },
      /** 搜索按钮操作 */
      handleQuery() {
        this.queryParams.pageNum = 1;
        this.getList();
      },
      /** 重置按钮操作 */
      resetQuery() {
        this.resetForm("queryForm");
        this.handleQuery();
      },
      // 多选框选中数据
      handleSelectionChange(selection) {
        this.selection = selection;
        this.ids = selection.map(item => item.id)
        this.single = selection.length!==1
        this.multiple = !selection.length
      },
      onRowClick(row){
        if (!this.singleSelect) {
          return;
        }
        this.$emit('onSingleSelect',row)
      },
      onMultipleSelectSure() {
        if (!this.multipleSelect) {
          return;
        }
        this.$emit('onMultipleSelect', this.selection)
      },
      handleEdit (row) {
        this.reset();
        const id = row.id || this.ids
        getWaste(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改危废";
        });
      },
      /** 详情按钮操作 */
      handleInfo(row) {
        this.reset();
        const id = row.id || this.ids
        getWaste(id).then(response => {
          this.form = response.data;
          this.infoOpen = true;
          this.title = "修改危废";
        });
      },
      /** 提交按钮 */
      submitForm() {
        if (this.form.available === 'Y') {
          var arr = {
            containerType: '容器类型',
            containerMaterial: '容器材质',
            containerSize: '容器容量',
            productionNo: '产废设施编码',
            productionName: '产废设施名称',
            emergencyMeasure: '有害成分',
            mainComponents: '主要成分'
          }
          for (var key in arr) {
            if (!this.form[key]) {
              this.$modal.msgError(arr[key] + '必填');
              return
            }
          }
        }

        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              updateWaste(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addWaste(this.form).then(response => {
                this.$modal.msgSuccess("新增成功");
                this.open = false;
                this.getList();
              });
            }
          }
        });
      },
      /** 删除按钮操作 */
      handleDelete(row) {
        const ids = row.id || this.ids;
        this.$modal.confirm('是否确认删除危废编号为"' + ids + '"的数据项？').then(function() {
          return delWaste(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
      /** 导出按钮操作 */
      handleExport() {
        this.download('business/waste/export', {
          ...this.queryParams
        }, `waste_${new Date().getTime()}.xlsx`)
      }
    }
  };
</script>
