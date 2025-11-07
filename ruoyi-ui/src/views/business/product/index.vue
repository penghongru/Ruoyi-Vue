<template>
  <div class="app-container">
    <el-form class="search-box" v-show="showSearch" ref="queryForm" :inline="true" :model="queryParams" label-width="68px" size="small">
      <el-form-item label="产品编号" prop="code">
        <el-input
          v-model="queryParams.code"
          clearable
          placeholder="请输入产品编号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="产品名称" prop="name">
        <el-input
          v-model="queryParams.name"
          clearable
          placeholder="请输入产品名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="产品标识" prop="flag">
        <el-select v-model="queryParams.flag" clearable placeholder="请选择产品标识">
          <el-option
            v-for="dict in dict.type.beta_product_flag"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button icon="el-icon-search" size="mini" type="primary" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:product:add']"
          icon="el-icon-plus"
          plain
          size="mini"
          type="primary"
          @click="handleAdd"
        >新增
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:product:edit']"
          :disabled="single"
          icon="el-icon-edit"
          plain
          size="mini"
          type="success"
          @click="handleUpdate"
        >修改
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:product:remove']"
          :disabled="multiple"
          icon="el-icon-delete"
          plain
          size="mini"
          type="danger"
          @click="handleDelete"
        >删除
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:product:export']"
          icon="el-icon-download"
          plain
          size="mini"
          type="warning"
          :disabled="multiple"
          @click="handleExport"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="productList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column align="center" type="selection" width="55"/>
      <el-table-column align="center" label="编号" prop="id"/>
      <el-table-column align="center" label="产品编号" prop="code"/>
      <el-table-column align="center" label="产品名称" prop="name"/>
      <el-table-column align="center" label="产品标识" prop="flag">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.beta_product_flag" :value="scope.row.flag"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="产品描述" prop="description"/>
      <el-table-column align="center" label="产品图片" prop="productImg" width="100">
        <template slot-scope="scope">
          <image-preview :height="50" :src="scope.row.productImg" :width="50"/>
        </template>
      </el-table-column>
      <!-- <el-table-column align="center" label="在线图片" prop="onlineImg" width="100">
        <template slot-scope="scope">
          <image-preview :height="50" :src="scope.row.onlineImg" :width="50"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="离线图片" prop="offlineImg" width="100">
        <template slot-scope="scope">
          <image-preview :height="50" :src="scope.row.offlineImg" :width="50"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="报警图片" prop="alarmImg" width="100">
        <template slot-scope="scope">
          <image-preview :height="50" :src="scope.row.alarmImg" :width="50"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="运行图片" prop="runningImg" width="100">
        <template slot-scope="scope">
          <image-preview :height="50" :src="scope.row.runningImg" :width="50"/>
        </template>
      </el-table-column> -->
      <el-table-column align="center" class-name="small-padding fixed-width" label="操作" width="95">
        <template slot-scope="scope">
          <div>
            <el-button
              v-hasPermi="['business:product:edit']"
              icon="el-icon-edit"
              size="mini"
              type="text"
              @click="handleUpdate(scope.row)"
            >修改产品
            </el-button>
          </div>
          <div>
            <el-button
              v-hasPermi="['business:product:add']"
              icon="el-icon-copy-document"
              size="mini"
              type="text"
              @click="handleCopy(scope.row)"
            >复制产品
            </el-button>
          </div>
          <div>
            <el-button
              v-hasPermi="['business:product:remove']"
              icon="el-icon-delete"
              size="mini"
              type="text"
              @click="handleDelete(scope.row)"
            >删除产品
            </el-button>
          </div>
        </template>
      </el-table-column>
    </el-table>

    <el-row v-if="multipleSelect" :gutter="20">
      <el-col :offset="22" :span="1.5" style="margin-top: 20px">
        <el-button type="primary" @click="onMultipleSelectSure">确定</el-button>
      </el-col>
    </el-row>

    <pagination
      v-if="!multipleSelect"
      v-show="total>0"
      :limit.sync="queryParams.pageSize"
      :page.sync="queryParams.pageNum"
      :total="total"
      @pagination="getList"
    />

    <!-- 添加或修改产品对话框 -->
    <el-dialog :title="title" :visible.sync="open" append-to-body width="90%">
      <el-form ref="form" :model="form" :rules="rules" label-width="90px">
        <el-tabs>
          <el-tab-pane label="产品信息">
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="产品编号" prop="code">
                  <el-input v-model="form.code" placeholder="请输入产品编号"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="产品名称" prop="name">
                  <el-input v-model="form.name" placeholder="请输入产品名称"/>
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="产品标识" prop="flag">
                  <el-radio-group v-model="form.flag">
                    <el-radio
                      v-for="dict in dict.type.beta_product_flag"
                      :key="dict.value"
                      :label="dict.value">
                      <span class="m-l-xxs">
                        {{ dict.label }}
                      </span>
                    </el-radio>
                  </el-radio-group>
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="产品描述" prop="description">
                  <el-input v-model="form.description" placeholder="请输入内容" type="textarea"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="产品图片" prop="productImg">
                  <image-upload v-model="form.productImg"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="在线图片" prop="onlineImg">
                  <image-upload v-model="form.onlineImg"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="离线图片" prop="offlineImg">
                  <image-upload v-model="form.offlineImg"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="报警图片" prop="alarmImg">
                  <image-upload v-model="form.alarmImg"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="运行图片" prop="runningImg">
                  <image-upload v-model="form.runningImg"/>
                </el-form-item>
              </el-col>
              <!-- <el-col :span="6">
                <el-form-item label="删除标志" prop="delFlag">
                  <el-input v-model="form.delFlag" placeholder="请输入删除标志"/>
                </el-form-item>
              </el-col> -->
            </el-row>
          </el-tab-pane>
          <el-tab-pane label="产品属性">
            <el-button type="primary" @click="addProperty" size="mini" class="pull-right m-r">添加</el-button>

            <el-table :data="form.properties" size="mini" height="70vh">
              <el-table-column align="center" label="#" width="50">
                <template slot-scope="scope">
                  {{ scope.$index + 1 }}
                </template>
              </el-table-column>
              <el-table-column align="center" label="属性编号" width="220">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.code" placeholder="请输入属性编号" size="mini">
                  </el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" label="属性名称" width="180">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.name" placeholder="请输入属性名称" size="mini">
                  </el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" label="属性单位" width="150">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.unit" placeholder="请输入属性单位" size="mini">
                  </el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" label="值下限" width="110">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.min" placeholder="请输入值下限" size="mini">
                  </el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" label="值上限" width="110">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.max" placeholder="请输入值上限" size="mini">
                  </el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" label="属性图标" width="120">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.icon" placeholder="请输入属性图标" size="mini">
                  </el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" label="属性分组" width="120">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.group" placeholder="请输入属性分组" size="mini">
                  </el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" label="是否累加值" width="100">
                <template slot-scope="scope">
                  <el-switch v-model="scope.row.isAccumulate" active-value="1" inactive-value="0">
                    <template slot="active">是</template>
                    <template slot="inactive">否</template>
                  </el-switch>
                </template>
              </el-table-column>
              <el-table-column align="center" label="是否显示" width="100">
                <template slot-scope="scope">
                  <el-switch v-model="scope.row.isShow" active-value="1" inactive-value="0">
                    <template slot="active">是</template>
                    <template slot="inactive">否</template>
                  </el-switch>
                </template>
              </el-table-column>
              <el-table-column align="center" label="是否图表" width="100">
                <template slot-scope="scope">
                  <el-switch v-model="scope.row.isChart" active-value="1" inactive-value="0">
                    <template slot="active">是</template>
                    <template slot="inactive">否</template>
                  </el-switch>
                </template>
              </el-table-column>
              <el-table-column align="center" label="是否设置值" width="100">
                <template slot-scope="scope">
                  <el-switch v-model="scope.row.isSetter" active-value="1" inactive-value="0">
                    <template slot="active">是</template>
                    <template slot="inactive">否</template>
                  </el-switch>
                </template>
              </el-table-column>
              <el-table-column align="center" label="是否组态显示" width="100">
                <template slot-scope="scope">
                  <el-switch v-model="scope.row.isGroup" active-value="1" inactive-value="0">
                    <template slot="active">是</template>
                    <template slot="inactive">否</template>
                  </el-switch>
                </template>
              </el-table-column>
              <el-table-column align="center" label="是否报警" width="100">
                <template slot-scope="scope">
                  <el-switch v-model="scope.row.isAlarm" active-value="1" inactive-value="0">
                    <template slot="active">是</template>
                    <template slot="inactive">否</template>
                  </el-switch>
                </template>
              </el-table-column>
              <el-table-column align="center" label="是否允许客户报警" width="130">
                <template slot-scope="scope">
                  <el-switch v-model="scope.row.allowCustomerAlarm" active-value="1" inactive-value="0">
                    <template slot="active">是</template>
                    <template slot="inactive">否</template>
                  </el-switch>
                </template>
              </el-table-column>
              <el-table-column align="center" label="报警标识" width="100">
                <template slot-scope="scope">
                  <el-select v-model="scope.row.errorFlag" size="mini">
                    <el-option value="">无</el-option>
                    <el-option value="1级">1级</el-option>
                    <el-option value="2级">2级</el-option>
                    <el-option value="3级">3级</el-option>
                  </el-select>
                </template>
              </el-table-column>
              <el-table-column align="center" label="1级报警值" width="160">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.alarm1" placeholder="请输入1级报警值" size="mini">
                  </el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" label="2级报警值" width="160">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.alarm2" placeholder="请输入2级报警值" size="mini">
                  </el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" label="3级报警值" width="160">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.alarm3" placeholder="请输入3级报警值" size="mini">
                  </el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" label="默认值" width="150">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.defaultValue" placeholder="请输入默认值" size="mini">
                  </el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" label="值选项" width="150">
                <template slot-scope="scope">
                  <el-button size="mini" @click="editValueOption(scope.row, scope.$index)">
                    编辑选项 ({{ getOptionCount(scope.row.valueOption) }})
                  </el-button>
                </template>
              </el-table-column>
              <el-table-column align="center" label="字段标志" width="150">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.fieldFlag" placeholder="请输入字段标志" size="mini">
                  </el-input>
                </template>
              </el-table-column>

              <el-table-column align="center" label="操作" width="90">
                <template slot-scope="scope">
                  <el-button
                    icon="el-icon-delete"
                    size="mini"
                    type="text"
                    @click="removeItemByKey('properties', scope.$index)">
                    删除
                  </el-button>
                </template>
              </el-table-column>
            </el-table>

          </el-tab-pane>
          <el-tab-pane label="产品属性" v-if="false">
            <el-button type="primary" @click="addProperty" size="mini" class="pull-right m-r">添加</el-button>

            <div class="w100 d-fr">
              <div class="box-dashed porduct-properties p-10 m-t pos-r" v-for="(propertie, idx) in form.properties" :key="'propertie-' + idx">
                <el-row :gutter="10" class="w100 d-fr">
                  <el-button
                    class="pos-a"
                    style="right: -16px; top: -10px; z-index: 9;"
                    icon="el-icon-delete"
                    size="mini"
                    circle
                    @click="removeItemByKey('properties', idx)">
                  </el-button>

                  <el-col :span="12">
                    <el-input v-model="form.properties[idx].code" placeholder="请输入属性编号" size="mini">
                      <template slot="prepend">属性编号</template>
                    </el-input>
                  </el-col>
                  <el-col :span="12">
                    <el-input v-model="form.properties[idx].name" placeholder="请输入属性名称" size="mini">
                      <template slot="prepend">属性名称</template>
                    </el-input>
                  </el-col>
                  <el-col :span="12">
                    <el-input v-model="form.properties[idx].unit" placeholder="请输入属性单位" size="mini" class="m-t">
                      <template slot="prepend">属性单位</template>
                    </el-input>
                  </el-col>
                  <el-col :span="12">
                    <el-input v-model="form.properties[idx].min" placeholder="请输入值下限" size="mini" class="m-t">
                      <template slot="prepend">值下限</template>
                    </el-input>
                  </el-col>
                  <el-col :span="12">
                    <el-input v-model="form.properties[idx].max" placeholder="请输入值上限" size="mini" class="m-t">
                      <template slot="prepend">值上限</template>
                    </el-input>
                  </el-col>
                  <el-col :span="12">
                    <el-input v-model="form.properties[idx].icon" placeholder="请输入属性图标" size="mini" class="m-t">
                      <template slot="prepend">属性图标</template>
                    </el-input>
                  </el-col>
                  <el-col :span="12">
                    <el-input v-model="form.properties[idx].gro" placeholder="请输入属性分组" size="mini" class="m-t">
                      <template slot="prepend">属性分组</template>
                    </el-input>
                  </el-col>
                  <el-col :span="12">
                    <!-- <el-input v-model="form.properties[idx].type" placeholder="请输入属性类型" size="mini" class="m-t">
                      <template slot="prepend">属性类型</template>
                    </el-input> -->

                    <div class="m-t el-input el-input--mini el-input-group el-input-group--prepend">
                      <div class="el-input-group__prepend">数据类型</div>
                      <div class="el-input__inner pos-r" style="padding: 0; border: 0;">
                        <el-select v-model="form.properties[idx].type" placeholder="请选择数据类型" size="mini" class="w100 pos-a" style="top: 0; left: 0;">
                          <el-option
                            v-for="dict in dict.type.product_attribute_type"
                            :key="dict.value"
                            :label="dict.label"
                            :value="dict.value"
                          ></el-option>
                        </el-select>
                      </div>
                    </div>
                  </el-col>
                  <el-col :span="8">
                    <div class="m-t el-input el-input--mini el-input-group el-input-group--prepend">
                      <div class="el-input-group__prepend">是否累加值</div>
                      <div class="el-input__inner">
                        <el-switch v-model="form.properties[idx].isAccumulate" active-value="1" inactive-value="0">
                          <template slot="active">是</template>
                          <template slot="inactive">否</template>
                        </el-switch>
                      </div>
                    </div>
                  </el-col>
                  <el-col :span="8">
                    <div class="m-t el-input el-input--mini el-input-group el-input-group--prepend">
                      <div class="el-input-group__prepend" style="width: 100px;">是否显示</div>
                      <div class="el-input__inner">
                        <el-switch v-model="form.properties[idx].isShow" active-value="1" inactive-value="0">
                        </el-switch>
                      </div>
                    </div>
                  </el-col>
                  <el-col :span="8">
                    <div class="m-t el-input el-input--mini el-input-group el-input-group--prepend">
                      <div class="el-input-group__prepend">是否图表</div>
                      <div class="el-input__inner">
                        <el-switch v-model="form.properties[idx].isChart" active-value="1" inactive-value="0">
                          <template slot="active">是</template>
                          <template slot="inactive">否</template>
                        </el-switch>
                      </div>
                    </div>
                  </el-col>
                  <el-col :span="8">
                    <div class="m-t el-input el-input--mini el-input-group el-input-group--prepend">
                      <div class="el-input-group__prepend">是否设置值</div>
                      <div class="el-input__inner">
                        <el-switch v-model="form.properties[idx].isSetter" active-value="1" inactive-value="0">
                          <template slot="active">是</template>
                          <template slot="inactive">否</template>
                        </el-switch>
                      </div>
                    </div>
                  </el-col>
                  <el-col :span="8">
                    <div class="m-t el-input el-input--mini el-input-group el-input-group--prepend">
                      <div class="el-input-group__prepend">是否组态显示</div>
                      <div class="el-input__inner">
                        <el-switch v-model="form.properties[idx].isGroup" active-value="1" inactive-value="0">
                          <template slot="active">是</template>
                          <template slot="inactive">否</template>
                        </el-switch>
                      </div>
                    </div>
                  </el-col>
                  <el-col :span="8">
                    <div class="m-t el-input el-input--mini el-input-group el-input-group--prepend">
                      <div class="el-input-group__prepend">是否报警</div>
                      <div class="el-input__inner">
                        <el-switch v-model="form.properties[idx].isAlarm" active-value="1" inactive-value="0">
                          <template slot="active">是</template>
                          <template slot="inactive">否</template>
                        </el-switch>
                      </div>
                    </div>
                  </el-col>
                  <el-col :span="24">
                    <div class="m-t el-input el-input--mini el-input-group el-input-group--prepend">
                      <div class="el-input-group__prepend">报警标识</div>
                      <div class="el-input__inner">
                        <el-radio-group v-model="form.properties[idx].errorFlag" size="mini">
                          <el-radio label="无"></el-radio>
                          <el-radio label="1级"></el-radio>
                          <el-radio label="2级"></el-radio>
                          <el-radio label="3级"></el-radio>
                        </el-radio-group>
                      </div>
                    </div>
                  </el-col>
                  <el-col :span="8">
                    <el-input v-model="form.properties[idx].alarm1" placeholder="请输入1级报警值" size="mini" class="m-t">
                      <template slot="prepend">1级报警值</template>
                    </el-input>
                  </el-col>
                  <el-col :span="8">
                    <el-input v-model="form.properties[idx].alarm2" placeholder="请输入2级报警值" size="mini" class="m-t">
                      <template slot="prepend">2级报警值</template>
                    </el-input>
                  </el-col>
                  <el-col :span="8">
                    <el-input v-model="form.properties[idx].alarm3" placeholder="请输入3级报警值" size="mini" class="m-t">
                      <template slot="prepend">3级报警值</template>
                    </el-input>
                  </el-col>
                </el-row>
              </div>
            </div>
          </el-tab-pane>
          <el-tab-pane label="设备型号">
            <el-button type="primary" @click="addProperty" size="mini" class="pull-right m-r">添加</el-button>
            <el-table :data="form.models" size="mini" height="70vh">
              <el-table-column align="center" label="#" width="50">
                <template slot-scope="scope">
                  {{ scope.$index + 1 }}
                </template>
              </el-table-column>
              <el-table-column align="center" label="设备型号">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.code" placeholder="请输入设备型号" size="mini">
                  </el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" label="型号名称">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.name" placeholder="请输入型号名称" size="mini">
                  </el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" label="型号描述">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.description" placeholder="请输入型号描述" size="mini">
                  </el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" label="型号类型">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.type" placeholder="请输入型号类型" size="mini">
                  </el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" label="操作" width="90">
                <template slot-scope="scope">
                  <el-button
                    icon="el-icon-delete"
                    size="mini"
                    type="text"
                    @click="removeItemByKey('models', scope.$index)">
                    删除
                  </el-button>
                </template>
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane label="产品配件">
            <el-button type="primary" @click="addFits" size="mini" class="pull-right m-r">添加</el-button>
            <el-table :data="form.fits" size="mini" height="70vh">
              <el-table-column align="center" label="#" width="50">
                <template slot-scope="scope">
                  {{ scope.$index + 1 }}
                </template>
              </el-table-column>
              <el-table-column align="center" label="配件编号">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.code" placeholder="请输入配件编号" size="mini">
                  </el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" label="配件名称">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.name" placeholder="请输入配件名称" size="mini">
                  </el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" label="配件价格">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.price" placeholder="请输入配件价格" size="mini">
                  </el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" label="操作" width="90">
                <template slot-scope="scope">
                  <el-button
                    icon="el-icon-delete"
                    size="mini"
                    type="text"
                    @click="removeItemByKey('fits', scope.$index)">
                    删除
                  </el-button>
                </template>
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane label="产品报警">
            <el-button type="primary" @click="addAlarms" size="mini" class="pull-right m-r">添加</el-button>
            <el-table :data="form.alarms" size="mini" height="70vh">
              <el-table-column align="center" label="#" width="50">
                <template slot-scope="scope">
                  {{ scope.$index + 1 }}
                </template>
              </el-table-column>
              <el-table-column align="center" label="报警编号">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.code" placeholder="请输入报警编号" size="mini">
                  </el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" label="报警名称">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.name" placeholder="请输入报警名称" size="mini">
                  </el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" label="1级报警值">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.alarm1" placeholder="请输入1级报警值" size="mini">
                  </el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" label="2级报警值">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.alarm2" placeholder="请输入2级报警值" size="mini">
                  </el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" label="3级报警值">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.alarm3" placeholder="请输入3级报警值" size="mini">
                  </el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" label="操作" width="90">
                <template slot-scope="scope">
                  <el-button
                    icon="el-icon-delete"
                    size="mini"
                    type="text"
                    @click="removeItemByKey('alarms', scope.$index)">
                    删除
                  </el-button>
                </template>
              </el-table-column>
            </el-table>
          </el-tab-pane>
        </el-tabs>
      </el-form>
      <div class="dialog-footer m-t">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel" class="m-r">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 值选项编辑对话框 -->
    <el-dialog title="编辑值选项" :visible.sync="valueOptionDialog.visible" width="600px" append-to-body>
      <el-button type="primary" size="mini" @click="addValueOption" class="m-b">添加选项</el-button>
      <el-table :data="valueOptionDialog.options" size="mini" border>
        <el-table-column label="键(Key)" width="200">
          <template slot-scope="scope">
            <el-input v-model="scope.row.key" placeholder="请输入键" size="mini"></el-input>
          </template>
        </el-table-column>
        <el-table-column label="值(Label)" width="250">
          <template slot-scope="scope">
            <el-input v-model="scope.row.label" placeholder="请输入值" size="mini"></el-input>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="80" align="center">
          <template slot-scope="scope">
            <el-button
              icon="el-icon-delete"
              size="mini"
              type="text"
              @click="removeValueOption(scope.$index)">
              删除
            </el-button>
          </template>
        </el-table-column>
      </el-table>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="confirmValueOption">确 定</el-button>
        <el-button @click="valueOptionDialog.visible = false">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {addProduct, delProduct, getProduct, listProduct, updateProduct} from "@/api/business/product";

