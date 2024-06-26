<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="100px"
             v-if="QueryButtonStatus==='1'">
      <el-form-item label="公司性质" prop="companyNature">
        <el-select v-model="queryParams.companyNature" placeholder="请选择公司性质" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_company_nature"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <!--      <el-form-item label="账户" prop="bankAccount">-->
      <!--        <el-input-->
      <!--          v-model="queryParams.bankAccount"-->
      <!--          placeholder="请输入收款账户"-->
      <!--          clearable-->
      <!--          @keyup.enter.native="handleQuery"-->
      <!--        />-->
      <!--      </el-form-item>-->
      <!--      <el-form-item label="账户名称" prop="bankName">-->
      <!--        <el-input-->
      <!--          v-model="queryParams.bankName"-->
      <!--          placeholder="请输入收款账户名称"-->
      <!--          clearable-->
      <!--          @keyup.enter.native="handleQuery"-->
      <!--        />-->
      <!--      </el-form-item>-->
      <!--      <el-form-item label="账户开户行" prop="bankCreate">-->
      <!--        <el-input-->
      <!--          v-model="queryParams.bankCreate"-->
      <!--          placeholder="请输入收款账户开户行"-->
      <!--          clearable-->
      <!--          @keyup.enter.native="handleQuery"-->
      <!--        />-->
      <!--      </el-form-item>-->
      <!--      <el-form-item label="税号" prop="taxId">-->
      <!--        <el-input-->
      <!--          v-model="queryParams.taxId"-->
      <!--          placeholder="请输入税号"-->
      <!--          clearable-->
      <!--          @keyup.enter.native="handleQuery"-->
      <!--        />-->
      <!--      </el-form-item>-->
      <el-form-item label="公司名称" prop="companyName">
        <el-input
          v-model="queryParams.companyName"
          placeholder="请输入公司名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <!--      <template v-if="type === '0'">-->
      <!--        <el-form-item label="许可有效期">-->
      <!--          <el-date-picker-->
      <!--            v-model="daterangeGrainPurchasePermitDate"-->
      <!--            style="width: 240px"-->
      <!--            value-format="yyyy-MM-dd"-->
      <!--            type="daterange"-->
      <!--            range-separator="-"-->
      <!--            start-placeholder="开始日期"-->
      <!--            end-placeholder="结束日期"-->
      <!--          ></el-date-picker>-->
      <!--        </el-form-item>-->
      <!--      </template>-->
      <template v-if="type === '1'">
        <!--        <el-form-item label="协议有效期">-->
        <!--          <el-date-picker-->
        <!--            v-model="daterangeAgreementAvailableDate"-->
        <!--            style="width: 240px"-->
        <!--            value-format="yyyy-MM-dd"-->
        <!--            type="daterange"-->
        <!--            range-separator="-"-->
        <!--            start-placeholder="开始日期"-->
        <!--            end-placeholder="结束日期"-->
        <!--          ></el-date-picker>-->
        <!--        </el-form-item>-->
        <!--        <el-form-item label="付款委托有效期">-->
        <!--          <el-date-picker-->
        <!--            v-model="daterangePaymentAvailableDate"-->
        <!--            style="width: 240px"-->
        <!--            value-format="yyyy-MM-dd"-->
        <!--            type="daterange"-->
        <!--            range-separator="-"-->
        <!--            start-placeholder="开始日期"-->
        <!--            end-placeholder="结束日期"-->
        <!--          ></el-date-picker>-->
        <!--        </el-form-item>-->
      </template>
      <template v-if="type === '2'">

      </template>
      <template v-if="type === '3'">

      </template>
      <template v-if="type === '4'">

      </template>
      <template v-if="type === '5'">

      </template>
      <template v-if="type === '6'">

      </template>
      <template v-if="type === '7'">

      </template>
      <template v-if="type === '8'">

      </template>
      <template v-if="type === '9'">
        <el-form-item label="销售片区" prop="saleAreaName">
          <el-input
            v-model="queryParams.saleAreaName"
            placeholder="请输入所属销售片区名称"
            clearable
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item label="客户授信额度" prop="creditsAmount">
          <el-input
            v-model="queryParams.creditsAmount"
            placeholder="请输入销售客户授信额度"
            clearable
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item label="所属区域港口" prop="portName">
          <el-input
            v-model="queryParams.portName"
            placeholder="请输入销售客户所属区域港口名称"
            clearable
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>
      </template>
      <!--      <el-form-item label="法人" prop="legalPerson">-->
      <!--        <el-input-->
      <!--          v-model="queryParams.legalPerson"-->
      <!--          placeholder="请输入法人"-->
      <!--          clearable-->
      <!--          @keyup.enter.native="handleQuery"-->
      <!--        />-->
      <!--      </el-form-item>-->
      <!--      <el-form-item label="业务联系人" prop="businessContract">-->
      <!--        <el-input-->
      <!--          v-model="queryParams.businessContract"-->
      <!--          placeholder="请输入业务联系人"-->
      <!--          clearable-->
      <!--          @keyup.enter.native="handleQuery"-->
      <!--        />-->
      <!--      </el-form-item>-->
      <!--      <el-form-item label="业务联系电话" prop="businessPhone">-->
      <!--        <el-input-->
      <!--          v-model="queryParams.businessPhone"-->
      <!--          placeholder="请输入业务联系电话"-->
      <!--          clearable-->
      <!--          @keyup.enter.native="handleQuery"-->
      <!--        />-->
      <!--      </el-form-item>-->
      <!--      <el-form-item label="财务联系人" prop="financeContract">-->
      <!--        <el-input-->
      <!--          v-model="queryParams.financeContract"-->
      <!--          placeholder="请输入财务联系人"-->
      <!--          clearable-->
      <!--          @keyup.enter.native="handleQuery"-->
      <!--        />-->
      <!--      </el-form-item>-->
      <!--      <el-form-item label="财务联系电话" prop="financePhone">-->
      <!--        <el-input-->
      <!--          v-model="queryParams.financePhone"-->
      <!--          placeholder="请输入财务联系电话"-->
      <!--          clearable-->
      <!--          @keyup.enter.native="handleQuery"-->
      <!--        />-->
      <!--      </el-form-item>-->
      <!--      <el-form-item label="邮箱" prop="email">-->
      <!--        <el-input-->
      <!--          v-model="queryParams.email"-->
      <!--          placeholder="请输入邮箱"-->
      <!--          clearable-->
      <!--          @keyup.enter.native="handleQuery"-->
      <!--        />-->
      <!--      </el-form-item>-->
      <!--      <el-form-item label="注册时间">-->
      <!--        <el-date-picker-->
      <!--          v-model="daterangeRegisterTime"-->
      <!--          style="width: 240px"-->
      <!--          value-format="yyyy-MM-dd"-->
      <!--          type="daterange"-->
      <!--          range-separator="-"-->
      <!--          start-placeholder="开始日期"-->
      <!--          end-placeholder="结束日期"-->
      <!--        ></el-date-picker>-->
      <!--      </el-form-item>-->
      <!--      <el-form-item label="传真" prop="fax">-->
      <!--        <el-input-->
      <!--          v-model="queryParams.fax"-->
      <!--          placeholder="请输入传真"-->
      <!--          clearable-->
      <!--          @keyup.enter.native="handleQuery"-->
      <!--        />-->
      <!--      </el-form-item>-->
      <el-form-item label="我司负责人id" prop="responsePersonId" v-show="false">
        <el-input
          v-model="queryParams.responsePersonId"
          placeholder="请输入我司负责人id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="负责人名称" prop="responsePersonName">
        <div @click="selectUserClick('1')">
          <el-input
            v-model="queryParams.responsePersonName"
            placeholder="请输入我司负责人名称"
            clearable
            readonly
            @keyup.enter.native="handleQuery"
          />
        </div>
      </el-form-item>
      <el-form-item label="所属" prop="belong">
        <el-select v-model="queryParams.belong" placeholder="请选择所属" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_company_belong"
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

    <el-row :gutter="10" class="mb8" v-if="ModifyButtonStatus==='1'">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['business:company:add']"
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
          v-hasPermi="['business:company:edit']"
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
          v-hasPermi="['business:company:remove']"
        >删除
        </el-button>
      </el-col>
      <!--      <el-col :span="1.5">-->
      <!--        <el-button-->
      <!--          type="warning"-->
      <!--          plain-->
      <!--          icon="el-icon-download"-->
      <!--          size="mini"-->
      <!--          @click="handleExport"-->
      <!--          v-hasPermi="['business:company:export']"-->
      <!--        >导出</el-button>-->
      <!--      </el-col>-->
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading"
              ref="multipleTable"
              row-key="companyId"
              :data="companyList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" fixed="left"/>
      <el-table-column align="center" fixed="left" label="公司名称" prop="companyName" width="220">
      </el-table-column>
      <el-table-column type="expand">
        <template v-slot="props">
          <el-table
            :data="props.row.productStocks"
            :summary-method="getSummaries"
            show-summary
          >
            <el-table-column align="center" label="产品编号" prop="productId" width="220"/>
            <el-table-column align="center" label="产品名称" prop="productName" width="220"/>
            <el-table-column align="center" label="产品类型" prop="productType" width="220">
              <template v-slot="scope">
                <dict-tag :options="dict.type.jiayuhua_purchase_order_delivery_type"
                          :value="scope.row.productType"/>
              </template>
            </el-table-column>
            <el-table-column align="center" label="商品数量" prop="stock" width="220"/>
          </el-table>
        </template>
      </el-table-column>
      <el-table-column label="公司性质" align="center" prop="companyNature">
        <template v-slot="scope">
          <dict-tag :options="dict.type.jiayuhua_company_nature" :value="scope.row.companyNature"/>
        </template>
      </el-table-column>
      <el-table-column label="收款账户" align="center" prop="bankAccount" width="220"/>
      <el-table-column label="税号/统一社会信用代码" align="center" prop="taxId" width="220"/>
      <template v-if="type === '0'">
        <el-table-column label="到期时间" align="center" prop="availableDate" width="180">
          <template v-slot="scope">
            <span>{{ parseTime(scope.row.availableDate, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
      </template>
      <template v-if="type === '1'">

      </template>
      <template v-if="type === '2'">

      </template>
      <template v-if="type === '3'">

      </template>
      <template v-if="type === '4'">

      </template>
      <template v-if="type === '5'">

      </template>
      <template v-if="type === '6'">

      </template>
      <template v-if="type === '7'">

      </template>
      <template v-if="type === '8'">

      </template>
      <template v-if="type === '9'">

      </template>
      <template v-if="type === '10'">

      </template>
      <el-table-column label="注册资金" align="center" prop="registerCapital" width="220"/>
      <el-table-column label="业务联系人" align="center" prop="businessContract" width="220"/>
      <el-table-column label="财务联系人" align="center" prop="financeContract" width="220"/>
      <el-table-column label="邮箱" align="center" prop="email" width="220"/>
      <el-table-column label="传真" align="center" prop="fax" width="220"/>
      <el-table-column label="负责人" align="center" prop="responsePersonName" width="220"/>
      <el-table-column label="所属" align="center" prop="belong" width="220">
        <template v-slot="scope">
          <dict-tag :options="dict.type.jiayuhua_company_belong" :value="scope.row.belong"/>
        </template>
      </el-table-column>

      <el-table-column fixed="right" v-if="type === '0' && VisitLogStatus==='1'" label="拜访记录" align="center">
        <template v-slot="scope">
          <el-button type="primary" icon="Search" @click="VisitLogAdd(scope.row)">拜访</el-button>
        </template>
      </el-table-column>

      <el-table-column fixed="right" v-if="type === '9'&& VisitLogStatus==='1'" label="拜访记录" align="center">
        <template v-slot="scope">
          <el-button type="primary" icon="Search" @click="VisitLogAdd(scope.row)">拜访</el-button>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" width="220" fixed="right" class-name="small-padding fixed-width"
                       v-if="ControlsButtonStatus ==='1'">
        <template v-slot="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['business:company:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['business:company:remove']"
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

    <!-- 添加或修改公司对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="auto" labe-position="left">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="公司名称" prop="companyName">
              <el-input v-model="form.companyName" placeholder="请输入公司名称" :style="inputField"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="收款账户" prop="bankAccount">
              <el-input v-model="form.bankAccount" placeholder="请输入收款账户" :style="inputField"/>
            </el-form-item>
          </el-col>

          <el-col :span="6">
            <el-form-item label="收款账户名称" prop="bankName">
              <el-input v-model="form.bankName" placeholder="请输入收款账户名称" :style="inputField"/>
            </el-form-item>
          </el-col>

          <el-col :span="6">
            <el-form-item label="收款账户开户行" prop="bankCreate">
              <el-input v-model="form.bankCreate" placeholder="请输入收款账户开户行" :style="inputField"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="公司性质" prop="companyNature">
              <el-select v-model="form.companyNature" placeholder="请选择公司性质">
                <el-option
                  v-for="dict in dict.type.jiayuhua_company_nature"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>

          <el-col :span="6">
            <el-form-item label="所属" prop="belong">
              <el-select v-model="form.belong" placeholder="请选择所属">
                <el-option
                  v-for="dict in dict.type.jiayuhua_company_belong"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>

          <el-col :span="6">
            <el-form-item label="注册资金" prop="registerCapital">
              <el-input v-model="form.registerCapital" placeholder="请输入注册资金" :style="inputField"/>
            </el-form-item>
          </el-col>

          <el-col :span="6">
            <el-form-item label="法人" prop="legalPerson">
              <el-input v-model="form.legalPerson" placeholder="请输入法人" :style="inputField"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="税号" prop="taxId">
              <el-input v-model="form.taxId" placeholder="请输入税号/统一社会信用代码" :style="inputField"/>
            </el-form-item>
          </el-col>

          <el-col :span="6">
            <el-form-item label="业务联系人" prop="businessContract">
              <el-input v-model="form.businessContract" placeholder="请输入业务联系人" :style="inputField"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="业务联系电话" prop="businessPhone">
              <el-input v-model="form.businessPhone" placeholder="请输入业务联系电话" :style="inputField"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="财务联系人" prop="financeContract">
              <el-input v-model="form.financeContract" placeholder="请输入财务联系人" :style="inputField"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="6">
            <div @click="selectUserClick('0')">
              <el-form-item label="负责人" prop="responsePersonName">
                <el-input v-model="form.responsePersonName" placeholder="请选择我司负责人名称" :style="inputField"
                          readonly/>
              </el-form-item>
            </div>
          </el-col>
          <el-col :span="6">
            <el-form-item label="财务联系电话" prop="financePhone">
              <el-input v-model="form.financePhone" placeholder="请输入财务联系电话" :style="inputField"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="邮箱" prop="email">
              <el-input v-model="form.email" placeholder="请输入邮箱" :style="inputField"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="传真" prop="fax">
              <el-input v-model="form.fax" placeholder="请输入传真" :style="inputField"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="10">

        </el-row>
        <el-row>
          <el-col :span="6">
            <el-form-item label="有效期类型" prop="availableType">
              <el-select v-model="form.availableType" placeholder="请选择有效期类型">
                <el-option
                  v-for="dict in dict.type.jiayuhua_licence_available_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6" v-if="form.availableType === '0'">
            <el-form-item label="到期时间" prop="availableDate">
              <el-date-picker clearable
                              v-model="form.availableDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择到期时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="注册时间" prop="registerTime">
              <el-date-picker clearable
                              v-model="form.registerTime"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择注册时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>
        <template v-if="type === '0'">
          <el-row :gutter="20">
            <el-col :span="6">
              <el-form-item label="粮食收购许可" prop="grainPurchasePermit">
                <el-input v-model="form.grainPurchasePermit" placeholder="请输入粮食收购许可" :style="inputField"/>
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item label="许可有效期" prop="grainPurchasePermitDate">
                <el-date-picker clearable
                                v-model="form.grainPurchasePermitDate"
                                type="date"
                                value-format="yyyy-MM-dd"
                                placeholder="请选择粮食收购许可有效期">
                </el-date-picker>
              </el-form-item>
            </el-col>
          </el-row>
        </template>
        <el-row>

          <template v-if="type === '1'">
            <el-row>
              <el-col :span="6">
                <el-form-item label="协议有效期" prop="agreementAvailableDate">
                  <el-date-picker clearable
                                  v-model="form.agreementAvailableDate"
                                  type="date"
                                  value-format="yyyy-MM-dd"
                                  placeholder="请选择协议有效期">
                  </el-date-picker>
                </el-form-item>
              </el-col>
              <el-col :span="6">
                <el-form-item label="付款委托有效期" prop="paymentAvailableDate">
                  <el-date-picker clearable
                                  v-model="form.paymentAvailableDate"
                                  type="date"
                                  value-format="yyyy-MM-dd"
                                  placeholder="请选择付款委托有效期">
                  </el-date-picker>
                </el-form-item>
              </el-col>
            </el-row>
          </template>
        </el-row>
        <template v-if="type === '2'">
          <el-row :gutter="20">
            <el-col :span="6">
              <el-form-item label="道路运输许可" prop="roadTransportPermit">
                <el-input v-model="form.roadTransportPermit" placeholder="请输入道路运输许可" :style="inputField"/>
              </el-form-item>
            </el-col>
          </el-row>

        </template>
        <template v-if="type === '3'">

        </template>
        <template v-if="type === '4'">

        </template>
        <template v-if="type === '5'">

        </template>
        <template v-if="type === '6'">

        </template>
        <template v-if="type === '7'">

        </template>
        <template v-if="type === '8'">

        </template>
        <template v-if="type === '9'">

          <el-row :gutter="20">
            <el-col :span="6">
              <el-form-item label="所属销售片区" prop="saleAreaName">
                <el-input v-model="form.saleAreaName" placeholder="请输入所属销售片区名称"/>
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item label="销售客户授信额度" prop="creditsAmount">
                <el-input v-model="form.creditsAmount" placeholder="请输入销售客户授信额度"/>
              </el-form-item>
            </el-col>
            <!--            <el-col :span="6">-->
            <!--              <el-form-item label="销售客户所属区域港口id" prop="portId">-->
            <!--                <el-input v-model="form.portId" placeholder="请输入销售客户所属区域港口id"/>-->
            <!--              </el-form-item>-->
            <!--            </el-col>-->
            <el-col :span="6">
              <el-form-item label="销售客户所属区域港口" prop="portName">
                <el-input v-model="form.portName" placeholder="请输入销售客户所属区域港口名称"/>
              </el-form-item>
            </el-col>
          </el-row>

        </template>
        <template v-if="type === '10'">
        </template>
        <el-row :gutter="20">
          <el-col :span="22">
            <el-form-item label="注册地址" prop="registerAddress">
              <el-input v-model="form.registerAddress" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="22">
            <el-form-item label="邮寄地址" prop="mainAddress">
              <el-input v-model="form.mainAddress" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="22">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入备注"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <el-divider>图片附件</el-divider>
          </el-col>
          <el-col :span="24">
            <el-row :gutter="20">
              <el-col :span="24">
                <image-upload v-model="form.imgUrlList" :limit="6"></image-upload>
              </el-col>
              <el-col :span="24">
                <el-divider>图片附件</el-divider>
              </el-col>
              <el-col :span="24">
                <file-upload v-model="form.fileUrlList"></file-upload>
              </el-col>
            </el-row>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 添加或修改拜访记录对话框 -->
    <el-dialog :title="UniversalState.VisitLogState.title" :visible.sync="UniversalState.VisitLogState.VisitLogOpen"
               width="70%" append-to-body>
      <VisitRecord ref="visit"></VisitRecord>
    </el-dialog>

    <el-dialog title="选择参与人" :visible.sync="dialog.selectUser" width="60vw" append-to-body>
      <user :singleSelect="true" @onSingleSelect="onUserSelect"/>
    </el-dialog>
  </div>
</template>

<script>
import {listInventory, addCompany, delCompany, getCompany, listCompany, updateCompany} from "@/api/business/company";
import User from "@/views/system/user/index.vue";
import VisitRecord from "@/components/VisitLog/index.vue";

export default {
  name: "Company",
  components: {User, VisitRecord},
  props: {
    singleSelect: {
      type: Boolean,
      default: false,
    },

    type: {
      type: String,
      default: null,
    },
    // 操作按钮状态 0/隐藏, 1/显示
    ControlsButtonStatus: {
      type: String,
      default: '1',
    },
    //拜访记录 0/隐藏, 1/显示
    VisitLogStatus: {
      type: String,
      default: '0',
    },

    //增加按钮状态 0/隐藏, 1/显示
    AddButtonStatus: {
      type: String,
      default: '0',
    },
    //修改按钮状态 0/隐藏, 1/显示
    ModifyButtonStatus: {
      type: String,
      default: '1',
    },
    //查询按钮状态 0/隐藏, 1/显示
    QueryButtonStatus: {
      type: String,
      default: '1',
    },
  },
  dicts: ['jiayuhua_company_nature', 'jiayuhua_company_type', 'jiayuhua_company_belong', 'jiayuhua_licence_available_type', 'jiayuhua_purchase_order_delivery_type'],
  data() {
    return {

      inputField: {
        width: '200px',
      },
      dialog: {
        selectUser: false,
      },
      select: {
        input: false,
        query: false,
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
      //通用状态
      UniversalState: {
        VisitLogState: {
          VisitLogOpen: false,
          title: "拜访记录",
        },

      },

      // 备注时间范围
      daterangeAvailableDate: [],
      // 备注时间范围
      daterangeRegisterTime: [],
      // 备注时间范围
      daterangeAgreementAvailableDate: [],
      // 备注时间范围
      daterangePaymentAvailableDate: [],
      // 备注时间范围
      daterangeGrainPurchasePermitDate: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        companyType: this.type,
        companyNature: null,
        bankAccount: null,
        bankName: null,
        bankCreate: null,
        taxId: null,
        companyName: null,
        availableType: null,
        availableDate: null,
        registerCapital: null,
        legalPerson: null,
        registerAddress: null,
        registerTime: null,
        businessContract: null,
        businessPhone: null,
        financeContract: null,
        financePhone: null,
        email: null,
        mainAddress: null,
        fax: null,
        responsePersonId: null,
        responsePersonName: null,
        belong: null,
        saleAreaId: null,
        saleAreaName: null,
        agreementAvailableDate: null,
        paymentAvailableDate: null,
        roadTransportPermit: null,
        shippingPriceReport: null,
        bookingQuantity: null,
        grainPurchasePermit: null,
        grainPurchasePermitDate: null,
        creditsAmount: null,
        portId: null,
        portName: null,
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
    onUserSelect(row) {
      if (this.select.input) {
        this.form.responsePersonId = row.userId;
        this.form.responsePersonName = row.userName;
      }
      if (this.select.query) {
        this.queryParams.responsePersonId = row.userId;
        this.queryParams.responsePersonName = row.userName;
      }
      this.dialog.selectUser = false;
      this.select.input = false;
      this.select.query = false;
    },
    selectUserClick(type) {
      if (type === '0') {
        this.select.input = true;
      } else if (type === '1') {
        this.select.query = true;
      }
      this.dialog.selectUser = true;
    },
    onRowClick(row) {
      if (!this.singleSelect) {
        return;
      }
      this.$emit('onSingleSelect', row)
    },

    /**添加拜访记录*/
    VisitLogAdd(row) {
      this.UniversalState.VisitLogState.VisitLogOpen = true
      setTimeout(() => {
        this.$refs.visit.ziSublime(row)
      }, 20)

    },
    /** 查询公司列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.daterangeAvailableDate && '' != this.daterangeAvailableDate) {
        this.queryParams.params["beginAvailableDate"] = this.daterangeAvailableDate[0];
        this.queryParams.params["endAvailableDate"] = this.daterangeAvailableDate[1];
      }
      if (null != this.daterangeRegisterTime && '' != this.daterangeRegisterTime) {
        this.queryParams.params["beginRegisterTime"] = this.daterangeRegisterTime[0];
        this.queryParams.params["endRegisterTime"] = this.daterangeRegisterTime[1];
      }
      if (null != this.daterangeAgreementAvailableDate && '' != this.daterangeAgreementAvailableDate) {
        this.queryParams.params["beginAgreementAvailableDate"] = this.daterangeAgreementAvailableDate[0];
        this.queryParams.params["endAgreementAvailableDate"] = this.daterangeAgreementAvailableDate[1];
      }
      if (null != this.daterangePaymentAvailableDate && '' != this.daterangePaymentAvailableDate) {
        this.queryParams.params["beginPaymentAvailableDate"] = this.daterangePaymentAvailableDate[0];
        this.queryParams.params["endPaymentAvailableDate"] = this.daterangePaymentAvailableDate[1];
      }
      if (null != this.daterangeGrainPurchasePermitDate && '' != this.daterangeGrainPurchasePermitDate) {
        this.queryParams.params["beginGrainPurchasePermitDate"] = this.daterangeGrainPurchasePermitDate[0];
        this.queryParams.params["endGrainPurchasePermitDate"] = this.daterangeGrainPurchasePermitDate[1];
      }
      listInventory(this.queryParams).then(response => {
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
        companyId: null,
        companyType: this.type,
        companyNature: null,
        bankAccount: null,
        bankName: null,
        bankCreate: null,
        taxId: null,
        companyName: null,
        availableType: null,
        availableDate: null,
        registerCapital: null,
        legalPerson: null,
        registerAddress: null,
        registerTime: null,
        businessContract: null,
        businessPhone: null,
        financeContract: null,
        financePhone: null,
        email: null,
        mainAddress: null,
        fax: null,
        responsePersonId: null,
        responsePersonName: null,
        belong: null,
        saleAreaId: null,
        saleAreaName: null,
        agreementAvailableDate: null,
        paymentAvailableDate: null,
        roadTransportPermit: null,
        grainPurchasePermit: null,
        grainPurchasePermitDate: null,
        creditsAmount: null,
        portId: null,
        portName: null,
        extra: null,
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
      this.daterangeAvailableDate = [];
      this.daterangeRegisterTime = [];
      this.daterangeAgreementAvailableDate = [];
      this.daterangePaymentAvailableDate = [];
      this.daterangeGrainPurchasePermitDate = [];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.companyId)
      this.single = selection.length !== 1
      this.multiple = !selection.length

      this.$emit('listSelectionChange', selection)
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加公司";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const companyId = row.companyId || this.ids
      getCompany(companyId).then(response => {
        this.form = response.data;
        if (response.data.extra !== undefined && response.data.extra !== null && response.data.extra !== '') {
          let Url = response.data.extra.split('$$')
          this.form.imgUrlList = Url[0]
          this.form.fileUrlList = Url[1]
        }

        this.open = true;
        this.title = "修改公司";
      });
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
            let IUrlList = this.form.imgUrlList.concat("$$")
            this.form.extra = IUrlList.concat(this.form.fileUrlList)
          }


          if (this.form.companyId != null) {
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
      const companyIds = row.companyId || this.ids;
      this.$modal.confirm('是否确认删除公司编号为"' + companyIds + '"的数据项？').then(function () {
        return delCompany(companyIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/company/export', {
        ...this.queryParams
      }, `company_${new Date().getTime()}.xlsx`)
    },
    /**清除选中的数据**/
    clearCheck() {
      this.$refs.multipleTable.clearSelection();
    },

    getSummaries(param) {
      const {columns, data} = param
      const len = columns.length
      const sums = []
      columns.forEach((column, index) => {
        //如果是第一列，则最后一行展示为“总计”两个字
        if (index === 0) {
          sums[index] = '总计'
          //如果是最后一列，索引为列数-1，则显示计算总和
        } else if (index === len - 1) {
          const values = data.map(item => Number(item[column.property]))
          if (!values.every(value => isNaN(value))) {
            sums[index] = values.reduce((prev, curr) => {
              const value = Number(curr)
              if (!isNaN(value)) {
                return prev + curr
              } else {
                return prev
              }
            }, 0)
          } else {
            sums[index] = 'N/A'
          }
          //如果是除了第一列和最后一列的其他列，则显示为空
        } else {
          sums[index] = ''
        }
      })
      return sums
    },

  }
};
</script>

