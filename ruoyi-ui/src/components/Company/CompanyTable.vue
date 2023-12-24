<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="120px">
      <el-form-item label="名称" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="请输入名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="我司负责人" prop="principal">
        <user-select v-model="queryParams.principal"/>
      </el-form-item>

      <template v-if="type === '运输车队'">
        <el-form-item label="归属" prop="belong">
          <el-select v-model="queryParams.belong" placeholder="请选择归属" clearable>
            <el-option
              v-for="dict in dict.type.jiayuhua_belong"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            />
          </el-select>
        </el-form-item>
      </template>
      <template v-if="type === '船务公司'">
        <el-form-item label="起始港口" prop="startPortId">
          <port-select v-model="queryParams.startPortId"/>
        </el-form-item>
      </template>
      <template v-if="type === '港口'">
        <el-form-item label="归属" prop="belong">
          <el-select v-model="queryParams.belong" placeholder="请选择归属" clearable>
            <el-option
              v-for="dict in dict.type.jiayuhua_belong"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            />
          </el-select>
        </el-form-item>
      </template>
      <template v-if="type === '供应商'">
        <el-form-item label="执照到期时间" prop="licenseExpiry">
          <el-date-picker clearable
                          v-model="queryParams.licenseExpiry"
                          type="date"
                          value-format="yyyy-MM-dd"
                          placeholder="请选择执照到期时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="委托到期时间" prop="entrustExpiry">
          <el-date-picker clearable
                          v-model="queryParams.entrustExpiry"
                          type="date"
                          value-format="yyyy-MM-dd"
                          placeholder="请选择委托到期时间">
          </el-date-picker>
        </el-form-item>
      </template>
      <template v-if="type === '销售客户'">
        <el-form-item label="所属销售片区" prop="saleAreaId">
          <sales-area-select v-model="queryParams.saleAreaId"/>
        </el-form-item>
        <el-form-item label="送货片区港口" prop="deliveryPortId">
          <port-select v-model="queryParams.deliveryPortId"/>
        </el-form-item>
      </template>
      <template v-if="type === '融资单位'">
        <el-form-item label="执照到期时间" prop="licenseExpiry">
          <el-date-picker clearable
                          v-model="queryParams.licenseExpiry"
                          type="date"
                          value-format="yyyy-MM-dd"
                          placeholder="请选择执照到期时间">
          </el-date-picker>
        </el-form-item>
      </template>
      <template v-if="type === '仓储单位'">
      </template>
      <template v-if="type === '港口相关单位'">
      </template>
      <template v-if="type === '仓库'">
        <el-form-item label="物权" prop="propertyRight">
          <el-select v-model="queryParams.propertyRight" placeholder="请选择物权" clearable>
            <el-option
              v-for="dict in dict.type.jiayuhua_property_right"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            />
          </el-select>
        </el-form-item>
      </template>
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
          v-hasPermi="['basic:company:add']"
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
          v-hasPermi="['basic:company:edit']"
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
          v-hasPermi="['basic:company:remove']"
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
          v-hasPermi="['basic:company:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="companyList" @row-click="handleInfoDisplay"
              @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="名称" align="center" prop="name"/>
      <el-table-column label="税号" align="center" prop="taxId"/>
      <el-table-column label="信用代码" align="center" prop="creditId"/>
      <el-table-column label="注册地址" align="center" prop="registerAddress"/>
      <el-table-column label="注册资金" align="center" prop="registerCapital"/>
      <el-table-column label="我司负责人" align="center" prop="principalInfo.userName"/>
      <template v-if="type === '运输车队'">
        <el-table-column label="归属" align="center" prop="belong">
          <template slot-scope="scope">
            <dict-tag :options="dict.type.jiayuhua_belong" :value="scope.row.belong"/>
          </template>
        </el-table-column>
      </template>
      <template v-if="type === '船务公司'">
        <el-table-column label="起始港口" align="center" prop="startPortInfo.name"/>
      </template>
      <template v-if="type === '港口'">
        <el-table-column label="归属" align="center" prop="belong">
          <template slot-scope="scope">
            <dict-tag :options="dict.type.jiayuhua_belong" :value="scope.row.belong"/>
          </template>
        </el-table-column>
      </template>
      <template v-if="type === '供应商'">
        <el-table-column label="执照到期时间" align="center" prop="licenseExpiry" width="180">
          <template slot-scope="scope">
            <span>{{ parseTime(scope.row.licenseExpiry, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="委托到期时间" align="center" prop="entrustExpiry" width="180">
          <template slot-scope="scope">
            <span>{{ parseTime(scope.row.entrustExpiry, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
      </template>
      <template v-if="type === '销售客户'">
        <el-table-column label="客户收货地址" align="center" prop="receiveAddress"/>
        <el-table-column label="送货片区港口id" align="center" prop="deliveryPortInfo.name"/>
        <el-table-column label="所属销售片区" align="center" prop="saleAreaInfo.name"/>
        <el-table-column label="账期" align="center" prop="billDate"/>
        <el-table-column label="授信额度" align="center" prop="creditLine"/>
      </template>
      <template v-if="type === '融资单位'">
        <el-table-column label="执照到期时间" align="center" prop="licenseExpiry" width="180">
          <template slot-scope="scope">
            <span>{{ parseTime(scope.row.licenseExpiry, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
      </template>
      <template v-if="type === '仓储单位'">
      </template>
      <template v-if="type === '港口相关单位'">
      </template>
      <template v-if="type === '仓库'">
        <el-table-column label="物权" align="center" prop="propertyRight">
          <template slot-scope="scope">
            <dict-tag :options="dict.type.jiayuhua_property_right" :value="scope.row.propertyRight"/>
          </template>
        </el-table-column>
      </template>
      <el-table-column label="更新者" align="center" prop="updateBy"/>
      <el-table-column label="更新时间" align="center" prop="updateTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.updateTime, '{y}-{m}-{d}') }}</span>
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


    <!-- 公司信息对话框 -->
    <el-dialog :visible.sync="infoDisplay.open" width="60vw"
               append-to-body>
      <el-descriptions style="margin-top: 20px" title="公司信息" :column="4" border>
        <template slot="extra">
          <template v-if="type === '供应商' || type === '销售客户'">
            <el-button type="primary" size="small" @click="handleVisitRecord(form)">拜访记录</el-button>
          </template>
          <template v-if="type === '仓库'">
            <el-button type="primary" size="small" @click="handleStoreAgreement(form)">仓储协议</el-button>
          </template>
          <template v-if="type === '融资单位'">
            <el-button type="primary" size="small" @click="handleFinanceAgreement(form)">融资协议</el-button>
          </template>
          <el-button type="primary" size="small" @click="handleUpdate(form)">修改</el-button>
          <el-button type="primary" size="small" @click="handleDelete(form)">删除</el-button>
        </template>
        <el-descriptions-item label="名称">
          {{ form.name }}
        </el-descriptions-item>
        <el-descriptions-item label="税号">
          {{ form.taxId }}
        </el-descriptions-item>
        <el-descriptions-item label="信用代码">
          {{ form.creditId }}
        </el-descriptions-item>
        <el-descriptions-item label="注册地址">
          {{ form.registerAddress }}
        </el-descriptions-item>
        <el-descriptions-item label="注册资金">
          {{ form.registerCapital }}
        </el-descriptions-item>
        <el-descriptions-item label="收款人">
          {{ form.collectionName }}
        </el-descriptions-item>
        <el-descriptions-item label="收款账户">
          {{ form.collectionAccount }}
        </el-descriptions-item>
        <el-descriptions-item label="开户行名称">
          {{ form.bankName }}
        </el-descriptions-item>
        <el-descriptions-item label="业务联系人">
          {{ form.businessContract }}
        </el-descriptions-item>
        <el-descriptions-item label="业务联系电话">
          {{ form.businessContractTel }}
        </el-descriptions-item>
        <el-descriptions-item label="业务负责人">
          {{ form.businessPrincipal }}
        </el-descriptions-item>
        <el-descriptions-item label="业务负责电话">
          {{ form.businessPrincipalTel }}
        </el-descriptions-item>
        <el-descriptions-item label="对账联系人">
          {{ form.statementContract }}
        </el-descriptions-item>
        <el-descriptions-item label="对账联系电话">
          {{ form.statementTel }}
        </el-descriptions-item>
        <el-descriptions-item label="邮箱">
          {{ form.email }}
        </el-descriptions-item>
        <el-descriptions-item label="传真">
          {{ form.fax }}
        </el-descriptions-item>
        <el-descriptions-item label="开票名称">
          {{ form.invoiceName }}
        </el-descriptions-item>
        <el-descriptions-item label="开票税号">
          {{ form.invoiceTaxId }}
        </el-descriptions-item>
        <el-descriptions-item label="开票地址">
          {{ form.invoiceAddress }}
        </el-descriptions-item>
        <el-descriptions-item label="开票电话">
          {{ form.invoiceTel }}
        </el-descriptions-item>
        <el-descriptions-item label="我司负责人">
          {{ form.principalInfo === undefined || form.principalInfo === null ? '' : form.principalInfo.userName }}
        </el-descriptions-item>
        <template v-if="type === '运输车队'">
          <el-descriptions-item label="归属">
            {{ form.belong }}
          </el-descriptions-item>
        </template>
        <template v-if="type === '船务公司'">
          <el-descriptions-item label="起始港口">
            {{ form.startPortInfo === undefined || form.startPortInfo === null ? '' : form.startPortInfo.name }}
          </el-descriptions-item>
        </template>
        <template v-if="type === '港口'">
          <el-descriptions-item label="归属">
            {{ form.belong }}
          </el-descriptions-item>
        </template>
        <template v-if="type === '供应商'">
          <el-descriptions-item label="执照到期时间">
            {{ parseTime(form.licenseExpiry, '{y}-{m}-{d}') }}
          </el-descriptions-item>
          <el-descriptions-item label="委托到期时间">
            {{ parseTime(form.entrustExpiry, '{y}-{m}-{d}') }}
          </el-descriptions-item>
        </template>
        <template v-if="type === '销售客户'">
          <el-descriptions-item label="客户收货地址">
            {{ form.receiveAddress }}
          </el-descriptions-item>
          <el-form-item label="所属销售片区" prop="saleAreaId">
            <sales-area-select v-model="queryParams.saleAreaId"/>
          </el-form-item>
          <el-descriptions-item label="所属销售片区">
            {{ form.saleAreaId }}
          </el-descriptions-item>
          <el-descriptions-item label="送货片区港口">
            {{ form.deliveryPortInfo === undefined || form.deliveryPortInfo === null ? '' : form.deliveryPortInfo.name }}
          </el-descriptions-item>
          <el-descriptions-item label="账期">
            {{ form.billDate }}
          </el-descriptions-item>
          <el-descriptions-item label="授信额度">
            {{ form.creditLine }}
          </el-descriptions-item>
        </template>
        <template v-if="type === '融资单位'">
          <el-descriptions-item label="执照到期时间">
            {{ parseTime(form.licenseExpiry, '{y}-{m}-{d}') }}
          </el-descriptions-item>
        </template>
        <template v-if="type === '仓储单位'">
        </template>
        <template v-if="type === '港口相关单位'">
        </template>
        <template v-if="type === '仓库'">
          <el-descriptions-item label="物权">
            {{ form.propertyRight }}
          </el-descriptions-item>
        </template>
      </el-descriptions>
      <el-divider/>
      <el-row :gutter="20">
        <el-col :span="8">
          <div style="font-weight: bold;font-size: 16px;color: rgb(105,100,100);">图片附件:多图点击打开左右切换展示
          </div>
        </el-col>
        <el-col :span="16">
          <div style="font-weight: bold;font-size: 16px;color: rgb(105,100,100);">文件附件:</div>
        </el-col>
      </el-row>
      <el-row :gutter="20" style="margin-top: 10px">
        <el-col :span="8">
          <image-preview :src="form.imgUrlList" style="width: 10vw;height: 10vw"/>
        </el-col>
        <el-col :span="16">
          <el-table :data="form.fileList">
            <el-table-column label="文件名称" align="center" prop="name">
              <template slot-scope="scope">
                <div style="color: #4AB7BD;cursor: pointer" @click="downloadFile(scope.row)">{{ scope.row.name }}</div>
              </template>
            </el-table-column>
            <el-table-column label="类型" align="center" prop="type"/>
            <el-table-column label="创建者" align="center" prop="createBy"/>
            <el-table-column label="创建时间" align="center" prop="createTime" width="180">
              <template slot-scope="scope">
                <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d}') }}</span>
              </template>
            </el-table-column>
            <el-table-column label="更新者" align="center" prop="updateBy"/>
            <el-table-column label="更新时间" align="center" prop="updateTime" width="180">
              <template slot-scope="scope">
                <span>{{ parseTime(scope.row.updateTime, '{y}-{m}-{d}') }}</span>
              </template>
            </el-table-column>
          </el-table>
        </el-col>
      </el-row>
    </el-dialog>

    <!-- 添加或修改公司对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="60vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="名称" prop="name">
              <el-input v-model="form.name" placeholder="请输入名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="税号" prop="taxId">
              <el-input v-model="form.taxId" placeholder="请输入税号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="信用代码" prop="creditId">
              <el-input v-model="form.creditId" placeholder="请输入信用代码"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="注册地址" prop="registerAddress">
              <el-input v-model="form.registerAddress" placeholder="请输入注册地址"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="注册资金" prop="registerCapital">
              <el-input v-model="form.registerCapital" placeholder="请输入注册资金"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="收款人" prop="collectionName">
              <el-input v-model="form.collectionName" placeholder="请输入收款人"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="收款账户" prop="collectionAccount">
              <el-input v-model="form.collectionAccount" placeholder="请输入收款账户"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="开户行名称" prop="bankName">
              <el-input v-model="form.bankName" placeholder="请输入开户行名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="业务联系人" prop="businessContract">
              <el-input v-model="form.businessContract" placeholder="请输入业务联系人"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="业务联系电话" prop="businessContractTel">
              <el-input v-model="form.businessContractTel" placeholder="请输入业务联系电话"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="业务负责人" prop="businessPrincipal">
              <el-input v-model="form.businessPrincipal" placeholder="请输入业务负责人"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="业务负责电话" prop="businessPrincipalTel">
              <el-input v-model="form.businessPrincipalTel" placeholder="请输入业务负责电话"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="对账联系人" prop="statementContract">
              <el-input v-model="form.statementContract" placeholder="请输入对账联系人"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="对账联系电话" prop="statementTel">
              <el-input v-model="form.statementTel" placeholder="请输入对账联系电话"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="邮箱" prop="email">
              <el-input v-model="form.email" placeholder="请输入邮箱"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="传真" prop="fax">
              <el-input v-model="form.fax" placeholder="请输入传真"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="开票名称" prop="invoiceName">
              <el-input v-model="form.invoiceName" placeholder="请输入开票名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="开票税号" prop="invoiceTaxId">
              <el-input v-model="form.invoiceTaxId" placeholder="请输入开票税号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="开票地址" prop="invoiceAddress">
              <el-input v-model="form.invoiceAddress" placeholder="请输入开票地址"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="开票电话" prop="invoiceTel">
              <el-input v-model="form.invoiceTel" placeholder="请输入开票电话"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="我司负责人" prop="principal">
              <user-select v-model="form.principal"/>
            </el-form-item>
          </el-col>
          <template v-if="type === '运输车队'">
            <el-col :span="6">
              <el-form-item label="归属" prop="belong">
                <el-select v-model="form.belong" placeholder="请选择归属">
                  <el-option
                    v-for="dict in dict.type.jiayuhua_belong"
                    :key="dict.value"
                    :label="dict.label"
                    :value="dict.value"
                  ></el-option>
                </el-select>
              </el-form-item>
            </el-col>
          </template>
          <template v-if="type === '船务公司'">
            <el-col :span="6">
              <el-form-item label="起始港口" prop="startPortId">
                <port-select v-model="form.startPortId"/>
              </el-form-item>
            </el-col>
          </template>
          <template v-if="type === '港口'">
            <el-col :span="6">
              <el-form-item label="归属" prop="belong">
                <el-select v-model="form.belong" placeholder="请选择归属">
                  <el-option
                    v-for="dict in dict.type.jiayuhua_belong"
                    :key="dict.value"
                    :label="dict.label"
                    :value="dict.value"
                  ></el-option>
                </el-select>
              </el-form-item>
            </el-col>
          </template>
          <template v-if="type === '供应商'">
            <el-col :span="6">
              <el-form-item label="执照到期时间" prop="licenseExpiry">
                <el-date-picker clearable
                                v-model="form.licenseExpiry"
                                type="date"
                                value-format="yyyy-MM-dd"
                                placeholder="请选择执照到期时间">
                </el-date-picker>
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item label="委托到期时间" prop="entrustExpiry">
                <el-date-picker clearable
                                v-model="form.entrustExpiry"
                                type="date"
                                value-format="yyyy-MM-dd"
                                placeholder="请选择委托到期时间">
                </el-date-picker>
              </el-form-item>
            </el-col>
          </template>
          <template v-if="type === '销售客户'">
            <el-col :span="6">
              <el-form-item label="送货片区港口" prop="deliveryPortId">
                <port-select v-model="form.deliveryPortId"/>
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item label="授信额度" prop="creditLine">
                <el-input v-model="form.creditLine" placeholder="请输入授信额度"/>
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item label="所属销售片区" prop="saleAreaId">
                <el-input v-model="form.saleAreaId" placeholder="请输入所属销售片区"/>
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item label="港口到门运价" prop="portGatePrice">
                <el-input v-model="form.portGatePrice" placeholder="请输入港口到门运价"/>
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item label="账期" prop="billDate">
                <el-input v-model="form.billDate" placeholder="请输入账期"/>
              </el-form-item>
            </el-col>
            <el-col :span="24">
              <el-form-item label="客户收货地址" prop="receiveAddress">
                <el-input v-model="form.receiveAddress" type="textarea" placeholder="请输入内容"/>
              </el-form-item>
            </el-col>
          </template>
          <template v-if="type === '融资单位'">
            <el-col :span="6">
              <el-form-item label="执照到期时间" prop="licenseExpiry">
                <el-date-picker clearable
                                v-model="form.licenseExpiry"
                                type="date"
                                value-format="yyyy-MM-dd"
                                placeholder="请选择执照到期时间">
                </el-date-picker>
              </el-form-item>
            </el-col>
          </template>
          <template v-if="type === '仓储单位'">
          </template>
          <template v-if="type === '港口相关单位'">
          </template>
          <template v-if="type === '仓库'">
            <el-col :span="6">
              <el-form-item label="物权" prop="propertyRight">
                <el-select v-model="form.propertyRight" placeholder="请选择物权">
                  <el-option
                    v-for="dict in dict.type.jiayuhua_property_right"
                    :key="dict.value"
                    :label="dict.label"
                    :value="dict.value"
                  ></el-option>
                </el-select>
              </el-form-item>
            </el-col>
          </template>
        </el-row>
        <el-divider>图片附件</el-divider>
        <el-row :gutter="20" style="margin-top: 10px">
          <el-col :span="24">
            <image-upload v-model="form.imgUrlList"/>
          </el-col>
        </el-row>
        <el-divider>文件附件</el-divider>
        <el-row :gutter="20" style="margin-top: 10px">
          <el-col :span="24">
            <file-upload v-model="form.fileUrlList"/>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <el-dialog  title="拜访记录" :visible.sync="visitRecord.open" width="60vw" append-to-body>
      <company-visit-record-table :type="type" v-model="visitRecord.companyId" :dialog="true"/>
    </el-dialog>
    <el-dialog  title="仓储协议" :visible.sync="storeAgreement.open" width="60vw" append-to-body>
      <store-agreement-table :type="type" v-model="storeAgreement.companyId" :dialog="true"/>
    </el-dialog>
    <el-dialog  title="融资协议" :visible.sync="financeAgreement.open" width="60vw" append-to-body>
      <finance-agreement-table :type="type" v-model="financeAgreement.companyId" :dialog="true"/>
    </el-dialog>

  </div>
</template>

<script>
import {listCompany, getCompany, delCompany, addCompany, updateCompany} from "@/api/basic/company";
import UserSelect from "@/components/SysUser/UserSelect.vue";
import PortSelect from "@/components/port/PortSelect.vue";
import SalesAreaSelect from "@/components/SalesArea/SalesAreaSelect.vue";
import CompanyVisitRecordTable from "@/components/Company/CompanyVisitRecordTable.vue";
import StoreAgreementTable from "@/components/StoreUnit/StoreAgreementTable.vue";
import FinanceAgreementTable from "@/components/FinanceAgreement/FinanceAgreementTable.vue";

export default {
  props: {
    type: {
      type: String,
      default: null,
    }
  },
  components: {
    FinanceAgreementTable,
    StoreAgreementTable, CompanyVisitRecordTable, SalesAreaSelect, PortSelect, UserSelect},
  dicts: ['jiayuhua_belong', 'jiayuhua_property_right'],
  data() {
    return {
      visitRecord: {
        open: false,
        companyId: null,
      },
      storeAgreement: {
        open: false,
        companyId: null,
      },
      financeAgreement: {
        open: false,
        companyId: null,
      },
      // 信息弹窗
      infoDisplay: {
        open: false,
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
      // 公司表格数据
      companyList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        type: this.type,
        name: null,
        taxId: null,
        creditId: null,
        registerAddress: null,
        registerCapital: null,
        collectionName: null,
        collectionAccount: null,
        bankName: null,
        businessContract: null,
        businessContractTel: null,
        businessPrincipal: null,
        businessPrincipalTel: null,
        statementContract: null,
        statementTel: null,
        email: null,
        fax: null,
        invoiceName: null,
        invoiceTaxId: null,
        invoiceAddress: null,
        invoiceTel: null,
        principal: null,
        belong: null,
        startPortId: null,
        licenseExpiry: null,
        entrustExpiry: null,
        propertyRight: null,
        deliveryPortId: null,
        creditLine: null,
        saleAreaId: null,
        receiveAddress: null,
        portGatePrice: null,
        billDate: null,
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
    /** 查询公司列表 */
    getList() {
      this.loading = true;
      listCompany(this.queryParams).then(response => {
        this.companyList = response.rows;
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
        type: this.type,
        name: null,
        taxId: null,
        creditId: null,
        registerAddress: null,
        registerCapital: null,
        collectionName: null,
        collectionAccount: null,
        bankName: null,
        businessContract: null,
        businessContractTel: null,
        businessPrincipal: null,
        businessPrincipalTel: null,
        statementContract: null,
        statementTel: null,
        email: null,
        fax: null,
        invoiceName: null,
        invoiceTaxId: null,
        invoiceAddress: null,
        invoiceTel: null,
        principal: null,
        belong: null,
        startPortId: null,
        licenseExpiry: null,
        entrustExpiry: null,
        propertyRight: null,
        deliveryPortId: null,
        creditLine: null,
        saleAreaId: null,
        receiveAddress: null,
        portGatePrice: null,
        billDate: null,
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
    /** 行点击按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加" + this.type;
    },
    /** 修改按钮操作 */
    handleInfoDisplay(row) {
      this.reset();
      const id = row.id || this.ids
      getCompany(id).then(response => {
        this.form = response.data;
        this.form.imgUrlList = this.form.imgList.map(v => v.url).join(',');
        this.form.fileUrlList = this.form.fileList.map(v => v.url).join(',');
        this.infoDisplay.open = true;
      });
    },
    /** 拜访记录弹窗 **/
    handleVisitRecord(row) {
      this.visitRecord.companyId = row.id;
      this.visitRecord.open = true;
    },
    /** 仓储协议弹窗 **/
    handleStoreAgreement(row) {
      this.storeAgreement.companyId = row.id;
      this.storeAgreement.open = true;
    },
    /** 融资协议弹窗 **/
    handleFinanceAgreement(row) {
      this.financeAgreement.companyId = row.id;
      this.financeAgreement.open = true;
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.open = true;
      this.title = "修改" + this.type;
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.imgUrlList !== undefined && this.form.imgUrlList !== null && this.form.imgUrlList !== '') {
            let imgUrlList = this.form.imgUrlList.split(',')
            if (imgUrlList === null) {
              imgUrlList = [];
            }
            this.form.imgList = [];
            imgUrlList.forEach(imgUrl => {
              let uploadFileName = imgUrl.replace(/(.*\/)*([^.]+).*/ig, "$2");
              let imgType = imgUrl.replace(/.+\./, "");
              let split = uploadFileName.split('_');
              let imgName = split.slice(0, split.length - 1).join('_')
              console.log('imageName', imgName)
              console.log('imgType', imgType)
              this.form.imgList.push({
                name: imgName,
                type: imgType,
                url: imgUrl
              })
            })
          }
          if (this.form.fileUrlList !== undefined && this.form.fileUrlList !== null && this.form.fileUrlList !== '') {
            let fileUrlList = this.form.fileUrlList.split(',');
            if (fileUrlList === null) {
              fileUrlList = [];
            }
            this.form.fileList = [];
            fileUrlList.forEach(fileUrl => {
              let uploadFileName = fileUrl.replace(/(.*\/)*([^.]+).*/ig, "$2");
              let fileType = fileUrl.replace(/.+\./, "");
              let split = uploadFileName.split('_');
              let fileName = split.slice(0, split.length - 1).join('_')
              this.form.fileList.push({
                name: fileName,
                type: fileType,
                url: fileUrl
              })
            })
          }
          if (this.form.id != null) {
            updateCompany(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addCompany(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除公司编号为"' + ids + '"的数据项？').then(function () {
        return delCompany(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
        this.infoDisplay.open = false;
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('basic/company/export', {
        ...this.queryParams
      }, `company_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
