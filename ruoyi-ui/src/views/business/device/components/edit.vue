<template>
  <div>
    <!-- 添加或修改设备管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" append-to-body width="90%">
      <el-form ref="form" :model="form" :rules="rules" label-width="130px">
        <el-tabs>
          <el-tab-pane label="网关信息">
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="设备编号" prop="code">
                  <el-input v-model="form.code" placeholder="请输入设备编号"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="设备名称" prop="name">
                  <el-input v-model="form.name" placeholder="请输入设备名称"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="显示名称" prop="displayName">
                  <el-input v-model="form.displayName" placeholder="请输入显示名称"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="铭牌型号" prop="nameplate">
                  <el-input v-model="form.nameplate" placeholder="请输入铭牌型号"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="总公司名称" prop="rootCompanyName">
                  <el-input v-model="form.rootCompanyName" placeholder="请输入总公司名称"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="设备型号" prop="model">
                  <el-input v-model="form.model" placeholder="请输入设备型号"/>
                </el-form-item>
              </el-col>
              <!-- <el-col :span="12">
                <el-form-item label="设备类型" prop="model">
                  <el-input v-model="form.model" placeholder="请输入设备类型"/>
                </el-form-item>
              </el-col> -->
              <el-col :span="12">
                <el-form-item label="硬件编号" prop="hardwareId">
                  <ChoiceHardware v-model="form.hardwareId"/>
                </el-form-item>
              </el-col>
              <!-- <el-col :span="12">
                <el-form-item label="硬件名称" prop="hardwareName">
                  <el-input v-model="form.hardwareName" placeholder="请输入硬件名称"/>
                </el-form-item>
              </el-col> -->
              <el-col :span="12">
                <el-form-item label="网关编号" prop="gatewayId">
                  <ChoiceGateway v-model="form.gatewayId"/>
                </el-form-item>
              </el-col>
              <!-- <el-col :span="12">
                <el-form-item label="网关名称" prop="gatewayName">
                  <el-input v-model="form.gatewayName" placeholder="请输入网关名称"/>
                </el-form-item>
              </el-col> -->
              <el-col :span="12">
                <el-form-item label="客户编号" prop="customerId">
                  <ChoiceCustomer v-model="form.customerId" :obj="form" placeholder="请选择客户"/>
                </el-form-item>
              </el-col>
              <!-- <el-col :span="12">
                <el-form-item label="客户名称" prop="customerName">
                  <el-input v-model="form.customerName" placeholder="请输入客户名称"/>
                </el-form-item>
              </el-col> -->
              <el-col :span="12">
                <el-form-item label="行业" prop="industry">
                  <el-select v-model="form.industry" placeholder="请选择行业">
                    <el-option
                      v-for="dict in dict.type.beta_custoemr_industry"
                      :key="dict.value"
                      :label="dict.label"
                      :value="dict.value"
                    ></el-option>
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="代理商编号" prop="agentId">
                  <ChoiceAgent v-model="form.agentId" :obj="form" obj-key="agentName" placeholder="请选择代理商"/>
                </el-form-item>
              </el-col>
              <!-- <el-col :span="12">
                <el-form-item label="代理商名称" prop="agentName">
                  <el-input v-model="form.agentName" placeholder="请输入代理商名称"/>
                </el-form-item>
              </el-col> -->
              <el-col :span="12">
                <el-form-item label="项目编号" prop="projectId">
                  <el-input v-model="form.projectId" placeholder="请输入项目编号"/>
                </el-form-item>
              </el-col>
              <!-- <el-col :span="12">
                <el-form-item label="项目名称" prop="projectName">
                  <el-input v-model="form.projectName" placeholder="请输入项目名称"/>
                </el-form-item>
              </el-col> -->
              <el-col :span="12">
                <el-form-item label="负责人名称" prop="chargerName">
                  <el-input v-model="form.chargerName" placeholder="请输入负责人名称"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="负责人电话" prop="chargerPhone">
                  <el-input v-model="form.chargerPhone" placeholder="请输入负责人电话"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="设备描述" prop="description">
                  <el-input v-model="form.description" placeholder="请输入设备描述"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="485编号" prop="cmdCode">
                  <el-input-number v-model="form.cmdCode" placeholder="请输入485编号"/>
                </el-form-item>
              </el-col>
            </el-row>
          </el-tab-pane>

          <el-tab-pane label="关联设备" v-if="form.name && form.name.indexOf('空压机')">
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="关联电表" prop="relatedMeterId">
                  <ChoiceDevice v-model="form.relatedMeterId"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="关联干燥机" prop="relatedDryerId">
                  <ChoiceDevice v-model="form.relatedDryerId" />
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="关联工作压力系数" prop="workPressureCoefficient">
                  <el-input-number v-model="form.workPressureCoefficient" placeholder="请输入关联工作压力系数"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="关联进气温度系数" prop="inletTempCoefficient">
                  <el-input-number v-model="form.inletTempCoefficient" placeholder="请输入关联进气温度系数"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="关联油温系数" prop="oilTempCoefficient">
                  <el-input-number v-model="form.oilTempCoefficient" placeholder="请输入关联油温系数"/>
                </el-form-item>
              </el-col>
            </el-row>
          </el-tab-pane>

          <el-tab-pane label="更换信息">
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="更换日期" prop="replaceDate">
                  <el-date-picker v-model="form.replaceDate"
                                  clearable
                                  placeholder="请选择更换日期"
                                  type="date"
                                  value-format="yyyy-MM-dd">
                  </el-date-picker>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="更换单位" prop="replaceCompany">
                  <el-input v-model="form.replaceCompany" placeholder="请输入更换单位"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="更换人" prop="replacerName">
                  <el-input v-model="form.replacerName" placeholder="请输入更换人"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="更换人电话" prop="replacerPhone">
                  <el-input v-model="form.replacerPhone" placeholder="请输入更换人电话"/>
                </el-form-item>
              </el-col>
            </el-row>
          </el-tab-pane>
          <el-tab-pane label="设备设置" v-hasPermi="['device:device_manage:setting']">
            <el-row :gutter="20">
              <el-col :span="24">
                <el-form-item label="设备图片" prop="deviceImg">
                  <image-upload v-model="form.deviceImg"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="额定流量" prop="rateFlow">
                  <el-input v-model="form.rateFlow" placeholder="请输入额定流量"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="用电类型" prop="electricityType">
                  <el-select v-model="form.electricityType" placeholder="请选择用电类型" clearable>
                    <el-option
                      v-for="dict in dict.type.device_electricity_type"
                      :key="dict.value"
                      :label="dict.label"
                      :value="dict.value"
                    />
                  </el-select>
                </el-form-item>
              </el-col>
            </el-row>

            <el-divider content-position="center">统计设置</el-divider>
            <el-row :gutter="20" class="group__prepend-box-160">
              <el-col :span="8">
                <div class="m-t el-input el-input-group el-input-group--prepend">
                  <div class="el-input-group__prepend">是否测试</div>
                  <div class="el-input__inner">
                    <el-radio-group v-model="form.isTest">
                      <el-radio
                        v-for="dict in dict.type.sys_int_yes_no"
                        :key="dict.value"
                        :label="dict.value"
                      >{{ dict.label }}
                      </el-radio>
                    </el-radio-group>
                  </div>
                </div>
              </el-col>
              <el-col :span="8">
                <div class="m-t el-input el-input-group el-input-group--prepend">
                  <div class="el-input-group__prepend">是否报警</div>
                  <div class="el-input__inner">
                    <el-radio-group v-model="form.isAlarm">
                      <el-radio
                        v-for="dict in dict.type.sys_int_yes_no"
                        :key="dict.value"
                        :label="dict.value"
                      >{{ dict.label }} </el-radio>
                    </el-radio-group>
                  </div>
                </div>
              </el-col>
              <el-col :span="8">
                <div class="m-t el-input el-input-group el-input-group--prepend">
                  <div class="el-input-group__prepend">是否保养中</div>
                  <div class="el-input__inner">
                    <el-radio-group v-model="form.isMaintain">
                      <el-radio
                        v-for="dict in dict.type.sys_int_yes_no"
                        :key="dict.value"
                        :label="dict.value"
                      >{{ dict.label }} </el-radio>
                    </el-radio-group>
                  </div>
                </div>
              </el-col>
              <el-col :span="8">
                <div class="m-t el-input el-input-group el-input-group--prepend">
                  <div class="el-input-group__prepend">是否维修中</div>
                  <div class="el-input__inner">
                    <el-radio-group v-model="form.isFix">
                      <el-radio
                        v-for="dict in dict.type.sys_int_yes_no"
                        :key="dict.value"
                        :label="dict.value"
                      >{{ dict.label }} </el-radio>
                    </el-radio-group>
                  </div>
                </div>
              </el-col>
              <el-col :span="8">
                <div class="m-t el-input el-input-group el-input-group--prepend">
                  <div class="el-input-group__prepend">是否显示压力露点</div>
                  <div class="el-input__inner">
                    <el-radio-group v-model="form.isPressurePoint">
                      <el-radio
                        v-for="dict in dict.type.sys_int_yes_no"
                        :key="dict.value"
                        :label="dict.value"
                      >{{ dict.label }} </el-radio>
                    </el-radio-group>
                  </div>
                </div>
              </el-col>
              <el-col :span="8">
                <div class="m-t el-input el-input-group el-input-group--prepend">
                  <div class="el-input-group__prepend">是否显示压差</div>
                  <div class="el-input__inner">
                    <el-radio-group v-model="form.isPressureDiff">
                      <el-radio
                        v-for="dict in dict.type.sys_int_yes_no"
                        :key="dict.value"
                        :label="dict.value"
                      >{{ dict.label }} </el-radio>
                    </el-radio-group>
                  </div>
                </div>
              </el-col>
              <el-col :span="8">
                <div class="m-t el-input el-input-group el-input-group--prepend">
                  <div class="el-input-group__prepend">是否显示再生气耗</div>
                  <div class="el-input__inner">
                    <el-radio-group v-model="form.isGasRegenerate">
                      <el-radio
                        v-for="dict in dict.type.sys_int_yes_no"
                        :key="dict.value"
                        :label="dict.value"
                      >{{ dict.label }} </el-radio>
                    </el-radio-group>
                  </div>
                </div>
              </el-col>
              <el-col :span="8">
                <div class="m-t el-input el-input-group el-input-group--prepend">
                  <div class="el-input-group__prepend">是否总电耗统计</div>
                  <div class="el-input__inner">
                    <el-radio-group v-model="form.isTotalPowerCost">
                      <el-radio
                        v-for="dict in dict.type.sys_int_yes_no"
                        :key="dict.value"
                        :label="dict.value"
                      >{{ dict.label }} </el-radio>
                    </el-radio-group>
                  </div>
                </div>
              </el-col>
              <el-col :span="8">
                <div class="m-t el-input el-input-group el-input-group--prepend">
                  <div class="el-input-group__prepend">是否总流量统计</div>
                  <div class="el-input__inner">
                    <el-radio-group v-model="form.isTotalFlow">
                      <el-radio
                        v-for="dict in dict.type.sys_int_yes_no"
                        :key="dict.value"
                        :label="dict.value"
                      >{{ dict.label }} </el-radio>
                    </el-radio-group>
                  </div>
                </div>
              </el-col>
              <el-col :span="8">
                <div class="m-t el-input el-input-group el-input-group--prepend">
                  <div class="el-input-group__prepend">是否空压机电耗统计</div>
                  <div class="el-input__inner">
                    <el-radio-group v-model="form.isAirPowerCost">
                      <el-radio
                        v-for="dict in dict.type.sys_int_yes_no"
                        :key="dict.value"
                        :label="dict.value"
                      >{{ dict.label }} </el-radio>
                    </el-radio-group>
                  </div>
                </div>
              </el-col>
              <el-col :span="8">
                <div class="m-t el-input el-input-group el-input-group--prepend">
                  <div class="el-input-group__prepend">是否干燥机电耗统计</div>
                  <div class="el-input__inner">
                    <el-radio-group v-model="form.isDryerFlow">
                      <el-radio
                        v-for="dict in dict.type.sys_int_yes_no"
                        :key="dict.value"
                        :label="dict.value"
                      >{{ dict.label }} </el-radio>
                    </el-radio-group>
                  </div>
                </div>
              </el-col>
              <el-col :span="8">
                <div class="m-t el-input el-input-group el-input-group--prepend">
                  <div class="el-input-group__prepend">是否压力露点统计</div>
                  <div class="el-input__inner">
                    <el-radio-group v-model="form.isDewPointStat">
                      <el-radio
                        v-for="dict in dict.type.sys_int_yes_no"
                        :key="dict.value"
                        :label="dict.value"
                      >{{ dict.label }} </el-radio>
                    </el-radio-group>
                  </div>
                </div>
              </el-col>
              <el-col :span="8">
                <div class="m-t el-input el-input-group el-input-group--prepend">
                  <div class="el-input-group__prepend">是否排气压力</div>
                  <div class="el-input__inner">
                    <el-radio-group v-model="form.isExhaustPressure">
                      <el-radio
                        v-for="dict in dict.type.sys_int_yes_no"
                        :key="dict.value"
                        :label="dict.value"
                      >{{ dict.label }} </el-radio>
                    </el-radio-group>
                  </div>
                </div>
              </el-col>
              <el-col :span="8">
                <div class="m-t el-input el-input-group el-input-group--prepend">
                  <div class="el-input-group__prepend">是否末端压力</div>
                  <div class="el-input__inner">
                    <el-radio-group v-model="form.isTerminalPressure">
                      <el-radio
                        v-for="dict in dict.type.sys_int_yes_no"
                        :key="dict.value"
                        :label="dict.value"
                      >{{ dict.label }} </el-radio>
                    </el-radio-group>
                  </div>
                </div>
              </el-col>
            </el-row>

            <div class="m-t-lg" v-if="form.id != null && isEdit" v-hasPermi="['device:device_manage:setting']">
              <el-button type="primary" @click="bsOpen = true">
                查看设置
              </el-button>
            </div>

            <div class="m-t-lg" v-if="form.id != null && !isEdit" v-hasPermi="[hasPermiKey]">
              <el-button type="primary" @click="bsOpen = true">
                报警设置
              </el-button>
            </div>

            <el-divider content-position="center">地址信息</el-divider>
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="省市区" prop="areaData">
                  <el-input v-model="form.areaData" placeholder="请输入省市区"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="坐标" prop="coordinate">
                  <el-input v-model="form.coordinate" placeholder="请输入坐标"/>
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="详细地址" prop="detailAddress">
                  <el-input v-model="form.detailAddress" placeholder="请输入详细地址"/>
                </el-form-item>
              </el-col>
            </el-row>
          </el-tab-pane>
          <el-tab-pane label="销售信息">
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="销售员编号" prop="salesId">
                  <!-- <el-input v-model="form.salesId" placeholder="请输入销售员编号"/> -->
                  <ChoiceSales v-model="form.salesId" :obj="form" obj-key="salesName" item-key="nickName" phone-key="salesPhone" phone-item-key="phonenumber" :disabled="!form.id"/>
                </el-form-item>
              </el-col>
              <!-- <el-col :span="12">
                <el-form-item label="销售员名称" prop="salesName">
                  <el-input v-model="form.salesName" placeholder="请输入销售员名称"/>
                </el-form-item>
              </el-col> -->
              <el-col :span="12">
                <el-form-item label="销售员电话" prop="salesPhone">
                  <el-input v-model="form.salesPhone" placeholder="请输入销售员电话"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="销售订单编号" prop="salesOrderCode">
                  <el-input v-model="form.salesOrderCode" placeholder="请输入销售订单编号"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="销售类型" prop="salesType">
                  <el-radio-group v-model="form.salesType">
                    <el-radio
                      v-for="dict in dict.type.beta_device_sales_type"
                      :key="dict.value"
                      :label="dict.value"
                    >{{ dict.label }}
                    </el-radio>
                  </el-radio-group>
                </el-form-item>
              </el-col>
              <!-- <el-col :span="12">
                <el-form-item label="读取日期" prop="readDate">
                  <el-date-picker v-model="form.readDate"
                                  clearable
                                  placeholder="请选择读取日期"
                                  type="date"
                                  value-format="yyyy-MM-dd">
                  </el-date-picker>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="激活日期" prop="activeDate">
                  <el-date-picker v-model="form.activeDate"
                                  clearable
                                  placeholder="请选择激活日期"
                                  type="date"
                                  value-format="yyyy-MM-dd">
                  </el-date-picker>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="销售日期" prop="salesDate">
                  <el-date-picker v-model="form.salesDate"
                                  clearable
                                  placeholder="请选择销售日期"
                                  type="date"
                                  value-format="yyyy-MM-dd">
                  </el-date-picker>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="状态" prop="status">
                  <el-select v-model="form.status" placeholder="请选择状态">
                    <el-option
                      v-for="dict in dict.type.beta_device_status"
                      :key="dict.value"
                      :label="dict.label"
                      :value="dict.value"
                    ></el-option>
                  </el-select>
                </el-form-item>
              </el-col> -->
              <!-- <el-col :span="12">
                <el-form-item label="删除标志" prop="delFlag">
                  <el-input v-model="form.delFlag" placeholder="请输入删除标志"/>
                </el-form-item>
              </el-col> -->
            </el-row>
          </el-tab-pane>

        </el-tabs>
      </el-form>
      <div class="dialog-footer m-t p-r">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel" class="m-r">取 消</el-button>
      </div>
    </el-dialog>


    <el-dialog title="报警设置" :visible.sync="bsOpen" append-to-body width="80%">
      <el-table :data="form.bsDeviceAlarmList" size="mini" height="70vh">
        <el-table-column align="center" label="#" width="50">
          <template slot-scope="scope">
            {{ scope.$index + 1 }}
          </template>
        </el-table-column>
        <!-- <el-table-column align="center" label="属性编号" width="220">
          <template slot-scope="scope">
            <el-input v-model="scope.row.code" placeholder="请输入属性编号" size="mini">
            </el-input>
          </template>
        </el-table-column> -->
        <el-table-column align="center" label="属性名称" width="180">
          <template slot-scope="scope">
            <el-input v-model="scope.row.name" placeholder="请输入属性名称" size="mini">
            </el-input>
          </template>
        </el-table-column>
        <!-- <el-table-column align="center" label="属性单位" width="150">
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
        </el-table-column> -->
        <!-- <el-table-column align="center" label="属性图标" width="120">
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
        </el-table-column> -->
        <!-- <el-table-column align="center" label="是否累加值" width="100">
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
        </el-table-column> -->
        <!-- <el-table-column align="center" label="是否报警" width="100">
          <template slot-scope="scope">
            <el-switch v-model="scope.row.isAlarm" active-value="1" inactive-value="0">
              <template slot="active">是</template>
              <template slot="inactive">否</template>
            </el-switch>
          </template>
        </el-table-column> -->
        <!-- <el-table-column align="center" label="报警标识" width="100">
          <template slot-scope="scope">
            <el-select v-model="scope.row.errorFlag" size="mini">
              <el-option value="">无</el-option>
              <el-option value="1级">1级</el-option>
              <el-option value="2级">2级</el-option>
              <el-option value="3级">3级</el-option>
            </el-select>
          </template>
        </el-table-column> -->
        <el-table-column align="center" label="1级报警值">
          <template slot-scope="scope">
            <el-input v-model="scope.row.alarm1" placeholder="请输入1级报警值" size="mini">
              <el-button @click="handleSetting(scope.row, 'alarm1')" slot="append" icon="el-icon-setting"></el-button>
            </el-input>
          </template>
        </el-table-column>
        <el-table-column align="center" label="2级报警值">
          <template slot-scope="scope">
            <el-input v-model="scope.row.alarm2" placeholder="请输入2级报警值" size="mini">
              <el-button @click="handleSetting(scope.row, 'alarm2')" slot="append" icon="el-icon-setting"></el-button>
            </el-input>
          </template>
        </el-table-column>
        <el-table-column align="center" label="3级报警值">
          <template slot-scope="scope">
            <el-input v-model="scope.row.alarm3" placeholder="请输入3级报警值" size="mini">
              <el-button @click="handleSetting(scope.row, 'alarm3')" slot="append" icon="el-icon-setting"></el-button>
            </el-input>
          </template>
        </el-table-column>

        <!-- <el-table-column align="center" label="操作" width="90">
          <template slot-scope="scope">
            <el-button
              icon="el-icon-delete"
              size="mini"
              type="text"
              @click="removeItemByKey('properties', scope.$index)">
              删除
            </el-button>
          </template>
        </el-table-column> -->
      </el-table>
      <div class="dialog-footer m-t p-r" v-if="!isEdit">
        <el-button type="primary" @click="submitForm2">确 定</el-button>
        <el-button @click="bsOpen = false" class="m-r">取 消</el-button>
      </div>
    </el-dialog>

    <el-dialog
      title="报警设置"
      :visible.sync="alarmSettingDialog.open"
      width="30%"
      :close-on-click-modal="false"
      :close-on-press-escape="false"
      :show-close="false"
    >
      <el-form ref="alarmSettingDialogForm" label-width="120px">
        <el-form-item label="运算规则" prop="alarmRule">
          <el-radio-group v-model="alarmSettingDialog.data.alarmRule">
            <el-radio-button label=">">
              <div class="df-c">></div>
            </el-radio-button>
            <el-radio-button label="<">
              <div class="df-c"><</div>
            </el-radio-button>
            <el-radio-button label="=">
              <div class="df-c">=</div>
            </el-radio-button>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="运算值" prop="alarmValue">
          <el-input v-model="alarmSettingDialog.data.alarmValue" placeholder="请输入运算值"></el-input>
        </el-form-item>
        <el-form-item label="报警内容" prop="errorFlag">
          <el-input v-model="alarmSettingDialog.data.errorFlag" placeholder="请输入报警内容"></el-input>
        </el-form-item>
      </el-form>
      <div class="dialog-footer m-t p-r">
        <el-button type="primary" @click="submitAlarmSettingDialogForm">确 定</el-button>
        <el-button @click="alarmSettingDialog.open = false" class="m-r">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {addDevice, delDevice, getDevice, listDevice, updateDevice} from "@/api/business/device";
