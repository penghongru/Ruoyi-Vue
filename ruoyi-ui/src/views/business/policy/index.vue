<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="140px">
      <el-form-item label="保险品牌" prop="policyBrand">
        <el-select v-model="queryParams.policyBrand" placeholder="请选择保险品牌" clearable>
          <el-option
            v-for="dict in dict.type.hki_insurance_brand"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="保险类型" prop="policyType">
        <el-select v-model="queryParams.policyType" placeholder="请选择保险类型" clearable>
          <el-option
            v-for="dict in dict.type.hki_insurance_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="保险单号" prop="policyNumber">
        <el-input
          v-model="queryParams.policyNumber"
          placeholder="请输入保险单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="投保人姓名" prop="policyName">
        <el-input
          v-model="queryParams.policyName"
          placeholder="请输入投保人姓名"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="投保人证件号码" prop="policyLicence">
        <el-input
          v-model="queryParams.policyLicence"
          placeholder="请输入投保人证件号码"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="投保人手机号码" prop="policyPhone">
        <el-input
          v-model="queryParams.policyPhone"
          placeholder="请输入投保人手机号码"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="被保险人姓名" prop="insuredName">
        <el-input
          v-model="queryParams.insuredName"
          placeholder="请输入被保险人姓名"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="被保险人证件号码" prop="insuredLicence">
        <el-input
          v-model="queryParams.insuredLicence"
          placeholder="请输入被保险人证件号码"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="方案名称" prop="schemeName">
        <el-input
          v-model="queryParams.schemeName"
          placeholder="请输入方案名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="车牌号" prop="plateNumber">
        <el-input
          v-model="queryParams.plateNumber"
          placeholder="请输入车牌号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="争议解决方式" prop="disputeResolution">
        <el-input
          v-model="queryParams.disputeResolution"
          placeholder="请输入争议解决方式"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="银行流水号" prop="bankSerialNumber">
        <el-input
          v-model="queryParams.bankSerialNumber"
          placeholder="请输入银行流水号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="业务员姓名" prop="salesman">
        <el-input
          v-model="queryParams.salesman"
          placeholder="请输入业务员姓名"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="保险截止时间">
        <el-date-picker
          v-model="daterangePolicyEndTime"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['business:policy:add']"
        >新增
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['business:policy:edit']"
        >修改
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['business:policy:remove']"
        >删除
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['business:policy:export']"
        >导出
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="info"
          plain
          icon="el-icon-position"
          size="mini"
          @click="handleImport"
          v-hasPermi="['business:policy:add']"
        >导入
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="policyList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="保险品牌" align="center" prop="policyBrand" min-width="50">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.hki_insurance_brand" :value="scope.row.policyBrand"/>
        </template>
      </el-table-column>
      <el-table-column label="保险类型" align="center" prop="policyType" min-width="50">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.hki_insurance_type" :value="scope.row.policyType"/>
        </template>
      </el-table-column>
      <el-table-column label="保险单号" align="center" prop="policyNumber"/>
      <el-table-column label="投保人姓名" align="center" prop="policyName"/>
      <el-table-column label="被保险人姓名" align="center" prop="insuredName"/>
      <el-table-column label="车牌号" align="center" prop="plateNumber"/>
      <el-table-column label="车架号" align="center" prop="frameNumber"/>
      <el-table-column label="保险开始时间" align="center" prop="policyStartTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.policyStartTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="保险截止时间" align="center" prop="policyEndTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.policyEndTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="保险费用(合计)" align="center" prop="insuranceFee"/>
      <el-table-column label="保单文件" align="center" prop="policyResource">
        <template slot-scope="scope">
          <el-button :type="scope.row.policyResource === null ? 'fail': 'primary'" @click="downloadPolicy(scope.row.policyResource)">
            {{ scope.row.policyResource === null ? '空': '下载'}}
          </el-button>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['business:policy:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['business:policy:remove']"
          >删除
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改保单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="150px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="保险品牌" prop="policyBrand">
              <el-select v-model="form.policyBrand" placeholder="请选择保险品牌">
                <el-option
                  v-for="dict in dict.type.hki_insurance_brand"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="保险类型" prop="policyType">
              <el-select v-model="form.policyType" placeholder="请选择保险类型">
                <el-option
                  v-for="dict in dict.type.hki_insurance_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="保险单号" prop="policyNumber">
              <el-input v-model="form.policyNumber" placeholder="请输入保险单号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="投保人姓名" prop="policyName">
              <el-input v-model="form.policyName" placeholder="请输入投保人姓名"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="投保人证件类型" prop="policyLicenceType">
              <el-select v-model="form.policyLicenceType" placeholder="请选择投保人证件类型">
                <el-option
                  v-for="dict in dict.type.hki_licence_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="投保人证件号码" prop="policyLicence">
              <el-input v-model="form.policyLicence" placeholder="请输入投保人证件号码"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="投保人手机号码" prop="policyPhone">
              <el-input v-model="form.policyPhone" placeholder="请输入投保人手机号码"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="被保险人姓名" prop="insuredName">
              <el-input v-model="form.insuredName" placeholder="请输入被保险人姓名"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="被保险人地址" prop="insuredAddress">
              <el-input v-model="form.insuredAddress" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="被保险人联系人" prop="insuredContract">
              <el-input v-model="form.insuredContract" placeholder="请输入被保险人联系人"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="被保险人联系人电话" prop="insuredContractPhone">
              <el-input v-model="form.insuredContractPhone" placeholder="请输入被保险人联系人电话"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="被保险人证件类型" prop="insuredLicenceType">
              <el-select v-model="form.insuredLicenceType" placeholder="请选择被保险人证件类型">
                <el-option
                  v-for="dict in dict.type.hki_licence_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="被保险人证件号码" prop="insuredLicence">
              <el-input v-model="form.insuredLicence" placeholder="请输入被保险人证件号码"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="方案名称" prop="schemeName">
              <el-input v-model="form.schemeName" placeholder="请输入方案名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="购买份数" prop="buyCopies">
              <el-input v-model="form.buyCopies" placeholder="请输入购买份数"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="厂牌型号" prop="brandModel">
              <el-input v-model="form.brandModel" placeholder="请输入厂牌型号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="车牌号" prop="plateNumber">
              <el-input v-model="form.plateNumber" placeholder="请输入车牌号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="车架号" prop="frameNumber">
              <el-input v-model="form.frameNumber" placeholder="请输入车架号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="发动机号" prop="engineNumber">
              <el-input v-model="form.engineNumber" placeholder="请输入发动机号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="核定座位数" prop="seatsNumber">
              <el-input v-model="form.seatsNumber" placeholder="请输入核定座位数"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="核定载质量" prop="loadQuality">
              <el-input v-model="form.loadQuality" placeholder="请输入核定载质量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="排量" prop="displacement">
              <el-input v-model="form.displacement" placeholder="请输入排量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="功率" prop="power">
              <el-input v-model="form.power" placeholder="请输入功率"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="行驶证车主" prop="drivingLicenseOwner">
              <el-input v-model="form.drivingLicenseOwner" placeholder="请输入行驶证车主"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="初次登记日期" prop="registrationDate">
              <el-date-picker clearable
                              v-model="form.registrationDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择初次登记日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="车辆使用性质" prop="vehicleUsageNature">
              <el-input v-model="form.vehicleUsageNature" placeholder="请输入车辆使用性质"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="所属性质" prop="properties">
              <el-input v-model="form.properties" placeholder="请输入所属性质"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="机动车种类" prop="motorVehicleType">
              <el-input v-model="form.motorVehicleType" placeholder="请输入机动车种类"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="行驶区域" prop="driveArea">
              <el-input v-model="form.driveArea" placeholder="请输入行驶区域"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="新车购置价" prop="newCarPurchasePrice">
              <el-input v-model="form.newCarPurchasePrice" placeholder="请输入新车购置价"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="驾驶员一姓名" prop="driver1">
              <el-input v-model="form.driver1" placeholder="请输入驾驶员一姓名"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="驾驶员一驾驶证号" prop="driver1Licence">
              <el-input v-model="form.driver1Licence" placeholder="请输入驾驶员一驾驶证号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="驾驶人一初次领取驾驶证时间" prop="driver1RegisterDate">
              <el-date-picker clearable
                              v-model="form.driver1RegisterDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择驾驶人一初次领取驾驶证时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="驾驶人一准架车型" prop="driver1AllowType">
              <el-input v-model="form.driver1AllowType" placeholder="请输入驾驶人一准架车型"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="驾驶人一性别" prop="driver1Gender">
              <el-input v-model="form.driver1Gender" placeholder="请输入驾驶人一性别"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="驾驶人一出生年月" prop="driver1Birthday">
              <el-date-picker clearable
                              v-model="form.driver1Birthday"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择驾驶人一出生年月">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="驾驶员二姓名" prop="driver2">
              <el-input v-model="form.driver2" placeholder="请输入驾驶员二姓名"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="驾驶员二驾驶证号" prop="driver2Licence">
              <el-input v-model="form.driver2Licence" placeholder="请输入驾驶员二驾驶证号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="驾驶人二初次领取驾驶证时间" prop="driver2RegisterDate">
              <el-date-picker clearable
                              v-model="form.driver2RegisterDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择驾驶人二初次领取驾驶证时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="驾驶人二准架车型" prop="driver2AllowType">
              <el-input v-model="form.driver2AllowType" placeholder="请输入驾驶人二准架车型"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="驾驶人二性别" prop="driver2Gender">
              <el-input v-model="form.driver2Gender" placeholder="请输入驾驶人二性别"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="驾驶人二出生年月" prop="driver2Birthday">
              <el-date-picker clearable
                              v-model="form.driver2Birthday"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择驾驶人二出生年月">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="是否有社保" prop="socialSecurity">
              <el-input v-model="form.socialSecurity" placeholder="请输入是否有社保"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="受益人类型" prop="beneficiaryType">
              <el-input v-model="form.beneficiaryType" placeholder="请输入受益人类型"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="保险开始时间" prop="policyStartTime">
              <el-date-picker clearable
                              v-model="form.policyStartTime"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择保险开始时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="保险截止时间" prop="policyEndTime">
              <el-date-picker clearable
                              v-model="form.policyEndTime"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择保险截止时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="绝对免赔额" prop="absoluteDeductible">
              <el-input v-model="form.absoluteDeductible" placeholder="请输入绝对免赔额"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="保险费用(合计)" prop="insuranceFee">
              <el-input v-model="form.insuranceFee" placeholder="请输入保险费用(合计)"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="税额" prop="tax">
              <el-input v-model="form.tax" placeholder="请输入税额"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="救助基金(1.0%)" prop="reliefFund">
              <el-input v-model="form.reliefFund" placeholder="请输入救助基金(1.0%)"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="争议解决方式" prop="disputeResolution">
              <el-input v-model="form.disputeResolution" placeholder="请输入争议解决方式"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="收费确认时间" prop="chargeConfirmTime">
              <el-date-picker clearable
                              v-model="form.chargeConfirmTime"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择收费确认时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="保单生成时间/投保确认时间" prop="insuranceTime">
              <el-date-picker clearable
                              v-model="form.insuranceTime"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择保单生成时间/投保确认时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="保单打印时间" prop="policyPrintingTime">
              <el-date-picker clearable
                              v-model="form.policyPrintingTime"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择保单打印时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="银行流水号" prop="bankSerialNumber">
              <el-input v-model="form.bankSerialNumber" placeholder="请输入银行流水号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="业务员姓名" prop="salesman">
              <el-input v-model="form.salesman" placeholder="请输入业务员姓名"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="业务员执业证编码" prop="salesmanLicence">
              <el-input v-model="form.salesmanLicence" placeholder="请输入业务员执业证编码"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="中介机构名称/代理人/签单公司名称" prop="signCompany">
              <el-input v-model="form.signCompany" placeholder="请输入中介机构名称/代理人/签单公司名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="公司邮编" prop="signCompanyPostCode">
              <el-input v-model="form.signCompanyPostCode" placeholder="请输入公司邮编"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="公司电话/服务电话" prop="signCompanyTel">
              <el-input v-model="form.signCompanyTel" placeholder="请输入公司电话/服务电话"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="签单公司地址" prop="signCompanyAddress">
              <el-input v-model="form.signCompanyAddress" placeholder="请输入签单公司地址"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="核保人员" prop="confirmName">
              <el-input v-model="form.confirmName" placeholder="请输入核保人员"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="核保时间" prop="confirmDate">
              <el-date-picker clearable
                              v-model="form.confirmDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择核保时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="制单人员" prop="billName">
              <el-input v-model="form.billName" placeholder="请输入制单人员"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="制单时间" prop="billDate">
              <el-date-picker clearable
                              v-model="form.billDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择制单时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="经办人员" prop="handleName">
              <el-input v-model="form.handleName" placeholder="请输入经办人员"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="签单日期" prop="signDate">
              <el-date-picker clearable
                              v-model="form.signDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择签单日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="整备质量" prop="curbWeight">
              <el-input v-model="form.curbWeight" placeholder="请输入整备质量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="纳税人识别号" prop="taxNumber">
              <el-input v-model="form.taxNumber" placeholder="请输入纳税人识别号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="当年应缴" prop="payableCurrent">
              <el-input v-model="form.payableCurrent" placeholder="请输入当年应缴"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="往年补缴" prop="payablePass">
              <el-input v-model="form.payablePass" placeholder="请输入往年补缴"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="滞纳金" prop="latePayment">
              <el-input v-model="form.latePayment" placeholder="请输入滞纳金"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="车船税代缴合计" prop="travelTax">
              <el-input v-model="form.travelTax" placeholder="请输入车船税代缴合计"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="完税证明号(减免税证明号)" prop="taxCertificate">
              <el-input v-model="form.taxCertificate" placeholder="请输入完税证明号(减免税证明号)"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="开具税务机关" prop="taxAuthorities">
              <el-input v-model="form.taxAuthorities" placeholder="请输入开具税务机关"/>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <el-dialog title="PDF导入" :visible.sync="importInfo.open" width="30vw" append-to-body>
      <el-form :model="importInfo" ref="importInfo" size="small" :inline="true" v-show="showSearch" label-width="68px">
        <el-row :gutter="20">
          <el-col :span="19">
            <el-form-item label="上传文件" prop="file">
              <file-upload
                multiple="true"
                :limit="10"
                :file-size="10"
                :file-type="['pdf']"
                v-model="importInfo.fileList"
              />
            </el-form-item>
          </el-col>
          <el-col :span="1.5">
            <el-form-item>
              <el-button type="primary" @click="uploadPdf">导入</el-button>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-dialog>
  </div>
</template>

<script>
import {addPolicy, delPolicy, getPolicy, importPolicy, listPolicy, updatePolicy} from "@/api/business/policy";

export default {
  name: "Policy",
  dicts: ['hki_insurance_brand', 'hki_licence_type', 'hki_insurance_type'],
  data() {
    return {
      importInfo: {
        open: false,
        policyBrand: null,
        policyType: null,
        fileList: '',
      },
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
      // 保单表格数据
      policyList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      daterangePolicyEndTime: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        policyBrand: null,
        policyType: null,
        policyNumber: null,
        policyName: null,
        policyLicenceType: null,
        policyLicence: null,
        policyPhone: null,
        insuredName: null,
        insuredAddress: null,
        insuredContract: null,
        insuredContractPhone: null,
        insuredLicenceType: null,
        insuredLicence: null,
        schemeName: null,
        buyCopies: null,
        brandModel: null,
        plateNumber: null,
        frameNumber: null,
        engineNumber: null,
        seatsNumber: null,
        loadQuality: null,
        displacement: null,
        power: null,
        drivingLicenseOwner: null,
        registrationDate: null,
        vehicleUsageNature: null,
        properties: null,
        motorVehicleType: null,
        driveArea: null,
        newCarPurchasePrice: null,
        driver1: null,
        driver1Licence: null,
        driver1RegisterDate: null,
        driver1AllowType: null,
        driver1Gender: null,
        driver1Birthday: null,
        driver2: null,
        driver2Licence: null,
        driver2RegisterDate: null,
        driver2AllowType: null,
        driver2Gender: null,
        driver2Birthday: null,
        socialSecurity: null,
        beneficiaryType: null,
        policyStartTime: null,
        policyEndTime: null,
        absoluteDeductible: null,
        insuranceFee: null,
        tax: null,
        reliefFund: null,
        disputeResolution: null,
        chargeConfirmTime: null,
        insuranceTime: null,
        policyPrintingTime: null,
        bankSerialNumber: null,
        salesman: null,
        salesmanLicence: null,
        signCompany: null,
        signCompanyPostCode: null,
        signCompanyTel: null,
        signCompanyAddress: null,
        confirmName: null,
        confirmDate: null,
        billName: null,
        billDate: null,
        handleName: null,
        signDate: null,
        curbWeight: null,
        taxNumber: null,
        payableCurrent: null,
        payablePass: null,
        latePayment: null,
        travelTax: null,
        taxCertificate: null,
        taxAuthorities: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {}
    };
  },
  created() {
    this.getList();
  },
  methods: {
    downloadPolicy(policyResource) {
      if (policyResource === undefined || policyResource === null || policyResource === '') {
        this.$modal.msgError("当前保单文件为空");
        return
      }
      this.$download.resource(policyResource);
    },
    /** 查询保单列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.daterangePolicyEndTime && '' != this.daterangePolicyEndTime) {
        this.queryParams.params["beginPolicyEndTime"] = this.daterangePolicyEndTime[0];
        this.queryParams.params["endPolicyEndTime"] = this.daterangePolicyEndTime[1];
      }
      listPolicy(this.queryParams).then(response => {
        this.policyList = response.rows;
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
        policyId: null,
        policyBrand: null,
        policyType: null,
        policyNumber: null,
        policyName: null,
        policyLicenceType: null,
        policyLicence: null,
        policyPhone: null,
        insuredName: null,
        insuredAddress: null,
        insuredContract: null,
        insuredContractPhone: null,
        insuredLicenceType: null,
        insuredLicence: null,
        schemeName: null,
        buyCopies: null,
        brandModel: null,
        plateNumber: null,
        frameNumber: null,
        engineNumber: null,
        seatsNumber: null,
        loadQuality: null,
        displacement: null,
        power: null,
        drivingLicenseOwner: null,
        registrationDate: null,
        vehicleUsageNature: null,
        properties: null,
        motorVehicleType: null,
        driveArea: null,
        newCarPurchasePrice: null,
        driver1: null,
        driver1Licence: null,
        driver1RegisterDate: null,
        driver1AllowType: null,
        driver1Gender: null,
        driver1Birthday: null,
        driver2: null,
        driver2Licence: null,
        driver2RegisterDate: null,
        driver2AllowType: null,
        driver2Gender: null,
        driver2Birthday: null,
        socialSecurity: null,
        beneficiaryType: null,
        policyStartTime: null,
        policyEndTime: null,
        absoluteDeductible: null,
        insuranceFee: null,
        tax: null,
        reliefFund: null,
        disputeResolution: null,
        chargeConfirmTime: null,
        insuranceTime: null,
        policyPrintingTime: null,
        bankSerialNumber: null,
        salesman: null,
        salesmanLicence: null,
        signCompany: null,
        signCompanyPostCode: null,
        signCompanyTel: null,
        signCompanyAddress: null,
        confirmName: null,
        confirmDate: null,
        billName: null,
        billDate: null,
        handleName: null,
        signDate: null,
        curbWeight: null,
        taxNumber: null,
        payableCurrent: null,
        payablePass: null,
        latePayment: null,
        travelTax: null,
        taxCertificate: null,
        taxAuthorities: null,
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
      this.daterangePolicyEndTime = [];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.policyId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加保单";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const policyId = row.policyId || this.ids
      getPolicy(policyId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改保单";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.policyId != null) {
            updatePolicy(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addPolicy(this.form).then(response => {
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
      const policyIds = row.policyId || this.ids;
      this.$modal.confirm('是否确认删除保单编号为"' + policyIds + '"的数据项？').then(function () {
        return delPolicy(policyIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/policy/export', {
        ...this.queryParams
      }, `policy_${new Date().getTime()}.xlsx`)
    },
    /** 导入pdf **/
    handleImport() {
      this.importInfo.fileList = '';
      this.importInfo.open = true;
    },
    /** pdf 文件上传 **/
    uploadPdf() {
      console.log(this.importInfo)
      importPolicy(this.importInfo).then(res => {
        if (res.code === 200) {
          this.$modal.msgSuccess("导入成功");
          this.importInfo.open = false;
          this.getList();
        } else {
          this.$modal.msgError("导入失败,请联系系统管理员");
        }
      })
    }
  }
};
</script>