export default {
  name: "Product",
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
  dicts: ['beta_product_flag', 'product_attribute_type'],
  data() {
    return {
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
      // 产品表格数据
      productList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        code: null,
        name: null,
        flag: null,
        description: null,
        productImg: null,
        onlineImg: null,
        offlineImg: null,
        alarmImg: null,
        runningImg: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {},
      // 值选项编辑对话框
      valueOptionDialog: {
        visible: false,
        options: [],
        currentRow: null,
        currentIndex: -1
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    removeItemByKey (key, idx) {
      this.form[key].splice(idx, 1)
    },

    /** 查询产品列表 */
    getList() {
      this.loading = true;
      listProduct(this.queryParams).then(response => {
        this.productList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    addProperty () {
      this.form.properties.push({
        code: null,
        name: null,
        isShow: '1',
        defaultValue: null,
        valueOption: null,
        fieldFlag: null
      })
    },
    addFits () {
      this.form.fits.push({
        code: null,
        name: null,
        price: null,
      })
    },
    addAlarms () {
      this.form.alarms.push({
        code: null,
        name: null,
      })
    },
    // 表单重置
    reset() {
      this.form = {
        id: null,
        code: null,
        name: null,
        flag: null,
        description: null,
        productImg: null,
        onlineImg: null,
        offlineImg: null,
        alarmImg: null,
        runningImg: null,
        properties: [],
        properties: [],
        fits: [],
        alarms: [],
        delFlag: null,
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
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    onRowClick(row) {
      if (!this.singleSelect) {
        return;
      }
      this.$emit('onSingleSelect', row)
    },
    onMultipleSelectSure() {
      if (!this.multipleSelect) {
        return;
      }
      this.$emit('onMultipleSelect', this.selection)
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加产品";
    },
    handleCopy (row) {
      this.reset();
      const id = row.id || this.ids
      getProduct(id).then(response => {
        response.data.id = null
        this.form = response.data;
        this.open = true;
        this.title = "复制产品";
      });
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getProduct(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改产品";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateProduct(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addProduct(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除产品编号为"' + ids + '"的数据项？').then(function () {
        return delProduct(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/product/export', {
        ...this.queryParams
      }, `product_${new Date().getTime()}.xlsx`)
    },

    /** 获取选项数量 */
    getOptionCount(valueOption) {
      if (!valueOption) return 0;
      try {
        const options = JSON.parse(valueOption);
        return Object.keys(options).length;
      } catch (e) {
        return 0;
      }
    },

    /** 编辑值选项 */
    editValueOption(row, index) {
      this.valueOptionDialog.currentRow = row;
      this.valueOptionDialog.currentIndex = index;

      // 解析现有的值选项
      if (row.valueOption) {
        try {
          const options = JSON.parse(row.valueOption);
          this.valueOptionDialog.options = Object.keys(options).map(key => ({
            key: key,
            label: options[key]
          }));
        } catch (e) {
          this.valueOptionDialog.options = [];
        }
      } else {
        this.valueOptionDialog.options = [];
      }

      this.valueOptionDialog.visible = true;
    },

    /** 添加值选项 */
    addValueOption() {
      this.valueOptionDialog.options.push({
        key: '',
        label: ''
      });
    },

    /** 删除值选项 */
    removeValueOption(index) {
      this.valueOptionDialog.options.splice(index, 1);
    },

    /** 确认值选项 */
    confirmValueOption() {
      // 将选项数组转换为JSON对象
      const optionsObj = {};
      this.valueOptionDialog.options.forEach(item => {
        if (item.key && item.label) {
          optionsObj[item.key] = item.label;
        }
      });

      // 更新当前行的valueOption - 使用$set确保响应式更新
      if (this.valueOptionDialog.currentRow) {
        const jsonValue = Object.keys(optionsObj).length > 0
          ? JSON.stringify(optionsObj)
          : null;
        this.$set(this.valueOptionDialog.currentRow, 'valueOption', jsonValue);
      }

      this.valueOptionDialog.visible = false;
    }
  }
};
</script>
