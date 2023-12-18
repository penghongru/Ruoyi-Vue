<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="100px">
      <el-form-item label="编号" prop="packageNum">
        <el-input
          v-model="queryParams.packageNum"
          placeholder="请输入集装箱编号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="父箱" prop="parentPackageId">
        <ship-package-select v-model="queryParams.parentPackageId"/>
      </el-form-item>
      <el-form-item label="商品" prop="productId">
        <product-select v-model="queryParams.productId"/>
      </el-form-item>
      <el-form-item label="装箱点类型" prop="packagePlaceType">
        <el-select v-model="queryParams.packagePlaceType" placeholder="请选择装箱点类型" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_transport_panel_destination_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item v-if="queryParams.packagePlaceType === '港口'" label="装箱港口" prop="packagePortId">
        <port-select v-model="queryParams.packagePortId"/>
      </el-form-item>
      <el-form-item v-if="queryParams.packagePlaceType === '仓库'" label="装箱仓库" prop="packageStorageId">
        <store-unit-select v-model="queryParams.packageStorageId"/>
      </el-form-item>
      <el-form-item label="商船预定" prop="shipOrderId" v-if="!dialog">
        <ship-order-select v-model="queryParams.shipOrderId"/>
      </el-form-item>
      <el-form-item label="车队" prop="fleetId">
        <fleet-select v-model="queryParams.fleetId"/>
      </el-form-item>
      <el-form-item label="集装箱状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择集装箱状态" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_package_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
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
          v-hasPermi="['transport:ship_package:add']"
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
          v-hasPermi="['transport:ship_package:edit']"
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
          v-hasPermi="['transport:ship_package:remove']"
        >删除
        </el-button>
      </el-col>
      <el-col :span="1.5" v-if="false">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['transport:ship_package:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="ship_packageList" @row-click="handleInfoDisplay" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="编号" align="center" prop="packageNum"/>
      <el-table-column label="父箱" align="center" prop="parentPackageInfo.packageNum">

        <template slot-scope="scope">
          {{ scope.row.parentPackageInfo !== null ? scope.row.parentPackageInfo.packageNum : '无' }}
        </template>
      </el-table-column>
      <el-table-column label="子箱" align="center" prop="packageNum">
        <template slot-scope="scope">
          <el-button type="primary">
            {{
              scope.row.childPackageList !== null && scope.row.childPackageList.length > 0 ? scope.row.childPackageList.length : 0
            }}
          </el-button>
        </template>
      </el-table-column>
      <el-table-column label="商品" align="center" prop="productInfo.name"/>
      <el-table-column label="商品数量" align="center" prop="productCount"/>
      <el-table-column label="天气" align="center" prop="weather"/>
      <el-table-column label="启运港" align="center" prop="shipOrderInfo.startPortInfo.name"/>
      <el-table-column label="目的港" align="center" prop="shipOrderInfo.targetPortInfo.name"/>
      <el-table-column label="装箱日期" align="center" prop="packageDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.packageDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="装箱地点" align="center" prop="packagePortId">
        <template slot-scope="scope">
          <div v-if="scope.row.packagePlaceType === '港口'">
            {{ scope.row.packagePortInfo.name }}
          </div>
          <div v-if="scope.row.packagePlaceType === '仓库'">
            {{ scope.row.packageStoreUnitInfo.name }}
          </div>
        </template>
      </el-table-column>
      <el-table-column label="商船航次" align="center" prop="shipOrderInfo.shipNum"/>
      <el-table-column label="车队" align="center" prop="fleetInfo.name"/>
      <el-table-column label="集装箱状态" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_package_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark"/>
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改集装箱对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="60vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="120px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="集装箱编号" prop="packageNum">
              <el-input v-model="form.packageNum" placeholder="请输入集装箱编号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="天气" prop="weather">
              <el-input v-model="form.weather" placeholder="请输入天气"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="商品" prop="productId">
              <product-select v-model="form.productId"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="商品数量" prop="productCount">
              <el-input v-model="form.productCount" placeholder="请输入商品数量" type="number"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="装箱点类型" prop="packagePlaceType">
              <el-select v-model="form.packagePlaceType" placeholder="请选择装箱点类型">
                <el-option
                  v-for="dict in dict.type.jiayuhua_transport_panel_destination_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col v-if="form.packagePlaceType === '港口'" :span="6">
            <el-form-item label="装箱港口" prop="packagePortId">
              <port-select v-model="form.packagePortId"/>
            </el-form-item>
          </el-col>
          <el-col v-if="form.packagePlaceType === '仓库'" :span="6">
            <el-form-item label="装箱仓库" prop="packageStorageId">
              <store-unit-select v-model="form.packageStorageId"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="装箱日期" prop="packageDate">
              <el-date-picker clearable
                              v-model="form.packageDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择装箱日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="装箱负责人" prop="packagePrincipal">
              <user-select v-model="form.packagePrincipal"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="装箱地点" prop="packagePlace">
              <el-input v-model="form.packagePlace" placeholder="请输入装箱地点"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="商船预定" prop="shipOrderId">
              <ship-order-select v-model="form.shipOrderId" :disable="dialog"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="车队" prop="fleetId">
              <fleet-select v-model="form.fleetId"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="集装箱状态" prop="status">
              <el-select v-model="form.status" placeholder="请选择集装箱状态">
                <el-option
                  v-for="dict in dict.type.jiayuhua_package_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-divider>过磅信息</el-divider>
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="港磅编号" prop="portPoundNum">
              <el-input v-model="form.portPoundNum" placeholder="请输入港磅编号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="港磅称重日期" prop="portPoundDate">
              <el-date-picker clearable
                              v-model="form.portPoundDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择港磅称重日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="港磅重量" prop="portPoundWeight">
              <el-input v-model="form.portPoundWeight" placeholder="请输入港磅重量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="港磅负责人" prop="portPoundPrincipal">
              <user-select v-model="form.portPoundPrincipal"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="库磅重量" prop="storePoundWeight">
              <el-input v-model="form.storePoundWeight" placeholder="请输入库磅重量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="库磅负责人" prop="storePoundPrincipal">
              <user-select v-model="form.storePoundPrincipal"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-divider>质检信息</el-divider>
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="质检日期" prop="inspectionDate">
              <el-date-picker clearable
                              v-model="form.inspectionDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择质检日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="车号" prop="carNum">
              <el-input
                v-model="form.carNum"
                placeholder="请输入车号"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="封号" prop="sealNum">
              <el-input
                v-model="form.sealNum"
                placeholder="请输入封号"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="进港小号" prop="inboundTrumpet">
              <el-input
                v-model="form.inboundTrumpet"
                placeholder="请输入进港小号"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="箱量" prop="packageCount">
              <el-input
                v-model="form.packageCount"
                placeholder="请输入箱量"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="箱重" prop="volume">
              <el-input
                v-model="form.volume"
                placeholder="请输入箱重"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="水分%" prop="moisture">
              <el-input
                v-model="form.moisture"
                placeholder="请输入水分%"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="容重" prop="weight">
              <el-input
                v-model="form.weight"
                placeholder="请输入容重"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="霉变与坏死粒%" prop="rotten">
              <el-input
                v-model="form.rotten"
                placeholder="请输入霉变与坏死粒%"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="其他粮质情况" prop="extQuality">
              <el-input
                v-model="form.extQuality"
                placeholder="请输入其他粮质情况"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="产地" prop="origin">
              <el-input
                v-model="form.origin"
                placeholder="请输入产地"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="是否粘贴" prop="stick">
              <el-select v-model="form.stick" placeholder="请选择是否粘贴">
                <el-option
                  v-for="dict in dict.type.jiayuhua_yes_no"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="是否打发泡" prop="foamFill">
              <el-select v-model="form.foamFill" placeholder="请选择是否打发泡">
                <el-option
                  v-for="dict in dict.type.jiayuhua_yes_no"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="是否投药" prop="medicPut">
              <el-select v-model="form.medicPut" placeholder="请选择是否投药">
                <el-option
                  v-for="dict in dict.type.jiayuhua_yes_no"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="呕吐毒素检测" prop="vomit">
              <el-input
                v-model="form.vomit"
                placeholder="请输入呕吐毒素检测"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="赤霉毒素检测" prop="gibberella">
              <el-input
                v-model="form.gibberella"
                placeholder="请输入赤霉毒素检测"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
        </el-row>
        <el-divider>卸船信息</el-divider>
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="卸船日期" prop="unloadDate">
              <el-date-picker clearable
                              v-model="form.unloadDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择卸船日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="免堆期" prop="freeDay">
              <el-input
                v-model="form.freeDay"
                placeholder="请输入免堆期"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="卸船负责人" prop="unloadPrincipal">
              <user-select v-model="form.unloadPrincipal"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-divider>费用信息</el-divider>
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="海运费" prop="seaTransportFee">
              <el-input
                v-model="form.seaTransportFee"
                placeholder="请输入海运费"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="汽运费" prop="truckTransportFee">
              <el-input
                v-model="form.truckTransportFee"
                placeholder="请输入汽运费"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="港杂费" prop="portChargeFee">
              <el-input
                v-model="form.portChargeFee"
                placeholder="请输入港杂费"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="打单费" prop="orderFee">
              <el-input
                v-model="form.orderFee"
                placeholder="请输入打单费"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="开票费" prop="billFee">
              <el-input
                v-model="form.billFee"
                placeholder="请输入开票费"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="利息" prop="interest">
              <el-input
                v-model="form.interest"
                placeholder="请输入利息"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="租金" prop="rent">
              <el-input
                v-model="form.rent"
                placeholder="请输入租金"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="过磅费" prop="outPoundFee">
              <el-input
                v-model="form.outPoundFee"
                placeholder="请输入过磅费"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="仓储费" prop="storeFee">
              <el-input
                v-model="form.storeFee"
                placeholder="请输入仓储费"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="铁路运输费" prop="railTransportFee">
              <el-input
                v-model="form.railTransportFee"
                placeholder="请输入铁路运输费"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="保险费" prop="insuranceFee">
              <el-input
                v-model="form.insuranceFee"
                placeholder="请输入保险费"
                clearable
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
        </el-row>
        <el-divider>备注信息</el-divider>
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" placeholder="请输入备注" type="textarea"/>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <!-- 集装箱异常对话框 -->
    <el-dialog :title="shipPackageException.title" :visible.sync="shipPackageException.open" width="60vw"
               append-to-body>
      <div style="width: 100%;height: 100%">
        <ship-package-exception-table v-model="shipPackageException.shipPackageId" :dialog="true"/>
      </div>
    </el-dialog>
    <!-- 集装箱信息对话框 -->
    <el-dialog :title="infoDisplay.title" :visible.sync="infoDisplay.open" width="60vw"
               append-to-body>
      <div class="app-container">
        <el-steps :space="200" :active="getActiveStatus(form)" finish-status="success" align-center>
          <template v-for="status in dict.type.jiayuhua_package_status">
            <el-step :title="status.label"/>
          </template>
        </el-steps>
      </div>
      <el-descriptions style="margin-top: 20px" title="集装箱信息" :column="4"  border>
        <template slot="extra">
          <el-button type="primary" size="small" @click="handleShipPackageException(form)">异常</el-button>
          <el-button type="primary" size="small" @click="handleUpdate(form)">修改</el-button>
          <el-button type="primary" size="small" @click="handleDelete(form)">删除</el-button>
        </template>
        <el-descriptions-item label="集装箱编号">
          {{ form.packageNum }}
        </el-descriptions-item>
        <el-descriptions-item label="天气">
          {{ form.weather }}
        </el-descriptions-item>
        <el-descriptions-item label="商品">
          {{ form.productId }}
        </el-descriptions-item>
        <el-descriptions-item label="商品数量">
          {{ form.productCount }}
        </el-descriptions-item>
        <el-descriptions-item label="装箱点类型">
          {{ form.packagePlaceType }}
        </el-descriptions-item>
        <el-descriptions-item label="装箱点类型">
          {{ form.packagePlaceType }}
        </el-descriptions-item>
        <el-descriptions-item label="装箱港口"  v-if="form.packagePlaceType === '港口'">
          {{ form.packagePortInfo === undefined ? '' :  form.packagePortInfo.name }}
        </el-descriptions-item>
        <el-descriptions-item label="装箱仓库"  v-if="form.packagePlaceType === '仓库'">
          {{ form.packageStoreUnitInfo === undefined ? '' :  form.packageStoreUnitInfo.name }}
        </el-descriptions-item>
        <el-descriptions-item label="装箱日期">
          {{parseTime(form.packageDate, '{y}-{m}-{d}')}}
        </el-descriptions-item>
        <el-descriptions-item label="装箱负责人">
          {{ form.packagePrincipalInfo === undefined ? '' : form.packagePrincipalInfo.userName}}
        </el-descriptions-item>
        <el-descriptions-item label="集装箱状态">
        </el-descriptions-item>
        <el-descriptions-item label="商船预定">
          {{form.shipOrderInfo === undefined ? '' :  form.shipOrderInfo.shipNum}}
        </el-descriptions-item>
        <el-descriptions-item label="车队">
          {{form.fleetInfo === undefined ? '' :  form.fleetInfo.name}}
        </el-descriptions-item>
        <el-descriptions-item label="装箱地点">
          {{ form.packagePlace}}
        </el-descriptions-item>
        <el-descriptions-item label="备注">
          {{ form.remark}}
        </el-descriptions-item>
      </el-descriptions>

      <el-descriptions style="margin-top: 20px" title="过磅信息" :column="4"  border>
        <el-descriptions-item label="港磅编号">
          {{ form.portPoundNum}}
        </el-descriptions-item>
        <el-descriptions-item label="港磅称重日期">
          {{ parseTime(form.portPoundDate, '{y}-{m}-{d}')}}
        </el-descriptions-item>
        <el-descriptions-item label="港磅重量">
          {{ form.portPoundWeight}}
        </el-descriptions-item>
        <el-descriptions-item label="港磅负责人">
          {{ form.portPoundPrincipalInfo === undefined ? '' : form.portPoundPrincipalInfo.userName}}
        </el-descriptions-item>
        <el-descriptions-item label="库磅重量">
          {{ form.storePoundWeight}}
        </el-descriptions-item>
        <el-descriptions-item label="库磅负责人">
          {{ form.storePoundPrincipalInfo === undefined ? '' : form.storePoundPrincipalInfo.userName}}
        </el-descriptions-item>
      </el-descriptions>
      <el-descriptions style="margin-top: 20px" title="质检信息" :column="4"  border>
        <el-descriptions-item label="质检日期">
          {{ parseTime(form.inspectionDate, '{y}-{m}-{d}')}}
        </el-descriptions-item>
        <el-descriptions-item label="车号">
          {{ form.carNum}}
        </el-descriptions-item>
        <el-descriptions-item label="封号">
          {{ form.sealNum}}
        </el-descriptions-item>
        <el-descriptions-item label="进港小号">
          {{ form.inboundTrumpet}}
        </el-descriptions-item>
        <el-descriptions-item label="箱量">
          {{ form.packageCount}}
        </el-descriptions-item>
        <el-descriptions-item label="箱重">
          {{ form.volume}}
        </el-descriptions-item>
        <el-descriptions-item label="水分%">
          {{ form.moisture}}
        </el-descriptions-item>
        <el-descriptions-item label="容重">
          {{ form.weight}}
        </el-descriptions-item>
        <el-descriptions-item label="霉变与坏死粒%">
          {{ form.rotten}}
        </el-descriptions-item>
        <el-descriptions-item label="其他粮质情况">
          {{ form.extQuality}}
        </el-descriptions-item>
        <el-descriptions-item label="产地">
          {{ form.origin}}
        </el-descriptions-item>
        <el-descriptions-item label="是否粘贴">
          {{ form.stick}}
        </el-descriptions-item>
        <el-descriptions-item label="是否打发泡">
          {{ form.foamFill}}
        </el-descriptions-item>
        <el-descriptions-item label="是否投药">
          {{ form.medicPut}}
        </el-descriptions-item>
        <el-descriptions-item label="呕吐毒素检测">
          {{ form.vomit}}
        </el-descriptions-item>
        <el-descriptions-item label="赤霉毒素检测">
          {{ form.gibberella}}
        </el-descriptions-item>
      </el-descriptions>
      <el-descriptions style="margin-top: 20px" title="卸船信息" :column="3"  border>
        <el-descriptions-item label="卸船日期">
          {{ parseTime(form.unloadDate, '{y}-{m}-{d}')}}
        </el-descriptions-item>
        <el-descriptions-item label="免堆期">
          {{ form.freeDay}}
        </el-descriptions-item>
        <el-descriptions-item label="卸船负责人">
          {{ form.unLoadPrincipalInfo === undefined ? '' : form.unLoadPrincipalInfo.userName}}
        </el-descriptions-item>
      </el-descriptions>
      <el-descriptions style="margin-top: 20px" title="费用信息" :column="4"  border>
        <el-descriptions-item label="海运费">
          {{ form.seaTransportFee}}
        </el-descriptions-item>
        <el-descriptions-item label="汽运费">
          {{ form.truckTransportFee}}
        </el-descriptions-item>
        <el-descriptions-item label="港杂费">
          {{ form.portChargeFee}}
        </el-descriptions-item>
        <el-descriptions-item label="打单费">
          {{ form.orderFee}}
        </el-descriptions-item>
        <el-descriptions-item label="开票费">
          {{ form.billFee}}
        </el-descriptions-item>
        <el-descriptions-item label="利息">
          {{ form.interest}}
        </el-descriptions-item>
        <el-descriptions-item label="租金">
          {{ form.rent}}
        </el-descriptions-item>
        <el-descriptions-item label="过磅费">
          {{ form.outPoundFee}}
        </el-descriptions-item>
        <el-descriptions-item label="仓储费">
          {{ form.storeFee}}
        </el-descriptions-item>
        <el-descriptions-item label="铁路运输费">
          {{ form.railTransportFee}}
        </el-descriptions-item>
        <el-descriptions-item label="保险费">
          {{ form.insuranceFee}}
        </el-descriptions-item>
      </el-descriptions>
    </el-dialog>

  </div>
</template>

<script>
import {
  listShip_package,
  getShip_package,
  delShip_package,
  addShip_package,
  updateShip_package
} from "@/api/transport/ship_package";
import ProductSelect from "@/components/Product/ProductSelect.vue";
import PortSelect from "@/components/port/PortSelect.vue";
import StoreUnitSelect from "@/components/StoreUnit/StoreUnitSelect.vue";
import ShipOrderSelect from "@/components/ShipOrder/ShipOrderSelect.vue";
import FleetSelect from "@/components/Fleet/FleetSelect.vue";
import ShipPackageInspectionTable from "@/components/ShipPackageInspection/ShipPackageInspectionTable.vue";
import ShipPackageExceptionTable from "@/components/ShipPackageException/ShipPackageExceptionTable.vue";
import ShipUnloadTable from "@/components/ShipUnload/ShipUnloadTable.vue";
import ShipPackageSelect from "@/components/ShipPackage/ShipPackageSelect.vue";
import ShipPackageFeeTable from "@/components/ShipPackageFee/ShipPackageFeeTable.vue";
import UserSelect from "@/components/SysUser/UserSelect.vue";
import {parseTime} from "../../utils/ruoyi";

export default {
  props: {
    value: {
      type: Number
    },
    dialog: {
      type: Boolean,
      default: false,
    }
  },
  components: {
    UserSelect,
    ShipPackageFeeTable,
    ShipPackageSelect,
    ShipUnloadTable,
    ShipPackageExceptionTable,
    ShipPackageInspectionTable,
    FleetSelect, ShipOrderSelect, StoreUnitSelect, PortSelect, ProductSelect
  },
  dicts: ['jiayuhua_package_status', 'jiayuhua_transport_panel_destination_type','jiayuhua_yes_no'],
  data() {
    return {
      infoDisplay:{
        open: false,
        title: '',
      },
      shipPackageFee: {
        open: false,
        shipPackageId: '',
        title: '',
      },
      shipPackageInspection: {
        open: false,
        shipPackageId: '',
        title: '',
      },
      shipPackageException: {
        open: false,
        shipPackageId: '',
        title: '',
      },
      shipPackageUnload: {
        open: false,
        shipPackageId: '',
        title: '',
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
      // 集装箱表格数据
      ship_packageList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        packageNum: null,
        parentPackageId: null,
        productId: null,
        productCount: null,
        weather: null,
        packageDate: null,
        packagePlaceType: null,
        packagePortId: null,
        packageStorageId: null,
        packagePlace: null,
        shipOrderId: null,
        fleetId: null,
        status: null,
        portPoundNum: null,
        portPoundDate: null,
        portPoundWeight: null,
        portPoundPrincipal: null,
        storePoundNum: null,
        storePoundDate: null,
        storePoundWeight: null,
        storePoundPrincipal: null,
        inspectionDate: null,
        carNum: null,
        sealNum: null,
        inboundTrumpet: null,
        packageCount: null,
        volume: null,
        moisture: null,
        weight: null,
        rotten: null,
        extQuality: null,
        qualityType: null,
        origin: null,
        stick: null,
        foamFill: null,
        medicPut: null,
        vomit: null,
        gibberella: null,
        unloadDate: null,
        freeDay: null,
        unloadPrincipal: null,
        seaTransportFee: null,
        truckTransportFee: null,
        portChargeFee: null,
        orderFee: null,
        billFee: null,
        interest: null,
        rent: null,
        outPoundFee: null,
        storeFee: null,
        railTransportFee: null,
        insuranceFee: null,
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
    handleShipPackageException(row) {
      this.shipPackageException.open = true;
      this.shipPackageException.shipPackageId = row.id;
      this.shipPackageException.title = "集装箱异常信息"
    },
    /** 查询集装箱列表 */
    getList() {
      this.loading = true;
      listShip_package(this.queryParams).then(response => {
        this.ship_packageList = response.rows;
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
        packageNum: null,
        parentPackageId: null,
        productId: null,
        productCount: null,
        weather: null,
        packageDate: null,
        packagePlaceType: null,
        packagePortId: null,
        packageStorageId: null,
        packagePlace: null,
        shipOrderId: null,
        fleetId: null,
        status: null,
        portPoundNum: null,
        portPoundDate: null,
        portPoundWeight: null,
        portPoundPrincipal: null,
        storePoundNum: null,
        storePoundDate: null,
        storePoundWeight: null,
        storePoundPrincipal: null,
        inspectionDate: null,
        carNum: null,
        sealNum: null,
        inboundTrumpet: null,
        packageCount: null,
        volume: null,
        moisture: null,
        weight: null,
        rotten: null,
        extQuality: null,
        qualityType: null,
        origin: null,
        stick: null,
        foamFill: null,
        medicPut: null,
        vomit: null,
        gibberella: null,
        unloadDate: null,
        freeDay: null,
        unloadPrincipal: null,
        seaTransportFee: null,
        truckTransportFee: null,
        portChargeFee: null,
        orderFee: null,
        billFee: null,
        interest: null,
        rent: null,
        outPoundFee: null,
        storeFee: null,
        railTransportFee: null,
        insuranceFee: null,
        remark: null,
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
      this.ids = selection.map(item => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加集装箱";
    },
    getActiveStatus(row) {
      return this.dict.type.jiayuhua_package_status.map(item => item.value).indexOf(row.status);
    },
    /** 修改按钮操作 */
    handleInfoDisplay(row) {
      this.reset();
      const id = row.id || this.ids
      getShip_package(id).then(response => {
        this.form = response.data;
        console.log(this.form)
        this.infoDisplay.open = true;
        this.infoDisplay.title = "";
      });
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getShip_package(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改集装箱";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateShip_package(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addShip_package(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除集装箱编号为"' + ids + '"的数据项？').then(function () {
        return delShip_package(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('transport/ship_package/export', {
        ...this.queryParams
      }, `ship_package_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