import { checkPermi } from "@/utils/permission";
import { ChoiceCustomer } from "@/components/CustomerManage";
import { ChoiceAgent } from "@/components/AgentManage";
import { ChoiceDevice } from "@/components/DeviceManage";
import { ChoiceHardware } from "@/components/HardwareManage";
import { ChoiceGateway } from "@/components/GatewayManage";
import { ChoiceSales } from "@/components/SalesManage";

export default {
  name: "Device",
  components: {
    ChoiceCustomer,
    ChoiceAgent,
    ChoiceDevice,
    ChoiceHardware,
    ChoiceGateway,
    ChoiceSales
  },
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
    hasPermiKey: {
      type: String,
      default: ''
    }
  },
  dicts: ['beta_custoemr_industry', 'sys_int_yes_no', 'beta_device_sales_type', 'beta_device_status', 'device_electricity_type'],
  data() {
    return {
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      isEdit: true,
      bsOpen: false,
      // 表单参数
      form: {},
      // 表单校验
      rules: {},
      alarmSettingDialog: {
        open: false,
        key: '',
        row: {},
        data: {}
      }
    };
  },
  created() {
  },
  methods: {
    submitAlarmSettingDialogForm () {
      this.alarmSettingDialog.row[this.alarmSettingDialog.key] = this.alarmSettingDialog.data.alarmRule + this.alarmSettingDialog.data.alarmValue + '|' + this.alarmSettingDialog.data.errorFlag
      this.alarmSettingDialog.open = false;
    },
    handleSetting(row, key) {
      this.alarmSettingDialog.open = true;
      this.alarmSettingDialog.row = row;
      this.alarmSettingDialog.key = key;
      this.alarmSettingDialog.data = {
        alarmRule: '',
        alarmValue: '',
        errorFlag: ''
      }
    },
    hasPermi(perm) {
      return checkPermi(perm);
    },
    getList () {
      this.$emit("getList");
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
        code: null,
        name: null,
        displayName: null,
        nameplate: null,
        rootCompanyName: null,
        model: null,
        hardwareId: null,
        hardwareName: null,
        gatewayId: null,
        gatewayName: null,
        customerId: null,
        customerName: null,
        industry: null,
        agentId: null,
        agentName: null,
        projectId: null,
        projectName: null,
        chargerName: null,
        chargerPhone: null,
        description: null,
        cmdCode: null,
        replaceDate: null,
        replaceCompany: null,
        replacerName: null,
        replacerPhone: null,
        deviceImg: null,
        rateFlow: null,
        areaData: null,
        coordinate: null,
        detailAddress: null,
        salesId: null,
        salesName: null,
        salesPhone: null,
        salesOrderCode: null,
        salesType: null,
        readDate: null,
        activeDate: null,
        salesDate: null,
        authorizeUser: null,
        electricityType: null,
        status: null,
        isTest: null,
        isAlarm: null,
        isMaintain: null,
        isFix: null,
        isPressurePoint: null,
        isPressureDiff: null,
        isGasRegenerate: null,
        isTotalPowerCost: null,
        isTotalFlow: null,
        isAirPowerCost: null,
        isDryerFlow: null,
        isDewPointStat: null,
        isExhaustPressure: null,
        isTerminalPressure: null,
        delFlag: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
        bsDeviceAlarmList: []
      };
      this.resetForm("form");
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.isEdit = true
      this.reset();
      this.open = true;
      this.title = "添加设备管理";
    },
    /** 修改按钮操作 */
    handleUpdate(id) {
      this.isEdit = true
      this.reset();
      getDevice(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改设备管理";
      });
    },
    handleShow(id) {
      this.isEdit = false
      this.reset();
      getDevice(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "设备管理信息";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateDevice(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addDevice(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    submitForm2() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateDevice(this.form).then(response => {
              this.$modal.msgSuccess("设置成功");
              this.bsOpen = false;
              this.getList();
            });
          }
        }
      });
    }
  }
};
</script>
